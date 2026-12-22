package uz.unnarsx.cherrygram.camera;

import android.content.Context;
import android.widget.FrameLayout;

import androidx.annotation.Nullable;

import org.telegram.ui.ActionBar.Theme;

public class CherryZoomSliderView extends FrameLayout {
    public interface ZoomController {}

    public interface OnPresetSelectedListener {
        void onPresetSelected(float zoom);
    }

    public CherryZoomSliderView(Context context) {
        super(context);
    }

    public CherryZoomSliderView(Context context, @Nullable Theme.ResourcesProvider resourceProvider, boolean dark) {
        super(context);
    }

    public void bindCamera(@Nullable ZoomController controller) {}
    public void unbindCamera() {}
    public void hideImmediately() {}
    public void collapse() {}
    public void prepareForCameraChange() {}
    public void scaleZoom(float factor) {}
    public void setOnPresetSelectedListener(@Nullable OnPresetSelectedListener listener) {}
    public void setLiquidGlassBackground(@Nullable Object factory, @Nullable Object colorProvider) {}
}
