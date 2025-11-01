package p000X;

import android.content.res.Resources;

/* renamed from: X.Ka9, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43165Ka9 implements Runnable {
    public static final String __redex_internal_original_name = "JavaFDSIcon$AbstractBuilder$createDrawable$lambda$5$$inlined$tracePoint$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ Resources A01;
    public final /* synthetic */ JWP A02;
    public final /* synthetic */ K4Z A03;
    public final /* synthetic */ EnumC40079Izt A04;
    public final /* synthetic */ EnumC40081Izv A05;
    public final /* synthetic */ C41797Jnk A06;
    public final /* synthetic */ I13 A07;
    public final /* synthetic */ C03G A08;

    public RunnableC43165Ka9(Resources resources, JWP jwp, K4Z k4z, EnumC40079Izt enumC40079Izt, EnumC40081Izv enumC40081Izv, C41797Jnk c41797Jnk, I13 i13, C03G c03g, int i) {
        this.A06 = c41797Jnk;
        this.A08 = c03g;
        this.A03 = k4z;
        this.A07 = i13;
        this.A02 = jwp;
        this.A05 = enumC40081Izv;
        this.A04 = enumC40079Izt;
        this.A01 = resources;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A06;
            AbstractC36438HSt.A1M(c41797Jnk, "fds_icon_base_creation");
            AbstractC36438HSt.A1K(c41797Jnk, C45801zo.A03.A03(this.A01, this.A03.A01(C41681s6.A00(((AbstractC37931I1b) this.A07).A04), this.A02, this.A04, this.A05), this.A00), "fds_icon_base_creation", this.A08);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A06, "fds_icon_base_creation");
            throw th;
        }
    }
}
