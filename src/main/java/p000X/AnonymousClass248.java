package p000X;

import android.app.Activity;
import android.view.View;
import android.view.ViewManager;
import android.view.WindowManager;

/* renamed from: X.248, reason: invalid class name */
/* loaded from: classes2.dex */
public final class AnonymousClass248 {
    public View A00;

    public static final void A00(Activity activity, AnonymousClass248 anonymousClass248) {
        ViewManager viewManager;
        if (anonymousClass248.A00 != null) {
            Object systemService = activity.getSystemService("window");
            if (!(systemService instanceof WindowManager) || (viewManager = (ViewManager) systemService) == null) {
                return;
            }
            viewManager.removeView(anonymousClass248.A00);
            anonymousClass248.A00 = null;
        }
    }
}
