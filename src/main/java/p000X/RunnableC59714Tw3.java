package p000X;

/* renamed from: X.Tw3 */
/* loaded from: classes11.dex */
public final class RunnableC59714Tw3 implements Runnable {
    public static final String __redex_internal_original_name = "IntegrationMiddleware$1";
    public final /* synthetic */ U8a A00;
    public final /* synthetic */ C59281TlQ A01;
    public final /* synthetic */ Object A02;

    public RunnableC59714Tw3(U8a u8a, C59281TlQ c59281TlQ, Object obj) {
        this.A01 = c59281TlQ;
        this.A00 = u8a;
        this.A02 = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        U8a u8a = this.A00;
        Object obj = this.A02;
        C59281TlQ c59281TlQ = this.A01;
        C59280TlP c59280TlP = new C59280TlP();
        c59280TlP.A00 = c59281TlQ;
        u8a.BnR(c59280TlP, obj);
    }
}
