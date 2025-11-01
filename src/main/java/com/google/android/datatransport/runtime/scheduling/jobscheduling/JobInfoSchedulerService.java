package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import com.facebook.location.platform.api.Location;
import p000X.AbstractC10760Rg;
import p000X.AbstractC57718Sts;
import p000X.AnonymousClass001;
import p000X.C57206Sio;
import p000X.C59369Tn5;
import p000X.RunnableC59723TwJ;
import p000X.SU6;
import p000X.TKU;

/* loaded from: classes11.dex */
public class JobInfoSchedulerService extends JobService {
    @Override // android.app.job.JobService
    public boolean onStartJob(final JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString(Location.EXTRAS);
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        C59369Tn5.A01(getApplicationContext());
        if (string == null) {
            throw AnonymousClass001.A0R("Null backendName");
        }
        SU6 su6 = (SU6) TKU.A00.get(i);
        if (su6 == null) {
            throw AbstractC10760Rg.A03("Unknown Priority for value ", i);
        }
        byte[] bArrDecode = string2 != null ? Base64.decode(string2, 0) : null;
        C57206Sio c57206Sio = C59369Tn5.A00().A01;
        c57206Sio.A08.execute(new RunnableC59723TwJ(AbstractC57718Sts.A00(su6, string, bArrDecode), c57206Sio, new Runnable() { // from class: X.TvJ
            public static final String __redex_internal_original_name = "JobInfoSchedulerService$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                this.jobFinished(jobParameters, false);
            }
        }, i2));
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
