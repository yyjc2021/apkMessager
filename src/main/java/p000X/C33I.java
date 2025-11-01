package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function0;

/* renamed from: X.33I, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C33I extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Function0 A02;
    public Function0 A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A0u, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190002)), C0RG.A1O, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190004));
        Integer num = C0RG.A00;
        C29X c29xA02 = C1GB.A02(C61672qw.A00(c29xA00, num, 100.0f, 0), num, new E3Z(this, 27));
        String strA08 = this.A04 ? AbstractC480029j.A08(c479229a, 2132022896) : AbstractC480029j.A08(c479229a, 2132022898);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C29X c29xA002 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
        C41681s6 c41681s62 = c2h4A00.A00;
        C2H4 c2h4A002 = C1GB.A00(c41681s62);
        C29X c29xA003 = C61682qx.A00(null, C0RG.A1G, 0, C18O.A05(EnumC45451zD.A03));
        C41681s6 c41681s63 = c2h4A002.A00;
        C2H4 c2h4A003 = C1GB.A00(c41681s63);
        MigColorScheme migColorScheme = this.A01;
        C29T c29t = C29T.A03;
        C29V c29v = C29V.A0B;
        c2h4A003.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, C29W.A02, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, true, false));
        c2h4A002.A00(C2H5.A0W(c41681s63, c2h4A003, c29xA003));
        c2h4A00.A00(C2H5.A0F(c41681s62, c2h4A002, c29xA002));
        C29X c29xA004 = C61682qx.A00(C61672qw.A00(null, C0RG.A0C, 0.0f, 1), C0RG.A02, 0, C18O.A05(EnumC45451zD.A05));
        C2H4 c2h4A004 = C1GB.A00(c41681s62);
        C79063lu c79063luA05 = C79053lt.A05(c2h4A004.A00);
        c79063luA05.A2R(this.A00);
        c79063luA05.A2S(EnumC34141dR.A1I);
        c79063luA05.A2Q();
        c79063luA05.A2Y(migColorScheme);
        c79063luA05.A2L(AbstractC480029j.A08(c2h4A004, 2132022882));
        c79063luA05.A2X(EnumC79033lr.A04);
        c79063luA05.A1a(new C49332Fj(new E3Z(this, 26)));
        c79063luA05.A2A("inbox_friend_request_three_dot_menu_icon");
        c2h4A004.A00(c79063luA05.A2O());
        c2h4A00.A00(C2H5.A0F(c41681s62, c2h4A004, c29xA004));
        return C2H5.A0W(c41681s6, c2h4A00, c29xA02);
    }
}
