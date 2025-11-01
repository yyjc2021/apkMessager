package p000X;

/* renamed from: X.KBl */
/* loaded from: classes8.dex */
public final class C42539KBl implements InterfaceC44519Ky1 {
    public final /* synthetic */ C37786HxS A00;

    public C42539KBl(C37786HxS c37786HxS) {
        this.A00 = c37786HxS;
    }

    @Override // p000X.InterfaceC44519Ky1
    public void CK7() {
        C37744Hvw c37744Hvw = this.A00.A05;
        if (c37744Hvw == null) {
            C24750yX.A0O("locationSharingPresenter");
            throw C0RU.createAndThrow();
        }
        if (((AbstractC40147J2l) c37744Hvw).A01) {
            AbstractC37745Hvx.A07(c37744Hvw, null, "PIN_DRAGGING_STARTED");
            c37744Hvw.A04.post(c37744Hvw.A0H);
        }
    }

    @Override // p000X.InterfaceC44519Ky1
    public void CK8() {
        C37744Hvw c37744Hvw = this.A00.A05;
        if (c37744Hvw == null) {
            C24750yX.A0O("locationSharingPresenter");
            throw C0RU.createAndThrow();
        }
        if (((AbstractC40147J2l) c37744Hvw).A01) {
            AbstractC37745Hvx.A07(c37744Hvw, null, "PIN_DRAGGING_STOPPED");
        }
    }

    @Override // p000X.InterfaceC44519Ky1
    public void CKA(String str) {
        C37744Hvw c37744Hvw = this.A00.A05;
        if (c37744Hvw == null) {
            C24750yX.A0O("locationSharingPresenter");
            throw C0RU.createAndThrow();
        }
        c37744Hvw.A0K(str);
    }
}
