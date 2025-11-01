package p000X;

import android.app.Activity;
import android.view.ViewManager;
import android.view.ViewTreeObserver;
import android.view.Window;

/* renamed from: X.246 */
/* loaded from: classes2.dex */
public final class AnonymousClass246 {
    public ViewTreeObserver.OnDrawListener A00;
    public C78193kC A01;
    public final C273418w A03 = C273518x.A00(16795);
    public final C273418w A02 = C273518x.A00(65663);

    public static final void A00(Activity activity, AnonymousClass246 anonymousClass246) {
        C78193kC c78193kC;
        ViewManager viewManager = (ViewManager) activity.getSystemService("window");
        if (viewManager != null && (c78193kC = anonymousClass246.A01) != null) {
            viewManager.removeView(c78193kC);
        }
        anonymousClass246.A01 = null;
        if (anonymousClass246.A00 != null) {
            Window window = activity.getWindow();
            C24750yX.A0C(window);
            window.getDecorView().getViewTreeObserver().removeOnDrawListener(anonymousClass246.A00);
            anonymousClass246.A00 = null;
        }
    }
}
