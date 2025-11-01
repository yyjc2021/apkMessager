package p000X;

/* renamed from: X.MyL */
/* loaded from: classes9.dex */
public final class C48268MyL {
    public final C273418w A00 = C273518x.A00(65723);

    public final void A00(String str) {
        C35291fi c35291fiA08 = ECH.A08(this.A00);
        if (LNU.A00 == null) {
            synchronized (LNU.class) {
                if (LNU.A00 == null) {
                    LNU.A00 = new LNU(c35291fiA08);
                }
            }
        }
        AbstractC62122ri abstractC62122riA0G = ECF.A0G(LNU.A00, C18M.A00(1249));
        if (abstractC62122riA0G.A0C()) {
            abstractC62122riA0G.A09("pigeon_reserved_keyword_module", "confirmation");
            abstractC62122riA0G.A09("error_message", str);
            abstractC62122riA0G.A03();
        }
    }
}
