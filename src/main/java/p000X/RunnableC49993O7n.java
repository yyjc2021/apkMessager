package p000X;

import java.lang.ref.WeakReference;
import java.util.SortedMap;

/* renamed from: X.O7n, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC49993O7n implements Runnable {
    public static final String __redex_internal_original_name = "PerfOverlayController$showOverlayIfNecessary$1";
    public final /* synthetic */ C104954w8 A00;

    public RunnableC49993O7n(C104954w8 c104954w8) {
        this.A00 = c104954w8;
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
        SortedMap sortedMap = c104954w8.A07;
        C24750yX.A0G(sortedMap, 0);
        SortedMap sortedMap2 = m0d.A00;
        sortedMap2.clear();
        sortedMap2.putAll(sortedMap);
        M0d.A00(m0d);
    }
}
