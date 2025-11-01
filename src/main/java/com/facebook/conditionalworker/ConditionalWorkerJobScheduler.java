package com.facebook.conditionalworker;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.facebook.common.build.BuildConstants;
import com.facebook.inject.FbInjector;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C072409y;
import p000X.C0M4;
import p000X.C104894vt;
import p000X.C105964yV;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1P4;
import p000X.C271818c;
import p000X.C27801Bb;
import p000X.C80853p2;
import p000X.InterfaceC88924Cq;

/* loaded from: classes4.dex */
public final class ConditionalWorkerJobScheduler {
    public static PendingIntent A06;
    public Context A00;
    public final Context A01;
    public final C0M4 A02;
    public final C0M4 A03 = new C271818c(49208);
    public final C0M4 A04 = new C271818c(65727);
    public final C0M4 A05;

    public ConditionalWorkerJobScheduler() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A00 = contextA00;
        this.A02 = new C27801Bb(contextA00, 131197);
        this.A05 = new C271818c(66302);
        this.A01 = (FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02).getApplicationContext();
    }

    public static synchronized PendingIntent A00(Context context, boolean z) {
        PendingIntent pendingIntentA02;
        pendingIntentA02 = A06;
        if (pendingIntentA02 == null) {
            Intent intentA0E = C18N.A0E(context, ConditionalWorkerServiceReceiver.class);
            intentA0E.putExtra("service_start_reason", "alarm_manager");
            intentA0E.setAction(C104894vt.A00("FOR_CONDITIONAL_WORKER_SERVICE"));
            int i = Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION;
            if (z) {
                i = 134217728;
            }
            C072409y c072409y = new C072409y();
            c072409y.A08();
            c072409y.A0D(intentA0E, context.getClassLoader());
            pendingIntentA02 = c072409y.A02(context, 0, i);
            A06 = pendingIntentA02;
        }
        return pendingIntentA02;
    }

    public void A01() {
        int i;
        C0M4 c0m4 = this.A03;
        c0m4.get();
        TimeUnit timeUnit = TimeUnit.MINUTES;
        long millis = timeUnit.toMillis(180L);
        c0m4.get();
        long jMax = Math.max(millis, timeUnit.toMillis(180L));
        long millis2 = timeUnit.toMillis(((MobileConfigUnsafeContext) ((InterfaceC88924Cq) ((C105964yV) c0m4.get()).A00.get())).AxI(36591841464942776L));
        long jMin = Math.min(jMax, millis2);
        C1P4 c1p4 = (C1P4) this.A05.get();
        if (c1p4 == null) {
            AlarmManager alarmManager = (AlarmManager) this.A02.get();
            long jElapsedRealtime = SystemClock.elapsedRealtime() + jMin;
            c0m4.get();
            alarmManager.setInexactRepeating(3, jElapsedRealtime, timeUnit.toMillis(180L), A00(this.A01, true));
            return;
        }
        long j = -1;
        long j2 = -1;
        long millis3 = timeUnit.toMillis(((MobileConfigUnsafeContext) ((InterfaceC88924Cq) ((C105964yV) c0m4.get()).A00.get())).AxI(36591841464680630L));
        if (millis > millis2) {
            C18N.A0I(this.A04).DBI("CWJobScheduler-HardMax", AbstractC10760Rg.A0W("Suggested latency is ", millis));
            j2 = millis2 + millis3;
            i = 0;
        } else {
            j = jMin + millis3;
            i = 1;
        }
        C80853p2 c80853p2 = new C80853p2();
        c80853p2.A00.putInt("__VERSION_CODE", BuildConstants.A01());
        if (j > 0 && j2 > 0) {
            throw AnonymousClass001.A0L("setSoftMaximumLatencyMs(long) and setHardMaximumLatencyMs(long) were both called. You must use one or the other");
        }
        if (jMin >= 0) {
            if (j < 0 && j2 < 0) {
                throw AnonymousClass001.A0L("You must call setSoftMaximumLatencyMs(long) or setHardMaximumLatencyMs(long)");
            }
            if (j >= 0 && j <= jMin) {
                throw AnonymousClass001.A0L("setSoftMaximumLatencyMs(long) <= setMinimumLatencyMs(long)");
            }
            if (j2 >= 0 && j2 <= jMin) {
                throw AnonymousClass001.A0L("setHardMaximumLatencyMs(long) <= setMinimumLatencyMs(long)");
            }
        }
        if (j >= 0 && jMin < 0) {
            throw AnonymousClass001.A0L("setSoftMaximumLatencyMs(long) <= setMinimumLatencyMs(long)");
        }
        if (j2 >= 0 && jMin < 0) {
            throw AnonymousClass001.A0L("setHardMaximumLatencyMs(long) <= setMinimumLatencyMs(long)");
        }
        if (jMin == 0 && j2 == 0) {
            C18960nH.A0G("JS-ScheduleIncorrect", "JobScheduler cannot be scheduled with an interval (0,0)");
        }
        C1P4.A01(c1p4, c80853p2, R.id.jobscheduler_conditionalworker, i, j2, jMin, false);
    }
}
