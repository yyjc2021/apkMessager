package p000X;

import android.widget.LinearLayout;
import java.lang.ref.WeakReference;
import java.util.SortedMap;

/* loaded from: classes9.dex */
public final class ODI implements Runnable {
    public static final String __redex_internal_original_name = "ConnectionOverlayController$handleMetricValue$1";
    public final /* synthetic */ C48705NLs A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    public ODI(C48705NLs c48705NLs, String str, String str2) {
        this.A00 = c48705NLs;
        this.A01 = str;
        this.A02 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        M0Y m0y;
        C48705NLs c48705NLs = this.A00;
        C48705NLs.A00(c48705NLs);
        String str = this.A01;
        String str2 = this.A02;
        WeakReference weakReference = c48705NLs.A00;
        if (weakReference == null || (m0y = (M0Y) weakReference.get()) == null) {
            return;
        }
        SortedMap sortedMap = m0y.A00;
        if (sortedMap.containsKey(str)) {
            sortedMap.put(str, str2);
            C46430M0b c46430M0b = (C46430M0b) m0y.findViewWithTag(str);
            if (c46430M0b != null) {
                c46430M0b.A00(str2);
                return;
            }
            return;
        }
        m0y.A00.put(str, str2);
        C46430M0b c46430M0b2 = new C46430M0b(AbstractC93734aB.A0B(m0y));
        LinearLayout.LayoutParams layoutParamsA0X = AbstractC36438HSt.A0X();
        layoutParamsA0X.gravity = 8388613;
        m0y.addView(c46430M0b2, layoutParamsA0X);
        M0Y.A00(m0y);
    }
}
