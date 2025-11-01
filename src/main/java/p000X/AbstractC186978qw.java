package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* renamed from: X.8qw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC186978qw {
    public static C56842ge A00(FbUserSession fbUserSession, C41681s6 c41681s6, C4Lg c4Lg, int i) {
        C56842ge c56842geA05 = C56832gd.A05(c41681s6);
        c56842geA05.A2T(fbUserSession);
        c56842geA05.A2V(new C56812gb(null, c4Lg.BMX()));
        c56842geA05.A2S(3);
        c56842geA05.A01.A05 = i;
        return c56842geA05;
    }

    public static C56812gb A01(List list) {
        return new C56812gb(list, null);
    }

    public static C56812gb A02(List list) {
        return new C56812gb(null, list);
    }

    public static void A03(C56842ge c56842ge, List list) {
        c56842ge.A2V(new C56812gb(null, list));
    }
}
