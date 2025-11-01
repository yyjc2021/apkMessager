package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TMD {
    public static Boolean A02;
    public Context A00;
    public Handler A01;

    public static C56681SRk A00(TMD tmd) {
        C56681SRk c56681SRk = TRs.A00(tmd.A00).A0C;
        TRs.A01(c56681SRk);
        return c56681SRk;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(Context context) throws PackageManager.NameNotFoundException {
        boolean z;
        ServiceInfo serviceInfo;
        C1ZW.A02(context);
        Boolean bool = A02;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            serviceInfo = context.getPackageManager().getServiceInfo(new ComponentName(context, "com.google.android.gms.analytics.AnalyticsService"), 0);
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (serviceInfo != null) {
            z = ((ComponentInfo) serviceInfo).enabled;
        }
        A02 = Boolean.valueOf(z);
        return z;
    }

    public final int A02(Intent intent, int i) {
        try {
            synchronized (TRf.A01) {
                C58541TMm c58541TMm = TRf.A00;
                if (c58541TMm != null && c58541TMm.A02()) {
                    if (c58541TMm.A0B.decrementAndGet() < 0) {
                        Log.e("WakeLock", String.valueOf(c58541TMm.A07).concat(" release without a matched acquire!"));
                    }
                    synchronized (c58541TMm.A06) {
                        if (c58541TMm.A0C) {
                            TextUtils.isEmpty(null);
                        }
                        Map map = c58541TMm.A08;
                        if (map.containsKey(null)) {
                            TBN tbn = (TBN) map.get(null);
                            if (tbn != null) {
                                int i2 = tbn.A00 - 1;
                                tbn.A00 = i2;
                                if (i2 == 0) {
                                    map.remove(null);
                                }
                            }
                        } else {
                            Log.w("WakeLock", String.valueOf(c58541TMm.A07).concat(" counter does not exist"));
                        }
                        C58541TMm.A00(c58541TMm);
                    }
                }
            }
        } catch (SecurityException unused) {
        }
        C56681SRk c56681SRkA00 = A00(this);
        if (intent == null) {
            TVA.A0F(c56681SRkA00, "AnalyticsService started with null intent", 5);
        } else {
            String action = intent.getAction();
            TVA.A0E(c56681SRkA00, Integer.valueOf(i), action, null, "Local AnalyticsService called. startId, action", 2);
            if ("com.google.android.gms.analytics.ANALYTICS_DISPATCH".equals(action)) {
                RunnableC59576Tsj runnableC59576Tsj = new RunnableC59576Tsj();
                runnableC59576Tsj.A02 = this;
                runnableC59576Tsj.A00 = i;
                runnableC59576Tsj.A01 = c56681SRkA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C56675SRe c56675SRe = TRs.A00(this.A00).A06;
                TRs.A01(c56675SRe);
                C59377TnH c59377TnH = new C59377TnH(this, runnableC59576Tsj);
                c56675SRe.A0N();
                TVA.A0A(c56675SRe).A02.submit(new RunnableC59679TvM(c56675SRe, c59377TnH));
                return 2;
            }
        }
        return 2;
    }
}
