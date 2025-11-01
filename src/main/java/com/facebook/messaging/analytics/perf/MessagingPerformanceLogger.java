package com.facebook.messaging.analytics.perf;

import android.content.Intent;
import android.os.Looper;
import android.os.MessageQueue;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.classmarkers.ClassMarkerLoader;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.common.util.TriState;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.responsiveness.touch.loom.MessengerTouchResponsivenessLoomTracer;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.ExecutionLogger;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.perf.startupstatemachine.StartupStateMachine;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.xapp.messaging.threadpre.tltv.logger.ThreadPRETltvLogger;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p000X.AbstractC066207a;
import p000X.AbstractC08610Ge;
import p000X.AbstractC09700Me;
import p000X.AbstractC10760Rg;
import p000X.AbstractC11170Te;
import p000X.AbstractC12100Xa;
import p000X.AbstractC14420dZ;
import p000X.AbstractC165597oP;
import p000X.AbstractC181188fn;
import p000X.AbstractC181198fo;
import p000X.AbstractC272018e;
import p000X.AbstractC83883v5;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.AnonymousClass033;
import p000X.AnonymousClass066;
import p000X.AnonymousClass177;
import p000X.C066307b;
import p000X.C07260Aa;
import p000X.C08630Gg;
import p000X.C0CN;
import p000X.C0G8;
import p000X.C0Js;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0SI;
import p000X.C0zv;
import p000X.C102004pY;
import p000X.C102084ph;
import p000X.C102184ps;
import p000X.C102424qM;
import p000X.C126565xc;
import p000X.C126865yN;
import p000X.C140016gu;
import p000X.C141046ik;
import p000X.C141056il;
import p000X.C141546jk;
import p000X.C14370dU;
import p000X.C16G;
import p000X.C18N;
import p000X.C18O;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1CI;
import p000X.C1CO;
import p000X.C1GG;
import p000X.C1GH;
import p000X.C1GO;
import p000X.C1IR;
import p000X.C1IT;
import p000X.C1SK;
import p000X.C1VI;
import p000X.C1cU;
import p000X.C22370AkW;
import p000X.C24750yX;
import p000X.C25140zx;
import p000X.C25150zy;
import p000X.C25160zz;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27881Bj;
import p000X.C29321Iv;
import p000X.C2M9;
import p000X.C31461Sv;
import p000X.C32q;
import p000X.C34871er;
import p000X.C35311fl;
import p000X.C37811kF;
import p000X.C49m;
import p000X.C4D5;
import p000X.C4DQ;
import p000X.C4KQ;
import p000X.C51832Rj;
import p000X.C51842Rk;
import p000X.C54182bI;
import p000X.C5KG;
import p000X.C62462sG;
import p000X.C65212xN;
import p000X.C8Ud;
import p000X.C94234b2;
import p000X.C94784cC;
import p000X.C94794cD;
import p000X.EnumC40731qI;
import p000X.InterfaceC163457kU;
import p000X.InterfaceC17960lN;
import p000X.InterfaceC22329Ajq;
import p000X.InterfaceC90234Iy;
import p000X.OT2;

