package com.facebook.acra.anr.processmonitor;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0FD;
import p000X.C18960nH;
import p000X.C19510oB;
import redex.C$StoreFenceHelper;

/* loaded from: classes.dex */
public class ProcessAnrErrorMonitor {
    public static final int DEFAULT_POLLING_TIME_MS = 500;
    public static final String LOG_TAG = "ProcessAnrErrorMonitor";
    public static final int UNLIMITED_NUMBER_OF_CHECKS = 0;
    public final Context mContext;
    public final boolean mContinuousMonitoring;
    public long mCurrentMonitorThreadId;
    public int mDurationWritePos;
    public MonitorThread mErrorCheckThread;
    public boolean mFullHistoryData;
    public final int mMaxNumberOfChecksAfterError;
    public final int mMaxNumberOfChecksBeforeError;
    public final int mMyUid;
    public final int mPollingTime;
    public final String mProcessName;
    public final long[] mQueryDurationHistory;
    public State mState;

    public class AnrCheckState {
        public boolean mAnrConfirmed;
        public int mCount;
    }

    public class AnrErrorState {
        public String mErrorMsg;
        public String mProcessName;
        public String mTag;
    }

    public class MonitorThread extends Thread {
        public final ActivityManager mAm;
        public final long mDelay;
        public boolean mFirstCheck;
        public final long mId;
        public volatile ProcessErrorStateListener mListener;
        public final Object mMonitorLock;
        public boolean mPauseRequested;
        public final Set mProcessesInAnr;
        public boolean mStopRequested;

