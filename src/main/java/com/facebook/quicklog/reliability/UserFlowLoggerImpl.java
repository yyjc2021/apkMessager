package com.facebook.quicklog.reliability;

import android.text.TextUtils;
import com.facebook.quicklog.EventBuilder;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.PointEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C06x;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18P;
import p000X.C1Vy;

/* loaded from: classes2.dex */
public class UserFlowLoggerImpl implements UserFlowLogger {
    public static final String CANCEL_REASON_ANNOTATION = "cancel_reason";
    public static final String DEBUG_INFO_ANNOTATION = "uf_debug_info";
    public static final String HAS_ERROR_ANNOTATION = "uf_has_error";
    public static final AtomicInteger INSTANCE_KEY_COUNTER = new AtomicInteger(1);
    public static final String INVALID_REASON_ANNOTATION = "uf_invalid_reason";
    public static final String SOURCE_ANNOTATION = "trigger_source";
    public static final String SOURCE_OF_RESTART_ANNOTATION = "trigger_source_of_restart";
    public static final String UNSTARTED_DEBUG_INFO_ANNOTATION = "uf_unstarted_debug_info";
    public final boolean mAnnotateTriggerSourceAsCrucial;
    public final Map mFlowMetadata;
    public final Set mOngoingBgCancellableFlows;
    public final Set mOngoingFlows;
    public final QuickPerformanceLogger mQPL;
    public final boolean mStrictMode;

    public UserFlowLoggerImpl(QuickPerformanceLogger quickPerformanceLogger) {
        this(quickPerformanceLogger, false, false);
    }

    public static int extractInstanceId(long j) {
        return (int) (j >>> 32);
    }

    public static int extractMarkerId(long j) {
        return (int) j;
    }

