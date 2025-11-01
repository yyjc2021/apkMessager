package p000X;

import android.os.PowerManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import java.util.concurrent.ExecutorService;

/* renamed from: X.9wO */
/* loaded from: classes5.dex */
public final class C208929wO {
    public final PowerManager A00;
    public final ExecutorService A01;

    public C208929wO() {
        Object systemService = FbInjector.A00().getSystemService((Class<Object>) PowerManager.class);
        C24750yX.A0F(systemService);
        this.A00 = (PowerManager) systemService;
        this.A01 = (ExecutorService) C272118f.A01(66322);
    }

    public final void A00(FbUserSession fbUserSession, Runnable runnable) {
        C24750yX.A0G(fbUserSession, 0);
        PowerManager.WakeLock wakeLockNewWakeLock = this.A00.newWakeLock(1, "push:PushWakefulExecutor");
        C0HQ.A02(wakeLockNewWakeLock, "push:PushWakefulExecutor");
        C0HT.A02(wakeLockNewWakeLock);
        wakeLockNewWakeLock.acquire(60000L);
        C0HQ.A01(wakeLockNewWakeLock, 60000L);
        try {
            C1CO.A08();
            this.A01.execute(new RunnableC21580ASe(wakeLockNewWakeLock, runnable));
        } catch (Exception e) {
            C0HT.A01(wakeLockNewWakeLock);
            C1WI.A00().A00(e.toString());
        }
    }
}
