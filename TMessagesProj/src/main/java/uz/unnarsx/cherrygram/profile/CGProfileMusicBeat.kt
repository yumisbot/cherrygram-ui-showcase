package uz.unnarsx.cherrygram.profile

import java.nio.ByteBuffer

class CGProfileMusicBeat {
    companion object {
        const val DISPATCH_DELAY_MS: Long = 0L

        @JvmStatic
        fun hasListeners(): Boolean = false

        @JvmStatic
        fun dispatch(beat: Float) {}
    }

    fun configure(sampleRateHz: Int, channelCount: Int, encoding: Int) {}

    fun consume(buffer: ByteBuffer?): Float = -1f
}
