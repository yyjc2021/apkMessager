package p000X;

/* renamed from: X.S5o, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56420S5o extends AbstractC58722TbZ implements UCY {
    public UBB A00;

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
        UBB ubb = this.A00;
        EnumC56738STv enumC56738STvAvp = ucg.Avp();
        TZB tzb = (TZB) ubb;
        EnumC56738STv enumC56738STv = EnumC56738STv.A02;
        float f = enumC56738STvAvp == enumC56738STv ? tzb.A02 : tzb.A01;
        float f2 = tzb.A03;
        float f3 = enumC56738STvAvp == enumC56738STv ? tzb.A01 : tzb.A02;
        float f4 = tzb.A00;
        boolean zA1S = C18O.A1S(Float.compare(f, 0.0f)) & C18O.A1S(Float.compare(f2, 0.0f)) & C18O.A1S(Float.compare(f3, 0.0f));
        if (Float.compare(f4, 0.0f) < 0 || (!zA1S || !true)) {
            throw AnonymousClass001.A0L("Padding must be non-negative");
        }
        int iCsv = ucg.Csv(f);
        int iCsv2 = ucg.Csv(f3) + iCsv;
        int iCsv3 = ucg.Csv(f2);
        int iCsv4 = ucg.Csv(f4) + iCsv3;
        TUX tuxBju = uci.Bju(TVn.A07(j, -iCsv2, -iCsv4));
        return UCG.A00(ucg, new C59822TyE(tuxBju, iCsv, iCsv3, 1), TVn.A02(j, tuxBju.A01 + iCsv2), TVn.A01(j, tuxBju.A00 + iCsv4));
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
