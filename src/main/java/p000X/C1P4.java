package p000X;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;

/* renamed from: X.1P4, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1P4 {
    public C80863p3 A00;
    public final JobScheduler A01;
    public final Context A02;
    public final Context A03;

    public C1P4(Context context) {
        this.A02 = context;
        this.A03 = context;
        this.A01 = (JobScheduler) context.getSystemService("jobscheduler");
    }

    public static Class A00(C1P4 c1p4, int i) {
        C80863p3 c80863p3A00;
        C80863p3 c80863p3A002;
        try {
            synchronized (c1p4) {
                c80863p3A00 = c1p4.A00;
                if (c80863p3A00 == null) {
                    c80863p3A00 = C80863p3.A00(c1p4.A02, 0);
                    c1p4.A00 = c80863p3A00;
                }
            }
            Class cls = (Class) c80863p3A00.A02.get(i);
            if (cls != null) {
                return cls;
            }
            synchronized (c1p4) {
                c80863p3A002 = c1p4.A00;
                if (c80863p3A002 == null) {
                    c80863p3A002 = C80863p3.A00(c1p4.A02, 0);
                    c1p4.A00 = c80863p3A002;
                }
            }
            boolean z = c80863p3A002.A00;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("jobId: ");
            sbA0k.append(i);
            sbA0k.append(" was not found. buildOutOfSync: ");
            sbA0k.append(z);
            throw AnonymousClass001.A0T(sbA0k.toString());
        } catch (RuntimeException e) {
            C18960nH.A0H("JobSchedulerCompat", "getServiceInfoParser Runtime Exception", e);
            return null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:(4:38|7|(0)|32)|9|39|10|(1:12)|13|(1:15)|16|(1:18)(1:19)|20|(2:22|31)|32) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0050, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0059, code lost:
    
        if (android.os.Build.MANUFACTURER.equalsIgnoreCase("OPPO") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0063, code lost:
    
        throw r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0064, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0065, code lost:
    
        p000X.AbstractC47125Mcl.A00(r4, r3, r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(C1P4 c1p4, C7N2 c7n2, int i, int i2, long j, long j2, boolean z) {
        Class clsA00 = A00(c1p4, i);
        if (clsA00 != null) {
            Context context = c1p4.A03;
            C80883pH c80883pHA00 = C80883pH.A00(context);
            synchronized (c80883pHA00) {
                if (!z) {
                    if (!c80883pHA00.A00.get(i)) {
                    }
                }
                ComponentName componentName = new ComponentName(context, (Class<?>) clsA00);
                JobScheduler jobScheduler = c1p4.A01;
                JobInfo.Builder builder = new JobInfo.Builder(i, componentName);
                if (j2 > -1) {
                    builder.setMinimumLatency(j2);
                }
                if (j > -1) {
                    builder.setOverrideDeadline(j);
                }
                if (i2 != 0) {
                    builder.setRequiredNetworkType(1);
                } else {
                    builder.setRequiredNetworkType(0);
                }
                builder.setExtras(((C80853p2) c7n2).A00);
                if (jobScheduler.schedule(builder.build()) > 0) {
                    c80883pHA00.A00.put(i, true);
                }
            }
        }
    }

    public final void A02(int i) {
        if (A00(this, i) != null) {
            C80883pH c80883pHA00 = C80883pH.A00(this.A03);
            synchronized (c80883pHA00) {
                this.A01.cancel(i);
                c80883pHA00.A00.put(i, false);
            }
        }
    }
}
