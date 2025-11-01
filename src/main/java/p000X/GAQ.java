package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class GAQ {
    public final Context A02 = C18N.A0D();
    public final C273418w A00 = C273318u.A00(98361);
    public final C273418w A01 = AbstractC93734aB.A0c();

    public final boolean A00(FbUserSession fbUserSession) {
        if (!C18N.A1X(C1CO.A0B(fbUserSession, 0), 36318741672573087L)) {
            return !(C273418w.A0D(this.A01) == C02P.A0X ? AnonymousClass001.A1U(((C45611zV) C273418w.A0D(this.A00)).A0D(this.A02, fbUserSession).get(1L, TimeUnit.SECONDS)) : ECI.A1b(((C45611zV) C273418w.A0D(this.A00)).A0D(this.A02, fbUserSession)));
        }
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        return C24750yX.areEqual(fbUserSessionImpl.A00, fbUserSessionImpl.A02);
    }
}
