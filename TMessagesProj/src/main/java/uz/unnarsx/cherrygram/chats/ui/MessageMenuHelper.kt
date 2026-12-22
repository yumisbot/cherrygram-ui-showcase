package uz.unnarsx.cherrygram.chats.ui

import android.app.Activity
import android.content.Context
import android.graphics.Canvas
import android.view.MotionEvent
import android.view.View
import android.widget.LinearLayout
import org.telegram.messenger.MessageObject
import org.telegram.ui.ActionBar.Theme

class MessageMenuHelper {
    companion object {
        const val LONG_PRESS_DURATION: Long = 300L

        private val instance = MessageMenuHelper()

        @JvmStatic
        fun getInstance(account: Int): MessageMenuHelper = instance

        @JvmStatic
        fun isMenuOnRight(view: View?, message: MessageObject?): Boolean = false

        @JvmStatic
        fun useNativeBlur(): Boolean = false

        @JvmStatic
        fun getMessageMenuGapColor(resourceProvider: Theme.ResourcesProvider?): Int = 0
    }

    class MaxHeightLinearLayout(context: Context) : LinearLayout(context) {
        fun setMaxWidth(maxWidth: Int) {}
        fun setMaxHeight(maxHeight: Int) {}
    }

    @JvmOverloads
    fun allowNewMessageMenu(message: MessageObject? = null): Boolean = false

    fun openMenuByLongPress(): Boolean = false

    fun showGap(): Boolean = false

    fun getLongPressDuration(): Long = LONG_PRESS_DURATION

    fun getCloseAnimationDuration(): Long = 150L

    fun createGap(context: Context, resourceProvider: Theme.ResourcesProvider?): View = View(context)

    fun createMenu(
        fragment: Any?,
        view: View?,
        container: Any?,
        reactionsLayout: Any?,
        message: MessageObject?,
        popupLayout: Any?
    ) {}

    @JvmOverloads
    fun hideMessageView(
        view: View?,
        fragment: Any?,
        adapter: Any?,
        activity: Activity?,
        hide: Boolean,
        animated: Boolean = false
    ) {}

    fun checkMenuTextSelectionTap(ev: MotionEvent?): Boolean = false

    fun activatePress(view: View?) {}

    fun releasePress(view: View?) {}

    fun applyPressScale(canvas: Canvas?, view: View?) {}

    fun drawCopyInChat(canvas: Canvas?, view: View?) {}

    fun setMessagePressed(view: View?, pressed: Boolean) {}

    fun runAfterMenuClosed(runnable: Runnable?) {
        runnable?.run()
    }

    fun onChatListTouchEvent(ev: MotionEvent?): Boolean = false

    fun takeChatListCancel(): Boolean = false
}
