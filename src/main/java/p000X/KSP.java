package p000X;

import java.util.Iterator;

/* loaded from: classes8.dex */
public final class KSP implements Runnable {
    public static final String __redex_internal_original_name = "NTActionList$1";
    public final /* synthetic */ C38851IbJ A00;

    public KSP(C38851IbJ c38851IbJ) {
        this.A00 = c38851IbJ;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = this.A00.A00.iterator();
        while (it.hasNext()) {
            ((AbstractC41993JtO) it.next()).A06();
        }
    }
}
