package p000X;

import android.app.Activity;
import android.os.Build;
import android.view.Window;

/* renamed from: X.KVp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43041KVp implements Runnable {
    public static final String __redex_internal_original_name = "ImmersiveViewController$enableOrDisableImmersiveViewOld$1$1";
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ J7N A01;
    public final /* synthetic */ boolean A02;

    public RunnableC43041KVp(Activity activity, J7N j7n, boolean z) {
        this.A02 = z;
        this.A00 = activity;
        this.A01 = j7n;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.A02;
        Activity activity = this.A00;
        Window window = activity.getWindow();
        if (!z) {
            C24750yX.A0C(window);
            C43411vV.A03(window, JCU.A00(activity, C41611rx.A00));
            return;
        }
        window.clearFlags(67108864);
        AbstractC22355AkG.A0B(activity).setSystemUiVisibility(1280);
        activity.getWindow().addFlags(Integer.MIN_VALUE);
        activity.getWindow().setStatusBarColor(0);
        if (Build.VERSION.SDK_INT >= 29) {
            activity.getWindow().setNavigationBarContrastEnforced(false);
        }
        new C11670Vf(AbstractC22355AkG.A0B(activity), activity.getWindow()).A02(JCU.A00(activity, C41611rx.A00));
    }
}
