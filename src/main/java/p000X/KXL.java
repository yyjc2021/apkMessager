package p000X;

import android.view.View;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes8.dex */
public final class KXL implements Runnable {
    public static final String __redex_internal_original_name = "SoftInputDetectorNoDi$onMeasureHeight$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ C131596Hk A02;
    public final /* synthetic */ boolean A03;

    @NeverInline
    public KXL(View view, C131596Hk c131596Hk, int i, boolean z) {
        this.A02 = c131596Hk;
        this.A01 = view;
        this.A00 = i;
        this.A03 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C131596Hk.A01(this.A01, this.A02, this.A00, this.A03);
        } catch (Throwable unused) {
        }
    }
}
