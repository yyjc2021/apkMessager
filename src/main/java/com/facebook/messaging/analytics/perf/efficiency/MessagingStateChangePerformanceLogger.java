package com.facebook.messaging.analytics.perf.efficiency;

import android.app.ActivityManager;
import android.app.usage.UsageEvents;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.os.PowerManager;
import android.os.Process;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.analytics.perf.efficiency.MessagingStateChangePerformanceLogger;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.notifications.constants.push.NotificationType;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.push.constants.PushProperty;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p000X.C08600Gd;
import p000X.C0Js;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C1SM;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.C27U;
import p000X.C2UG;
import p000X.C31451Su;
import p000X.C62272rx;
import p000X.InterfaceC90154In;
import p000X.InterfaceC90164Io;

/* loaded from: classes2.dex */
public final class MessagingStateChangePerformanceLogger {
    public static final C2UG A0X = new C2UG();
    public static final int[] A0Y = {5512674, 5520009, 5509469, 5515336};
    public UsageStatsManager A00;
    public String A01;
    public boolean A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final long A07;
    public final Context A08;
    public final PowerManager A09;
    public final C273418w A0A;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final boolean A0L;
    public final boolean A0M;
    public final Context A0N;
    public volatile ScheduledFuture A0S;
    public volatile ScheduledFuture A0T;
    public volatile ScheduledFuture A0U;
    public volatile boolean A0V;
    public volatile boolean A0W;
    public volatile String A0R = "Cold Start";
    public volatile String A0Q = "Unknown";
    public final C273418w A0P = C273518x.A00(131128);
    public final C273418w A0B = C273518x.A00(16424);
    public final C273418w A0K = C273518x.A00(16431);
    public final C273418w A0F = C273518x.A00(67424);
    public final C273418w A0E = C273318u.A00(68485);
    public final C273418w A0C = C273518x.A00(65725);
    public final C273418w A0G = C273518x.A00(65824);
    public final C273418w A0O = C273518x.A00(131091);
    public final C273418w A0D = C273518x.A00(16750);

