package p000X;

/* loaded from: classes9.dex */
public final class OF2 implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverSDKHelper$rejectPromise$1";
    public final /* synthetic */ N1m A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public OF2(N1m n1m, String str, String str2, String str3) {
        this.A00 = n1m;
        this.A03 = str;
        this.A02 = str2;
        this.A01 = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC50565OYz interfaceC50565OYz = this.A00.A00;
        if (interfaceC50565OYz != null) {
            String str = this.A03;
            C24750yX.A0F(str);
            String str2 = this.A02;
            C24750yX.A0F(str2);
            String str3 = this.A01;
            C24750yX.A0F(str3);
            interfaceC50565OYz.Cmi(str, str2, str3);
        }
    }
}
