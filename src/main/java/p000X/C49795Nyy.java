package p000X;

/* renamed from: X.Nyy */
/* loaded from: classes9.dex */
public final class C49795Nyy implements InterfaceC50474OUl {
    public final /* synthetic */ C49778Nyh A00;

    public C49795Nyy(C49778Nyh c49778Nyh) {
        this.A00 = c49778Nyh;
    }

    @Override // p000X.InterfaceC50474OUl
    public void CPc(boolean z) {
        C49778Nyh c49778Nyh = this.A00;
        if (!z) {
            c49778Nyh.A03.Cmi(c49778Nyh.A04, "bot subscription query failed", "NETWORK_FAILURE");
            return;
        }
        InterfaceC50565OYz interfaceC50565OYz = c49778Nyh.A03;
        String str = c49778Nyh.A04;
        c49778Nyh.A01.A03.get();
        interfaceC50565OYz.CsM(str, AnonymousClass001.A15());
    }
}
