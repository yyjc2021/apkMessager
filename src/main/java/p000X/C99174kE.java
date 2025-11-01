package p000X;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Messenger;
import android.os.PowerManager;
import android.os.SystemClock;
import com.facebook.analytics2.logger.legacy.uploader.HighPriUploadRetryReceiver;
import com.facebook.media.attachment.Kaleidoscope;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.4kE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C99174kE {
    public static C99174kE A02;
    public static final long A03 = TimeUnit.SECONDS.toMillis(90);
    public PowerManager A00;
    public AlarmManager A01;

    private synchronized AlarmManager A00(Context context) {
        AlarmManager alarmManager;
        alarmManager = this.A01;
        if (alarmManager == null) {
            alarmManager = (AlarmManager) context.getSystemService("alarm");
            this.A01 = alarmManager;
        }
        return alarmManager;
    }

    public static C99174kE A01() {
        C99174kE c99174kE;
        synchronized (C99174kE.class) {
            c99174kE = A02;
            if (c99174kE == null) {
                c99174kE = new C99174kE();
                A02 = c99174kE;
            }
        }
        return c99174kE;
    }

    public void A02(Context context, Bundle bundle, AnonymousClass405 anonymousClass405, C99184kF c99184kF, String str, int i) {
        PowerManager powerManager;
        if (c99184kF != null && (c99184kF.A01 < 0 || c99184kF.A00 < 0)) {
            throw AnonymousClass001.A0P("fallback delay ms must be >= 0");
        }
        ComponentName componentName = ((C99074k0) AbstractC99064jz.A00(context)).A00;
        synchronized (C99174kE.class) {
            powerManager = this.A00;
            if (powerManager == null) {
                powerManager = (PowerManager) context.getApplicationContext().getSystemService("power");
                this.A00 = powerManager;
            }
        }
        String strA0x = AbstractC10760Rg.A0x("JobSchedulerHack-", componentName.getShortClassName(), "-client-", String.valueOf(i));
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, strA0x);
        C0HQ.A02(wakeLockNewWakeLock, strA0x);
        C0HT.A02(wakeLockNewWakeLock);
        MOJ moj = new MOJ();
        moj.A00 = wakeLockNewWakeLock;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        LIB lib = new LIB(moj);
        Messenger messenger = new Messenger(lib);
        C99194kG.A01().add(lib);
        Intent intentPutExtras = new Intent().setComponent(componentName).setAction(str).putExtras(new C99194kG(context, bundle, messenger, anonymousClass405, c99184kF, str, i).A02());
        long j = A03;
        wakeLockNewWakeLock.acquire(j);
        C0HQ.A01(wakeLockNewWakeLock, j);
        try {
            C18O.A0M().A0E(context, intentPutExtras);
        } catch (IllegalStateException unused) {
            A03(context, anonymousClass405, str, i, 0L, true);
        }
    }

    public void A03(Context context, AnonymousClass405 anonymousClass405, String str, int i, long j, boolean z) {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        try {
            PendingIntent service = PendingIntent.getService(context, 1, new Intent().setComponent(z ? new ComponentName(context, (Class<?>) HighPriUploadRetryReceiver.class) : ((C99074k0) AbstractC99064jz.A00(context)).A00).setAction("com.facebook.analytics2.logger.UPLOAD_NOW").putExtras(new C99194kG(context, null, null, anonymousClass405, new C99184kF(timeUnit.toMillis(15L), timeUnit.toMillis(30L), str), str, i).A02()), Build.VERSION.SDK_INT >= 30 ? 201326592 : 134217728);
            try {
                if (C0NY.A00(A00(context), context)) {
                    A00(context).setExactAndAllowWhileIdle(2, SystemClock.elapsedRealtime() + j, service);
                } else {
                    A00(context).set(2, SystemClock.elapsedRealtime() + j, service);
                }
            } catch (NullPointerException e) {
                C18960nH.A0I("JobSchedulerHack", "Unexpected NPE when scheduling alarm. This is most likely an OS bug.", e);
            }
        } catch (SecurityException e2) {
            C18960nH.A0O("JobSchedulerHack", "Exception while calling PendingIntent.getService: %s", e2.getMessage());
        }
    }

    public void A04(Context context, boolean z) {
        Intent action = new Intent().setComponent(z ? new ComponentName(context, (Class<?>) HighPriUploadRetryReceiver.class) : ((C99074k0) AbstractC99064jz.A00(context)).A00).setAction("com.facebook.analytics2.logger.UPLOAD_NOW");
        int i = Build.VERSION.SDK_INT;
        int i2 = Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION;
        if (i >= 30) {
            i2 = 603979776;
        }
        PendingIntent service = PendingIntent.getService(context, 1, action, i2);
        if (service != null) {
            A00(context).cancel(service);
        }
    }
}
