package p000X;

/* loaded from: classes5.dex */
public final class APJ implements Runnable {
    public static final String __redex_internal_original_name = "EffectManagerImpl$getAvatarsDataProviderConfiguration$delegate$1$onLoadFailure$1";
    public final /* synthetic */ C174528Cw A00;

    public APJ(C174528Cw c174528Cw) {
        this.A00 = c174528Cw;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (AbstractC1919993c abstractC1919993c : C174528Cw.A00(this.A00).A0S) {
            if (abstractC1919993c instanceof C191398zc) {
                C191398zc c191398zc = (C191398zc) abstractC1919993c;
                if (4 - c191398zc.f604$t == 0) {
                    C8I7.A04((C8I7) c191398zc.A00, null);
                }
            }
        }
        AbstractC21063A0r abstractC21063A0r = (AbstractC21063A0r) C272118f.A01(67449);
        abstractC21063A0r.A03 = false;
        C4BV c4bv = abstractC21063A0r.A02;
        if (c4bv != null) {
            c4bv.ADv(null);
        }
        abstractC21063A0r.A02 = null;
        AbstractC21063A0r.A01(abstractC21063A0r, null);
    }
}
