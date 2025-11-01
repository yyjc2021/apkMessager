package p000X;

import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function2;

/* renamed from: X.IQu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38578IQu extends C1H4 {
    public static final long A07;
    public static final long A08;
    public final int A00;
    public final long A01;
    public final C40342JAl A02;
    public final Function2 A03;
    public final Function2 A04;
    public static final long A06 = Double.doubleToRawLongBits(80.0d);
    public static final long A05 = Double.doubleToRawLongBits(76.0d);

    static {
        long jA06 = AbstractC165617oR.A06();
        A07 = jA06;
        A08 = jA06;
    }

    public /* synthetic */ C38578IQu(C40342JAl c40342JAl, Function2 function2, Function2 function22, int i) {
        long jA06 = AbstractC165617oR.A06();
        AbstractC22361AkM.A0y(1, c40342JAl, function2, function22);
        this.A02 = c40342JAl;
        this.A00 = i;
        this.A01 = jA06;
        this.A03 = function2;
        this.A04 = function22;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        StringBuilder sbA0k;
        C24750yX.A0G(c479229a, 0);
        C40342JAl c40342JAl = this.A02;
        boolean z = c40342JAl.A07;
        Drawable drawableA00 = AbstractC41132Jch.A00(c479229a, C43752Kka.A00(c479229a, this, 36), AbstractC93744aC.A1a(z));
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(AbstractC36438HSt.A00(z ? 1 : 0));
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A1G, C43986Kod.A00(this, 11), 2));
        C43986Kod c43986KodA00 = C43986Kod.A00(this, 12);
        Integer num = C0RG.A00;
        C29X c29xA0K = AbstractC22362AkN.A0K(AbstractC165627oS.A0Y(c29xA0d, num, c43986KodA00), 12.0d, 0);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_START;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA0r = AbstractC93744aC.A0r(c40342JAl.A00);
        int length = strA0r.length();
        if (length >= 15) {
            int i = length / 2;
            int i2 = i;
            while (true) {
                if (-1 >= i2) {
                    sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(C24750yX.A05(strA0r, 0, i));
                    sbA0k.append('-');
                    break;
                }
                if (strA0r.codePointAt(i2) == 32) {
                    sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(C24750yX.A05(strA0r, 0, i2));
                    sbA0k.append('\n');
                    i = i2 + 1;
                    break;
                }
                i2--;
            }
            strA0r = AnonymousClass001.A0e(AbstractC93734aB.A18(strA0r, i), sbA0k);
        }
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A04;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2Q;
        EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0L(AbstractC36438HSt.A0i(C61682qx.A00(null, C0RG.A0Y, 0, A06), 0, A05), AbstractC165607oQ.A0r(0, A07), 0, A08), num, drawableA00, 2);
        long j = this.A01;
        C29X c29xA0U = AbstractC36439HSu.A0U(c29xA01, C0RG.A05, C37262Hm3.A00(c2h4A0V, j));
        int iA03 = AbstractC42038JuL.A03(c2h4A0V, EnumC40033Iyx.A3F, null);
        Integer numValueOf = Integer.valueOf(iA03);
        C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c2h4A0V.A00, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        AbstractC22355AkG.A1B(c1287564uA0K, AbstractC22359AkK.A0o(c1287564uA0K, c2h4A0V, anonymousClass277, numValueOf, iA03), anonymousClass277, jDoubleToRawLongBits);
        c1287564uA0K.A04(AbstractC165617oR.A02(c2h4A0V, j));
        c2h4A0V.A00(new IQY(null, C61692qy.A01(c29xA0U, C0RG.A01, c1287564uA0K.A01(), 1), enumC65342xb, null, enumC40033Iyx, enumC40028Iys, C39687ItF.A00, strA0r, null, null, null, 2, 0, false));
        return C2H5.A0N(c41681s6, c2h4A0V, c29xA0K, enumC49622Gn);
    }
}
