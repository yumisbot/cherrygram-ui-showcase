package uz.unnarsx.cherrygram.camera;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.Size;

import androidx.annotation.Nullable;
import androidx.core.util.Consumer;

import org.telegram.messenger.camera.CameraSize;

public class CameraXDualSource {
    public static class Session {
        @Nullable
        public CameraSize getDisplaySize() { return null; }
        @Nullable
        public Size getResolution() { return null; }
        public void release() {}
    }

    public CameraXDualSource() {}
    public CameraXDualSource(Context context) {}

    public static boolean isDualSupported(Context context) { return false; }

    public void setMainFront(boolean front) {}

    @Nullable
    public Session open(boolean front, SurfaceTexture surfaceTexture, Consumer<Session> onSizeChanged) {
        return null;
    }

    @Nullable
    public CameraSize estimateDisplaySize(boolean front) { return null; }

    public void release() {}
}
