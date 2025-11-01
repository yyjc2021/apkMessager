package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bor, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25000Bor extends C1H4 {
    public FbUserSession A00;
    public C4DP A01;
    public C78463kj A02;
    public C2QP A03;
    public MigColorScheme A04;

    public static final void A05(C25000Bor c25000Bor) {
        C4DP c4dp = c25000Bor.A01;
        C78463kj c78463kj = c25000Bor.A02;
        c4dp.BwG(c78463kj);
        C2QP c2qp = c25000Bor.A03;
        FbUserSession fbUserSession = c25000Bor.A00;
        Integer num = C0RG.A15;
        int i = c78463kj.A00;
        Integer numValueOf = Integer.valueOf(i);
        Integer num2 = C0RG.A01;
        C24750yX.A0G(num2, 1);
        C27174Cq5 c27174Cq5 = new C27174Cq5();
        c27174Cq5.A01 = num2;
        c27174Cq5.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C2QP.A07(fbUserSession, c27174Cq5, null, c2qp, num, numValueOf, true);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Context contextA00 = AbstractC480329m.A00(c479229a);
        C78463kj c78463kj = this.A02;
        String strA14 = AbstractC165627oS.A14(contextA00, Integer.valueOf(c78463kj.A01.size()), 2132020226);
        ((C31991Xn) C272118f.A01(68262)).A02();
        C35791gc c35791gc = (C35791gc) AbstractC272018e.A05(68418);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A0C;
        C29X c29xA01 = C61692qy.A01(AbstractC93754aD.A0S(num, 0.0f, 1), num, false, 2);
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s6 = c479229a.A06;
        long jA04 = AbstractC22352AkD.A04(AbstractC480629q.A00(C41681s6.A00(c41681s6), fbUserSession, c35791gc));
        Integer num2 = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165627oS.A0Y(AbstractC22360AkL.A0W(AbstractC165637oT.A0U(AbstractC22362AkN.A0L(C61682qx.A00(c29xA01, num2, 0, jA04), 4.0d, 0), AnonymousClass277.TOP, 1), new C22439Ald(this, 38), 2), num2, new C22439Ald(this, 39)), C0RG.A01, new C22439Ald(this, 40));
        C28u c28u = C28u.CENTER;
        C28u c28u2 = C28u.FLEX_END;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        List list = c78463kj.A02;
        MigColorScheme migColorScheme = this.A04;
        DR8 dr8 = new DR8(this);
        C24750yX.A0G(fbUserSession, 1);
        C18O.A1M(list, 2, migColorScheme);
        C24643Bj6 c24643Bj6 = new C24643Bj6();
        c24643Bj6.A00 = fbUserSession;
        c24643Bj6.A04 = list;
        c24643Bj6.A03 = strA14;
        c24643Bj6.A02 = migColorScheme;
        c24643Bj6.A01 = dr8;
        c24643Bj6.A05 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24643Bj6);
        return C2H5.A0J(c41681s6, c2h4A0V, c29xA0Y, c28u, c28u2);
    }
}
