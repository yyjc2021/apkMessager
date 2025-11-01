package p000X;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.facebook.orca.R;
import com.facebook.voltron.download.scheduledinstaller.OxygenScheduledInstallerJobService;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.3MC */
/* loaded from: classes2.dex */
public final class C3MC {
    public static final long A00(int i) {
        Calendar calendar = Calendar.getInstance();
        C24750yX.A0C(calendar);
        calendar.add(5, 1);
        calendar.set(11, i);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis() - System.currentTimeMillis();
    }

    public static final boolean A01(Context context) {
        String installingPackageName;
        String packageName = context.getPackageName();
        C24750yX.A0C(packageName);
        try {
            installingPackageName = Build.VERSION.SDK_INT >= 30 ? context.getPackageManager().getInstallSourceInfo(packageName).getInstallingPackageName() : context.getPackageManager().getInstallerPackageName(packageName);
        } catch (PackageManager.NameNotFoundException e) {
            C18960nH.A0Q(AbstractC44809L6o.A00(255), e, AbstractC10760Rg.A0Z("Could not find installer package name for ", packageName));
            installingPackageName = null;
        }
        ArrayList arrayList = AbstractC59982nt.A00;
        return installingPackageName != null && "com.android.vending".equals(installingPackageName);
    }

    public final void A02(Context context, C056302e c056302e, List list) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(c056302e, 2);
        long jA00 = A00(0);
        Long lValueOf = Long.valueOf(jA00);
        long jA002 = A00(6);
        Long lValueOf2 = Long.valueOf(jA002);
        if (list.isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C06F c06fA0E = C18O.A0E(c056302e, AnonymousClass000.A00(168));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c06fA0E.A09(AnonymousClass001.A0h(it), jCurrentTimeMillis);
        }
        c06fA0E.A05();
        JobInfo.Builder persisted = new JobInfo.Builder(R.id._name_removed__res_0x7f0b105a, new ComponentName(context, (Class<?>) OxygenScheduledInstallerJobService.class)).setRequiredNetworkType(2).setRequiresDeviceIdle(true).setRequiresCharging(true).setPersisted(true);
        if (lValueOf != null) {
            persisted.setMinimumLatency(jA00);
        }
        if (lValueOf2 != null) {
            persisted.setOverrideDeadline(jA002);
        }
        Object systemService = context.getSystemService("jobscheduler");
        C24750yX.A0K(systemService, AbstractC93724aA.A00(1444));
        ((JobScheduler) systemService).schedule(persisted.build());
    }
}
