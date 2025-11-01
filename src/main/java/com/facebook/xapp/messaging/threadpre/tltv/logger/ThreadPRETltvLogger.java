package com.facebook.xapp.messaging.threadpre.tltv.logger;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC10760Rg;
import p000X.AbstractC187558rz;
import p000X.AbstractC187568s0;
import p000X.AnonymousClass001;
import p000X.C140016gu;
import p000X.C142356lH;
import p000X.C142376lL;
import p000X.C142386lM;
import p000X.C142396lN;
import p000X.C166167pa;
import p000X.C166187pc;
import p000X.C166197pd;
import p000X.C166227pg;
import p000X.C166267pk;
import p000X.C166327pq;
import p000X.C166347ps;
import p000X.C166377pv;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C44Q;
import p000X.C4D5;
import p000X.C4KQ;
import p000X.C8WF;
import p000X.C94234b2;
import p000X.C94794cD;
import p000X.EnumC141786kC;
import p000X.InterfaceC163457kU;
import p000X.InterfaceC22185AhE;
import p000X.InterfaceC22294AjH;

/* loaded from: classes5.dex */
public abstract class ThreadPRETltvLogger extends AbstractC187558rz {
    public static final String ANNOTATION_LOGGER_TYPE = "logger_type";
    public static final String ANNOTATION_MARKER_FINAL_TTRC_STATUS = "marker_final_ttrc_status";
    public static final String ANNOTATION_RESTART_MARKER_ATTEMPT = "restart_marker_attempt";
    public static final String ANNOTATION_SUFFIX_CC_TIMESTAMP_DIFF_IN_NC = "_cc_timestamp_diff_in_nc";
    public static final String ANNOTATION_SUFFIX_HAS_MEANINGFUL_CHANGE_FROM_NETWORK = "_has_meaningful_change_from_network";
    public static final String ANNOTATION_VALUE_TTCC = "ttcc";
    public static final String ANNOTATION_VALUE_TTNC = "ttnc";
    public static final C44Q Companion = new C44Q();
    public static final int MAX_POINT_INDEX = 10;
    public static final String POINT_RESTART_MARKER_ATTEMPT = "restart_marker_attempt";
    public final HashMap allComponents;
    public final HashMap cacheCompletedComponentTimestamps;
    public final HashMap cacheCompletedNoNetworkExpectationComponents;
    public C142396lN composer;
    public final C166187pc indexTracker;
    public boolean isLoggingInProgress;
    public Boolean isMessageListDataFromNetwork;
    public long lastCompletionTimestamp;
    public short loggerEndAction;
    public final Set loggerListeners;
    public final Map pointIndexTracker;
    public final InterfaceC22294AjH preErrorReporter;
    public boolean shouldMarkerEndWithNC;
    public C166267pk threadView;
    public C166227pg threadViewLifecycle;
    public C166347ps threadViewLifecycleListener;
    public C166327pq titleBarUI;
    public C4D5 ttrcTrace;
    public final C166167pa ttrcTraceFactory;
    public final HashMap unfinishedRequiredComponents;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadPRETltvLogger(QuickPerformanceLogger quickPerformanceLogger, int i, InterfaceC22294AjH interfaceC22294AjH) {
        super(quickPerformanceLogger, i);
        C18O.A1L(quickPerformanceLogger, 1, interfaceC22294AjH);
        this.preErrorReporter = interfaceC22294AjH;
        this.ttrcTraceFactory = new C166167pa(interfaceC22294AjH);
        C166197pd c166197pd = C166187pc.A02;
        Object objInvoke = c166197pd.A01;
        if (objInvoke == null) {
            synchronized (c166197pd) {
                objInvoke = c166197pd.A01;
                if (objInvoke == null) {
                    Function1 function1 = c166197pd.A00;
                    if (function1 == null) {
                        C24750yX.A0F(function1);
                    }
                    objInvoke = function1.invoke(interfaceC22294AjH);
                    c166197pd.A01 = objInvoke;
                    c166197pd.A00 = null;
                }
            }
        }
        this.indexTracker = (C166187pc) objInvoke;
        Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        C24750yX.A0C(setNewSetFromMap);
        this.loggerListeners = setNewSetFromMap;
        this.allComponents = AnonymousClass001.A0w();
        this.unfinishedRequiredComponents = AnonymousClass001.A0w();
        this.cacheCompletedNoNetworkExpectationComponents = AnonymousClass001.A0w();
        this.cacheCompletedComponentTimestamps = AnonymousClass001.A0w();
        this.pointIndexTracker = C18N.A10();
        this.loggerEndAction = (short) 1;
    }