        /* JADX WARN: Removed duplicated region for block: B:29:0x00b1  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean checkIteration(AnrCheckState anrCheckState) {
            String str;
            Object[] objArr;
            String str2;
            boolean z = true;
            try {
                long jElapsedRealtimeNanos = ProcessAnrErrorMonitor.this.mQueryDurationHistory != null ? SystemClock.elapsedRealtimeNanos() : 0L;
                LinkedList linkedListCheckProcessError = ProcessAnrErrorMonitor.this.checkProcessError(this.mAm);
                ProcessAnrErrorMonitor processAnrErrorMonitor = ProcessAnrErrorMonitor.this;
                if (processAnrErrorMonitor.mQueryDurationHistory != null) {
                    processAnrErrorMonitor.logDuration(SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos);
                }
                if (this.mFirstCheck) {
                    C18960nH.A0O(ProcessAnrErrorMonitor.LOG_TAG, "Starting process monitor checks for process '%s'", ProcessAnrErrorMonitor.this.mProcessName);
                    this.mFirstCheck = false;
                    ProcessAnrErrorMonitor.this.updateStateAndMaybeCallListener(StateChangeReason.MONITOR_STARTED, this.mListener);
                }
                if (!linkedListCheckProcessError.isEmpty()) {
                    AnrErrorState anrErrorState = (AnrErrorState) linkedListCheckProcessError.getFirst();
                    ProcessAnrErrorMonitor processAnrErrorMonitor2 = ProcessAnrErrorMonitor.this;
                    if (processAnrErrorMonitor2.mProcessName.equals(anrErrorState.mProcessName)) {
                        if (anrCheckState.mAnrConfirmed) {
                            int i = anrCheckState.mCount + 1;
                            anrCheckState.mCount = i;
                            int i2 = processAnrErrorMonitor2.mMaxNumberOfChecksAfterError;
                            if (i2 > 0 && i >= i2) {
                                processAnrErrorMonitor2.updateStateAndMaybeCallListener(StateChangeReason.MAX_NUMBER_AFTER_ERROR, this.mListener);
                                str = ProcessAnrErrorMonitor.LOG_TAG;
                                objArr = new Object[]{ProcessAnrErrorMonitor.this.mProcessName};
                                str2 = "Stopping checks for '%s' because of MAX_NUMBER_AFTER_ERROR";
                                C18960nH.A0O(str, str2, objArr);
                                z = false;
                            }
                        } else {
                            anrCheckState.mAnrConfirmed = true;
                            anrCheckState.mCount = 0;
                            C18960nH.A0O(ProcessAnrErrorMonitor.LOG_TAG, "ANR detected Short msg: %s Tag: %s", anrErrorState.mErrorMsg, anrErrorState.mTag);
                            ProcessAnrErrorMonitor.this.updateStateAndMaybeCallListener(StateChangeReason.ERROR_DETECTED, this.mListener, anrErrorState.mErrorMsg, anrErrorState.mTag);
                        }
                    } else if (anrCheckState.mAnrConfirmed) {
                        C18960nH.A0F(ProcessAnrErrorMonitor.LOG_TAG, "On error cleared");
                        ProcessAnrErrorMonitor.this.updateStateAndMaybeCallListener(StateChangeReason.ERROR_CLEARED, this.mListener);
                        z = ProcessAnrErrorMonitor.this.mContinuousMonitoring;
                        if (z) {
                            anrCheckState.mAnrConfirmed = false;
                            anrCheckState.mCount = 0;
                        }
                    } else {
                        int i3 = anrCheckState.mCount + 1;
                        anrCheckState.mCount = i3;
                        ProcessAnrErrorMonitor processAnrErrorMonitor3 = ProcessAnrErrorMonitor.this;
                        int i4 = processAnrErrorMonitor3.mMaxNumberOfChecksBeforeError;
                        if (i4 > 0 && i3 >= i4) {
                            processAnrErrorMonitor3.updateStateAndMaybeCallListener(StateChangeReason.MAX_NUMBER_BEFORE_ERROR, this.mListener);
                            str = ProcessAnrErrorMonitor.LOG_TAG;
                            objArr = new Object[]{ProcessAnrErrorMonitor.this.mProcessName};
                            str2 = "Stopping checks for '%s' because of MAX_NUMBER_BEFORE_ERROR";
                            C18960nH.A0O(str, str2, objArr);
                            z = false;
                        }
                    }
                }
                if (!linkedListCheckProcessError.isEmpty()) {
                    maybeLogAnrStateFromOtherProcesses(linkedListCheckProcessError, ProcessAnrErrorMonitor.this.mProcessName);
                }
                maybeCallIterationListener();
                return z;
            } catch (RuntimeException e) {
                if (!AnonymousClass001.A1X(e) && !(e.getCause() instanceof RemoteException)) {
                    throw e;
                }
                ProcessAnrErrorMonitor.this.updateStateAndMaybeCallListener(StateChangeReason.ERROR_QUERYING_ACTIVITY_MANAGER, this.mListener);
                C18960nH.A0N(ProcessAnrErrorMonitor.LOG_TAG, "Stopping checks for '%s' because of ERROR_QUERYING_ACTIVITY_MANAGER", ProcessAnrErrorMonitor.this.mProcessName, e);
                return false;
            }
        }

        private void maybeCallIterationListener() {
            if (this.mListener != null) {
                this.mListener.onCheckPerformed();
            }
        }

        private void maybeLogAnrStateFromOtherProcesses(LinkedList linkedList, String str) {
            if (this.mListener != null) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    AnrErrorState anrErrorState = (AnrErrorState) it.next();
                    String str2 = anrErrorState.mProcessName;
                    if (!str.equals(str2)) {
                        C18960nH.A0O(ProcessAnrErrorMonitor.LOG_TAG, "Error found in process '%s' different from process being searched '%s'", str2, str);
                        String str3 = anrErrorState.mProcessName;
                        if (str3 != null && !this.mProcessesInAnr.contains(str3) && this.mListener.onErrorDetectOnOtherProcess(anrErrorState.mProcessName, anrErrorState.mErrorMsg, anrErrorState.mTag)) {
                            this.mProcessesInAnr.add(anrErrorState.mProcessName);
                        }
                    }
                }
            }
        }

        private void monitorLoop() {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            if (this.mDelay > 0 || this.mListener == null) {
                long jUptimeMillis = this.mDelay;
                synchronized (this.mMonitorLock) {
                    if (jUptimeMillis > 0) {
                        z = this.mStopRequested ? false : true;
                    } else if (this.mListener == null) {
                    }
                    z2 = this.mStopRequested;
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    if (z) {
                        while (true) {
                            try {
                                this.mMonitorLock.wait(jUptimeMillis);
                            } catch (InterruptedException unused) {
                            }
                            if (jUptimeMillis > 0) {
                                z3 = this.mStopRequested ? false : true;
                            } else if (this.mListener == null) {
                            }
                            z2 = this.mStopRequested;
                            if (!z3) {
                                break;
                            }
                            if (jUptimeMillis > 0) {
                                jUptimeMillis = this.mDelay - (SystemClock.uptimeMillis() - jUptimeMillis2);
                                if (jUptimeMillis < 1) {
                                    break;
                                }
                            }
                        }
                    }
                }
                if (z2) {
                    return;
                }
            }
            AnrCheckState anrCheckState = new AnrCheckState();
            anrCheckState.mAnrConfirmed = false;
            anrCheckState.mCount = 0;
            while (checkIteration(anrCheckState)) {
                synchronized (this.mMonitorLock) {
                    z4 = this.mStopRequested;
                    if (!z4) {
                        int i = ProcessAnrErrorMonitor.this.mPollingTime;
                        do {
                            if (this.mPauseRequested) {
                                i = 0;
                            }
                            try {
                                this.mMonitorLock.wait(i);
                            } catch (InterruptedException unused2) {
                            }
                            if (!this.mPauseRequested) {
                                break;
                            }
                        } while (!this.mStopRequested);
                        z4 = this.mStopRequested;
                    }
                }
                if (z4) {
                    ProcessAnrErrorMonitor.this.updateStateAndMaybeCallListener(StateChangeReason.STOP_REQUESTED, this.mListener);
                    return;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void pauseRequested() {
            synchronized (this.mMonitorLock) {
                this.mPauseRequested = true;
                this.mMonitorLock.notifyAll();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void resumeRequested() {
            synchronized (this.mMonitorLock) {
                this.mPauseRequested = false;
                this.mMonitorLock.notifyAll();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void stopRequested() {
            synchronized (this.mMonitorLock) {
                this.mStopRequested = true;
                this.mMonitorLock.notifyAll();
            }
        }

        public long getMonitorId() {
            return this.mId;
        }

        public boolean hasListener() {
            return this.mListener != null;
        }

        public void setListener(ProcessErrorStateListener processErrorStateListener) {
            synchronized (this.mMonitorLock) {
                this.mListener = processErrorStateListener;
                this.mMonitorLock.notifyAll();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            monitorLoop();
        }

        public MonitorThread(ActivityManager activityManager, ProcessErrorStateListener processErrorStateListener, long j, long j2) {
            super(AbstractC10760Rg.A0Z("ProcessAnrErrorMonitorThread:", C19510oB.A02()));
            this.mMonitorLock = new Object();
            this.mProcessesInAnr = new HashSet();
            this.mAm = activityManager;
            this.mListener = processErrorStateListener;
            this.mId = j;
            this.mDelay = j2;
            this.mFirstCheck = true;
        }
    }

    public enum State {
        NOT_MONITORING,
        MONITORING_NO_ERROR_DETECTED,
        MONITORING_ERROR_DETECTED
    }

    public enum StateChangeReason {
        MONITOR_STARTED,
        ERROR_CLEARED,
        ERROR_DETECTED,
        MAX_NUMBER_BEFORE_ERROR,
        MAX_NUMBER_AFTER_ERROR,
        STOP_REQUESTED,
        ERROR_QUERYING_ACTIVITY_MANAGER
    }

    public synchronized MonitorThread getErrorCheckThread() {
        return this.mErrorCheckThread;
    }

    public synchronized State getState() {
        return this.mState;
    }

    public void pause() {
        MonitorThread monitorThread;
        synchronized (this) {
            if (this.mState != State.NOT_MONITORING && (monitorThread = this.mErrorCheckThread) != null) {
                monitorThread.pauseRequested();
            }
        }
    }

    public void resume() {
        MonitorThread monitorThread;
        synchronized (this) {
            if (this.mState != State.NOT_MONITORING && (monitorThread = this.mErrorCheckThread) != null) {
                monitorThread.resumeRequested();
            }
        }
    }

    public synchronized void setErrorCheckThread(MonitorThread monitorThread) {
        this.mErrorCheckThread = monitorThread;
    }

    public MonitorThread startMonitoringForTest(ProcessErrorStateListener processErrorStateListener) {
        MonitorThread monitorThread;
        MonitorThread monitorThread2;
        ActivityManager activityManager = (ActivityManager) this.mContext.getSystemService("activity");
        synchronized (this) {
            if (this.mState != State.NOT_MONITORING && (monitorThread2 = this.mErrorCheckThread) != null) {
                monitorThread2.stopRequested();
            }
            long j = this.mCurrentMonitorThreadId + 1;
            this.mCurrentMonitorThreadId = j;
            monitorThread = new MonitorThread(activityManager, processErrorStateListener, j, 0L);
            this.mErrorCheckThread = monitorThread;
        }
        return monitorThread;
    }

    public void stopMonitoring() {
        MonitorThread monitorThread;
        synchronized (this) {
            if (this.mState != State.NOT_MONITORING && (monitorThread = this.mErrorCheckThread) != null) {
                monitorThread.stopRequested();
            }
        }
    }

    public void updateStateAndMaybeCallListener(StateChangeReason stateChangeReason, ProcessErrorStateListener processErrorStateListener) {
        updateStateAndMaybeCallListener(stateChangeReason, processErrorStateListener, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logDuration(long j) {
        long[] jArr = this.mQueryDurationHistory;
        if (jArr != null) {
            synchronized (jArr) {
                long[] jArr2 = this.mQueryDurationHistory;
                int i = this.mDurationWritePos;
                jArr2[i] = j;
                int i2 = i + 1;
                this.mDurationWritePos = i2;
                if (i2 >= jArr2.length) {
                    this.mFullHistoryData = true;
                    this.mDurationWritePos = 0;
                }
            }
        }
    }

    public C0FD getDurationHistory() {
        C0FD c0fd;
        long[] jArr = this.mQueryDurationHistory;
        if (jArr == null) {
            return null;
        }
        synchronized (jArr) {
            long[] jArr2 = this.mQueryDurationHistory;
            int length = jArr2.length;
            long[] jArr3 = new long[length];
            System.arraycopy(jArr2, 0, jArr3, 0, length);
            int i = this.mDurationWritePos;
            boolean z = this.mFullHistoryData;
            c0fd = new C0FD();
            c0fd.A02 = jArr3;
            c0fd.A00 = i;
            c0fd.A01 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        return c0fd;
    }

    public void startMonitoring(ProcessErrorStateListener processErrorStateListener) {
        startMonitoringAfterDelay(processErrorStateListener, 0L);
    }

    public void startMonitoringAfterDelay(ProcessErrorStateListener processErrorStateListener, long j) {
        MonitorThread monitorThread;
        C18960nH.A0O(LOG_TAG, "startMonitoring with delay: %d", Long.valueOf(j));
        ActivityManager activityManager = (ActivityManager) this.mContext.getSystemService("activity");
        synchronized (this) {
            if (processErrorStateListener == null && j != 0) {
                throw AnonymousClass001.A0L("Cannot delay and wait for listener at the same time");
            }
            MonitorThread monitorThread2 = this.mErrorCheckThread;
            if (monitorThread2 == null || monitorThread2.hasListener()) {
                State state = this.mState;
                State state2 = State.NOT_MONITORING;
                if (state != state2 && (monitorThread = this.mErrorCheckThread) != null) {
                    monitorThread.stopRequested();
                }
                long j2 = this.mCurrentMonitorThreadId + 1;
                this.mCurrentMonitorThreadId = j2;
                MonitorThread monitorThread3 = new MonitorThread(activityManager, processErrorStateListener, j2, j);
                this.mErrorCheckThread = monitorThread3;
                if (processErrorStateListener != null) {
                    state2 = State.MONITORING_NO_ERROR_DETECTED;
                }
                this.mState = state2;
                monitorThread3.start();
            } else {
                if (processErrorStateListener == null) {
                    throw AnonymousClass001.A0L("Listener cannot be null");
                }
                this.mErrorCheckThread.setListener(processErrorStateListener);
            }
        }
    }

    public ProcessAnrErrorMonitor(Context context, String str, boolean z, int i, boolean z2, int i2, int i3, int i4) {
        this.mContext = context;
        this.mProcessName = str;
        this.mState = State.NOT_MONITORING;
        this.mPollingTime = i;
        this.mContinuousMonitoring = z2;
        this.mMaxNumberOfChecksBeforeError = i2;
        this.mMaxNumberOfChecksAfterError = i3;
        this.mMyUid = Process.myUid();
        if (i4 > 0) {
            this.mQueryDurationHistory = new long[i4];
        } else {
            this.mQueryDurationHistory = null;
        }
        this.mFullHistoryData = false;
        this.mDurationWritePos = 0;
        if (z) {
            startMonitoringAfterDelay(null, 0L);
        }
    }

    public LinkedList checkProcessError(ActivityManager activityManager) {
        List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
        LinkedList linkedList = new LinkedList();
        if (processesInErrorState != null) {
            for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                if (processErrorStateInfo.condition == 2 && processErrorStateInfo.uid == this.mMyUid) {
                    AnrErrorState anrErrorState = new AnrErrorState();
                    anrErrorState.mErrorMsg = processErrorStateInfo.shortMsg;
                    anrErrorState.mTag = processErrorStateInfo.tag;
                    String str = processErrorStateInfo.processName;
                    anrErrorState.mProcessName = str;
                    if (this.mProcessName.equals(str)) {
                        linkedList.addFirst(anrErrorState);
                    } else {
                        linkedList.addLast(anrErrorState);
                    }
                }
            }
        }
        return linkedList;
    }

    public ProcessAnrErrorMonitor(Context context, String str, int i, int i2) {
        this(context, str, false, 500, false, i, i2, 0);
    }

    public synchronized void updateStateAndMaybeCallListener(StateChangeReason stateChangeReason, ProcessErrorStateListener processErrorStateListener, String str, String str2) {
        MonitorThread monitorThread = this.mErrorCheckThread;
        if (monitorThread == null || monitorThread.mId == this.mCurrentMonitorThreadId) {
            switch (stateChangeReason) {
                case MONITOR_STARTED:
                    if (processErrorStateListener != null) {
                        processErrorStateListener.onStart();
                        break;
                    }
                    break;
                case ERROR_CLEARED:
                    if (this.mContinuousMonitoring) {
                        this.mState = State.MONITORING_NO_ERROR_DETECTED;
                    } else {
                        this.mState = State.NOT_MONITORING;
                    }
                    if (processErrorStateListener != null) {
                        processErrorStateListener.onErrorCleared();
                        break;
                    }
                    break;
                case ERROR_DETECTED:
                    this.mState = State.MONITORING_ERROR_DETECTED;
                    if (processErrorStateListener != null) {
                        processErrorStateListener.onErrorDetected(str, str2);
                        break;
                    }
                    break;
                case MAX_NUMBER_BEFORE_ERROR:
                    this.mState = State.NOT_MONITORING;
                    if (processErrorStateListener != null) {
                        processErrorStateListener.onMaxChecksReachedBeforeError();
                        break;
                    }
                    break;
                case MAX_NUMBER_AFTER_ERROR:
                    this.mState = State.NOT_MONITORING;
                    if (processErrorStateListener != null) {
                        processErrorStateListener.onMaxChecksReachedAfterError();
                        break;
                    }
                    break;
                case STOP_REQUESTED:
                    this.mState = State.NOT_MONITORING;
                    break;
                case ERROR_QUERYING_ACTIVITY_MANAGER:
                    this.mState = State.NOT_MONITORING;
                    if (processErrorStateListener != null) {
                        processErrorStateListener.onCheckFailed();
                        break;
                    }
                    break;
                default:
                    throw AnonymousClass002.A05(stateChangeReason, "Unexpected state change reason: ", AnonymousClass001.A0k());
            }
        }
    }

    public ProcessAnrErrorMonitor(Context context, String str, boolean z, int i, int i2) {
        this(context, str, z, 500, false, i, i2, 0);
    }
}
