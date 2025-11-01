package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BtV extends C4DG {
    public static final C2TK A06 = new C2TK(C49382Fo.A00, DVH.A00, 0, false);
    public int A00;
    public Fragment A01;
    public C29X A02;
    public EnumC39780Iun A03;
    public Function1 A04;
    public boolean A05;

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        Object objA00 = C2J4.A00(c49352Fl, C29622Dvd.A00, AbstractC22355AkG.A1b(c49352Fl));
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(AbstractC480329m.A00(c49352Fl));
        C29X c29x = this.A02;
        C61672qw c61672qwA0q = AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0T = AbstractC22362AkN.A0T(c29x, c61672qwA0q, 1);
        long jA02 = c49352Fl.A02();
        C2TK c2tk = A06;
        C49402Fq c49402Fq = new C49402Fq(c2tk, C29621Dvc.A00, new C36486HVd(4, objA00, fbUserSessionA0M, this), jA02);
        C24750yX.A0G(c2tk, 1);
        DVR dvr = new DVR();
        dvr.A00 = c2tk;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C2G1(c29xA0T, dvr, c49402Fq);
    }
}
