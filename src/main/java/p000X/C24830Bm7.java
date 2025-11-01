package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bm7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24830Bm7 extends C1H4 {
    public MigColorScheme A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public Function0 A07;
    public Function0 A08;
    public Function0 A09;
    public Function0 A0A;
    public boolean A0B;
    public boolean A0C;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C45761zk c45761zk = (C45761zk) C2J4.A00(c479229a, C29219Dp6.A00, AbstractC22352AkD.A1b(c479229a));
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0M = AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0r(0, AbstractC165627oS.A0G()), num, 100.0f, 0);
        long jA08 = AbstractC22357AkI.A08();
        Integer num2 = C0RG.A0C;
        C29X c29xA00 = C61672qw.A00(C61682qx.A00(c29xA0M, num2, 0, jA08), num2, 0.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        MigColorScheme migColorScheme = this.A00;
        int iB7P = migColorScheme.B7P();
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2GG c2ggA05 = C2GF.A05(c41681s63);
        c2ggA05.A2P(iB7P);
        c2ggA05.A1o(c28u);
        AbstractC165617oR.A16(c2ggA05, AbstractC22357AkI.A1X(c41681s63) ? EnumC34131dQ.A1u : EnumC34131dQ.A1t, c45761zk);
        AbstractC165617oR.A1L(c2ggA05, C29960E3b.A00(this, 13));
        C2H4 c2h4A0P = AbstractC22360AkL.A0P(AbstractC165617oR.A0C(c2ggA05), c41681s63, c2h4A0V2);
        String str = this.A02;
        C29T c29t = C29T.A0D;
        C29V c29v = C29V.A09;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0P.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false));
        C29T c29t2 = C29T.A04;
        C29V c29v2 = C29V.A0B;
        c2h4A0V2.A00(AbstractC22354AkF.A0Y(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v2, null, c29t2, migColorScheme, null, "AI scene", null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false), c41681s63, c2h4A0P));
        C29X c29xA002 = C61682qx.A00(null, C0RG.A0Y, 0, AbstractC165627oS.A0D());
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        if (this.A0B) {
            C2GG c2ggA0K = AbstractC22353AkE.A0K(c2h4A0V3);
            AbstractC22354AkF.A1C(c2ggA0K, migColorScheme);
            c2ggA0K.A1o(c28u);
            AbstractC165617oR.A16(c2ggA0K, EnumC34131dQ.A46, c45761zk);
            AbstractC165617oR.A1L(c2ggA0K, C29960E3b.A00(this, 12));
            AbstractC165617oR.A17(c2ggA0K, c2h4A0V3);
        }
        AbstractC22354AkF.A1J(c41681s63, c2h4A0V3, c2h4A0V2, c29xA002);
        c2h4A0V.A00(C2H5.A0X(c41681s62, c2h4A0V2, c29xA00));
        long jA082 = AbstractC22358AkJ.A08();
        C29X c29xA003 = C61682qx.A00(null, C0RG.A0G, 0, jA082);
        Integer num3 = C0RG.A0A;
        C29X c29xA004 = C61682qx.A00(c29xA003, num3, 0, jA082);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(9.0d);
        long jA0H = AbstractC165627oS.A0H();
        C41681s6 c41681s64 = c2h4A0V4.A00;
        C6G4 c6g4A0O = AbstractC22355AkG.A0O(c41681s64, false);
        AbstractC22361AkM.A1L(c2h4A0V4, c6g4A0O, -1, jDoubleToRawLongBits);
        AbstractC22360AkL.A1H(c2h4A0V4, c6g4A0O, jA0H);
        c6g4A0O.A2P();
        c6g4A0O.A2R();
        c6g4A0O.A2Q();
        AbstractC22361AkM.A1N(c6g4A0O, false);
        c6g4A0O.A2d(new C38593IRk(null, new C41769JnE(this.A01, null, null, null, false, true, false, false), C29655DwA.A00, C29656DwB.A00, C29657DwC.A00, C29658DwD.A00, E3W.A00));
        c2h4A0V4.A00(c6g4A0O.A2N());
        Integer num4 = C0RG.A0H;
        C29X c29xA0M2 = AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0s(num4, 0, jA082), num2, 0.0f, 1);
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s64);
        String str2 = this.A06;
        C29T c29t3 = C29T.A07;
        MigColorScheme migColorScheme2 = this.A00;
        c2h4A0V5.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t3, migColorScheme2, null, str2, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false));
        long jA0B = AbstractC165627oS.A0B();
        c2h4A0V5.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(null, num3, 0, jA0B), null, enumC49722Gy, c29v, null, C29T.A02, migColorScheme2, null, this.A05, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        if (this.A0C) {
            c2h4A0V5.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(null, num3, 0, jA0B), null, enumC49722Gy, c29v2, null, c29t2, migColorScheme2, null, AbstractC480029j.A08(c2h4A0V5, 2132031963), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        }
        AbstractC22354AkF.A1J(c41681s64, c2h4A0V5, c2h4A0V4, c29xA0M2);
        C29X c29xA0M3 = AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0s(num4, 0, jA0B), num2, 0.0f, 1);
        C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s64);
        C29X c29xA005 = C61682qx.A00(null, C0RG.A0D, 0, jA0B);
        MigColorScheme migColorScheme3 = this.A00;
        String str3 = this.A03;
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(C29960E3b.A00(this, 10));
        EnumC112645Ps enumC112645Ps = EnumC112645Ps.A03;
        EnumC94054aj enumC94054aj = EnumC94054aj.A02;
        c2h4A0V6.A00(new C25080Bq9(c49332FjA0b, c29xA005, enumC112645Ps, enumC94054aj, migColorScheme3, str3, null, true));
        String str4 = this.A04;
        if (str4 != null && this.A0A != null) {
            c2h4A0V6.A00(new C25013Bp4(AbstractC165607oQ.A0b(C29960E3b.A00(this, 11)), enumC94054aj, migColorScheme3, str4, null, true));
        }
        AbstractC22359AkK.A1K(C2H5.A0E(c41681s64, c2h4A0V6, c29xA0M3), c41681s62, c2h4A0V4, c2h4A0V, c29xA004);
        return C2H5.A0E(c41681s6, c2h4A0V, c29xA0d);
    }
}
