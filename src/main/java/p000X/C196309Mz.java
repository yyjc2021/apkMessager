package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Mz */
/* loaded from: classes5.dex */
public final class C196309Mz extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public C4H5 A02;
    public boolean A03;

    public C196309Mz(FbUserSession fbUserSession, MigColorScheme migColorScheme, C4H5 c4h5, boolean z) {
        C18Q.A0W(fbUserSession, c4h5, migColorScheme);
        this.A00 = fbUserSession;
        this.A02 = c4h5;
        this.A01 = migColorScheme;
        this.A03 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(null, num, 100.0f, 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C1287564u c1287564u = new C1287564u(c41681s62);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        c1287564u.A07(anonymousClass277, 1.0f);
        MigColorScheme migColorScheme = this.A01;
        c1287564u.A08(anonymousClass277, migColorScheme.Ap3());
        C1287664v c1287664vA01 = c1287564u.A01();
        Integer num2 = C0RG.A01;
        c2h4A0V.A00(C2H5.A0q(c41681s62, C61692qy.A01(c29xA00, num2, c1287664vA01, 1)));
        C29X c29xA002 = C61672qw.A00(C61672qw.A00(null, num2, 1.0f, 1), num, 100.0f, 0);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C29X c29xA003 = C61682qx.A00(null, C0RG.A08, 0, C18O.A05(enumC45451zD));
        long jA07 = AbstractC165617oR.A07(AbstractC165627oS.A05(c41681s62.A0C));
        Integer num3 = C0RG.A0u;
        C29X c29xA004 = c29xA002.A00(C61682qx.A00(c29xA003, num3, 0, jA07));
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA0R = AbstractC165637oT.A0R(C61672qw.A00(null, num2, 1.0f, 1), num3, 2, true);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        boolean z = this.A03;
        String strA08 = AbstractC480029j.A08(c2h4A0V3, z ? 2132025893 : 2132025878);
        C29T c29t = C29T.A05;
        C29V c29v = C29V.A09;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V3.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false));
        c2h4A0V3.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, C29V.A0B, null, C29T.A02, migColorScheme, null, AbstractC480029j.A08(c2h4A0V3, z ? 2132025892 : 2132025870), null, null, 1.0f, Float.MAX_VALUE, 2, true, false, true, false, false, false, false));
        c2h4A0V2.A00(C2H5.A06(c41681s63, c2h4A0V3, c29xA0R));
        C195349Jh c195349JhA05 = C196989Pr.A05(c41681s63);
        AbstractC165607oQ.A1M(c195349JhA05);
        c195349JhA05.A2P(migColorScheme);
        c195349JhA05.A2L(c41681s63.A0P(2132025869));
        c195349JhA05.A0L();
        AbstractC165617oR.A1I(c195349JhA05, enumC45451zD);
        c195349JhA05.A01.A00 = C9YR.A04;
        AbstractC49322Fi.A00(c195349JhA05, C61692qy.A01(null, C0RG.A1G, new C22395Akv(this, 15), 2));
        return AbstractC165617oR.A0H(AbstractC165607oQ.A0c(c195349JhA05.A2N(), c41681s62, c2h4A0V2, c29xA004), c41681s6, c2h4A0V);
    }
}
