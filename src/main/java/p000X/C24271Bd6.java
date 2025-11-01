package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;

/* renamed from: X.Bd6 */
/* loaded from: classes6.dex */
public final class C24271Bd6 extends C1H4 {
    public FbUserSession A00;
    public C23923BRa A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, zA1b ? 1 : 0));
        long jA06 = AbstractC22356AkH.A06();
        Integer num2 = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(c29xA0d, num2, zA1b ? 1 : 0, jA06);
        C28u c28u = C28u.FLEX_START;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA01 = C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1);
        long jA04 = AbstractC165617oR.A04();
        C29X c29xA002 = C61682qx.A00(AbstractC22361AkM.A0M(C61682qx.A00(c29xA01, num2, 1, jA04), AbstractC165607oQ.A0s(C0RG.A0N, 1, jA04), num, 100.0f, zA1b ? 1 : 0), num2, zA1b ? 1 : 0, jA06);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C190758yW c190758yWA05 = C190768yX.A05(c2h4A0V2.A00);
        c190758yWA05.A2P(new int[]{2130706432, 0});
        c190758yWA05.A0a(56.0f);
        AbstractC165627oS.A1I(c190758yWA05.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA002);
        C53402Zq c53402ZqA05 = C53382Zo.A05(c41681s62);
        c53402ZqA05.A0w(16.0f);
        c53402ZqA05.A0v(10.0f);
        C28u c28u2 = C28u.CENTER;
        c53402ZqA05.A1o(c28u2);
        c53402ZqA05.A2P(this.A00);
        EnumC27841Bf enumC27841Bf = EnumC27841Bf.FACEBOOK;
        String str = this.A01.A01.A03;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        c53402ZqA05.A2S(new UserKey(enumC27841Bf, str));
        c53402ZqA05.A01.A06 = EnumC53302Zg.CIRCULAR;
        c53402ZqA05.A2R(this.A02);
        c53402ZqA05.A2Q(AbstractC53282Ze.A06);
        AbstractC22354AkF.A1N(c2h4A0V, c53402ZqA05);
        C29T c29t = C29T.A03;
        C29V c29v = C29V.A0G;
        MigColorScheme migColorScheme = this.A02;
        C29W c29w = C29W.A08;
        C29X c29xA012 = C61692qy.A01(null, num, c28u2, 1);
        long jA0B = AbstractC165627oS.A0B();
        long jA05 = AbstractC165617oR.A05();
        C29X c29xA003 = C61682qx.A00(c29xA012, C0RG.A0G, zA1b ? 1 : 0, jA0B);
        Integer num3 = C0RG.A0H;
        C29X c29xA004 = C61682qx.A00(c29xA003, num3, zA1b ? 1 : 0, jA05);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA004, c29w, enumC49722Gy, c29v, null, c29t, migColorScheme, null, "Interesting Name", null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        C29T c29t2 = C29T.A02;
        return AbstractC22354AkF.A0c(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(C61692qy.A01(null, num, c28u2, 1), num3, zA1b ? 1 : 0, jA05), c29w, enumC49722Gy, C29V.A0B, null, c29t2, this.A02, null, "10h ago", null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s6, c2h4A0V, c29xA00, c28u);
    }
}
