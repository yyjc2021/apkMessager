package p000X;

import android.content.Context;
import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.ActiveUserLoadEnd;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.ActiveUserLoadStart;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.quicklog.MarkerEditor;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.EnumSet;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1hH */
/* loaded from: classes2.dex */
public final class C36161hH {
    public C36211hM A02;
    public ScheduledFuture A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A08;
    public final FbUserSession A09;
    public final C0M4 A0A;
    public final C0M4 A0B;
    public final C0M4 A0D;
    public final C0M4 A0E;
    public final C0M4 A0F;
    public final C0M4 A0I;
    public final C36051h5 A0J;
    public final C4G2 A0K;
    public final C0M4 A0L;
    public final C0M4 A0N;
    public final C44D A0O;
    public final AbstractC882749i A0Q;
    public final C0M4 A0M = new C271818c(83206);
    public final C0M4 A0H = new C271818c(68311);
    public final C0M4 A0G = new C271818c(68423);
    public final C0M4 A0C = new C271818c(68262);
    public final C4GU A0P = new C63732ub(this, 2);
    public C36171hI A01 = C36171hI.A03;
    public long A00 = -1;
    public long A07 = 180000;

    public C36161hH(FbUserSession fbUserSession, Context context) {
        this.A09 = fbUserSession;
        C272118f.A01(99344);
        this.A0A = new C271918d(context, 66951);
        this.A0I = new C271818c(16426);
        Integer num = C1C7.A00;
        this.A0B = new C29931Lm(context, fbUserSession, 67406);
        this.A0E = new C29931Lm(context, fbUserSession, 66117);
        this.A0D = new C29931Lm(context, fbUserSession, 100807);
        this.A0L = new C29931Lm(context, fbUserSession, 67940);
        this.A0F = new C271818c(65608);
        this.A0N = new C271918d(context, 67046);
        this.A0Q = new AbstractC882749i() { // from class: X.1hJ
            public final /* synthetic */ FbUserSession A00;
            public final /* synthetic */ C36161hH A01;

            public C36181hJ(FbUserSession fbUserSession2, C36161hH this) {
                c36161hH = this;
                fbUserSession = fbUserSession2;
            }

            @Override // p000X.AbstractC882749i
            public void A00() {
                C36161hH c36161hH = c36161hH;
                ((AnonymousClass214) c36161hH.A0E.get()).A02("InboxActiveNowController", "PresenceListener onMqttConnected", C18N.A1Z());
                C31941Xh c31941Xh = (C31941Xh) c36161hH.A0B.get();
                synchronized (c31941Xh) {
                    if (C31941Xh.A00(c31941Xh).isMarkerOn(91358261, true)) {
                        MarkerEditor markerEditorWithMarker = C31941Xh.A00(c31941Xh).withMarker(91358261);
                        markerEditorWithMarker.annotate("mqtt_connect_end", true);
                        markerEditorWithMarker.point("mqtt_connect_end");
                        markerEditorWithMarker.markerEditingCompleted();
                    }
                }
                synchronized (((C21C) c36161hH.A0D.get()).A00) {
                }
            }

            @Override // p000X.AbstractC882749i
            public void A01() {
                C36161hH c36161hH = c36161hH;
                ((AnonymousClass214) c36161hH.A0E.get()).A02("InboxActiveNowController", "PresenceListener onMqttDisconnected", C18N.A1Z());
                C31941Xh c31941Xh = (C31941Xh) c36161hH.A0B.get();
                synchronized (c31941Xh) {
                    if (C31941Xh.A00(c31941Xh).isMarkerOn(91358261, true)) {
                        MarkerEditor markerEditorWithMarker = C31941Xh.A00(c31941Xh).withMarker(91358261);
                        markerEditorWithMarker.annotate("mqtt_disconnected", true);
                        markerEditorWithMarker.point("mqtt_disconnected");
                        markerEditorWithMarker.markerEditingCompleted();
                    }
                }
            }

            @Override // p000X.AbstractC882749i
            public void A02() {
                InterfaceC88924Cq interfaceC88924CqA01;
                long j;
                C36161hH c36161hH = c36161hH;
                C0M4 c0m4 = c36161hH.A0E;
                ((AnonymousClass214) c0m4.get()).A02("InboxActiveNowController", "PresenceListener onPresenceChanged", new Object[0]);
                synchronized (((C21C) c36161hH.A0D.get()).A00) {
                }
                C0M4 c0m42 = c36161hH.A0F;
                if (((DefaultPresenceManager) ((C46M) c0m42.get())).A01 == EnumC32091Xz.A06) {
                    C0M4 c0m43 = c36161hH.A0B;
                    ((C31941Xh) c0m43.get()).A06("received_full_active_ids", ((C46M) c0m42.get()).B3L().size());
                    C31941Xh c31941Xh = (C31941Xh) c0m43.get();
                    synchronized (c31941Xh) {
                        C31941Xh.A01(c31941Xh, "send_contacts_end", "send_contacts_end");
                    }
                } else {
                    if (((DefaultPresenceManager) ((C46M) c0m42.get())).A00 == EnumC32091Xz.A04) {
                        ((C31941Xh) c36161hH.A0B.get()).A06("received_partial_active_ids", ((C46M) c0m42.get()).B3L().size());
                        c36161hH.A0A.get();
                        interfaceC88924CqA01 = C1CO.A08();
                        j = 2342160054372806652L;
                    } else {
                        if (((C21G) c36161hH.A0G.get()).A02()) {
                            C31941Xh c31941Xh2 = (C31941Xh) c36161hH.A0B.get();
                            synchronized (c31941Xh2) {
                                if (((C21G) C273418w.A0D(c31941Xh2.A0B)).A02() && !c31941Xh2.A03) {
                                    c31941Xh2.A03 = true;
                                    C31941Xh.A01(c31941Xh2, "msys_contact_loading_start", "msys_contact_loading_start");
                                }
                            }
                            C36161hH.A02(c36161hH);
                        }
                        interfaceC88924CqA01 = C31991Xn.A01((C31991Xn) c36161hH.A0C.get());
                        j = 72340009620410245L;
                    }
                    if (!((MobileConfigUnsafeContext) interfaceC88924CqA01).Ac4(j)) {
                        return;
                    }
                }
                if (((DefaultPresenceManager) ((C46M) c0m42.get())).A00 == EnumC32091Xz.A03) {
                    ((AnonymousClass214) c0m4.get()).A02("InboxActiveNowController", "MQTT disconnected", new Object[0]);
                    c36161hH.A0J.AEA();
                    c36161hH.A04 = false;
                    return;
                }
                C36161hH.A02(c36161hH);
            }
        };
        EnumSet enumSetOf = EnumSet.of(EnumC36031h3.A09);
        if (enumSetOf == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        this.A0J = C36021h2.A02(enumSetOf, -1, true);
        this.A0K = new C4G2() { // from class: X.1hK
            public C36191hK() {
            }

            @Override // p000X.C4G2
            public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
                C36211hM c36211hM;
                C36161hH c36161hH = this.A00;
                ((AnonymousClass214) c36161hH.A0E.get()).A01("InboxActiveNowController", "ContactsLoaderCallback onLoadFailed", (Throwable) obj2);
                c36161hH.A04 = false;
                ((C31941Xh) c36161hH.A0B.get()).A03();
                if (!c36161hH.A05 || (c36211hM = c36161hH.A02) == null) {
                    return;
                }
                C36141hF c36141hF = c36211hM.A00;
                ((AnonymousClass214) c36141hF.A01.get()).A02("InboxActiveNowOnlyLoader", "InboxActiveNowController.Listener.onLoadFailed()", new Object[0]);
                ((C31941Xh) c36141hF.A02.get()).A03();
            }

            @Override // p000X.C4G2
            public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
                C36161hH c36161hH = this.A00;
                ((AnonymousClass214) c36161hH.A0E.get()).A02("InboxActiveNowController", "ContactsLoaderCallback onLoadSucceeded", new Object[0]);
                c36161hH.A04 = false;
            }

            @Override // p000X.C4G2
            public /* bridge */ /* synthetic */ void CD3(ListenableFuture listenableFuture, Object obj) {
                C36161hH c36161hH = this.A00;
                ((AnonymousClass214) c36161hH.A0E.get()).A02("InboxActiveNowController", "ContactsLoaderCallback onLoadingAsync", new Object[0]);
                c36161hH.A04 = true;
                C31941Xh c31941Xh = (C31941Xh) c36161hH.A0B.get();
                int size = ((C46M) c36161hH.A0F.get()).B3L().size();
                synchronized (c31941Xh) {
                    C31941Xh.A02(c31941Xh, "load_active_users_start", new String[0], size);
                }
                C1ON.A00().Cjl(new ActiveUserLoadStart());
            }

            /* JADX WARN: Removed duplicated region for block: B:54:0x00ab A[Catch: all -> 0x00f7, DONT_GENERATE, TryCatch #0 {all -> 0x00f7, blocks: (B:38:0x001e, B:40:0x0022, B:41:0x002a, B:42:0x005d, B:43:0x005e, B:45:0x0061, B:47:0x0065, B:48:0x006e, B:50:0x0097, B:51:0x009b, B:52:0x00a0, B:53:0x00aa, B:54:0x00ab, B:56:0x00ad, B:58:0x00cc, B:60:0x00d0, B:61:0x00e3), top: B:69:0x001e }] */
            @Override // p000X.C4G2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* bridge */ /* synthetic */ void CHR(Object obj, Object obj2) {
                AnonymousClass214 anonymousClass214;
                String str;
                int i;
                AnonymousClass214 anonymousClass2142;
                String str2;
                C36061h6 c36061h6 = (C36061h6) obj2;
                C36161hH c36161hH = this.A00;
                C0M4 c0m4 = c36161hH.A0E;
                ((AnonymousClass214) c0m4.get()).A02("InboxActiveNowController", "ContactsLoaderCallback onNewResult", new Object[0]);
                C02M.A05("ANL:InboxActiveNowController:updateRows", -1554252882);
                try {
                    C36171hI c36171hI = c36061h6.A00;
                    if (c36171hI == null) {
                        anonymousClass2142 = (AnonymousClass214) c0m4.get();
                        str2 = "shouldSkipResult() skip upon null result";
                    } else if (c36171hI == c36161hH.A01) {
                        anonymousClass2142 = (AnonymousClass214) c0m4.get();
                        str2 = "shouldSkipResult() skip upon cached result";
                    } else {
                        C31941Xh c31941Xh = (C31941Xh) c36161hH.A0B.get();
                        ImmutableList immutableList = c36171hI.A00;
                        c31941Xh.A04(immutableList.size());
                        C1ON.A00().Cjl(new ActiveUserLoadEnd());
                        boolean zEquals = c36171hI.equals(c36161hH.A01);
                        Object obj3 = c0m4.get();
                        if (zEquals) {
                            anonymousClass214 = (AnonymousClass214) obj3;
                            str = "updateContacts() skipped, no change";
                        } else {
                            ((AnonymousClass214) obj3).A02("InboxActiveNowController", "updateContacts() updating with %d contacts", Integer.valueOf(immutableList.size()));
                            c36161hH.A01 = c36171hI;
                            c36161hH.A00 = SystemClock.elapsedRealtime();
                            if (c36161hH.A05 && c36161hH.A02 != null) {
                                ((AnonymousClass214) c0m4.get()).A02("InboxActiveNowController", "updateContacts() updating thread list", new Object[0]);
                                c36161hH.A02.A00();
                                synchronized (((C21C) c36161hH.A0D.get()).A00) {
                                }
                                i = 242706171;
                                C02M.A00(i);
                            }
                            anonymousClass214 = (AnonymousClass214) c0m4.get();
                            str = "updateContacts() NOT updating thread list";
                        }
                        anonymousClass214.A02("InboxActiveNowController", str, new Object[0]);
                        synchronized (((C21C) c36161hH.A0D.get()).A00) {
                        }
                    }
                    anonymousClass2142.A02("InboxActiveNowController", str2, new Object[0]);
                    ((AnonymousClass214) c0m4.get()).A02("InboxActiveNowController", "updateRows() locally ranked online contacts are null or already being surfaced", new Object[0]);
                    ((C31941Xh) c36161hH.A0B.get()).A04(0);
                    C1ON.A00().Cjl(new ActiveUserLoadEnd());
                    synchronized (((C21C) c36161hH.A0D.get()).A00) {
                    }
                    i = 1062904859;
                    C02M.A00(i);
                } catch (Throwable th) {
                    C02M.A00(1203257157);
                    throw th;
                }
            }
        };
        this.A0O = new C63562uH(this, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(C36161hH c36161hH) {
        String str;
        if (((C46M) c36161hH.A0F.get()).BZJ() || c36161hH.A06) {
            boolean zAc4 = ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c36161hH.A0C.get())).Ac4(72340009620082564L);
            str = "not visible";
            boolean z = c36161hH.A05;
            if (zAc4) {
                if (z) {
                    c36161hH.A03(true, "viewport");
                    if (c36161hH.A08 && c36161hH.A03 == null) {
                        c36161hH.A03 = ((ScheduledExecutorService) c36161hH.A0I.get()).schedule(new Runnable() { // from class: X.27k
                            public static final String __redex_internal_original_name = "InboxActiveNowController$5";

                            public RunnableC475827k() {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                C36161hH c36161hH2 = this.A00;
                                ((AnonymousClass214) c36161hH2.A0E.get()).A02("InboxActiveNowController", "Cancel timer", C18N.A1Z());
                                c36161hH2.A03 = null;
                                C36161hH.A00(c36161hH2);
                            }
                        }, 1L, TimeUnit.MINUTES);
                        return;
                    }
                    return;
                }
            } else if (z) {
                z = c36161hH.A06;
                if (z) {
                }
            }
        } else {
            str = "mobile availability disabled";
        }
        c36161hH.A03(false, str);
        synchronized (((C21C) c36161hH.A0D.get()).A00) {
        }
    }

    public static void A01(C36161hH c36161hH) {
        C36211hM c36211hM;
        c36161hH.A07 = (int) ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c36161hH.A0C.get())).AxI(72621484592333452L);
        if (((C46M) c36161hH.A0F.get()).BZJ()) {
            long j = c36161hH.A00;
            if (j == -1 || SystemClock.elapsedRealtime() - j <= c36161hH.A07) {
                return;
            }
        }
        c36161hH.A00 = -1L;
        c36161hH.A01 = C36171hI.A03;
        if (!c36161hH.A05 || (c36211hM = c36161hH.A02) == null) {
            return;
        }
        c36211hM.A00();
    }

    public static void A02(C36161hH c36161hH) {
        AnonymousClass214 anonymousClass214;
        String str;
        if (!c36161hH.A04) {
            if (((DefaultPresenceManager) ((C46M) c36161hH.A0F.get())).A01 != EnumC32091Xz.A06) {
                c36161hH.A0H.get();
                c36161hH.A0A.get();
                C24750yX.A0G(c36161hH.A09, 0);
                if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342160054372806652L)) {
                    anonymousClass214 = (AnonymousClass214) c36161hH.A0E.get();
                    str = "maybeLoadData() waiting for full presence";
                }
            }
            synchronized (((C21C) c36161hH.A0D.get()).A00) {
            }
            if (c36161hH.A04) {
                return;
            }
            ((AnonymousClass214) c36161hH.A0E.get()).A02("InboxActiveNowController", "maybeLoadData() starting to load contacts", new Object[0]);
            c36161hH.A0J.A0A();
            return;
        }
        anonymousClass214 = (AnonymousClass214) c36161hH.A0E.get();
        str = "maybeLoadData() load in progress";
        anonymousClass214.A02("InboxActiveNowController", str, new Object[0]);
    }

    private void A03(boolean z, String str) {
        C36211hM c36211hM;
        ((AnonymousClass214) this.A0E.get()).A02("InboxActiveNowController", "setTrackTopActiveFriends(%s, %s)", Boolean.valueOf(z), str);
        if (this.A08 != z) {
            Object obj = this.A0L.get();
            C26I c26i = (C26I) obj;
            C26J c26j = C26J.A02;
            synchronized (obj) {
                if (z) {
                    c26i.A02.put(c26j, new C26K(null, 1, null));
                } else {
                    C26K c26k = (C26K) c26i.A02.get(c26j);
                    if (c26k != null) {
                        c26k.A02 = true;
                    }
                }
            }
            this.A08 = z;
            C36051h5 c36051h5 = this.A0J;
            if (z) {
                c36051h5.A01 = this.A0K;
                c36051h5.A06 = true;
                C0M4 c0m4 = this.A0F;
                ((C46M) c0m4.get()).A7L(this.A0Q);
                ((C46M) c0m4.get()).A64(this);
                A02(this);
                return;
            }
            c36051h5.AEA();
            this.A04 = false;
            c36051h5.A01 = null;
            c36051h5.A06 = false;
            C0M4 c0m42 = this.A0F;
            ((C46M) c0m42.get()).CpP(this.A0Q);
            ((C46M) c0m42.get()).Col(this);
            ScheduledFuture scheduledFuture = this.A03;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            this.A03 = null;
            if (!this.A05 || (c36211hM = this.A02) == null) {
                return;
            }
            c36211hM.A00();
        }
    }

    public void A04(boolean z) {
        ((AnonymousClass214) this.A0E.get()).A02("InboxActiveNowController", "setIsResumed(%s)", Boolean.valueOf(z));
        this.A05 = z;
        C31951Xi c31951Xi = (C31951Xi) this.A0M.get();
        C4GU c4gu = this.A0P;
        if (z) {
            c31951Xi.A04(c4gu);
            ((AnonymousClass266) this.A0N.get()).A01(this.A09, this.A0O);
        } else {
            c31951Xi.A05(c4gu);
            ((AnonymousClass266) this.A0N.get()).A00();
        }
        A01(this);
        A00(this);
    }
}
