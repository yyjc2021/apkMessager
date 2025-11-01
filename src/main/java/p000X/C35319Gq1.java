package p000X;

import com.facebook.messaging.search.constants.DataSourceIdentifier;

/* renamed from: X.Gq1, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public class C35319Gq1 implements InterfaceC36393HQs {
    public final InterfaceC36393HQs A00;
    public final HNZ A01;
    public final C30239EEm A02;
    public final HNX A03;
    public final String A04;

    public C35319Gq1(InterfaceC36393HQs interfaceC36393HQs, HNZ hnz) {
        C24750yX.A0G(interfaceC36393HQs, 1);
        this.A00 = interfaceC36393HQs;
        this.A01 = hnz;
        C35311Gpt c35311Gpt = new C35311Gpt(this, 3);
        this.A03 = c35311Gpt;
        this.A02 = new C30239EEm();
        interfaceC36393HQs.A5S(c35311Gpt);
        this.A04 = AbstractC10760Rg.A0a("DataSourceListTransformerWrapper wrapping {", interfaceC36393HQs.getFriendlyName(), '}');
    }

    @Override // p000X.InterfaceC36393HQs
    public void A5S(HNX hnx) {
        C24750yX.A0G(hnx, 0);
        this.A02.A00(hnx);
    }

    @Override // p000X.InterfaceC36393HQs
    public DataSourceIdentifier Aie() {
        return this.A00.Aie();
    }

    @Override // p000X.InterfaceC36393HQs
    public void CoM(HNX hnx) {
        C24750yX.A0G(hnx, 0);
        this.A02.A01(hnx);
    }

    @Override // p000X.InterfaceC36393HQs
    public EMV D02(G65 g65, Object obj) {
        EMV emvD02 = this.A00.D02(g65, obj);
        C24750yX.A0C(emvD02);
        EMV emv = EMV.A03;
        return new EMV(this.A01.DFf(g65, emvD02.A01), emvD02.A02);
    }

    @Override // p000X.InterfaceC36393HQs
    public String getFriendlyName() {
        return this.A04;
    }
}
