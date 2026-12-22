package org.telegram.utils.recorder.round;

import android.content.Context;
import android.view.TextureView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import uz.unnarsx.cherrygram.camera.CameraXController;
import uz.unnarsx.cherrygram.camera.CherryZoomSliderView;

class RoundVideoCameraXController extends RoundVideoCameraController {
    RoundVideoCameraXController(
            @NonNull Context context,
            @NonNull TextureView previewView,
            @NonNull RoundVideoSession.OutputResolution outputResolution,
            int videoBitrate,
            @NonNull RoundVideoSession.CameraResolution cameraResolution,
            @NonNull RoundVideoSession.FrameRate frameRate,
            boolean compositionEnabled,
            @NonNull RoundVideoDiagnostics diagnostics,
            @NonNull Callback callback
    ) {
        super(context, previewView, outputResolution, videoBitrate, cameraResolution, frameRate, compositionEnabled, diagnostics, callback);
    }

    @Nullable
    CherryZoomSliderView.ZoomController getZoomController() { return null; }

    @Nullable
    CameraXController getCameraXController() { return null; }

    void focusToPoint(float x, float y) {}
}
