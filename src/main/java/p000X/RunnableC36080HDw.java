package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.HDw, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36080HDw implements Runnable {
    public static final String __redex_internal_original_name = "MontageOmnistoreComponent$onCollectionAvailable$runnable$1";
    public final /* synthetic */ C21C A00;
    public final /* synthetic */ C34675GdT A01;
    public final /* synthetic */ C59622nB A02;

    public RunnableC36080HDw(C21C c21c, C34675GdT c34675GdT, C59622nB c59622nB) {
        this.A00 = c21c;
        this.A01 = c34675GdT;
        this.A02 = c59622nB;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        C02M.A05("MontageOmnistoreComponent:onCollectionAvailable:load", -687744527);
        try {
            try {
                Object obj = this.A00.A00;
                synchronized (obj) {
                }
                C34675GdT c34675GdT = this.A01;
                ImmutableList immutableListA00 = c34675GdT.A09.A00(C0RG.A00);
                synchronized (((C21C) c34675GdT.A03.get()).A00) {
                }
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                C4GG c4ggA0e = C18N.A0e(immutableListA00);
                while (c4ggA0e.hasNext()) {
                    C32982Fgf c32982Fgf = (C32982Fgf) c4ggA0e.next();
                    C24750yX.A0F(c32982Fgf);
                    builderA0x.add((Object) Long.valueOf(C34675GdT.A00(c34675GdT, c32982Fgf).A00));
                }
                c34675GdT.A0A.A00 = C0RG.A01;
                ((C476427v) C273418w.A0D(c34675GdT.A07)).A03(new C158537c7());
                synchronized (obj) {
                }
                this.A02.A09.set(false);
                i = -1471564621;
            } catch (Exception e) {
                C59622nB c59622nB = this.A02;
                C273418w.A06(c59622nB.A03).softReport(C59622nB.A0D, C18M.A00(1936), e);
                synchronized (this.A00.A00) {
                    c59622nB.A09.set(false);
                    i = -29066885;
                }
            }
            C02M.A00(i);
        } catch (Throwable th) {
            this.A02.A09.set(false);
            C02M.A00(959416616);
            throw th;
        }
    }
}
