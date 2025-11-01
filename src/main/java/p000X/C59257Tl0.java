package p000X;

/* renamed from: X.Tl0, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59257Tl0 implements InterfaceC60201UDg {
    public C56563SHu A00;
    public TE9 A01;

    @Override // p000X.InterfaceC60201UDg
    public SZZ Aib() {
        C56563SHu c56563SHu = this.A00;
        return new C56632SMp(c56563SHu.A02, c56563SHu.A00);
    }

    @Override // p000X.InterfaceC60201UDg
    public U8T AzE() {
        return this.A00;
    }

    @Override // p000X.InterfaceC60201UDg
    public AbstractC40741JQk B1O(C58378TCe c58378TCe, String str) {
        Object obj;
        return (c58378TCe == null || (obj = c58378TCe.A00) == null) ? AbstractC22358AkJ.A0q("Thread data is null", "MDCoreSetParticipantUpdateModeDeltaApplicator") : AbstractC56640SMx.A00(this.A01.A00(obj));
    }
}
