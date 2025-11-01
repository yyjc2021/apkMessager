package p000X;

/* renamed from: X.Tl7, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59263Tl7 implements InterfaceC60201UDg {
    public TE9 A00;
    public BWB A01;

    @Override // p000X.InterfaceC60201UDg
    public SZZ Aib() {
        BWB bwb = this.A01;
        return new C56633SMq(bwb.A02, bwb.A00);
    }

    @Override // p000X.InterfaceC60201UDg
    public U8T AzE() {
        return this.A01;
    }

    @Override // p000X.InterfaceC60201UDg
    public AbstractC40741JQk B1O(C58378TCe c58378TCe, String str) {
        Object obj;
        return (c58378TCe == null || (obj = c58378TCe.A00) == null) ? AbstractC22358AkJ.A0q("Thread data is null", "MDCoreThreadThemeChangeDeltaApplicator") : AbstractC56640SMx.A00(this.A00.A00(obj));
    }
}
