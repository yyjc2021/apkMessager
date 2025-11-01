package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class IME extends C1H4 {
    public Context A00;
    public C273418w A01;
    public String A02;
    public String A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        I1F i1fA00 = JCK.A00(c41681s62);
        i1fA00.A0t(this.A02);
        i1fA00.A0v(this.A03);
        I1Q i1qA00 = JCI.A00(c41681s62);
        i1qA00.A0q(SY2.AC4);
        i1fA00.A01 = new C40601JKs(i1qA00);
        I0O i0oA04 = AbstractC42040JuP.A04(c41681s62);
        i0oA04.A0t("Open");
        AbstractC42040JuP.A0H(i0oA04, new C29972E3n(15, c2h4A0V, fbUserSessionA0G, this));
        i1fA00.A05 = new C40602JKt(i0oA04);
        AbstractC42040JuP.A0C(JIL.A00, i1fA00, c2h4A0V);
        return C2H5.A03(c41681s6, c2h4A0V);
    }
}
