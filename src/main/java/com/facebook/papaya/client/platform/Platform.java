package com.facebook.papaya.client.platform;

import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import java.util.Map;
import p000X.C18N;
import p000X.C1E6;
import p000X.C1FJ;
import p000X.C20050pB;
import p000X.S1W;
import p000X.SeS;
import p000X.SfY;
import p000X.TKR;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class Platform {
    public static final Class TAG;

    static {
        C20050pB.loadLibrary("papaya");
        TAG = Platform.class;
    }

    public static void cancelExecution(Context context) {
        if (context == null) {
            PlatformLog.A01(Platform.class, "Fail to cancel the execution: context is null!", C18N.A1Z());
            return;
        }
        PlatformRichJobSchedulingGuard platformRichJobSchedulingGuard = TKR.A01;
        platformRichJobSchedulingGuard.A00();
        synchronized (platformRichJobSchedulingGuard) {
            if (platformRichJobSchedulingGuard.A00 == null) {
                platformRichJobSchedulingGuard.A00 = (JobScheduler) context.getSystemService("jobscheduler");
            }
            platformRichJobSchedulingGuard.A03.clear();
        }
        C1E6.A0D(new S1W(platformRichJobSchedulingGuard, 16), C1FJ.A01);
    }

    public static synchronized void onRunFinished() {
        PlatformLog.A02(Platform.class, "Finished Papaya execution", C18N.A1Z());
        TKR.A01.A01();
    }

    public static synchronized void onRunStarted() {
        PlatformLog.A02(Platform.class, "Performing Papaya execution", C18N.A1Z());
        TKR.A01.A00();
    }

    public static synchronized void onSchedulingFinished() {
        TKR.A01.A01();
    }

    public static synchronized void onSchedulingStarted() {
        TKR.A01.A00();
    }

    public static boolean scheduleExecution(Context context, ComponentName componentName, boolean z, boolean z2, boolean z3, long j) {
        if (context == null) {
            PlatformLog.A01(Platform.class, "Fail to schedule execution: context is null!", new Object[0]);
            return false;
        }
        PlatformRichJobSchedulingGuard platformRichJobSchedulingGuard = TKR.A01;
        platformRichJobSchedulingGuard.A00();
        synchronized (platformRichJobSchedulingGuard) {
            if (platformRichJobSchedulingGuard.A00 == null) {
                platformRichJobSchedulingGuard.A00 = (JobScheduler) context.getSystemService("jobscheduler");
            }
            if (platformRichJobSchedulingGuard.A01 == null) {
                platformRichJobSchedulingGuard.A01 = componentName;
            }
            int i = z ? 771751937 : 771751936;
            int i2 = i & (-5);
            if (z2) {
                i2 = i | 4;
            }
            int i3 = i2 & (-3);
            if (z3) {
                i3 = i2 | 2;
            }
            SeS seS = new SeS();
            seS.A00 = i3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Map map = platformRichJobSchedulingGuard.A03;
            Integer numValueOf = Integer.valueOf(i3);
            if (map.containsKey(numValueOf)) {
                j = Math.min(j, ((SfY) map.get(numValueOf)).A00);
            }
            SfY sfY = new SfY();
            sfY.A01 = seS;
            sfY.A00 = j;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            map.put(numValueOf, sfY);
        }
        C1E6.A0D(new S1W(platformRichJobSchedulingGuard, 16), C1FJ.A01);
        return true;
    }
}
