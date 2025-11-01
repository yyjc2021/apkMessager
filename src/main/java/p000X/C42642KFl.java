package p000X;

/* renamed from: X.KFl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42642KFl implements InterfaceC89304El {
    public final HTZ A00;
    public final C41973Jsq A01;

    public C42642KFl(HTZ htz, C41973Jsq c41973Jsq) {
        C18P.A1I(htz, c41973Jsq);
        this.A00 = htz;
        this.A01 = c41973Jsq;
    }

    @Override // p000X.InterfaceC89304El
    public InterfaceC44614KzY AD9(C49632Go c49632Go, int i, int i2) {
        C41973Jsq c41973Jsq = this.A01;
        boolean zBc3 = AbstractC40851qU.A01.Bc3();
        if (zBc3) {
            AbstractC40851qU.A01(AbstractC10760Rg.A0V("RootSignalNode.calculateLayout: ", this.A00.A05));
        }
        C36538HXr c36538HXr = HYU.A00;
        Object objA01 = c36538HXr.A01();
        try {
            c36538HXr.A02(c41973Jsq);
            InterfaceC44614KzY interfaceC44614KzYAD9 = this.A00.AD9(c49632Go, i, i2);
            C24750yX.A0C(interfaceC44614KzYAD9);
            return interfaceC44614KzYAD9;
        } finally {
            c36538HXr.A02(objA01);
            AbstractC41833JqD.A00().clear();
            if (zBc3) {
                AbstractC40851qU.A00();
            }
        }
    }

    @Override // p000X.InterfaceC89304El
    public /* synthetic */ InterfaceC44614KzY ADA(C49632Go c49632Go, long j) {
        return JFA.A00(c49632Go, this, j);
    }
}
