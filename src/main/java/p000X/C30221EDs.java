package p000X;

/* renamed from: X.EDs */
/* loaded from: classes7.dex */
public final class C30221EDs implements InterfaceC36340HOp {
    public final /* synthetic */ C30223EDu A00;

    public C30221EDs(C30223EDu c30223EDu) {
        this.A00 = c30223EDu;
    }

    @Override // p000X.InterfaceC36340HOp
    public void CCL() {
        this.A00.A02.CCL();
    }

    @Override // p000X.InterfaceC36340HOp
    public void CQY(EDU edu) {
        C24750yX.A0G(edu, 0);
        C30223EDu c30223EDu = this.A00;
        EDV edv = new EDV(c30223EDu.A00);
        edv.A06 = edu.AiC();
        EDV.A00(edv, "currentlyAndRecentlyActiveEntities");
        edv.A02 = edu.AXO();
        EDV.A00(edv, "activeNowLoaderState");
        edv.A0C = edu.B2R();
        EDV.A00(edv, "notes");
        edv.A02(edu.Aw3());
        edv.A09 = edu.Aw2();
        EDV.A00(edv, "lifeEventsLoaderState");
        C31743Eri c31743EriBL4 = edu.BL4();
        edv.A00 = c31743EriBL4;
        String str = "trendingChannelsResult";
        C31743Eri c31743Eri = c31743EriBL4;
        if (c31743EriBL4 != null) {
            EDV.A00(edv, "trendingChannelsResult");
            edv.A01(edu.BL5());
            C23916BQt c23916BQtB92 = edu.B92();
            edv.A08 = c23916BQtB92;
            str = "recommendedPublicChannelsResult";
            c31743Eri = c23916BQtB92;
            if (c23916BQtB92 != null) {
                EDU eduA00 = EDU.A00(edv, "recommendedPublicChannelsResult");
                c30223EDu.A00 = eduA00;
                c30223EDu.A02.CQY(eduA00);
                return;
            }
        }
        C2N6.A07(c31743Eri, str);
        throw C0RU.createAndThrow();
    }
}
