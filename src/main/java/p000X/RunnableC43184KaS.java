package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import kotlin.jvm.functions.Function2;

/* renamed from: X.KaS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43184KaS implements Runnable {
    public static final String __redex_internal_original_name = "FDSSubNavigationBarKComponent$createTabItem$$inlined$tracePoint$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C41922Jrn A02;
    public final /* synthetic */ C41797Jnk A03;
    public final /* synthetic */ C41797Jnk A04;
    public final /* synthetic */ C38283IEs A05;
    public final /* synthetic */ C38569IQk A06;
    public final /* synthetic */ C479229a A07;
    public final /* synthetic */ C2JG A08;
    public final /* synthetic */ Function2 A09;
    public final /* synthetic */ C03G A0A;
    public final /* synthetic */ boolean A0B;
    public final /* synthetic */ boolean A0C;
    public final /* synthetic */ boolean A0D;

    public RunnableC43184KaS(C41922Jrn c41922Jrn, C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, C38283IEs c38283IEs, C38569IQk c38569IQk, C479229a c479229a, C2JG c2jg, Function2 function2, C03G c03g, int i, int i2, boolean z, boolean z2, boolean z3) {
        this.A04 = c41797Jnk;
        this.A0A = c03g;
        this.A06 = c38569IQk;
        this.A0C = z;
        this.A03 = c41797Jnk2;
        this.A07 = c479229a;
        this.A02 = c41922Jrn;
        this.A05 = c38283IEs;
        this.A00 = i;
        this.A01 = i2;
        this.A0D = z2;
        this.A0B = z3;
        this.A08 = c2jg;
        this.A09 = function2;
    }

    /* JADX WARN: Not initialized variable reg: 14, insn: 0x012d: IGET (r1 I:X.Jnk) = (r14 I:X.KaS) X.KaS.A04 X.Jnk, block:B:24:0x012d */
    /* JADX WARN: Type inference failed for: r14v0, types: [X.KaS] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r14;
        EnumC39816IvN enumC39816IvN;
        Object objA0S;
        try {
            C41797Jnk c41797Jnk = this.A04;
            AbstractC36438HSt.A1M(c41797Jnk, "sub_navigation_bar_create_tab_item");
            C03G c03g = this.A0A;
            C38569IQk c38569IQk = this.A06;
            boolean z = this.A0C;
            C41797Jnk c41797Jnk2 = this.A03;
            C03G c03gA0x = AbstractC22352AkD.A0x();
            BTQ btq = (BTQ) AbstractC36435HSq.A1H(new RunnableC43084KXg(c41797Jnk2, c38569IQk, c03gA0x, z), "sub_navigation_bar_tab_colors", c03gA0x);
            C479229a c479229a = this.A07;
            EnumC41571rt enumC41571rt = (EnumC41571rt) btq.A00;
            C41922Jrn c41922Jrn = this.A02;
            C03G c03gA0x2 = AbstractC22352AkD.A0x();
            C62O c62o = (C62O) AbstractC36435HSq.A1H(new RunnableC43105KYb(enumC41571rt, c41922Jrn, c41797Jnk2, c479229a, c03gA0x2), "sub_navigation_bar_create_background_drawable", c03gA0x2);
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
            C38283IEs c38283IEs = this.A05;
            String str = c38283IEs.A01;
            String str2 = c38283IEs.A00;
            int i = this.A00;
            int i2 = this.A01;
            if (str2 != null) {
                str = str2;
            }
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s, %s", str, c479229a.AgU().A0Q(2132022719, Integer.valueOf(i + 1), Integer.valueOf(i2)));
            C24750yX.A0F(strLocaleSafe);
            if (this.A0D) {
                boolean z2 = this.A0B;
                C2JG c2jg = this.A08;
                C30002E4r c30002E4r = new C30002E4r(0, c38569IQk, c479229a, c41922Jrn);
                HTR htr = new HTR(23, c479229a, c38569IQk);
                C50366OOc c50366OOc = new C50366OOc(c38569IQk, 27);
                Function2 function2 = this.A09;
                AbstractC22360AkL.A1O(btq, c62o);
                AbstractC22360AkL.A1P(c41922Jrn, strLocaleSafe);
                AbstractC93744aC.A1L(c41797Jnk2, 9, c2jg);
                C03G c03gA0x3 = AbstractC22352AkD.A0x();
                objA0S = (AnonymousClass271) AbstractC36435HSq.A1H(new RunnableC43187KaV(c41922Jrn, c41797Jnk2, c41797Jnk2, enumC39816IvN, c38283IEs, btq, c479229a, c2jg, c62o, strLocaleSafe, htr, c50366OOc, function2, c30002E4r, c03gA0x3, z, z2), "sub_navigation_bar_create_tab_with_stateful_background", c03gA0x3);
            } else {
                C03G c03gA0x4 = AbstractC22352AkD.A0x();
                EnumC39816IvN enumC39816IvN2 = enumC39816IvN;
                objA0S = AbstractC36439HSu.A0S(new RunnableC43185KaT(c41922Jrn, c41797Jnk2, c41797Jnk2, enumC39816IvN2, c38283IEs, c38569IQk, btq, c479229a, this.A08, c62o, strLocaleSafe, c03gA0x4, z, this.A0B), "sub_navigation_bar_create_pressed_state_tab", c03gA0x4);
            }
            AbstractC36438HSt.A1K(c41797Jnk, objA0S, "sub_navigation_bar_create_tab_item", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(r14.A04, "sub_navigation_bar_create_tab_item");
            throw th;
        }
    }
}
