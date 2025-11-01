package p000X;

/* renamed from: X.Tkw, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59253Tkw implements InterfaceC60201UDg {
    public TE9 A00;
    public C56560SHr A01;

    @Override // p000X.InterfaceC60201UDg
    public SZZ Aib() {
        C56560SHr c56560SHr = this.A01;
        return new C56633SMq(c56560SHr.A02, c56560SHr.A01);
    }

    @Override // p000X.InterfaceC60201UDg
    public U8T AzE() {
        return this.A01;
    }

    @Override // p000X.InterfaceC60201UDg
    public AbstractC40741JQk B1O(C58378TCe c58378TCe, String str) {
        Object obj;
        if (c58378TCe == null || (obj = c58378TCe.A00) == null) {
            return AbstractC22358AkJ.A0q("Thread data is null", "MDCoreAddParticipantToGroupChatApplicator");
        }
        C58433TFe c58433TFeA00 = this.A00.A00(obj);
        c58433TFeA00.A01(this.A01.A00);
        return AbstractC56640SMx.A00(c58433TFeA00);
    }
}
