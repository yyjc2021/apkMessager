package p000X;

/* loaded from: classes8.dex */
public final class KYI implements Runnable {
    public static final String __redex_internal_original_name = "FDSButton$AbstractBuilder$onBuild$$inlined$tracePoint$8";
    public final /* synthetic */ I1C A00;
    public final /* synthetic */ C40334JAd A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ AbstractC88894Cm A03;
    public final /* synthetic */ C03G A04;

    public KYI(I1C i1c, C40334JAd c40334JAd, C41797Jnk c41797Jnk, AbstractC88894Cm abstractC88894Cm, C03G c03g) {
        this.A02 = c41797Jnk;
        this.A04 = c03g;
        this.A00 = i1c;
        this.A03 = abstractC88894Cm;
        this.A01 = c40334JAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C41681s6 c41681s6;
        AbstractC37926I0w abstractC37926I0wA00;
        EnumC39897Iwg enumC39897Iwg;
        C37911I0e c37911I0e;
        try {
            C41797Jnk c41797Jnk = this.A02;
            AbstractC36438HSt.A1M(c41797Jnk, "render_pressed_state");
            C03G c03g = this.A04;
            I1C i1c = this.A00;
            if (((AbstractC37931I1b) i1c).A01) {
                c41681s6 = ((AbstractC37931I1b) i1c).A04;
                C24750yX.A0G(c41681s6, 0);
                abstractC37926I0wA00 = new I1O(c41681s6);
            } else {
                c41681s6 = ((AbstractC37931I1b) i1c).A04;
                abstractC37926I0wA00 = AbstractC40391JCi.A00(c41681s6);
            }
            abstractC37926I0wA00.A04 = this.A03;
            abstractC37926I0wA00.A06 = i1c.A0A ? i1c.A06 : null;
            CharSequence charSequence = i1c.A07;
            abstractC37926I0wA00.A08 = (charSequence == null || charSequence.length() == 0) ? i1c.A08 : i1c.A07;
            C40334JAd c40334JAd = this.A01;
            int iOrdinal = i1c.A03.ordinal();
            if (iOrdinal == 5) {
                C24750yX.A0G(c41681s6, 0);
                enumC39897Iwg = EnumC39897Iwg.A07;
            } else {
                if (iOrdinal != 2 && iOrdinal != 3 && iOrdinal != 6) {
                    c37911I0e = AbstractC41931Jrw.A03(c41681s6);
                    c37911I0e.A02 = EnumC39736Iu5.A03;
                    c37911I0e.A0S(Math.round(c40334JAd.A04.A05(i1c.A02.cornerRadiusAttribute)));
                    abstractC37926I0wA00.A0s(c37911I0e);
                    abstractC37926I0wA00.A02 = I1C.A0C;
                    abstractC37926I0wA00.A09 = "android.widget.Button";
                    abstractC37926I0wA00.A07 = null;
                    AbstractC36438HSt.A1K(c41797Jnk, abstractC37926I0wA00.A0r(), "render_pressed_state", c03g);
                }
                C24750yX.A0G(c41681s6, 0);
                enumC39897Iwg = EnumC39897Iwg.A04;
            }
            c37911I0e = new C37911I0e(enumC39897Iwg, c41681s6);
            c37911I0e.A02 = EnumC39736Iu5.A03;
            c37911I0e.A0S(Math.round(c40334JAd.A04.A05(i1c.A02.cornerRadiusAttribute)));
            abstractC37926I0wA00.A0s(c37911I0e);
            abstractC37926I0wA00.A02 = I1C.A0C;
            abstractC37926I0wA00.A09 = "android.widget.Button";
            abstractC37926I0wA00.A07 = null;
            AbstractC36438HSt.A1K(c41797Jnk, abstractC37926I0wA00.A0r(), "render_pressed_state", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A02, "render_pressed_state");
            throw th;
        }
    }
}
