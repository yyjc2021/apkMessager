package p000X;

/* loaded from: classes7.dex */
public final class EE9 implements InterfaceC36321HNw {
    public final /* synthetic */ C30222EDt A00;

    public EE9(C30222EDt c30222EDt) {
        this.A00 = c30222EDt;
    }

    @Override // p000X.InterfaceC36321HNw
    public void CHM(C31766EsG c31766EsG) {
        C30222EDt c30222EDt = this.A00;
        EDV edv = new EDV(c30222EDt.A00);
        edv.A02(c31766EsG);
        C30217EDn c30217EDn = c30222EDt.A01;
        edv.A09 = c30217EDn != null ? c30217EDn.A03 : null;
        EDU.A01(c30222EDt, edv, "lifeEventsLoaderState");
    }
}
