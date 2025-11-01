package p000X;

/* renamed from: X.S5v, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56423S5v extends AbstractC58722TbZ implements UCY {
    public float A00;

    @Override // p000X.UCY
    public /* synthetic */ int Biy(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return TSV.A00(interfaceC60139UAf, interfaceC60176UCg, this, i);
    }

    @Override // p000X.UCY
    public /* synthetic */ int Bj1(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return TSV.A01(interfaceC60139UAf, interfaceC60176UCg, this, i);
    }

    @Override // p000X.UCY
    public InterfaceC60141UAh Bjt(UCI uci, UCG ucg, long j) {
        TUX tuxBju = uci.Bju(j);
        return UCG.A00(ucg, new C43772Kku(1, this, tuxBju), tuxBju.A01, tuxBju.A00);
    }

    @Override // p000X.UCY
    public /* synthetic */ int BkJ(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return TSV.A02(interfaceC60139UAf, interfaceC60176UCg, this, i);
    }

    @Override // p000X.UCY
    public /* synthetic */ int BkM(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return TSV.A03(interfaceC60139UAf, interfaceC60176UCg, this, i);
    }

    public String toString() {
        float f = this.A00;
        StringBuilder sbA0n = AnonymousClass001.A0n("ZIndexModifier(zIndex=");
        sbA0n.append(f);
        return AnonymousClass001.A0g(sbA0n, ')');
    }
}
