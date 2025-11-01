package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bh8 */
/* loaded from: classes6.dex */
public final class C24521Bh8 extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public List A02;
    public Function1 A03;
    public Function2 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(-1.0d);
        int i = 0;
        long jA04 = AbstractC165617oR.A04();
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165617oR.A0S(C0RG.A0C, false));
        long jA06 = AbstractC165617oR.A06();
        C29X c29xA0K = AbstractC165637oT.A0K(AbstractC22360AkL.A0T(c29xA0d, 0, jA06), AbstractC22353AkE.A0l(0, AbstractC22352AkD.A05(this.A00)), 0, AbstractC165617oR.A05());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        for (Object obj : this.A02) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C36550HYd c36550HYd = (C36550HYd) obj;
            if (i != 0) {
                AbstractC22355AkG.A1K(c2h4A0V.A00, c2h4A0V, AbstractC22361AkM.A0J(null, 20.0d, 0));
            }
            C2GO c2goA00 = C2GL.A00(c2h4A0V.A00);
            c2goA00.A29(AbstractC93744aC.A0s(c36550HYd));
            c2goA00.A27(c36550HYd.A03);
            FbUserSession fbUserSession = this.A01;
            Function1 function1 = this.A03;
            C18P.A1J(fbUserSession, function1);
            C196259Mu c196259Mu = new C196259Mu();
            c196259Mu.A00 = fbUserSession;
            c196259Mu.A01 = c36550HYd;
            c196259Mu.A02 = function1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2goA00.A2P(c196259Mu);
            AbstractC22355AkG.A1H(c2goA00, new C22563Ani(i, 11, this, c36550HYd));
            c2h4A0V.A00(c2goA00.A2N());
            i = i2;
        }
        return new BtZ(C2H5.A0Y(c41681s6, c2h4A0V, c29xA0K), null, null, null, null, 1, jA04, jDoubleToRawLongBits, false, false);
    }
}
