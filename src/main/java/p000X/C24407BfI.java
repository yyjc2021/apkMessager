package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01914;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.BfI */
/* loaded from: classes6.dex */
public final class C24407BfI extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public User A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String strA00;
        C24750yX.A0G(c479229a, 0);
        MigColorScheme migColorScheme = this.A01;
        FbUserSession fbUserSession = this.A00;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 100.0f, 0);
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        C29X c29xA0N = AbstractC22362AkN.A0N(c29xA00, enumC45451zD.A00() + AbstractC22353AkE.A02(), 0);
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        User user = this.A02;
        String strA0z = AbstractC22353AkE.A0z(user);
        String str = user.A1S;
        if (str == null || str.length() == 0) {
            strA00 = strA0z;
            strA0z = AbstractC480029j.A08(c2h4A0V, 2132035107);
        } else {
            strA00 = AbstractC22999AvA.A00(str);
        }
        C29X c29xA0J = AbstractC22363AkO.A0J(C61672qw.A00(null, num, 100.0f, 0), enumC45451zD, 0);
        Integer num3 = C0RG.A0C;
        C29X c29xA002 = C61672qw.A00(c29xA0J, num3, 0.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        UserKey userKey = this.A02.A0n;
        C24750yX.A0C(userKey);
        MigColorScheme migColorScheme2 = this.A01;
        C53292Zf c53292Zf = AbstractC53282Ze.A00;
        C24750yX.A0D(c53292Zf);
        EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0G;
        c2h4A0V2.A00(new C64792wc(fbUserSession, null, c53292Zf, null, enumC53342Zk, enumC53342Zk, EnumC53392Zp.A04, migColorScheme2, userKey, null, 0));
        C24750yX.A0F(strA00);
        long jA07 = AbstractC22359AkK.A07();
        Integer num4 = C0RG.A1O;
        C29X c29xA003 = C61682qx.A00(null, num4, 0, jA07);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C29T c29t = C29T.A08;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme3 = this.A01;
        C29W c29w = C29W.A02;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        AbstractC165627oS.A1H(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, c29w, enumC49722Gy, c29v, null, c29t, migColorScheme3, null, strA00, null, null, 1.0f, Float.MAX_VALUE, 3, true, false, true, false, false, true, false), c41681s63, c2h4A0V3, c2h4A0V2, c29xA003);
        C24750yX.A0F(strA0z);
        AbstractC165627oS.A1H(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, c29w, enumC49722Gy, C29V.A0B, null, C29T.A02, this.A01, null, strA0z, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s63, AbstractC165627oS.A0V(c41681s63), c2h4A0V2, AbstractC165637oT.A0O(null, num4, 2.0d, 0));
        AbstractC22354AkF.A1K(c41681s62, c2h4A0V2, c2h4A0V, c29xA002);
        C29X c29xA0O = AbstractC165637oT.A0O(C61672qw.A00(null, num, 100.0f, 0), num4, 24.0d, 0);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA0M = AbstractC22361AkM.A0M(AbstractC165637oT.A0O(null, num, 74.0d, 0), AbstractC165607oQ.A0s(num3, 0, AbstractC22357AkI.A0A()), num3, 0.0f, 1);
        C41681s6 c41681s64 = c2h4A0V4.A00;
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s64);
        C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V5, 0);
        c49312FhA0V.A2Q();
        c49312FhA0V.A0p(74.0f);
        c49312FhA0V.A0a(40.0f);
        boolean z = this.A03;
        int i = C01914.messenger_username_nux_assets_username_bg_bolt_updated__light;
        if (z) {
            i = C01914.messenger_username_nux_assets_username_bg_bolt_updated__dark;
        }
        c49312FhA0V.A2R(i);
        AbstractC165627oS.A1I(c49312FhA0V.A2N(), c41681s64, c2h4A0V5, c2h4A0V4, c29xA0M);
        C26T c26tA0a = AbstractC165607oQ.A0a(C2H5.A0B(c41681s62, c2h4A0V4, c29xA0O), c41681s6, c2h4A0V, c29xA0N);
        C29X c29xA01 = C61692qy.A01(AbstractC165647oU.A0Q(null, num2, num, 100.0f, 0), num, c28u, 1);
        C24750yX.A0G(migColorScheme, 1);
        C24454Bg3 c24454Bg3 = new C24454Bg3();
        c24454Bg3.A03 = migColorScheme;
        c24454Bg3.A01 = c26tA0a;
        c24454Bg3.A04 = true;
        c24454Bg3.A00 = C01882._name_removed__res_0x7f19000e;
        c24454Bg3.A02 = c29xA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24454Bg3;
    }
}
