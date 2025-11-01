package p000X;

/* loaded from: classes6.dex */
public final class DQ7 implements InterfaceC82763se {
    public final /* synthetic */ C41681s6 A00;
    public final /* synthetic */ C89744Gn A01;
    public final /* synthetic */ String A02;

    public DQ7(C41681s6 c41681s6, C89744Gn c89744Gn, String str) {
        this.A01 = c89744Gn;
        this.A02 = str;
        this.A00 = c41681s6;
    }

    @Override // p000X.InterfaceC82763se
    public String BCG() {
        String str = this.A02;
        return str == null ? this.A00.A0P(2132026162) : str;
    }

    @Override // p000X.InterfaceC82763se
    public void CZH(String str) {
        C26741Cio c26741Cio = new C26741Cio();
        c26741Cio.A00 = str;
        this.A01.A00(c26741Cio);
    }
}
