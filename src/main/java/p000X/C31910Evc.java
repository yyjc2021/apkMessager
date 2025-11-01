package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Evc */
/* loaded from: classes7.dex */
public final class C31910Evc extends C1H4 {
    public MutableLiveData A00;
    public FbUserSession A01;
    public E7F A02;
    public MigColorScheme A03;
    public Function0 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        List list = (List) AbstractC41083Jbs.A00(this.A00, c479229a);
        if (list == null) {
            list = C17700kr.A00;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C32919Feo c32919Feo = (C32919Feo) AbstractC165607oQ.A13(c41681s6.A0C, 98838);
        FbUserSession fbUserSession = this.A01;
        GRX grx = (GRX) AbstractC29061Hl.A06(fbUserSession, 99908);
        synchronized (grx) {
            AnonymousClass033 anonymousClass033 = grx.A03;
            anonymousClass033.A08();
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                C31737Erc c31737Erc = (C31737Erc) obj;
                long j = c31737Erc.A05;
                long j2 = c31737Erc.A04;
                boolean z = c31737Erc.A0C;
                long j3 = c31737Erc.A06;
                C31730ErV c31730ErV = new C31730ErV();
                c31730ErV.A00 = i;
                c31730ErV.A02 = j2;
                c31730ErV.A03 = j;
                c31730ErV.A04 = z;
                c31730ErV.A01 = j3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                anonymousClass033.A0D(j, c31730ErV);
                i = i2;
            }
        }
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A03;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, new C61692qy(C0RG.A00, new C480229l(migColorScheme.BHB()), 2));
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        c2h4A00.A00(new C25126Bqt(null, migColorScheme, EnumC93924aW.A02, EnumC34121dP.A02, GwU.A00(this, 2), null, AbstractC480029j.A08(c2h4A00, 2132020047), null, 0, true, true, false, true));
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
            C31737Erc c31737Erc2 = (C31737Erc) obj2;
            c120905mt.A02(c32919Feo.A00(fbUserSession, c41681s62, this.A02, c31737Erc2, migColorScheme, new C29972E3n(34, c31737Erc2, grx, this), i3), Long.valueOf(c31737Erc2.A05));
            arrayListA1R.add(C0Es.A00);
            i3 = i4;
        }
        return AbstractC165607oQ.A0Y(new C120995n2(c4fk, null, null, null, null, c29xA0I, null, AnonymousClass657.A06(c41681s62, c77983jn, C2H6.A00(AbstractC480329m.A01(c2h4A00), jDoubleToRawLongBits), z2), c120905mt, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false), c41681s6, c2h4A00, c29xA0d);
    }
}
