package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import kotlin.jvm.functions.Function2;

/* renamed from: X.KaP, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43181KaP implements Runnable {
    public static final String __redex_internal_original_name = "FDSSubNavigationBarKComponent$createLinkItem$$inlined$tracePoint$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C41922Jrn A02;
    public final /* synthetic */ C41797Jnk A03;
    public final /* synthetic */ C41797Jnk A04;
    public final /* synthetic */ C38569IQk A05;
    public final /* synthetic */ C23956BSt A06;
    public final /* synthetic */ InterfaceC881248q A07;
    public final /* synthetic */ Function2 A08;
    public final /* synthetic */ C03G A09;
    public final /* synthetic */ boolean A0A;
    public final /* synthetic */ boolean A0B;

    public RunnableC43181KaP(C41922Jrn c41922Jrn, C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, C38569IQk c38569IQk, C23956BSt c23956BSt, InterfaceC881248q interfaceC881248q, Function2 function2, C03G c03g, int i, int i2, boolean z, boolean z2) {
        this.A04 = c41797Jnk;
        this.A09 = c03g;
        this.A05 = c38569IQk;
        this.A03 = c41797Jnk2;
        this.A02 = c41922Jrn;
        this.A07 = interfaceC881248q;
        this.A06 = c23956BSt;
        this.A00 = i;
        this.A01 = i2;
        this.A0B = z;
        this.A0A = z2;
        this.A08 = function2;
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0149: IGET (r1 I:X.Jnk) = (r5 I:X.KaP) X.KaP.A04 X.Jnk, block:B:31:0x0149 */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.KaP] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r5;
        EnumC39816IvN enumC39816IvN;
        String strLocaleSafe;
        Object obj;
        try {
            C41797Jnk c41797Jnk = this.A04;
            AbstractC36438HSt.A1M(c41797Jnk, "sub_navigation_bar_create_link_item");
            C03G c03g = this.A09;
            C38569IQk c38569IQk = this.A05;
            C41797Jnk c41797Jnk2 = this.A03;
            C03G c03gA0x = AbstractC22352AkD.A0x();
            BTQ btq = (BTQ) AbstractC36435HSq.A1H(new KWF(c41797Jnk2, c38569IQk, c03gA0x), "sub_navigation_bar_link_colors", c03gA0x);
            C41922Jrn c41922Jrn = this.A02;
            EnumC40031Iyv enumC40031Iyv = EnumC40031Iyv.A1d;
            long jA0Q = AbstractC36437HSs.A0Q(c41922Jrn, enumC40031Iyv);
            EnumC40031Iyv enumC40031Iyv2 = EnumC40031Iyv.A1W;
            long jA0Q2 = AbstractC36437HSs.A0Q(c41922Jrn, enumC40031Iyv2);
            int iIntValue = c38569IQk.A01.intValue();
            if (iIntValue == 0) {
                enumC39816IvN = EnumC39816IvN.A05;
            } else if (iIntValue == 1) {
                enumC39816IvN = EnumC39816IvN.A06;
            } else {
                if (iIntValue != 2) {
                    throw C18N.A16();
                }
                enumC39816IvN = EnumC39816IvN.A03;
            }
            C03G c03gA0x2 = AbstractC22352AkD.A0x();
            InterfaceC881248q interfaceC881248q = this.A07;
            C62O c62o = (C62O) AbstractC36435HSq.A1H(new RunnableC43104KYa(c41922Jrn, c41797Jnk2, btq, interfaceC881248q, c03gA0x2), "sub_navigation_bar_create_link_item_drawable", c03gA0x2);
            C23956BSt c23956BSt = this.A06;
            String str = c23956BSt.A04;
            String str2 = c23956BSt.A03;
            boolean z = c23956BSt.A05;
            String strA0t = c23956BSt.A02;
            int i = this.A00;
            int i2 = this.A01;
            if (str2 != null) {
                str = str2;
            }
            C41681s6 c41681s6AgU = interfaceC881248q.AgU();
            String strA0Q = c41681s6AgU.A0Q(2132022719, Integer.valueOf(i + 1), Integer.valueOf(i2));
            if (z) {
                if (strA0t == null) {
                    strA0t = C18N.A0t(c41681s6AgU.A0C, 2132022720);
                }
                strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s, %s, %s", str, strA0Q, strA0t);
            } else {
                strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s, %s", str, strA0Q);
            }
            C24750yX.A0F(strLocaleSafe);
            if (this.A0B) {
                boolean z2 = this.A0A;
                HTR htr = new HTR(21, interfaceC881248q, c38569IQk);
                Integer num = c38569IQk.A01;
                Function2 function2 = this.A08;
                C18O.A1L(btq, 2, c62o);
                C24750yX.A0G(strLocaleSafe, 6);
                AbstractC93744aC.A1L(c41797Jnk2, 8, num);
                long jA0Q3 = AbstractC36437HSs.A0Q(c41922Jrn, enumC40031Iyv);
                long jA0Q4 = AbstractC36437HSs.A0Q(c41922Jrn, enumC40031Iyv2);
                C03G c03gA0x3 = AbstractC22352AkD.A0x();
                obj = (AnonymousClass271) AbstractC36435HSq.A1H(new RunnableC43186KaU(c41922Jrn, c41797Jnk2, enumC39816IvN, btq, c23956BSt, interfaceC881248q, c62o, num, strLocaleSafe, htr, function2, c03gA0x3, jA0Q4, jA0Q3, z2), "sub_navigation_bar_create_link_with_stateful_background", c03gA0x3);
            } else {
                C03G c03gA0x4 = AbstractC22352AkD.A0x();
                obj = (C1GB) AbstractC36435HSq.A1H(new RunnableC43183KaR(c41922Jrn, c41797Jnk2, enumC39816IvN, c38569IQk, btq, c23956BSt, interfaceC881248q, c62o, strLocaleSafe, c03gA0x4, jA0Q2, jA0Q, this.A0A), "sub_navigation_bar_create_pressed_state_link", c03gA0x4);
            }
            AbstractC36438HSt.A1K(c41797Jnk, obj, "sub_navigation_bar_create_link_item", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(r5.A04, "sub_navigation_bar_create_link_item");
            throw th;
        }
    }
}
