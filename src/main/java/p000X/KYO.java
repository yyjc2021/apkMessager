package p000X;

/* loaded from: classes8.dex */
public final class KYO implements Runnable {
    public static final String __redex_internal_original_name = "FDSComponentBuilder$buildInternal$$inlined$traceRender$1";
    public final /* synthetic */ AbstractC37931I1b A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ C03G A03;
    public final /* synthetic */ C03G A04;

    public KYO(AbstractC37931I1b abstractC37931I1b, C41797Jnk c41797Jnk, String str, C03G c03g, C03G c03g2) {
        this.A01 = c41797Jnk;
        this.A02 = str;
        this.A04 = c03g;
        this.A00 = abstractC37931I1b;
        this.A03 = c03g2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A01;
            int i = c41797Jnk.A00;
            c41797Jnk.A03(i);
            c41797Jnk.A05("component", this.A02);
            c41797Jnk.A00();
            this.A04.element = this.A00.A0S(((C40334JAd) this.A03.element).A02().A00());
            c41797Jnk.A02(i);
        } catch (Throwable th) {
            AbstractC36435HSq.A1U(this.A01);
            throw th;
        }
    }
}
