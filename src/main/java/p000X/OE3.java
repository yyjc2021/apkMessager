package p000X;

/* loaded from: classes9.dex */
public final class OE3 implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverSDKHelper$resolvePromise$1";
    public final /* synthetic */ N1m A00;
    public final /* synthetic */ Object A01;
    public final /* synthetic */ String A02;

    public OE3(N1m n1m, Object obj, String str) {
        this.A00 = n1m;
        this.A02 = str;
        this.A01 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC50565OYz interfaceC50565OYz = this.A00.A00;
        if (interfaceC50565OYz != null) {
            String str = this.A02;
            C24750yX.A0F(str);
            Object obj = this.A01;
            C24750yX.A0F(obj);
            interfaceC50565OYz.CsM(str, obj);
        }
    }
}
