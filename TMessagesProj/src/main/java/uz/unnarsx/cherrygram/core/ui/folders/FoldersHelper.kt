package uz.unnarsx.cherrygram.core.ui.folders

import android.content.Context
import android.view.View
import org.telegram.ui.ActionBar.Theme
import org.telegram.ui.DialogsActivity

object FoldersHelper {
    fun moveFoldersToBottom(): Boolean = false

    fun setupFilterTabs(
        context: Context?,
        contentView: Any?,
        filterTabsView: Any?,
        resourceProvider: Theme.ResourcesProvider?,
        liquidGlassFactory: Any?,
        fadeFactory: Any?,
        onlySelect: Boolean
    ) {}

    fun getBulletinBottomOffset(activity: DialogsActivity?): Int = 0

    fun getFloatingButtonsOffset(filterTabsView: View?): Float = 0f

    fun updateFoldersOffset(activity: DialogsActivity?, onlySelect: Boolean) {}

    fun blur3_InvalidateBlur(
        activity: DialogsActivity?,
        capture: Any?,
        positionActionBar: Any?,
        positionFolders: Any?,
        positionMainTabs: Any?,
        positions: Any?,
        noiseSuppressor: Any?
    ) {}
}
