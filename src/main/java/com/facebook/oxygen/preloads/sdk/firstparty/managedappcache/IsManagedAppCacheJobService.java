package com.facebook.oxygen.preloads.sdk.firstparty.managedappcache;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Handler;
import android.os.HandlerThread;
import p000X.AbstractC07770Ce;
import p000X.AbstractC11190Tg;
import p000X.C0DX;
import p000X.C18N;
import p000X.NRQ;

/* loaded from: classes9.dex */
public class IsManagedAppCacheJobService extends JobService {
    public static HandlerThread A02;
    public Handler A00;
    public volatile boolean A01;

    @Override // android.app.Service
    public void onCreate() {
        HandlerThread handlerThread;
        int iA00 = AbstractC07770Ce.A00(this, 1923869393);
        int iA04 = C0DX.A04(2020117912);
        synchronized (IsManagedAppCacheJobService.class) {
            if (A02 == null) {
                HandlerThread handlerThread2 = new HandlerThread("th-IsManagedAppCacheJobSvc");
                AbstractC11190Tg.A00(handlerThread2);
                A02 = handlerThread2;
                handlerThread2.start();
            }
            handlerThread = A02;
        }
        this.A00 = new Handler(handlerThread.getLooper(), new NRQ(this, 0));
        C0DX.A0A(2016291307, iA04);
        AbstractC07770Ce.A02(-1268939796, iA00);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        this.A01 = false;
        C18N.A1C(this.A00, jobParameters, 1);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        this.A01 = true;
        return true;
    }
}
