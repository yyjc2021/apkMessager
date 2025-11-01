package p000X;

import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.ConditionVariable;
import com.facebook.analytics2.logger.legacy.uploader.LollipopUploadService;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4k0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C99074k0 extends AbstractC99064jz {
    public ComponentName A00;
    public final JobScheduler A01;
    public final Context A02;

    @NeverInline
    public C99074k0(Context context) {
        this.A02 = context;
        this.A01 = (JobScheduler) context.getSystemService("jobscheduler");
        ConditionVariable conditionVariable = C0RJ.A00;
        this.A00 = new ComponentName(context, (Class<?>) LollipopUploadService.class);
    }
}
