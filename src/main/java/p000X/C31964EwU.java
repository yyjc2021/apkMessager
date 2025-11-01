package p000X;

import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.EwU, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31964EwU extends C1H4 {
    public static final CallerContext A05 = CallerContext.A0B("CoWatchHeaderComponentSpec");
    public FbUserSession A00;
    public MigColorScheme A01;
    public String A02;
    public String A03;
    public String A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String str;
        C24750yX.A0G(c479229a, 0);
        Object objA0q = AbstractC22355AkG.A0q(c479229a, 66204);
        String str2 = this.A04;
        if (str2 == null || (str = this.A03) == null) {
            return null;
        }
        C29Y c29y = C29X.A02;
        long jA07 = AbstractC22359AkK.A07();
        Integer num = C0RG.A06;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA07);
        Integer num2 = C0RG.A00;
        C29X c29xA002 = C61672qw.A00(c29xA00, num2, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C41681s6 c41681s62 = c2h4A00.A00;
        C22594AoD c22594AoDA05 = C22593AoC.A05(c41681s62);
        c22594AoDA05.A2R(18.0f);
        AbstractC165617oR.A1G(c22594AoDA05, EnumC45451zD.A05);
        MigColorScheme migColorScheme = this.A01;
        c22594AoDA05.A2S(migColorScheme == objA0q ? migColorScheme.AlR() : migColorScheme.BHB());
        c22594AoDA05.A2P();
        c22594AoDA05.A0q(100.0f);
        C29X c29xA0Q = AbstractC165637oT.A0Q(null, num2, migColorScheme.Az7(), 2);
        C2H4 c2h4A002 = C1GB.A00(c41681s62);
        C41681s6 c41681s63 = c2h4A002.A00;
        C2H4 c2h4A003 = C1GB.A00(c41681s63);
        C41681s6 c41681s64 = c2h4A003.A00;
        C53E c53eA06 = C53C.A06(c41681s64);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        c53gA0E.A01(InterfaceC84623wX.A01);
        AbstractC165617oR.A18(c53eA06, c53gA0E);
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c53eA06.A2P(uriA04);
        c53eA06.A2T(A05);
        c53eA06.A0a(80.0f);
        c53eA06.A0p(80.0f);
        c53eA06.A0L();
        AbstractC165627oS.A1E(c53eA06, c2h4A003);
        String str3 = this.A02;
        C29X c29xA0c = AbstractC22362AkN.A0c(null, EnumC45451zD.A04, num, 0);
        C2H4 c2h4A004 = C1GB.A00(c41681s64);
        C29T c29t = C29T.A0E;
        C29V c29v = C29V.A09;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A004.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str2, null, null, 1.0f, Float.MAX_VALUE, 2, false, false, true, false, false, false, false));
        if (str3 != null) {
            c2h4A004.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, C29V.A0B, null, C29T.A04, migColorScheme, null, str3, null, null, 1.0f, Float.MAX_VALUE, 1, false, false, true, false, false, false, false));
        }
        c2h4A003.A00(C2H5.A0C(c41681s64, c2h4A004, c29xA0c));
        c2h4A002.A00(C2H5.A0T(c41681s63, c2h4A003));
        c22594AoDA05.A2Y(C2H5.A0Y(c41681s62, c2h4A002, c29xA0Q));
        return AbstractC165607oQ.A0Y(c22594AoDA05.A2N(), c41681s6, c2h4A00, c29xA002);
    }
}
