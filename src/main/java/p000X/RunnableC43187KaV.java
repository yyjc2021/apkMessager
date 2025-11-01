package p000X;

import android.graphics.drawable.StateListDrawable;
import com.facebook.fds.text.FDSText;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.KaV */
/* loaded from: classes8.dex */
public final class RunnableC43187KaV implements Runnable {
    public static final String __redex_internal_original_name = "FDSSubNavigationBarStatefulItems$createStatefulTabItem$lambda$8$$inlined$tracePoint$1";
    public final /* synthetic */ C41922Jrn A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ EnumC39816IvN A03;
    public final /* synthetic */ C38283IEs A04;
    public final /* synthetic */ BTQ A05;
    public final /* synthetic */ InterfaceC881248q A06;
    public final /* synthetic */ C2JG A07;
    public final /* synthetic */ C62O A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ Function0 A0A;
    public final /* synthetic */ Function0 A0B;
    public final /* synthetic */ Function2 A0C;
    public final /* synthetic */ Function3 A0D;
    public final /* synthetic */ C03G A0E;
    public final /* synthetic */ boolean A0F;
    public final /* synthetic */ boolean A0G;

    public RunnableC43187KaV(C41922Jrn c41922Jrn, C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, EnumC39816IvN enumC39816IvN, C38283IEs c38283IEs, BTQ btq, InterfaceC881248q interfaceC881248q, C2JG c2jg, C62O c62o, String str, Function0 function0, Function0 function02, Function2 function2, Function3 function3, C03G c03g, boolean z, boolean z2) {
        this.A02 = c41797Jnk;
        this.A0E = c03g;
        this.A00 = c41922Jrn;
        this.A0C = function2;
        this.A08 = c62o;
        this.A03 = enumC39816IvN;
        this.A0G = z;
        this.A04 = c38283IEs;
        this.A09 = str;
        this.A06 = interfaceC881248q;
        this.A0F = z2;
        this.A05 = btq;
        this.A01 = c41797Jnk2;
        this.A0A = function0;
        this.A0B = function02;
        this.A0D = function3;
        this.A07 = c2jg;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A02;
            AbstractC36438HSt.A1M(c41797Jnk, "sub_navigation_bar_create_tab_with_stateful_background");
            C03G c03g = this.A0E;
            C29Y c29y = C29X.A02;
            long jA0Q = AbstractC36437HSs.A0Q(this.A00, EnumC40031Iyv.A1W);
            Integer num = C0RG.A06;
            C29X c29xA0N = AbstractC22362AkN.A0N(C61682qx.A00(null, num, 0, jA0Q), r9.A02(EnumC40031Iyv.A1d), 0);
            Function2 function2 = this.A0C;
            C29X c29xA01 = C61692qy.A01(c29xA0N, C0RG.A00, function2 != null ? (StateListDrawable) function2.invoke(this.A08, this.A03) : null, 2);
            boolean z = this.A0G;
            C29X c29xA0R = AbstractC165637oT.A0R(c29xA01, num, 2, z);
            C38283IEs c38283IEs = this.A04;
            C29X c29xA012 = C61692qy.A01(AbstractC165637oT.A0U(AbstractC22360AkL.A0W(c29xA0R, c38283IEs.A02, 2), this.A09, 0), C0RG.A01, "android.widget.TabWidget", 0);
            if (this.A0F) {
                c29xA012 = AbstractC22362AkN.A0H(c29xA012, r9.A02(EnumC40031Iyv.A0l), 0);
            }
            C41681s6 c41681s6AgU = this.A06.AgU();
            AbstractC36438HSt.A1K(c41797Jnk, AbstractC165607oQ.A0c(new FDSText((EnumC41571rt) this.A05.A02, null, z ? EnumC39850Ivv.A07 : EnumC39850Ivv.A06, null, null, c38283IEs.A01), c41681s6AgU, AbstractC165627oS.A0V(c41681s6AgU), c29xA012), "sub_navigation_bar_create_tab_with_stateful_background", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A02, "sub_navigation_bar_create_tab_with_stateful_background");
            throw th;
        }
    }
}
