package org.telegram.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;

import java.util.ArrayList;
import java.util.Collections;

import uz.unnarsx.cherrygram.preferences.CGPreferencesEntry;

/**
 * Offline UI showcase helper.
 *
 * When {@link #ENABLED} is true:
 * - LoginActivity accepts any phone number, verification code, 2FA password, or registration name
 *   without contacting Telegram servers.
 * - Placeholder users, chats, dialogs, and messages are seeded in memory.
 * - A draggable floating dropdown pill ("UI") lets you jump between screens without walking
 *   through the onboarding flow.
 */
public final class UiShowcaseManager {

    public static final boolean ENABLED = true;

    public static final long SHOWCASE_SELF_ID = 7770001L;
    public static final long SAMPLE_USER_ALICE_ID = 7770010L;
    public static final long SAMPLE_USER_BOB_ID = 7770011L;
    public static final long SAMPLE_USER_DESIGN_ID = 7770012L;
    public static final long SAMPLE_CHAT_GROUP_ID = 7771001L;

    private static final String SWITCHER_TAG = "ui_showcase_floating_switcher";
    private static boolean[] seededAccounts = new boolean[UserConfig.MAX_ACCOUNT_COUNT];

    private UiShowcaseManager() {
    }

    public static TLRPC.TL_user createShowcaseUser(int account, String phone, String firstName, String lastName) {
        TLRPC.TL_user user = new TLRPC.TL_user();
        user.id = SHOWCASE_SELF_ID + account;
        user.self = true;
        user.first_name = !TextUtils.isEmpty(firstName) ? firstName : "Showcase";
        user.last_name = !TextUtils.isEmpty(lastName) ? lastName : "User";
        user.username = "ui_showcase";
        user.phone = normalizePhone(phone);
        user.flags |= 1 | 2 | 4 | 8 | 16 | 1024;
        return user;
    }

    public static TLRPC.TL_auth_authorization createFakeAuthorization(
            int account, String phone, String firstName, String lastName) {
        TLRPC.TL_auth_authorization auth = new TLRPC.TL_auth_authorization();
        auth.user = createShowcaseUser(account, phone, firstName, lastName);
        auth.setup_password_required = false;
        return auth;
    }

    public static void activateOfflineAccount(int account, String phone, String firstName, String lastName) {
        UserConfig config = UserConfig.getInstance(account);
        if (!config.isClientActivated()) {
            TLRPC.TL_user self = createShowcaseUser(account, phone, firstName, lastName);
            config.setCurrentUser(self);
            config.saveConfig(true);
            MessagesController.getInstance(account).putUser(self, true);
        }
        seedPlaceholderData(account);
    }

    public static void seedPlaceholderData(int account) {
        if (!ENABLED || account < 0 || account >= seededAccounts.length) {
            return;
        }
        MessagesController mc = MessagesController.getInstance(account);
        if (seededAccounts[account] && !mc.getAllDialogs().isEmpty()) {
            return;
        }

        int now = (int) (System.currentTimeMillis() / 1000L);
        long selfId = SHOWCASE_SELF_ID + account;

        TLRPC.TL_user alice = makeUser(SAMPLE_USER_ALICE_ID, "Alice", "Preview", "alice_ui", "15550101010");
        TLRPC.TL_user bob = makeUser(SAMPLE_USER_BOB_ID, "Bob", "Demo", "bob_demo", "15550102020");
        TLRPC.TL_user design = makeUser(SAMPLE_USER_DESIGN_ID, "Cherry", "Design Bot", "cherry_ui_bot", "15550103030");
        mc.putUser(alice, true);
        mc.putUser(bob, true);
        mc.putUser(design, true);

        TLRPC.TL_chat group = new TLRPC.TL_chat();
        group.id = SAMPLE_CHAT_GROUP_ID;
        group.title = "UI Showcase Group";
        group.participants_count = 42;
        group.date = now - 86400;
        mc.putChat(group, true);

        addSampleDialog(mc, account, alice.id, makeUserPeer(alice.id), alice.id, selfId,
                1001, "Hey! All menus use local placeholder data.", now - 120, 2);
        addSampleDialog(mc, account, -group.id, makeChatPeer(group.id), bob.id, selfId,
                1002, "Use the floating UI button to jump between screens.", now - 600, 5);
        addSampleDialog(mc, account, bob.id, makeUserPeer(bob.id), selfId, selfId,
                1003, "Offline mode active — no internet required.", now - 3600, 0);
        addSampleDialog(mc, account, design.id, makeUserPeer(design.id), design.id, selfId,
                1004, "Try Settings -> Cherrygram to inspect custom prefs.", now - 7200, 1);

        mc.sortDialogs(null);
        seededAccounts[account] = true;
        AndroidUtilities.runOnUIThread(() ->
                NotificationCenter.getInstance(account).postNotificationName(NotificationCenter.dialogsNeedReload));
    }

