package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class G6G {
    public final C58G A00(FbUserSession fbUserSession, C41681s6 c41681s6, HMX hmx, C31734ErZ c31734ErZ, MigColorScheme migColorScheme, Function1 function1, int i) {
        C18O.A1M(fbUserSession, 0, hmx);
        C58H c58hA05 = C58G.A05(c41681s6);
        C29X c29xA0Y = null;
        if (function1 != null) {
            C29Y c29y = C29X.A02;
            c29xA0Y = AbstractC165627oS.A0Y(null, C0RG.A00, function1);
        }
        AbstractC49322Fi.A00(c58hA05, c29xA0Y);
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A00 = c31734ErZ.A01;
        c1083656wA0c.A03 = AbstractC157497a8.A01(C0C4.A04(c31734ErZ.A05), AbstractC53282Ze.A06, EnumC53302Zg.ROUND_RECT, migColorScheme, c41681s6.A0P(2132034688), 0);
        c1083656wA0c.A08(c31734ErZ.A04);
        c1083656wA0c.A05(migColorScheme);
        c1083656wA0c.A04 = new C35578Guf(i, 0, hmx, c31734ErZ);
        int i2 = (int) c31734ErZ.A02;
        c1083656wA0c.A07(AbstractC10760Rg.A0k(AbstractC165617oR.A0u(c41681s6, C0RB.A00(AbstractC22358AkJ.A0E(c41681s6), Integer.valueOf(i2), null, false, true, false), i2 == 1 ? 2132024446 : 2132024445), " \u2022 ", c31734ErZ.A03));
        AbstractC22354AkF.A1Q(c58hA05, c1083656wA0c);
        return c58hA05.A2N();
    }
}
