package p000X;

import android.widget.LinearLayout;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class OB2 implements Runnable {
    public static final String __redex_internal_original_name = "ConnectionOverlayController$addMetric$1";
    public final /* synthetic */ C48705NLs A00;
    public final /* synthetic */ String A01;

    public OB2(C48705NLs c48705NLs, String str) {
        this.A00 = c48705NLs;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        M0Y m0y;
        C48705NLs c48705NLs = this.A00;
        C48705NLs.A00(c48705NLs);
        WeakReference weakReference = c48705NLs.A00;
        if (weakReference == null || (m0y = (M0Y) weakReference.get()) == null) {
            return;
        }
        String str = this.A01;
        if (m0y.A00.get(str) == null) {
            m0y.A00.put(str, "");
            C46430M0b c46430M0b = new C46430M0b(AbstractC93734aB.A0B(m0y));
            LinearLayout.LayoutParams layoutParamsA0X = AbstractC36438HSt.A0X();
            layoutParamsA0X.gravity = 8388613;
            m0y.addView(c46430M0b, layoutParamsA0X);
            M0Y.A00(m0y);
        }
    }
}
