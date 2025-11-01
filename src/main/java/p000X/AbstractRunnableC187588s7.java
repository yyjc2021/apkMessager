package p000X;

import android.os.PowerManager;
import com.facebook.orca.notify.MessagesNotificationManager;
import java.util.concurrent.ExecutorService;

/* renamed from: X.8s7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractRunnableC187588s7 implements Runnable {
    public static final String __redex_internal_original_name = "NotificationWakefulExecutable";
    public final PowerManager.WakeLock A00;
    public final ExecutorService A01;

    public AbstractRunnableC187588s7(C0M4 c0m4, String str, ExecutorService executorService) {
        StringBuilder sb = new StringBuilder("orca_notification");
        AbstractC93764aE.A17("_", str, sb);
        PowerManager powerManager = (PowerManager) c0m4.get();
        String string = sb.toString();
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, string);
        C0HQ.A02(wakeLockNewWakeLock, string);
        this.A00 = wakeLockNewWakeLock;
        C0HT.A02(wakeLockNewWakeLock);
        this.A01 = executorService;
    }

    public void A00() {
        C183538kO c183538kO = (C183538kO) this;
        ((MessagesNotificationManager) c183538kO.A01.A03.get()).A0B(c183538kO.A02);
    }

    public void A01() {
        PowerManager.WakeLock wakeLock = this.A00;
        wakeLock.acquire(60000L);
        C0HQ.A01(wakeLock, 60000L);
        this.A01.execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            A00();
        } finally {
            C0HT.A01(this.A00);
        }
    }
}
