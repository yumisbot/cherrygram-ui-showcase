package uz.unnarsx.cherrygram.camera.roundvideo;

import androidx.annotation.Nullable;

import uz.unnarsx.cherrygram.camera.CameraXController;

public class VideoMessagesHelper {
    public static final float CIRCLE_MIN_FIT_SCALE = 0.5f;
    public static final int CIRCLE_MIN_TOP_MARGIN_DP = 16;
    public static final int ZOOM_SLIDER_MIN_GAP_DP = 8;

    @Nullable
    public CameraXController cameraXController;

    public VideoMessagesHelper() {}

    public void checkFlash(@Nullable Object view) {}
    public boolean createFlashConfigurator(@Nullable Object view) { return false; }
    public static boolean isCamera60Fps() { return false; }
    public void prepareCameraSwitch(@Nullable Object view) {}
    public void showExposureControls(@Nullable Object view) {}
    public void showExposureControls(@Nullable Object view, boolean show) {}
}
