package com.facebook.papaya.client.platform;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.os.PersistableBundle;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.Map;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC56224RyX;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.SfY;
import p000X.TKR;

/* loaded from: classes11.dex */
public final class PlatformRichJobSchedulingGuard {
    public JobScheduler A00;
    public ComponentName A01;
    public int A02 = 0;
    public final Map A03 = AbstractC50863Ofy.A15();

    public synchronized void A00() {
        this.A02++;
    }

    public synchronized void A01() {
        ComponentName componentName;
        int i = this.A02;
        Preconditions.checkState(C18O.A1T(i));
        int i2 = i - 1;
        this.A02 = i2;
        if (i2 == 0) {
            JobScheduler jobScheduler = this.A00;
            if (jobScheduler != null) {
                HashMap mapA0w = AnonymousClass001.A0w();
                for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
                    AbstractC56224RyX.A1K(jobInfo, mapA0w, jobInfo.getId());
                }
                int i3 = 771751936;
                do {
                    Map map = this.A03;
                    if (map.containsKey(Integer.valueOf(i3))) {
                        SfY sfY = (SfY) AbstractC93744aC.A0h(map, i3);
                        if (this.A00 != null && (componentName = this.A01) != null) {
                            int i4 = sfY.A01.A00;
                            JobInfo.Builder builder = new JobInfo.Builder(i4, componentName);
                            PersistableBundle persistableBundle = new PersistableBundle();
                            long j = sfY.A00;
                            long jMax = Math.max(TKR.A00, j);
                            boolean zA1P = AnonymousClass001.A1P(2, sfY.A01.A00 & 2);
                            builder.setRequiresCharging(zA1P);
                            boolean zA1P2 = AnonymousClass001.A1P(4, sfY.A01.A00 & 4);
                            if (zA1P2) {
                                builder.setRequiredNetworkType(2);
                            } else {
                                builder.setRequiredNetworkType(1);
                            }
                            boolean z = true;
                            if (1 == (sfY.A01.A00 & 1)) {
                                builder.setRequiresDeviceIdle(true);
                            } else {
                                z = false;
                            }
                            builder.setExtras(persistableBundle);
                            builder.setMinimumLatency(jMax);
                            try {
                                this.A00.schedule(builder.build());
                                PlatformLog.A02(TKR.class, String.format("Scheduled execution with job scheduler, id=0x%08X, idle=%s, WiFi=%s, external power=%s, delay=%d", Integer.valueOf(i4), z ? "y" : "n", zA1P2 ? "y" : "n", zA1P ? "y" : "n", Long.valueOf(j)), new Object[0]);
                            } catch (Exception e) {
                                PlatformLog.A01(TKR.class, e.toString(), new Object[0]);
                            }
                        }
                        i3++;
                    } else {
                        if (this.A00 != null) {
                            Integer numValueOf = Integer.valueOf(i3);
                            if (mapA0w.containsKey(numValueOf)) {
                                try {
                                    this.A00.cancel(i3);
                                    PlatformLog.A02(TKR.class, String.format("Cancelled execution with job scheduler, id=0x%08X", numValueOf), new Object[0]);
                                } catch (Exception e2) {
                                    PlatformLog.A01(TKR.class, e2.toString(), new Object[0]);
                                }
                            }
                        }
                        i3++;
                    }
                } while (i3 < 771752191);
            }
            this.A00 = null;
            this.A01 = null;
        }
    }
}
