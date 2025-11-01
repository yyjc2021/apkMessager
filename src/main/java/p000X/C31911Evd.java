package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Evd */
/* loaded from: classes7.dex */
public final class C31911Evd extends C1H4 {
    public MutableLiveData A00;
    public FbUserSession A01;
    public HMX A02;
    public MigColorScheme A03;
    public Function0 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        List list = (List) AbstractC41083Jbs.A00(this.A00, c479229a);
        if (list == null) {
            list = C17700kr.A00;
        }
        G6G g6g = (G6G) AbstractC272018e.A05(98839);
        FbUserSession fbUserSession = this.A01;
        GRX grx = (GRX) AbstractC29061Hl.A06(fbUserSession, 99908);
        synchronized (grx) {
            AnonymousClass033 anonymousClass033 = grx.A01;
            anonymousClass033.A08();
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                C31734ErZ c31734ErZ = (C31734ErZ) obj;
                long j = c31734ErZ.A00;
                long j2 = c31734ErZ.A02;
                boolean z = c31734ErZ.A06;
                C31729ErU c31729ErU = new C31729ErU();
                c31729ErU.A00 = i;
                c31729ErU.A01 = j;
                c31729ErU.A02 = j2;
                c31729ErU.A03 = z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                anonymousClass033.A0D(j, c31729ErU);
                i = i2;
            }
        }
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A03;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(migColorScheme));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        c2h4A00.A00(new C25126Bqt(null, migColorScheme, EnumC93924aW.A02, EnumC34121dP.A02, GwU.A00(this, 3), null, AbstractC480029j.A08(c2h4A00, 2132031476), null, 0, true, true, false, true));
        C29X c29xA0I = AbstractC22361AkM.A0I(null);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(0.0d);
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s62 = c2h4A00.A00;
        AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z2 = anonymousClass050.A0Y;
        C120905mt c120905mt = new C120905mt();
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        int i3 = 0;
        for (Object obj2 : list) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C31734ErZ c31734ErZ2 = (C31734ErZ) obj2;
            c120905mt.A02(g6g.A00(fbUserSession, c41681s62, this.A02, c31734ErZ2, migColorScheme, new C29972E3n(35, c31734ErZ2, grx, this), i3), Long.valueOf(c31734ErZ2.A00));
            arrayListA1R.add(C0Es.A00);
            i3 = i4;
        }
        return AbstractC165607oQ.A0Y(new C120995n2(c4fk, null, null, null, null, c29xA0I, null, AnonymousClass657.A06(c41681s62, c77983jn, C2H6.A00(AbstractC480329m.A01(c2h4A00), jDoubleToRawLongBits), z2), c120905mt, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false), c41681s6, c2h4A00, c29xA0d);
    }
}
