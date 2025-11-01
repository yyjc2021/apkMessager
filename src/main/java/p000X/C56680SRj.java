package p000X;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;

/* renamed from: X.SRj */
/* loaded from: classes11.dex */
public final class C56680SRj extends AbstractC56687SRq {
    public AlarmManager A00;
    public boolean A01;
    public boolean A02;
    public Integer A03;

    public static final int A00(C56680SRj c56680SRj) {
        Integer numValueOf = c56680SRj.A03;
        if (numValueOf == null) {
            String strValueOf = String.valueOf(((TVA) c56680SRj).A00.A00.getPackageName());
            numValueOf = Integer.valueOf(AbstractC44812L6r.A10(strValueOf.length(), AnonymousClass000.A00(195), strValueOf).hashCode());
            c56680SRj.A03 = numValueOf;
        }
        return numValueOf.intValue();
    }

    public final void A0O() {
        this.A02 = false;
        AlarmManager alarmManager = this.A00;
        Context context = ((TVA) this).A00.A00;
        alarmManager.cancel(PendingIntent.getBroadcast(context, 0, AnonymousClass001.A08("com.google.android.gms.analytics.ANALYTICS_DISPATCH").setComponent(new ComponentName(context, "com.google.android.gms.analytics.AnalyticsReceiver")), 0));
        JobScheduler jobScheduler = (JobScheduler) ((TVA) this).A00.A00.getSystemService("jobscheduler");
        int iA00 = A00(this);
        A0H("Cancelling job. JobID", Integer.valueOf(iA00));
        jobScheduler.cancel(iA00);
    }
}
