package p000X;

import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class IQ3 extends C1H4 {
    public int A00;
    public int A01;
    public long A02;
    public C40341JAk A03;
    public Function1 A04;
    public Function1 A05;
    public boolean A06;
    public static final long A08 = Double.doubleToRawLongBits(80.0d);
    public static final long A07 = Double.doubleToRawLongBits(86.0d);
    public static final long A0A = AbstractC165617oR.A06();
    public static final long A0B = AbstractC165627oS.A0G();
    public static final long A09 = AbstractC165627oS.A0B();

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        StringBuilder sbA0k;
        C24750yX.A0G(c479229a, 0);
        boolean z = this.A06;
        Drawable drawableA00 = AbstractC41132Jch.A00(c479229a, C43752Kka.A00(c479229a, this, 6), AbstractC93744aC.A1a(z));
        int i = this.A00;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(i == 0 ? 16.0d : 3.0d);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(i == this.A01 - 1 ? 16.0d : 3.0d);
        long jDoubleToRawLongBits3 = Double.doubleToRawLongBits(AbstractC36438HSt.A00(z ? 1 : 0));
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_START;
        C29Y c29y = C29X.A02;
        C29X c29xA0M = AbstractC165637oT.A0M(AbstractC165637oT.A0K(AbstractC22360AkL.A0T(AbstractC36438HSt.A0i(C61682qx.A00(null, C0RG.A0Y, 0, A08), 0, A07), 0, A0A), AbstractC22353AkE.A0l(0, A0B), 0, A09), AbstractC22354AkF.A0o(0, jDoubleToRawLongBits), 0, jDoubleToRawLongBits2);
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(c29xA0M, num, drawableA00, 2);
        long j = this.A02;
        C29X c29xA0U = AbstractC36439HSu.A0U(c29xA01, C0RG.A05, C37262Hm3.A00(c479229a, j));
        int iA03 = AbstractC42038JuL.A03(c479229a, EnumC40033Iyx.A3F, null);
        Integer numValueOf = Integer.valueOf(iA03);
        C41681s6 c41681s6 = c479229a.A06;
        C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c41681s6, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        AbstractC22355AkG.A1B(c1287564uA0K, AbstractC22359AkK.A0o(c1287564uA0K, c479229a, anonymousClass277, numValueOf, iA03), anonymousClass277, jDoubleToRawLongBits3);
        c1287564uA0K.A04(AbstractC165617oR.A02(c479229a, j));
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC22360AkL.A0W(C61692qy.A01(c29xA0U, C0RG.A01, c1287564uA0K.A01(), 1), C43989Kok.A01(this, 0), 2), num, C43989Kok.A01(this, 1));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C40341JAk c40341JAk = this.A03;
        String str = c40341JAk.A07;
        if (str == null) {
            str = "";
        }
        String strA0r = AbstractC93744aC.A0r(str);
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0u;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A3G;
        EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
        C29X c29xA0G = AbstractC22362AkN.A0G(null, 2.0d, 0);
        C39687ItF c39687ItF = C39687ItF.A00;
        c2h4A0V.A00(new IQY(null, c29xA0G, enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39687ItF, strA0r, null, null, null, 1, 0, false));
        String strA0r2 = AbstractC93744aC.A0r(c40341JAk.A00);
        int length = strA0r2.length();
        if (length >= 15) {
            int i2 = length / 2;
            int i3 = i2;
            while (true) {
                if (-1 >= i3) {
                    sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(C24750yX.A05(strA0r2, 0, i2));
                    sbA0k.append('-');
                    break;
                }
                if (strA0r2.codePointAt(i3) == 32) {
                    sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(C24750yX.A05(strA0r2, 0, i3));
                    sbA0k.append('\n');
                    i2 = i3 + 1;
                    break;
                }
                i3--;
            }
            strA0r2 = AnonymousClass001.A0e(AbstractC93734aB.A18(strA0r2, i2), sbA0k);
        }
        c2h4A0V.A00(new IQY(null, null, enumC65342xb, null, EnumC40033Iyx.A2Q, EnumC40028Iys.A04, c39687ItF, strA0r2, null, null, null, 2, 0, false));
        return C2H5.A0N(c41681s6, c2h4A0V, c29xA0Y, enumC49622Gn);
    }
}
