package uz.unnarsx.cherrygram.profile

import android.content.Context
import org.telegram.ui.ActionBar.Theme
import org.telegram.ui.ProfileActivity
import org.telegram.ui.Stars.ProfileGiftsView

class CGProfileGiftsView(
    context: Context,
    account: Int,
    dialogId: Long,
    avatarContainer: android.view.View,
    avatarImage: ProfileActivity.AvatarImageView,
    resourceProvider: Theme.ResourcesProvider?
) : ProfileGiftsView(context, account, dialogId, avatarContainer, avatarImage, resourceProvider) {
    fun isInCarouselZoneOnScreen(rawX: Float, rawY: Float): Boolean = false
}
