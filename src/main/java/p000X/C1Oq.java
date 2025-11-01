package p000X;

import android.content.Context;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.analytics.ttrc.surface.appstart.events.ActivityPause;
import com.facebook.messaging.analytics.ttrc.surface.appstart.events.ActivityResume;
import com.facebook.messaging.analytics.ttrc.surface.appstart.events.ActivityStart;
import com.facebook.messaging.analytics.ttrc.surface.appstart.events.ActivityStop;
import com.facebook.messaging.analytics.ttrc.surface.appstart.events.StartupMarkerComplete;
import com.facebook.messaging.analytics.ttrc.surface.connectivity.event.ConnectionStateUpdate;
import com.facebook.messaging.analytics.ttrc.surface.msys.event.SyncGroupStatusUpdate;
import com.facebook.messaging.analytics.ttrc.surface.notification.event.OnNotification;
import com.facebook.messenger.platform_logger.MPLTracker;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1Oq */
/* loaded from: classes2.dex */
public final class C1Oq extends AbstractC63122tM {
    public static Integer A0I = C0RG.A00;
    public Integer A00;
    public boolean A01;
    public final Context A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C49m A09;
    public final InterfaceC19400o0 A0A;
    public final List A0B;
    public final Set A0C;
    public final AtomicBoolean A0D;
    public final AtomicBoolean A0E;
    public final AtomicInteger A0F;
    public final AtomicReference A0G;
    public final AtomicReference A0H;

