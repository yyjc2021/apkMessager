package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Boh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24990Boh extends C1H4 {
    public final MigColorScheme A00;
    public final Integer A01;
    public final Long A02;
    public final boolean A03;
    public final FbUserSession A04;

    public C24990Boh(FbUserSession fbUserSession, MigColorScheme migColorScheme, Integer num, Long l, boolean z) {
        C18P.A1I(fbUserSession, migColorScheme);
        this.A04 = fbUserSession;
        this.A00 = migColorScheme;
        this.A01 = num;
        this.A02 = l;
        this.A03 = z;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AnonymousClass271 anonymousClass271A0Y;
        C24750yX.A0G(c479229a, 0);
        Integer num = this.A01;
        AnonymousClass271 anonymousClass271A0Y2 = null;
        if (num == null) {
            anonymousClass271A0Y = null;
        } else {
            if (num.intValue() != 0) {
                throw C18N.A16();
            }
            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A0J;
            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
            boolean z = this.A03;
            MigColorScheme migColorScheme = this.A00;
            Drawable drawableA0A = c45761zkA0O.A0A(enumC34131dQ, z ? migColorScheme.BOb() : migColorScheme.BCP());
            C29Y c29y = C29X.A02;
            C29X c29xA00 = C61672qw.A00(null, C0RG.A01, 0.0f, 1);
            Integer num2 = C0RG.A0C;
            C29X c29xA0U = AbstractC22362AkN.A0U(C61672qw.A00(c29xA00, num2, 0.0f, 1), AbstractC22353AkE.A0l(0, AbstractC22356AkH.A07()), 0, AbstractC165627oS.A0H());
            long jA08 = AbstractC22358AkJ.A08();
            C29X c29xA002 = C61682qx.A00(C61682qx.A00(c29xA0U, num2, 0, jA08), C0RG.A00, 0, jA08);
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawableA0A, c2h4A0V.A00, 0);
            c49312FhA0g.A0p(20.0f);
            c49312FhA0g.A0a(20.0f);
            c49312FhA0g.A2Q();
            AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA0g);
            anonymousClass271A0Y = C2H5.A0Y(c41681s6, c2h4A0V, c29xA002);
        }
        Long l = this.A02;
        if (l != null) {
            C29V c29v = this.A03 ? C29V.A0A : C29V.A0B;
            C41681s6 c41681s62 = c479229a.A06;
            String strA03 = ((C2VJ) AbstractC22356AkH.A0m(c41681s62, 68519)).A03(l.longValue());
            C29Y c29y2 = C29X.A02;
            C29X c29xA0P = AbstractC22363AkO.A0P(null, C0RG.A01, 1.0f);
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V2, 0);
            c2heA0p.A2p(this.A00);
            c2heA0p.A2q(strA03);
            c2heA0p.A2n(c29v);
            c2heA0p.A2Z();
            c2heA0p.A2g(1);
            AbstractC93744aC.A1H(c2h4A0V2, c2heA0p);
            anonymousClass271A0Y2 = C2H5.A0Y(c41681s62, c2h4A0V2, c29xA0P);
        }
        C29Y c29y3 = C29X.A02;
        C29X c29xA0P2 = AbstractC165637oT.A0P(null, C0RG.A00, 0);
        C41681s6 c41681s63 = c479229a.A06;
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(anonymousClass271A0Y, c41681s63);
        c2h4A0O.A00(anonymousClass271A0Y2);
        return C2H5.A0f(c41681s63, c2h4A0O, c29xA0P2);
    }
}
