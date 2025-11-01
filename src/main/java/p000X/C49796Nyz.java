package p000X;

/* renamed from: X.Nyz */
/* loaded from: classes9.dex */
public final class C49796Nyz implements InterfaceC50474OUl {
    public final /* synthetic */ C49778Nyh A00;

    public C49796Nyz(C49778Nyh c49778Nyh) {
        this.A00 = c49778Nyh;
    }

    @Override // p000X.InterfaceC50474OUl
    public void CPc(boolean z) {
        String str;
        String str2;
        C49778Nyh c49778Nyh = this.A00;
        InterfaceC50565OYz interfaceC50565OYz = c49778Nyh.A03;
        String str3 = c49778Nyh.A04;
        if (z) {
            str = "user dismissed dialog";
            str2 = "USER_INPUT";
        } else {
            str = "dismiss bot subscription query failed";
            str2 = "NETWORK_FAILURE";
        }
        interfaceC50565OYz.Cmi(str3, str, str2);
    }
}
