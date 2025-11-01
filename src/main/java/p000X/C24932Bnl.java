package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* renamed from: X.Bnl */
/* loaded from: classes6.dex */
public final class C24932Bnl extends C1H4 {
    public static final long A03 = AbstractC22356AkH.A05();
    public static final List A04 = AbstractC16250gj.A1H("Happy Birthday", "Happy Bday!", "HBD!!");
    public C4H5 A00;
    public List A01;
    public boolean A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C23198Ayq c23198AyqA00 = Ca6.A00(c2h4A0V, AbstractC22352AkD.A0f(AbstractC165627oS.A0G()), null, null, null);
        int i = 0;
        Boolean boolValueOf = Boolean.valueOf(this.A02);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s62 = c2h4A0V.A00;
        AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        C120905mt c120905mt = new C120905mt();
        List list = this.A01;
        if (list.isEmpty()) {
            list = A04;
        }
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            String str = (String) obj;
            C271918d c271918dA0Q = AbstractC22358AkJ.A0Q(c41681s62, 66203);
            C29Y c29y = C29X.A02;
            C29X c29xA0N = AbstractC22362AkN.A0N(null, 2.0d, 0);
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C94074al c94074alA05 = C94064ak.A05(c2h4A0V2.A00);
            c94074alA05.A2Y(fbUserSessionA0G);
            c94074alA05.A2b(str);
            c94074alA05.A2W(AbstractC22354AkF.A0j(c271918dA0Q).B7S());
            int iAeB = AbstractC22354AkF.A0j(c271918dA0Q).AeB();
            long j = A03;
            c94074alA05.A2X(AbstractC50172Iv.A05(AbstractC22358AkJ.A01(c2h4A0V2, j), iAeB));
            c94074alA05.A2M(true);
            C94064ak c94064ak = c94074alA05.A01;
            c94064ak.A0A = AbstractC22352AkD.A01(c94074alA05, 8.0f);
            c94074alA05.A2S(14.0f);
            c94074alA05.A0l(1.0f);
            c94064ak.A00 = AbstractC165617oR.A02(c2h4A0V2, j);
            c94064ak.A0E = new ViewOnClickListenerC22733Aqf(this, str, i);
            c120905mt.A02(AbstractC165607oQ.A0Y(c94074alA05.A2N(), c41681s62, c2h4A0V2, c29xA0N), Integer.valueOf(i));
            i = i2;
        }
        return AbstractC165617oR.A0H(new C120995n2(c4fk, c23198AyqA00, null, null, null, null, null, AnonymousClass657.A07(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), c120905mt, null, null, null, null, null, null, null, false, false, boolValueOf, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false), c41681s6, c2h4A0V);
    }
}
