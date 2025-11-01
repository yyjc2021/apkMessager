package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.TimeUnit;

/* renamed from: X.5YU */
/* loaded from: classes4.dex */
public final class C5YU {
    public final C273418w A00;
    public final C5YV A01;

    public C5YU(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = C273518x.A00(131160);
        this.A01 = (C5YV) C1C7.A02(null, fbUserSession, 100670);
    }

    public final boolean A00() {
        Long l;
        C5YV c5yv = this.A01;
        synchronized (c5yv) {
            l = c5yv.A00;
        }
        if (l == null) {
            return false;
        }
        long jLongValue = l.longValue();
        return jLongValue > 0 && TimeUnit.MILLISECONDS.toSeconds(C273418w.A00(this.A00)) > jLongValue;
    }
}
