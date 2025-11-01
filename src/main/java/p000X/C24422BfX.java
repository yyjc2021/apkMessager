package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BfX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24422BfX extends C1H4 {
    public FbUserSession A00;
    public C31989Ewt A01;
    public MigColorScheme A02;
    public Function1 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        FbUserSession fbUserSession = this.A00;
        C29Y c29y = C29X.A02;
        C29X c29xA0J = AbstractC22363AkO.A0J(null, EnumC45451zD.A05, 0);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        BZF bzfA05 = C25484BxM.A05(c2h4A0V2.A00);
        bzfA05.A2P(fbUserSession);
        bzfA05.A2Q(this.A02);
        bzfA05.A01.A0C = true;
        bzfA05.A0T();
        bzfA05.A01.A0A = AbstractC480029j.A08(c2h4A0V2, 2132017708);
        bzfA05.A01.A04 = C22540AnK.A00(this, 18);
        AbstractC165627oS.A1I(bzfA05.A2N(), c41681s6, c2h4A0V2, c2h4A0V, c29xA0J);
        return AbstractC165617oR.A0H(this.A01, c41681s6A0N, c2h4A0V);
    }
}
