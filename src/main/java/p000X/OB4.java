package p000X;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.SortedMap;

/* loaded from: classes9.dex */
public final class OB4 implements Runnable {
    public static final String __redex_internal_original_name = "PerfOverlayController$removePerfMetric$1";
    public final /* synthetic */ C104954w8 A00;
    public final /* synthetic */ C23943BRu A01;

    public OB4(C104954w8 c104954w8, C23943BRu c23943BRu) {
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
        SortedMap sortedMap = m0d.A00;
        if (sortedMap.get(str) != null) {
            sortedMap.remove(str);
            View viewFindViewWithTag = m0d.findViewWithTag(str);
            if (viewFindViewWithTag != null) {
                m0d.removeView(viewFindViewWithTag);
            }
        }
    }
}
