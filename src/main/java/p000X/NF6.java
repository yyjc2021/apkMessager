package p000X;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.facebook.bugreporter.core.scheduler.AlarmsBroadcastReceiver;
import com.facebook.common.build.BuildConstants;
import com.facebook.orca.R;
import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public final class NF6 {
    public static final String A04 = NF6.class.getName();
    public static final long A03 = TimeUnit.MINUTES.toMillis(15);
    public final Context A00 = C18N.A0D();
    public final C273418w A02 = C273518x.A00(66302);
    public final C273418w A01 = C273518x.A00(66244);

    public final void A00(long j, long j2) {
        C24750yX.A0G(C1BN.A03(), 0);
        C0M4 c0m4 = this.A02.A00;
        C1P4 c1p4 = (C1P4) c0m4.get();
        if (c1p4 != null) {
            c1p4.A02(R.id.jobscheduler_bugreporterretry);
        }
        Context context = this.A00;
        Intent intentA0E = C18N.A0E(context, AlarmsBroadcastReceiver.class);
        intentA0E.setAction("com.facebook.bugreporter.core.scheduler.AlarmsBroadcastReceiver.RETRY_UPLOAD");
        PendingIntent pendingIntentA02 = ECI.A0d(context, intentA0E).A02(context, 0, 0);
        C0M4 c0m42 = this.A01.A00;
        ((C104884vo) c0m42.get()).A01(pendingIntentA02);
        if (c0m4.get() == null) {
            Intent intentA0E2 = C18N.A0E(context, AlarmsBroadcastReceiver.class);
            intentA0E2.setAction("com.facebook.bugreporter.core.scheduler.AlarmsBroadcastReceiver.RETRY_UPLOAD");
            ((C104884vo) c0m42.get()).A00(3, SystemClock.elapsedRealtime() + (60000 * j), ECI.A0d(context, intentA0E2).A02(context, 0, 0));
            return;
        }
        long millis = TimeUnit.MINUTES.toMillis(j);
        long j3 = -1;
        long j4 = -1;
        if (j2 == -1) {
            j3 = millis + A03;
        } else {
            j4 = millis + j2;
        }
        try {
            C1P4 c1p42 = (C1P4) c0m4.get();
            if (c1p42 != null) {
                C80853p2 c80853p2 = new C80853p2();
                c80853p2.A00.putInt("__VERSION_CODE", BuildConstants.A01());
                if (j3 > 0 && j4 > 0) {
                    throw AnonymousClass001.A0L(AbstractC93724aA.A00(1581));
                }
                String strA00 = AbstractC93724aA.A00(461);
                if (millis >= 0) {
                    if (j3 < 0 && j4 < 0) {
                        throw AnonymousClass001.A0L(AbstractC93724aA.A00(283));
                    }
                    if (j3 >= 0 && j3 <= millis) {
                        throw AnonymousClass001.A0L(strA00);
                    }
                    if (j4 >= 0 && j4 <= millis) {
                        throw AnonymousClass001.A0L("setHardMaximumLatencyMs(long) <= setMinimumLatencyMs(long)");
                    }
                }
                if (j3 >= 0 && millis < 0) {
                    throw AnonymousClass001.A0L(strA00);
                }
                if (j4 >= 0 && millis < 0) {
                    throw AnonymousClass001.A0L("setHardMaximumLatencyMs(long) <= setMinimumLatencyMs(long)");
                }
                if (millis == 0 && j4 == 0) {
                    C18960nH.A0G(AbstractC93724aA.A00(747), AbstractC93724aA.A00(749));
                }
                C1P4.A01(c1p42, c80853p2, R.id.jobscheduler_bugreporterretry, 1, j4, millis, true);
            }
        } catch (IllegalArgumentException e) {
            AbstractC47125Mcl.A00(new ComponentName(context, A04), context, e);
        }
    }
}
