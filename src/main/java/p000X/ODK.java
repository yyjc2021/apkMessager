package p000X;

import android.widget.LinearLayout;
import java.lang.ref.WeakReference;
import java.util.SortedMap;

/* loaded from: classes9.dex */
public final class ODK implements Runnable {
    public static final String __redex_internal_original_name = "PerfOverlayController$handleMetricValue$1";
    public final /* synthetic */ C104954w8 A00;
    public final /* synthetic */ C23943BRu A01;
    public final /* synthetic */ String A02;

    public ODK(C104954w8 c104954w8, C23943BRu c23943BRu, String str) {
        this.A00 = c104954w8;
        this.A01 = c23943BRu;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        M0d m0d;
        C104954w8 c104954w8 = this.A00;
        C104954w8.A00(c104954w8);
        C23943BRu c23943BRu = this.A01;
        String str = this.A02;
        WeakReference weakReference = c104954w8.A00;
        if (weakReference == null || (m0d = (M0d) weakReference.get()) == null) {
            return;
        }
        String str2 = c23943BRu.A02;
        C24750yX.A0G(str2, 0);
        SortedMap sortedMap = m0d.A00;
        if (sortedMap.containsKey(str2)) {
            sortedMap.put(str2, str);
            C46429M0a c46429M0a = (C46429M0a) m0d.findViewWithTag(str2);
            if (c46429M0a != null) {
                c46429M0a.A01.setText(str);
                return;
            }
            return;
        }
        m0d.A00.put(str2, str);
        C46429M0a c46429M0a2 = new C46429M0a(AbstractC93734aB.A0B(m0d));
        LinearLayout.LayoutParams layoutParamsA0X = AbstractC36438HSt.A0X();
        layoutParamsA0X.gravity = 8388613;
        m0d.addView(c46429M0a2, layoutParamsA0X);
        M0d.A01(m0d);
    }
}
