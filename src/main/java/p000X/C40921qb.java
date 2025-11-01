package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.classmarkers.ClassMarkerLoader;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messenger.platform_logger.mplsyncmonitor.MPLSyncMonitor;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.perf.startupstatemachine.StartupStateMachine;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.tigon.tigonhuc.HucClient;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1qb */
/* loaded from: classes2.dex */
public final class C40921qb {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public final C273418w A06 = C273518x.A00(67769);
    public final MessagingPerformanceLogger A0H = (MessagingPerformanceLogger) C272118f.A01(66918);
    public final C273418w A08 = C273518x.A00(67349);
    public final C273418w A0B = C273518x.A00(67350);
    public final C273418w A0C = C273518x.A00(67201);
    public final C273418w A0G = C273518x.A00(67602);
    public final C273418w A0E = C273518x.A00(67601);
    public final C273418w A09 = C273518x.A00(67200);
    public final C273418w A0F = C273518x.A00(68510);
    public final C273418w A0A = C273518x.A00(67818);
    public final C0Js A04 = (C0Js) C272118f.A01(65754);
    public final C273418w A07 = C273518x.A00(148082);
    public final C273418w A0D = C273518x.A00(16604);
    public final C273418w A05 = C273518x.A00(67821);

    /* JADX WARN: Code restructure failed: missing block: B:327:0x03b9, code lost:
    
        p000X.C1RX.A01(r27, r5, "on_warm_start", 544423579, r1);
     */
    /* JADX WARN: Removed duplicated region for block: B:268:0x017e A[PHI: r9
      0x017e: PHI (r9v6 java.lang.String) = (r9v4 java.lang.String), (r9v8 java.lang.String) binds: [B:265:0x0179, B:267:0x017c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0387 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(Activity activity, FbUserSession fbUserSession) throws ClassNotFoundException {
        String action;
        C0M4 c0m4;
        Set<String> categories;
        String scheme;
        String authority;
        Set<String> categories2;
        C0Js c0Js = this.A04;
        this.A02 = c0Js.now();
        C14370dU c14370dU = new C14370dU();
        c14370dU.AVm();
        long j = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322993690136236L) ? 0L : LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
        long j2 = this.A01;
        if (j2 != 0) {
            long j3 = this.A02;
            if (j3 - j2 > j) {
                long j4 = this.A03;
                if (j4 > j2 || j3 - j4 <= j) {
                    return;
                }
                C1R1.A00((C1R1) C273418w.A0D(this.A05), C0RG.A0N);
                C1Oq c1Oq = (C1Oq) C273418w.A0D(this.A06);
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                String strA0X = AnonymousClass001.A0X(activity);
                C24750yX.A0C(strA0X);
                linkedHashMapA10.put("activity_name", strA0X);
                Intent intent = activity.getIntent();
                if (intent == null || (action = intent.getAction()) == null) {
                    action = "";
                }
                linkedHashMapA10.put("intent_action", action);
                Intent intent2 = activity.getIntent();
                if (intent2 != null && (categories2 = intent2.getCategories()) != null && !categories2.isEmpty()) {
                    String string = categories2.toString();
                    C24750yX.A0G(string, 1);
                    linkedHashMapA10.put("intent_categoires", string);
                }
                Uri data = activity.getIntent().getData();
                if (data != null && (authority = data.getAuthority()) != null && authority.length() != 0) {
                    linkedHashMapA10.put("intent_data_authority", authority);
                }
                Uri data2 = activity.getIntent().getData();
                if (data2 != null && (scheme = data2.getScheme()) != null && scheme.length() != 0) {
                    linkedHashMapA10.put("intent_data_scheme", scheme);
                }
                AwakeTimeSinceBootClock.INSTANCE.now();
                C30651Ow c30651Ow = (C30651Ow) c1Oq.A0G.get();
                if (c30651Ow != null) {
                    MarkerEditor markerEditorA07 = c1Oq.A07(c30651Ow);
                    markerEditorA07.point("possible_warm_start");
                    markerEditorA07.markerEditingCompleted();
                }
                this.A03 = c0Js.now();
                Intent intent3 = activity.getIntent();
                String str = null;
                if (intent3 != null && (categories = intent3.getCategories()) != null && categories.contains("android.intent.category.LAUNCHER")) {
                    str = "launcher";
                }
                MessagingPerformanceLogger messagingPerformanceLogger = this.A0H;
                long j5 = this.A02;
                if (!messagingPerformanceLogger.A0t() && !messagingPerformanceLogger.A0u()) {
                    messagingPerformanceLogger.A01 = j5;
                    StartupStateMachine startupStateMachineA08 = MessagingPerformanceLogger.A08(messagingPerformanceLogger);
                    synchronized (startupStateMachineA08) {
                        startupStateMachineA08.A03 = 3;
                    }
                    MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerStartForLegacy(5505026, j5, TimeUnit.MILLISECONDS, c14370dU);
                    ClassMarkerLoader.loadMessengerWarmStartupBeginMarker();
                    if (str != null) {
                        MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerAnnotate(5505026, "nav_source", str);
                    }
                    MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerAnnotate(5505026, "activity", strA0X);
                    MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerAnnotate(5505026, "applock_enabled", ((C1UO) C273418w.A0D(messagingPerformanceLogger.A0D)).A01());
                    Intent intent4 = activity.getIntent();
                    String str2 = null;
                    if (intent4 != null) {
                        String action2 = intent4.getAction();
                        if (!"com.facebook.orca.notify.ACTION_LIKE".equals(action2)) {
                            str2 = action2;
                            if (action2 == null) {
                                action2 = "";
                            }
                            MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerAnnotate(5505026, "action", action2);
                        }
                    }
                    MessagingPerformanceLogger.A01(messagingPerformanceLogger);
                    if ("android.intent.action.MAIN".equalsIgnoreCase(str2)) {
                        MessagingPerformanceLogger.A01(messagingPerformanceLogger).A04(5505026);
                    }
                    MessagingPerformanceLogger.A0G(messagingPerformanceLogger);
                }
                C1WN c1wn = (C1WN) C273418w.A0D(this.A0B);
                long j6 = this.A02;
                if (!C18N.A1X(C1CO.A08(), 36323702358430271L) ? !((StartupStateMachine) C273418w.A0D(c1wn.A06)).A03() : ((C1R1) C273418w.A0D(c1wn.A05)).A00 != C0RG.A01) {
                    if (!C1CO.A0C(36323702358430271L) ? !((StartupStateMachine) C273418w.A0D(c1wn.A06)).A04() : ((C1R1) C273418w.A0D(c1wn.A05)).A00 != C0RG.A0C) {
                        boolean zA0F = ((C30341Nf) C273418w.A0D(c1wn.A07)).A0F(fbUserSession);
                        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                        boolean zAc4 = mobileConfigUnsafeContext.Ac4(36318827570805371L);
                        boolean zAc42 = mobileConfigUnsafeContext.Ac4(36319544830213508L);
                        boolean zAc43 = mobileConfigUnsafeContext.Ac4(36319544830279045L);
                        boolean zAc44 = mobileConfigUnsafeContext.Ac4(36319544830344582L);
                        ((C1VI) C273418w.A0D(c1wn.A04)).A00(c1wn.A08);
                        c1wn.A00 = 0;
                        c1wn.A01 = "";
                        c1wn.A09(544418133);
                        c1wn.A0E(new C62192rp(c1wn, 2), j6);
                        QuickPerformanceLogger quickPerformanceLoggerA04 = AbstractC63092tJ.A04(c1wn);
                        Integer num = ((AbstractC63092tJ) c1wn).A02;
                        if (num == null) {
                            throw AnonymousClass001.A0O();
                        }
                        MarkerEditor markerEditorWithMarker = quickPerformanceLoggerA04.withMarker(num.intValue());
                        markerEditorWithMarker.point("on_warm_start");
                        markerEditorWithMarker.annotate("dolphin_enabled", true);
                        markerEditorWithMarker.annotate("armadillo_enabled", zA0F);
                        markerEditorWithMarker.annotate("applock_enabled", ((C1UO) C273418w.A0D(c1wn.A03)).A01());
                        markerEditorWithMarker.annotate("armadillo_m3", zAc4);
                        markerEditorWithMarker.annotate("dolphin_expectation_mpl", true);
                        markerEditorWithMarker.annotate("armadillo_expectation_mpl", zAc43);
                        markerEditorWithMarker.annotate("mailbox_sync_monitor_enabled", zAc42);
                        markerEditorWithMarker.annotate("wai_sync_monitor_enabled", zAc44);
                        markerEditorWithMarker.annotate("bsdColdStartMode", BackgroundStartupDetector._coldStartMode);
                        markerEditorWithMarker.annotate("bsdIsBackground", BackgroundStartupDetector.Companion.A07());
                        markerEditorWithMarker.markerEditingCompleted();
                        long jCurrentTimeMillis = zAc42 ? System.currentTimeMillis() : 0L;
                        long jCurrentTimeMillis2 = zAc44 ? System.currentTimeMillis() : 0L;
                        c1wn.A0Q("thread_list", 1, jCurrentTimeMillis);
                        if (zAc43) {
                            c1wn.A0Q("thread_list", HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS, jCurrentTimeMillis2);
                        }
                        c1wn.A0M("thread_list");
                        if (zAc42) {
                            c1wn.A0Z(false);
                        }
                        if (zAc44 && c1wn.A0b()) {
                            Integer num2 = ((AbstractC63092tJ) c1wn).A02;
                            if (num2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            int iIntValue = num2.intValue();
                            Integer num3 = ((AbstractC63092tJ) c1wn).A01;
                            if (num3 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            MPLSyncMonitor.waiSyncMonitorStartForegroundTTRC(iIntValue, num3.intValue(), "thread_list");
                        }
                    }
                }
                C1WR c1wr = (C1WR) C273418w.A0D(this.A0C);
                long j7 = this.A02;
                C0M4 c0m42 = c1wr.A05.A00;
                if (((StartupStateMachine) c0m42.get()).A03() || ((StartupStateMachine) c0m42.get()).A04()) {
                    synchronized (c0m42.get()) {
                    }
                    synchronized (c0m42.get()) {
                    }
                } else {
                    c1wr.A00 = "";
                    c1wr.A09(544419979);
                    c1wr.A0E(new C62192rp(c1wr, 5), j7);
                    QuickPerformanceLogger quickPerformanceLoggerA042 = AbstractC63092tJ.A04(c1wr);
                    Integer num4 = ((AbstractC63092tJ) c1wr).A02;
                    if (num4 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    MarkerEditor markerEditorWithMarker2 = quickPerformanceLoggerA042.withMarker(num4.intValue());
                    markerEditorWithMarker2.annotate("navigation_surface", str);
                    markerEditorWithMarker2.annotate("activity", strA0X);
                    Intent intent5 = activity.getIntent();
                    markerEditorWithMarker2.annotate("action", intent5 != null ? intent5.getAction() : null);
                    markerEditorWithMarker2.annotate("applock_enabled", ((C1UO) C273418w.A0D(c1wr.A03)).A01());
                    markerEditorWithMarker2.markerEditingCompleted();
                    c1wr.A0Q("thread_view", 1, 0L);
                    c1wr.A0M("thread_view");
                    ((C29321Iv) C273418w.A0D(c1wr.A04)).A04(544419979);
                    ((C1SK) C273418w.A0D(c1wr.A01)).A00(c1wr.A06);
                }
                C1287964y c1287964y = (C1287964y) C273418w.A0D(this.A0G);
                long j8 = this.A02;
                C0M4 c0m43 = c1287964y.A00.A00;
                if (((StartupStateMachine) c0m43.get()).A03() || ((StartupStateMachine) c0m43.get()).A04()) {
                    synchronized (c0m43.get()) {
                    }
                    synchronized (c0m43.get()) {
                    }
                } else {
                    c1287964y.A09(114438484);
                    c1287964y.A0D(j8);
                    QuickPerformanceLogger quickPerformanceLoggerA043 = AbstractC63092tJ.A04(c1287964y);
                    Integer num5 = c1287964y.A02;
                    if (num5 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    MarkerEditor markerEditorWithMarker3 = quickPerformanceLoggerA043.withMarker(num5.intValue());
                    markerEditorWithMarker3.annotate("navigation_surface", str);
                    markerEditorWithMarker3.annotate("activity", strA0X);
                    Intent intent6 = activity.getIntent();
                    markerEditorWithMarker3.annotate("action", intent6 != null ? intent6.getAction() : null);
                    markerEditorWithMarker3.markerEditingCompleted();
                    c1287964y.A0Q("thread_view", 1, 0L);
                    c1287964y.A0M("thread_view");
                }
                C1WO c1wo = (C1WO) C273418w.A0D(this.A0E);
                long j9 = this.A02;
                C0M4 c0m44 = c1wo.A00.A00;
                if (!((StartupStateMachine) c0m44.get()).A03() && !((StartupStateMachine) c0m44.get()).A04()) {
                    c1wo.A09(114435131);
                    C31561Vj c31561Vj = (C31561Vj) AbstractC29061Hl.A06(C18P.A0K(), 68514);
                    C24750yX.A0G(C0RG.A01, 0);
                    if (!c31561Vj.A04) {
                        c31561Vj.A04 = true;
                        c31561Vj.A03 = false;
                        AbstractC272018e.A05(66146);
                        C31561Vj.A00(c31561Vj);
                    }
                    c1wo.A0E(new C34A(c1wo, 3), j9);
                    QuickPerformanceLogger quickPerformanceLoggerA044 = AbstractC63092tJ.A04(c1wo);
                    Integer num6 = c1wo.A02;
                    if (num6 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    MarkerEditor markerEditorWithMarker4 = quickPerformanceLoggerA044.withMarker(num6.intValue());
                    markerEditorWithMarker4.point("on_warm_start");
                    markerEditorWithMarker4.annotate("dolphin_enabled", true);
                    markerEditorWithMarker4.annotate("dolphin_expectation_mpl", true);
                    markerEditorWithMarker4.annotate("mailbox_sync_monitor_enabled", false);
                    markerEditorWithMarker4.markerEditingCompleted();
                    c1wo.A0Q("thread_list", 1, 0L);
                }
                C1RX c1rx = (C1RX) C273418w.A0D(this.A0A);
                long j10 = this.A02;
                if (!C18N.A1X(C1CO.A08(), 36323702359544388L)) {
                    if (C1RX.A03(c1rx)) {
                        c0m4 = c1rx.A0J.A00;
                        synchronized (c0m4.get()) {
                        }
                        synchronized (c0m4.get()) {
                        }
                    } else if (C1CO.A0C(36323702358430271L)) {
                        c0m4 = c1rx.A0J.A00;
                        synchronized (c0m4.get()) {
                        }
                    } else {
                        c0m4 = c1rx.A0J.A00;
                        synchronized (c0m4.get()) {
                        }
                    }
                }
                C31941Xh c31941Xh = (C31941Xh) C1C7.A05(fbUserSession, 67406);
                Context baseContext = activity.getBaseContext();
                C24750yX.A0C(baseContext);
                c31941Xh.A05(baseContext, Long.valueOf(this.A02));
            }
        }
    }
}
