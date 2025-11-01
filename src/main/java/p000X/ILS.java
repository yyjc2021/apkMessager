package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ILS extends C1H4 {
    public FbUserSession A00;
    public C41656JlF A01;
    public JKY A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43426KfH.A00);
        J7O j7o = (J7O) c2jgA00.A00();
        if (j7o != null) {
            FbUserSession fbUserSession = this.A00;
            C55321RfK c55321RfK = new C55321RfK(c2jgA00, 37);
            C24750yX.A0G(fbUserSession, 1);
            ILT ilt = new ILT();
            ilt.A00 = fbUserSession;
            ilt.A01 = j7o;
            ilt.A02 = c55321RfK;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return ilt;
        }
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
        Collection collectionValues = this.A01.A00.values();
        for (J7O j7o2 : AbstractC12100Xa.A0s(collectionValues, new C270717q(new Function1[]{C43818Klq.A00, C43819Klr.A00}, 2)).subList(0, Math.min(5, collectionValues.size()))) {
            AnonymousClass655.A00(new IPP(j7o2, new HTR(9, j7o2, this), new HTR(10, j7o2, c2jgA00)), anonymousClass655A0Y, Integer.valueOf(j7o2.A00.BLs()), false);
        }
        return new C120995n2(c4fk, null, null, null, null, null, null, AnonymousClass657.A05(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
    }
}