/* loaded from: classes2.dex */
public final class MessagingPerformanceLogger {
    public int A00;
    public long A01;
    public C37811kF A02;
    public Runnable A03;
    public Runnable A04;
    public boolean A07;
    public volatile boolean A0a;
    public volatile boolean A0b;
    public volatile boolean A0c;
    public volatile boolean A0d;
    public volatile boolean A0e;
    public static final int[] A0h = {344075179, 5515119};
    public static final int[] A0f = {5505027, 5537534, 5505028, 5505026, 5505175};
    public static final int[] A0g = {5505027, 5537534};
    public final C273418w A0U = C273518x.A00(16494);
    public final C273418w A09 = C273518x.A00(16424);
    public final C273418w A0A = C273518x.A00(147528);
    public final C273418w A0C = C273518x.A00(65725);
    public final C273418w A0H = C273518x.A00(131200);
    public final C273418w A0Q = C273518x.A00(68411);
    public final C273418w A0S = C273518x.A00(65750);
    public final C273418w A0I = C273318u.A00(66914);
    public final C273418w A0X = C273518x.A00(16604);
    public final C273418w A0G = C273518x.A00(100543);
    public final C273418w A0W = C273518x.A00(66915);
    public final C273418w A0V = C273318u.A00(66636);
    public final C273418w A0R = C273518x.A00(67031);
    public final C273418w A0K = C273518x.A00(99713);
    public final C273418w A0N = C273518x.A00(16431);
    public final C273418w A0J = C273518x.A00(68223);
    public final C273418w A0Y = C273518x.A00(66917);
    public final C273418w A0M = C273518x.A00(67466);
    public final C273418w A0F = C273518x.A00(67424);
    public final C273418w A0E = C273518x.A00(67425);
    public final C273418w A0L = C273518x.A00(66916);
    public final C273418w A0T = C273518x.A00(67819);
    public final C273418w A0D = C273518x.A00(67665);
    public final C273418w A0B = C273518x.A00(67767);
    public final AtomicInteger A0P = new AtomicInteger();
    public final Runnable A0Z = new Runnable() { // from class: X.1GD
        public static final String __redex_internal_original_name = "MessagingPerformanceLogger$scheduleEndLogOnUiIdleRunnable$1";

        public C1GD() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            MessagingPerformanceLogger messagingPerformanceLogger = this.A00;
            C0M4 c0m4 = messagingPerformanceLogger.A09.A00;
            ((C1CI) c0m4.get()).A01();
            if (messagingPerformanceLogger.A03 != null) {
                ((C1CI) c0m4.get()).A05(messagingPerformanceLogger.A03);
            }
            Looper.myQueue().addIdleHandler(messagingPerformanceLogger.A08);
            messagingPerformanceLogger.A07 = true;
        }
    };
    public final C49m A0O = new C62462sG(this, 0);
    public final MessageQueue.IdleHandler A08 = new C1GG(this);
    public Set A06 = new HashSet();
    public Set A05 = new HashSet();

    @NeverInline
    public static long A00(MessagingPerformanceLogger messagingPerformanceLogger) {
        return A02(messagingPerformanceLogger).now();
    }

    public static final C29321Iv A01(MessagingPerformanceLogger messagingPerformanceLogger) {
        return (C29321Iv) messagingPerformanceLogger.A0R.A00.get();
    }

    public static final C0Js A02(MessagingPerformanceLogger messagingPerformanceLogger) {
        return (C0Js) messagingPerformanceLogger.A0S.A00.get();
    }

    public static final C102184ps A03(MessagingPerformanceLogger messagingPerformanceLogger) {
        return (C102184ps) messagingPerformanceLogger.A0W.A00.get();
    }

    public static final C94784cC A04(MessagingPerformanceLogger messagingPerformanceLogger) {
        return (C94784cC) messagingPerformanceLogger.A0Y.A00.get();
    }

    public static C32q A05(Object obj, Map map) {
        C32q c32q = (C32q) map.get(obj);
        return c32q == null ? new C32q(ImmutableList.m410of()) : c32q;
    }

    @NeverInline
    public static final C1VI A06(MessagingPerformanceLogger messagingPerformanceLogger) {
        return (C1VI) messagingPerformanceLogger.A0T.A00.get();
    }

    private final C1cU A07() {
        return (C1cU) this.A0Q.A00.get();
    }

    public static final StartupStateMachine A08(MessagingPerformanceLogger messagingPerformanceLogger) {
        return (StartupStateMachine) messagingPerformanceLogger.A0X.A00.get();
    }

    public static final QuickPerformanceLogger A09(MessagingPerformanceLogger messagingPerformanceLogger) {
        return (QuickPerformanceLogger) messagingPerformanceLogger.A0U.A00.get();
    }

    public static String A0A(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "not_preloaded";
            case 1:
                return "preloaded";
            case 2:
                return "prerendered";
            case 3:
                return "reused";
            default:
                return "reentered";
        }
    }

    private final void A0B(int i) {
        MarkerEditor markerEditorWithMarker = A09(this).withMarker(i);
        markerEditorWithMarker.annotate("cm_has_joined_chats", ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323938585695163L));
        markerEditorWithMarker.annotate("cm_bumped_threads", true);
        C0M4 c0m4 = this.A0F.A00;
        c0m4.get();
        markerEditorWithMarker.annotate("slimsys", true);
        c0m4.get();
        markerEditorWithMarker.annotate("skip_slimsys_in_memory", true);
        markerEditorWithMarker.markerEditingCompleted();
    }

    public static final void A0C(FbUserSession fbUserSession, MessagingPerformanceLogger messagingPerformanceLogger, String str) {
        if (messagingPerformanceLogger.A0u() || messagingPerformanceLogger.A0t() || A0N(messagingPerformanceLogger)) {
            A0K(messagingPerformanceLogger, "destination", str, A0f);
            A0E(fbUserSession, messagingPerformanceLogger, str, (short) 2);
            A0D(fbUserSession, messagingPerformanceLogger, str, (short) 2);
            messagingPerformanceLogger.A0Y(fbUserSession, str, (short) 5);
        }
    }

    public static final void A0D(FbUserSession fbUserSession, MessagingPerformanceLogger messagingPerformanceLogger, String str, short s) {
        if (messagingPerformanceLogger.A0e) {
            A09(messagingPerformanceLogger).markerAnnotate(5505028, "mainactivity_closed", true);
        }
        messagingPerformanceLogger.A0e = false;
        if (messagingPerformanceLogger.A0u()) {
            StartupStateMachine startupStateMachineA08 = A08(messagingPerformanceLogger);
            synchronized (startupStateMachineA08) {
                startupStateMachineA08.A02 = 1;
            }
            messagingPerformanceLogger.A0B(5505028);
            A0H(messagingPerformanceLogger, 5505028);
            A09(messagingPerformanceLogger).markerEnd(5505028, s);
            A06(messagingPerformanceLogger).A03(str, A02(messagingPerformanceLogger).now(), s);
            messagingPerformanceLogger.A07().A05(C0RG.A0C);
            ((C102004pY) messagingPerformanceLogger.A0G.A00.get()).A01(5505028);
            A01(messagingPerformanceLogger).A05(5505028, (short) 2);
            ((C102084ph) messagingPerformanceLogger.A0K.A00.get()).A00(fbUserSession);
            ((MessengerTouchResponsivenessLoomTracer) messagingPerformanceLogger.A0M.A00.get()).A00(str, "luke_warm_start");
        }
        messagingPerformanceLogger.A0a = false;
    }

    public static final void A0E(FbUserSession fbUserSession, MessagingPerformanceLogger messagingPerformanceLogger, String str, short s) {
        if (A0N(messagingPerformanceLogger)) {
            A08(messagingPerformanceLogger).A02();
            messagingPerformanceLogger.A0B(5505026);
            A09(messagingPerformanceLogger).markerEnd(5505026, s);
            A06(messagingPerformanceLogger).A04(str, A00(messagingPerformanceLogger), s);
            messagingPerformanceLogger.A07().A05(C0RG.A0N);
            ((C102004pY) C273418w.A0D(messagingPerformanceLogger.A0G)).A01(5505026);
            A01(messagingPerformanceLogger).A05(5505026, (short) 2);
            ((C102084ph) C273418w.A0D(messagingPerformanceLogger.A0K)).A00(fbUserSession);
            ((MessengerTouchResponsivenessLoomTracer) C273418w.A0D(messagingPerformanceLogger.A0M)).A00(str, "warm_start");
        }
    }

    public static final void A0F(MessagingPerformanceLogger messagingPerformanceLogger) {
        messagingPerformanceLogger.A0V.A00.get();
    }

    public static final void A0G(MessagingPerformanceLogger messagingPerformanceLogger) {
        if (messagingPerformanceLogger.A07) {
            return;
        }
        ((C1CI) messagingPerformanceLogger.A09.A00.get()).A06(messagingPerformanceLogger.A0Z);
    }

    @NeverInline
    public static final void A0H(MessagingPerformanceLogger messagingPerformanceLogger, int i) {
        MarkerEditor markerEditorWithMarker = A09(messagingPerformanceLogger).withMarker(i);
        markerEditorWithMarker.annotate("bsdColdStartMode", BackgroundStartupDetector._coldStartMode);
        markerEditorWithMarker.annotate("bsdIsBackground", BackgroundStartupDetector.Companion.A07());
        markerEditorWithMarker.markerEditingCompleted();
    }

    public static final void A0I(MessagingPerformanceLogger messagingPerformanceLogger, int i) {
        MarkerEditor markerEditorWithMarker = A09(messagingPerformanceLogger).withMarker(i);
        C0M4 c0m4 = messagingPerformanceLogger.A0J.A00;
        markerEditorWithMarker.annotate("first_activity", String.valueOf(((C27881Bj) c0m4.get()).A04));
        Intent intent = ((C27881Bj) c0m4.get()).A03;
        markerEditorWithMarker.annotate("first_intent_action", String.valueOf(intent != null ? intent.getAction() : null));
        markerEditorWithMarker.annotate("first_intent_component", String.valueOf(intent != null ? intent.getComponent() : null));
        markerEditorWithMarker.annotate("cold_start_mode", String.valueOf(((C27881Bj) c0m4.get()).A00));
        markerEditorWithMarker.annotate("startup_in_bg", String.valueOf(((C27881Bj) c0m4.get()).A05));
        markerEditorWithMarker.point("highpri_init_begin", ((C27881Bj) c0m4.get()).A01);
        markerEditorWithMarker.point("highpri_init_end", ((C27881Bj) c0m4.get()).A02);
        markerEditorWithMarker.markerEditingCompleted();
    }

    public static final void A0J(MessagingPerformanceLogger messagingPerformanceLogger, String str, String str2) {
        int iHashCode = str.hashCode();
        C14370dU c14370dU = new C14370dU();
        c14370dU.AVm();
        MessagingInteractionStateManager messagingInteractionStateManager = (MessagingInteractionStateManager) C273418w.A0D(messagingPerformanceLogger.A0I);
        long jA00 = A00(messagingPerformanceLogger);
        MessagingInteractionStateManager.A00(messagingInteractionStateManager, 5505034, iHashCode);
        messagingInteractionStateManager.A01.markerStartForLegacy(5505034, iHashCode, jA00, TimeUnit.MILLISECONDS, c14370dU);
        A09(messagingPerformanceLogger).markerAnnotate(5505034, iHashCode, Property.SYMBOL_Z_ORDER_SOURCE, str2);
        if (messagingPerformanceLogger.A0t()) {
            A09(messagingPerformanceLogger).markerStart(5505175);
            A09(messagingPerformanceLogger).markerAnnotate(5505175, iHashCode, Property.SYMBOL_Z_ORDER_SOURCE, str2);
        }
        messagingPerformanceLogger.A00 = iHashCode;
        A0G(messagingPerformanceLogger);
    }

    public static final void A0K(MessagingPerformanceLogger messagingPerformanceLogger, String str, String str2, int[] iArr) {
        for (int i : iArr) {
            if (A09(messagingPerformanceLogger).isMarkerOn(i)) {
                A09(messagingPerformanceLogger).markerAnnotate(i, str, str2);
            }
        }
    }

    public static final void A0L(MessagingPerformanceLogger messagingPerformanceLogger, short s) {
        int i;
        messagingPerformanceLogger.A0e = false;
        messagingPerformanceLogger.A0b = false;
        A01(messagingPerformanceLogger).A05(5505027, s);
        ((C1SK) C273418w.A0D(messagingPerformanceLogger.A0B)).A01(messagingPerformanceLogger.A0O);
        if (s == 5) {
            AbstractC11170Te.A02("msgr_cold_start_to_cached_content", 1213081525);
            i = -142548397;
        } else {
            AbstractC11170Te.A02("msgr_cold_start_incomplete", -757475792);
            i = -805089662;
        }
        AbstractC11170Te.A00(i);
    }

    private final void A0M(EnumC40731qI enumC40731qI, int i) throws ClassNotFoundException {
        QuickPerformanceLogger quickPerformanceLoggerA09;
        Integer num;
        String strA0b;
        ClassMarkerLoader.loadIsMessengerStartToInboxFinishMarker();
        A09(this).markerAnnotate(i, "destination", "threadlist");
        C37811kF c37811kF = this.A02;
        if (A09(this).isMarkerOn(i) && c37811kF != null) {
            QuickPerformanceLogger quickPerformanceLoggerA092 = A09(this);
            C34871er c34871er = c37811kF.A00;
            CallerContext callerContext = C34871er.A1R;
            C35311fl c35311fl = c34871er.A0K;
            if (c35311fl == null) {
                C24750yX.A0O("inboxItemTypeLoggingHelper");
            } else {
                AnonymousClass033 anonymousClass033 = c35311fl.A00;
                if (anonymousClass033.A01() <= 0) {
                    c35311fl.A01.A08();
                    strA0b = "{}";
                } else {
                    C066307b c066307bA09 = AbstractC066207a.A09(0, anonymousClass033.A01());
                    ArrayList arrayListA1R = AnonymousClass177.A1R(c066307bA09);
                    Iterator it = c066307bA09.iterator();
                    while (it.hasNext()) {
                        arrayListA1R.add(anonymousClass033.A05(((AbstractC09700Me) it).A00()));
                    }
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    for (Object obj : arrayListA1R) {
                        Object c0cn = linkedHashMapA10.get(obj);
                        if (c0cn == null && !linkedHashMapA10.containsKey(obj)) {
                            c0cn = new C0CN();
                        }
                        C0CN c0cn2 = (C0CN) c0cn;
                        c0cn2.element++;
                        linkedHashMapA10.put(obj, c0cn2);
                    }
                    Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                    while (itA10.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                        C24750yX.A0K(entryA13, "null cannot be cast to non-null type kotlin.collections.MutableMap.MutableEntry<K of kotlin.collections.GroupingKt__GroupingJVMKt.mapValuesInPlace, R of kotlin.collections.GroupingKt__GroupingJVMKt.mapValuesInPlace>");
                        if (!(entryA13 instanceof C0SI) || (entryA13 instanceof C16G)) {
                            entryA13.setValue(Integer.valueOf(((C0CN) entryA13.getValue()).element));
                        } else {
                            C07260Aa.A05(entryA13, "kotlin.collections.MutableMap.MutableEntry");
                        }
                    }
                    Map mapA02 = C07260Aa.A02(linkedHashMapA10);
                    strA0b = AbstractC12100Xa.A0b(", ", "{", "}", mapA02.keySet(), new C22370AkW(mapA02, 46), -1);
                    c35311fl.A01.A08();
                }
                quickPerformanceLoggerA092.markerAnnotate(i, "thread_list_types", strA0b);
            }
            throw C0RU.createAndThrow();
        }
        if (EnumC40731qI.A03 == enumC40731qI) {
            quickPerformanceLoggerA09 = A09(this);
            num = C0RG.A01;
        } else {
            if (EnumC40731qI.A02 != enumC40731qI) {
                return;
            }
            quickPerformanceLoggerA09 = A09(this);
            num = C0RG.A0C;
        }
        quickPerformanceLoggerA09.markerAnnotate(i, "navigation_surface", AbstractC83883v5.A00(num));
    }

    public static final boolean A0N(MessagingPerformanceLogger messagingPerformanceLogger) {
        int i;
        StartupStateMachine startupStateMachineA08 = A08(messagingPerformanceLogger);
        synchronized (startupStateMachineA08) {
            i = startupStateMachineA08.A03;
        }
        return i == 3;
    }

    public final void A0O() {
        int[] iArr = A0f;
        int i = 0;
        do {
            A09(this).markerDrop(iArr[i]);
            A06(this).A02("", A00(this), (short) 216);
            A06(this).A03("", A00(this), (short) 216);
            A06(this).A04("", A00(this), (short) 216);
            i++;
        } while (i < 5);
    }

    public final void A0P(int i, int i2) {
        C1cU c1cUA07 = A07();
        Integer num = C0RG.A01;
        if (c1cUA07.A03(num) != 0) {
            A09(this).markerAnnotate(i, i2, "time_since_cold_startup", String.valueOf(A07().A03(num)));
        }
        C1cU c1cUA072 = A07();
        Integer num2 = C0RG.A0C;
        if (c1cUA072.A03(num2) != 0) {
            A09(this).markerAnnotate(i, i2, "time_since_lukewarm_startup", String.valueOf(A07().A03(num2)));
        }
        C1cU c1cUA073 = A07();
        Integer num3 = C0RG.A0N;
        if (c1cUA073.A03(num3) != 0) {
            A09(this).markerAnnotate(i, i2, "time_since_warm_startup", String.valueOf(A07().A03(num3)));
        }
    }

    public final void A0Q(int i, int i2, String str) {
        if (A09(this).isMarkerOn(i, i2)) {
            return;
        }
        A09(this).markerStart(i, i2);
        A09(this).markerAnnotate(i, i2, "starting_location", str);
    }

    public final void A0R(int i, int i2, short s) {
        A09(this).markerPoint(i, i2, String.valueOf((int) s));
    }

    public final void A0S(int i, String str) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        A04(this).A04(C1BN.A06(interfaceC90234Iy), str, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0T(FbUserSession fbUserSession, ThreadKey threadKey, EnumC40731qI enumC40731qI, ImmutableList immutableList, String str) throws ClassNotFoundException {
        Integer num;
        QuickPerformanceLogger quickPerformanceLoggerA01;
        String str2;
        C4D5 c4d5A00;
        int iHashCode;
        long jMax;
        String str3;
        ImmutableList immutableListM410of = immutableList;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(threadKey, 1);
        int iHashCode2 = threadKey.A0z().hashCode();
        if (A0u() || A0t() || A0N(this)) {
            ClassMarkerLoader.loadMessengerStartToThreadFinishMarker();
            int[] iArr = A0f;
            A0K(this, "destination", "threadview", iArr);
            if (EnumC40731qI.A03 == enumC40731qI) {
                num = C0RG.A01;
            } else {
                if (EnumC40731qI.A02 == enumC40731qI) {
                    num = C0RG.A0C;
                }
                if (!A0u()) {
                    A0D(fbUserSession, this, "threadview", (short) 2);
                } else if (A0N(this)) {
                    A0E(fbUserSession, this, "threadview", (short) 2);
                } else if (A0t()) {
                    A0Y(fbUserSession, "threadview", (short) 5);
                }
            }
            A0K(this, "navigation_surface", AbstractC83883v5.A00(num), iArr);
            if (!A0u()) {
            }
        }
        if (str != null) {
            A09(this).markerAnnotate(5505034, iHashCode2, "row_view_types", str);
            A09(this).markerAnnotate(5505175, iHashCode2, "row_view_types", str);
        }
        ((MessagingInteractionStateManager) this.A0I.A00.get()).A01(5505034, iHashCode2, (short) 5);
        C94784cC c94784cCA04 = A04(this);
        if (!threadKey.A19()) {
            C126565xc c126565xc = (C126565xc) AbstractC272018e.A05(100098);
            if (C126565xc.A00(threadKey, c126565xc) || C126565xc.A00(threadKey, c126565xc)) {
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342162906234044203L)) {
                    C4DQ c4dqA00 = C94784cC.A00(c94784cCA04);
                    String strA0A = A0A(c94784cCA04.A00);
                    int iHashCode3 = threadKey.A0z().hashCode();
                    C4D5 c4d5A002 = C4DQ.A00(c4dqA00, iHashCode3);
                    if (c4d5A002 != null) {
                        if (EnumC40731qI.A03 != enumC40731qI) {
                            str3 = EnumC40731qI.A02 == enumC40731qI ? "bubbles" : "chat_heads";
                            if (str != null) {
                                c4d5A002.Bia("row_view_types", str);
                            }
                            c4d5A002.Bia("threadview_optimization_state", strA0A);
                            if (immutableList != null) {
                                c4d5A002.BiY(AbstractC93724aA.A00(1452), immutableListM410of.size());
                            }
                            c4d5A00 = C4DQ.A00(c4dqA00, iHashCode3);
                            if (c4d5A00 != null) {
                                c4d5A00.markerPoint("message_list_drawn");
                            }
                            c4d5A002.Bib("mailbox_sync_complete", c4dqA00.A01);
                            if (immutableList == null) {
                                immutableListM410of = ImmutableList.m410of();
                                C24750yX.A0C(immutableListM410of);
                            }
                            iHashCode = threadKey.A0z().hashCode();
                            if (c4dqA00.A03(iHashCode)) {
                                C0M4 c0m4 = c4dqA00.A0A.A00;
                                c0m4.get();
                                Map map = C141046ik.A00;
                                Integer numValueOf = Integer.valueOf(iHashCode);
                                C32q c32q = (C32q) map.get(numValueOf);
                                if (c32q == null) {
                                    c32q = new C32q(ImmutableList.m410of());
                                }
                                c4d5A002.Bib("is_dolphin", c32q.A01);
                                C141546jk c141546jk = (C141546jk) c4dqA00.A06.A00.get();
                                synchronized (c141546jk) {
                                    if (c141546jk.A00 == -1) {
                                        c141546jk.A00();
                                    }
                                    jMax = Math.max(0L, ((InterfaceC17960lN) c141546jk.A02.A00.get()).now() - c141546jk.A00);
                                }
                                if (C4DQ.A02(c4dqA00, threadKey)) {
                                    c0m4.get();
                                    C32q c32q2 = (C32q) map.get(numValueOf);
                                    if (c32q2 == null) {
                                        c32q2 = new C32q(ImmutableList.m410of());
                                    }
                                    if (c32q2.A02) {
                                        c0m4.get();
                                        C32q c32qA05 = A05(numValueOf, map);
                                        c32qA05.A00 = immutableListM410of;
                                        map.put(numValueOf, c32qA05);
                                        c4d5A002.AD1(jMax, "thread_view", c4dqA00.A01, C273418w.A01(c4dqA00.A07));
                                    } else {
                                        C4D5 c4d5A003 = C4DQ.A00(c4dqA00, iHashCode);
                                        if (c4d5A003 != null) {
                                            c4d5A003.markerPoint("network_content_render");
                                        }
                                        if (c4dqA00.A01) {
                                            c0m4.get();
                                            C32q c32qA052 = A05(numValueOf, map);
                                            if (immutableListM410of.size() == c32qA052.A00.size()) {
                                                int size = immutableListM410of.size();
                                                for (int i = 0; i < size; i++) {
                                                    InterfaceC22329Ajq interfaceC22329Ajq = (InterfaceC22329Ajq) immutableListM410of.get(i);
                                                    E e = c32qA052.A00.get(i);
                                                    C24750yX.A0C(e);
                                                    if (!interfaceC22329Ajq.Bar((InterfaceC22329Ajq) e)) {
                                                        c32qA052.A03 = true;
                                                        map.put(numValueOf, c32qA052);
                                                        break;
                                                    }
                                                }
                                                c0m4.get();
                                                c4d5A002.BlB("thread_view", A05(numValueOf, map).A03);
                                            } else {
                                                c32qA052.A03 = true;
                                                map.put(numValueOf, c32qA052);
                                                c0m4.get();
                                                c4d5A002.BlB("thread_view", A05(numValueOf, map).A03);
                                            }
                                        }
                                    }
                                    if (!c4dqA00.A03(iHashCode)) {
                                    }
                                } else {
                                    c4d5A002.AD1(jMax, "thread_view", true, ((C0Js) c4dqA00.A07.A00.get()).now());
                                }
                                C4DQ.A01(c4dqA00, iHashCode);
                            }
                        }
                        c4d5A002.Bia(Property.SYMBOL_Z_ORDER_SOURCE, str3);
                        if (str != null) {
                        }
                        c4d5A002.Bia("threadview_optimization_state", strA0A);
                        if (immutableList != null) {
                        }
                        c4d5A00 = C4DQ.A00(c4dqA00, iHashCode3);
                        if (c4d5A00 != null) {
                        }
                        c4d5A002.Bib("mailbox_sync_complete", c4dqA00.A01);
                        if (immutableList == null) {
                        }
                        iHashCode = threadKey.A0z().hashCode();
                        if (c4dqA00.A03(iHashCode)) {
                        }
                    }
                    if (C94784cC.A01(c94784cCA04).isMarkerOn(5505032, iHashCode2)) {
                        if (EnumC40731qI.A03 == enumC40731qI) {
                            quickPerformanceLoggerA01 = C94784cC.A01(c94784cCA04);
                            str2 = "chat_heads";
                        } else {
                            if (EnumC40731qI.A02 == enumC40731qI) {
                                quickPerformanceLoggerA01 = C94784cC.A01(c94784cCA04);
                                str2 = "bubbles";
                            }
                            if (str != null) {
                                C94784cC.A01(c94784cCA04).markerAnnotate(5505032, iHashCode2, "row_view_types", str);
                            }
                            ClassMarkerLoader.loadMessengerThreadListToThreadViewEndMarker();
                            C94784cC.A01(c94784cCA04).markerAnnotate(5505032, iHashCode2, "threadview_optimization_state", A0A(c94784cCA04.A00));
                            c94784cCA04.A05(C0RG.A0Y);
                            C94784cC.A01(c94784cCA04).markerEnd(5505032, iHashCode2, (short) 5);
                        }
                        quickPerformanceLoggerA01.markerAnnotate(5505032, iHashCode2, Property.SYMBOL_Z_ORDER_SOURCE, str2);
                        if (str != null) {
                        }
                        ClassMarkerLoader.loadMessengerThreadListToThreadViewEndMarker();
                        C94784cC.A01(c94784cCA04).markerAnnotate(5505032, iHashCode2, "threadview_optimization_state", A0A(c94784cCA04.A00));
                        c94784cCA04.A05(C0RG.A0Y);
                        C94784cC.A01(c94784cCA04).markerEnd(5505032, iHashCode2, (short) 5);
                    }
                    c94784cCA04.A03.A00.get();
                    Map map2 = C5KG.A01;
                    Integer numValueOf2 = Integer.valueOf(iHashCode2);
                    map2.remove(numValueOf2);
                    C5KG.A00.remove(numValueOf2);
                    C5KG.A02.remove(numValueOf2);
                }
            }
        }
        this.A02 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0U(FbUserSession fbUserSession, ThreadKey threadKey, String str, String str2, int i) throws ClassNotFoundException {
        boolean z;
        int iA03;
        C51832Rj c51832Rj;
        C51842Rk c51842Rk;
        String str3;
        String str4;
        String str5;
        String str6 = str2;
        C24750yX.A0I(fbUserSession, threadKey);
        C24750yX.A0G(str, 3);
        C94784cC c94784cCA04 = A04(this);
        if ((str2 == null || str6.length() == 0) && threadKey.A1W()) {
            str6 = "SELF_OPEN";
        }
        if (threadKey.A19()) {
            return;
        }
        C126565xc c126565xc = (C126565xc) AbstractC272018e.A05(100098);
        if (C126565xc.A00(threadKey, c126565xc) || C126565xc.A00(threadKey, c126565xc)) {
            return;
        }
        if (C94784cC.A01(c94784cCA04).isMarkerOn(5505032, C18O.A03(threadKey))) {
            return;
        }
        C4DQ c4dqA00 = C94784cC.A00(c94784cCA04);
        QuickPerformanceLogger quickPerformanceLoggerA01 = C94784cC.A01(c94784cCA04);
        C24750yX.A0G(quickPerformanceLoggerA01, 1);
        int iA032 = C18O.A03(threadKey);
        C273418w.A0G(c4dqA00.A0B);
        C94794cD c94794cD = c4dqA00.A02;
        C24750yX.A0G(c94794cD, 4);
        C65212xN c65212xN = new OT2() { // from class: X.2xN
            @Override // p000X.OT2
            public final long now() {
                return AwakeTimeSinceBootClock.INSTANCE.now();
            }
        };
        long jNow = AwakeTimeSinceBootClock.INSTANCE.now();
        C94234b2 c94234b2 = C94234b2.A03;
        C140016gu c140016gu = new C140016gu(c65212xN, new InterfaceC163457kU() { // from class: X.3Np
            public final C273418w A00 = C273518x.A00(65727);

            @Override // p000X.InterfaceC163457kU
            public void Ck1(String str7, String str8) {
                C24750yX.A0G(str8, 1);
                C273418w.A06(this.A00).Ck2();
            }

            @Override // p000X.InterfaceC163457kU
            public void CqP(String str7, String str8, Throwable th) {
                C24750yX.A0I(str7, str8);
                C273418w.A06(this.A00).softReport(str7, str8, th);
            }
        }, c94794cD, quickPerformanceLoggerA01, null, null, 937177503, iA032, jNow, C4KQ.A01(jNow, c94234b2.A02.get(), c94234b2.A01.get()), true);
        C273418w.A0G(c4dqA00.A05);
        ExecutionLogger.activeFlowMarkerStart(937177503);
        c94794cD.A02(c140016gu);
        long jA0B = C18N.A0B(C1CO.A08(), 36599671187117147L);
        c140016gu.A7P("thread_view", TimeUnit.SECONDS, jA0B);
        c140016gu.BiZ("cache_recency", jA0B);
        if (!c4dqA00.A00) {
            c4dqA00.A00 = true;
        }
        C273418w.A0G(c4dqA00.A0A);
        Integer numValueOf = Integer.valueOf(iA032);
        Map map = C141046ik.A00;
        map.put(numValueOf, new C32q(ImmutableList.m410of()));
        c140016gu.Bia("prefetch_status", "NoPrefetchInvoked");
        c140016gu.Bia("nav_source", str);
        c140016gu.Bia(ThreadPRETltvLogger.ANNOTATION_LOGGER_TYPE, "OPEN");
        C0M4 c0m4 = c4dqA00.A09.A00;
        c140016gu.BiY("event_count_since_cold_start", ((C126865yN) c0m4.get()).A05.get());
        ((C126865yN) c0m4.get()).A05.incrementAndGet();
        if (i > 0) {
            c140016gu.BiY("position_in_list", i);
        }
        String string = threadKey.A06.toString();
        c140016gu.Bia("thread_type", string);
        if (str6 != null && str6.length() != 0) {
            c140016gu.Bia(AbstractC165597oP.A00(111), str6);
        }
        C0M4 c0m42 = c4dqA00.A03.A00;
        c0m42.get();
        if (!C1GO.A04()) {
            c0m42.get();
            z = C1GO.A05();
        }
        c140016gu.Bib("is_first_run", z);
        C0M4 c0m43 = c4dqA00.A04.A00;
        c140016gu.Bia("mqtt_connection_state", ((C141056il) c0m43.get()).A00());
        c140016gu.Bia("chatd_connection_state", ((C31461Sv) C273418w.A0D(((C141056il) c0m43.get()).A01)).A03());
        c140016gu.Bib(AbstractC93724aA.A00(376), FbNetworkManager.A07(((C141056il) c0m43.get()).A00.A00));
        c0m42.get();
        if (!C1GO.A04()) {
            c0m42.get();
            str5 = C1GO.A05() ? "upgrade" : "install";
            if (C18N.A1X(C1CO.A08(), 36318196210677297L)) {
                long jMax = threadKey.A04;
                if (jMax != -1) {
                    str4 = "thread_fbid";
                } else {
                    long j = threadKey.A05;
                    long j2 = threadKey.A02;
                    c140016gu.BiZ("fbid1", Math.min(j, j2));
                    jMax = Math.max(j, j2);
                    str4 = "fbid2";
                }
                c140016gu.BiZ(str4, jMax);
            }
            iA03 = C18O.A03(threadKey);
            C94784cC.A01(c94784cCA04).markerStart(5505032, iA03);
            ((MessagingPerformanceLogger) C273418w.A0D(c94784cCA04.A04)).A0P(5505032, iA03);
            C0M4 c0m44 = c94784cCA04.A05.A00;
            c51832Rj = (C51832Rj) c0m44.get();
            if (c51832Rj.A00 != null) {
                c51842Rk = ((C51832Rj) c0m44.get()).A01;
                if (c51842Rk != null) {
                }
                C94784cC.A01(c94784cCA04).markerTag(5505032, iA03, c94784cCA04.A01);
                C94784cC.A01(c94784cCA04).markerAnnotate(5505032, iA03, "prefetch_status", "NoPrefetchInvoked");
                C94784cC.A01(c94784cCA04).markerAnnotate(5505032, iA03, "nav_source", str);
                if (i >= 0) {
                    C94784cC.A01(c94784cCA04).markerAnnotate(5505032, iA03, "position_in_list", String.valueOf(i));
                }
                C94784cC.A01(c94784cCA04).markerAnnotate(5505032, iA03, "thread_type", string);
                if (str6 != null && str6.length() != 0) {
                    C94784cC.A01(c94784cCA04).markerAnnotate(5505032, iA03, AbstractC165597oP.A00(111), str6);
                }
                C0M4 c0m45 = c94784cCA04.A02.A00;
                c0m45.get();
                if (!C1GO.A04()) {
                    c0m45.get();
                    if (C1GO.A05()) {
                        c0m45.get();
                        if (C1GO.A04()) {
                            str3 = "install";
                        } else {
                            c0m45.get();
                            str3 = C1GO.A05() ? "upgrade" : "unavailable";
                        }
                        C94784cC.A01(c94784cCA04).markerAnnotate(5505032, iA03, "first_run_state", str3);
                    }
                }
                if (C94784cC.A01(c94784cCA04).isMarkerOn(5505032, iA03)) {
                    ClassMarkerLoader.loadMessengerThreadListToThreadViewStartMarker();
                    String str7 = c94784cCA04.A01;
                    if (str7 == "preloaded") {
                        ClassMarkerLoader.loadMessengerThreadListToThreadViewPreLoadedMarker();
                    } else if (str7 == "prerendered") {
                        ClassMarkerLoader.loadMessengerThreadListToThreadViewPreRenderedMarker();
                    } else if (str7 == "not_preloaded") {
                        ClassMarkerLoader.loadMessengerThreadListToThreadViewNotPreloadedMarker();
                    }
                }
                c94784cCA04.A01 = "reused";
                C8Ud.A00(threadKey, C94784cC.A01(c94784cCA04), 5505032, iA03);
                C94784cC c94784cCA042 = A04(this);
                int iA033 = C18O.A03(threadKey);
                boolean zA00 = ((C54182bI) C273418w.A0D(this.A0E)).A00(threadKey);
                C273418w.A0G(C94784cC.A00(c94784cCA042).A0A);
                Integer numValueOf2 = Integer.valueOf(iA033);
                C32q c32qA05 = A05(numValueOf2, map);
                c32qA05.A01 = zA00;
                map.put(numValueOf2, c32qA05);
                A0G(this);
            }
            c51842Rk = c51832Rj.A03;
            C94784cC.A01(c94784cCA04).markerAnnotate(5505032, iA03, "touch_event_latency", String.valueOf(c51842Rk.A03 - c51842Rk.A01));
            C94784cC.A01(c94784cCA04).markerTag(5505032, iA03, c94784cCA04.A01);
            C94784cC.A01(c94784cCA04).markerAnnotate(5505032, iA03, "prefetch_status", "NoPrefetchInvoked");
            C94784cC.A01(c94784cCA04).markerAnnotate(5505032, iA03, "nav_source", str);
            if (i >= 0) {
            }
            C94784cC.A01(c94784cCA04).markerAnnotate(5505032, iA03, "thread_type", string);
            if (str6 != null) {
                C94784cC.A01(c94784cCA04).markerAnnotate(5505032, iA03, AbstractC165597oP.A00(111), str6);
            }
            C0M4 c0m452 = c94784cCA04.A02.A00;
            c0m452.get();
            if (!C1GO.A04()) {
            }
            if (C94784cC.A01(c94784cCA04).isMarkerOn(5505032, iA03)) {
            }
            c94784cCA04.A01 = "reused";
            C8Ud.A00(threadKey, C94784cC.A01(c94784cCA04), 5505032, iA03);
            C94784cC c94784cCA0422 = A04(this);
            int iA0332 = C18O.A03(threadKey);
            boolean zA002 = ((C54182bI) C273418w.A0D(this.A0E)).A00(threadKey);
            C273418w.A0G(C94784cC.A00(c94784cCA0422).A0A);
            Integer numValueOf22 = Integer.valueOf(iA0332);
            C32q c32qA052 = A05(numValueOf22, map);
            c32qA052.A01 = zA002;
            map.put(numValueOf22, c32qA052);
            A0G(this);
        }
        c140016gu.Bia("first_run_state", str5);
        if (C18N.A1X(C1CO.A08(), 36318196210677297L)) {
        }
        iA03 = C18O.A03(threadKey);
        C94784cC.A01(c94784cCA04).markerStart(5505032, iA03);
        ((MessagingPerformanceLogger) C273418w.A0D(c94784cCA04.A04)).A0P(5505032, iA03);
        C0M4 c0m442 = c94784cCA04.A05.A00;
        c51832Rj = (C51832Rj) c0m442.get();
        if (c51832Rj.A00 != null) {
        }
        C94784cC.A01(c94784cCA04).markerAnnotate(5505032, iA03, "touch_event_latency", String.valueOf(c51842Rk.A03 - c51842Rk.A01));
        C94784cC.A01(c94784cCA04).markerTag(5505032, iA03, c94784cCA04.A01);
        C94784cC.A01(c94784cCA04).markerAnnotate(5505032, iA03, "prefetch_status", "NoPrefetchInvoked");
        C94784cC.A01(c94784cCA04).markerAnnotate(5505032, iA03, "nav_source", str);
        if (i >= 0) {
        }
        C94784cC.A01(c94784cCA04).markerAnnotate(5505032, iA03, "thread_type", string);
        if (str6 != null) {
        }
        C0M4 c0m4522 = c94784cCA04.A02.A00;
        c0m4522.get();
        if (!C1GO.A04()) {
        }
        if (C94784cC.A01(c94784cCA04).isMarkerOn(5505032, iA03)) {
        }
        c94784cCA04.A01 = "reused";
        C8Ud.A00(threadKey, C94784cC.A01(c94784cCA04), 5505032, iA03);
        C94784cC c94784cCA04222 = A04(this);
        int iA03322 = C18O.A03(threadKey);
        boolean zA0022 = ((C54182bI) C273418w.A0D(this.A0E)).A00(threadKey);
        C273418w.A0G(C94784cC.A00(c94784cCA04222).A0A);
        Integer numValueOf222 = Integer.valueOf(iA03322);
        C32q c32qA0522 = A05(numValueOf222, map);
        c32qA0522.A01 = zA0022;
        map.put(numValueOf222, c32qA0522);
        A0G(this);
    }

    public final void A0V(FbUserSession fbUserSession, ThreadKey threadKey, boolean z) {
        C94784cC c94784cCA04 = A04(this);
        if (threadKey != null) {
            c94784cCA04.A04(fbUserSession, "setup_thread_view_fragment_end", C18O.A03(threadKey));
            C94784cC.A01(c94784cCA04).markerAnnotate(5505032, C18O.A03(threadKey), "user_visibility_hint", z);
            C4D5 c4d5A00 = C4DQ.A00(C94784cC.A00(c94784cCA04), C18O.A03(threadKey));
            if (c4d5A00 != null) {
                c4d5A00.markerPoint("setup_thread_view_fragment_end");
                c4d5A00.Bib("user_visibility_hint", z);
            }
        }
    }

    public final void A0W(FbUserSession fbUserSession, EnumC40731qI enumC40731qI) {
        QuickPerformanceLogger quickPerformanceLoggerA09;
        Integer num;
        C24750yX.A0G(enumC40731qI, 1);
        if (A0u()) {
            A0M(enumC40731qI, 5505028);
            A0D(fbUserSession, this, "threadlist", (short) 2);
        } else if (A0N(this)) {
            A0M(enumC40731qI, 5505026);
            A0E(fbUserSession, this, "threadlist", (short) 2);
        } else if (A0t()) {
            A0M(enumC40731qI, 5505027);
            A0M(enumC40731qI, 5537534);
            if (EnumC40731qI.A03 == enumC40731qI) {
                quickPerformanceLoggerA09 = A09(this);
                num = C0RG.A01;
            } else {
                if (EnumC40731qI.A02 == enumC40731qI) {
                    quickPerformanceLoggerA09 = A09(this);
                    num = C0RG.A0C;
                }
                A0Y(fbUserSession, "threadlist", (short) 5);
            }
            quickPerformanceLoggerA09.markerAnnotate(5505175, "navigation_surface", AbstractC83883v5.A00(num));
            A0Y(fbUserSession, "threadlist", (short) 5);
        }
        A09(this).markerEnd(5505186, (short) 2);
        this.A02 = null;
    }

    public final void A0X(FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(str, 1);
        A0j("thread view fragment hidden");
        MessagingInteractionStateManager messagingInteractionStateManager = (MessagingInteractionStateManager) this.A0I.A00.get();
        int iHashCode = str.hashCode();
        messagingInteractionStateManager.A01(5505034, iHashCode, (short) 4);
        C94784cC c94784cCA04 = A04(this);
        C4DQ c4dqA00 = C94784cC.A00(c94784cCA04);
        C4D5 c4d5A00 = C4DQ.A00(c4dqA00, iHashCode);
        if (c4d5A00 != null) {
            c4d5A00.Bdi();
        }
        C4DQ.A01(c4dqA00, iHashCode);
        C94784cC.A01(c94784cCA04).markerEnd(5505032, iHashCode, (short) 4);
        c94784cCA04.A03.A00.get();
        Map map = C5KG.A01;
        Integer numValueOf = Integer.valueOf(iHashCode);
        map.remove(numValueOf);
        C5KG.A00.remove(numValueOf);
        C5KG.A02.remove(numValueOf);
        ((MessagingInteractionStateManager) A03(this).A04.A00.get()).A01(5505025, 0, (short) 4);
        A0F(this);
    }

    public final void A0Y(FbUserSession fbUserSession, String str, short s) {
        String str2;
        C24750yX.A0G(fbUserSession, 0);
        if (A0t()) {
            C0M4 c0m4 = this.A0C.A00;
            if (((C1GO) c0m4.get()).A0E() == TriState.YES || ((C1GO) c0m4.get()).A0I()) {
                ClassMarkerLoader.loadIsNotColdStartRunMarker();
            } else {
                ClassMarkerLoader.loadColdStartTTIRunMarker();
                if (!str.equals("threadview") && !str.equals("threadlist")) {
                    ClassMarkerLoader.loadColdStartTTRCRunMarker();
                }
            }
            A08(this).A01();
            A09(this).dropAllInstancesOfMarker(5505190);
            QuickPerformanceLogger quickPerformanceLoggerA09 = A09(this);
            Joiner joiner = new Joiner(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            quickPerformanceLoggerA09.markerAnnotate(5505027, "activity", new Joiner.C03991(joiner, joiner, StrictModeDI.empty).join(this.A06));
            QuickPerformanceLogger quickPerformanceLoggerA092 = A09(this);
            Joiner joiner2 = new Joiner(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            quickPerformanceLoggerA092.markerAnnotate(5505027, "action", new Joiner.C03991(joiner2, joiner2, StrictModeDI.empty).join(this.A05));
            A0B(5505027);
            C08630Gg c08630Gg = (C08630Gg) AbstractC08610Ge.A00.A00.getAndSet(null);
            if (c08630Gg != null) {
                C0zv c0zv = c08630Gg.A00;
                QuickPerformanceLogger quickPerformanceLoggerA093 = A09(this);
                C25160zz c25160zz = c0zv.A00;
                if (c25160zz != null) {
                    Lock lock = c25160zz.A01;
                    lock.lock();
                    try {
                        AtomicReference atomicReference = c25160zz.A00;
                        C25150zy c25150zy = new C25150zy();
                        c25150zy.A01 = null;
                        c25150zy.A00 = null;
                        C25150zy c25150zy2 = (C25150zy) atomicReference.getAndSet(c25150zy);
                        AnonymousClass066.A00(c25150zy2);
                        lock.unlock();
                        ConcurrentLinkedQueue concurrentLinkedQueue = c25150zy2.A01;
                        if (concurrentLinkedQueue != null) {
                            Iterator it = concurrentLinkedQueue.iterator();
                            while (it.hasNext()) {
                                C25160zz.A00(quickPerformanceLoggerA093, (C25140zx) it.next());
                            }
                        }
                    } catch (Throwable th) {
                        lock.unlock();
                        throw th;
                    }
                }
            }
            long jA00 = A00(this);
            A0I(this, 5505027);
            A0H(this, 5505027);
            C1IT c1it = (C1IT) C272118f.A01(67028);
            ReentrantLock reentrantLock = c1it.A05;
            reentrantLock.lock();
            try {
                List<C1IR> list = c1it.A04;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (C1IR c1ir : list) {
                    if (C24750yX.areEqual(c1ir.A05, "GraphQL") && (str2 = c1ir.A04) != null) {
                        arrayListA0t.add(str2);
                    }
                }
                reentrantLock.unlock();
                A09(this).markerAnnotate(5505027, "graphql_query_count", arrayListA0t.size());
                A09(this).markerAnnotate(5505027, "graphql_query_names", C18N.A1b(arrayListA0t, 0));
                A09(this).markerAnnotate(5505027, "threads_number_on_end", AbstractC14420dZ.A00());
                QuickPerformanceLogger quickPerformanceLoggerA094 = A09(this);
                C0M4 c0m42 = this.A0F.A00;
                c0m42.get();
                quickPerformanceLoggerA094.markerAnnotate(5505027, "is_dolphin", true);
                QuickPerformanceLogger quickPerformanceLoggerA095 = A09(this);
                c0m42.get();
                quickPerformanceLoggerA095.markerAnnotate(5505175, "is_dolphin", true);
                QuickPerformanceLogger quickPerformanceLoggerA096 = A09(this);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                quickPerformanceLoggerA096.markerEnd(5505027, s, jA00, timeUnit);
                A06(this).A02(str, jA00, s);
                A09(this).markerAnnotate(5537534, "cold_start_marker_end_duration", A00(this) - jA00);
                A09(this).markerEnd(5537534, s, jA00, timeUnit);
                A09(this).markerEnd(5505175, s);
                A07().A05(C0RG.A01);
                A0L(this, s);
                ((C102004pY) C273418w.A0D(this.A0G)).A01(5505027);
                ((C102084ph) C273418w.A0D(this.A0K)).A00(fbUserSession);
                ((MessengerTouchResponsivenessLoomTracer) C273418w.A0D(this.A0M)).A00(str, "cold_start");
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
    }

    public final void A0Z(ThreadKey threadKey) {
        String string;
        C2M9 c2m9;
        A09(this).markerStart(5505186);
        QuickPerformanceLogger quickPerformanceLoggerA09 = A09(this);
        if (threadKey == null || (c2m9 = threadKey.A06) == null || (string = c2m9.toString()) == null) {
            string = StrictModeDI.empty;
        }
        quickPerformanceLoggerA09.markerAnnotate(5505186, "thread_type", string);
        A0F(this);
    }

    public final void A0a(ThreadKey threadKey, String str) {
        if (threadKey != null) {
            A0S(threadKey.A0z().hashCode(), str);
        }
    }

    public final void A0b(ThreadKey threadKey, String str, String str2, String str3) {
        String string;
        C2M9 c2m9;
        C24750yX.A0G(str3, 2);
        FbUserSession fbUserSessionA00 = C1BN.A00();
        C102184ps c102184psA03 = A03(this);
        C24750yX.A0G(fbUserSessionA00, 0);
        if (str != null) {
            int iHashCode = str.hashCode();
            C102184ps.A00(c102184psA03).markerAnnotate(5505025, iHashCode, "send_type", str2);
            C102184ps.A00(c102184psA03).markerAnnotate(5505025, iHashCode, AnonymousClass000.A00(324), str3);
            if (threadKey == null || (c2m9 = threadKey.A06) == null || (string = c2m9.toString()) == null) {
                string = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
            }
            C102184ps.A00(c102184psA03).markerAnnotate(5505025, iHashCode, "thread_type", string);
            AbstractC272018e.A05(147685);
        }
    }

    public final void A0c(ThreadKey threadKey, String str, String str2, String str3, int i, int i2, long j, long j2, long j3, boolean z) {
        C24750yX.A0G(str3, 2);
        FbUserSession fbUserSessionA00 = C1BN.A00();
        C102184ps c102184psA03 = A03(this);
        C24750yX.A0G(fbUserSessionA00, 0);
        C102184ps.A02(c102184psA03, threadKey, str, str2, str3, 5505076, i, i2, j, j2, j3, z);
        c102184psA03.A08.add(str);
        if (j > 0) {
            c102184psA03.A05.put(str, Long.valueOf(j));
            C102184ps.A02(c102184psA03, threadKey, str, str2, str3, 231283540, i, i2, j, j2, j3, z);
        }
        C102184ps c102184psA032 = A03(this);
        C0M4 c0m4 = this.A0F.A00;
        c0m4.get();
        QuickPerformanceLogger quickPerformanceLoggerA00 = C102184ps.A00(c102184psA032);
        int iHashCode = str.hashCode();
        quickPerformanceLoggerA00.markerAnnotate(5505076, iHashCode, "is_dolphin", true);
        if (C102184ps.A04(c102184psA032, str)) {
            C102184ps.A00(c102184psA032).markerAnnotate(231283540, iHashCode, "is_dolphin", true);
        }
        A0F(this);
        A0F(this);
        c0m4.get();
        A0G(this);
    }

    public final void A0d(ThreadKey threadKey, String str, String str2, String str3, int i, long j, long j2, boolean z) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(str3, 2);
        A0c(threadKey, str, str2, str3, i, 1, j, j2, 0L, z);
    }

    public final void A0e(Integer num) {
        C102184ps c102184psA03 = A03(this);
        Iterator it = c102184psA03.A08.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            C273418w.A0G(c102184psA03.A03);
            int iHashCode = strA0h.hashCode();
            String strA00 = AbstractC181188fn.A00(num);
            Map map = C102424qM.A00;
            C24750yX.A0G(map, 2);
            c102184psA03.A05(strA0h, AbstractC10760Rg.A0Z(AbstractC181198fo.A00(strA00, map, iHashCode), "_end"));
        }
    }

    public final void A0f(String str) {
        C102184ps c102184psA03 = A03(this);
        C102184ps.A00(c102184psA03).markerPoint(5505076, str.hashCode(), "create_message_list_end");
        A0F(this);
    }

    public final void A0g(String str) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        C102184ps c102184psA03 = A03(this);
        Iterator it = c102184psA03.A08.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            QuickPerformanceLogger quickPerformanceLoggerA00 = C102184ps.A00(c102184psA03);
            int iHashCode = strA0h.hashCode();
            quickPerformanceLoggerA00.markerPoint(5505076, iHashCode, str);
            if (C102184ps.A04(c102184psA03, strA0h)) {
                C102184ps.A00(c102184psA03).markerPoint(231283540, iHashCode, str);
            }
        }
        A0F(this);
    }

    public final void A0h(String str) {
        C24750yX.A0G(str, 0);
        if (!this.A0d) {
            ((C1GH) this.A0L.A00.get()).A00(str, TimeUnit.MILLISECONDS, A02(this).now());
            return;
        }
        int[] iArr = A0f;
        int i = 0;
        do {
            int i2 = iArr[i];
            if (A09(this).isMarkerOn(i2)) {
                A09(this).markerPoint(i2, str);
            }
            i++;
        } while (i < 5);
    }

    public final void A0i(String str) {
        if (this.A0b) {
            int[] iArr = A0g;
            int i = 0;
            do {
                A09(this).markerPoint(iArr[i], str);
                i++;
            } while (i < 2);
        }
    }

    public final void A0j(String str) {
        if (A0t()) {
            ClassMarkerLoader.loadIsNotColdStartRunMarker();
            A07().A04(C0RG.A01);
            A01(this).A05(5505027, (short) 2);
        } else if (A0N(this)) {
            A07().A04(C0RG.A0N);
            A01(this).A05(5505026, (short) 2);
            A06(this).A04("", A00(this), (short) 4);
        } else if (A0u()) {
            A07().A04(C0RG.A0C);
            A01(this).A05(5505028, (short) 2);
            A06(this).A03("", A00(this), (short) 4);
        }
        StartupStateMachine startupStateMachineA08 = A08(this);
        synchronized (startupStateMachineA08) {
            startupStateMachineA08.A00 = 2;
        }
        A09(this).markerAnnotate(5505027, "cancellation_reason", str);
        ((ScheduledExecutorService) this.A0N.A00.get()).schedule(new Runnable() { // from class: X.5lj
            public static final String __redex_internal_original_name = "MessagingPerformanceLogger$cancelAllStartMarkers$1";

            @Override // java.lang.Runnable
            public final void run() {
                MessagingPerformanceLogger messagingPerformanceLogger = this.A00;
                MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerEnd(5505027, (short) 4);
                MessagingPerformanceLogger.A06(messagingPerformanceLogger).A02("", MessagingPerformanceLogger.A02(messagingPerformanceLogger).now(), (short) 4);
            }
        }, 5L, TimeUnit.SECONDS);
        A09(this).markerEnd(5537534, (short) 4);
        A09(this).markerEnd(5505175, (short) 4);
        StartupStateMachine startupStateMachineA082 = A08(this);
        synchronized (startupStateMachineA082) {
            startupStateMachineA082.A02 = 2;
        }
        A09(this).markerEnd(5505028, (short) 4);
        StartupStateMachine startupStateMachineA083 = A08(this);
        synchronized (startupStateMachineA083) {
            startupStateMachineA083.A03 = 2;
        }
        A09(this).markerEnd(5505026, (short) 4);
        this.A0e = false;
        this.A02 = null;
    }

    public final void A0k(String str) {
        C24750yX.A0G(str, 0);
        FbUserSession fbUserSessionA00 = C1BN.A00();
        C102184ps c102184psA03 = A03(this);
        C24750yX.A0G(fbUserSessionA00, 0);
        int iHashCode = str.hashCode();
        C102184ps.A03(c102184psA03, str);
        C273418w.A0I(c102184psA03.A01, 5505076);
        C102184ps.A00(c102184psA03).markerEnd(5505076, iHashCode, (short) 3);
        if (C102184ps.A04(c102184psA03, str)) {
            C102184ps.A00(c102184psA03).markerEnd(231283540, iHashCode, (short) 3);
        }
        c102184psA03.A08.remove(str);
        c102184psA03.A05.remove(str);
        C273418w.A0G(c102184psA03.A03);
        C102424qM.A00.remove(Integer.valueOf(iHashCode));
        A0F(this);
    }

    public final void A0l(String str) {
        C24750yX.A0G(str, 0);
        C102184ps c102184psA03 = A03(this);
        MessagingInteractionStateManager messagingInteractionStateManager = (MessagingInteractionStateManager) c102184psA03.A04.A00.get();
        int iHashCode = str.hashCode();
        MessagingInteractionStateManager.A00(messagingInteractionStateManager, 5505025, iHashCode);
        messagingInteractionStateManager.A01.markerStart(5505025, iHashCode);
        c102184psA03.A06.put(str, C0G8.A00(AbstractC10760Rg.A0Z("send_message: ", str)));
        A0G(this);
    }

    public final void A0m(String str) {
        C102184ps.A00(A03(this)).markerPoint(5505060, -599342816, str);
    }

    public final void A0n(String str, String str2) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(str2, 1);
        if (this.A0d) {
            A0K(this, str, str2, A0g);
            return;
        }
        C1GH c1gh = (C1GH) C273418w.A0D(this.A0L);
        synchronized (c1gh) {
            if (!c1gh.A00) {
                c1gh.A01.put(str, str2);
            }
        }
    }

    public final void A0o(String str, String str2) {
        C24750yX.A0I(str, str2);
        C1BN.A09();
        C102184ps.A00(A03(this)).markerTag(5505025, str.hashCode(), str2);
    }

    public final void A0p(String str, String str2) {
        A03(this).A05(str, str2);
        A0F(this);
    }

    public final void A0q(String str, String str2) {
        C1BN.A09();
        C102184ps c102184psA03 = A03(this);
        if (str != null) {
            QuickPerformanceLogger quickPerformanceLoggerA00 = C102184ps.A00(c102184psA03);
            int iHashCode = str.hashCode();
            quickPerformanceLoggerA00.markerPoint(5513931, iHashCode, str2);
            if (c102184psA03.A07.get(str) != null) {
                C102184ps.A00(c102184psA03).markerPoint(231288954, iHashCode, str2);
            }
        }
    }

    public final void A0r(String str, TimeUnit timeUnit, long j) {
        C24750yX.A0G(str, 1);
        C24750yX.A0G(timeUnit, 3);
        if (!this.A0d) {
            ((C1GH) this.A0L.A00.get()).A00(str, timeUnit, j);
            return;
        }
        int[] iArr = A0g;
        int i = 0;
        do {
            A09(this).markerPoint(iArr[i], str, j, timeUnit);
            i++;
        } while (i < 2);
    }

    @NeverInline
    public final void A0s(String str, short s) {
        C24750yX.A0G(str, 0);
        C102184ps.A00(A03(this)).markerPoint(5505025, str.hashCode(), String.valueOf((int) s));
    }

    public final boolean A0t() {
        return A08(this).A00() == 3;
    }

    public final boolean A0u() {
        int i;
        StartupStateMachine startupStateMachineA08 = A08(this);
        synchronized (startupStateMachineA08) {
            i = startupStateMachineA08.A02;
        }
        return i == 3;
    }
}
