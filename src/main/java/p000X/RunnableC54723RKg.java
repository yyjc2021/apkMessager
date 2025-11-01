package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.lang.ref.WeakReference;

/* renamed from: X.RKg */
/* loaded from: classes10.dex */
public final class RunnableC54723RKg implements Runnable {
    public static final String __redex_internal_original_name = "LiveStatusPoller$BackgroundScheduleNextPollRunnable";
    public FbUserSession A00;
    public C0NH A01;
    public WeakReference A02;

    @Override // java.lang.Runnable
    public void run() {
        C54036Qmh c54036Qmh = (C54036Qmh) this.A02.get();
        if (c54036Qmh != null) {
            C54036Qmh.A01(this.A00, c54036Qmh);
            return;
        }
        C0NH c0nh = this.A01;
        c0nh.Ck2();
        c0nh.DBI(C54036Qmh.A0f, "LiveStatusPoller was garbage collected without being stopped.");
    }
}
