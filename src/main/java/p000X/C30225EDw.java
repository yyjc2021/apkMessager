package p000X;

/* renamed from: X.EDw */
/* loaded from: classes7.dex */
public final class C30225EDw implements InterfaceC36340HOp {
    public final /* synthetic */ C30223EDu A00;

    public C30225EDw(C30223EDu c30223EDu) {
        this.A00 = c30223EDu;
    }

    @Override // p000X.InterfaceC36340HOp
    public void CCL() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC36340HOp
    public void CQY(EDU edu) {
        C24750yX.A0G(edu, 0);
        C30223EDu c30223EDu = this.A00;
        EDV edv = new EDV(c30223EDu.A00);
        edv.A07 = edu.B13();
        EDV.A00(edv, "montageListResult");
        edv.A03 = edu.B14();
        EDU eduA00 = EDU.A00(edv, "montageLoaderState");
        c30223EDu.A00 = eduA00;
        c30223EDu.A02.CQY(eduA00);
    }
}
