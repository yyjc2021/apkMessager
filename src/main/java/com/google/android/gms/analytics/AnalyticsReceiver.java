package com.google.android.gms.analytics;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.PowerManager;
import android.os.WorkSource;
import android.util.Log;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC08530Ft;
import p000X.AbstractC165597oP;
import p000X.AbstractC44809L6o;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0HQ;
import p000X.C1ZW;
import p000X.C32851as;
import p000X.C56681SRk;
import p000X.C58541TMm;
import p000X.C59376TnG;
import p000X.C59885TzH;
import p000X.NKX;
import p000X.TMD;
import p000X.TRf;
import p000X.TRs;
import p000X.TVA;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class AnalyticsReceiver extends BroadcastReceiver {
    public TRf A00;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) throws PackageManager.NameNotFoundException {
        boolean zBooleanValue;
        int iA01 = C0DX.A01(1202468908);
        if (this.A00 == null) {
            this.A00 = new TRf();
        }
        C56681SRk c56681SRk = TRs.A00(context).A0C;
        TRs.A01(c56681SRk);
        if (intent == null) {
            TVA.A0F(c56681SRk, "AnalyticsReceiver called with null intent", 5);
        } else {
            String action = intent.getAction();
            c56681SRk.A0H("Local AnalyticsReceiver got", action);
            if ("com.google.android.gms.analytics.ANALYTICS_DISPATCH".equals(action)) {
                boolean zA01 = TMD.A01(context);
                Intent intentA08 = AnonymousClass001.A08("com.google.android.gms.analytics.ANALYTICS_DISPATCH");
                intentA08.setComponent(new ComponentName(context, "com.google.android.gms.analytics.AnalyticsService"));
                intentA08.setAction("com.google.android.gms.analytics.ANALYTICS_DISPATCH");
                synchronized (TRf.A01) {
                    context.startService(intentA08);
                    if (zA01) {
                        try {
                            if (TRf.A00 == null) {
                                String packageName = context.getPackageName();
                                C58541TMm c58541TMm = new C58541TMm();
                                c58541TMm.A06 = AnonymousClass001.A0S();
                                c58541TMm.A00 = 0;
                                c58541TMm.A09 = AnonymousClass001.A0x();
                                c58541TMm.A0C = true;
                                c58541TMm.A04 = C59376TnG.A00;
                                c58541TMm.A08 = AnonymousClass001.A0w();
                                c58541TMm.A0B = new AtomicInteger(0);
                                C1ZW.A06("Analytics WakeLock", "WakeLock: wakeLockName must not be empty");
                                c58541TMm.A01 = context.getApplicationContext();
                                WorkSource workSource = null;
                                c58541TMm.A05 = null;
                                context.getPackageName();
                                String strValueOf = String.valueOf("Analytics WakeLock");
                                c58541TMm.A07 = strValueOf.length() != 0 ? "*gcore*:".concat(strValueOf) : new String("*gcore*:");
                                PowerManager powerManager = (PowerManager) context.getSystemService("power");
                                if (powerManager == null) {
                                    StringBuilder sbA0l = AnonymousClass001.A0l(29);
                                    sbA0l.append((CharSequence) AbstractC165597oP.A00(529), 0, 29);
                                    throw new C59885TzH(sbA0l.toString());
                                }
                                PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "Analytics WakeLock");
                                C0HQ.A02(wakeLockNewWakeLock, "Analytics WakeLock");
                                c58541TMm.A02 = wakeLockNewWakeLock;
                                synchronized (NKX.class) {
                                    try {
                                        Boolean bool = NKX.A00;
                                        if (bool != null) {
                                            zBooleanValue = bool.booleanValue();
                                        } else {
                                            zBooleanValue = AbstractC08530Ft.A00(context, "android.permission.UPDATE_DEVICE_STATS") == 0;
                                            NKX.A00 = Boolean.valueOf(zBooleanValue);
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                if (zBooleanValue) {
                                    if (packageName.trim().isEmpty()) {
                                        packageName = context.getPackageName();
                                    }
                                    String strA00 = AbstractC44809L6o.A00(290);
                                    if (context.getPackageManager() != null) {
                                        try {
                                            ApplicationInfo applicationInfo = C32851as.A00(context).A00.getPackageManager().getApplicationInfo(packageName, 0);
                                            if (applicationInfo == null) {
                                                Log.e(strA00, "Could not get applicationInfo from package: ".concat(packageName));
                                            } else {
                                                int i = applicationInfo.uid;
                                                workSource = new WorkSource();
                                                NKX.A00(workSource, packageName, i);
                                            }
                                        } catch (PackageManager.NameNotFoundException unused) {
                                            Log.e(strA00, "Could not find package: ".concat(packageName));
                                        }
                                    }
                                    c58541TMm.A03 = workSource;
                                    if (workSource != null) {
                                        try {
                                            wakeLockNewWakeLock.setWorkSource(workSource);
                                        } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e) {
                                            Log.wtf("WakeLock", e.toString());
                                        }
                                    }
                                }
                                ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = C58541TMm.A0I;
                                if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
                                    synchronized (C58541TMm.A0G) {
                                        try {
                                            scheduledExecutorServiceUnconfigurableScheduledExecutorService = C58541TMm.A0I;
                                            if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
                                                scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                                                C58541TMm.A0I = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                }
                                c58541TMm.A0A = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                TRf.A00 = c58541TMm;
                                synchronized (c58541TMm.A06) {
                                    try {
                                        c58541TMm.A0C = false;
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                }
                            }
                            TRf.A00.A01();
                        } catch (SecurityException unused2) {
                            TVA.A0F(c56681SRk, "Analytics service at risk of not starting. For more reliable analytics, add the WAKE_LOCK permission to your manifest. See http://goo.gl/8Rd3yj for instructions.", 5);
                        }
                    }
                }
            }
        }
        C0DX.A0D(770406754, iA01, intent);
    }
}
