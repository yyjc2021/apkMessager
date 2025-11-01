package p000X;

import java.util.Collections;

/* renamed from: X.HBf, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36011HBf implements Runnable {
    public static final String __redex_internal_original_name = "OpenIDAuth$5$1";
    public final /* synthetic */ C35958H8w A00;
    public final /* synthetic */ String A01;

    public RunnableC36011HBf(C35958H8w c35958H8w, String str) {
        this.A00 = c35958H8w;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        C35958H8w c35958H8w = this.A00;
        boolean z = c35958H8w.A02;
        NNZ nnz = (NNZ) c35958H8w.A00;
        if (z) {
            ((NPK) nnz.A04.get()).A0E(EnumC46611MHt.A1t, nnz.A0G);
        }
        if (nnz.A09.AH9(NNZ.A01(nnz, AnonymousClass001.A0v(Collections.singleton(this.A01))))) {
            return;
        }
        nnz.A09.CI9(2132024880);
    }
}
