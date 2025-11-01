package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.BqI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25089BqI extends C1H4 {
    public static final long A09 = AbstractC165617oR.A03();
    public MigColorScheme A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public List A05;
    public Function1 A06;
    public Function2 A07;
    public boolean A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(!this.A08 ? 0.0d : 68.0d);
        C29Y c29y = C29X.A02;
        long jA00 = AbstractC26269Cae.A00(c479229a);
        Integer num = C0RG.A0C;
        C29X c29xA0Y = AbstractC22362AkN.A0Y(C61682qx.A00(null, num, 0, jA00), AbstractC22353AkE.A0n(0, AbstractC165617oR.A06()), 0, jDoubleToRawLongBits);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        long jA05 = C18O.A05(enumC45451zD);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
        C23198Ayq c23198AyqA00 = Ca6.A00(c479229a, null, AbstractC22352AkD.A0f(C18O.A05(enumC45451zD2)), AbstractC22352AkD.A0f(jA05), AbstractC22352AkD.A0f(C18O.A05(enumC45451zD)));
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
        C120905mt c120905mt = anonymousClass655A0Y.A01;
        C29962E3d c29962E3dA00 = C29962E3d.A00(this, 28);
        Integer num2 = C0RG.A1G;
        C29X c29xA0T = AbstractC165637oT.A0T(null, num2, c29962E3dA00);
        long jA0E = AbstractC165627oS.A0E();
        MigColorScheme migColorScheme = this.A00;
        int iBCK = migColorScheme.BCK();
        long jA0H = AbstractC165627oS.A0H();
        C41681s6 c41681s62 = anonymousClass655A0Y.A00;
        C6G4 c6g4A0O = AbstractC22355AkG.A0O(c41681s62, true);
        AbstractC22361AkM.A1L(anonymousClass655A0Y, c6g4A0O, iBCK, jA0E);
        AbstractC22360AkL.A1H(anonymousClass655A0Y, c6g4A0O, jA0H);
        c6g4A0O.A2X(0);
        c6g4A0O.A2c(0);
        c6g4A0O.A2b(0);
        AbstractC22361AkM.A1N(c6g4A0O, false);
        C29X c29xA00 = C61682qx.A00(null, num, 0, AbstractC26269Cae.A00(anonymousClass655A0Y));
        long j = A09;
        C29X c29xA0U = AbstractC22362AkN.A0U(C61682qx.A00(c29xA00, C0RG.A07, 0, j), AbstractC165607oQ.A0s(num2, 0, j), 0, C18O.A05(enumC45451zD));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        C50202Iy c50202Iy = C50202Iy.A01;
        C24750yX.A0C(c50202Iy);
        C41681s6 c41681s63 = c2h4A0V.A00;
        AbstractC22363AkO.A0w(c50202Iy.A05(C41681s6.A00(c41681s63), C2J0.A0D), c41681s63, c2h4A0V, C61672qw.A00(AbstractC165637oT.A0P(null, C0RG.A01, 0), C0RG.A0Y, 1.0f, 1), 0);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132026402);
        C29W c29w = C29W.A04;
        C29T c29t = C29T.A03;
        c120905mt.A00(AbstractC22359AkK.A0Q(AbstractC165607oQ.A0c(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC22362AkN.A0H(null, AbstractC22352AkD.A00(enumC45451zD2), 0), c29w, EnumC49722Gy.A04, C29V.A0B, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false), c41681s62, c2h4A0V, c29xA0U), c29xA0T, c6g4A0O));
        AnonymousClass655.A02(anonymousClass655A0Y, this.A05, C29782DyP.A00, C22602AoL.A01(this, 23));
        return new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA0Y, null, AnonymousClass657.A08(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), c120905mt, null, null, null, null, null, null, null, true, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
    }
}
