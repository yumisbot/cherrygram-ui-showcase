package uz.unnarsx.cherrygram.camera;

import android.content.Context;
import android.util.Range;

import androidx.annotation.IntDef;
import androidx.annotation.Nullable;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.MeteringPointFactory;
import androidx.camera.core.Preview;
import androidx.core.util.Consumer;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;

import org.telegram.messenger.camera.Size;

import java.io.File;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class CameraXController implements CherryZoomSliderView.ZoomController {
    public static final int CAMERA_NONE = 0;
    public static final int CAMERA_NIGHT = 1;
    public static final int CAMERA_AUTO = 2;
    public static final int CAMERA_HDR = 3;
    public static final int CAMERA_WIDE = 4;
    public static final int CAMERA_ASPECT_RATIO_SELECTOR = 5;

    @Retention(RetentionPolicy.SOURCE)
    @IntDef({CAMERA_NONE, CAMERA_NIGHT, CAMERA_AUTO, CAMERA_HDR, CAMERA_WIDE, CAMERA_ASPECT_RATIO_SELECTOR})
    public @interface EffectFacing {}

    public interface LensSwitchListener {
        void onLensSwitchStarted(boolean ultraWide);
        void onLensSettled();
    }

    public static class CameraLifecycle implements LifecycleOwner {
        private final LifecycleRegistry registry = new LifecycleRegistry(this);
        private boolean destroyed;

        public void start() { registry.setCurrentState(Lifecycle.State.STARTED); }
        public void pause() { registry.setCurrentState(Lifecycle.State.CREATED); }
        public void stop() {
            destroyed = true;
            registry.setCurrentState(Lifecycle.State.DESTROYED);
        }
        public boolean isDestroyed() { return destroyed; }

        @Override
        public Lifecycle getLifecycle() { return registry; }
    }

    private boolean frontFace;
    private int cameraEffect = CAMERA_NONE;
    private float zoomRatio = 1f;

    public CameraXController() {}

    public CameraXController(CameraLifecycle lifecycle, MeteringPointFactory factory, Preview.SurfaceProvider provider) {}

    public void setUltraWideStartAllowed(boolean allowed) {}
    public void setOnLensSwitchStarted(Runnable cb) {}
    public void setOnLensSettled(Runnable cb) {}
    public void addLensSwitchListener(LensSwitchListener listener) {}
    public void removeLensSwitchListener(LensSwitchListener listener) {}

    public void setFrontFace(boolean frontFace) { this.frontFace = frontFace; }
    public boolean isFrontface() { return frontFace; }
    public void setCameraEffect(@EffectFacing int effect) { this.cameraEffect = effect; }
    @EffectFacing
    public int getCameraEffect() { return cameraEffect; }

    public void initCamera(Context context, boolean frontFace, Runnable onReady) {}
    public void initCamera(Context context, boolean frontFace, Consumer<Object> onStream) {}
    public void closeCamera() {}
    public void release() {}
    public void bindUseCasesKeepingZoom() {}
    public void detachPreviewOutput() {}

    public boolean isInitiated() { return false; }
    public boolean isCameraReady() { return false; }
    public boolean isPreviewing() { return false; }
    public boolean hasFrontFaceCamera() { return false; }
    public boolean hasGoodCamera() { return false; }
    public static boolean hasGoodCamera(Context context) { return false; }

    public boolean isAvailableAutoMode() { return false; }
    public boolean isAvailableHdrMode() { return false; }
    public boolean isAvailableNightMode() { return false; }
    public boolean isAvailableWideMode() { return false; }
    public boolean isExposureCompensationSupported() { return false; }
    public boolean isFlashAvailable() { return false; }
    public void setExposureCompensation(float value) {}

    public float getZoomRatio() { return zoomRatio; }
    public float getMaxZoomRatio() { return 1f; }
    public Range<Float> getZoomRatioRange() { return new Range<>(1f, 1f); }
    public static Range<Float> getZoomRatioRange(@Nullable CameraInfo info) { return new Range<>(1f, 1f); }
    public void setZoomRatio(float ratio) { this.zoomRatio = ratio; }
    public void setZoom(float ratio) { this.zoomRatio = ratio; }
    public float resetZoom() {
        this.zoomRatio = 1f;
        return 1f;
    }

    public int getCurrentFlashMode() { return ImageCapture.FLASH_MODE_OFF; }
    public int setNextFlashMode() { return ImageCapture.FLASH_MODE_OFF; }
    public void setTorchEnabled(boolean enabled) {}
    public void switchCamera() { frontFace = !frontFace; }
    public void focusToPoint(int x, int y) {}
    public void focusToPoint(int x, int y, boolean autoFocus) {}
    public void setCaptureRotation(int rotation) {}
    public void setPreviewRotation(int rotation) {}

    @Nullable
    public Size getPreviewSize() { return null; }

    public void takePicture(File file, Runnable onDone) {}
    public void takePicture(File file, boolean mirrored, Runnable onDone) {}
    public void recordVideo(File file, boolean mirrored, Object onStop) {}
    public void stopVideoRecording() {}
    public void stopVideoRecording(boolean abandon) {}
}
