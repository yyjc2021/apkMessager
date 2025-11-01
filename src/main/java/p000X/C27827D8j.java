package p000X;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;

/* renamed from: X.D8j, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27827D8j {
    public static final C27827D8j A00 = new C27827D8j();

    public static final int A00(Context context) {
        Object systemService = context.getSystemService("window");
        if (systemService == null) {
            throw AnonymousClass001.A0O();
        }
        WindowManager windowManager = (WindowManager) systemService;
        if (Build.VERSION.SDK_INT >= 30) {
            WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
            C24750yX.A0C(currentWindowMetrics);
            return currentWindowMetrics.getBounds().width();
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    public final int A01(Context context) {
        int iHeight;
        int i;
        Object systemService = context.getSystemService("window");
        if (systemService == null) {
            throw AnonymousClass001.A0O();
        }
        WindowManager windowManager = (WindowManager) systemService;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
            C24750yX.A0C(currentWindowMetrics);
            iHeight = currentWindowMetrics.getBounds().height();
            if (i2 >= 35 && context.getApplicationInfo().targetSdkVersion >= 35) {
                Object systemService2 = context.getSystemService("window");
                C24750yX.A0K(systemService2, "null cannot be cast to non-null type android.view.WindowManager");
                WindowInsets windowInsets = ((WindowManager) systemService2).getCurrentWindowMetrics().getWindowInsets();
                C24750yX.A0C(windowInsets);
                i = windowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom + windowInsets.getInsets(windowInsets.getInsets(WindowInsets.Type.statusBars()).top > 0 ? WindowInsets.Type.statusBars() : WindowInsets.Type.displayCutout()).top;
            }
            return iHeight - i;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        iHeight = displayMetrics.heightPixels;
        i = 0;
        return iHeight - i;
    }
}
