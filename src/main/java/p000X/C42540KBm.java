package p000X;

/* renamed from: X.KBm */
/* loaded from: classes8.dex */
public final class C42540KBm implements InterfaceC44519Ky1 {
    public final /* synthetic */ C37785HxR A00;

    public C42540KBm(C37785HxR c37785HxR) {
        this.A00 = c37785HxR;
    }

    @Override // p000X.InterfaceC44519Ky1
    public void CK7() {
        C37744Hvw c37744Hvw = this.A00.A06;
        if (((AbstractC40147J2l) c37744Hvw).A01) {
            AbstractC37745Hvx.A07(c37744Hvw, null, "PIN_DRAGGING_STARTED");
            c37744Hvw.A04.post(c37744Hvw.A0H);
        }
    }

    @Override // p000X.InterfaceC44519Ky1
    public void CK8() {
        C37744Hvw c37744Hvw = this.A00.A06;
        if (((AbstractC40147J2l) c37744Hvw).A01) {
            AbstractC37745Hvx.A07(c37744Hvw, null, "PIN_DRAGGING_STOPPED");
        }
    }

    @Override // p000X.InterfaceC44519Ky1
    public void CKA(String str) {
        this.A00.A06.A0K(str);
    }
}
