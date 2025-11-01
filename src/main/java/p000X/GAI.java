package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class GAI {
    public long A00;
    public final C273418w A01 = AbstractC93734aB.A0d();
    public final C273418w A02 = ECG.A0H();

    public final void A00(FbUserSession fbUserSession) {
        C0M4 c0m4 = this.A02.A00;
        if (C18N.A1X(C1CO.A04(c0m4), 72341976707833928L)) {
            long jA00 = C273418w.A00(this.A01);
            if (jA00 - this.A00 > TimeUnit.MINUTES.toMillis(C18N.A0B(C1CO.A04(c0m4), 72623451684603271L))) {
                this.A00 = jA00;
                AbstractC33302FnI.A00(fbUserSession);
            }
        }
    }
}
