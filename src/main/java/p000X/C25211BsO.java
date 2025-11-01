package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.BsO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25211BsO extends C1H4 {
    public static final C33331bj A03;
    public FbUserSession A00;
    public C5AG A01;
    public MigColorScheme A02;

    static {
        C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
        AbstractC22353AkE.A1O(c33291beA0Z, C01892.meta_lockup_primary_12);
        A03 = AbstractC22359AkK.A0S(c33291beA0Z, C01892.meta_lockup_primary_12_dark);
    }

    public static final C2GF A05(EnumC34131dQ enumC34131dQ, InterfaceC881248q interfaceC881248q, MigColorScheme migColorScheme) {
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C2GG c2ggA05 = C2GF.A05(interfaceC881248q.AgU());
        AbstractC22354AkF.A1C(c2ggA05, migColorScheme);
        AbstractC165617oR.A16(c2ggA05, enumC34131dQ, c45761zkA0O);
        AbstractC165617oR.A1E(c2ggA05, EnumC45451zD.A04);
        c2ggA05.A0a(24.0f);
        c2ggA05.A0p(24.0f);
        return AbstractC22352AkD.A0E(c2ggA05);
    }

    public static final C2H1 A06(MigColorScheme migColorScheme, String str) {
        C29T c29t = C29T.A09;
        C29V c29v = C29V.A09;
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A08, true, 0));
        return new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA0d, null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0186  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        C49302Fg c49302FgA2N;
        C24750yX.A0G(c479229a, 0);
        String strA08 = AbstractC480029j.A08(c479229a, 2132017872);
        String strA082 = AbstractC480029j.A08(c479229a, 2132017867);
        String strA083 = AbstractC480029j.A08(c479229a, 2132017871);
        FbUserSession fbUserSession = this.A00;
        if (C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72340645267642013L)) {
            String strA0k = C18O.A0k(C1CO.A03(), 72903595221123344L);
            if (!AbstractC18130li.A0Q(strA0k)) {
                strA08 = strA0k;
            }
            String strA0k2 = C18O.A0k(C1CO.A03(), 72903595221188881L);
            if (!AbstractC18130li.A0Q(strA0k2)) {
                strA082 = strA0k2;
            }
            String strA0k3 = C18O.A0k(C1CO.A03(), 72903595221254418L);
            if (!AbstractC18130li.A0Q(strA0k3)) {
                strA083 = strA0k3;
            }
        }
        C5AG c5ag = this.A01;
        MigColorScheme migColorScheme = this.A02;
        String strA084 = AbstractC480029j.A08(c479229a, 2132017870);
        AnonymousClass271 anonymousClass271A0J = null;
        if (!D9O.A00(fbUserSession, strA084, c5ag.A02)) {
            C29Y c29y = C29X.A02;
            C29X c29xA0g = AbstractC22362AkN.A0g(AbstractC22362AkN.A0J(null, AbstractC22354AkF.A00(), 0), C0RG.A0u, true);
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            c2h4A0V.A00(A05(EnumC34131dQ.A3h, c2h4A0V, migColorScheme));
            anonymousClass271A0J = AbstractC165617oR.A0J(A06(migColorScheme, strA084), c41681s6, c2h4A0V, c29xA0g);
        }
        String strA085 = AbstractC480029j.A08(c479229a, 2132017868);
        AnonymousClass271 anonymousClass271A0J2 = null;
        if (!D9O.A00(fbUserSession, strA085, c5ag.A02)) {
            C29Y c29y2 = C29X.A02;
            C29X c29xA0g2 = AbstractC22362AkN.A0g(AbstractC22362AkN.A0J(null, AbstractC22354AkF.A00(), 0), C0RG.A0u, true);
            C41681s6 c41681s62 = c479229a.A06;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            c2h4A0V2.A00(A05(EnumC34131dQ.A6m, c2h4A0V2, migColorScheme));
            anonymousClass271A0J2 = AbstractC165617oR.A0J(A06(migColorScheme, strA085), c41681s62, c2h4A0V2, c29xA0g2);
        }
        String strA086 = AbstractC480029j.A08(c479229a, 2132017869);
        AnonymousClass271 anonymousClass271A0J3 = null;
        if (C18N.A1X(C1CO.A08(), 36317049454407685L) && !D9O.A00(fbUserSession, strA086, c5ag.A02)) {
            C29Y c29y3 = C29X.A02;
            C29X c29xA0g3 = AbstractC22362AkN.A0g(AbstractC22362AkN.A0J(null, AbstractC22354AkF.A00(), 0), C0RG.A0u, true);
            C41681s6 c41681s63 = c479229a.A06;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            c2h4A0V3.A00(A05(EnumC34131dQ.A1g, c2h4A0V3, migColorScheme));
            anonymousClass271A0J3 = AbstractC165617oR.A0J(A06(migColorScheme, strA086), c41681s63, c2h4A0V3, c29xA0g3);
        }
        C2H1 c2h1 = null;
        if (!D9O.A00(fbUserSession, strA083, c5ag.A02)) {
            C29T c29t = C29T.A0D;
            C29V c29v = C29V.A07;
            C29Y c29y4 = C29X.A02;
            c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61682qx.A00(AbstractC22362AkN.A0g(null, C0RG.A0u, true), C0RG.A1O, 0, AbstractC22359AkK.A07()), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA083, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, true);
        }
        if (anonymousClass271A0J == null && anonymousClass271A0J2 == null && anonymousClass271A0J3 == null) {
            z = true;
            if (c2h1 != null) {
            }
        } else {
            z = false;
        }
        C29Y c29y5 = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1));
        long jA04 = AbstractC22352AkD.A04(D9O.A01(this.A00, c5ag.A02) ? 16.0f : 64.0f);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        long jA05 = C18O.A05(enumC45451zD);
        Integer num = C0RG.A1G;
        C29X c29xA0T = AbstractC165637oT.A0T(AbstractC22362AkN.A0G(AbstractC22362AkN.A0U(c29xA0d, AbstractC165607oQ.A0s(num, 0, jA04), 0, jA05), AbstractC22354AkF.A00(), 0), num, new C22399Akz(this, 16));
        C41681s6 c41681s64 = c479229a.A06;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
        if (D9O.A00(fbUserSession, strA08, c5ag.A02) && z) {
            c49302FgA2N = null;
        } else {
            C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V4, 0);
            c49312FhA0V.A2R(AbstractC22359AkK.A02(A03, migColorScheme));
            c49312FhA0V.A0y(32.0f);
            c49302FgA2N = c49312FhA0V.A2N();
        }
        c2h4A0V4.A00(c49302FgA2N);
        C2H1 c2h12 = null;
        if (!D9O.A00(fbUserSession, strA08, c5ag.A02)) {
            C29T c29t2 = C29T.A0D;
            c2h12 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC165637oT.A0K(AbstractC165637oT.A0R(null, C0RG.A08, 0, true), AbstractC22353AkE.A0l(0, C18O.A05(enumC45451zD)), 0, C18O.A05(EnumC45451zD.A07)), null, EnumC49722Gy.A04, C29V.A09, null, c29t2, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, true, false);
        }
        c2h4A0V4.A00(c2h12);
        c2h4A0V4.A00(D9O.A00(fbUserSession, strA08, c5ag.A02) ? null : A06(migColorScheme, strA082));
        c2h4A0V4.A00(anonymousClass271A0J);
        c2h4A0V4.A00(anonymousClass271A0J2);
        c2h4A0V4.A00(anonymousClass271A0J3);
        c2h4A0V4.A00(c2h1);
        return C2H5.A06(c41681s64, c2h4A0V4, c29xA0T);
    }
}
