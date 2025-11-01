package p000X;

import java.util.List;

/* renamed from: X.Ka2, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43158Ka2 implements Runnable {
    public static final String __redex_internal_original_name = "FDSSubNavigationBarKComponent$render$lambda$25$$inlined$tracePoint$4";
    public final /* synthetic */ float A00;
    public final /* synthetic */ C41922Jrn A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ C38569IQk A03;
    public final /* synthetic */ C479229a A04;
    public final /* synthetic */ C62O A05;
    public final /* synthetic */ List A06;
    public final /* synthetic */ C03G A07;

    public RunnableC43158Ka2(C41922Jrn c41922Jrn, C41797Jnk c41797Jnk, C38569IQk c38569IQk, C479229a c479229a, C62O c62o, List list, C03G c03g, float f) {
        this.A02 = c41797Jnk;
        this.A07 = c03g;
        this.A04 = c479229a;
        this.A05 = c62o;
        this.A03 = c38569IQk;
        this.A00 = f;
        this.A01 = c41922Jrn;
        this.A06 = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A02;
            AbstractC36438HSt.A1M(c41797Jnk, "sub_navigation_bar_create_lazy_list");
            C03G c03g = this.A07;
            C479229a c479229a = this.A04;
            C29Y c29y = C29X.A02;
            C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165617oR.A0S(C0RG.A00, this.A05));
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            C29X c29xA00 = C61682qx.A00(null, C0RG.A0C, 0, AbstractC22352AkD.A04(this.A00));
            C41922Jrn c41922Jrn = this.A01;
            long jA0Q = AbstractC36437HSs.A0Q(c41922Jrn, EnumC40031Iyv.A1d);
            EnumC40031Iyv enumC40031Iyv = EnumC40031Iyv.A1W;
            C29X c29xA0Z = AbstractC22362AkN.A0Z(c29xA00, AbstractC22353AkE.A0n(0, AbstractC36437HSs.A0Q(c41922Jrn, enumC40031Iyv)), 0, jA0Q);
            long jA0Q2 = AbstractC36437HSs.A0Q(c41922Jrn, enumC40031Iyv);
            C23198Ayq c23198AyqA00 = Ca6.A00(c2h4A0V, null, AbstractC22352AkD.A0f(AbstractC36437HSs.A0Q(c41922Jrn, EnumC40031Iyv.A0l)), AbstractC22352AkD.A0f(jA0Q2), AbstractC22352AkD.A0f(AbstractC36437HSs.A0Q(c41922Jrn, enumC40031Iyv)));
            long jA04 = AbstractC165617oR.A04();
            C4FK c4fk = C120885mr.A0S;
            C41681s6 c41681s62 = c2h4A0V.A00;
            AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
            C77983jn c77983jn = anonymousClass050.A02;
            boolean z = anonymousClass050.A0Y;
            AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s62);
            List list = this.A06;
            AnonymousClass655.A02(anonymousClass655A0Y, list, new HV6(list, 21), C44013KpB.A00);
            AbstractC36438HSt.A1K(c41797Jnk, AbstractC165617oR.A0J(new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA0Z, null, AnonymousClass657.A08(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false), c41681s6, c2h4A0V, c29xA0d), "sub_navigation_bar_create_lazy_list", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A02, "sub_navigation_bar_create_lazy_list");
            throw th;
        }
    }
}
