package p000X;

import com.facebook.fds.text.FDSText;
import kotlin.jvm.functions.Function1;

/* renamed from: X.KaR */
/* loaded from: classes8.dex */
public final class RunnableC43183KaR implements Runnable {
    public static final String __redex_internal_original_name = "FDSSubNavigationBarKComponent$createLinkItem$lambda$32$$inlined$tracePoint$2";
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C41922Jrn A02;
    public final /* synthetic */ C41797Jnk A03;
    public final /* synthetic */ EnumC39816IvN A04;
    public final /* synthetic */ C38569IQk A05;
    public final /* synthetic */ BTQ A06;
    public final /* synthetic */ C23956BSt A07;
    public final /* synthetic */ InterfaceC881248q A08;
    public final /* synthetic */ C62O A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ C03G A0B;
    public final /* synthetic */ boolean A0C;

    public RunnableC43183KaR(C41922Jrn c41922Jrn, C41797Jnk c41797Jnk, EnumC39816IvN enumC39816IvN, C38569IQk c38569IQk, BTQ btq, C23956BSt c23956BSt, InterfaceC881248q interfaceC881248q, C62O c62o, String str, C03G c03g, long j, long j2, boolean z) {
        this.A03 = c41797Jnk;
        this.A0B = c03g;
        this.A09 = c62o;
        this.A00 = j;
        this.A01 = j2;
        this.A08 = interfaceC881248q;
        this.A0A = str;
        this.A07 = c23956BSt;
        this.A02 = c41922Jrn;
        this.A04 = enumC39816IvN;
        this.A0C = z;
        this.A05 = c38569IQk;
        this.A06 = btq;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A03;
            AbstractC36438HSt.A1M(c41797Jnk, "sub_navigation_bar_create_pressed_state_link");
            C03G c03g = this.A0B;
            C29Y c29y = C29X.A02;
            Integer num = C0RG.A00;
            C29X c29xA00 = C80U.A00(AbstractC165637oT.A0L(AbstractC165607oQ.A0d(null, AbstractC165617oR.A0S(num, this.A09)), AbstractC165607oQ.A0s(C0RG.A06, 0, this.A00), 0, this.A01), C0RG.A15, AbstractC165627oS.A0F());
            if (this.A0C) {
                c29xA00 = AbstractC22362AkN.A0H(c29xA00, this.A02.A02(EnumC40031Iyv.A0l), 0);
            }
            InterfaceC881248q interfaceC881248q = this.A08;
            C41681s6 c41681s6AgU = interfaceC881248q.AgU();
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
            C23956BSt c23956BSt = this.A07;
            SY2 sy2 = (SY2) c23956BSt.A00;
            if (sy2 != null) {
                c2h4A0V.A00(new IRE(sy2, EnumC40079Izt.SIZE_16, EnumC40081Izv.FILLED, (EnumC41571rt) this.A06.A01, (HTO) I1I.A0A(HTO.A00, AbstractC36438HSt.A0n(this.A02.A02(EnumC40031Iyv.A02))), C38569IQk.A06(this.A05)));
            }
            C38569IQk c38569IQk = this.A05;
            String str = c23956BSt.A04;
            boolean z = c23956BSt.A05;
            EnumC41571rt enumC41571rt = (EnumC41571rt) this.A06.A02;
            HTR htr = new HTR(22, c2h4A0V, c38569IQk);
            C1GB fDSText = new FDSText(enumC41571rt, null, EnumC39850Ivv.A07, null, null, str);
            if (z) {
                C41681s6 c41681s6 = c2h4A0V.A00;
                fDSText = AbstractC22355AkG.A0K((C1GB) htr.invoke(), c41681s6, AbstractC22360AkL.A0O(fDSText, c41681s6));
            }
            AbstractC36438HSt.A1K(c41797Jnk, AbstractC41981JtC.A02(new C41605JkL(this.A04, num, null), new JWS(this.A0A, (Function1) c23956BSt.A01), new K7J(AbstractC22352AkD.A05(this.A02.A06(EnumC40026Iyq.A0c, c41681s6AgU))), new C41590Jk6(EnumC39763IuW.A02, K7M.A00), AbstractC22354AkF.A0b(fDSText, c41681s6AgU, c2h4A0V, c29xA00), interfaceC881248q, "android.widget.Button", null, false), "sub_navigation_bar_create_pressed_state_link", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A03, "sub_navigation_bar_create_pressed_state_link");
            throw th;
        }
    }
}
