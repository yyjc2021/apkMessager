package p000X;

import android.app.job.JobParameters;
import android.app.job.JobWorkItem;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import com.facebook.oxygen.preloads.sdk.firstparty.managedappcache.IsManagedAppCacheJobService;

/* loaded from: classes9.dex */
public final class NRQ implements Handler.Callback {

    /* renamed from: $t */
    public final int f2810$t;
    public final Object A00;

    public NRQ(Object obj, int i) {
        this.f2810$t = i;
        this.A00 = obj;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = this.f2810$t;
        int i2 = message.what;
        if (i != 0) {
            if (i2 != 9999) {
                return true;
            }
            ((View) message.obj).setOnTouchListener(null);
            return true;
        }
        if (i2 != 1) {
            throw AbstractC10760Rg.A03("Unknown msg: ", i2);
        }
        IsManagedAppCacheJobService isManagedAppCacheJobService = (IsManagedAppCacheJobService) this.A00;
        JobParameters jobParameters = (JobParameters) message.obj;
        while (!isManagedAppCacheJobService.A01) {
            try {
                JobWorkItem jobWorkItemDequeueWork = jobParameters.dequeueWork();
                if (jobWorkItemDequeueWork == null) {
                    break;
                }
                AbstractC47264MfD.A00(jobWorkItemDequeueWork.getIntent(), isManagedAppCacheJobService);
                if (!isManagedAppCacheJobService.A01) {
                    jobParameters.completeWork(jobWorkItemDequeueWork);
                }
            } catch (SecurityException unused) {
            }
        }
        return true;
    }
}