    private static TLRPC.TL_user makeUser(long id, String first, String last, String username, String phone) {
        TLRPC.TL_user user = new TLRPC.TL_user();
        user.id = id;
        user.first_name = first;
        user.last_name = last;
        user.username = username;
        user.phone = phone;
        user.flags |= 2 | 4 | 8 | 16;
        return user;
    }

    private static TLRPC.Peer makeUserPeer(long userId) {
        TLRPC.TL_peerUser peer = new TLRPC.TL_peerUser();
        peer.user_id = userId;
        return peer;
    }

    private static TLRPC.Peer makeChatPeer(long chatId) {
        TLRPC.TL_peerChat peer = new TLRPC.TL_peerChat();
        peer.chat_id = chatId;
        return peer;
    }

    private static void addSampleDialog(
            MessagesController mc,
            int account,
            long dialogId,
            TLRPC.Peer peer,
            long fromId,
            long selfId,
            int msgId,
            String text,
            int date,
            int unreadCount) {
        TLRPC.TL_message msg = new TLRPC.TL_message();
        msg.id = msgId;
        msg.dialog_id = dialogId;
        msg.peer_id = peer;
        msg.from_id = makeUserPeer(fromId);
        msg.message = text;
        msg.date = date;
        msg.out = (fromId == selfId);
        msg.flags |= 256;

        MessageObject obj = new MessageObject(account, msg, true, false);
        ArrayList<MessageObject> list = new ArrayList<>(Collections.singletonList(obj));
        mc.dialogMessage.put(dialogId, list);

        TLRPC.TL_dialog dialog = new TLRPC.TL_dialog();
        dialog.id = dialogId;
        dialog.peer = peer;
        dialog.top_message = msgId;
        dialog.last_message_date = date;
        dialog.unread_count = unreadCount;

        if (mc.dialogs_dict.get(dialogId) == null) {
            mc.dialogs_dict.put(dialogId, dialog);
            mc.getAllDialogs().add(dialog);
        }
    }

    private static String normalizePhone(String phone) {
        if (TextUtils.isEmpty(phone)) {
            return "15550100001";
        }
        String digits = phone.replaceAll("[^0-9]", "");
        return digits.isEmpty() ? "15550100001" : digits;
    }

    @SuppressLint("ClickableViewAccessibility")
    public static void attachFloatingSwitcher(final LaunchActivity activity, final FrameLayout root) {
        if (!ENABLED || activity == null || root == null) {
            return;
        }
        if (root.findViewWithTag(SWITCHER_TAG) != null) {
            return;
        }

        final Context context = activity;
        final TextView pill = new TextView(context);
        pill.setTag(SWITCHER_TAG);
        pill.setText("UI ▾");
        pill.setTextColor(Color.WHITE);
        pill.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 13);
        pill.setGravity(Gravity.CENTER);
        pill.setPadding(AndroidUtilities.dp(14), AndroidUtilities.dp(8), AndroidUtilities.dp(14), AndroidUtilities.dp(8));
        pill.setElevation(AndroidUtilities.dp(8));

        GradientDrawable bg = new GradientDrawable();
        bg.setCornerRadius(AndroidUtilities.dp(18));
        bg.setColor(0xDD2A7FFF);
        bg.setStroke(AndroidUtilities.dp(1), 0x66FFFFFF);
        pill.setBackground(bg);

        FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.WRAP_CONTENT,
                FrameLayout.LayoutParams.WRAP_CONTENT,
                Gravity.TOP | Gravity.END
        );
        lp.topMargin = AndroidUtilities.dp(96);
        lp.rightMargin = AndroidUtilities.dp(12);
        root.addView(pill, lp);
        pill.bringToFront();

        final float[] touchStart = new float[4]; // rawX, rawY, startX, startY
        final boolean[] dragging = new boolean[1];
        pill.setOnTouchListener((v, event) -> {
            switch (event.getActionMasked()) {
                case MotionEvent.ACTION_DOWN:
                    touchStart[0] = event.getRawX();
                    touchStart[1] = event.getRawY();
                    touchStart[2] = v.getTranslationX();
                    touchStart[3] = v.getTranslationY();
                    dragging[0] = false;
                    return true;
                case MotionEvent.ACTION_MOVE: {
                    float dx = event.getRawX() - touchStart[0];
                    float dy = event.getRawY() - touchStart[1];
                    if (Math.abs(dx) > AndroidUtilities.dp(6) || Math.abs(dy) > AndroidUtilities.dp(6)) {
                        dragging[0] = true;
                    }
                    if (dragging[0]) {
                        v.setTranslationX(touchStart[2] + dx);
                        v.setTranslationY(touchStart[3] + dy);
                    }
                    return true;
                }
                case MotionEvent.ACTION_UP:
                    if (!dragging[0]) {
                        showSwitcherMenu(activity, v);
                    }
                    return true;
                default:
                    return false;
            }
        });
    }

    private static void showSwitcherMenu(final LaunchActivity activity, final View anchor) {
        final int account = UserConfig.selectedAccount;
        final PopupMenu menu = new PopupMenu(activity, anchor);

        menu.getMenu().add(0, 1, 1, "Login — Phone Input");
        menu.getMenu().add(0, 2, 2, "Login — Verification Code");
        menu.getMenu().add(0, 3, 3, "Login — 2FA Password");
        menu.getMenu().add(0, 4, 4, "Login — Register");
        menu.getMenu().add(0, 5, 5, "Dialogs (Chats)");
        menu.getMenu().add(0, 6, 6, "Sample Chat");
        menu.getMenu().add(0, 7, 7, "Contacts");
        menu.getMenu().add(0, 8, 8, "My Profile");
        menu.getMenu().add(0, 9, 9, "Settings");
        menu.getMenu().add(0, 10, 10, "Cherrygram Settings");
        menu.getMenu().add(0, 11, 11, "Appearance / Themes");
        menu.getMenu().add(0, 12, 12, "Privacy & Security");
        menu.getMenu().add(0, 13, 13, "Notifications Settings");
        menu.getMenu().add(0, 14, 14, "Data & Storage");
        menu.getMenu().add(0, 15, 15, "Sessions / Devices");
        menu.getMenu().add(0, 16, 16, "Call History");
        menu.getMenu().add(0, 17, 17, "Language");
        menu.getMenu().add(0, 18, 18, "Re-seed Placeholder Data");

        menu.setOnMenuItemClickListener(item -> {
            BaseFragment target = null;
            switch (item.getItemId()) {
                case 1:
                    target = createLoginPage(LoginActivity.VIEW_PHONE_INPUT_SHOWCASE);
                    break;
                case 2:
                    target = createLoginPage(LoginActivity.VIEW_CODE_SMS_SHOWCASE);
                    break;
                case 3:
                    target = createLoginPage(LoginActivity.VIEW_PASSWORD_SHOWCASE);
                    break;
                case 4:
                    target = createLoginPage(LoginActivity.VIEW_REGISTER_SHOWCASE);
                    break;
                case 5:
                    activateOfflineAccount(account, null, null, null);
                    target = new DialogsActivity(null);
                    break;
                case 6: {
                    activateOfflineAccount(account, null, null, null);
                    Bundle args = new Bundle();
                    args.putLong("user_id", SAMPLE_USER_ALICE_ID);
                    target = new ChatActivity(args);
                    break;
                }
                case 7:
                    activateOfflineAccount(account, null, null, null);
                    target = new ContactsActivity(null);
                    break;
                case 8: {
                    activateOfflineAccount(account, null, null, null);
                    Bundle args = new Bundle();
                    args.putLong("user_id", UserConfig.getInstance(account).getClientUserId());
                    target = new ProfileActivity(args);
                    break;
                }
                case 9:
                    activateOfflineAccount(account, null, null, null);
                    target = new SettingsActivity();
                    break;
                case 10:
                    activateOfflineAccount(account, null, null, null);
                    target = new CGPreferencesEntry();
                    break;
                case 11:
                    activateOfflineAccount(account, null, null, null);
                    target = new ThemeActivity(ThemeActivity.THEME_TYPE_BASIC);
                    break;
                case 12:
                    activateOfflineAccount(account, null, null, null);
                    target = new PrivacySettingsActivity();
                    break;
                case 13:
                    activateOfflineAccount(account, null, null, null);
                    target = new NotificationsSettingsActivity();
                    break;
                case 14:
                    activateOfflineAccount(account, null, null, null);
                    target = new DataSettingsActivity();
                    break;
                case 15:
                    activateOfflineAccount(account, null, null, null);
                    target = new SessionsActivity(0);
                    break;
                case 16:
                    activateOfflineAccount(account, null, null, null);
                    target = new CallLogActivity();
                    break;
                case 17:
                    activateOfflineAccount(account, null, null, null);
                    target = new LanguageSelectActivity();
                    break;
                case 18:
                    seededAccounts[account] = false;
                    activateOfflineAccount(account, null, null, null);
                    Toast.makeText(activity, "Placeholder data refreshed", Toast.LENGTH_SHORT).show();
                    return true;
                default:
                    return false;
            }
            if (target != null) {
                activity.presentFragment(target);
            }
            return true;
        });
        menu.show();
    }

    private static LoginActivity createLoginPage(int viewNum) {
        Bundle args = new Bundle();
        args.putInt("ui_showcase_page", viewNum);
        args.putString("phone", "+1 555 010 0001");
        args.putString("phoneFormated", "15550100001");
        args.putString("phoneHash", "showcase_hash");
        args.putInt("length", 5);
        return LoginActivity.createShowcaseLogin(args);
    }
}
