package p000X;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import android.util.SparseBooleanArray;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.3pH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C80883pH {
    public static C80883pH A01;
    public final SparseBooleanArray A00 = new SparseBooleanArray();

    public C80883pH(Context context) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler == null) {
            C18960nH.A0G("LollipopJobTracker", "jobScheduler was null");
            return;
        }
        List<JobInfo> allPendingJobs = jobScheduler.getAllPendingJobs();
        if (allPendingJobs != null) {
            Iterator<JobInfo> it = allPendingJobs.iterator();
            while (it.hasNext()) {
                this.A00.put(it.next().getId(), true);
            }
        }
    }

    public static synchronized C80883pH A00(Context context) {
        C80883pH c80883pH;
        c80883pH = A01;
        if (c80883pH == null) {
            c80883pH = new C80883pH(context.getApplicationContext());
            A01 = c80883pH;
        }
        return c80883pH;
    }
}
