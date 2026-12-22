package uz.unnarsx.cherrygram.chats.ui

import android.app.Activity
import android.view.Window

object WindowBlurHelper {
    @JvmStatic
    fun hideStatusBar(window: Window?, hide: Boolean) {}

    @JvmStatic
    @JvmOverloads
    fun setWindowBlur(
        activity: Activity?,
        enable: Boolean,
        dim: Boolean = false,
        radiusDp: Float = 0f,
        alpha: Float = 0f
    ) {}
}
