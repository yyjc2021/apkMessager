package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.view.WindowInsets;
import android.view.WindowManager;

/* renamed from: X.1qP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC40801qP {
    public static final Rect A00(Context context) {
        Rect bounds = ((WindowManager) context.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getBounds();
        C24750yX.A0C(bounds);
        return bounds;
    }

    public static final C0A1 A01(Context context) {
        WindowInsets windowInsets = ((WindowManager) context.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getWindowInsets();
        C24750yX.A0C(windowInsets);
        return C0A1.A01(null, windowInsets);
    }

    public static final C40821qR A02(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
        C0A1 c0a1A01 = C0A1.A01(null, windowManager.getCurrentWindowMetrics().getWindowInsets());
        Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
        C24750yX.A0C(bounds);
        C24750yX.A0G(c0a1A01, 2);
        return new C40821qR(c0a1A01, new C40811qQ(bounds));
    }
}
