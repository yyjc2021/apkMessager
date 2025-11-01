package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class Tm6 implements U8a {
    public C1O4 A00;

    @Override // p000X.U8a
    public /* bridge */ /* synthetic */ void BnR(U8U u8u, Object obj) {
        AbstractC57240SjS abstractC57240SjS = (AbstractC57240SjS) obj;
        if (abstractC57240SjS instanceof SOT) {
            boolean zA1W = AbstractC93754aD.A1W(this.A00.A00);
            C56659SNq c56659SNq = new C56659SNq((SN7) abstractC57240SjS);
            c56659SNq.A00 = zA1W;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            u8u.AOu(c56659SNq);
        }
    }
}
