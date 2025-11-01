package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bf2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24391Bf2 extends C1H4 {
    public FbUserSession A00;
    public C673533p A01;
    public MigColorScheme A02;
    public Function0 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(num, 0));
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        C29X c29xA0P = AbstractC22361AkM.A0P(AbstractC22363AkO.A0J(c29xA0d, enumC45451zD, 0), new C29959E3a(this, 33));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C53292Zf c53292Zf = AbstractC53282Ze.A0A;
        C24750yX.A0D(c53292Zf);
        InterfaceC78183kB interfaceC78183kBA0U = ((C36571hz) AbstractC29061Hl.A06(this.A00, 16670)).A0U(this.A01.A00, num, false);
        MigColorScheme migColorScheme = this.A02;
        EnumC53302Zg enumC53302Zg = EnumC53302Zg.ROUND_RECT;
        Integer num2 = C0RG.A01;
        C29X c29xA0M = AbstractC165637oT.A0M(C61692qy.A01(null, num2, "android.view.View", 0), AbstractC165607oQ.A0s(C0RG.A0H, 0, AbstractC22359AkK.A06()), 0, C18O.A05(enumC45451zD));
        Integer num3 = C0RG.A0C;
        c2h4A0V.A00(new C53312Zh(fbUserSession, C61672qw.A00(c29xA0M, num3, 0.0f, 1), c53292Zf, enumC53302Zg, EnumC53302Zg.CIRCULAR, migColorScheme, interfaceC78183kBA0U, null, null, "MSplitConversationStartersThreadItem"));
        C53122Yn c53122YnA00 = AbstractC53102Yl.A00(num);
        C29X c29xA0Q = AbstractC165647oU.A0Q(null, num2, num3, 1.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String strA0z = AbstractC22353AkE.A0z(this.A01.A00);
        C29T c29t = c53122YnA00.A05;
        C29V c29v = c53122YnA00.A01;
        MigColorScheme migColorScheme2 = this.A02;
        C29X c29xA01 = C61692qy.A01(null, num, C28u.FLEX_START, 1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V2.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA01, null, enumC49722Gy, c29v, null, c29t, migColorScheme2, null, strA0z, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false));
        String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132020955);
        AbstractC165627oS.A1I(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c53122YnA00.A02, null, c53122YnA00.A06, migColorScheme2, null, strA08, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false), c41681s62, c2h4A0V2, c2h4A0V, c29xA0Q);
        C114035Wo c114035WoA06 = C114025Wn.A06(c41681s62);
        c114035WoA06.A2Q(this.A00);
        c114035WoA06.A2T(AbstractC480029j.A08(c2h4A0V, 2132020954));
        c114035WoA06.A2R(this.A02);
        c114035WoA06.A01.A01 = DFH.A01(this, 41);
        c2h4A0V.A00(c114035WoA06.A2N());
        return C2H5.A0k(c41681s6, c2h4A0V, c29xA0P, c28u, c28u, null);
    }
}
