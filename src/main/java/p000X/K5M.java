package p000X;

/* loaded from: classes8.dex */
public final class K5M implements InterfaceC44221Kt3 {
    public final /* synthetic */ C37852Hyr A00;

    public K5M(C37852Hyr c37852Hyr) {
        this.A00 = c37852Hyr;
    }

    @Override // p000X.InterfaceC44221Kt3
    public void Buc() {
        C37852Hyr c37852Hyr = this.A00;
        c37852Hyr.A0G(null);
        InterfaceC90384Js interfaceC90384Js = ((AbstractC37853Hys) c37852Hyr).A04;
        if (interfaceC90384Js instanceof C42351K4f) {
            ((C42351K4f) interfaceC90384Js).A00();
        }
        c37852Hyr.release();
        c37852Hyr.A0F();
    }
}
