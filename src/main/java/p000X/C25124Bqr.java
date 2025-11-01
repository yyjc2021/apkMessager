package p000X;

import android.graphics.Color;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.Bqr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25124Bqr extends C1H4 {
    public static final CallerContext A0C = CallerContext.A0B("PYMKCandidateComponent");
    public int A00;
    public FbUserSession A01;
    public C65012wz A02;
    public C22614AoY A03;
    public MigColorScheme A04;
    public Function1 A05;
    public Function1 A06;
    public Function1 A07;
    public Function2 A08;
    public Function3 A09;
    public boolean A0A;
    public boolean A0B;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C56822gc c56822gc;
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSession = this.A01;
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A08, 0, C18O.A05(enumC45451zD));
        C29970E3l c29970E3l = new C29970E3l(42, fbUserSession, this);
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165627oS.A0Y(c29xA00, num, c29970E3l), C0RG.A01, new C29970E3l(43, fbUserSession, this));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C53E c53eA06 = C53C.A06(c41681s62);
        c53eA06.A1A(C01882._name_removed__res_0x7f19004e);
        c53eA06.A1K(C01882._name_removed__res_0x7f19004e);
        AbstractC22354AkF.A1G(c53eA06, this.A03.A04);
        AbstractC22358AkJ.A19(c53eA06, AbstractC165627oS.A0Q(), C53V.A05);
        c53eA06.A2T(A0C);
        C28u c28u = C28u.CENTER;
        c53eA06.A1o(c28u);
        AbstractC165627oS.A1E(c53eA06, c2h4A0V);
        String str = this.A03.A03;
        C29T c29t = C29T.A0E;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme = this.A04;
        C29X c29xA01 = C61692qy.A01(null, num, c28u, 1);
        long jA03 = AbstractC480029j.A03(c2h4A0V);
        Integer num2 = C0RG.A0A;
        C29X c29xA002 = C61682qx.A00(c29xA01, num2, 0, jA03);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA002, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false));
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A09;
        C29X c29xA003 = AbstractC165637oT.A0K(null, AbstractC22353AkE.A0l(0, C18O.A05(enumC45451zD2)), 0, C18O.A05(enumC45451zD)).A00(this.A0A ? AbstractC165637oT.A0J(null, enumC45451zD2.A00() + enumC45451zD.A00() + 16, 0) : null);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        if (this.A0B) {
            c56822gc = new C56822gc(this.A01, C61672qw.A00(C61682qx.A00(AbstractC22361AkM.A0N(C61692qy.A01(C61692qy.A01(null, num, c28u, 1), C0RG.A0u, false, 2), c2h4A0V2, num2, C01882._name_removed__res_0x7f190008, 0), C0RG.A1G, 0, C18O.A05(enumC45451zD2)), C0RG.A0C, 0.0f, 1), this.A04, new C56812gb(this.A03.A08, null), Float.valueOf(16.0f), null, null, null, 2, Color.argb(1, 0, 0, 0), false, false);
        } else {
            c56822gc = null;
        }
        c2h4A0V2.A00(c56822gc);
        String strA03 = D98.A00.A03(AbstractC22353AkE.A09(c2h4A0V2), this.A03);
        AbstractC22358AkJ.A1D(new C2H1(Layout.Alignment.ALIGN_NORMAL, truncateAt, interfaceC90634Ku, null, C61692qy.A01(null, num, c28u, 1), null, enumC49722Gy, C29V.A0B, null, C29T.A04, this.A04, null, strA03, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false), c41681s62, c2h4A0V2, c2h4A0V, c29xA003);
        C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s62);
        c22765ArHA05.A2R(this.A04);
        c22765ArHA05.A01.A05 = this.A02.A01 == num ? EnumC94054aj.A03 : EnumC94054aj.A02;
        c22765ArHA05.A2T(D98.A00(C41681s6.A00(c41681s62), this.A03));
        AbstractC165617oR.A1L(c22765ArHA05, E3Z.A00(this, 13));
        c2h4A0V.A00(c22765ArHA05.A2N());
        C6G4 c6g4A0R = AbstractC22361AkM.A0R(C2H5.A0G(c41681s6, c2h4A0V, c29xA0Y), c41681s6);
        AbstractC22362AkN.A1P(c6g4A0R, this.A04);
        AbstractC165617oR.A1L(c6g4A0R, E3Z.A00(this, 15));
        c6g4A0R.A2U(0.0f);
        return c6g4A0R.A2N();
    }
}