    public static /* synthetic */ void addEndPointWithIndex$default(ThreadPRETltvLogger threadPRETltvLogger, String str, long j, int i, Object obj) {
        if (obj != null) {
            throw AnonymousClass001.A0q("Super calls with default arguments not supported in this target, function: addEndPointWithIndex");
        }
        if ((i & 2) != 0) {
            j = -1;
        }
        threadPRETltvLogger.addEndPointWithIndex(str, j);
    }

    public static /* synthetic */ void addStartPointWithIndex$default(ThreadPRETltvLogger threadPRETltvLogger, String str, long j, int i, Object obj) {
        if (obj != null) {
            throw AnonymousClass001.A0q("Super calls with default arguments not supported in this target, function: addStartPointWithIndex");
        }
        if ((i & 2) != 0) {
            j = -1;
        }
        threadPRETltvLogger.addStartPointWithIndex(str, j);
    }

    private final int getPointIndex(String str) {
        Map map = this.pointIndexTracker;
        Object obj = map.get(str);
        if (obj == null) {
            obj = 1;
            map.put(str, obj);
        }
        int iA01 = AnonymousClass001.A01(obj);
        C18N.A1N(str, this.pointIndexTracker, iA01 + 1);
        return iA01;
    }

    public static /* synthetic */ void maybeFinishLoggingWithSuccess$default(ThreadPRETltvLogger threadPRETltvLogger, long j, boolean z, int i, Object obj) {
        if (obj != null) {
            throw AnonymousClass001.A0q("Super calls with default arguments not supported in this target, function: maybeFinishLoggingWithSuccess");
        }
        if ((i & 1) != 0) {
            j = -1;
        }
        if ((i & 2) != 0) {
            z = true;
        }
        threadPRETltvLogger.maybeFinishLoggingWithSuccess(j, z);
    }

    @NeverInline
    private final void notifyAfterLoggingFinished() {
        Iterator it = this.loggerListeners.iterator();
        while (it.hasNext()) {
            ((InterfaceC22185AhE) it.next()).Bog(this);
        }
    }

    private final void notifyBeforeLoggingFinished() {
        Iterator it = this.loggerListeners.iterator();
        while (it.hasNext()) {
            ((InterfaceC22185AhE) it.next()).BrW(this);
        }
    }

    private final void resetLogger() {
        C4D5 c4d5 = this.ttrcTrace;
        if (c4d5 != null) {
            C94794cD.A05.A00().A03(c4d5);
        }
        this.ttrcTrace = null;
        setThreadLoggerType(EnumC141786kC.A03);
        this.indexTracker.A00.remove(Integer.valueOf(this.instanceKey));
        this.loggerListeners.clear();
        this.allComponents.clear();
        this.unfinishedRequiredComponents.clear();
        this.cacheCompletedNoNetworkExpectationComponents.clear();
        this.cacheCompletedComponentTimestamps.clear();
        this.lastCompletionTimestamp = 0L;
        this.isLoggingInProgress = false;
        this.shouldMarkerEndWithNC = false;
        this.isMessageListDataFromNetwork = null;
        this.threadViewLifecycle = null;
        this.loggerEndAction = (short) 1;
        this.threadView = null;
        this.titleBarUI = null;
        this.composer = null;
        this.threadViewLifecycleListener = null;
        this.pointIndexTracker.clear();
    }

    public final void addEndPointWithIndex(String str) {
        C24750yX.A0G(str, 0);
        addEndPointWithIndex(str, -1L);
    }

    @Override // p000X.AbstractC187558rz
    public void addMarkerPoint(String str, long j) {
        C24750yX.A0G(str, 0);
        if (this.isLoggingInProgress) {
            this.qplLogger.markerPoint(getQplIdentifier(), this.instanceKey, str, j, TimeUnit.MILLISECONDS);
        }
    }

    public final void addStartPointWithIndex(String str) {
        C24750yX.A0G(str, 0);
        addStartPointWithIndex(str, -1L);
    }

    public void attachComponent(AbstractC187568s0 abstractC187568s0, boolean z) {
        C24750yX.A0G(abstractC187568s0, 0);
        HashMap map = this.allComponents;
        String str = abstractC187568s0.A04;
        map.put(str, abstractC187568s0);
        if (z) {
            this.unfinishedRequiredComponents.put(str, abstractC187568s0);
        }
    }

