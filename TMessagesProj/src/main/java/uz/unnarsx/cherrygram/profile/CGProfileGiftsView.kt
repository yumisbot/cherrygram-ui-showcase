package uz.unnarsx.cherrygram.profile

import android.content.Context
import android.view.View
import org.telegram.ui.ActionBar.Theme

class CGProfileGiftsView(
    context: Context,
    account: Int,
    dialogId: Long,
    avatarContainer: Any?,
    avatarImage: Any?,
    resourceProvider: Theme.ResourcesProvider?
) : View(context) {
    fun isInCarouselZoneOnScreen(rawX: Float, rawY: Float): Boolean = false
}
