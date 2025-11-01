package p000X;

import android.content.Context;
import android.util.Log;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.412, reason: invalid class name */
/* loaded from: classes3.dex */
public final class AnonymousClass412 {
    public static AnonymousClass412 A04;
    public final Context A02;
    public final ScheduledExecutorService A03;
    public AnonymousClass413 A01 = new AnonymousClass413(this);
    public int A00 = 1;

    public AnonymousClass412(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.A03 = scheduledExecutorService;
        this.A02 = context.getApplicationContext();
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.412) */
    public static final synchronized AnonymousClass416 A00(AnonymousClass412 anonymousClass412, C4NE c4ne) {
        AnonymousClass416 anonymousClass416;
        synchronized (anonymousClass412) {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                String.valueOf(String.valueOf(c4ne));
            }
            if (!anonymousClass412.A01.A02(c4ne)) {
                AnonymousClass413 anonymousClass413 = new AnonymousClass413(anonymousClass412);
                anonymousClass412.A01 = anonymousClass413;
                anonymousClass413.A02(c4ne);
            }
            anonymousClass416 = c4ne.A03.A00;
        }
        return anonymousClass416;
    }

    public static synchronized AnonymousClass412 A01(Context context) {
        AnonymousClass412 anonymousClass412;
        anonymousClass412 = A04;
        if (anonymousClass412 == null) {
            anonymousClass412 = new AnonymousClass412(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new AnonymousClass410("MessengerIpcClient"))));
            A04 = anonymousClass412;
        }
        return anonymousClass412;
    }
}