    public AbstractC187568s0 attachComponentIgnoringTimestamp(String str, boolean z) {
        C24750yX.A0G(str, 0);
        InterfaceC22294AjH interfaceC22294AjH = this.preErrorReporter;
        C24750yX.A0G(interfaceC22294AjH, 3);
        C8WF c8wf = new C8WF(this, interfaceC22294AjH, str);
        attachComponent(c8wf, z);
        return c8wf;
    }

    public AbstractC187568s0 attachComponentWithValidation(String str, boolean z) {
        C24750yX.A0G(str, 0);
        C142376lL c142376lL = new C142376lL(this, this.preErrorReporter, str);
        attachComponent(c142376lL, z);
        return c142376lL;
    }

    public AbstractC187568s0 attachRepeatableComponent(String str, boolean z) {
        C24750yX.A0G(str, 0);
        InterfaceC22294AjH interfaceC22294AjH = this.preErrorReporter;
        C24750yX.A0G(interfaceC22294AjH, 3);
        C142356lH c142356lH = new C142356lH(this, interfaceC22294AjH, str);
        attachComponent(c142356lH, z);
        return c142356lH;
    }

    public AbstractC187568s0 attachSimpleComponent(String str, boolean z) {
        C24750yX.A0G(str, 0);
        C142386lM c142386lM = new C142386lM(this, this.preErrorReporter, str);
        attachComponent(c142386lM, z);
        return c142386lM;
    }

    public final C142396lN getComposer() {
        return this.composer;
    }

    public abstract boolean getIsMessageListContentFresh(FbUserSession fbUserSession);

    public final short getLoggerEndAction() {
        return this.loggerEndAction;
    }

    public final AbstractC187568s0 getPerfComponent(String str) {
        C24750yX.A0G(str, 0);
        return (AbstractC187568s0) this.allComponents.get(str);
    }

    public final InterfaceC22294AjH getPreErrorReporter() {
        return this.preErrorReporter;
    }

    public final C166267pk getThreadView() {
        return this.threadView;
    }

    public final C166227pg getThreadViewLifecycle() {
        return this.threadViewLifecycle;
    }

    public final C166347ps getThreadViewLifecycleListener() {
        return this.threadViewLifecycleListener;
    }

    public final C166327pq getTitleBarUI() {
        return this.titleBarUI;
    }

    public final boolean isLoggerActive(FbUserSession fbUserSession) {
        return this.qplLogger.isMarkerOn(getQplIdentifier(), this.instanceKey);
    }

    public boolean isLoggingInProgress() {
        return this.isLoggingInProgress;
    }

    public final void logEvent(PRELoggingEvent pRELoggingEvent) {
        C24750yX.A0G(pRELoggingEvent, 0);
        if (this.isLoggingInProgress) {
            HashMap map = this.allComponents;
            String strA00 = pRELoggingEvent.A00();
            AbstractC187568s0 abstractC187568s0 = (AbstractC187568s0) map.get(strA00);
            if (abstractC187568s0 == null) {
                addMarkerPoint(AbstractC10760Rg.A0Z(strA00, pRELoggingEvent.A01()), pRELoggingEvent.A00);
                return;
            }
            String strA01 = pRELoggingEvent.A01();
            if (C24750yX.areEqual(strA01, "_start")) {
                abstractC187568s0.A02(pRELoggingEvent.A00);
            } else if (C24750yX.areEqual(strA01, "_end")) {
                abstractC187568s0.A03(pRELoggingEvent.A00);
            }
        }
    }

    public final void logEventWithIndex(PRELoggingEvent pRELoggingEvent) {
        C24750yX.A0G(pRELoggingEvent, 0);
        if (this.isLoggingInProgress) {
            String strA0Z = AbstractC10760Rg.A0Z(pRELoggingEvent.A00(), pRELoggingEvent.A01());
            int pointIndex = getPointIndex(strA0Z);
            String strA0P = AbstractC10760Rg.A0P(strA0Z, '/', pointIndex);
            if (pointIndex <= 10) {
                this.qplLogger.markerPoint(getQplIdentifier(), this.instanceKey, strA0P, pRELoggingEvent.A00, TimeUnit.MILLISECONDS);
            }
        }
    }

    @Override // p000X.AbstractC187558rz
    public void loggingCancelled(long j) {
        if (this.isLoggingInProgress) {
            this.loggerEndAction = (short) 4;
            notifyBeforeLoggingFinished();
            this.qplLogger.markerEndForUserFlow(getQplIdentifier(), null, this.instanceKey, (short) 4, j, TimeUnit.MILLISECONDS);
            notifyAfterLoggingFinished();
            resetLogger();
            onAfterLoggingFinished();
        }
    }

