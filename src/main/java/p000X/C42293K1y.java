package p000X;

/* renamed from: X.K1y */
/* loaded from: classes8.dex */
public final class C42293K1y implements InterfaceC44406KwA {
    public final /* synthetic */ K23 A00;

    public C42293K1y(K23 k23) {
        this.A00 = k23;
    }

    @Override // p000X.InterfaceC44406KwA
    public void Bvy(K2O k2o, boolean z) {
        if (k2o instanceof SubMenuC37368Hor) {
            k2o.A03().A0D(false);
        }
        InterfaceC44406KwA interfaceC44406KwA = this.A00.A06;
        if (interfaceC44406KwA != null) {
            interfaceC44406KwA.Bvy(k2o, z);
        }
    }

    @Override // p000X.InterfaceC44406KwA
    public boolean CIQ(K2O k2o) {
        K23 k23 = this.A00;
        if (k2o == k23.A05) {
            return false;
        }
        ((SubMenuC37368Hor) k2o).getItem().getItemId();
        InterfaceC44406KwA interfaceC44406KwA = k23.A06;
        if (interfaceC44406KwA != null) {
            return interfaceC44406KwA.CIQ(k2o);
        }
        return false;
    }
}
