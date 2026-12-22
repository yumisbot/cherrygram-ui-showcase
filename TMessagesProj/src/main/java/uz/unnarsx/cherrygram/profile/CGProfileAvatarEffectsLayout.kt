package uz.unnarsx.cherrygram.profile

import android.content.Context
import android.graphics.Canvas
import android.view.MotionEvent
import android.view.View
import android.widget.FrameLayout

open class CGProfileAvatarEffectsLayout(context: Context) : FrameLayout(context) {
    fun interface OnMusicPlayingListener {
        fun onMusicPlaying(playing: Boolean)
    }

    fun applyPatternPulse(canvas: Canvas?, view: View?) {}

    fun dispatchGiftTouch(ev: MotionEvent?): Boolean = false

    fun setGiftsView(
        account: Int,
        giftsView: Any?,
        avatarGooey: Any?,
        avatarContainer: Any?,
        storyView: Any?,
        topView: Any?,
        onMusicPlaying: OnMusicPlayingListener?
    ) {}

    fun setStoryRingDim(dim: Float) {}
}