    @Override // p000X.AbstractC187558rz
    public void loggingEndedWithAction(short s, long j) {
        if (this.isLoggingInProgress) {
            this.loggerEndAction = s;
            notifyBeforeLoggingFinished();
            this.qplLogger.markerEndForUserFlow(getQplIdentifier(), null, this.instanceKey, s, j, TimeUnit.MILLISECONDS);
            notifyAfterLoggingFinished();
            resetLogger();
            onAfterLoggingFinished();
        }
    }

    @Override // p000X.AbstractC187558rz
    public void loggingFailed(long j) {
        if (this.isLoggingInProgress) {
            this.loggerEndAction = (short) 3;
            notifyBeforeLoggingFinished();
            this.qplLogger.markerEndForUserFlow(getQplIdentifier(), null, this.instanceKey, (short) 3, j, TimeUnit.MILLISECONDS);
            notifyAfterLoggingFinished();
            resetLogger();
            onAfterLoggingFinished();
        }
    }

    @Override // p000X.AbstractC187558rz
    public void loggingSucceed(long j) {
        if (this.isLoggingInProgress) {
            this.loggerEndAction = (short) 2;
            notifyBeforeLoggingFinished();
            this.qplLogger.markerEndForUserFlow(getQplIdentifier(), null, this.instanceKey, (short) 2, j, TimeUnit.MILLISECONDS);
            notifyAfterLoggingFinished();
            resetLogger();
            onAfterLoggingFinished();
        }
    }

    public final void maybeFinishLoggingWithSuccess(long j) {
        maybeFinishLoggingWithSuccess(j, true);
    }

    public void onComponentFailed(AbstractC187568s0 abstractC187568s0, long j, String str, boolean z) {
        C24750yX.A0G(abstractC187568s0, 0);
        if (this.isLoggingInProgress) {
            String str2 = abstractC187568s0.A04;
            AbstractC187558rz.A01(this, str2, "_failed", j);
            String strA0k = AbstractC10760Rg.A0k(str2, ": ", str);
            if (z) {
                loggingFailed(strA0k, j);
            } else {
                addMarkerAnnotate("error_message", strA0k);
                maybeFinishLoggingWithSuccess(j, true);
            }
        }
    }

    public void onComponentPrefetched(AbstractC187568s0 abstractC187568s0, long j) {
        C24750yX.A0G(abstractC187568s0, 0);
        if (this.isLoggingInProgress) {
            AbstractC187558rz.A01(this, abstractC187568s0.A04, "_prefetched", j);
            maybeFinishLoggingWithSuccess(j, true);
        }
    }

    public void onComponentSkipped(AbstractC187568s0 abstractC187568s0, long j) {
        C24750yX.A0G(abstractC187568s0, 0);
        if (this.isLoggingInProgress) {
            AbstractC187558rz.A01(this, abstractC187568s0.A04, "_skipped", j);
            maybeFinishLoggingWithSuccess(j, true);
        }
    }

    public void onComponentStarted(AbstractC187568s0 abstractC187568s0, long j) {
        C24750yX.A0G(abstractC187568s0, 0);
        if (this.isLoggingInProgress) {
            addMarkerPoint(AbstractC10760Rg.A0Z(abstractC187568s0.A04, "_start"), j);
        }
    }

    public void onComponentStartedWithIndex(AbstractC187568s0 abstractC187568s0, long j) {
        C24750yX.A0G(abstractC187568s0, 0);
        if (this.isLoggingInProgress) {
            addStartPointWithIndex(abstractC187568s0.A04, j);
        }
    }

    public void onComponentSucceeded(AbstractC187568s0 abstractC187568s0, long j) {
        C24750yX.A0G(abstractC187568s0, 0);
        if (this.isLoggingInProgress) {
            AbstractC187558rz.A01(this, abstractC187568s0.A04, "_end", j);
            maybeFinishLoggingWithSuccess(j, true);
        }
    }

    public void onComponentSucceededIgnoringTimestamp(AbstractC187568s0 abstractC187568s0, long j) {
        C24750yX.A0G(abstractC187568s0, 0);
        if (this.isLoggingInProgress) {
            AbstractC187558rz.A01(this, abstractC187568s0.A04, "_end", j);
            maybeFinishLoggingWithSuccess(j, false);
        }
    }

