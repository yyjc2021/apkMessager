package p000X;

/* renamed from: X.S5u */
/* loaded from: classes11.dex */
public final class C56422S5u extends AbstractC58722TbZ implements UCY {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public boolean A04;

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
        int iCsv = ucg.Csv(this.A02) + ucg.Csv(this.A01);
        int iCsv2 = ucg.Csv(this.A03) + ucg.Csv(this.A00);
        TUX tuxBju = uci.Bju(TVn.A07(j, -iCsv, -iCsv2));
        return UCG.A00(ucg, new C59830TyM(this, tuxBju, 7), TVn.A02(j, tuxBju.A01 + iCsv), TVn.A01(j, tuxBju.A00 + iCsv2));
    }

    @Override // p000X.UCY
    public /* synthetic */ int BkJ(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return TSV.A02(interfaceC60139UAf, interfaceC60176UCg, this, i);
    }

    @Override // p000X.UCY
    public /* synthetic */ int BkM(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return TSV.A03(interfaceC60139UAf, interfaceC60176UCg, this, i);
    }
}
