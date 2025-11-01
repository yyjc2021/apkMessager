package p000X;

import com.facebook.cameracore.ardelivery.model.ARRequestAsset;

/* renamed from: X.OxE */
/* loaded from: classes10.dex */
public final class C51661OxE extends R5S implements InterfaceC56142Rwh {
    public PnI A00;
    public InterfaceC55627Rlp A01;
    public final InterfaceC55680Rmh A02;

    public C51661OxE(InterfaceC56103Rvt interfaceC56103Rvt) {
        super(interfaceC56103Rvt);
        this.A02 = new C54419R5b(this);
    }

    public void A0B(C52788PtO c52788PtO) {
        AHP ahp;
        if (this.A01 == null) {
            this.A01 = ((InterfaceC56144Rwj) InterfaceC56103Rvt.A01(super.A00, InterfaceC56144Rwj.A00)).AZb();
        }
        InterfaceC56148Rwn interfaceC56148Rwn = (InterfaceC56148Rwn) InterfaceC56103Rvt.A01(super.A00, InterfaceC56148Rwn.A01);
        if (c52788PtO != null) {
            InterfaceC55627Rlp interfaceC55627Rlp = this.A01;
            C24750yX.A0F(interfaceC55627Rlp);
            ahp = interfaceC55627Rlp.AIJ(c52788PtO);
        } else {
            ahp = new AHP(null, null);
        }
        interfaceC56148Rwn.CPH(ahp);
    }

    @Override // p000X.InterfaceC56142Rwh
    public void Cyd(ARRequestAsset aRRequestAsset, QJU qju, InterfaceC44414KwI interfaceC44414KwI, C48168MvA c48168MvA, String str) {
        if (str == null || aRRequestAsset == null) {
            interfaceC44414KwI.BnE();
            A0B(null);
            return;
        }
        PnI pnI = this.A00;
        if (pnI == null) {
            InterfaceC55856Rr9 interfaceC55856Rr9Anp = ((InterfaceC56144Rwj) InterfaceC56103Rvt.A01(super.A00, InterfaceC56144Rwj.A00)).Anp();
            C24750yX.A0C(interfaceC55856Rr9Anp);
            InterfaceC55680Rmh interfaceC55680Rmh = this.A02;
            pnI = new PnI();
            pnI.A00 = interfaceC55856Rr9Anp;
            pnI.A01 = interfaceC55680Rmh;
            this.A00 = pnI;
        }
        C24750yX.A0F(pnI);
        if (pnI == null) {
            throw AnonymousClass001.A0O();
        }
        K47 k47 = new K47(qju, interfaceC44414KwI, this);
        pnI.A00.AlB(new C54334R1g(new C54335R1h(), k47, aRRequestAsset, pnI, c48168MvA));
    }
}
