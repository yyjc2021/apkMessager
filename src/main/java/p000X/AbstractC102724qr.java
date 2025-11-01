package p000X;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import androidx.room.util.DBUtil__DBUtil_androidKt;
import androidx.work.impl.WorkDatabase;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.4qr */
/* loaded from: classes4.dex */
public abstract class AbstractC102724qr {
    public static final String A00;

    static {
        String strA00 = C101804pE.A00("SystemJobScheduler");
        C24750yX.A0C(strA00);
        A00 = strA00;
    }

    public static final JobScheduler A00(Context context) {
        C24750yX.A0G(context, 0);
        Object systemService = context.getSystemService("jobscheduler");
        if (systemService == null) {
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
            throw C0RU.createAndThrow();
        }
        JobScheduler jobScheduler = (JobScheduler) systemService;
        return Build.VERSION.SDK_INT >= 34 ? C5KI.A00(jobScheduler) : jobScheduler;
    }

    public static final String A01(Context context, WorkDatabase workDatabase) {
        List<JobInfo> allPendingJobs;
        int size;
        int i = Build.VERSION.SDK_INT;
        int i2 = i >= 31 ? MapboxConstants.ANIMATION_DURATION_SHORT : 100;
        int size2 = ((List) DBUtil__DBUtil_androidKt.A02(((C102894rF) workDatabase.A0M()).A02, new C56248Ryx(1), true, false)).size();
        String strA0D = "<faulty JobScheduler failed to getPendingJobs>";
        JobScheduler jobSchedulerA00 = A00(context);
        if (i >= 34) {
            C24750yX.A0G(jobSchedulerA00, 0);
            try {
                allPendingJobs = jobSchedulerA00.getAllPendingJobs();
                C24750yX.A0C(allPendingJobs);
            } catch (Throwable th) {
                String str = A00;
                C101804pE.A01();
                Log.e(str, "getAllPendingJobs() is not reliable on this device.", th);
                allPendingJobs = null;
            }
            if (allPendingJobs != null) {
                ArrayList arrayListA00 = C102714qq.A00(jobSchedulerA00, context);
                int size3 = arrayListA00 != null ? allPendingJobs.size() - arrayListA00.size() : 0;
                String strA0D2 = null;
                String strA0D3 = size3 == 0 ? null : AbstractC10760Rg.A0D(size3, " of which are not owned by WorkManager");
                Object systemService = context.getSystemService("jobscheduler");
                C24750yX.A0K(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
                ArrayList arrayListA002 = C102714qq.A00((JobScheduler) systemService, context);
                if (arrayListA002 != null && (size = arrayListA002.size()) != 0) {
                    strA0D2 = AbstractC10760Rg.A0D(size, " from WorkManager in the default namespace");
                }
                strA0D = C18O.A0j(",\n", AbstractC93734aB.A1E(new String[]{AbstractC10760Rg.A0D(allPendingJobs.size(), " jobs in \"androidx.work.systemjobscheduler\" namespace"), strA0D3, strA0D2}), null);
            }
        } else {
            ArrayList arrayListA003 = C102714qq.A00(jobSchedulerA00, context);
            if (arrayListA003 != null) {
                strA0D = AbstractC10760Rg.A0D(arrayListA003.size(), " jobs from WorkManager");
            }
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("JobScheduler ");
        sbA0k.append(i2);
        sbA0k.append(" job limit exceeded.\nIn JobScheduler there are ");
        sbA0k.append(strA0D);
        sbA0k.append(".\nThere are ");
        sbA0k.append(size2);
        sbA0k.append(" jobs tracked by WorkManager's database;\nthe Configuration limit is ");
        sbA0k.append(20);
        return AnonymousClass001.A0g(sbA0k, '.');
    }
}
