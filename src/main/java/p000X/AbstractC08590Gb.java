package p000X;

import android.app.Activity;
import android.view.View;
import android.view.WindowManager;

/* renamed from: X.0Gb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC08590Gb {
    public static final void A00(Activity activity, View view, boolean z) {
        view.setSystemUiVisibility(1792 | view.getSystemUiVisibility());
        view.setSystemUiVisibility(z ? (-8209) & view.getSystemUiVisibility() : 8208 | view.getSystemUiVisibility());
        activity.getWindowManager().addView(view, new WindowManager.LayoutParams(-1, -1, 1, -2147417832, -2));
    }
}
