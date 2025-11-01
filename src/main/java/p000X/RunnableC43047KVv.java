package p000X;

import android.app.Activity;
import android.view.View;
import android.view.Window;

/* renamed from: X.KVv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43047KVv implements Runnable {
    public static final String __redex_internal_original_name = "AvatarImmersiveViewController$enableOrDisableImmersiveView$1$1";
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ JPU A01;
    public final /* synthetic */ boolean A02;

    public RunnableC43047KVv(Activity activity, JPU jpu, boolean z) {
        this.A01 = jpu;
        this.A00 = activity;
        this.A02 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JPU jpu = this.A01;
        if (!jpu.A01) {
            jpu.A01 = true;
            Activity activity = this.A00;
            Window window = activity.getWindow();
            if (window != null) {
                C11670Vf c11670Vf = new C11670Vf(window.getDecorView(), window);
                boolean zA1P = AnonymousClass001.A1P(AbstractC165617oR.A0A(activity).uiMode & 48, 32);
                c11670Vf.A01(zA1P);
                c11670Vf.A02(zA1P);
            }
        }
        boolean z = jpu.A00;
        boolean z2 = this.A02;
        if (z != z2) {
            jpu.A00 = z2;
            Activity activity2 = this.A00;
            Window window2 = activity2.getWindow();
            if (window2 != null) {
                C0Kh.A00(window2, !z2);
            }
            View viewA0B = ECF.A0B(activity2);
            if (viewA0B != null) {
                C0B9.A00(viewA0B, new C27947DFv(activity2, z2));
            }
        }
    }
}
