package com.facebook.battery.instrumentation;

import android.app.ActivityManager;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.os.PowerManager;
import android.os.health.SystemHealthManager;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.battery.instrumentation.BatteryMetricsReporter;
import com.facebook.endtoend.EndToEnd;
import com.facebook.inject.FbInjector;
import com.facebook.proxygen.ProxygenRadioMeter;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import com.google.common.base.Preconditions;
import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.A4T;
import p000X.AbstractC09940Nm;
import p000X.AbstractC14590dr;
import p000X.AbstractC93734aB;
import p000X.AbstractC95114cm;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C09040If;
import p000X.C09100Iv;
import p000X.C0CE;
import p000X.C0CF;
import p000X.C0DQ;
import p000X.C0Ij;
import p000X.C0Io;
import p000X.C0Iq;
import p000X.C0Is;
import p000X.C0Ix;
import p000X.C0Iz;
import p000X.C0J2;
import p000X.C0J3;
import p000X.C0J4;
import p000X.C0J5;
import p000X.C0J8;
import p000X.C0JA;
import p000X.C0JC;
import p000X.C0JF;
import p000X.C0JZ;
import p000X.C0Kd;
import p000X.C0M4;
import p000X.C0P2;
import p000X.C0P3;
import p000X.C0SJ;
import p000X.C10060Oc;
import p000X.C10070Od;
import p000X.C14650dx;
import p000X.C14730e5;
import p000X.C14740e6;
import p000X.C14790eB;
import p000X.C14800eC;
import p000X.C14810eD;
import p000X.C14880eK;
import p000X.C14890eL;
import p000X.C14900eM;
import p000X.C14910eN;
import p000X.C14930eP;
import p000X.C14940eQ;
import p000X.C14950eR;
import p000X.C14960eS;
import p000X.C14980eU;
import p000X.C14990eV;
import p000X.C15000eW;
import p000X.C15010eX;
import p000X.C15020eY;
import p000X.C15040ea;
import p000X.C15050eb;
import p000X.C15060ec;
import p000X.C15070ed;
import p000X.C15080ee;
import p000X.C15130ej;
import p000X.C15420fE;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C1BN;
import p000X.C1MV;
import p000X.C1Vd;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C27801Bb;
import p000X.C35261ff;
import p000X.C3JN;
import p000X.C42C;
import p000X.C49Y;
import p000X.C4U2;
import p000X.C56332fO;
import p000X.C5HG;
import p000X.C70373Ks;
import p000X.C70853Nt;
import p000X.C8MR;
import p000X.C8MS;
import p000X.C8Qe;
import p000X.C95074ch;
import p000X.InterfaceC12540aG;
import p000X.InterfaceC14870eJ;
import p000X.InterfaceC14920eO;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class BatteryMetricsReporter implements Runnable {
    public static final long A0P = TimeUnit.SECONDS.toMillis(3);
    public Context A00;
    public C14650dx A01;
    public C10070Od A02;
    public C3JN A03;
    public C3JN A04;
    public C3JN A05;
    public C15420fE A06;
    public boolean A07;
    public int A08;
    public C4U2 A09;
    public boolean A0A;
    public boolean A0B;
    public final C0M4 A0C;
    public final C0M4 A0E;
    public final int A0F;
    public final C0M4 A0I;
    public final C0M4 A0J;
    public final C0M4 A0K;
    public final C0M4 A0L;
    public final C0M4 A0M;
    public volatile CountDownLatch A0N;
    public volatile boolean A0O;
    public final Context A0G = FbInjector.A00();
    public final C0M4 A0H = C271818c.A00(66303);
    public final C0M4 A0D = C271918d.A00(132863);

    public BatteryMetricsReporter() {
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        this.A0L = new C27801Bb(contextA00, 65622);
        this.A0M = C271818c.A00(16431);
        this.A0K = C271818c.A00(16661);
        C271818c c271818cA00 = C271818c.A00(49553);
        this.A0J = c271818cA00;
        this.A0E = C271818c.A00(69560);
        this.A0I = C271818c.A00(65725);
        this.A08 = 10;
        this.A0N = new CountDownLatch(0);
        this.A0O = false;
        this.A0B = false;
        this.A0A = false;
        this.A07 = false;
        this.A0C = C271818c.A00(66335);
        this.A0F = C1Vd.A00(AbstractC95114cm.A00, C18N.A0N(((C95074ch) c271818cA00.get()).A00), 600);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r6v0 com.facebook.battery.instrumentation.BatteryMetricsReporter) */
    public static synchronized C3JN A00(BatteryMetricsReporter batteryMetricsReporter) {
        C3JN c3jn;
        synchronized (batteryMetricsReporter) {
            C14910eN c14910eN = new C14910eN();
            C14880eK c14880eK = new C14880eK();
            C0SJ c0sj = c14910eN.A00;
            c0sj.put(C09040If.class, c14880eK);
            c0sj.put(C0Ij.class, new C14890eL());
            c0sj.put(C0Io.class, new C14940eQ());
            c0sj.put(C0Iq.class, new C14930eP());
            c0sj.put(C0Is.class, new C14950eR());
            c0sj.put(C09100Iv.class, new C14960eS());
            c0sj.put(C0Ix.class, new C15000eW());
            c0sj.put(C0Iz.class, new C15020eY());
            c0sj.put(C0J2.class, new C15070ed());
            c0sj.put(C0J4.class, new C15080ee());
            c0sj.put(C0J5.class, new C15050eb());
            c0sj.put(C0J8.class, new C15040ea());
            c0sj.put(C0CE.class, new C15060ec());
            c0sj.put(C0JA.class, new C15010eX());
            c0sj.put(C0DQ.class, new C14900eM());
            c0sj.put(C0JC.class, new C14980eU());
            C15080ee c15080ee = (C15080ee) ((InterfaceC14870eJ) c0sj.get(C0J4.class));
            if (c15080ee != null) {
                c15080ee.A00 = false;
            }
            C15000eW c15000eW = (C15000eW) ((InterfaceC14870eJ) c0sj.get(C0Ix.class));
            if (c15000eW != null) {
                c15000eW.A00 = false;
            }
            C1MV c1mv = (C1MV) batteryMetricsReporter.A0H.get();
            C24750yX.A0G(c1mv, 1);
            C70853Nt c70853Nt = new C70853Nt();
            c70853Nt.A00 = c1mv;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c3jn = new C3JN(c70853Nt, c14910eN);
        }
        return c3jn;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r24v0 com.facebook.battery.instrumentation.BatteryMetricsReporter) */
    /* JADX WARN: Removed duplicated region for block: B:227:0x00e6 A[Catch: all -> 0x0117, TryCatch #5 {all -> 0x0117, blocks: (B:221:0x0092, B:224:0x00a0, B:225:0x00a6, B:227:0x00e6, B:235:0x0108, B:228:0x00f2, B:231:0x00fc), top: B:350:0x0092 }] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0108 A[Catch: all -> 0x0117, PHI: r0
      0x0108: PHI (r0v39 android.app.usage.UsageStatsManager) = (r0v38 android.app.usage.UsageStatsManager), (r0v43 android.app.usage.UsageStatsManager) binds: [B:226:0x00e4, B:234:0x0106] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #5 {all -> 0x0117, blocks: (B:221:0x0092, B:224:0x00a0, B:225:0x00a6, B:227:0x00e6, B:235:0x0108, B:228:0x00f2, B:231:0x00fc), top: B:350:0x0092 }] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0121 A[Catch: all -> 0x0467, TryCatch #6 {, blocks: (B:193:0x0003, B:244:0x011d, B:246:0x0121, B:248:0x0137, B:250:0x014a, B:251:0x0150, B:253:0x0156, B:255:0x0162, B:256:0x0169, B:258:0x0171, B:259:0x0177, B:261:0x0185, B:262:0x01be, B:264:0x01ca, B:265:0x01d1, B:267:0x01d9, B:268:0x01df, B:270:0x01e3, B:272:0x01f0, B:273:0x0224, B:275:0x0230, B:276:0x0237, B:278:0x023f, B:279:0x0245, B:280:0x024b, B:282:0x0253, B:283:0x0290, B:285:0x029c, B:286:0x02a3, B:288:0x02ab, B:289:0x02bb, B:291:0x02c1, B:293:0x02e0, B:294:0x02ec, B:295:0x02f0, B:296:0x02f9, B:297:0x0301, B:299:0x0307, B:300:0x030b, B:302:0x0323, B:304:0x0339, B:305:0x0341, B:306:0x034b, B:308:0x0353, B:309:0x035d, B:310:0x0363, B:312:0x0369, B:313:0x0386, B:316:0x039f, B:315:0x0398, B:319:0x03ab, B:321:0x03b1, B:318:0x03a4, B:322:0x03bb, B:324:0x03bf, B:325:0x03d3, B:326:0x041c, B:333:0x0436, B:335:0x043a, B:332:0x0435, B:195:0x001b, B:196:0x0025, B:202:0x0039, B:204:0x003c, B:206:0x004e, B:208:0x0054, B:209:0x005d, B:211:0x0067, B:212:0x007d, B:236:0x0112, B:237:0x0113, B:243:0x011c, B:214:0x007f, B:216:0x0085, B:218:0x008b, B:328:0x0420, B:330:0x0430), top: B:352:0x0003, inners: #0, #1, #2, #4, #7, #8, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0420 A[Catch: all -> 0x0434, TRY_ENTER, TryCatch #2 {, blocks: (B:195:0x001b, B:196:0x0025, B:202:0x0039, B:204:0x003c, B:206:0x004e, B:208:0x0054, B:209:0x005d, B:211:0x0067, B:212:0x007d, B:236:0x0112, B:237:0x0113, B:243:0x011c, B:214:0x007f, B:216:0x0085, B:218:0x008b, B:328:0x0420, B:330:0x0430), top: B:345:0x001b, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:335:0x043a A[Catch: all -> 0x0467, TRY_LEAVE, TryCatch #6 {, blocks: (B:193:0x0003, B:244:0x011d, B:246:0x0121, B:248:0x0137, B:250:0x014a, B:251:0x0150, B:253:0x0156, B:255:0x0162, B:256:0x0169, B:258:0x0171, B:259:0x0177, B:261:0x0185, B:262:0x01be, B:264:0x01ca, B:265:0x01d1, B:267:0x01d9, B:268:0x01df, B:270:0x01e3, B:272:0x01f0, B:273:0x0224, B:275:0x0230, B:276:0x0237, B:278:0x023f, B:279:0x0245, B:280:0x024b, B:282:0x0253, B:283:0x0290, B:285:0x029c, B:286:0x02a3, B:288:0x02ab, B:289:0x02bb, B:291:0x02c1, B:293:0x02e0, B:294:0x02ec, B:295:0x02f0, B:296:0x02f9, B:297:0x0301, B:299:0x0307, B:300:0x030b, B:302:0x0323, B:304:0x0339, B:305:0x0341, B:306:0x034b, B:308:0x0353, B:309:0x035d, B:310:0x0363, B:312:0x0369, B:313:0x0386, B:316:0x039f, B:315:0x0398, B:319:0x03ab, B:321:0x03b1, B:318:0x03a4, B:322:0x03bb, B:324:0x03bf, B:325:0x03d3, B:326:0x041c, B:333:0x0436, B:335:0x043a, B:332:0x0435, B:195:0x001b, B:196:0x0025, B:202:0x0039, B:204:0x003c, B:206:0x004e, B:208:0x0054, B:209:0x005d, B:211:0x0067, B:212:0x007d, B:236:0x0112, B:237:0x0113, B:243:0x011c, B:214:0x007f, B:216:0x0085, B:218:0x008b, B:328:0x0420, B:330:0x0430), top: B:352:0x0003, inners: #0, #1, #2, #4, #7, #8, #10 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void A01(final FbUserSession fbUserSession, final BatteryMetricsReporter batteryMetricsReporter, final String str) {
        boolean z;
        String str2;
        UsageStatsManager usageStatsManager;
        C4U2 c4u2;
        C0Io c0IoA09;
        synchronized (batteryMetricsReporter) {
            final long j = C8Qe.A00().A00;
            final long andIncrement = C8Qe.A00().A01.getAndIncrement();
            if (batteryMetricsReporter.A07) {
                A4T a4t = (A4T) batteryMetricsReporter.A0E.get();
                C14650dx c14650dx = batteryMetricsReporter.A01;
                synchronized (a4t) {
                    try {
                        C14650dx c14650dx2 = (C14650dx) a4t.A00.A01();
                        if (c14650dx2 != null) {
                            c14650dx.A0A(c14650dx2);
                            z = true;
                        } else {
                            z = false;
                        }
                        A4T.A01(a4t);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z) {
                    C70373Ks c70373Ks = (C70373Ks) batteryMetricsReporter.A0D.get();
                    C14650dx c14650dx3 = batteryMetricsReporter.A01;
                    C0M4 c0m4 = c70373Ks.A00;
                    if ((c0m4.get() != null && EndToEnd.A04()) || (c0m4.get() != null && (EndToEnd.A05() || EndToEnd.isRunningEndToEndTest()))) {
                        C70373Ks.A00(c70373Ks, c14650dx3, str, 7211220, andIncrement);
                    }
                    InterfaceC14920eO interfaceC14920eOA00 = batteryMetricsReporter.A04.A00(batteryMetricsReporter.A01, str);
                    if (interfaceC14920eOA00 != null) {
                        interfaceC14920eOA00.A53("session_instance_id", j);
                        interfaceC14920eOA00.A53("session_seq_no", andIncrement);
                        C8MR c8mr = (C8MR) batteryMetricsReporter.A0C.get();
                        synchronized (c8mr) {
                            try {
                                c8mr.A02.A00(interfaceC14920eOA00);
                                if (EndToEnd.A05()) {
                                    str2 = "sapienz";
                                } else if (EndToEnd.A04()) {
                                    str2 = "mobilelab";
                                } else {
                                    if (EndToEnd.isRunningEndToEndTest()) {
                                        str2 = "endtoend";
                                    }
                                    C0M4 c0m42 = c8mr.A08;
                                    interfaceC14920eOA00.A52("power_save_mode", ((PowerManager) c0m42.get()).isPowerSaveMode() ? 1 : 0);
                                    PowerManager powerManager = (PowerManager) c0m42.get();
                                    Context context = c8mr.A01;
                                    interfaceC14920eOA00.A52("battery_optimized", !powerManager.isIgnoringBatteryOptimizations(context.getPackageName()) ? 1 : 0);
                                    interfaceC14920eOA00.A52("restricted_mode", ((ActivityManager) c8mr.A03.get()).isBackgroundRestricted() ? 1 : 0);
                                    usageStatsManager = c8mr.A00;
                                    if (usageStatsManager != null) {
                                        usageStatsManager = (UsageStatsManager) context.getSystemService("usagestats");
                                        c8mr.A00 = usageStatsManager;
                                        if (usageStatsManager != null) {
                                            interfaceC14920eOA00.A52("standby_bucket", usageStatsManager.getAppStandbyBucket());
                                        }
                                    }
                                }
                                interfaceC14920eOA00.A55("automation", str2);
                                C0M4 c0m422 = c8mr.A08;
                                interfaceC14920eOA00.A52("power_save_mode", ((PowerManager) c0m422.get()).isPowerSaveMode() ? 1 : 0);
                                PowerManager powerManager2 = (PowerManager) c0m422.get();
                                Context context2 = c8mr.A01;
                                interfaceC14920eOA00.A52("battery_optimized", !powerManager2.isIgnoringBatteryOptimizations(context2.getPackageName()) ? 1 : 0);
                                interfaceC14920eOA00.A52("restricted_mode", ((ActivityManager) c8mr.A03.get()).isBackgroundRestricted() ? 1 : 0);
                                usageStatsManager = c8mr.A00;
                                if (usageStatsManager != null) {
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        interfaceC14920eOA00.Bf7();
                    }
                }
                c4u2 = batteryMetricsReporter.A09;
                if (c4u2 != null) {
                    C56332fO c56332fO = new C56332fO(C18O.A0A(c4u2.A00, "mobile_power_attribution_stats"), 152);
                    if (C0JZ.A00(c56332fO)) {
                        C14650dx c14650dx4 = (C14650dx) c4u2.A01.A01();
                        Preconditions.checkNotNull(c14650dx4);
                        if (c14650dx4.A0G(C0J4.class)) {
                            try {
                                JSONObject jSONObjectA0B = ((C0J4) c14650dx4.A0B(C0J4.class)).A0B();
                                if (jSONObjectA0B != null) {
                                    c56332fO.A0C("wakelock_attribution", jSONObjectA0B.toString());
                                }
                            } catch (JSONException e) {
                                AbstractC09940Nm.A00("BatteryAttributionReporter", "Failed to serialize wakelock attribution data", e);
                            }
                        }
                        if (c14650dx4.A0G(C0Ix.class)) {
                            C0Ix c0Ix = (C0Ix) c14650dx4.A0B(C0Ix.class);
                            try {
                                JSONArray jSONArray = new JSONArray();
                                int size = c0Ix.tagLocationDetails.size();
                                for (int i = 0; i < size; i++) {
                                    JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                    Object objA04 = c0Ix.tagLocationDetails.A04(i);
                                    C14810eD c14810eD = (C14810eD) c0Ix.tagLocationDetails.A06(i);
                                    jSONObjectA15.put("context", objA04);
                                    AnonymousClass066.A00(c14810eD);
                                    jSONObjectA15.put("coarse", c14810eD.A00);
                                    jSONObjectA15.put(SmartCaptureQpl.ANNOTATION_KEY_MEDIUM, c14810eD.A02);
                                    jSONObjectA15.put("fine", c14810eD.A01);
                                    jSONArray.put(jSONObjectA15);
                                }
                                c56332fO.A0C("location_attribution", jSONArray.toString());
                            } catch (JSONException e2) {
                                AbstractC09940Nm.A00("BatteryAttributionReporter", "Failed to serialize location attribution data", e2);
                            }
                        }
                        if (c14650dx4.A0G(C0CE.class)) {
                            C0CE c0ce = (C0CE) c14650dx4.A0B(C0CE.class);
                            try {
                                if (c0ce.isAttributionEnabled) {
                                    JSONObject jSONObjectA152 = AnonymousClass001.A15();
                                    int size2 = c0ce.sensorConsumption.size();
                                    for (int i2 = 0; i2 < size2; i2++) {
                                        C0CF c0cf = (C0CF) c0ce.sensorConsumption.valueAt(i2);
                                        JSONObject jSONObjectA153 = AnonymousClass001.A15();
                                        jSONObjectA153.put("activeTimeMs", c0cf.activeTimeMs);
                                        jSONObjectA153.put("wakeUpTimeMs", c0cf.wakeUpTimeMs);
                                        jSONObjectA153.put("powerMah", c0cf.powerMah);
                                        jSONObjectA152.put(Integer.toString(c0ce.sensorConsumption.keyAt(i2)), jSONObjectA153);
                                    }
                                    c56332fO.A0C("sensor_attribution", jSONObjectA152.toString());
                                }
                            } catch (JSONException e3) {
                                AbstractC09940Nm.A00("BatteryAttributionReporter", "Failed to serialize sensor attribution data", e3);
                            }
                        }
                        if (c14650dx4.A0G(C0P2.class)) {
                            C0P2 c0p2 = (C0P2) c14650dx4.A0B(C0P2.class);
                            try {
                                JSONArray jSONArray2 = new JSONArray();
                                for (int i3 = 0; i3 < c0p2.appWakeups.size(); i3++) {
                                    JSONObject jSONObjectA154 = AnonymousClass001.A15();
                                    C0P3 c0p3 = (C0P3) c0p2.appWakeups.A06(i3);
                                    jSONObjectA154.put("key", c0p2.appWakeups.A04(i3));
                                    AnonymousClass066.A00(c0p3);
                                    jSONObjectA154.put("type", AbstractC14590dr.A00(c0p3.A02));
                                    jSONObjectA154.put("count", c0p3.A00);
                                    jSONObjectA154.put("time_ms", c0p3.A01);
                                    jSONArray2.put(jSONObjectA154);
                                }
                                c56332fO.A0C("app_wakeup_attribution", jSONArray2.toString());
                            } catch (JSONException e4) {
                                AbstractC09940Nm.A00("BatteryAttributionReporter", "Error for app wakeup json", e4);
                            }
                        }
                        if (c14650dx4.A0G(C10060Oc.class)) {
                            C10060Oc c10060Oc = (C10060Oc) c14650dx4.A0B(C10060Oc.class);
                            HashMap mapA0w = AnonymousClass001.A0w();
                            Iterator itA11 = AnonymousClass001.A11(c10060Oc.threadCpuMap);
                            while (itA11.hasNext()) {
                                Pair pair = (Pair) itA11.next();
                                String strTrim = ((String) pair.first).replaceAll("\\d+", "X").trim();
                                C0Io c0Io = (C0Io) mapA0w.get(strTrim);
                                if (c0Io == null) {
                                    c0IoA09 = new C0Io();
                                    c0IoA09.A0A((C0Io) pair.second);
                                } else {
                                    c0IoA09 = ((C0Io) pair.second).A09(c0Io, c0Io);
                                }
                                mapA0w.put(strTrim, c0IoA09);
                            }
                            JSONObject jSONObjectA155 = AnonymousClass001.A15();
                            Iterator itA10 = AnonymousClass001.A10(mapA0w);
                            while (itA10.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                                try {
                                    double d = ((C0Io) entryA13.getValue()).userTimeS;
                                    double d2 = ((C0Io) entryA13.getValue()).systemTimeS;
                                    if (d + d2 > 0.0d) {
                                        jSONObjectA155.put(AnonymousClass001.A0j(entryA13), new JSONArray().put(d).put(d2));
                                    }
                                } catch (JSONException e5) {
                                    AbstractC09940Nm.A00("ThreadCpuMetrics", "Error encoding JSON object for thread cpu", e5);
                                }
                            }
                            c56332fO.A0C("thread_cpu_attribution", jSONObjectA155.toString());
                        }
                        if (c14650dx4.A0G(C14740e6.class)) {
                            C14740e6 c14740e6 = (C14740e6) c14650dx4.A0B(C14740e6.class);
                            JSONObject jSONObjectA156 = AnonymousClass001.A15();
                            try {
                                Iterator itA12 = AnonymousClass001.A12(c14740e6.mDirectoryMetricsMap);
                                while (itA12.hasNext()) {
                                    Map.Entry entryA132 = AnonymousClass001.A13(itA12);
                                    String strA0j = AnonymousClass001.A0j(entryA132);
                                    C14730e5 c14730e5 = (C14730e5) entryA132.getValue();
                                    String name = AnonymousClass001.A0G(strA0j).getName();
                                    C24750yX.A0C(name);
                                    JSONObject jSONObjectA157 = AnonymousClass001.A15();
                                    try {
                                        jSONObjectA157.put("numReads", c14730e5.A00);
                                        jSONObjectA157.put("numWrites", c14730e5.A01);
                                    } catch (JSONException e6) {
                                        AbstractC09940Nm.A00("DiskAttributionMetrics", "Error encoding JSON object for DirectoryMetrics.", e6);
                                    }
                                    jSONObjectA156.put(name, jSONObjectA157);
                                }
                            } catch (JSONException e7) {
                                AbstractC09940Nm.A00("DiskAttributionMetrics", "Error encoding JSON object for DiskAttributionMetrics.", e7);
                            }
                            if (jSONObjectA156.length() > 0) {
                                c56332fO.A0C("disk_attribution", jSONObjectA156.toString());
                            }
                        }
                        ProxygenRadioMeter proxygenRadioMeter = c4u2.A02;
                        if (proxygenRadioMeter != null) {
                            c56332fO.A0C("liger_attribution", proxygenRadioMeter.getAndClearHTTPAttributionData());
                            c56332fO.A0C("mqtt_attribution", proxygenRadioMeter.getAndClearMQTTAttributionData());
                        }
                        C0J2 c0j2 = (C0J2) c14650dx4.A0B(C0J2.class);
                        Preconditions.checkNotNull(c0j2);
                        c56332fO.A0B(AnonymousClass000.A00(259), Long.valueOf(c0j2.realtimeMs));
                        c56332fO.A0B("uptime_ms", Long.valueOf(c0j2.uptimeMs));
                        c56332fO.A0C(C18M.A00(401), str);
                        c56332fO.A0B("session_instance_id", Long.valueOf(j));
                        c56332fO.A0B("session_seq_no", Long.valueOf(andIncrement));
                        c56332fO.toString();
                        c56332fO.Beo();
                    }
                }
                if (batteryMetricsReporter.A0A) {
                    InterfaceC14920eO interfaceC14920eOA002 = batteryMetricsReporter.A03.A00((C14650dx) batteryMetricsReporter.A02.A01(), str);
                    if (interfaceC14920eOA002 != null) {
                        interfaceC14920eOA002.Bf7();
                    }
                }
                if (batteryMetricsReporter.A0B) {
                    ((C49Y) batteryMetricsReporter.A0L.get()).Cus("ACTION_BATTERY_WRITE_XPROCESS_LOG");
                    ((ScheduledExecutorService) batteryMetricsReporter.A0M.get()).schedule(new Runnable() { // from class: X.3Zu
                        public static final String __redex_internal_original_name = "BatteryMetricsReporter$1";

                        /* JADX WARN: Removed duplicated region for block: B:23:0x0062 A[Catch: all -> 0x00b0, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x0025, B:8:0x002b, B:10:0x0033, B:13:0x0037, B:21:0x005d, B:23:0x0062, B:24:0x006d, B:28:0x0073, B:29:0x0076, B:30:0x0077, B:31:0x007b, B:33:0x0081, B:35:0x0093, B:14:0x0047, B:15:0x004e, B:20:0x0056), top: B:41:0x0009, inners: #1 }] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public void run() {
                            File[] fileArrListFiles;
                            int length;
                            C14650dx c14650dxA00;
                            BatteryMetricsReporter batteryMetricsReporter2 = batteryMetricsReporter;
                            String str3 = str;
                            long j2 = j;
                            long j3 = andIncrement;
                            synchronized (batteryMetricsReporter2) {
                                C15420fE c15420fE = batteryMetricsReporter2.A06;
                                LinkedList<Pair> linkedListA11 = C18N.A11();
                                File fileA0F = AnonymousClass001.A0F(c15420fE.A00.getFilesDir(), AnonymousClass000.A00(207));
                                if (fileA0F.exists() && fileA0F.isDirectory() && (fileArrListFiles = fileA0F.listFiles(c15420fE.A01)) != null && (length = fileArrListFiles.length) != 0) {
                                    int i4 = 0;
                                    do {
                                        C15380fA c15380fA = new C15380fA(AnonymousClass001.A0G(fileArrListFiles[i4].getPath()));
                                        try {
                                            try {
                                                c15380fA.A02();
                                                c14650dxA00 = c15380fA.A00();
                                                try {
                                                    c15380fA.A04(null);
                                                } catch (IOException e8) {
                                                    e = e8;
                                                    AbstractC09940Nm.A00("XProcessLogsReader", "Unable to read metrics.", e);
                                                    if (c14650dxA00 != null) {
                                                    }
                                                    i4++;
                                                }
                                            } catch (IOException e9) {
                                                e = e9;
                                                c14650dxA00 = null;
                                            }
                                            if (c14650dxA00 != null) {
                                                linkedListA11.add(Pair.create(c15380fA.A01(), c14650dxA00));
                                            }
                                            i4++;
                                        } finally {
                                            c15380fA.A03();
                                        }
                                    } while (i4 < length);
                                }
                                for (Pair pair2 : linkedListA11) {
                                    InterfaceC14920eO interfaceC14920eOA003 = batteryMetricsReporter2.A05.A00((C14650dx) pair2.second, str3);
                                    if (interfaceC14920eOA003 != null) {
                                        interfaceC14920eOA003.A53(AbstractC93724aA.A00(1576), j2);
                                        interfaceC14920eOA003.A53("session_seq_no", j3);
                                        interfaceC14920eOA003.A55("process", (String) pair2.first);
                                        interfaceC14920eOA003.Bf7();
                                    }
                                }
                            }
                        }
                    }, A0P, TimeUnit.MILLISECONDS);
                }
            } else {
                c4u2 = batteryMetricsReporter.A09;
                if (c4u2 != null) {
                }
                if (batteryMetricsReporter.A0A) {
                }
                if (batteryMetricsReporter.A0B) {
                }
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 com.facebook.battery.instrumentation.BatteryMetricsReporter) */
    public static synchronized void A02(BatteryMetricsReporter batteryMetricsReporter) {
        synchronized (batteryMetricsReporter) {
            batteryMetricsReporter.A0O = true;
        }
    }

    public synchronized void A03() {
        InterfaceC12540aG interfaceC12540aG = (InterfaceC12540aG) C272118f.A01(16518);
        ProxygenRadioMeter proxygenRadioMeter = (ProxygenRadioMeter) C272118f.A01(98310);
        this.A0J.get();
        C4U2 c4u2 = new C4U2();
        c4u2.A00 = interfaceC12540aG;
        c4u2.A02 = proxygenRadioMeter;
        C0JF c0jfA00 = C42C.A00();
        C0SJ c0sj = new C0SJ(0);
        int i = 0;
        Class[] clsArr = {C0J2.class, C0J4.class, C0Ix.class, C0CE.class};
        do {
            Class cls = clsArr[i];
            c0sj.put(cls, (C0Kd) c0jfA00.A00.get(cls));
            i++;
        } while (i < 4);
        c0sj.put(C0P2.class, C5HG.A00);
        C0JF c0jf = new C0JF(c0sj);
        c4u2.A01 = new C10070Od(C4U2.A00(c0jf, false), C4U2.A00(c0jf, true), C4U2.A00(c0jf, false), c0jf);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A09 = c4u2;
    }

    public synchronized void A04() {
        C0SJ c0sj = new C0SJ(0);
        Context context = this.A0G;
        C14800eC c14800eC = new C14800eC();
        c14800eC.A00 = (SystemHealthManager) context.getSystemService("systemhealth");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c0sj.put(C14790eB.class, c14800eC);
        c0sj.put(C0J2.class, new C0J3());
        C0JF c0jf = new C0JF(c0sj);
        C10070Od c10070Od = new C10070Od(c0jf.A03(), c0jf.A03(), c0jf.A03(), c0jf);
        c10070Od.A01 = c0jf.A04(c10070Od.A00) & c10070Od.A01;
        this.A02 = c10070Od;
        C14910eN c14910eN = new C14910eN();
        C15070ed c15070ed = new C15070ed();
        C0SJ c0sj2 = c14910eN.A00;
        c0sj2.put(C0J2.class, c15070ed);
        c0sj2.put(C14790eB.class, new C14990eV());
        C1MV c1mv = (C1MV) this.A0H.get();
        C24750yX.A0G(c1mv, 1);
        C70853Nt c70853Nt = new C70853Nt();
        c70853Nt.A00 = c1mv;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C3JN c3jn = new C3JN(c70853Nt, c14910eN);
        c3jn.A00 = C18M.A00(1814);
        this.A03 = c3jn;
        this.A0A = true;
        A02(this);
    }

    public synchronized void A05() {
        C14910eN c14910eN = new C14910eN();
        C14940eQ c14940eQ = new C14940eQ();
        C0SJ c0sj = c14910eN.A00;
        c0sj.put(C0Io.class, c14940eQ);
        c0sj.put(C0J2.class, new C15070ed());
        c0sj.put(C0J5.class, new C15050eb());
        C1MV c1mv = (C1MV) this.A0H.get();
        C24750yX.A0G(c1mv, 1);
        C70853Nt c70853Nt = new C70853Nt();
        c70853Nt.A00 = c1mv;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = new C3JN(c70853Nt, c14910eN);
        Context context = this.A0G;
        final C15420fE c15420fE = new C15420fE();
        c15420fE.A01 = new FilenameFilter() { // from class: X.0fD
            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                return str.startsWith("metrics_");
            }
        };
        c15420fE.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A06 = c15420fE;
        this.A0B = true;
        A02(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0117 A[Catch: all -> 0x011d, TryCatch #7 {, blocks: (B:77:0x0001, B:80:0x001e, B:82:0x0022, B:83:0x003a, B:122:0x0100, B:121:0x00ff, B:123:0x0101, B:125:0x0117, B:126:0x0119, B:106:0x00de, B:117:0x00f9, B:118:0x00fc, B:114:0x00f2), top: B:142:0x0001, inners: #6 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void run() {
        int i;
        int i2;
        ((C35261ff) this.A0K.get()).A01("batterymetricsreporter_run_count");
        String str = AbstractC93734aB.A0O(this.A0I).A0I() ? "background" : "foreground";
        if (this.A07) {
            A4T a4t = (A4T) this.A0E.get();
            long j = C8Qe.A00().A00;
            long j2 = C8Qe.A00().A01.get();
            synchronized (a4t) {
                DataOutputStream dataOutputStream = null;
                try {
                    try {
                        try {
                            DataOutputStream dataOutputStream2 = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(A4T.A00(a4t), false), 512));
                            try {
                                C14650dx c14650dx = (C14650dx) a4t.A00.A00();
                                if (c14650dx != null) {
                                    C15130ej c15130ej = a4t.A01;
                                    dataOutputStream2.writeShort(251);
                                    dataOutputStream2.writeShort(2);
                                    dataOutputStream2.writeLong(c15130ej.A00());
                                    c15130ej.A01(c14650dx, dataOutputStream2);
                                    dataOutputStream2.writeBoolean("background".equals(str));
                                    dataOutputStream2.writeBoolean(false);
                                    dataOutputStream2.writeLong(j);
                                    dataOutputStream2.writeLong(j2);
                                    C8MR c8mr = (C8MR) a4t.A02.get();
                                    synchronized (c8mr) {
                                        C8MS c8ms = c8mr.A02;
                                        dataOutputStream2.writeShort(4017);
                                        dataOutputStream2.writeShort(1);
                                        dataOutputStream2.writeBoolean(c8ms.A01);
                                        dataOutputStream2.writeBoolean(c8ms.A02);
                                        String str2 = c8ms.A00;
                                        if (str2 != null) {
                                            dataOutputStream2.writeChars(str2);
                                        }
                                    }
                                    C1BN.A0B();
                                    C70373Ks c70373Ks = (C70373Ks) a4t.A03.get();
                                    if (c70373Ks.A00.get() != null && (EndToEnd.A05() || EndToEnd.isRunningEndToEndTest())) {
                                        C70373Ks.A00(c70373Ks, c14650dx, str, 7224205, j2);
                                        C70373Ks.A01++;
                                    }
                                }
                                dataOutputStream2.close();
                            } catch (IOException e) {
                                e = e;
                                dataOutputStream = dataOutputStream2;
                                AbstractC09940Nm.A00("BatteryMetricsStore", "Unable to persist metrics", e);
                                if (dataOutputStream != null) {
                                    dataOutputStream.close();
                                }
                                ((ScheduledExecutorService) this.A0M.get()).schedule(this, this.A08, TimeUnit.SECONDS);
                                i = this.A08;
                                i2 = this.A0F;
                                if (i < i2) {
                                }
                                this.A08 = i2;
                            } catch (Throwable th) {
                                th = th;
                                dataOutputStream = dataOutputStream2;
                                try {
                                    dataOutputStream.close();
                                    throw th;
                                } catch (IOException unused) {
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (dataOutputStream == null) {
                                throw th;
                            }
                        }
                    } catch (IOException e2) {
                        e = e2;
                    }
                } catch (IOException unused2) {
                }
            }
        }
        ((ScheduledExecutorService) this.A0M.get()).schedule(this, this.A08, TimeUnit.SECONDS);
        i = this.A08;
        i2 = this.A0F;
        if (i < i2) {
            i2 = i * 2;
        }
        this.A08 = i2;
    }
}
