package p000X;

import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.google.common.collect.ImmutableList;

/* renamed from: X.GfV */
/* loaded from: classes7.dex */
public final class C34798GfV implements InterfaceC36424HSe {
    public InterfaceC36424HSe A00;
    public HNX A01;
    public C30239EEm A02;
    public InterfaceC36365HPq A03;

    @Override // p000X.InterfaceC36393HQs
    public void A5S(HNX hnx) {
        this.A02.A00(hnx);
    }

    @Override // p000X.HQQ
    public void ATy(CharSequence charSequence) {
        this.A00.AU0(this.A03, charSequence);
    }

    @Override // p000X.HQQ
    public void AU0(InterfaceC36365HPq interfaceC36365HPq, CharSequence charSequence) {
        this.A00.AU0(new C35870H5i(interfaceC36365HPq, this, 1), charSequence);
    }

    @Override // p000X.InterfaceC36393HQs
    public DataSourceIdentifier Aie() {
        return this.A00.Aie();
    }

    @Override // p000X.HQQ
    public Integer BFO() {
        return this.A00.BFO();
    }

    @Override // p000X.InterfaceC36424HSe
    public void BTM(HMO hmo) {
        this.A00.BTM(hmo);
    }

    @Override // p000X.InterfaceC36424HSe
    public void BUY() {
        this.A00.BUY();
    }

    @Override // p000X.InterfaceC36393HQs
    public void CoM(HNX hnx) {
        this.A02.A01(hnx);
    }

    @Override // p000X.InterfaceC36424HSe
    public void Cw2(ImmutableList immutableList) {
        this.A00.Cw2(immutableList);
    }

    @Override // p000X.InterfaceC36393HQs
    public /* bridge */ /* synthetic */ EMV D02(G65 g65, Object obj) {
        return this.A00.D02(g65, obj);
    }

    @Override // p000X.InterfaceC36424HSe
    public void D4E(HMN hmn) {
        this.A00.D4E(hmn);
    }

    @Override // p000X.InterfaceC36424HSe
    public void D4X(String str) {
        this.A00.D4X(str);
    }

    @Override // p000X.InterfaceC36393HQs
    public String getFriendlyName() {
        return AbstractC10760Rg.A0k("WrapperFilter wrapping {", this.A00.getFriendlyName(), "}");
    }
}
