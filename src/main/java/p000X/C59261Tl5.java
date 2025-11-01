package p000X;

/* renamed from: X.Tl5, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59261Tl5 implements InterfaceC60201UDg {
    public C56564SHv A00;
    public TE9 A01;

    @Override // p000X.InterfaceC60201UDg
    public SZZ Aib() {
        C56564SHv c56564SHv = this.A00;
        return new C56633SMq(2 - c56564SHv.f3326$t != 0 ? c56564SHv.A03 : c56564SHv.A02, c56564SHv.BD4());
    }

    @Override // p000X.InterfaceC60201UDg
    public U8T AzE() {
        return this.A00;
    }

    @Override // p000X.InterfaceC60201UDg
    public AbstractC40741JQk B1O(C58378TCe c58378TCe, String str) {
        Object obj;
        if (c58378TCe == null || (obj = c58378TCe.A00) == null) {
            C56564SHv c56564SHv = this.A00;
            return new C56637SMu(2 - c56564SHv.f3326$t != 0 ? c56564SHv.A03 : c56564SHv.A02);
        }
        C58433TFe c58433TFeA00 = this.A01.A00(obj);
        C56564SHv c56564SHv2 = this.A00;
        String str2 = c56564SHv2.A03;
        C24750yX.A0G(str2, 0);
        c58433TFeA00.A00.setString(AnonymousClass000.A00(148), str2);
        c58433TFeA00.A01(c56564SHv2.A00);
        return AbstractC56640SMx.A00(c58433TFeA00);
    }
}
