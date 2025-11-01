package p000X;

import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bjp */
/* loaded from: classes6.dex */
public final class C24688Bjp extends C1H4 {
    public LiveData A00;
    public FbUserSession A01;
    public C27159Cpq A02;
    public EAG A03;
    public MigColorScheme A04;
    public boolean A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        List<BQI> listA0f = AbstractC22364AkP.A0f(this.A00, c479229a);
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A04));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A04;
        boolean z = this.A05;
        c2h4A0V.A00(new C25126Bqt(null, migColorScheme, EnumC93924aW.A02, z ? EnumC34121dP.A05 : EnumC34121dP.A02, C28260DSg.A00(this, 16), C28260DSg.A00(this, 17), AbstractC480029j.A08(c2h4A0V, z ? 2132033683 : 2132033686), null, 0, true, false, false, true));
        C29X c29xA0I = AbstractC22361AkM.A0I(null);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s62 = c2h4A0V.A00;
        AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z2 = anonymousClass050.A0Y;
        C120905mt c120905mt = new C120905mt();
        ArrayList arrayListA1R = AnonymousClass177.A1R(listA0f);
        for (BQI bqi : listA0f) {
            long j = bqi.A01;
            MigColorScheme migColorScheme2 = this.A04;
            EAG eag = this.A03;
            boolean z3 = this.A06;
            AbstractC93764aE.A0k(1, fbUserSession, migColorScheme2, eag);
            C24523BhA c24523BhA = new C24523BhA();
            c24523BhA.A00 = fbUserSession;
            c24523BhA.A02 = bqi;
            c24523BhA.A03 = migColorScheme2;
            c24523BhA.A01 = eag;
            c24523BhA.A04 = z3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c120905mt.A02(c24523BhA, Long.valueOf(j));
            AbstractC22352AkD.A1X(arrayListA1R);
        }
        return AbstractC165607oQ.A0Y(new C120995n2(c4fk, null, null, null, null, c29xA0I, null, AnonymousClass657.A06(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z2), c120905mt, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false), c41681s6, c2h4A0V, c29xA0d);
    }
}