    public void onComponentSucceededWithCache(AbstractC187568s0 abstractC187568s0, long j, boolean z) {
        C24750yX.A0G(abstractC187568s0, 0);
        if (this.isLoggingInProgress) {
            String str = abstractC187568s0.A04;
            String strA00 = str;
            if (abstractC187568s0 instanceof C142356lH) {
                C166187pc c166187pc = this.indexTracker;
                int i = this.instanceKey;
                C166187pc.A01(c166187pc, str, "end", i);
                strA00 = C166187pc.A00(c166187pc, str, "end", i, true);
            }
            addMarkerAnnotate(AbstractC10760Rg.A0Z(strA00, "_cache_complete"), true);
            this.cacheCompletedComponentTimestamps.put(str, Long.valueOf(j));
            if (!z) {
                addMarkerPoint(AbstractC10760Rg.A0Z(strA00, "_cache_complete"), j);
                return;
            }
            addMarkerPoint(AbstractC10760Rg.A0Z(strA00, "_end"), j);
            this.unfinishedRequiredComponents.remove(str);
            this.cacheCompletedNoNetworkExpectationComponents.put(str, abstractC187568s0);
            maybeFinishLoggingWithSuccess(j, true);
        }
    }

    public void onComponentSucceededWithIndex(AbstractC187568s0 abstractC187568s0, long j) {
        C24750yX.A0G(abstractC187568s0, 0);
        if (this.isLoggingInProgress) {
            String str = abstractC187568s0.A04;
            addEndPointWithIndex(str, j);
            this.unfinishedRequiredComponents.remove(str);
            maybeFinishLoggingWithSuccess(j, true);
        }
    }

    public boolean onComponentSucceededWithNetwork(AbstractC187568s0 abstractC187568s0, long j, boolean z, boolean z2) {
        C24750yX.A0G(abstractC187568s0, 0);
        if (this.isLoggingInProgress) {
            if (z2) {
                abstractC187568s0.A01 = true;
            }
            String str = abstractC187568s0.A04;
            String strA00 = str;
            if (abstractC187568s0 instanceof C142356lH) {
                C166187pc c166187pc = this.indexTracker;
                int i = this.instanceKey;
                C166187pc.A01(c166187pc, str, "end", i);
                strA00 = C166187pc.A00(c166187pc, str, "end", i, true);
            }
            addMarkerAnnotate(AbstractC10760Rg.A0Z(strA00, "_network_complete"), true);
            if (!this.cacheCompletedNoNetworkExpectationComponents.containsKey(str)) {
                if (!z) {
                    addMarkerPoint(AbstractC10760Rg.A0Z(strA00, "_network_complete_with_stale_content"), j);
                    return false;
                }
                if (abstractC187568s0.A01) {
                    this.shouldMarkerEndWithNC = true;
                } else {
                    Number number = (Number) this.cacheCompletedComponentTimestamps.get(str);
                    long jLongValue = number != null ? number.longValue() : j;
                    addMarkerAnnotate(AbstractC10760Rg.A0Z(strA00, ANNOTATION_SUFFIX_CC_TIMESTAMP_DIFF_IN_NC), Long.valueOf(j - jLongValue));
                    j = jLongValue;
                }
                addMarkerAnnotate(AbstractC10760Rg.A0Z(strA00, ANNOTATION_SUFFIX_HAS_MEANINGFUL_CHANGE_FROM_NETWORK), abstractC187568s0.A01);
                addMarkerPoint(AbstractC10760Rg.A0Z(strA00, "_end"), j);
                this.unfinishedRequiredComponents.remove(str);
                maybeFinishLoggingWithSuccess(j, true);
                return true;
            }
            addMarkerPoint(AbstractC10760Rg.A0Z(strA00, "_network_complete"), j);
            this.cacheCompletedNoNetworkExpectationComponents.remove(str);
        }
        return false;
    }

