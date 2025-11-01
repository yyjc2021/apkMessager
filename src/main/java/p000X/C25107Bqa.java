package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.Constants;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bqa */
/* loaded from: classes6.dex */
public final class C25107Bqa extends C1H4 {
    public static final CallerContext A0A = CallerContext.A0B("UgcProfileImageEditComponent");
    public FbUserSession A00;
    public C45441zC A01;
    public MigColorScheme A02;
    public String A03;
    public String A04;
    public String A05;
    public Function0 A06;
    public Function0 A07;
    public Function1 A08;
    public boolean A09;

    /* JADX WARN: Removed duplicated region for block: B:69:0x012d A[PHI: r11
      0x012d: PHI (r11v3 X.1zm) = (r11v2 X.1zm), (r11v5 X.1zm), (r11v5 X.1zm) binds: [B:73:0x0196, B:66:0x0124, B:68:0x012b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0F;
        EnumC45781zm enumC45781zm;
        boolean z;
        CharSequence charSequenceA0j;
        CharSequence charSequenceA0j2;
        String str;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29693Dwm.A02(this, 24));
        C57162hE c57162hE = (C57162hE) C2J4.A00(c479229a, C29162Do9.A00, new Object[0]);
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A02;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0Q = AbstractC22363AkO.A0Q(AbstractC165607oQ.A0d(null, AbstractC22361AkM.A0d(num, iBHB)), num, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        int i = AbstractC93944aY.A00;
        DBA dbaA01 = DBA.A01(c2h4A0V, 2132018424);
        dbaA01.A02 = migColorScheme;
        DBA.A07(dbaA01, this, 7);
        boolean z2 = this.A09;
        dbaA01.A05 = (z2 || (charSequenceA0j2 = AbstractC22352AkD.A0j(c2jgA00)) == null || charSequenceA0j2.length() == 0 || ((str = this.A03) != null && str.length() != 0)) ? false : true;
        C93954aZ c93954aZA09 = dbaA01.A09();
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0f = AbstractC22360AkL.A0f(c41681s62, migColorScheme, false);
        c93934aXA0f.A2b(false);
        AbstractC22354AkF.A1W(c93934aXA0f, c2h4A0V, 2132021937);
        C28261DSh.A03(c93934aXA0f, this, 8);
        AbstractC22359AkK.A1M(c2h4A0V, c93934aXA0f, c93954aZA09);
        Uri uriA0F = AbstractC93734aB.A0F(this.A05);
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A01;
        InterfaceC162197iL interfaceC162197iLA0M = z2 ? AbstractC22360AkL.A0M(migColorScheme.B7V()) : C5LL.A01(uriA0F, null);
        C28u c28u = C28u.CENTER;
        C29X c29xA01 = C61692qy.A01(null, num, c28u, 1);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(180.0d);
        Integer num2 = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(c29xA01, num2, 0, jDoubleToRawLongBits), num, 0, jDoubleToRawLongBits);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        C29X c29xA002 = C61672qw.A00(AbstractC22363AkO.A0I(c29xA00, enumC45451zD, 0), num2, 0.3f, 1);
        C53F c53fA0E = AbstractC22363AkO.A0E(interfaceC84623wX);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        if (z2) {
            c1gbA0F = new C25154BrL(this.A01, 32.0f, 180.0f, migColorScheme.B7V());
        } else {
            C53E c53eA0L = AbstractC22360AkL.A0L(c53fA0E, interfaceC162197iLA0M, c2h4A0V2);
            c53eA0L.A1o(c28u);
            c53eA0L.A0V(1.0f);
            c53eA0L.A2T(A0A);
            c53eA0L.A0b(100.0f);
            c1gbA0F = AbstractC22352AkD.A0F(c53eA0L);
            C24750yX.A0C(c1gbA0F);
        }
        AbstractC22358AkJ.A1D(c1gbA0F, c41681s62, c2h4A0V2, c2h4A0V, c29xA002);
        C24073BZu c24073BZuA06 = C24073BZu.A06(fbUserSession, c41681s62);
        AbstractC93744aC.A1E(c24073BZuA06, EnumC45451zD.A08);
        AbstractC165617oR.A1G(c24073BZuA06, EnumC45451zD.A04);
        AbstractC165617oR.A1H(c24073BZuA06, enumC45451zD);
        c24073BZuA06.A01.A02 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
        c24073BZuA06.A1o(c28u);
        c24073BZuA06.A0q(95.0f);
        c24073BZuA06.A2W(EnumC25925CJx.A03);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A6G;
        if (z2 || (charSequenceA0j = AbstractC22352AkD.A0j(c2jgA00)) == null || charSequenceA0j.length() == 0) {
            enumC45781zm = EnumC45781zm.A0G;
            if (z2) {
                z = false;
            }
            c24073BZuA06.A01.A0G = new Cs8(enumC34131dQ, enumC45781zm, null, z);
            c24073BZuA06.A01.A07 = AbstractC165607oQ.A0b(C22403Al3.A02(this, c2jgA00, 26));
            c24073BZuA06.A2Z(AbstractC480029j.A08(c2h4A0V, 2132018986));
            c24073BZuA06.A2b(false);
            c24073BZuA06.A1m(c57162hE);
            C24073BZu.A0B(c24073BZuA06, C29967E3i.A00(c2jgA00, 14));
            c24073BZuA06.A1c(AbstractC165607oQ.A0b(new C29972E3n(43, c2h4A0V, c57162hE, this)));
            c24073BZuA06.A2Y(AbstractC22352AkD.A0j(c2jgA00));
            c24073BZuA06.A01.A0P = true;
            c24073BZuA06.A2X(migColorScheme);
            c24073BZuA06.A2R(3);
            c24073BZuA06.A0W(0.6f);
            C24073BZu.A07(c2h4A0V, c24073BZuA06);
            return C2H5.A0F(c41681s6, c2h4A0V, c29xA0Q);
        }
        enumC45781zm = EnumC45781zm.A02;
        CharSequence charSequenceA0j3 = AbstractC22352AkD.A0j(c2jgA00);
        if (charSequenceA0j3 != null) {
            int length = charSequenceA0j3.length();
            z = true;
            if (length == 0) {
            }
        }
        c24073BZuA06.A01.A0G = new Cs8(enumC34131dQ, enumC45781zm, null, z);
        c24073BZuA06.A01.A07 = AbstractC165607oQ.A0b(C22403Al3.A02(this, c2jgA00, 26));
        c24073BZuA06.A2Z(AbstractC480029j.A08(c2h4A0V, 2132018986));
        c24073BZuA06.A2b(false);
        c24073BZuA06.A1m(c57162hE);
        C24073BZu.A0B(c24073BZuA06, C29967E3i.A00(c2jgA00, 14));
        c24073BZuA06.A1c(AbstractC165607oQ.A0b(new C29972E3n(43, c2h4A0V, c57162hE, this)));
        c24073BZuA06.A2Y(AbstractC22352AkD.A0j(c2jgA00));
        c24073BZuA06.A01.A0P = true;
        c24073BZuA06.A2X(migColorScheme);
        c24073BZuA06.A2R(3);
        c24073BZuA06.A0W(0.6f);
        C24073BZu.A07(c2h4A0V, c24073BZuA06);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0Q);
    }
}
