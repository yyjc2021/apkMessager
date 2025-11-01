package p000X;

import android.widget.LinearLayout;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class OB3 implements Runnable {
    public static final String __redex_internal_original_name = "PerfOverlayController$addPerfMetric$1";
    public final /* synthetic */ C104954w8 A00;
    public final /* synthetic */ C23943BRu A01;

    public OB3(C104954w8 c104954w8, C23943BRu c23943BRu) {
        this.A00 = c104954w8;
        this.A01 = c23943BRu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        M0d m0d;
        C104954w8 c104954w8 = this.A00;
        C104954w8.A00(c104954w8);
        WeakReference weakReference = c104954w8.A00;
        if (weakReference == null || (m0d = (M0d) weakReference.get()) == null) {
            return;
        }
        String str = this.A01.A02;
        C24750yX.A0G(str, 0);
        if (m0d.A00.get(str) == null) {
            m0d.A00.put(str, "");
            C46429M0a c46429M0a = new C46429M0a(AbstractC93734aB.A0B(m0d));
            LinearLayout.LayoutParams layoutParamsA0X = AbstractC36438HSt.A0X();
            layoutParamsA0X.gravity = 8388613;
            m0d.addView(c46429M0a, layoutParamsA0X);
            M0d.A01(m0d);
        }
    }
}