    public final void queryContentDisplayed(boolean z, long j) {
        Iterator it = this.loggerListeners.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    public final void registerListener(InterfaceC22185AhE interfaceC22185AhE) {
        C24750yX.A0G(interfaceC22185AhE, 0);
        this.loggerListeners.add(interfaceC22185AhE);
    }

    public final void removeListener(InterfaceC22185AhE interfaceC22185AhE) {
        C24750yX.A0G(interfaceC22185AhE, 0);
        this.loggerListeners.remove(interfaceC22185AhE);
    }

    public final void setComposer(C142396lN c142396lN) {
        this.composer = c142396lN;
    }

    public final void setLoggerEndAction(short s) {
        this.loggerEndAction = s;
    }

    public final void setThreadView(C166267pk c166267pk) {
        this.threadView = c166267pk;
    }

    public final void setThreadViewLifecycle(C166227pg c166227pg) {
        this.threadViewLifecycle = c166227pg;
    }

    public final void setThreadViewLifecycleListener(C166347ps c166347ps) {
        this.threadViewLifecycleListener = c166347ps;
    }

    public final void setTitleBarUI(C166327pq c166327pq) {
        this.titleBarUI = c166327pq;
    }

    @Override // p000X.AbstractC187558rz
    public void startLogging(FbUserSession fbUserSession, EnumC141786kC enumC141786kC, long j) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, enumC141786kC);
        if (this.qplLogger.isMarkerOn(getQplIdentifier(), this.instanceKey)) {
            addMarkerAnnotate("restart_marker_attempt", zA0Q);
            addMarkerPoint("restart_marker_attempt", j);
            return;
        }
        resetLogger();
        this.threadLoggerType = enumC141786kC;
        onBeforeLoggingStarted(fbUserSession);
        C166167pa c166167pa = this.ttrcTraceFactory;
        QuickPerformanceLogger quickPerformanceLogger = this.qplLogger;
        int qplIdentifier = getQplIdentifier();
        int i = this.instanceKey;
        Long lValueOf = Long.valueOf(j);
        C24750yX.A0G(quickPerformanceLogger, 0);
        C166377pv c166377pv = C166377pv.A00;
        long jNow = AwakeTimeSinceBootClock.INSTANCE.now();
        long jLongValue = lValueOf != null ? lValueOf.longValue() : jNow;
        C94234b2 c94234b2 = C94234b2.A03;
        long jA01 = C4KQ.A01(jLongValue, c94234b2.A02.get(), c94234b2.A01.get());
        C94794cD c94794cD = c166167pa.A01;
        InterfaceC163457kU interfaceC163457kU = c166167pa.A00;
        if (lValueOf != null) {
            jNow = lValueOf.longValue();
        }
        C140016gu c140016gu = new C140016gu(c166377pv, interfaceC163457kU, c94794cD, quickPerformanceLogger, null, null, qplIdentifier, i, jNow, jA01, zA0Q);
        c94794cD.A02(c140016gu);
        this.ttrcTrace = c140016gu;
        this.isLoggingInProgress = zA0Q;
        addMarkerAnnotate(ANNOTATION_LOGGER_TYPE, enumC141786kC.name());
        Iterator it = this.loggerListeners.iterator();
        while (it.hasNext()) {
            ((InterfaceC22185AhE) it.next()).Boh(this);
        }
        onAfterLoggingStarted(j);
    }

    public final void addEndPointWithIndex(String str, long j) {
        C24750yX.A0G(str, 0);
        if (this.isLoggingInProgress) {
            C166187pc c166187pc = this.indexTracker;
            int i = this.instanceKey;
            C166187pc.A01(c166187pc, str, "end", i);
            addMarkerPoint(C166187pc.A00(c166187pc, str, "end", i, false), j);
        }
    }

    public final void addStartPointWithIndex(String str, long j) {
        C24750yX.A0G(str, 0);
        if (this.isLoggingInProgress) {
            C166187pc c166187pc = this.indexTracker;
            int i = this.instanceKey;
            C166187pc.A01(c166187pc, str, "start", i);
            addMarkerPoint(C166187pc.A00(c166187pc, str, "start", i, false), j);
        }
    }

    @Override // p000X.AbstractC187558rz
    public void loggingFailed(String str, long j) {
        if (this.isLoggingInProgress) {
            addMarkerAnnotate("error_message", str);
            loggingFailed(j);
        }
    }

    public final void maybeFinishLoggingWithSuccess(long j, boolean z) {
        String str;
        if (z) {
            this.lastCompletionTimestamp = j;
        }
        if (this.isLoggingInProgress && this.unfinishedRequiredComponents.isEmpty()) {
            if (this.shouldMarkerEndWithNC) {
                str = ANNOTATION_VALUE_TTNC;
            } else {
                str = ANNOTATION_VALUE_TTCC;
            }
            addMarkerAnnotate(ANNOTATION_MARKER_FINAL_TTRC_STATUS, str);
            loggingSucceed(this.lastCompletionTimestamp);
        }
    }

    public final void maybeFinishLoggingWithSuccess() {
        maybeFinishLoggingWithSuccess(-1L, true);
    }
}
