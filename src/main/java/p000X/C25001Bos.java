package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bos, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25001Bos extends C1H4 {
    public FbUserSession A00;
    public C4DP A01;
    public C78473kk A02;
    public C2QP A03;
    public MigColorScheme A04;

    public static final void A05(C25001Bos c25001Bos) {
        C4DP c4dp = c25001Bos.A01;
        C78473kk c78473kk = c25001Bos.A02;
        c4dp.BwI(c78473kk);
        C2QP c2qp = c25001Bos.A03;
        FbUserSession fbUserSession = c25001Bos.A00;
        Integer num = C0RG.A15;
        int i = c78473kk.A00;
        Integer numValueOf = Integer.valueOf(i);
        Integer num2 = C0RG.A00;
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
        C31991Xn c31991Xn = (C31991Xn) C272118f.A01(68262);
        c31991Xn.A02();
        boolean zA1X = C18N.A1X(C31991Xn.A01(c31991Xn), 72340009621852053L);
        C35791gc c35791gc = (C35791gc) AbstractC272018e.A05(68418);
        Context contextA00 = AbstractC480329m.A00(c479229a);
        C78473kk c78473kk = this.A02;
        String string = zA1X ? contextA00.getString(2132020227) : contextA00.getString(2132020228, AnonymousClass001.A1Z(c78473kk.A02.size()));
        C24750yX.A0F(string);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A0C;
        C29X c29xA01 = C61692qy.A01(AbstractC93754aD.A0S(num, 0.0f, 1), num, false, 2);
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s6 = c479229a.A06;
        long jA04 = AbstractC22352AkD.A04(AbstractC480629q.A00(C41681s6.A00(c41681s6), fbUserSession, c35791gc));
        Integer num2 = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165627oS.A0Y(AbstractC22360AkL.A0W(AbstractC165637oT.A0U(AbstractC22362AkN.A0L(C61682qx.A00(c29xA01, num2, 0, jA04), 4.0d, 0), AnonymousClass277.TOP, 1), new C22439Ald(this, 42), 2), num2, new C22439Ald(this, 43)), C0RG.A01, new C22439Ald(this, 44));
        C28u c28u = C28u.CENTER;
        C28u c28u2 = C28u.FLEX_END;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        List list = c78473kk.A01;
        MigColorScheme migColorScheme = this.A04;
        boolean z = c78473kk.A03;
        DR9 dr9 = new DR9(this);
        C24750yX.A0G(fbUserSession, 1);
        AbstractC93764aE.A0k(2, list, string, migColorScheme);
        C24643Bj6 c24643Bj6 = new C24643Bj6();
        c24643Bj6.A00 = fbUserSession;
        c24643Bj6.A04 = list;
        c24643Bj6.A03 = string;
        c24643Bj6.A02 = migColorScheme;
        c24643Bj6.A01 = dr9;
        c24643Bj6.A05 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24643Bj6);
        return C2H5.A0J(c41681s6, c2h4A0V, c29xA0Y, c28u, c28u2);
    }
}
