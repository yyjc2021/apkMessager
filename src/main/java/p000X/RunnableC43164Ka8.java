package p000X;

/* renamed from: X.Ka8, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43164Ka8 implements Runnable {
    public static final String __redex_internal_original_name = "FDSGlimmerShapeComponent$render$lambda$4$$inlined$tracePoint$2";
    public final /* synthetic */ C56272fF A00;
    public final /* synthetic */ C41601rw A01;
    public final /* synthetic */ C38590IRg A02;
    public final /* synthetic */ C41797Jnk A03;
    public final /* synthetic */ C49352Fl A04;
    public final /* synthetic */ C03G A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;
    public final /* synthetic */ boolean A08;

    public RunnableC43164Ka8(C56272fF c56272fF, C41601rw c41601rw, C38590IRg c38590IRg, C41797Jnk c41797Jnk, C49352Fl c49352Fl, C03G c03g, boolean z, boolean z2, boolean z3) {
        this.A03 = c41797Jnk;
        this.A05 = c03g;
        this.A04 = c49352Fl;
        this.A02 = c38590IRg;
        this.A01 = c41601rw;
        this.A06 = z;
        this.A07 = z2;
        this.A08 = z3;
        this.A00 = c56272fF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A03;
            AbstractC36438HSt.A1M(c41797Jnk, "render_litho_primitive");
            C03G c03g = this.A05;
            DVZ dvz = new DVZ(0, 0);
            C49352Fl c49352Fl = this.A04;
            C49392Fp c49392Fp = new C49392Fp(C49382Fo.A00, KG1.A00, 3, false);
            C38590IRg c38590IRg = this.A02;
            C49402Fq c49402FqA0o = AbstractC22358AkJ.A0o(c49352Fl, c49392Fp, new C187528rw(c38590IRg, this.A01, 0, this.A06, this.A07, this.A08));
            C29Y c29y = C29X.A02;
            C56272fF c56272fF = this.A00;
            C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC22360AkL.A0V(null, new HV6(c56272fF, 11)), C0RG.A01, new HV6(c56272fF, 12));
            if (C18N.A1X(C41868Jqo.A00(), 2378185003101790324L)) {
                c29xA0Y = AbstractC165637oT.A0T(c29xA0Y, C0RG.A0D, "FDSGlimmerShapeComponent");
            }
            HTO hto = c38590IRg.A01;
            AbstractC36438HSt.A1K(c41797Jnk, new C2G1(c29xA0Y.A00(hto != null ? hto.A01 : null), dvz, c49402FqA0o), "render_litho_primitive", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A03, "render_litho_primitive");
            throw th;
        }
    }
}
