package p000X;

import android.graphics.drawable.StateListDrawable;
import com.facebook.fds.text.FDSText;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.KaU */
/* loaded from: classes8.dex */
public final class RunnableC43186KaU implements Runnable {
    public static final String __redex_internal_original_name = "FDSSubNavigationBarStatefulItems$createStatefulLinkItem$lambda$13$$inlined$tracePoint$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C41922Jrn A02;
    public final /* synthetic */ C41797Jnk A03;
    public final /* synthetic */ EnumC39816IvN A04;
    public final /* synthetic */ BTQ A05;
    public final /* synthetic */ C23956BSt A06;
    public final /* synthetic */ InterfaceC881248q A07;
    public final /* synthetic */ C62O A08;
    public final /* synthetic */ Integer A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ Function0 A0B;
    public final /* synthetic */ Function2 A0C;
    public final /* synthetic */ C03G A0D;
    public final /* synthetic */ boolean A0E;

    public RunnableC43186KaU(C41922Jrn c41922Jrn, C41797Jnk c41797Jnk, EnumC39816IvN enumC39816IvN, BTQ btq, C23956BSt c23956BSt, InterfaceC881248q interfaceC881248q, C62O c62o, Integer num, String str, Function0 function0, Function2 function2, C03G c03g, long j, long j2, boolean z) {
        this.A03 = c41797Jnk;
        this.A0D = c03g;
        this.A0C = function2;
        this.A08 = c62o;
        this.A04 = enumC39816IvN;
        this.A00 = j;
        this.A01 = j2;
        this.A06 = c23956BSt;
        this.A0A = str;
        this.A07 = interfaceC881248q;
        this.A0E = z;
        this.A02 = c41922Jrn;
        this.A05 = btq;
        this.A0B = function0;
        this.A09 = num;
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00f2: IGET (r1 I:X.Jnk) = (r4 I:X.KaU) X.KaU.A03 X.Jnk, block:B:59:0x00f2 */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.KaU] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r4;
        EnumC39822IvT enumC39822IvT;
        try {
            C41797Jnk c41797Jnk = this.A03;
            AbstractC36438HSt.A1M(c41797Jnk, "sub_navigation_bar_create_link_with_stateful_background");
            C03G c03g = this.A0D;
            C29Y c29y = C29X.A02;
            Function2 function2 = this.A0C;
            C29X c29xA00 = C80U.A00(AbstractC165637oT.A0L(C61692qy.A01(null, C0RG.A00, function2 != null ? (StateListDrawable) function2.invoke(this.A08, this.A04) : null, 2), AbstractC165607oQ.A0s(C0RG.A06, 0, this.A00), 0, this.A01), C0RG.A15, AbstractC165627oS.A0F());
            C23956BSt c23956BSt = this.A06;
            C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0U(AbstractC22360AkL.A0W(c29xA00, (Function1) c23956BSt.A01, 2), this.A0A, 0), C0RG.A01, "android.widget.Button", 0);
            if (this.A0E) {
                c29xA01 = AbstractC22362AkN.A0H(c29xA01, this.A02.A02(EnumC40031Iyv.A0l), 0);
            }
            C41681s6 c41681s6AgU = this.A07.AgU();
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
            SY2 sy2 = (SY2) c23956BSt.A00;
            if (sy2 != null) {
                EnumC40081Izv enumC40081Izv = EnumC40081Izv.FILLED;
                EnumC40079Izt enumC40079Izt = EnumC40079Izt.SIZE_16;
                EnumC41571rt enumC41571rt = (EnumC41571rt) this.A05.A01;
                int iIntValue = this.A09.intValue();
                if (iIntValue == 0) {
                    enumC39822IvT = EnumC39822IvT.A07;
                } else if (iIntValue == 1) {
                    enumC39822IvT = EnumC39822IvT.A03;
                } else {
                    if (iIntValue != 2) {
                        throw C18N.A16();
                    }
                    enumC39822IvT = EnumC39822IvT.A02;
                }
                c2h4A0V.A00(new IRE(sy2, enumC40079Izt, enumC40081Izv, enumC41571rt, (HTO) I1I.A0A(HTO.A00, AbstractC36438HSt.A0n(this.A02.A02(EnumC40031Iyv.A02))), enumC39822IvT));
            }
            String str = c23956BSt.A04;
            boolean z = c23956BSt.A05;
            EnumC41571rt enumC41571rt2 = (EnumC41571rt) this.A05.A02;
            Function0 function0 = this.A0B;
            C1GB fDSText = new FDSText(enumC41571rt2, null, EnumC39850Ivv.A07, null, null, str);
            if (z) {
                C41681s6 c41681s6 = c2h4A0V.A00;
                fDSText = AbstractC22355AkG.A0K((C1GB) function0.invoke(), c41681s6, AbstractC22360AkL.A0O(fDSText, c41681s6));
            }
            AbstractC36438HSt.A1K(c41797Jnk, AbstractC22354AkF.A0b(fDSText, c41681s6AgU, c2h4A0V, c29xA01), "sub_navigation_bar_create_link_with_stateful_background", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(r4.A03, "sub_navigation_bar_create_link_with_stateful_background");
            throw th;
        }
    }
}