    private void flowMarkDebugInfo(long j, String str, boolean z, String str2) {
        int iA02 = C18N.A02(j);
        MarkerEditor markerEditorWithMarker = this.mQPL.withMarker((int) j, iA02);
        markerEditorWithMarker.annotate(HAS_ERROR_ANNOTATION, z);
        PointEditor pointEditor = markerEditorWithMarker.pointEditor(str);
        if (str2 != null) {
            pointEditor.addPointData(DEBUG_INFO_ANNOTATION, str2);
        }
        markerEditorWithMarker.markerEditingCompleted();
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0024, code lost:
    
        if (r22 != false) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x003e A[Catch: all -> 0x008e, TryCatch #0 {, blocks: (B:37:0x0005, B:46:0x0028, B:47:0x0038, B:49:0x003e, B:50:0x004a, B:52:0x004e, B:56:0x006f, B:58:0x007a, B:57:0x0075, B:54:0x0064, B:53:0x0058), top: B:64:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x004e A[Catch: all -> 0x008e, TryCatch #0 {, blocks: (B:37:0x0005, B:46:0x0028, B:47:0x0038, B:49:0x003e, B:50:0x004a, B:52:0x004e, B:56:0x006f, B:58:0x007a, B:57:0x0075, B:54:0x0064, B:53:0x0058), top: B:64:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0058 A[Catch: all -> 0x008e, TryCatch #0 {, blocks: (B:37:0x0005, B:46:0x0028, B:47:0x0038, B:49:0x003e, B:50:0x004a, B:52:0x004e, B:56:0x006f, B:58:0x007a, B:57:0x0075, B:54:0x0064, B:53:0x0058), top: B:64:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0064 A[Catch: all -> 0x008e, TryCatch #0 {, blocks: (B:37:0x0005, B:46:0x0028, B:47:0x0038, B:49:0x003e, B:50:0x004a, B:52:0x004e, B:56:0x006f, B:58:0x007a, B:57:0x0075, B:54:0x0064, B:53:0x0058), top: B:64:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x006f A[Catch: all -> 0x008e, TryCatch #0 {, blocks: (B:37:0x0005, B:46:0x0028, B:47:0x0038, B:49:0x003e, B:50:0x004a, B:52:0x004e, B:56:0x006f, B:58:0x007a, B:57:0x0075, B:54:0x0064, B:53:0x0058), top: B:64:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0075 A[Catch: all -> 0x008e, TryCatch #0 {, blocks: (B:37:0x0005, B:46:0x0028, B:47:0x0038, B:49:0x003e, B:50:0x004a, B:52:0x004e, B:56:0x006f, B:58:0x007a, B:57:0x0075, B:54:0x0064, B:53:0x0058), top: B:64:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized boolean flowStartInternal(long j, UserFlowConfig userFlowConfig, boolean z, String str, long j2) {
        boolean z2;
        Set set = this.mOngoingFlows;
        Long lValueOf = Long.valueOf(j);
        boolean zAdd = set.add(lValueOf);
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        if (!this.mStrictMode) {
            if (!zAdd) {
            }
            z2 = userFlowConfig.mCancelOnBackground;
            if (str == null) {
            }
            if (this.mAnnotateTriggerSourceAsCrucial) {
            }
            if (z2) {
            }
            this.mFlowMetadata.put(lValueOf, new C1Vy(System.currentTimeMillis(), userFlowConfig.mTtlMs, z2));
            return true;
        }
        if (!zAdd) {
            if (!z) {
                this.mQPL.markerAnnotate(i, i2, SOURCE_OF_RESTART_ANNOTATION, userFlowConfig.mTriggerSource);
                this.mQPL.markerEndForUserFlow(i, i2, (short) 111);
            }
            return false;
        }
        z2 = userFlowConfig.mCancelOnBackground;
        if (str == null) {
            this.mQPL.markerStartForUserFlow(i, i2, str, z2, userFlowConfig.mTtlMs);
        } else {
            this.mQPL.markerStartForUserFlow(i, i2, z2, userFlowConfig.mTtlMs, j2, TimeUnit.NANOSECONDS);
        }
        if (this.mAnnotateTriggerSourceAsCrucial) {
            this.mQPL.markerAnnotate(i, i2, SOURCE_ANNOTATION, userFlowConfig.mTriggerSource);
        } else {
            this.mQPL.markerAnnotateCrucialForUserFlow(i, i2, SOURCE_ANNOTATION, userFlowConfig.mTriggerSource);
        }
        if (z2) {
            this.mOngoingBgCancellableFlows.remove(lValueOf);
        } else {
            this.mOngoingBgCancellableFlows.add(lValueOf);
        }
        this.mFlowMetadata.put(lValueOf, new C1Vy(System.currentTimeMillis(), userFlowConfig.mTtlMs, z2));
        return true;
    }

    public static long generateUserFlowId(int i, int i2) {
        return i | (i2 << 32);
    }

    @NeverInline
    private void logUnstartedSession(int i, short s, String str, String str2) {
        EventBuilder eventBuilderAnnotate = this.mQPL.markEventBuilder(i, "user_flow_strict_mode").setActionId(s).annotate(INVALID_REASON_ANNOTATION, str);
        if (!TextUtils.isEmpty(str2)) {
            eventBuilderAnnotate = eventBuilderAnnotate.annotate(UNSTARTED_DEBUG_INFO_ANNOTATION, str2);
        }
        eventBuilderAnnotate.report();
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public void flowAnnotateList(long j, String str, String[] strArr, String str2) {
        int i = (int) j;
        int iA02 = C18N.A02(j);
        if (this.mStrictMode && !C18P.A1W(this, j)) {
            logUnstartedSession(i, (short) 10087, str, str2);
        } else if (strArr != null) {
            this.mQPL.markerAnnotate(i, iA02, str, strArr);
        }
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public void flowAnnotateWithCrucialData(long j, String str, int i, String str2) {
        int i2 = (int) j;
        int i3 = (int) (j >>> 32);
        if (!this.mStrictMode || C18P.A1W(this, j)) {
            this.mQPL.markerAnnotateCrucialForUserFlow(i2, i3, str, i);
        } else {
            logUnstartedSession(i2, (short) 10087, str, str2);
        }
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public void flowCancelAtPoint(long j, String str, String str2, String str3) {
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        this.mQPL.markerAnnotate(i, i2, "cancel_reason", str2);
        synchronized (this) {
            if (!this.mStrictMode || C18P.A1W(this, j)) {
                this.mQPL.markerEndForUserFlow(i, str, i2, (short) 4);
            } else {
                logUnstartedSession(i, (short) 10294, AbstractC10760Rg.A0Z("flowCancelAtPoint|", str2), str3);
            }
            Set set = this.mOngoingFlows;
            Long lValueOf = Long.valueOf(j);
            set.remove(lValueOf);
            this.mOngoingBgCancellableFlows.remove(lValueOf);
            this.mFlowMetadata.remove(lValueOf);
        }
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public void flowDrop(long j) {
        int i = (int) j;
        int iA02 = C18N.A02(j);
        synchronized (this) {
            Set set = this.mOngoingFlows;
            Long lValueOf = Long.valueOf(j);
            if (set.contains(lValueOf)) {
                this.mQPL.markerDropForUserFlow(i, iA02);
            }
            C18P.A1C(this, lValueOf, this.mOngoingFlows);
        }
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public void flowEndAbort(long j) {
        int i = (int) j;
        int iA02 = C18N.A02(j);
        synchronized (this) {
            if (!this.mStrictMode || C18P.A1W(this, j)) {
                this.mQPL.markerEndForUserFlow(i, null, iA02, (short) 105);
            } else {
                logUnstartedSession(i, (short) 10294, "flowEndAbort", "");
            }
            C18P.A1C(this, Long.valueOf(j), this.mOngoingFlows);
        }
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public /* synthetic */ void flowEndCancel(long j, String str) {
        flowEndCancel(j, str, "");
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public void flowEndFail(long j, String str, String str2, String str3) {
        int i = (int) j;
        int iA02 = C18N.A02(j);
        flowMarkError(j, str, str2);
        synchronized (this) {
            if (!this.mStrictMode || C18P.A1W(this, j)) {
                this.mQPL.markerEndForUserFlow(i, iA02, (short) 3);
            } else {
                logUnstartedSession(i, (short) 10294, AbstractC10760Rg.A0Z("flowEndFail|", str), str3);
            }
            C18P.A1C(this, Long.valueOf(j), this.mOngoingFlows);
        }
    }

    public void flowEndNewStartFound(long j, String str) {
        int i = (int) j;
        int iA02 = C18N.A02(j);
        synchronized (this) {
            if (!this.mStrictMode || C18P.A1W(this, j)) {
                this.mQPL.markerAnnotate(i, iA02, SOURCE_OF_RESTART_ANNOTATION, str);
                this.mQPL.markerEndForUserFlow(i, iA02, (short) 111);
            }
            C18P.A1C(this, Long.valueOf(j), this.mOngoingFlows);
        }
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public /* synthetic */ void flowEndSuccess(long j) {
        flowEndSuccess(j, "");
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public long[] flowEndTimedoutFlows() {
        int i;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        long jCurrentMonotonicTimestamp = this.mQPL.currentMonotonicTimestamp();
        synchronized (this) {
            Iterator itA12 = AnonymousClass001.A12(this.mFlowMetadata);
            while (true) {
                i = 0;
                if (!itA12.hasNext()) {
                    break;
                }
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                Long l = (Long) entryA13.getKey();
                C1Vy c1Vy = (C1Vy) entryA13.getValue();
                long j = c1Vy.A01;
                int i2 = 1;
                if (j > 0 && jCurrentMonotonicTimestamp - c1Vy.A00 >= j) {
                    i = 1;
                }
                boolean z = c1Vy.A02;
                short s = 630;
                if (!z) {
                    s = 113;
                    i2 = i;
                }
                if (i2 != 0) {
                    long jLongValue = l.longValue();
                    this.mQPL.markerEndForUserFlow((int) jLongValue, C18N.A02(jLongValue), s);
                    arrayListA0t.add(l);
                }
            }
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                C18P.A1C(this, (Long) it.next(), this.mOngoingFlows);
            }
        }
        long[] jArr = new long[arrayListA0t.size()];
        while (i < arrayListA0t.size()) {
            jArr[i] = AnonymousClass001.A07(arrayListA0t.get(i));
            i++;
        }
        return jArr;
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public void flowEndTimeout(long j) {
        int i = (int) j;
        int iA02 = C18N.A02(j);
        synchronized (this) {
            if (!this.mStrictMode || C18P.A1W(this, j)) {
                this.mQPL.markerEndForUserFlow(i, iA02, (short) 113);
            }
            C18P.A1C(this, Long.valueOf(j), this.mOngoingFlows);
        }
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public void flowMarkError(long j, String str, String str2) {
        flowMarkDebugInfo(j, str, true, str2);
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public void flowMarkPoint(long j, String str, String str2, String str3) {
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        if (this.mStrictMode && !C18P.A1W(this, j)) {
            logUnstartedSession(i, (short) 10088, str, str3);
            return;
        }
        MarkerEditor markerEditorWithMarker = this.mQPL.withMarker(i, i2);
        markerEditorWithMarker.pointEditor(str).addPointData(DEBUG_INFO_ANNOTATION, str2);
        markerEditorWithMarker.markerEditingCompleted();
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public void flowStart(long j, String str, boolean z, long j2) {
        UserFlowConfig userFlowConfig = new UserFlowConfig(str, z);
        userFlowConfig.mTtlMs = j2;
        flowStartInternal(j, userFlowConfig, false, null, -1L);
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public void flowStartEx(long j, UserFlowConfig userFlowConfig, long j2) {
        flowStartInternal(j, userFlowConfig, false, null, j2);
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public long flowStartForMarker(int i, String str, boolean z) {
        long jIncrementAndGet = i | (INSTANCE_KEY_COUNTER.incrementAndGet() << 32);
        UserFlowConfig userFlowConfig = new UserFlowConfig(str, z);
        userFlowConfig.mTtlMs = -1L;
        flowStartInternal(jIncrementAndGet, userFlowConfig, false, null, -1L);
        return jIncrementAndGet;
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public boolean flowStartIfNotOngoing(long j, UserFlowConfig userFlowConfig) {
        return flowStartInternal(j, userFlowConfig, true, null, -1L);
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public Long flowStartIfNotOngoingForMarker(int i, int i2, String str, boolean z, long j) {
        long j2 = i | (i2 << 32);
        UserFlowConfig userFlowConfig = new UserFlowConfig(str, z);
        userFlowConfig.mTtlMs = j;
        if (flowStartInternal(j2, userFlowConfig, true, null, -1L)) {
            return Long.valueOf(j2);
        }
        return null;
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public long generateFlowId(int i, int i2) {
        return i | (i2 << 32);
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public long generateNewFlowId(int i) {
        return i | (INSTANCE_KEY_COUNTER.incrementAndGet() << 32);
    }

    public synchronized int[] getOngoingFlows() {
        int[] iArr;
        iArr = new int[this.mOngoingFlows.size()];
        Iterator it = this.mOngoingFlows.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = (int) ((Long) it.next()).longValue();
            i++;
        }
        return iArr;
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public synchronized boolean isOngoingFlow(long j) {
        return this.mOngoingFlows.contains(Long.valueOf(j));
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public /* synthetic */ PointEditor markPointWithEditor(long j, String str) {
        return markPointWithEditor(j, str, "");
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public synchronized void onAppBackgrounded() {
        Iterator it = this.mOngoingBgCancellableFlows.iterator();
        while (it.hasNext()) {
            this.mFlowMetadata.remove((Long) it.next());
        }
        this.mOngoingFlows.removeAll(this.mOngoingBgCancellableFlows);
        this.mOngoingBgCancellableFlows.clear();
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public MarkerEditor withFlow(long j) {
        int iA02 = C18N.A02(j);
        return this.mQPL.withMarker((int) j, iA02);
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public void flowAnnotate(long j, String str, String str2, String str3) {
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        if (!this.mStrictMode || C18P.A1W(this, j)) {
            this.mQPL.markerAnnotate(i, i2, str, str2);
        } else {
            logUnstartedSession(i, (short) 10087, str, str3);
        }
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public void flowAnnotate(long j, String str, long j2, String str2) {
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        if (!this.mStrictMode || C18P.A1W(this, j)) {
            this.mQPL.markerAnnotate(i, i2, str, j2);
        } else {
            logUnstartedSession(i, (short) 10087, str, str2);
        }
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public /* synthetic */ void flowAnnotate(long j, String str, String str2) {
        flowAnnotate(j, str, str2, "");
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public /* synthetic */ void flowAnnotate(long j, String str, double d) {
        flowAnnotate(j, str, d, "");
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public void flowAnnotate(long j, String str, double d, String str2) {
        int i = (int) j;
        int iA02 = C18N.A02(j);
        if (!this.mStrictMode || C18P.A1W(this, j)) {
            this.mQPL.markerAnnotate(i, iA02, str, d);
        } else {
            logUnstartedSession(i, (short) 10087, str, str2);
        }
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public /* synthetic */ void flowAnnotate(long j, String str, int i) {
        flowAnnotate(j, str, i, "");
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public void flowAnnotate(long j, String str, int i, String str2) {
        int i2 = (int) j;
        int i3 = (int) (j >>> 32);
        if (!this.mStrictMode || C18P.A1W(this, j)) {
            this.mQPL.markerAnnotate(i2, i3, str, i);
        } else {
            logUnstartedSession(i2, (short) 10087, str, str2);
        }
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public /* synthetic */ void flowAnnotate(long j, String str, long j2) {
        flowAnnotate(j, str, j2, "");
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public /* synthetic */ void flowAnnotate(long j, String str, boolean z) {
        flowAnnotate(j, str, z, "");
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public void flowAnnotate(long j, String str, boolean z, String str2) {
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        if (!this.mStrictMode || C18P.A1W(this, j)) {
            this.mQPL.markerAnnotate(i, i2, str, z);
        } else {
            logUnstartedSession(i, (short) 10087, str, str2);
        }
    }

    public UserFlowLoggerImpl(QuickPerformanceLogger quickPerformanceLogger, boolean z) {
        this(quickPerformanceLogger, z, true);
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public /* synthetic */ void flowAnnotateWithCrucialData(long j, String str, int i) {
        flowAnnotateWithCrucialData(j, str, i, "");
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public /* synthetic */ void flowCancelAtPoint(long j, String str, String str2) {
        flowCancelAtPoint(j, str, str2, "");
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public void flowEndCancel(long j, String str, String str2) {
        flowCancelAtPoint(j, null, str, str2);
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public /* synthetic */ void flowEndFail(long j, String str, String str2) {
        flowEndFail(j, str, str2, "");
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public void flowEndSuccess(long j, String str) {
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        synchronized (this) {
            if (this.mStrictMode && !C18P.A1W(this, j)) {
                logUnstartedSession(i, (short) 10294, "flowEndSuccess", str);
            } else {
                this.mQPL.markerEndForUserFlow(i, i2, (short) 2);
            }
            Set set = this.mOngoingFlows;
            Long lValueOf = Long.valueOf(j);
            set.remove(lValueOf);
            this.mOngoingBgCancellableFlows.remove(lValueOf);
            this.mFlowMetadata.remove(lValueOf);
        }
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public void flowMarkPoint(long j, String str) {
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        if (this.mStrictMode && !C18P.A1W(this, j)) {
            logUnstartedSession(i, (short) 10088, str, "");
        } else {
            this.mQPL.markerPoint(i, i2, str);
        }
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public void flowStart(long j, UserFlowConfig userFlowConfig) {
        flowStartInternal(j, userFlowConfig, false, null, -1L);
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public boolean flowStartIfNotOngoing(long j, String str, UserFlowConfig userFlowConfig) {
        return flowStartInternal(j, userFlowConfig, true, str, -1L);
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public PointEditor markPointWithEditor(long j, String str, String str2) {
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        if (this.mStrictMode && !C18P.A1W(this, j)) {
            logUnstartedSession(i, (short) 10088, str, str2);
            return C06x.A00;
        }
        return this.mQPL.withMarker(i, i2).pointEditor(str);
    }

    public UserFlowLoggerImpl(QuickPerformanceLogger quickPerformanceLogger, boolean z, boolean z2) {
        this.mOngoingFlows = new HashSet();
        this.mOngoingBgCancellableFlows = new HashSet();
        this.mFlowMetadata = new HashMap();
        if (quickPerformanceLogger != null) {
            this.mQPL = quickPerformanceLogger;
            this.mStrictMode = z;
            this.mAnnotateTriggerSourceAsCrucial = z2;
            return;
        }
        AnonymousClass066.A00(quickPerformanceLogger);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public /* synthetic */ void flowAnnotateWithCrucialData(long j, String str, String str2) {
        flowAnnotateWithCrucialData(j, str, str2, "");
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public /* synthetic */ void flowMarkPoint(long j, String str, String str2) {
        flowMarkPoint(j, str, str2, "");
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public void flowStart(long j, String str, boolean z) {
        UserFlowConfig userFlowConfig = new UserFlowConfig(str, z);
        userFlowConfig.mTtlMs = -1L;
        flowStartInternal(j, userFlowConfig, false, null, -1L);
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public void flowAnnotateWithCrucialData(long j, String str, String str2, String str3) {
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        if (this.mStrictMode && !C18P.A1W(this, j)) {
            logUnstartedSession(i, (short) 10087, str, str3);
        } else {
            this.mQPL.markerAnnotateCrucialForUserFlow(i, i2, str, str2);
        }
    }

    @Override // com.facebook.quicklog.reliability.UserFlowLogger
    public void flowStart(long j, String str, UserFlowConfig userFlowConfig) {
        flowStartInternal(j, userFlowConfig, false, str, -1L);
    }
}
