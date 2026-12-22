package uz.unnarsx.cherrygram.preferences.tabs;

import android.content.Context;
import android.widget.FrameLayout;

import androidx.annotation.Nullable;

import org.telegram.ui.ActionBar.Theme;

import java.util.ArrayList;

public class MainTabsPreviewCell extends FrameLayout {
    public MainTabsPreviewCell(Context context) {
        super(context);
    }

    public void setEditMode(boolean editMode) {}

    public void setOnTabsChangedListener(@Nullable Runnable listener) {}

    public void setTabs(
            @Nullable ArrayList<?> tabs,
            @Nullable Context context,
            @Nullable Theme.ResourcesProvider resourceProvider,
            int account,
            boolean a,
            boolean b
    ) {}
}
