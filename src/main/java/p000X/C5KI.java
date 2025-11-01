package p000X;

import android.app.job.JobScheduler;

/* renamed from: X.5KI, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5KI {
    public static final JobScheduler A00(JobScheduler jobScheduler) {
        C24750yX.A0G(jobScheduler, 0);
        JobScheduler jobSchedulerForNamespace = jobScheduler.forNamespace("androidx.work.systemjobscheduler");
        C24750yX.A0C(jobSchedulerForNamespace);
        return jobSchedulerForNamespace;
    }
}
