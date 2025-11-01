package p000X;

/* renamed from: X.Tl6, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59262Tl6 implements InterfaceC60201UDg {
    public C56564SHv A00;
    public TE9 A01;

    @Override // p000X.InterfaceC60201UDg
    public SZZ Aib() {
        C56564SHv c56564SHv = this.A00;
        return new C56632SMp(2 - c56564SHv.f3326$t != 0 ? c56564SHv.A03 : c56564SHv.A02, c56564SHv.BD4());
    }

    @Override // p000X.InterfaceC60201UDg
    public U8T AzE() {
        return this.A00;
    }

    @Override // p000X.InterfaceC60201UDg
    public AbstractC40741JQk B1O(C58378TCe c58378TCe, String str) {
        Object obj;
        if (c58378TCe == null || (obj = c58378TCe.A00) == null) {
            return AbstractC22358AkJ.A0q("Thread data is null", "MDCoreThreadReadStatusDeltaApplicator");
        }
        C58433TFe c58433TFeA00 = this.A01.A00(obj);
        C56564SHv c56564SHv = this.A00;
        c58433TFeA00.A00.setString(AbstractC22351AkC.A00(84), String.valueOf(c56564SHv.A00));
        return new C56636SMt(C24750yX.A07(new LrA(c58433TFeA00.A00(), null, c56564SHv.A02, null)));
    }
}
