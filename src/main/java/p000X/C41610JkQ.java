package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.TimeUnit;

/* renamed from: X.JkQ */
/* loaded from: classes8.dex */
public final class C41610JkQ {
    public C4JT A00;
    public AnonymousClass473 A01;
    public C0K4 A02;

    public static final long A00(C41610JkQ c41610JkQ, String str) {
        AnonymousClass473 anonymousClass473 = c41610JkQ.A01;
        C24750yX.A0G(anonymousClass473, 0);
        for (C2ON c2on : C2ON.values()) {
            if (C24750yX.areEqual(c2on.name(), str)) {
                long millis = TimeUnit.SECONDS.toMillis(AbstractC26247CaI.A00(c2on, (FbUserSession) anonymousClass473));
                if (Long.valueOf(millis) != null) {
                    return millis;
                }
                return 300000L;
            }
        }
        return 300000L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final C41908JrX A01(L28 l28) {
        HT4 ht4 = (HT4) l28;
        return new C41908JrX(ht4.A0t(-439748141), ht4.A0t(-77796550), AbstractC22353AkE.A1Y(ht4), ht4.getBooleanValue(1547858418), ht4.A0t(-1426770499), null);
    }
}
