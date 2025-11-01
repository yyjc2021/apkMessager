package p000X;

/* loaded from: classes9.dex */
public final class OG3 implements Runnable {
    public static final String __redex_internal_original_name = "FBMediaUploader$1";
    public final /* synthetic */ C36624HaZ A00;
    public final /* synthetic */ InterfaceC44543KyP A01;
    public final /* synthetic */ InterfaceC44543KyP A02;
    public final /* synthetic */ InterfaceC44543KyP A03;
    public final /* synthetic */ InterfaceC44543KyP A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ C48072Mt7 A07;

    public OG3(C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2, InterfaceC44543KyP interfaceC44543KyP3, InterfaceC44543KyP interfaceC44543KyP4, String str, String str2, C48072Mt7 c48072Mt7) {
        this.A07 = c48072Mt7;
        this.A05 = str;
        this.A06 = str2;
        this.A02 = interfaceC44543KyP;
        this.A00 = c36624HaZ;
        this.A03 = interfaceC44543KyP2;
        this.A01 = interfaceC44543KyP3;
        this.A04 = interfaceC44543KyP4;
    }

    @Override // java.lang.Runnable
    public void run() {
        C48072Mt7 c48072Mt7 = this.A07;
        String str = this.A05;
        String str2 = this.A06;
        C18N.A14(c48072Mt7.A01).execute(new OFG(new C49342NmS(this, 4), str, str2, c48072Mt7));
    }
}
