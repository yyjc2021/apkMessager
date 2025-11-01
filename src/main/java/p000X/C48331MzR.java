package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.MzR */
/* loaded from: classes9.dex */
public final class C48331MzR {
    public final LND A02 = new LND();
    public final C0M4 A00 = C271818c.A00(16816);
    public final C0M4 A01 = C271918d.A00(131421);

    public void A00(NMA nma) {
        if (nma != null) {
            C55872ea c55872ea = (C55872ea) this.A00.get();
            synchronized (c55872ea) {
                C672332t c672332t = c55872ea.A02;
                if ((c672332t != null && c672332t.A0O) || ((c672332t = c55872ea.A00) != null && c672332t.A0O)) {
                    c672332t.A0P = true;
                }
            }
            LN8 ln8 = new LN8("is_open_application");
            ln8.A00 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (nma.A03 != null) {
                synchronized (nma) {
                    nma.A02.put("is_open_application", ln8);
                }
            }
        }
    }
}
