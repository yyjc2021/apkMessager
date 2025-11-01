package p000X;

import android.view.ViewManager;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import java.util.SortedMap;
import java.util.TreeMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.O7p, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC49995O7p implements Runnable {
    public static final String __redex_internal_original_name = "SadDataOverlayController$showOverlay$1";
    public final /* synthetic */ C48378N0w A00;

    public RunnableC49995O7p(C48378N0w c48378N0w) {
        this.A00 = c48378N0w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        M0Z m0z;
        C48378N0w c48378N0w = this.A00;
        WeakReference weakReferenceA1C = c48378N0w.A00;
        if (weakReferenceA1C == null || weakReferenceA1C.get() == null) {
            M0Z m0z2 = new M0Z(c48378N0w.A01, null, 0);
            C08540Fu c08540FuA0E = C05A.A0E();
            C24750yX.A0G(c08540FuA0E, 0);
            m0z2.A00 = new TreeMap(c08540FuA0E);
            m0z2.setOrientation(0);
            M0Z.A00(m0z2);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2038, 24, -3);
            layoutParams.gravity = 49;
            ((ViewManager) C273418w.A0D(c48378N0w.A05)).addView(m0z2, layoutParams);
            weakReferenceA1C = AbstractC93734aB.A1C(m0z2);
            c48378N0w.A00 = weakReferenceA1C;
        }
        if (weakReferenceA1C == null || (m0z = (M0Z) weakReferenceA1C.get()) == null) {
            return;
        }
        SortedMap sortedMap = c48378N0w.A07;
        C24750yX.A0G(sortedMap, 0);
        SortedMap sortedMap2 = m0z.A00;
        sortedMap2.clear();
        sortedMap2.putAll(sortedMap);
        M0Z.A00(m0z);
    }
}
