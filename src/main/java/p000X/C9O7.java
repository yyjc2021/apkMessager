package p000X;

import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import redex.C$StoreFenceHelper;

/* renamed from: X.9O7 */
/* loaded from: classes5.dex */
public final class C9O7 extends C1H4 {
    public static final C273418w A04 = C273318u.A00(147748);
    public FbUserSession A00;
    public C89744Gn A01;
    public C89744Gn A02;
    public MigColorScheme A03;

    public C9O7(FbUserSession fbUserSession, C89744Gn c89744Gn, MigColorScheme migColorScheme) {
        C18P.A1I(fbUserSession, migColorScheme);
        this.A00 = fbUserSession;
        this.A03 = migColorScheme;
        this.A01 = null;
        this.A02 = c89744Gn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165617oR.A0S(C0RG.A0D, "EDIT_MESSAGE_TOP_BAR_TAG"));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0P = AbstractC165637oT.A0P(null, C0RG.A00, zA1b ? 1 : 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C1287564u c1287564u = new C1287564u(c41681s62);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        c1287564u.A07(anonymousClass277, 1.0f);
        MigColorScheme migColorScheme = this.A03;
        c1287564u.A08(anonymousClass277, migColorScheme.Ap3());
        c2h4A0V.A00(C2H5.A0Y(c41681s62, AbstractC165627oS.A0V(c41681s62), AbstractC165637oT.A0S(c29xA0P, C0RG.A01, c1287564u.A01())));
        C195349Jh c195349JhA05 = C196989Pr.A05(c41681s62);
        AbstractC165607oQ.A1M(c195349JhA05);
        C89744Gn c89744GnA0b = this.A01;
        if (c89744GnA0b == null) {
            c89744GnA0b = AbstractC165607oQ.A0b(new C22660ApM(39, c2h4A0V, this));
        }
        c195349JhA05.A1a(c89744GnA0b);
        c195349JhA05.A2P(migColorScheme);
        c195349JhA05.A2L(AbstractC480029j.A08(c2h4A0V, 2132025795));
        c195349JhA05.A0L();
        c195349JhA05.A01.A00 = C9YR.A04;
        C196989Pr c196989PrA2N = c195349JhA05.A2N();
        C24750yX.A0C(c196989PrA2N);
        int iB7S = migColorScheme.B7S();
        C29T c29t = C29T.A05;
        long jA0A = AbstractC165637oT.A0A(AbstractC165607oQ.A03(c29t));
        Typeface typefaceA00 = AbstractC49822Hj.A04(c29t).A00(AbstractC480329m.A00(c2h4A0V));
        long jA05 = C18O.A05(EnumC45451zD.A09);
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A06, zA1b ? 1 : 0, C18O.A05(EnumC45451zD.A04)), C0RG.A0u, zA1b ? 1 : 0, AbstractC165617oR.A07(AbstractC165607oQ.A09(c41681s62).getDimensionPixelSize(C01882._name_removed__res_0x7f190091)));
        C273418w.A0G(A04);
        String strA0P = c41681s62.A0P(2132026151);
        C9M2 c9m2 = new C9M2();
        c9m2.A04 = c196989PrA2N;
        c9m2.A00 = iB7S;
        c9m2.A02 = jA0A;
        c9m2.A03 = typefaceA00;
        c9m2.A01 = jA05;
        c9m2.A05 = c29xA00;
        c9m2.A06 = strA0P;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165607oQ.A0Y(c9m2, c41681s6, c2h4A0V, c29xA0d);
    }
}
