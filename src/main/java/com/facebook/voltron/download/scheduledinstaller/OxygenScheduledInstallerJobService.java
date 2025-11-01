package com.facebook.voltron.download.scheduledinstaller;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.HandlerThread;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p000X.AbstractC07770Ce;
import p000X.AbstractC12100Xa;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C02A;
import p000X.C056102c;
import p000X.C056302e;
import p000X.C0DU;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C3MC;
import p000X.C675534o;
import p000X.OCQ;

/* loaded from: classes9.dex */
public final class OxygenScheduledInstallerJobService extends JobService {
    public static final C3MC A05 = new C3MC();
    public HandlerThread A00;
    public C056302e A01;
    public C675534o A02;
    public ExecutorService A03;
    public ExecutorService A04;

    public static final List A00(C056302e c056302e, OxygenScheduledInstallerJobService oxygenScheduledInstallerJobService) {
        Set setKeySet = c056302e.A00(AnonymousClass000.A00(168)).AYZ().keySet();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : setKeySet) {
            String str = (String) obj;
            if (!C02A.A03.A00().A06(str) && !C0DU.A01(oxygenScheduledInstallerJobService, str)) {
                arrayListA0t.add(obj);
            }
        }
        return AbstractC12100Xa.A0m(arrayListA0t);
    }

    @Override // android.app.Service
    public void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, -746841003);
        int iA04 = C0DX.A04(-494773045);
        super.onCreate();
        this.A04 = Executors.newSingleThreadExecutor();
        this.A03 = Executors.newSingleThreadExecutor();
        this.A01 = new C056102c(this).A00();
        C0DX.A0A(-1667323479, iA04);
        AbstractC07770Ce.A02(3097609, iA00);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        C24750yX.A0G(jobParameters, 0);
        ExecutorService executorService = this.A04;
        if (executorService == null) {
            C24750yX.A0O("executorService");
            throw C0RU.createAndThrow();
        }
        executorService.execute(new OCQ(jobParameters, this));
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        C056302e c056302e = this.A01;
        if (c056302e != null) {
            return !A00(c056302e, this).isEmpty();
        }
        C24750yX.A0O("lightSharedPreferencesFactory");
        throw C0RU.createAndThrow();
    }
}
