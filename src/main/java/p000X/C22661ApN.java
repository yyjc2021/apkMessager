package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.ApN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22661ApN extends C1H4 {
    public final FbUserSession A00;
    public final List A01;
    public final MigColorScheme A02;
    public final String A03;
    public final String A04;
    public final List A05;
    public final List A06;

    public C22661ApN(FbUserSession fbUserSession, MigColorScheme migColorScheme, String str, String str2, List list, List list2, List list3) {
        C18P.A1I(fbUserSession, migColorScheme);
        C24750yX.A0G(list3, 5);
        this.A00 = fbUserSession;
        this.A02 = migColorScheme;
        this.A01 = list;
        this.A06 = list2;
        this.A05 = list3;
        this.A03 = str;
        this.A04 = str2;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C22387Akn(this, 28));
        List list = this.A05;
        C56812gb c56812gb = new C56812gb(null, (List) c2jgA00.A00());
        C272118f.A01(98439);
        C41681s6 c41681s6 = c479229a.A06;
        Context contextA00 = C41681s6.A00(c41681s6);
        String str = this.A04;
        String str2 = this.A03;
        if (str2 != null && str != null) {
            C30347EJe c30347EJeA0n = AbstractC22355AkG.A0H(245).A0n(contextA00, this.A00);
            c30347EJeA0n.A00 = new C22664ApQ(c2jgA00, str);
            c30347EJeA0n.A00(str2, list);
        }
        C29Y c29y = C29X.A02;
        long jA0B = AbstractC165627oS.A0B();
        Integer num = C0RG.A0A;
        AnonymousClass271 anonymousClass271A0a = null;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA0B);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A02;
        int iA08 = C18N.A08(AbstractC93734aB.A0o(fbUserSession, 0), 72622317816972308L);
        Float fValueOf = Float.valueOf(32.0f);
        long jA06 = AbstractC165617oR.A06();
        Integer num2 = C0RG.A0E;
        c2h4A0V.A00(new C56822gc(fbUserSession, C61682qx.A00(null, num2, 0, jA06), migColorScheme, c56812gb, fValueOf, null, null, null, iA08, 0, true, false));
        if (C18N.A1X(C1CO.A03(), 72340842838628326L)) {
            C29X c29xA002 = C61682qx.A00(AbstractC22362AkN.A0Y(null, AbstractC165607oQ.A0s(num, 0, jA0B), 0, jA0B), num2, 0, jA06);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V2, 0);
            c2heA0p.A2Q();
            AbstractC165607oQ.A1S(c2heA0p, c2h4A0V2, 2132027373);
            c2heA0p.A2p(migColorScheme);
            c2heA0p.A2T();
            c2heA0p.A2o(C29T.A0A);
            AbstractC93744aC.A1H(c2h4A0V2, c2heA0p);
            anonymousClass271A0a = C2H5.A0a(c41681s62, c2h4A0V2, c29xA002);
        }
        c2h4A0V.A00(anonymousClass271A0a);
        return AbstractC165607oQ.A0Y(new C22662ApO(fbUserSession, this.A06, true), c41681s6, c2h4A0V, c29xA00);
    }
}
