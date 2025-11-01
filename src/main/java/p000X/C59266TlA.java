package p000X;

/* renamed from: X.TlA, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59266TlA implements InterfaceC60201UDg {
    public C56562SHt A00;
    public TE9 A01;

    @Override // p000X.InterfaceC60201UDg
    public SZZ Aib() {
        C56562SHt c56562SHt = this.A00;
        return new C56632SMp(c56562SHt.A01, c56562SHt.A00);
    }

    @Override // p000X.InterfaceC60201UDg
    public U8T AzE() {
        return this.A00;
    }

    @Override // p000X.InterfaceC60201UDg
    public AbstractC40741JQk B1O(C58378TCe c58378TCe, String str) {
        Object obj;
        if (c58378TCe == null || (obj = c58378TCe.A00) == null) {
            return AbstractC22358AkJ.A0q("Thread data is null", "MDCoreToggleReadReceiptsDeltaApplicator");
        }
        C58433TFe c58433TFeA00 = this.A01.A00(obj);
        c58433TFeA00.A00.setBoolean(AbstractC50862Ofx.A00(113), Boolean.valueOf(this.A00.A02));
        return AbstractC56640SMx.A00(c58433TFeA00);
    }
}
