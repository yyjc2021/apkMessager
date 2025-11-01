package p000X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.Ka1, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43157Ka1 implements Runnable {
    public static final String __redex_internal_original_name = "FDSSubNavigationBarKComponent$render$lambda$25$$inlined$tracePoint$3";
    public final /* synthetic */ float A00;
    public final /* synthetic */ C41922Jrn A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ C38569IQk A03;
    public final /* synthetic */ C479229a A04;
    public final /* synthetic */ C62O A05;
    public final /* synthetic */ List A06;
    public final /* synthetic */ C03G A07;

    public RunnableC43157Ka1(C41922Jrn c41922Jrn, C41797Jnk c41797Jnk, C38569IQk c38569IQk, C479229a c479229a, C62O c62o, List list, C03G c03g, float f) {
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
            AbstractC36438HSt.A1M(c41797Jnk, "sub_navigation_bar_create_horizontal_scroll");
            C03G c03g = this.A07;
            C479229a c479229a = this.A04;
            C29Y c29y = C29X.A02;
            C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165617oR.A0S(C0RG.A00, this.A05));
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            C29X c29xA00 = C61682qx.A00(null, C0RG.A0C, 0, AbstractC22352AkD.A04(this.A00));
            C41922Jrn c41922Jrn = this.A01;
            C29X c29xA0Z = AbstractC22362AkN.A0Z(c29xA00, AbstractC22353AkE.A0n(0, AbstractC36437HSs.A0Q(c41922Jrn, EnumC40031Iyv.A1W)), 0, AbstractC36437HSs.A0Q(c41922Jrn, EnumC40031Iyv.A1d));
            long jA0P = AbstractC36437HSs.A0P();
            long jA04 = AbstractC165617oR.A04();
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            Iterator it = this.A06.iterator();
            while (it.hasNext()) {
                AbstractC22357AkI.A1J(c2h4A0V2, it);
            }
            AbstractC36438HSt.A1K(c41797Jnk, AbstractC165617oR.A0J(new BtZ(C2H5.A0T(c41681s62, c2h4A0V2), c29xA0Z, null, null, null, 1, jA04, jA0P, false, false), c41681s6, c2h4A0V, c29xA0d), "sub_navigation_bar_create_horizontal_scroll", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A02, "sub_navigation_bar_create_horizontal_scroll");
            throw th;
        }
    }
}
