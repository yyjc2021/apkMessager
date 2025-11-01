package p000X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.BpO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25033BpO extends C1H4 {
    public static final long A06 = Double.doubleToRawLongBits(138.0d);
    public C45761zk A00;
    public MigColorScheme A01;
    public Function0 A02;
    public Function1 A03;
    public Function1 A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int iA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 1.0f, 1));
        C28u c28u = C28u.CENTER;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A05) {
            float fA05 = AbstractC165637oT.A05(c2h4A0V, 18.0d);
            float[] fArr = new float[8];
            fArr[iA1b] = fA05;
            AbstractC22360AkL.A1U(fArr, fA05);
            AbstractC165637oT.A1U(fArr, 0.0f);
            Integer num2 = C0RG.A00;
            C29X c29xA00 = C61682qx.A00(AbstractC165637oT.A0P(null, num2, iA1b), C0RG.A0C, iA1b, A06);
            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.BOTTOM_TOP;
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColors(new int[]{iA1b, this.A01.BCC()});
            gradientDrawable.setOrientation(orientation);
            gradientDrawable.setShape(iA1b);
            gradientDrawable.setCornerRadii(fArr);
            c2h4A0V.A00(C2H5.A0B(c2h4A0V.A00, null, C61682qx.A00(AbstractC22362AkN.A0R(c29xA00, AbstractC165607oQ.A0t(num2, gradientDrawable, 2)), C0RG.A0N, 1, AbstractC165617oR.A04())));
        }
        C29X c29xA002 = C61682qx.A00(AbstractC22361AkM.A0L(null, 1), C0RG.A0N, 1, Double.doubleToRawLongBits(25.0d));
        long jA0G = AbstractC165627oS.A0G();
        long jA0E = AbstractC165627oS.A0E();
        Integer num3 = C0RG.A1G;
        C29X c29xA0U = AbstractC22362AkN.A0U(c29xA002, AbstractC165607oQ.A0s(num3, iA1b, jA0G), iA1b, jA0E);
        Integer num4 = C0RG.A00;
        C29X c29xA003 = C61672qw.A00(c29xA0U, num4, 100.0f, iA1b);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        EnumC49622Gn enumC49622Gn2 = EnumC49622Gn.FLEX_START;
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        long jA07 = AbstractC22358AkJ.A07();
        C29X c29xA004 = C61682qx.A00(null, num4, iA1b, jA07);
        Integer num5 = C0RG.A0C;
        C29X c29xA005 = C61682qx.A00(c29xA004, num5, iA1b, jA07);
        GradientDrawable gradientDrawableA09 = AbstractC22355AkG.A09(1);
        gradientDrawableA09.setColor(this.A01.BCK());
        C29X c29xA01 = C61692qy.A01(c29xA005, num4, gradientDrawableA09, 2);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
        C50202Iy c50202Iy = C50202Iy.A01;
        C24750yX.A0C(c50202Iy);
        C41681s6 c41681s65 = c2h4A0V4.A00;
        Drawable drawableA05 = c50202Iy.A05(C41681s6.A00(c41681s65), C2J0.A0D);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(28.0d);
        AbstractC22363AkO.A0w(drawableA05, c41681s65, c2h4A0V4, C61682qx.A00(C61682qx.A00(null, num4, iA1b, jDoubleToRawLongBits), num5, iA1b, jDoubleToRawLongBits), iA1b);
        C2H4 c2h4A0P = AbstractC22360AkL.A0P(C2H5.A0B(c41681s64, c2h4A0V4, c29xA01), c41681s64, c2h4A0V3);
        C29X c29xA0N = AbstractC165637oT.A0N(C61672qw.A00(null, num, 100.0f, iA1b), AbstractC165607oQ.A0s(num3, iA1b, jA0G), num4, c28u, 1);
        String strA08 = AbstractC480029j.A08(c2h4A0P, 2132026585);
        C29T c29t = C29T.A05;
        C29W c29w = C29W.A08;
        C29V c29v = C29V.A0G;
        MigColorScheme migColorScheme = this.A01;
        c2h4A0P.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA0N, c29w, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, iA1b, true, iA1b, iA1b, iA1b, iA1b));
        long jA0C = AbstractC165627oS.A0C();
        C29X c29xA0N2 = AbstractC165637oT.A0N(C61682qx.A00(C61682qx.A00(null, num4, iA1b, jA0C), num4, iA1b, jA0C), AbstractC22354AkF.A0o(iA1b, AbstractC165627oS.A0F()), num4, c28u, 1);
        C45761zk c45761zk = this.A00;
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A0x;
        EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
        AbstractC22363AkO.A0w(c45761zk.A0B(enumC34131dQ, enumC45771zl, migColorScheme.BMz()), c2h4A0P.A00, c2h4A0P, c29xA0N2, iA1b);
        c2h4A0V3.A00(C2H5.A0l(c41681s64, c2h4A0P, null, c28u, enumC49622Gn));
        c2h4A0V2.A00(C2H5.A0n(c41681s63, c2h4A0V3, null, enumC49622Gn2));
        EnumC49622Gn enumC49622Gn3 = EnumC49622Gn.FLEX_END;
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s63);
        C29X c29xA0N3 = AbstractC165637oT.A0N(null, AbstractC165607oQ.A0s(C0RG.A0B, iA1b, AbstractC165617oR.A06()), num4, c28u, 1);
        C41681s6 c41681s66 = c2h4A0V5.A00;
        C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s66);
        MigColorScheme migColorScheme2 = this.A01;
        Function1 function1 = this.A03;
        Function1 function12 = this.A04;
        AbstractC22360AkL.A0x(1, 2, migColorScheme2, function1, function12);
        C24173BbW c24173BbW = new C24173BbW();
        c24173BbW.A00 = migColorScheme2;
        c24173BbW.A01 = function1;
        c24173BbW.A02 = function12;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1I(c24173BbW, c41681s66, c2h4A0V6, c2h4A0V5, c29xA0N3);
        c2h4A0V5.A00(new C4A4(ImageView.ScaleType.CENTER_INSIDE, EnumC34131dQ.A2J, enumC45771zl, AbstractC165637oT.A0N(C61672qw.A00(null, num, 100.0f, iA1b), AbstractC165607oQ.A0t(num3, C29962E3d.A00(this, 30), 2), num4, c28u, 1), EnumC45781zm.A0J, this.A01, num));
        c2h4A0V2.A00(C2H5.A0n(c41681s63, c2h4A0V5, null, enumC49622Gn3));
        return AbstractC22354AkF.A0b(C2H5.A0X(c41681s62, c2h4A0V2, c29xA003), c41681s6, c2h4A0V, c29xA0d);
    }
}