    /* JADX WARN: Removed duplicated region for block: B:51:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MessagingStateChangePerformanceLogger() {
        boolean z;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0N = contextA00;
        this.A0A = C27791Ba.A00(contextA00, 131196);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A08 = contextA002;
        this.A0J = C273518x.A00(67816);
        this.A0I = C273518x.A00(65754);
        this.A0H = C273518x.A00(67803);
        if (!C2UG.A00()) {
            z = ((MobileConfigUnsafeContext) A00(this)).Ac4(36314489653699046L);
        }
        this.A0L = z;
        if (!C2UG.A00()) {
            ((MobileConfigUnsafeContext) A00(this)).Ac4(36314489653830119L);
        }
        if (!C2UG.A00()) {
            ((MobileConfigUnsafeContext) A00(this)).Ac4(36314489653895656L);
        }
        this.A0M = C2UG.A00() || ((MobileConfigUnsafeContext) A00(this)).Ac4(36314489654092265L);
        this.A05 = ((MobileConfigUnsafeContext) A00(this)).AxI(36595964630338419L);
        this.A03 = ((MobileConfigUnsafeContext) A00(this)).AxI(36595964630272882L);
        this.A06 = ((MobileConfigUnsafeContext) A00(this)).AxI(36595964631255928L);
        this.A04 = ((MobileConfigUnsafeContext) A00(this)).AxI(36595964630469492L);
        this.A07 = ((MobileConfigUnsafeContext) A00(this)).AxI(36595964630731637L);
        ((MobileConfigUnsafeContext) A00(this)).AxI(36595964630993782L);
        ((MobileConfigUnsafeContext) A00(this)).AxI(36595964631124855L);
        if (z) {
            Object systemService = contextA002.getSystemService("usagestats");
            if (systemService == null) {
                C24750yX.A0K(systemService, "null cannot be cast to non-null type android.app.usage.UsageStatsManager");
                throw C0RU.createAndThrow();
            }
            this.A00 = (UsageStatsManager) systemService;
        }
        Object systemService2 = contextA002.getSystemService("power");
        this.A09 = systemService2 instanceof PowerManager ? (PowerManager) systemService2 : null;
        C1SM.A00().A00(new C62272rx(this, 0));
        ((C31451Su) this.A0H.A00.get()).A00(new InterfaceC90154In() { // from class: X.2UH
            public C2UH() {
            }

            @Override // p000X.InterfaceC90154In
            public void CHt(final PushProperty pushProperty, String str) {
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession = C19p.A07;
                final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                final MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger = this.A00;
                C24750yX.A0G(fbUserSessionA06, 0);
                NotificationType notificationType = NotificationType.A6O;
                String str2 = pushProperty.A0D;
                if (notificationType.A00(str2)) {
                    if (MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger).isMarkerOn(5515336, true) && !messagingStateChangePerformanceLogger.A0W && messagingStateChangePerformanceLogger.A0U != null) {
                        ScheduledFuture scheduledFuture = messagingStateChangePerformanceLogger.A0U;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                        }
                        messagingStateChangePerformanceLogger.A0U = MessagingStateChangePerformanceLogger.A02(fbUserSessionA06, messagingStateChangePerformanceLogger, 5515336, messagingStateChangePerformanceLogger.A06, (short) 4);
                    }
                    if (!MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger).isMarkerOn(5515336, true) && !messagingStateChangePerformanceLogger.A0W) {
                        MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger).markerStartWithCancelPolicy(5515336, false, 0, ((C0Js) messagingStateChangePerformanceLogger.A0I.A00.get()).now(), TimeUnit.MILLISECONDS);
                        MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger).markerAnnotate(5515336, TraceFieldType.SessionType, messagingStateChangePerformanceLogger.A0R);
                        MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger).markerAnnotate(5515336, "push_source", pushProperty.A04.toString());
                        MessagingStateChangePerformanceLogger.A03(messagingStateChangePerformanceLogger, 5515336);
                        LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA01 = MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger);
                        if (str2 == null) {
                            str2 = StrictModeDI.empty;
                        }
                        lightweightQuickPerformanceLoggerA01.markerAnnotate(5515336, "notif_type", str2);
                        messagingStateChangePerformanceLogger.A0U = MessagingStateChangePerformanceLogger.A02(fbUserSessionA06, messagingStateChangePerformanceLogger, 5515336, messagingStateChangePerformanceLogger.A06, (short) 4);
                    }
                }
                if (messagingStateChangePerformanceLogger.A0L && ((C1GO) messagingStateChangePerformanceLogger.A0C.A00.get()).A0I() && messagingStateChangePerformanceLogger.A04 != 0) {
                    MessagingStateChangePerformanceLogger.A07(messagingStateChangePerformanceLogger, "had_push_notification", "yes");
                    if (MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger).isMarkerOn(5520009, true)) {
                        return;
                    }
                    C273418w.A07(messagingStateChangePerformanceLogger.A0B).A06(new Runnable() { // from class: X.3Ys
                        public static final String __redex_internal_original_name = "MessagingStateChangePerformanceLogger$onNotificationArrivedInternal$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger2 = messagingStateChangePerformanceLogger;
                            FbUserSession fbUserSession2 = fbUserSessionA06;
                            String str3 = messagingStateChangePerformanceLogger2.A0R;
                            PushProperty pushProperty2 = pushProperty;
                            if (((C1GO) C273418w.A0D(messagingStateChangePerformanceLogger2.A0C)).A0I()) {
                                messagingStateChangePerformanceLogger2.A02 = true;
                                MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger2).markerStart(5520009);
                                MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger2).markerAnnotate(5520009, TraceFieldType.SessionType, str3);
                                MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger2).markerAnnotate(5520009, "push_source", pushProperty2.A04.toString());
                                MessagingStateChangePerformanceLogger.A03(messagingStateChangePerformanceLogger2, 5520009);
                                LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA012 = MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger2);
                                String str4 = pushProperty2.A0D;
                                if (str4 == null) {
                                    str4 = StrictModeDI.empty;
                                }
                                lightweightQuickPerformanceLoggerA012.markerAnnotate(5520009, "notif_type", str4);
                                MessagingStateChangePerformanceLogger.A02(fbUserSession2, messagingStateChangePerformanceLogger2, 5520009, messagingStateChangePerformanceLogger2.A04, (short) 2);
                            }
                        }
                    });
                }
            }
        });
    }

    public static final InterfaceC90164Io A00(MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger) {
        return (InterfaceC90164Io) messagingStateChangePerformanceLogger.A0O.A00.get();
    }

    public static final LightweightQuickPerformanceLogger A01(MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger) {
        return (LightweightQuickPerformanceLogger) messagingStateChangePerformanceLogger.A0P.A00.get();
    }

    public static final ScheduledFuture A02(final FbUserSession fbUserSession, final MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger, final int i, long j, final short s) {
        C24750yX.A0G(fbUserSession, 0);
        ScheduledFuture<?> scheduledFutureSchedule = ((ScheduledExecutorService) messagingStateChangePerformanceLogger.A0K.A00.get()).schedule(new Runnable() { // from class: X.5Y0
            public static final String __redex_internal_original_name = "MessagingStateChangePerformanceLogger$scheduleEndOfMarker$1";

            @Override // java.lang.Runnable
            public final void run() {
                HashMap mapA0w;
                int i2;
                int i3;
                int i4;
                final MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger2 = messagingStateChangePerformanceLogger;
                if (C24750yX.areEqual(messagingStateChangePerformanceLogger2.A0R, "Cold Start") && (i4 = i) == 5509469) {
                    if (((C1GO) C273418w.A0D(messagingStateChangePerformanceLogger2.A0C)).A0E() == TriState.YES) {
                        messagingStateChangePerformanceLogger2.A0R = "Lukewarm Start";
                        MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger2).markerDrop(i4);
                        return;
                    }
                    messagingStateChangePerformanceLogger2.A0R = "Warm Start";
                }
                final int i5 = i;
                if (i5 == 5520009) {
                    MessagingStateChangePerformanceLogger.A07(messagingStateChangePerformanceLogger2, "had_push_notification", "yes");
                } else if (i5 == 5509469 && C2UG.A00()) {
                    C157757aZ c157757aZ = C157757aZ.A01;
                    synchronized (c157757aZ) {
                        mapA0w = c157757aZ.A00;
                        if (mapA0w == null) {
                            mapA0w = AnonymousClass001.A0w();
                        }
                        c157757aZ.A00 = null;
                    }
                    Iterator itA10 = AnonymousClass001.A10(mapA0w);
                    if (itA10.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                        entryA13.getKey();
                        entryA13.getValue();
                        MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger2);
                        throw AnonymousClass001.A0R("getCount");
                    }
                }
                MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger2).markerAnnotate(i5, "end_mqtt_state", messagingStateChangePerformanceLogger2.A09());
                MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger2).markerAnnotate(i5, "end_network_state", C18M.A00(FbNetworkManager.A07(messagingStateChangePerformanceLogger2.A0G.A00) ? 278 : 62));
                MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger2).markerAnnotate(i5, "end_chatd_state", messagingStateChangePerformanceLogger2.A0Q);
                MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger2).markerAnnotate(i5, "had_rtc_call", messagingStateChangePerformanceLogger2.A0V);
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA01 = MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger2);
                C0M4 c0m4 = messagingStateChangePerformanceLogger2.A0C.A00;
                lightweightQuickPerformanceLoggerA01.markerAnnotate(i5, "app_start_in_bg", ((C1GO) c0m4.get()).A0E().getDbValue());
                if (i5 == 5515336) {
                    messagingStateChangePerformanceLogger2.A0U = null;
                    MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger2).markerEnd(5515336, s, C273418w.A01(messagingStateChangePerformanceLogger2.A0I), TimeUnit.MILLISECONDS);
                    return;
                }
                MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger2).markerAnnotate(i5, "restricted_mode", ((ActivityManager) C273418w.A0D(messagingStateChangePerformanceLogger2.A0A)).isBackgroundRestricted());
                UsageStatsManager usageStatsManager = messagingStateChangePerformanceLogger2.A00;
                if (usageStatsManager != null) {
                    int appStandbyBucket = usageStatsManager.getAppStandbyBucket();
                    MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger2).markerAnnotate(i5, "standby_bucket", appStandbyBucket);
                    if (messagingStateChangePerformanceLogger2.A0M) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        UsageEvents usageEventsQueryEventsForSelf = usageStatsManager.queryEventsForSelf(jCurrentTimeMillis - messagingStateChangePerformanceLogger2.A07, jCurrentTimeMillis);
                        if (usageEventsQueryEventsForSelf != null) {
                            UsageEvents.Event event = new UsageEvents.Event();
                            i3 = appStandbyBucket;
                            while (usageEventsQueryEventsForSelf.getNextEvent(event)) {
                                if (event.getEventType() == 11) {
                                    int appStandbyBucket2 = event.getAppStandbyBucket();
                                    if (appStandbyBucket2 < appStandbyBucket) {
                                        appStandbyBucket = appStandbyBucket2;
                                    }
                                    if (appStandbyBucket2 > i3) {
                                        i3 = appStandbyBucket2;
                                    }
                                }
                            }
                        } else {
                            i3 = appStandbyBucket;
                        }
                        MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger2).markerAnnotate(i5, "best_standby_bucket_in_interval", appStandbyBucket);
                        MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger2).markerAnnotate(i5, "worst_standby_bucket_in_interval", i3);
                    }
                }
                PowerManager powerManager = messagingStateChangePerformanceLogger2.A09;
                if (powerManager != null) {
                    MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger2).markerAnnotate(i5, "battery_optimized", !powerManager.isIgnoringBatteryOptimizations(messagingStateChangePerformanceLogger2.A08.getPackageName()));
                    MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger2).markerAnnotate(i5, "power_save_mode", powerManager.isPowerSaveMode());
                }
                MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger2).markerPoint(i5, "post_to_uithread");
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA012 = MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger2);
                C0M4 c0m42 = messagingStateChangePerformanceLogger2.A0F.A00;
                c0m42.get();
                lightweightQuickPerformanceLoggerA012.markerAnnotate(i5, "feature_slimsys_v3", 1);
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA013 = MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger2);
                c0m42.get();
                lightweightQuickPerformanceLoggerA013.markerAnnotate(i5, "feature_dolphin", 1);
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA014 = MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger2);
                C273418w.A0G(messagingStateChangePerformanceLogger2.A0E);
                lightweightQuickPerformanceLoggerA014.markerAnnotate(i5, "feature_armadillo_cutover", !C31481Sx.A00() ? 1 : 0);
                c0m4.get();
                if (C1GO.A04()) {
                    i2 = 2;
                } else {
                    c0m4.get();
                    i2 = 1;
                    if (C1GO.A05()) {
                        i2 = 3;
                    }
                }
                MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger2).markerAnnotate(i5, "app_install_state", i2);
                final short s2 = s;
                C273418w.A07(messagingStateChangePerformanceLogger2.A0B).A06(new Runnable() { // from class: X.3Yr
                    public static final String __redex_internal_original_name = "MessagingStateChangePerformanceLogger$endMarkerOnUiThread$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger3 = messagingStateChangePerformanceLogger2;
                        LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA015 = MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger3);
                        int i6 = i5;
                        lightweightQuickPerformanceLoggerA015.markerEnd(i6, s2);
                        if (i6 == 5509469) {
                            messagingStateChangePerformanceLogger3.A0T = null;
                        } else if (i6 == 5512674) {
                            messagingStateChangePerformanceLogger3.A0S = null;
                        }
                    }
                });
            }
        }, j, TimeUnit.SECONDS);
        C24750yX.A0C(scheduledFutureSchedule);
        return scheduledFutureSchedule;
    }

    public static final void A03(MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger, int i) {
        C2UG.A00();
        A01(messagingStateChangePerformanceLogger).markerAnnotate(i, "start_mqtt_state", messagingStateChangePerformanceLogger.A09());
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA01 = A01(messagingStateChangePerformanceLogger);
        C08600Gd c08600Gd = C08600Gd.A00;
        lightweightQuickPerformanceLoggerA01.markerAnnotate(i, "firstComponentName", c08600Gd.A09);
        A01(messagingStateChangePerformanceLogger).markerAnnotate(i, "firstComponentType", c08600Gd.A0A);
        A01(messagingStateChangePerformanceLogger).markerAnnotate(i, "first_component_action", c08600Gd.A0B);
        A01(messagingStateChangePerformanceLogger).markerAnnotate(i, "start_network_state", ((FbNetworkManager) messagingStateChangePerformanceLogger.A0G.A00.get()).A0R() ? "Connected" : "Disconnected");
        A01(messagingStateChangePerformanceLogger).markerAnnotate(i, "start_chatd_state", messagingStateChangePerformanceLogger.A0Q);
        if (C2UG.A00()) {
            A01(messagingStateChangePerformanceLogger).markerAnnotate(i, "process_id", Process.myPid());
            if (messagingStateChangePerformanceLogger.A01 != null) {
                A01(messagingStateChangePerformanceLogger).markerAnnotate(i, "debug_message", messagingStateChangePerformanceLogger.A01);
            }
        }
    }

    public static final void A04(MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger, String str) {
        if (messagingStateChangePerformanceLogger.A0L) {
            int[] iArr = A0Y;
            int i = 0;
            do {
                int i2 = iArr[i];
                if (A01(messagingStateChangePerformanceLogger).isMarkerOn(i2, true)) {
                    A01(messagingStateChangePerformanceLogger).markerPoint(i2, str);
                }
                i++;
            } while (i < 4);
        }
    }

    public static final void A05(MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger, String str, int i) {
        if (messagingStateChangePerformanceLogger.A0L) {
            int[] iArr = A0Y;
            int i2 = 0;
            do {
                int i3 = iArr[i2];
                if (A01(messagingStateChangePerformanceLogger).isMarkerOn(i3, true)) {
                    A01(messagingStateChangePerformanceLogger).markerAnnotate(i3, str, i);
                }
                i2++;
            } while (i2 < 4);
        }
    }

    public static final void A06(MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger, String str, long j) {
        if (messagingStateChangePerformanceLogger.A0L) {
            int[] iArr = A0Y;
            int i = 0;
            do {
                int i2 = iArr[i];
                if (A01(messagingStateChangePerformanceLogger).isMarkerOn(i2, true)) {
                    A01(messagingStateChangePerformanceLogger).markerAnnotate(i2, str, j);
                }
                i++;
            } while (i < 4);
        }
    }

    public static final void A07(MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger, String str, String str2) {
        if (messagingStateChangePerformanceLogger.A0L) {
            int[] iArr = A0Y;
            int i = 0;
            do {
                int i2 = iArr[i];
                if (A01(messagingStateChangePerformanceLogger).isMarkerOn(i2, true)) {
                    A01(messagingStateChangePerformanceLogger).markerAnnotate(i2, str, str2);
                }
                i++;
            } while (i < 4);
        }
    }

    public static final void A08(MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger, short s) {
        ScheduledFuture scheduledFuture = messagingStateChangePerformanceLogger.A0U;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        messagingStateChangePerformanceLogger.A0U = null;
        A01(messagingStateChangePerformanceLogger).markerAnnotate(5515336, "end_mqtt_state", messagingStateChangePerformanceLogger.A09());
        A01(messagingStateChangePerformanceLogger).markerAnnotate(5515336, "end_network_state", ((FbNetworkManager) messagingStateChangePerformanceLogger.A0G.A00.get()).A0R() ? "Connected" : "Disconnected");
        A01(messagingStateChangePerformanceLogger).markerAnnotate(5515336, "end_chatd_state", messagingStateChangePerformanceLogger.A0Q);
        A01(messagingStateChangePerformanceLogger).markerAnnotate(5515336, "call_state", messagingStateChangePerformanceLogger.A0W ? "rtc_call_start" : "rtc_call_end");
        A01(messagingStateChangePerformanceLogger).markerEnd(5515336, s, ((C0Js) messagingStateChangePerformanceLogger.A0I.A00.get()).now(), TimeUnit.MILLISECONDS);
    }

    public final String A09() {
        C0M4 c0m4 = this.A0D.A00;
        return ((C27U) c0m4.get()).A03() ? "Connected" : ((C27U) c0m4.get()).A04() ? "Connecting" : "Disconnected";
    }
}
