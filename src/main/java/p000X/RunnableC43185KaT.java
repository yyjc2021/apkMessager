package p000X;

import com.facebook.fds.text.FDSText;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.KaT */
/* loaded from: classes8.dex */
public final class RunnableC43185KaT implements Runnable {
    public static final String __redex_internal_original_name = "FDSSubNavigationBarKComponent$createTabItem$lambda$11$$inlined$tracePoint$1";
    public final /* synthetic */ C41922Jrn A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ EnumC39816IvN A03;
    public final /* synthetic */ C38283IEs A04;
    public final /* synthetic */ C38569IQk A05;
    public final /* synthetic */ BTQ A06;
    public final /* synthetic */ C479229a A07;
    public final /* synthetic */ C2JG A08;
    public final /* synthetic */ C62O A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ C03G A0B;
    public final /* synthetic */ boolean A0C;
    public final /* synthetic */ boolean A0D;

    public RunnableC43185KaT(C41922Jrn c41922Jrn, C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, EnumC39816IvN enumC39816IvN, C38283IEs c38283IEs, C38569IQk c38569IQk, BTQ btq, C479229a c479229a, C2JG c2jg, C62O c62o, String str, C03G c03g, boolean z, boolean z2) {
        this.A02 = c41797Jnk;
        this.A0B = c03g;
        this.A00 = c41922Jrn;
        this.A09 = c62o;
        this.A07 = c479229a;
        this.A04 = c38283IEs;
        this.A0A = str;
        this.A03 = enumC39816IvN;
        this.A0D = z;
        this.A0C = z2;
        this.A05 = c38569IQk;
        this.A06 = btq;
        this.A01 = c41797Jnk2;
        this.A08 = c2jg;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A02;
            AbstractC36438HSt.A1M(c41797Jnk, "sub_navigation_bar_create_pressed_state_tab");
            C03G c03g = this.A0B;
            C29Y c29y = C29X.A02;
            C41922Jrn c41922Jrn = this.A00;
            C29X c29xA0N = AbstractC22362AkN.A0N(C61682qx.A00(null, C0RG.A06, 0, AbstractC36437HSs.A0Q(c41922Jrn, EnumC40031Iyv.A1W)), c41922Jrn.A02(EnumC40031Iyv.A1d), 0);
            Integer num = C0RG.A00;
            C29X c29xA0T = AbstractC165637oT.A0T(c29xA0N, num, this.A09);
            if (this.A0C) {
                c29xA0T = AbstractC22362AkN.A0H(c29xA0T, c41922Jrn.A02(EnumC40031Iyv.A0l), 0);
            }
            C479229a c479229a = this.A07;
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            C38283IEs c38283IEs = this.A04;
            String str = c38283IEs.A01;
            boolean z = this.A0D;
            AnonymousClass271 anonymousClass271A0c = AbstractC165607oQ.A0c(new FDSText((EnumC41571rt) this.A06.A02, null, z ? EnumC39850Ivv.A07 : EnumC39850Ivv.A06, null, null, str), c41681s6, c2h4A0V, c29xA0T);
            Function1 function1 = c38283IEs.A02;
            String str2 = this.A0A;
            C24750yX.A0G(function1, 3);
            JWS jws = new JWS();
            jws.A01 = str2;
            jws.A02 = function1;
            jws.A00 = new C26736Cij();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC36438HSt.A1K(c41797Jnk, AbstractC41981JtC.A02(new C41605JkL(this.A03, num, null), jws, new K7J(AbstractC22352AkD.A05(c41922Jrn.A06(EnumC40026Iyq.A0c, c41681s6))), new C41590Jk6(EnumC39763IuW.A02, K7M.A00), anonymousClass271A0c, c479229a, "android.widget.TabWidget", null, z), "sub_navigation_bar_create_pressed_state_tab", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A02, "sub_navigation_bar_create_pressed_state_tab");
            throw th;
        }
    }
}
