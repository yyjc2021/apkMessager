package p000X;

import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public abstract class QOH {
    public static final Random A05 = new Random(SystemClock.currentThreadTimeMillis());
    public int A00;
    public FbUserSession A01;
    public Runnable A02;
    public List A03;
    public ScheduledFuture A04;

    public final void A00(int i) {
        ScheduledFuture scheduledFuture = this.A04;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.A04 = ((ScheduledExecutorService) C273418w.A0D(((P5A) this).A03)).schedule(this.A02, i, TimeUnit.SECONDS);
    }
}
