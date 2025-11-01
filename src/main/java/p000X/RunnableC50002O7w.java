package p000X;

import java.lang.ref.Reference;
import java.util.Iterator;

/* renamed from: X.O7w, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50002O7w implements Runnable {
    public static final String __redex_internal_original_name = "GeoApiLocationAppStateListener$1";
    public final /* synthetic */ C59512ms A00;

    public RunnableC50002O7w(C59512ms c59512ms) {
        this.A00 = c59512ms;
    }

    @Override // java.lang.Runnable
    public void run() {
        C59512ms c59512ms = this.A00;
        Integer numA01 = C59512ms.A01(c59512ms);
        if (numA01 != C0RG.A00) {
            boolean zA1W = C18O.A1W(numA01, C0RG.A01);
            Iterator it = c59512ms.A03.iterator();
            while (it.hasNext()) {
                NPn nPn = (NPn) ((Reference) it.next()).get();
                if (nPn != null) {
                    synchronized (nPn) {
                        C48202Mvr c48202Mvr = nPn.A02;
                        if (c48202Mvr == null || !c48202Mvr.A09 || !zA1W) {
                            nPn.A0B();
                        }
                    }
                }
            }
        }
    }
}
