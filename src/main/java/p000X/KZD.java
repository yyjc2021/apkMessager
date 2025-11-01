package p000X;

import com.facebook.systrace.Systrace;

/* loaded from: classes8.dex */
public final class KZD implements Runnable {
    public static final String __redex_internal_original_name = "FDSListCell$AbstractBuilder$onBuild$$inlined$tracePoint$3";
    public final /* synthetic */ I1F A00;
    public final /* synthetic */ C40334JAd A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ C41797Jnk A03;
    public final /* synthetic */ I1A A04;
    public final /* synthetic */ C03G A05;

    public KZD(I1F i1f, C40334JAd c40334JAd, C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, I1A i1a, C03G c03g) {
        this.A03 = c41797Jnk;
        this.A05 = c03g;
        this.A00 = i1f;
        this.A04 = i1a;
        this.A01 = c40334JAd;
        this.A02 = c41797Jnk2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C49312Fh c49312FhA05;
        boolean z;
        try {
            C41797Jnk c41797Jnk = this.A03;
            AbstractC36438HSt.A1M(c41797Jnk, "render_layout");
            C03G c03g = this.A05;
            I1F i1f = this.A00;
            I1A i1a = this.A04;
            C40334JAd c40334JAd = this.A01;
            C41797Jnk c41797Jnk2 = this.A02;
            C03G c03gA0x = AbstractC22352AkD.A0x();
            AbstractC88894Cm abstractC88894Cm = (AbstractC88894Cm) AbstractC36435HSq.A1H(new KZC(i1f, c40334JAd, c41797Jnk2, c41797Jnk2, i1a, c03gA0x), "render_content", c03gA0x);
            AbstractC88894Cm abstractC88894CmA0i = null;
            if (i1f.A0F) {
                C41681s6 c41681s6 = ((AbstractC37931I1b) i1f).A04;
                C40601JKs c40601JKs = i1f.A01;
                float fA01 = AbstractC41930Jrv.A01(EnumC40031Iyv.A0v, c41681s6);
                c49312FhA05 = C49302Fg.A05(c41681s6, 0);
                c49312FhA05.A19(1);
                c49312FhA05.A0T();
                c49312FhA05.A12(0.0f);
                c49312FhA05.A0R();
                c49312FhA05.A0t(fA01);
                if (c40601JKs != null) {
                    fA01 = 0.0f;
                }
                c49312FhA05.A0w(fA01);
                c49312FhA05.A2S(AbstractC22352AkD.A06(c40334JAd.A00(EnumC41571rt.A0f)));
            } else {
                c49312FhA05 = null;
            }
            C03G c03gA0x2 = AbstractC22352AkD.A0x();
            AbstractC88894Cm abstractC88894Cm2 = (AbstractC88894Cm) AbstractC36435HSq.A1H(new KXT(i1f, c40334JAd, c41797Jnk2, c03gA0x2), "render_right_add_on", c03gA0x2);
            C40601JKs c40601JKs2 = i1f.A01;
            if (c40601JKs2 == null || c40601JKs2.A00 == null) {
                z = false;
            } else {
                z = true;
                C03G c03gA0x3 = AbstractC22352AkD.A0x();
                abstractC88894CmA0i = AbstractC36436HSr.A0i(new KYL(i1f, c40334JAd, c41797Jnk2, c41797Jnk2, c03gA0x3), "render_left_add_on", c03gA0x3);
            }
            C03G c03gA0x4 = AbstractC22352AkD.A0x();
            C03G c03gA0x5 = AbstractC22352AkD.A0x();
            Object objA1H = AbstractC36435HSq.A1H(new RunnableC43151KZv(i1f, c41797Jnk2, abstractC88894CmA0i, abstractC88894Cm, abstractC88894Cm2, c49312FhA05, c03gA0x5, z), "render_left_main_row", c03gA0x5);
            C24750yX.A0B(objA1H);
            c03gA0x4.element = objA1H;
            if (i1f.A0C == C0RG.A01) {
                Systrace.A07(new KYM(i1f, c40334JAd, c41797Jnk2, AbstractC22352AkD.A0x(), c03gA0x4), "render_inset_drawable");
            } else {
                AbstractC88894Cm abstractC88894Cm3 = (AbstractC88894Cm) objA1H;
                C41673JlX c41673JlX = i1f.A06;
                abstractC88894Cm3.A15(c41673JlX == null ? c40334JAd.A01(c40334JAd.A01) : c40334JAd.A01(c41673JlX));
                c03gA0x4.element = abstractC88894Cm3;
            }
            AnonymousClass273 anonymousClass273 = (AnonymousClass273) c03gA0x4.element;
            anonymousClass273.A2M(i1f.A0E);
            AbstractC36438HSt.A1K(c41797Jnk, anonymousClass273, "render_layout", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A03, "render_layout");
            throw th;
        }
    }
}
