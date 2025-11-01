package p000X;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.view.WindowManager;

/* renamed from: X.AuN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC22950AuN {
    public static final int A00(Context context) {
        Object systemService = context.getSystemService("window");
        if (systemService == null) {
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            throw C0RU.createAndThrow();
        }
        WindowManager windowManager = (WindowManager) systemService;
        if (Build.VERSION.SDK_INT >= 30) {
            return windowManager.getCurrentWindowMetrics().getBounds().height();
        }
        Point point = new Point();
        windowManager.getDefaultDisplay().getRealSize(point);
        return point.y;
    }
}
