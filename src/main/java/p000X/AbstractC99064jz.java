package p000X;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.PersistableBundle;
import com.facebook.common.build.BuildConstants;
import java.util.List;

/* renamed from: X.4jz */
/* loaded from: classes4.dex */
public abstract class AbstractC99064jz {
    public static AbstractC99064jz A00;

    public static synchronized AbstractC99064jz A00(Context context) {
        AbstractC99064jz c99074k0;
        c99074k0 = A00;
        if (c99074k0 == null) {
            c99074k0 = new C99074k0(context);
            A00 = c99074k0;
        }
        return c99074k0;
    }

    public long A01(int i) {
        C99074k0 c99074k0 = (C99074k0) this;
        JobScheduler jobScheduler = c99074k0.A01;
        if (jobScheduler != null) {
            try {
                List<JobInfo> allPendingJobs = jobScheduler.getAllPendingJobs();
                if (allPendingJobs != null) {
                    for (JobInfo jobInfo : allPendingJobs) {
                        if (jobInfo.getId() == i) {
                            String className = jobInfo.getService().getClassName();
                            String className2 = c99074k0.A00.getClassName();
                            if (className.equals(className2)) {
                                return jobInfo.getMinLatencyMillis();
                            }
                            C18960nH.A0O("LollipopUploadScheduler", "Job scheduled with wrong component. Expected %s, but got %s Cancelling.", className2, className);
                            jobScheduler.cancel(i);
                            return Long.MAX_VALUE;
                        }
                    }
                }
            } catch (NullPointerException e) {
                C18960nH.A0S("LollipopUploadScheduler", e, "Scheduler binder is null. Skipping scheduling.");
                return Long.MAX_VALUE;
            }
        }
        return Long.MAX_VALUE;
    }

    public void A02(AnonymousClass405 anonymousClass405, String str, int i, long j, long j2) {
        ComponentName componentName;
        C99074k0 c99074k0 = (C99074k0) this;
        JobScheduler jobScheduler = c99074k0.A01;
        if (jobScheduler == null || (componentName = c99074k0.A00) == null) {
            return;
        }
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("action", str);
        persistableBundle.putInt("__VERSION_CODE", BuildConstants.A01());
        JobInfo.Builder overrideDeadline = new JobInfo.Builder(i, componentName).setMinimumLatency(j).setOverrideDeadline(j2);
        persistableBundle.putString(AbstractC76793hO.A00(690), anonymousClass405.A0B);
        persistableBundle.putString(AbstractC76793hO.A00(492), anonymousClass405.A08);
        persistableBundle.putString(AbstractC76793hO.A00(623), anonymousClass405.A07);
        persistableBundle.putString(AbstractC76793hO.A00(675), anonymousClass405.A09);
        persistableBundle.putString(AbstractC76793hO.A00(688), anonymousClass405.A0A);
        persistableBundle.putString(AbstractC76793hO.A00(622), anonymousClass405.A02.getAbsolutePath());
        persistableBundle.putInt("network_priority", anonymousClass405.A03.intValue());
        persistableBundle.putString(AbstractC76793hO.A00(548), anonymousClass405.A06);
        persistableBundle.putInt(AbstractC76793hO.A00(585), anonymousClass405.A01);
        persistableBundle.putInt(AbstractC76793hO.A00(589), anonymousClass405.A0C ? 1 : 0);
        persistableBundle.putInt(AbstractC76793hO.A00(691), anonymousClass405.A0D ? 1 : 0);
        persistableBundle.putString(AbstractC76793hO.A00(384), anonymousClass405.A04);
        persistableBundle.putString(AbstractC76793hO.A00(359), anonymousClass405.A00);
        persistableBundle.putString(AbstractC76793hO.A00(491), anonymousClass405.A05);
        JobInfo jobInfoBuild = overrideDeadline.setExtras(persistableBundle).setRequiredNetworkType(1).setPersisted(false).build();
        if (jobInfoBuild != null) {
            try {
                jobScheduler.schedule(jobInfoBuild);
            } catch (IllegalArgumentException e) {
                PackageManager packageManager = c99074k0.A02.getPackageManager();
                int componentEnabledSetting = packageManager.getComponentEnabledSetting(componentName);
                if (componentEnabledSetting != 1 && componentEnabledSetting != 2 && componentEnabledSetting != 3 && componentEnabledSetting != 4) {
                    try {
                        packageManager.getServiceInfo(componentName, 512).isEnabled();
                    } catch (Throwable th) {
                        C18960nH.A0H("LollipopUploadScheduler", "Error getting serviceInfo from PackageManager", th);
                    }
                }
                C18960nH.A0L("LollipopUploadScheduler", "The Service is disabled, cannot schedule job for %s", e, componentName);
            } catch (NullPointerException e2) {
                C18960nH.A0R("LollipopUploadScheduler", e2, "Nullpointer exception encountered while scheduling job");
            }
        }
    }
}
