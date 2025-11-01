package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.tigon.tigonhuc.HucClient;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bj1 */
/* loaded from: classes6.dex */
public final class C24638Bj1 extends C1H4 {
    public float A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public Function0 A03;
    public boolean A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c24936Bnp;
        C24750yX.A0G(c479229a, 0);
        D9f d9fA0T = AbstractC22359AkK.A0T();
        MigColorScheme migColorScheme = this.A02;
        Integer numValueOf = Integer.valueOf(d9fA0T.A03(COA.A0L, migColorScheme));
        C29Y c29y = C29X.A02;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(400.0d);
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jDoubleToRawLongBits);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(200.0d);
        Integer num2 = C0RG.A0C;
        C1GB c5lk = new C5LK(null, null, C61682qx.A00(c29xA00, num2, 0, jDoubleToRawLongBits2), numValueOf, null, null, null, 1.0f, -1, true);
        boolean z = this.A05;
        int i = 2132031795;
        int i2 = 2132033845;
        if (z) {
            i = 2132033841;
            i2 = 2132033846;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C28u c28u = C28u.FLEX_END;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
        long jA06 = AbstractC165617oR.A06();
        Integer num3 = C0RG.A06;
        C29X c29xA002 = C61682qx.A00(null, num3, 0, jA06);
        Integer num4 = C0RG.A1O;
        C29X c29xA003 = C61682qx.A00(c29xA002, num4, 0, jA06);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        c2h4A0V2.A00(new C79043ls(EnumC34141dR.A14, C2JK.SIZE_32, C22540AnK.A00(this, 4), null, null, null, null, EnumC45781zm.A0J, EnumC79033lr.A04, null, migColorScheme, AbstractC480029j.A08(c2h4A0V2, 2132033838), true));
        c2h4A0V.A00(C2H5.A0L(c41681s62, c2h4A0V2, c29xA003, c28u, enumC49622Gn));
        long jA0E = AbstractC165627oS.A0E();
        C29X c29xA0S = AbstractC22362AkN.A0S(C61682qx.A00(null, num3, 0, jA06), AbstractC165607oQ.A0s(num4, 0, jA0E), 1.0f, 1);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        if (!z || this.A00 == 1.0f || !this.A04) {
            c5lk = new C24935Bno(AbstractC22363AkO.A0L(AbstractC165637oT.A0O(AbstractC165637oT.A0O(null, num2, 171.0d, 0), num, 233.0d, 0), EnumC45451zD.A03, 0), 0.0f, d9fA0T.A03(COA.A0K, migColorScheme), 0);
        }
        c2h4A0V3.A00(c5lk);
        String strA08 = AbstractC480029j.A08(c2h4A0V3, i);
        C29T c29t = C29T.A07;
        C29V c29v = C29V.A09;
        C29W c29w = C29W.A02;
        C29X c29xA004 = C61682qx.A00(AbstractC165637oT.A0O(null, num, 328.0d, 0), C0RG.A03, 0, AbstractC22352AkD.A04(z ? AbstractC22353AkE.A02() : AbstractC22353AkE.A01()));
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V3.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA004, c29w, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        boolean z2 = this.A04;
        String strA082 = z2 ? AbstractC480029j.A08(c2h4A0V3, 2132033840) : AbstractC480029j.A08(c2h4A0V3, 2132033839);
        C29T c29t2 = C29T.A02;
        C29V c29v2 = C29V.A0B;
        C28u c28u2 = C28u.STRETCH;
        C29X c29xA01 = C61692qy.A01(null, num, c28u2, 1);
        long jA0G = AbstractC165627oS.A0G();
        Integer num5 = C0RG.A0A;
        c2h4A0V3.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(c29xA01, num5, 0, jA0G), c29w, enumC49722Gy, c29v2, null, c29t2, migColorScheme, null, strA082, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        if (z) {
            c2h4A0V3.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(C61692qy.A01(null, num, c28u2, 1), num5, 0, jA0G), c29w, enumC49722Gy, c29v, null, C29T.A09, migColorScheme, null, AbstractC10760Rg.A09('%', (int) (this.A00 * 100.0f)), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        }
        if (z2) {
            C41681s6 c41681s63 = c2h4A0V3.A00;
            float f = this.A00;
            float f2 = z ? 6.0f : 2.0f;
            BZ8 bz8A05 = C25471Bx9.A05(c41681s63);
            bz8A05.A2Q(f);
            MigColorScheme migColorScheme2 = this.A02;
            bz8A05.A00.A06 = new int[]{migColorScheme2.AWt()};
            bz8A05.A00.A02 = migColorScheme2.CsG(new C2O6(251658240, 352321535));
            bz8A05.A2P(f2);
            C25471Bx9 c25471Bx9 = bz8A05.A00;
            c25471Bx9.A05 = true;
            c25471Bx9.A04 = "progress";
            bz8A05.A0T();
            bz8A05.A0s(20.0f);
            c24936Bnp = bz8A05.A2N();
            C24750yX.A0C(c24936Bnp);
        } else {
            c24936Bnp = new C24936Bnp(AbstractC22362AkN.A0c(null, EnumC45451zD.A07, num4, 0), EnumC45781zm.A02, migColorScheme, null);
        }
        AbstractC22358AkJ.A1C(c24936Bnp, c41681s62, c2h4A0V3, c2h4A0V, c29xA0S);
        C29X c29xA005 = C61682qx.A00(C61682qx.A00(null, num3, 0, jA06), num4, 0, jA0E);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
        C24067BZo c24067BZoA05 = C25457Bwv.A05(c2h4A0V4.A00);
        c24067BZoA05.A2R(migColorScheme);
        c24067BZoA05.A2P(i2);
        AbstractC165627oS.A1I(C24067BZo.A06(DFH.A01(this, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS), c24067BZoA05), c41681s62, c2h4A0V4, c2h4A0V, c29xA005);
        return C2H5.A03(c41681s6, c2h4A0V);
    }
}
