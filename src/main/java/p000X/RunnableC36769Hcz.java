package p000X;

/* renamed from: X.Hcz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC36769Hcz implements Runnable {
    public static final String __redex_internal_original_name = "RenderLifecycleExtensionV2BinderUtils$bind$runnable$1";
    public final /* synthetic */ JPQ A00;
    public final /* synthetic */ C118825ig A01;
    public final /* synthetic */ HTZ A02;
    public final /* synthetic */ HTZ A03;
    public final /* synthetic */ Runnable A04;

    public RunnableC36769Hcz(JPQ jpq, C118825ig c118825ig, HTZ htz, HTZ htz2, Runnable runnable) {
        this.A00 = jpq;
        this.A03 = htz;
        this.A04 = runnable;
        this.A02 = htz2;
        this.A01 = c118825ig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JPQ jpq = this.A00;
        jpq.A00 = null;
        if (!jpq.A01) {
            jpq.A01 = true;
            InterfaceC44543KyP interfaceC44543KyPA0B = this.A03.A0B();
            if (interfaceC44543KyPA0B != null) {
                HTZ htz = this.A02;
                C118825ig c118825ig = this.A01;
                C36443HSz c36443HSzA0k = AbstractC22355AkG.A0k(htz);
                c36443HSzA0k.A04(c118825ig, 1);
                AbstractC36766Hcw.A03(htz, c118825ig, c36443HSzA0k, interfaceC44543KyPA0B);
            }
        }
        InterfaceC44543KyP interfaceC44543KyPA0A = this.A03.A0A();
        if (interfaceC44543KyPA0A != null) {
            HTZ htz2 = this.A02;
            C118825ig c118825ig2 = this.A01;
            C36443HSz c36443HSzA0k2 = AbstractC22355AkG.A0k(htz2);
            c36443HSzA0k2.A04(c118825ig2, 1);
            AbstractC36766Hcw.A03(htz2, c118825ig2, c36443HSzA0k2, interfaceC44543KyPA0A);
        }
        Runnable runnable = this.A04;
        if (runnable != null) {
            runnable.run();
        }
    }
}
