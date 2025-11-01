package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bk0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24699Bk0 extends C1H4 {
    public FbUserSession A00;
    public AbstractC26194CXw A01;
    public MigColorScheme A02;
    public String A03;
    public String A04;
    public boolean A05;
    public boolean A06;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6;
        C94034ah c94034ahA05;
        C2GD c2gd;
        String str;
        float f;
        int i;
        float f2;
        int i2;
        C1GB c1gbA0P;
        C24750yX.A0G(c479229a, 0);
        C273318u.A05(AbstractC480329m.A00(c479229a), 68195);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        boolean z = this.A05;
        C41731sB c41731sBA01 = AbstractC480329m.A01(c479229a);
        if (z) {
            String strA0C = c41731sBA01.A0C(EnumC34121dP.A02.contentDescriptionResId);
            c41681s6 = c479229a.A06;
            c94034ahA05 = C94024ag.A05(c41681s6);
            MigColorScheme migColorScheme = this.A02;
            c94034ahA05.A2T(migColorScheme);
            c2gd = C2GD.ABSOLUTE;
            c94034ahA05.A0R();
            str = "android.widget.Button";
            c94034ahA05.A28("android.widget.Button");
            f = 48.0f;
            AbstractC22359AkK.A1P(migColorScheme, c94034ahA05, 48.0f);
            AbstractC22353AkE.A1F(EnumC34131dQ.A0h, c45761zkA0O, c94034ahA05);
            c94034ahA05.A2L(strA0C);
            i = 1;
            c94034ahA05.A01.A09 = true;
            c94034ahA05.A27("back-button");
            c94034ahA05.A2A("shared_album_viewer_back_button");
            f2 = 0.0f;
            c94034ahA05.A0Z(0.0f);
            i2 = 87;
        } else {
            String strA0C2 = c41731sBA01.A0C(EnumC34121dP.A03.contentDescriptionResId);
            c41681s6 = c479229a.A06;
            c94034ahA05 = C94024ag.A05(c41681s6);
            MigColorScheme migColorScheme2 = this.A02;
            c94034ahA05.A2T(migColorScheme2);
            c2gd = C2GD.ABSOLUTE;
            c94034ahA05.A0R();
            str = "android.widget.Button";
            c94034ahA05.A28("android.widget.Button");
            f = 48.0f;
            AbstractC22359AkK.A1P(migColorScheme2, c94034ahA05, 48.0f);
            c94034ahA05.A2Q(c45761zkA0O.A02(EnumC34141dR.A16));
            c94034ahA05.A2L(strA0C2);
            i = 1;
            c94034ahA05.A01.A09 = true;
            c94034ahA05.A27("close-button");
            f2 = 0.0f;
            c94034ahA05.A0Z(0.0f);
            i2 = 88;
        }
        DSI.A02(c94034ahA05, this, i2);
        C94024ag c94024agA2N = c94034ahA05.A2N();
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0S = AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(num, 100.0f, 0), 100.0f, 0);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String str2 = this.A04;
        C29T c29t = C29T.A08;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme3 = this.A02;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        C29X c29xA00 = C61672qw.A00(null, num, 100.0f, 0);
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        int i3 = i;
        boolean z2 = i;
        boolean z3 = i;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA00, null, enumC49722Gy, c29v, null, c29t, migColorScheme3, null, str2, null, null, 1.0f, Float.MAX_VALUE, i3, z2, false, z3, false, false, false, false));
        String str3 = this.A03;
        C29T c29t2 = C29T.A04;
        C26T c26tA0Y = AbstractC165607oQ.A0Y(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61672qw.A00(null, num, 100.0f, 0), null, enumC49722Gy, C29V.A0B, null, c29t2, this.A02, null, str3, null, null, 1.0f, Float.MAX_VALUE, i3, z2, false, z3, false, false, false, false), c41681s6, c2h4A0V, c29xA0S);
        FbUserSession fbUserSession = this.A00;
        if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36320811845829482L)) {
            String strA0C3 = AbstractC480329m.A01(c479229a).A0C(EnumC34121dP.A05.contentDescriptionResId);
            C94034ah c94034ahA052 = C94024ag.A05(c41681s6);
            MigColorScheme migColorScheme4 = this.A02;
            c94034ahA052.A2T(migColorScheme4);
            c94034ahA052.A25(c2gd);
            c94034ahA052.A1v(AnonymousClass277.END, f2);
            c94034ahA052.A28(str);
            AbstractC22359AkK.A1P(migColorScheme4, c94034ahA052, f);
            AbstractC22353AkE.A1F(EnumC34131dQ.A2o, c45761zkA0O, c94034ahA052);
            c94034ahA052.A2L(strA0C3);
            c94034ahA052.A28("android.widget.ImageView");
            c94034ahA052.A0Z(f2);
            c94034ahA052.A1s(AnonymousClass277.RIGHT, 8.0f);
            c94034ahA052.A2A("shared_album_viewer_menu_button");
            c94034ahA052.A2S(new DS7(17, c479229a, fbUserSession, this));
            c1gbA0P = c94034ahA052.A2N();
        } else {
            c1gbA0P = AbstractC22352AkD.A0P();
        }
        C24279BdE c24279BdE = new C24279BdE();
        c24279BdE.A01 = c94024agA2N;
        c24279BdE.A02 = c26tA0Y;
        c24279BdE.A00 = c1gbA0P;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24279BdE;
    }
}
