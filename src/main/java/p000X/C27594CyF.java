package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* renamed from: X.CyF */
/* loaded from: classes6.dex */
public final class C27594CyF {
    public Future A00;
    public final C273418w A01 = AbstractC93734aB.A0d();
    public final C273418w A02 = C273518x.A00(83206);
    public final C273418w A03 = C273518x.A00(16426);

    public final synchronized void A00() {
        Future future = this.A00;
        if (future != null) {
            future.cancel(true);
        }
        this.A00 = null;
    }

    public final synchronized void A01(FbUserSession fbUserSession, long j) {
        C24750yX.A0G(fbUserSession, 0);
        A00();
        this.A00 = AbstractC93754aD.A0z(this.A03).schedule(new RunnableC28752DgD(fbUserSession, this), j - C273418w.A00(this.A01), TimeUnit.MILLISECONDS);
    }
}
