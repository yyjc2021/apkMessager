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

/* loaded from: classes6.dex */
public final class Bs9 extends C1H4 {
    public static final CallerContext A0E = CallerContext.A0B("PeopleYouMayKnowHscrollItemComponent");
    public final int A00;
    public final FbUserSession A01;
    public final C65012wz A02;
    public final C22614AoY A03;
    public final C44791xx A04;
    public final MigColorScheme A05;
    public final Function1 A06;
    public final Function1 A07;
    public final Function2 A08;
    public final Function2 A09;
    public final Function3 A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;

    public Bs9(FbUserSession fbUserSession, C65012wz c65012wz, C44791xx c44791xx, MigColorScheme migColorScheme, Function1 function1, Function1 function12, Function2 function2, Function2 function22, Function3 function3, int i, boolean z, boolean z2, boolean z3) {
        AbstractC22360AkL.A1N(fbUserSession, migColorScheme);
        AbstractC22362AkN.A1U(function3, function1, function2);
        AbstractC165617oR.A1V(function22, 10, function12);
        this.A01 = fbUserSession;
        this.A02 = c65012wz;
        this.A00 = i;
        this.A05 = migColorScheme;
        this.A0D = z;
        this.A04 = c44791xx;
        this.A0A = function3;
        this.A06 = function1;
        this.A08 = function2;
        this.A09 = function22;
        this.A07 = function12;
        this.A0B = z2;
        this.A0C = z3;
        this.A03 = c65012wz.A00;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C79053lt c79053ltA2O;
        C24750yX.A0G(c479229a, 0);
        C44791xx c44791xx = this.A04;
        if (c44791xx != null) {
            c44791xx.A03(this.A02);
        }
        FbUserSession fbUserSession = this.A01;
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A08, 0, C18O.A05(enumC45451zD));
        C29970E3l c29970E3l = new C29970E3l(48, fbUserSession, this);
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165627oS.A0Y(c29xA00, num, c29970E3l), C0RG.A01, new C29970E3l(49, fbUserSession, this));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C53E c53eA06 = C53C.A06(c41681s62);
        c53eA06.A1A(C01882._name_removed__res_0x7f19004e);
        c53eA06.A1K(C01882._name_removed__res_0x7f19004e);
        C22614AoY c22614AoY = this.A03;
        AbstractC22354AkF.A1G(c53eA06, c22614AoY.A04);
        AbstractC22358AkJ.A19(c53eA06, AbstractC165627oS.A0Q(), C53V.A05);
        c53eA06.A2T(A0E);
        C28u c28u = C28u.CENTER;
        c53eA06.A1o(c28u);
        AbstractC165627oS.A1E(c53eA06, c2h4A0V);
        String str = c22614AoY.A03;
        C29T c29t = C29T.A0E;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme = this.A05;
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
        C29X c29xA003 = AbstractC165637oT.A0K(null, AbstractC22353AkE.A0l(0, C18O.A05(enumC45451zD2)), 0, C18O.A05(enumC45451zD)).A00(this.A0C ? AbstractC165637oT.A0J(null, enumC45451zD2.A00() + enumC45451zD.A00() + 16, 0) : null);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        c2h4A0V2.A00(!this.A0D ? null : new C56822gc(fbUserSession, C61672qw.A00(C61682qx.A00(AbstractC22361AkM.A0N(C61692qy.A01(C61692qy.A01(null, num, c28u, 1), C0RG.A0u, false, 2), c2h4A0V2, num2, C01882._name_removed__res_0x7f190008, 0), C0RG.A05, 0, C18O.A05(enumC45451zD2)), C0RG.A0C, 0.0f, 1), migColorScheme, new C56812gb(c22614AoY.A08, null), Float.valueOf(16.0f), null, null, null, 2, Color.argb(1, 0, 0, 0), false, false));
        AbstractC22358AkJ.A1D(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61692qy.A01(null, num, c28u, 1), null, enumC49722Gy, C29V.A0B, null, C29T.A04, migColorScheme, null, D98.A00.A03(AbstractC22353AkE.A09(c2h4A0V2), c22614AoY), null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false), c41681s62, c2h4A0V2, c2h4A0V, c29xA003);
        c2h4A0V.A00(new C9NE(AbstractC165607oQ.A0b(E3Z.A00(this, 35)), null, migColorScheme, D98.A00(C41681s6.A00(c41681s62), c22614AoY)));
        if (this.A0B) {
            C79063lu c79063luA0f = AbstractC22354AkF.A0f(fbUserSession, c41681s62);
            AbstractC22356AkH.A1K(c79063luA0f);
            c79063luA0f.A2Y(migColorScheme);
            c79063luA0f.A2L("");
            c79063luA0f.A2X(EnumC79033lr.A04);
            AbstractC22356AkH.A1L(c79063luA0f, E3Z.A00(this, 36));
            c79063luA0f.A0H();
            c79063luA0f.A0R();
            c79053ltA2O = c79063luA0f.A2O();
        } else {
            c79053ltA2O = null;
        }
        c2h4A0V.A00(c79053ltA2O);
        C6G4 c6g4A0R = AbstractC22361AkM.A0R(C2H5.A0G(c41681s6, c2h4A0V, c29xA0Y), c41681s6);
        AbstractC22362AkN.A1P(c6g4A0R, migColorScheme);
        AbstractC165617oR.A1L(c6g4A0R, E3Z.A00(this, 37));
        c6g4A0R.A2U(0.0f);
        c6g4A0R.A2A("pymk_hscroll_card");
        return c6g4A0R.A2N();
    }
}
