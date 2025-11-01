package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bom, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24995Bom extends C1H4 {
    public final MigColorScheme A00;
    public final String A01;
    public final Function1 A02;
    public final FbUserSession A03;
    public final boolean A04;

    public C24995Bom(FbUserSession fbUserSession, MigColorScheme migColorScheme, String str, Function1 function1, boolean z) {
        C18P.A1I(fbUserSession, migColorScheme);
        C24750yX.A0G(function1, 5);
        this.A03 = fbUserSession;
        this.A00 = migColorScheme;
        this.A01 = str;
        this.A04 = z;
        this.A02 = function1;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C6G4 c6g4A05 = C6G3.A05(c41681s6A0N);
        c6g4A05.A0p(144.0f);
        MigColorScheme migColorScheme = this.A00;
        c6g4A05.A2X(migColorScheme.AlR());
        c6g4A05.A2W(this.A04 ? migColorScheme.B7V() : migColorScheme.AeB());
        c6g4A05.A2U(6.0f);
        c6g4A05.A2S(12.0f);
        C29Y c29y = C29X.A02;
        C29X c29xA0Q = AbstractC22363AkO.A0Q(AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, 0, C18O.A05(EnumC45451zD.A04)), 0, AbstractC22359AkK.A06()), C0RG.A00, 100.0f, 0);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V, 0);
        c2heA0p.A2v(true);
        c2heA0p.A2q(this.A01);
        c2heA0p.A2p(migColorScheme);
        c2heA0p.A2o(C29T.A0B);
        c2heA0p.A2U();
        c2heA0p.A2S();
        AbstractC93744aC.A1H(c2h4A0V, c2heA0p);
        c6g4A05.A2d(C2H5.A0B(c41681s6A0N, c2h4A0V, c29xA0Q));
        AbstractC165617oR.A1L(c6g4A05, C22404Al4.A0B(this, 36));
        return c6g4A05.A2N();
    }
}
