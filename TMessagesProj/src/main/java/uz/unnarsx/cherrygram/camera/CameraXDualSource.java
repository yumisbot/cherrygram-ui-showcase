package uz.unnarsx.cherrygram.camera;

import android.content.Context;
import android.graphics.SurfaceTexture;

import androidx.annotation.Nullable;
import androidx.core.util.Consumer;

import org.telegram.messenger.camera.CameraSessionWrapper;
import org.telegram.messenger.camera.Size;

public class CameraXDualSource {
    public static class Session extends CameraSessionWrapper {
        @Nullable
        public Size getDisplaySize() { return null; }
        @Nullable
        public android.util.Size getResolution() { return null; }
        public void release() {}
    }

    public CameraXDualSource() {}
    public CameraXDualSource(Context context) {}
    public CameraXDualSource(Context context, boolean front) {}

    public static boolean isDualSupported(Context context) { return false; }

    @Nullable
    public static Size estimateDisplaySize() { return null; }

    @Nullable
    public Size estimateDisplaySize(boolean front) { return null; }

    public void setMainFront(boolean front) {}

    @Nullable
    public Session open(boolean front, SurfaceTexture surfaceTexture, Consumer<Session> onSizeChanged) {
        return null;
    }

    @Nullable
    public CameraXController getController() { return null; }

    public void setOnMainCameraChanged(@Nullable Runnable cb) {}

    public float getMainExposureValue() { return 0.5f; }

    public void setOnError(@Nullable Runnable cb) {}

    public void release() {}
}
