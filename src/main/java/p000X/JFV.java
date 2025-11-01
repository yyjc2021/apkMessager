package p000X;

import android.R;
import android.graphics.Insets;
import android.view.Window;
import android.view.WindowInsets;

/* loaded from: classes8.dex */
public abstract class JFV {
    public static final int A00(Window window) {
        WindowInsets rootWindowInsets;
        Insets insets;
        if (window.findViewById(R.id.content) == null || (rootWindowInsets = window.getDecorView().getRootWindowInsets()) == null || (insets = rootWindowInsets.getInsets(7)) == null) {
            return 0;
        }
        return insets.top;
    }
}
