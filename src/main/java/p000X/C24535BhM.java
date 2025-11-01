package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BhM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24535BhM extends C1H4 {
    public FbUserSession A00;
    public C57162hE A01;
    public MigColorScheme A02;
    public Function1 A03;
    public Function1 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jA0B = AbstractC165627oS.A0B();
        C29X c29xA0M = AbstractC22362AkN.A0M(AbstractC165637oT.A0M(null, AbstractC165607oQ.A0s(C0RG.A09, zA1b ? 1 : 0, jA0B), zA1b ? 1 : 0, jA0B), 40.0d, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        BZF bzfA05 = C25484BxM.A05(c2h4A0V.A00);
        bzfA05.A2P(this.A00);
        bzfA05.A2Q(this.A02);
        bzfA05.A1m(this.A01);
        bzfA05.A01.A04 = C22690Apq.A00(this, 27);
        bzfA05.A01.A02 = this.A03 != null ? AbstractC165607oQ.A0b(C22690Apq.A01(this, 28)) : null;
        return AbstractC165607oQ.A0Y(bzfA05.A2N(), c41681s6, c2h4A0V, c29xA0M);
    }
}
