package p000X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bi7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24582Bi7 extends C1H4 {
    public FbUserSession A00;
    public C1GB A01;
    public CJJ A02;
    public C53292Zf A03;
    public String A04;
    public Function0 A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29249Dpa.A00);
        C2J4.A00(c479229a, C29248DpZ.A00, new Object[0]);
        FbUserSession fbUserSession = this.A00;
        if (!C18N.A1X(C1CO.A0B(fbUserSession, 0), 36324471158101606L) || AbstractC165627oS.A1Y(c2jgA00)) {
            C1GB c1gb = this.A01;
            String str = this.A04;
            return new C25169Bra(fbUserSession, c1gb, this.A02, this.A03, str, this.A05);
        }
        C29Y c29y = C29X.A02;
        C29X c29xA0Y = AbstractC165627oS.A0Y(null, C0RG.A0Y, C22557Anc.A01(c2jgA00, 13));
        C41681s6 c41681s6 = c479229a.A06;
        return AbstractC165617oR.A0J(this.A01, c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA0Y);
    }
}
