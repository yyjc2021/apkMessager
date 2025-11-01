package p000X;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.SpannableString;
import android.text.util.Linkify;
import android.widget.ImageView;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IRJ extends C1H4 {
    public C29X A00;
    public EnumC40032Iyw A01;
    public CharSequence A02;
    public CharSequence A03;
    public String A04;
    public String A05;
    public boolean A06;
    public boolean A07;
    public static final long A08 = AbstractC22358AkJ.A07();
    public static final long A09 = Double.doubleToRawLongBits(64.0d);
    public static final long A0A = AbstractC165627oS.A0B();
    public static final long A0C = Double.doubleToRawLongBits(30.0d);
    public static final long A0D = AbstractC165627oS.A0F();
    public static final long A0E = AbstractC165627oS.A0C();
    public static final long A0F = AbstractC165617oR.A03();
    public static final long A0B = AbstractC165627oS.A0G();

    public static final SpannableString A05(IRJ irj, CharSequence charSequence) {
        SpannableString spannableStringA0d = AbstractC36435HSq.A0d(charSequence);
        if (Build.VERSION.SDK_INT >= 29 && charSequence.length() != 0) {
            Linkify.addLinks(spannableStringA0d, 12, new HGV(irj, 4));
        }
        return spannableStringA0d;
    }

    public static final C1H4 A06(CharSequence charSequence, int i) {
        if (charSequence == null) {
            Integer num = C0RG.A00;
            long j = A0C;
            long j2 = A0E;
            return new IQJ(new C29X(null, null).A00(C61682qx.A00(null, C0RG.A0A, 0, A0F)), AbstractC22352AkD.A0f(j), null, AbstractC22352AkD.A0f(j2), null, Float.valueOf(50.0f), null, num, i);
        }
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0E;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2w;
        EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
        C29Y c29y = C29X.A02;
        return new IQY(null, C61682qx.A00(null, C0RG.A02, 0, A0D), enumC65342xb, null, enumC40033Iyx, enumC40028Iys, C39687ItF.A00, charSequence, null, null, null, 1, 0, false);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        long j;
        C1GB c1gbA06;
        C24750yX.A0G(c479229a, 0);
        EnumC40032Iyw enumC40032Iyw = this.A01;
        Drawable drawableA00 = enumC40032Iyw != null ? AbstractC41132Jch.A00(c479229a, C43754Kkc.A00(enumC40032Iyw, c479229a, 37), new Object[]{enumC40032Iyw}) : null;
        C2JG c2jgA00 = C2JB.A00(c479229a, C43762Kkk.A01(this, 40));
        Boolean boolValueOf = Boolean.valueOf(this.A06);
        CharSequence charSequence = this.A02;
        AbstractC51102Nw.A00(c479229a, new C36564HYr(c2jgA00, this, (InterfaceC09350Kg) null, 26), new Object[]{boolValueOf, charSequence});
        boolean z = this.A05 == null && charSequence == null;
        C29X c29x = this.A00;
        Integer num = C0RG.A0C;
        C61672qw c61672qwA0q = AbstractC165607oQ.A0q(num, 1.0f, 1);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c61672qwA0q);
        C28u c28u = C28u.FLEX_START;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String str = this.A04;
        long j2 = A09;
        Integer num2 = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, num2, 0, j2), num, 0, j2);
        C29X c29xA0L = AbstractC22361AkM.A0L(null, 1);
        C28u c28u2 = C28u.CENTER;
        C29X c29xA002 = c29xA00.A00(C61692qy.A01(c29xA0L, num2, c28u2, 1));
        C29X c29xA0U = AbstractC22360AkL.A0U(null, num, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        if (str != null || this.A06) {
            j = A0A;
            C29X c29xA003 = c29xA00.A00(AbstractC120875mq.A00(AbstractC165637oT.A0Q(null, num2, AbstractC42038JuL.A03(c2h4A0V2, EnumC40033Iyx.A1R, null), 2), 0.14f));
            IL8 il8 = new IL8();
            il8.A00 = j;
            il8.A01 = c29xA003;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V2.A00(il8);
        } else {
            j = A0A;
            c2h4A0V2.A00(new IQJ(null, AbstractC22352AkD.A0f(j), AbstractC22352AkD.A0f(j2), AbstractC22352AkD.A0f(j2), null, null, null, num2, 0));
        }
        if (drawableA00 != null) {
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            long j3 = A08;
            AbstractC22358AkJ.A1E(new C38525IOs(drawableA00, ImageView.ScaleType.CENTER_CROP, AbstractC120875mq.A00(AbstractC165637oT.A0N(C61682qx.A00(null, num2, 0, j3), AbstractC165607oQ.A0s(num, 0, j3), num2, c28u2, 1), 0.4f)), c41681s63, c2h4A0V3, c2h4A0V2, c29xA002);
        }
        if (str != null && str.length() != 0) {
            InterfaceC162197iL interfaceC162197iLA02 = C5LL.A02(str, null);
            c2h4A0V2.A00(new C38594IRl(null, null, null, ImageView.ScaleType.CENTER_CROP, null, C53U.A00(AbstractC22358AkJ.A01(c2h4A0V2, j)), interfaceC162197iLA02, new BPE(8, 0, 6), c29xA002, "RichEntityComponentBlur", 0, false, true));
            c2h4A0V2.A00(new C38594IRl(null, null, null, ImageView.ScaleType.FIT_CENTER, null, C53U.A00(AbstractC22358AkJ.A01(c2h4A0V2, j)), interfaceC162197iLA02, null, c29xA002, "RichEntityComponent", 0, false, true));
        }
        AbstractC22354AkF.A1J(c41681s62, c2h4A0V2, c2h4A0V, c29xA0U);
        CharSequence charSequence2 = (CharSequence) c2jgA00.A00();
        C29X c29xA0N = AbstractC165637oT.A0N(C61672qw.A00(null, C0RG.A01, 1.0f, 1), AbstractC22353AkE.A0n(0, A0B), num2, c28u2, 1);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
        if (!z) {
            C41681s6 c41681s64 = c2h4A0V4.A00;
            AbstractC22359AkK.A1I(new IQY(null, null, EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A2Q, EnumC40028Iys.A14, C39687ItF.A00, this.A03, null, null, null, 0, 0, false), c41681s64, AbstractC165627oS.A0V(c41681s64), c2h4A0V4);
            c2h4A0V4.A00(A06(this.A05, 1));
            if (charSequence2 == null || charSequence2.length() != 0) {
                c1gbA06 = A06(charSequence2, 2);
            }
            AbstractC22354AkF.A1J(c41681s62, c2h4A0V4, c2h4A0V, c29xA0N);
            return C2H5.A0m(c41681s6, c2h4A0V, c29xA0d, c28u, enumC49622Gn);
        }
        c1gbA06 = new IQY(null, null, EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A2w, EnumC40028Iys.A14, C39687ItF.A00, AbstractC480029j.A09(c2h4A0V4, this.A03, 2132026349), null, null, null, 0, 0, false);
        c2h4A0V4.A00(c1gbA06);
        AbstractC22354AkF.A1J(c41681s62, c2h4A0V4, c2h4A0V, c29xA0N);
        return C2H5.A0m(c41681s6, c2h4A0V, c29xA0d, c28u, enumC49622Gn);
    }
}