    public C1Oq() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A02 = contextA00;
        this.A0G = new AtomicReference(null);
        this.A06 = C273518x.A00(16431);
        this.A03 = C273518x.A00(67767);
        this.A04 = C273518x.A00(67764);
        this.A05 = C273318u.A00(67815);
        this.A07 = C273518x.A00(65824);
        this.A08 = C273518x.A00(65663);
        this.A0C = new CopyOnWriteArraySet();
        this.A0H = new AtomicReference(null);
        this.A0E = new AtomicBoolean(false);
        this.A0D = new AtomicBoolean(false);
        this.A00 = C0RG.A1O;
        this.A0B = new ArrayList();
        this.A0F = new AtomicInteger(-1);
        this.A0A = new C62342s4(this, 1);
        this.A09 = new C62462sG(this, 6);
    }

    public static final void A00(C1Oq c1Oq) {
        C30651Ow c30651Ow = (C30651Ow) c1Oq.A0G.get();
        if (c30651Ow != null) {
            long jNow = ((C0Js) C272118f.A01(65750)).now();
            long jCurrentTimeMillis = System.currentTimeMillis();
            MarkerEditor markerEditorA07 = c1Oq.A07(c30651Ow);
            C0M4 c0m4 = c1Oq.A04.A00;
            ConnectionStateUpdate connectionStateUpdate = (ConnectionStateUpdate) ((C41941sa) c0m4.get()).A02.get(EnumC41891sT.A02);
            if (connectionStateUpdate != null) {
                Integer num = connectionStateUpdate.A02;
                markerEditorA07.annotate("chatd_last_state", AbstractC41901sV.A00(num));
                if (num == C0RG.A01) {
                    markerEditorA07.annotate("chatd_time_since_last_connected", jNow - ((PRELoggingEvent) connectionStateUpdate).A00);
                }
            }
            ConnectionStateUpdate connectionStateUpdate2 = (ConnectionStateUpdate) ((C41941sa) c0m4.get()).A02.get(EnumC41891sT.A03);
            if (connectionStateUpdate2 != null) {
                Integer num2 = connectionStateUpdate2.A02;
                markerEditorA07.annotate("dgw_last_state", AbstractC41901sV.A00(num2));
                if (num2 == C0RG.A01) {
                    markerEditorA07.annotate("dgw_time_since_last_connected", jNow - ((PRELoggingEvent) connectionStateUpdate2).A00);
                }
            }
            ConnectionStateUpdate connectionStateUpdate3 = (ConnectionStateUpdate) ((C41941sa) c0m4.get()).A02.get(EnumC41891sT.A04);
            if (connectionStateUpdate3 != null) {
                Integer num3 = connectionStateUpdate3.A02;
                markerEditorA07.annotate("mqtt_last_state", AbstractC41901sV.A00(num3));
                if (num3 == C0RG.A01) {
                    markerEditorA07.annotate("mqt_time_since_last_connected", jNow - ((PRELoggingEvent) connectionStateUpdate3).A00);
                }
            }
            SyncGroupStatusUpdate syncGroupStatusUpdate = (SyncGroupStatusUpdate) ((AbstractMap) ((C41941sa) c0m4.get()).A05.getValue()).get(1);
            if (syncGroupStatusUpdate != null) {
                int i = syncGroupStatusUpdate.A01;
                markerEditorA07.annotate("mailbox_last_state", C2DB.A00(i));
                if (i == 2) {
                    markerEditorA07.annotate("mailbox_time_since_last_sync_completion", jCurrentTimeMillis - syncGroupStatusUpdate.A02);
                }
            }
            SyncGroupStatusUpdate syncGroupStatusUpdate2 = (SyncGroupStatusUpdate) ((AbstractMap) ((C41941sa) c0m4.get()).A05.getValue()).get(Integer.valueOf(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS));
            if (syncGroupStatusUpdate2 != null) {
                int i2 = syncGroupStatusUpdate2.A01;
                markerEditorA07.annotate("act_last_status", C2DB.A00(i2));
                if (i2 == 2) {
                    markerEditorA07.annotate("act_time_since_last_sync_completion", jCurrentTimeMillis - syncGroupStatusUpdate2.A02);
                }
            }
            ConcurrentHashMap concurrentHashMap = ((C41941sa) c0m4.get()).A03;
            String lowerCase = "SECURE_MESSAGE_OVER_WA".toLowerCase(Locale.ROOT);
            C24750yX.A0C(lowerCase);
            PRELoggingEvent pRELoggingEvent = (PRELoggingEvent) concurrentHashMap.get(lowerCase);
            if (pRELoggingEvent != null) {
                markerEditorA07.annotate("time_since_last_e2ee_notif", jNow - pRELoggingEvent.A00);
            }
            OnNotification onNotification = ((C41941sa) c0m4.get()).A00;
            if (onNotification != null) {
                markerEditorA07.annotate("time_since_last_notif", jNow - ((PRELoggingEvent) onNotification).A00);
            }
            markerEditorA07.annotate("is_notification_enabled", A03(c1Oq));
            markerEditorA07.markerEditingCompleted();
        }
    }

    public static final void A01(C1Oq c1Oq, Integer num, String str, String str2, String str3, String str4, boolean z) {
        String str5;
        if (c1Oq.A01) {
            return;
        }
        C30651Ow c30651Ow = (C30651Ow) c1Oq.A0G.get();
        if (c30651Ow != null) {
            MarkerEditor markerEditorA07 = c1Oq.A07(c30651Ow);
            markerEditorA07.annotate("activity_name", str);
            markerEditorA07.annotate("intent_data_authority", str2);
            switch (num.intValue()) {
                case 0:
                    str5 = "UNKOWN";
                    break;
                case 1:
                    str5 = "LAUNCHER";
                    break;
                case 2:
                    str5 = "PUSH_NOTIFICATION";
                    break;
                default:
                    str5 = "FB_APP";
                    break;
            }
            markerEditorA07.annotate("entry_point", str5);
            markerEditorA07.annotate("is_from_fb", z);
            if (str3 == null) {
                str3 = "";
            }
            markerEditorA07.annotate("fb_trigger", str3);
            if (str4 != null && str4.length() != 0) {
                markerEditorA07.annotate("join_id", str4);
            }
            markerEditorA07.markerEditingCompleted();
        }
        c1Oq.A01 = true;
    }

    public static final boolean A02(FbUserSession fbUserSession, C1Oq c1Oq, PRELoggingEvent pRELoggingEvent, Long l, int i, long j) {
        C30651Ow c30651Ow = new C30651Ow(i, 0, j);
        if (c1Oq.A0F.get() != BackgroundStartupDetector.backgroundedCount) {
            AtomicReference atomicReference = c1Oq.A0G;
            if (C1GT.A00(atomicReference, null, c30651Ow)) {
                long jLongValue = l != null ? l.longValue() : pRELoggingEvent.A00;
                C63142tO c63142tO = new C63142tO(fbUserSession, c1Oq, 1);
                c30651Ow.A03.clear();
                MPLTracker.startInteraction(c30651Ow.A01, 0, jLongValue, c63142tO);
                atomicReference.set(c30651Ow);
                AbstractC63122tM.A04(c30651Ow, new C48v() { // from class: X.1SE
                    public final Set A00;

                    public C1SE() {
                        Set setSingleton = Collections.singleton(ActivityResume.A00.A01);
                        C24750yX.A0C(setSingleton);
                        this.A00 = setSingleton;
                    }

                    @Override // p000X.C48v
                    public Set B6U() {
                        return this.A00;
                    }

                    @Override // p000X.C48v
                    public /* synthetic */ Set B8N() {
                        return C18170lm.A00;
                    }

                    @Override // p000X.C48v
                    public /* synthetic */ Set BKn() {
                        return C18170lm.A00;
                    }

                    @Override // p000X.C48v
                    public /* synthetic */ Set BKo() {
                        return C18170lm.A00;
                    }

                    @Override // p000X.C48v
                    public String getTag() {
                        return "DefaultStartupSurfaceTTRC";
                    }
                }, c1Oq, false);
                c1Oq.A0B.clear();
                BackgroundStartupDetector.Companion.A06(c1Oq.A0A);
                c1Oq.A01 = false;
                c1Oq.A0E.set(false);
                c1Oq.A0D.set(false);
                c1Oq.A00 = C0RG.A1O;
                ((C1SK) c1Oq.A03.A00.get()).A00(c1Oq.A09);
                C30651Ow c30651Ow2 = (C30651Ow) atomicReference.get();
                if (c30651Ow2 != null) {
                    ((C1SL) c1Oq.A05.A00.get()).A03(null, c30651Ow2.A01, c30651Ow2.A00);
                }
                AtomicReference atomicReference2 = c1Oq.A0H;
                Future future = (Future) atomicReference2.get();
                if (future != null) {
                    future.cancel(true);
                }
                atomicReference2.getAndSet(((ScheduledExecutorService) c1Oq.A06.A00.get()).schedule(new Runnable() { // from class: X.1SR
                    public static final String __redex_internal_original_name = "AppStartSurfaceTTRCTracker$scheduleEndMarkerOnTimeout$1";

                    public C1SR() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1Oq c1Oq2 = this.A00;
                        C30651Ow c30651Ow3 = (C30651Ow) c1Oq2.A0G.get();
                        if (c30651Ow3 != null) {
                            c1Oq2.A09(c30651Ow3, "timeout", C273418w.A01(((AbstractC63122tM) c1Oq2).A00));
                        }
                    }
                }, 60000L, TimeUnit.MILLISECONDS));
                return true;
            }
        }
        return false;
    }

    public static final boolean A03(C1Oq c1Oq) {
        int i = Build.VERSION.SDK_INT;
        Context context = c1Oq.A02;
        boolean zAreNotificationsEnabled = new C55322dd(context).A00.areNotificationsEnabled();
        return i >= 33 ? zAreNotificationsEnabled || AbstractC08530Ft.A00(context, "android.permission.POST_NOTIFICATIONS") == 0 : zAreNotificationsEnabled;
    }

    public final void A0A(StartupMarkerComplete startupMarkerComplete) {
        C30651Ow c30651Ow = (C30651Ow) this.A0G.get();
        if (c30651Ow != null) {
            ((Executor) this.A06.A00.get()).execute(new Runnable() { // from class: X.2dj
                public static final String __redex_internal_original_name = "AppStartSurfaceTTRCTracker$onStartupMarkerCompletion$1$1";
                public final /* synthetic */ C30651Ow A01;
                public final /* synthetic */ StartupMarkerComplete A02;

                public RunnableC55382dj(C30651Ow c30651Ow2, StartupMarkerComplete startupMarkerComplete2) {
                    c30651Ow = c30651Ow2;
                    startupMarkerComplete = startupMarkerComplete2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    C30651Ow c30651Ow2 = c30651Ow;
                    StartupMarkerComplete startupMarkerComplete2 = startupMarkerComplete;
                    AbstractC63122tM.A06(c30651Ow2, startupMarkerComplete2.A01, startupMarkerComplete2.A00);
                }
            });
        }
    }

    public final void A0B(PRELoggingEvent pRELoggingEvent) {
        C30651Ow c30651Ow = (C30651Ow) this.A0G.get();
        if (c30651Ow != null) {
            if ((pRELoggingEvent instanceof ActivityStart) || (pRELoggingEvent instanceof ActivityResume) || (pRELoggingEvent instanceof ActivityPause) || (pRELoggingEvent instanceof ActivityStop)) {
                List list = this.A0B;
                list.add(pRELoggingEvent);
                MarkerEditor markerEditorA07 = A07(c30651Ow);
                ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(AbstractC18140lj.A0Y(((PRELoggingEvent) it.next()).A01, "/activity", ""));
                }
                markerEditorA07.annotate("activities_path", (String[]) arrayList.toArray(new String[0]));
                markerEditorA07.markerEditingCompleted();
            }
        }
    }
}
