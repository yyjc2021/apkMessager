package p000X;

import android.graphics.Color;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.Bqk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25117Bqk extends C1H4 {
    public static final CallerContext A0B = CallerContext.A0B("FriendRequestHscrollItemComponent");
    public int A00;
    public FbUserSession A01;
    public C122265pH A02;
    public C673933t A03;
    public InterfaceC30066E7d A04;
    public MigColorScheme A05;
    public Function2 A06;
    public Function2 A07;
    public Function3 A08;
    public boolean A09;
    public boolean A0A;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0160  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C56822gc c56822gc;
        int i;
        String strA08;
        C79053lt c79053ltA2O;
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSession = this.A01;
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A08, 0, C18O.A05(enumC45451zD));
        C29970E3l c29970E3l = new C29970E3l(46, fbUserSession, this);
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165627oS.A0Y(c29xA00, num, c29970E3l), C0RG.A01, new C29970E3l(47, fbUserSession, this));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C53E c53eA06 = C53C.A06(c41681s62);
        c53eA06.A1A(C01882._name_removed__res_0x7f19004e);
        c53eA06.A1K(C01882._name_removed__res_0x7f19004e);
        AbstractC22354AkF.A1G(c53eA06, this.A02.A04);
        AbstractC22358AkJ.A19(c53eA06, AbstractC165627oS.A0Q(), C53V.A05);
        c53eA06.A2T(A0B);
        C28u c28u = C28u.CENTER;
        c53eA06.A1o(c28u);
        AbstractC165627oS.A1E(c53eA06, c2h4A0V);
        String str = this.A02.A03;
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
        C29X c29xA0K = AbstractC165637oT.A0K(null, AbstractC22353AkE.A0l(0, C18O.A05(enumC45451zD2)), 0, C18O.A05(enumC45451zD));
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        if (this.A0A) {
            c56822gc = new C56822gc(this.A01, C61672qw.A00(C61682qx.A00(AbstractC22361AkM.A0N(C61692qy.A01(C61692qy.A01(null, num, c28u, 1), C0RG.A0u, false, 2), c2h4A0V2, num2, C01882._name_removed__res_0x7f190008, 0), C0RG.A02, 0, C18O.A05(enumC45451zD2)), C0RG.A0C, 0.0f, 1), this.A05, new C56812gb(this.A02.A08, null), Float.valueOf(16.0f), null, null, null, 2, Color.argb(1, 0, 0, 0), false, false);
        } else {
            c56822gc = null;
        }
        c2h4A0V2.A00(c56822gc);
        String strA02 = D98.A00.A02(AbstractC22353AkE.A09(c2h4A0V2), this.A02);
        C29T c29t2 = C29T.A04;
        AbstractC22358AkJ.A1D(new C2H1(Layout.Alignment.ALIGN_NORMAL, truncateAt, interfaceC90634Ku, null, C61692qy.A01(null, num, c28u, 1), null, enumC49722Gy, C29V.A0B, null, c29t2, this.A05, null, strA02, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false), c41681s62, c2h4A0V2, c2h4A0V, c29xA0K);
        MigColorScheme migColorScheme2 = this.A05;
        int iIntValue = this.A02.A02.intValue();
        if (iIntValue == 0) {
            i = 2132022912;
        } else {
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    throw C18N.A16();
                }
                strA08 = "";
                c2h4A0V.A00(new C9NE(AbstractC165607oQ.A0b(E3Z.A00(this, 22)), null, migColorScheme2, strA08));
                if (this.A09) {
                    c79053ltA2O = null;
                } else {
                    C79063lu c79063luA05 = C79053lt.A05(c41681s62);
                    c79063luA05.A2R(this.A01);
                    AbstractC22356AkH.A1K(c79063luA05);
                    c79063luA05.A2Y(this.A05);
                    AbstractC22353AkE.A1P(c79063luA05, c2h4A0V, 2132022890);
                    c79063luA05.A2X(EnumC79033lr.A04);
                    AbstractC22356AkH.A1L(c79063luA05, E3Z.A00(this, 23));
                    c79063luA05.A0H();
                    c79063luA05.A0R();
                    c79053ltA2O = c79063luA05.A2O();
                }
                c2h4A0V.A00(c79053ltA2O);
                C6G4 c6g4A0R = AbstractC22361AkM.A0R(C2H5.A0G(c41681s6, c2h4A0V, c29xA0Y), c41681s6);
                AbstractC22362AkN.A1P(c6g4A0R, this.A05);
                AbstractC165617oR.A1L(c6g4A0R, E3Z.A00(this, 24));
                c6g4A0R.A2U(0.0f);
                c6g4A0R.A2A("friend_request_hscroll_card");
                return c6g4A0R.A2N();
            }
            i = 2132022878;
        }
        strA08 = AbstractC480029j.A08(c2h4A0V, i);
        c2h4A0V.A00(new C9NE(AbstractC165607oQ.A0b(E3Z.A00(this, 22)), null, migColorScheme2, strA08));
        if (this.A09) {
        }
        c2h4A0V.A00(c79053ltA2O);
        C6G4 c6g4A0R2 = AbstractC22361AkM.A0R(C2H5.A0G(c41681s6, c2h4A0V, c29xA0Y), c41681s6);
        AbstractC22362AkN.A1P(c6g4A0R2, this.A05);
        AbstractC165617oR.A1L(c6g4A0R2, E3Z.A00(this, 24));
        c6g4A0R2.A2U(0.0f);
        c6g4A0R2.A2A("friend_request_hscroll_card");
        return c6g4A0R2.A2N();
    }
}
