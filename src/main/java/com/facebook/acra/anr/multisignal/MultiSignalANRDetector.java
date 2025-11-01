package com.facebook.acra.anr.multisignal;

import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Process;
import android.os.SystemClock;
import com.facebook.acra.anr.ANRDetectorListener;
import com.facebook.acra.anr.ANRReportProvider;
import com.facebook.acra.anr.IANRDetector;
import com.facebook.acra.anr.SigquitRecord;
import com.facebook.acra.anr.StackTraceDumper;
import com.facebook.acra.anr.processmonitor.DefaultProcessErrorStateListener;
import com.facebook.acra.anr.processmonitor.ProcessAnrErrorMonitor;
import com.facebook.acra.anr.processmonitor.ProcessErrorStateListener;
import com.facebook.acra.anr.sigquit.SigquitDetector;
import com.facebook.acra.anr.sigquit.SigquitDetectorAcra;
import com.facebook.acra.anr.sigquit.SigquitDetectorLacrima;
import com.facebook.acra.anr.sigquit.SigquitDetectorListener;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p000X.AbstractC09290Jw;
import p000X.AbstractC10760Rg;
import p000X.AbstractC11190Tg;
import p000X.AnonymousClass001;
import p000X.AnonymousClass040;
import p000X.AnonymousClass041;
import p000X.AnonymousClass048;
import p000X.C059903x;
import p000X.C060003y;
import p000X.C0FD;
import p000X.C0M3;
import p000X.C18960nH;
import p000X.C19510oB;
import p000X.InterfaceC19420o2;

/* loaded from: classes.dex */
public class MultiSignalANRDetector implements SigquitDetectorListener, IANRDetector {
    public static final String MULTI_SIGNAL_DETECTOR_THREAD_NAME = "MultiSignalANRDetectorThread";
    public static final Map sInstances = new HashMap();
    public ANRReportProvider mANRReportProvider;
    public long mANRReportTime;
    public final AnonymousClass041 mAnrDetectorConfig;
    public ANRDetectorListener mAnrDetectorListener;
    public final InterfaceC19420o2 mAnrStagesListener;
    public final Runnable mConfirmationExpiredRunnable;
    public AnonymousClass048 mCurrentState;
    public long mDetectorStartTime;
    public C0FD mDurationHistoryAtSigquitTime;
    public C0FD mDurationHistoryAtTracesAvailableTime;
    public int mErrorCheckCounter;
    public final ProcessErrorStateListener mErrorMonitorListener;
    public final C0M3 mForegroundTransitionListener;
    public boolean mHasPendingReport;
    public long mLastSigquitReceivedTime;
    public long mLastSigquitReceivedUptime;
    public String mLogTag;
    public long mLostErrorDetectionTime;
    public boolean mMovedToBackground;
    public boolean mNativeHookInPlace;
    public final AtomicBoolean mNativeLibraryInitialized;
    public final ConditionVariable mNativeLibraryInitializedCV;
    public final OnMainThreadUnblockedRunnable mOnMainThreadUnblockedRunnable;
    public volatile boolean mPaused;
    public ProcessAnrErrorMonitor mProcessAnrErrorMonitor;
    public boolean mProcessAnrErrorMonitorPaused;
    public final HandlerThread mProcessingThread;
    public final Handler mProcessingThreadHandler;
    public boolean mRunning;
    public volatile Long mSigQuitCode;
    public volatile Long mSigQuitPid;
    public volatile Long mSigQuitUid;
    public long mSigquitCallbackTime;
    public long mSigquitCallbackUptime;
    public String mSigquitData;
    public final SigquitDetector mSigquitDetector;
    public String mSigquitFileName;
    public final AtomicReference mSigquitHook;
    public long mSigquitReceivedTime;
    public long mSigquitReceivedUptime;
    public final Object mStartStopLock;
    public boolean mStartedInForegroundV1;
    public boolean mStartedInForegroundV2;
    public String mSystemErrorMessage;
    public String mSystemErrorTag;
    public long mSystemErrorUptime;
    public final AtomicReference mTracesHook;
    public boolean mWaitingForConfirmation;
    public boolean mWaitingForMainThreadBlockedCheck;

    /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$1 */
    public class RunnableC00691 implements Runnable {
        public RunnableC00691() {
        }

        @Override // java.lang.Runnable
        public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
            C18960nH.A0F(MultiSignalANRDetector.this.mLogTag, "On confirmation expired");
            MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
            if (multiSignalANRDetector.mWaitingForConfirmation) {
                multiSignalANRDetector.setCurrentAnrState(Event.AM_EXPIRED);
                MultiSignalANRDetector multiSignalANRDetector2 = MultiSignalANRDetector.this;
                multiSignalANRDetector2.mWaitingForConfirmation = false;
                if (multiSignalANRDetector2.mHasPendingReport) {
                    C060003y c060003y = multiSignalANRDetector2.mAnrDetectorConfig.A07;
                    c060003y.A03 = SystemClock.uptimeMillis();
                    C060003y.A00(c060003y);
                }
                MultiSignalANRDetector multiSignalANRDetector3 = MultiSignalANRDetector.this;
                if (multiSignalANRDetector3.isCurrentStateNoAnrDetected()) {
                    multiSignalANRDetector3.errorCleared();
                }
            }
        }
    }

    /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$2 */
    public class C00702 extends DefaultProcessErrorStateListener {

        /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$2$1 */
        public class AnonymousClass1 implements Runnable {
            public final /* synthetic */ String val$msg;
            public final /* synthetic */ String val$tag;

            public AnonymousClass1(String str, String str2) {
                str = str;
                str = str2;
            }

            @Override // java.lang.Runnable
            public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
                C18960nH.A0O(multiSignalANRDetector.mLogTag, "On error detected waiting for confirmation %b", Boolean.valueOf(multiSignalANRDetector.mWaitingForConfirmation));
                MultiSignalANRDetector multiSignalANRDetector2 = MultiSignalANRDetector.this;
                multiSignalANRDetector2.mSystemErrorMessage = str;
                multiSignalANRDetector2.mSystemErrorTag = str;
                multiSignalANRDetector2.mSystemErrorUptime = SystemClock.uptimeMillis();
                Event event = Event.AM_CONFIRMED;
                multiSignalANRDetector2.setCurrentAnrState(event);
                MultiSignalANRDetector multiSignalANRDetector3 = MultiSignalANRDetector.this;
                if (multiSignalANRDetector3.mWaitingForConfirmation) {
                    multiSignalANRDetector3.mProcessingThreadHandler.removeCallbacks(multiSignalANRDetector3.mConfirmationExpiredRunnable);
                    multiSignalANRDetector3 = MultiSignalANRDetector.this;
                    multiSignalANRDetector3.mWaitingForConfirmation = false;
                }
                multiSignalANRDetector3.maybeStartReport(event);
            }
        }

        /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$2$2 */
        public class AnonymousClass2 implements Runnable {
            public AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                MultiSignalANRDetector.this.setCurrentAnrState(Event.DIALOG_DISMISSED);
                MultiSignalANRDetector.this.errorCleared();
            }
        }

        /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$2$3 */
        public class AnonymousClass3 implements Runnable {
            public AnonymousClass3() {
            }

            @Override // java.lang.Runnable
            public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
                if (multiSignalANRDetector.mHasPendingReport) {
                    C060003y c060003y = multiSignalANRDetector.mAnrDetectorConfig.A07;
                    c060003y.A09 = multiSignalANRDetector.mLostErrorDetectionTime;
                    c060003y.A01 = 3;
                    C060003y.A00(c060003y);
                }
            }
        }

        /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$2$4 */
        public class AnonymousClass4 implements Runnable {
            public final /* synthetic */ long val$detectionTime;
            public final /* synthetic */ String val$msg;
            public final /* synthetic */ String val$processName;
            public final /* synthetic */ String val$tag;

            public AnonymousClass4(String str, String str2, String str3, long j) {
                str = str;
                str = str2;
                str = str3;
                j = j;
            }

            @Override // java.lang.Runnable
            public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
                if (multiSignalANRDetector.mHasPendingReport) {
                    C060003y c060003y = multiSignalANRDetector.mAnrDetectorConfig.A07;
                    String str = str;
                    String str2 = str;
                    String str3 = str;
                    long j = j;
                    List list = c060003y.A0e;
                    if (list.size() < 5) {
                        StringBuilder sbA0n = AnonymousClass001.A0n(str);
                        sbA0n.append(',');
                        sbA0n.append(j);
                        sbA0n.append(',');
                        sbA0n.append(str2);
                        sbA0n.append(',');
                        list.add(AnonymousClass001.A0e(str3, sbA0n));
                        C060003y.A00(c060003y);
                    }
                }
            }
        }

        /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$2$5 */
        public class AnonymousClass5 implements Runnable {
            public AnonymousClass5() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
                if (multiSignalANRDetector.mMovedToBackground) {
                    MultiSignalANRDetector.access$1912(multiSignalANRDetector, 1);
                    if (multiSignalANRDetector.mErrorCheckCounter % multiSignalANRDetector.mAnrDetectorConfig.A01 == 0) {
                        C18960nH.A0F(multiSignalANRDetector.mLogTag, "Pausing error state checks");
                        MultiSignalANRDetector.this.mProcessAnrErrorMonitor.pause();
                        MultiSignalANRDetector.this.mProcessAnrErrorMonitorPaused = true;
                    }
                }
            }
        }

        public C00702() {
        }

        @Override // com.facebook.acra.anr.processmonitor.DefaultProcessErrorStateListener, com.facebook.acra.anr.processmonitor.ProcessErrorStateListener
        public void onCheckFailed() {
            C18960nH.A0E(MultiSignalANRDetector.this.mLogTag, "onCheckFailed");
            MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
            multiSignalANRDetector.mLostErrorDetectionTime = SystemClock.uptimeMillis();
            multiSignalANRDetector.mProcessingThreadHandler.post(new Runnable() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.2.3
                public AnonymousClass3() {
                }

                @Override // java.lang.Runnable
                public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                    MultiSignalANRDetector multiSignalANRDetector2 = MultiSignalANRDetector.this;
                    if (multiSignalANRDetector2.mHasPendingReport) {
                        C060003y c060003y = multiSignalANRDetector2.mAnrDetectorConfig.A07;
                        c060003y.A09 = multiSignalANRDetector2.mLostErrorDetectionTime;
                        c060003y.A01 = 3;
                        C060003y.A00(c060003y);
                    }
                }
            });
        }

        @Override // com.facebook.acra.anr.processmonitor.DefaultProcessErrorStateListener, com.facebook.acra.anr.processmonitor.ProcessErrorStateListener
        public void onCheckPerformed() {
            MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
            if (multiSignalANRDetector.mAnrDetectorConfig.A01 > 0) {
                multiSignalANRDetector.mProcessingThreadHandler.post(new Runnable() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.2.5
                    public AnonymousClass5() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        MultiSignalANRDetector multiSignalANRDetector2 = MultiSignalANRDetector.this;
                        if (multiSignalANRDetector2.mMovedToBackground) {
                            MultiSignalANRDetector.access$1912(multiSignalANRDetector2, 1);
                            if (multiSignalANRDetector2.mErrorCheckCounter % multiSignalANRDetector2.mAnrDetectorConfig.A01 == 0) {
                                C18960nH.A0F(multiSignalANRDetector2.mLogTag, "Pausing error state checks");
                                MultiSignalANRDetector.this.mProcessAnrErrorMonitor.pause();
                                MultiSignalANRDetector.this.mProcessAnrErrorMonitorPaused = true;
                            }
                        }
                    }
                });
            }
        }

        @Override // com.facebook.acra.anr.processmonitor.DefaultProcessErrorStateListener, com.facebook.acra.anr.processmonitor.ProcessErrorStateListener
        public void onErrorCleared() {
            C18960nH.A0F(MultiSignalANRDetector.this.mLogTag, "On onErrorCleared");
            InterfaceC19420o2 interfaceC19420o2 = MultiSignalANRDetector.this.mAnrStagesListener;
            if (interfaceC19420o2 != null) {
                interfaceC19420o2.CMW();
            }
            MultiSignalANRDetector.this.mProcessingThreadHandler.post(new Runnable() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.2.2
                public AnonymousClass2() {
                }

                @Override // java.lang.Runnable
                public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                    MultiSignalANRDetector.this.setCurrentAnrState(Event.DIALOG_DISMISSED);
                    MultiSignalANRDetector.this.errorCleared();
                }
            });
        }

        @Override // com.facebook.acra.anr.processmonitor.DefaultProcessErrorStateListener, com.facebook.acra.anr.processmonitor.ProcessErrorStateListener
        public void onErrorDetected(String str, String str2) {
            C18960nH.A0O(MultiSignalANRDetector.this.mLogTag, "On error detected %s %s", str, str2);
            synchronized (MultiSignalANRDetector.this.mStartStopLock) {
                if (MultiSignalANRDetector.this.mRunning) {
                    InterfaceC19420o2 interfaceC19420o2 = MultiSignalANRDetector.this.mAnrStagesListener;
                    if (interfaceC19420o2 != null) {
                        interfaceC19420o2.CMV();
                    }
                    MultiSignalANRDetector.this.mProcessingThreadHandler.post(new Runnable() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.2.1
                        public final /* synthetic */ String val$msg;
                        public final /* synthetic */ String val$tag;

                        public AnonymousClass1(String str3, String str22) {
                            str = str3;
                            str = str22;
                        }

                        @Override // java.lang.Runnable
                        public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                            MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
                            C18960nH.A0O(multiSignalANRDetector.mLogTag, "On error detected waiting for confirmation %b", Boolean.valueOf(multiSignalANRDetector.mWaitingForConfirmation));
                            MultiSignalANRDetector multiSignalANRDetector2 = MultiSignalANRDetector.this;
                            multiSignalANRDetector2.mSystemErrorMessage = str;
                            multiSignalANRDetector2.mSystemErrorTag = str;
                            multiSignalANRDetector2.mSystemErrorUptime = SystemClock.uptimeMillis();
                            Event event = Event.AM_CONFIRMED;
                            multiSignalANRDetector2.setCurrentAnrState(event);
                            MultiSignalANRDetector multiSignalANRDetector3 = MultiSignalANRDetector.this;
                            if (multiSignalANRDetector3.mWaitingForConfirmation) {
                                multiSignalANRDetector3.mProcessingThreadHandler.removeCallbacks(multiSignalANRDetector3.mConfirmationExpiredRunnable);
                                multiSignalANRDetector3 = MultiSignalANRDetector.this;
                                multiSignalANRDetector3.mWaitingForConfirmation = false;
                            }
                            multiSignalANRDetector3.maybeStartReport(event);
                        }
                    });
                }
            }
        }

        @Override // com.facebook.acra.anr.processmonitor.DefaultProcessErrorStateListener, com.facebook.acra.anr.processmonitor.ProcessErrorStateListener
        public void onStart() {
            C18960nH.A0F(MultiSignalANRDetector.this.mLogTag, "Started monitoring");
        }

        @Override // com.facebook.acra.anr.processmonitor.DefaultProcessErrorStateListener, com.facebook.acra.anr.processmonitor.ProcessErrorStateListener
        public boolean onErrorDetectOnOtherProcess(String str, String str2, String str3) {
            MultiSignalANRDetector.this.mProcessingThreadHandler.post(new Runnable() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.2.4
                public final /* synthetic */ long val$detectionTime;
                public final /* synthetic */ String val$msg;
                public final /* synthetic */ String val$processName;
                public final /* synthetic */ String val$tag;

                public AnonymousClass4(String str4, String str22, String str32, long j) {
                    str = str4;
                    str = str22;
                    str = str32;
                    j = j;
                }

                @Override // java.lang.Runnable
                public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                    MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
                    if (multiSignalANRDetector.mHasPendingReport) {
                        C060003y c060003y = multiSignalANRDetector.mAnrDetectorConfig.A07;
                        String str4 = str;
                        String str22 = str;
                        String str32 = str;
                        long j = j;
                        List list = c060003y.A0e;
                        if (list.size() < 5) {
                            StringBuilder sbA0n = AnonymousClass001.A0n(str4);
                            sbA0n.append(',');
                            sbA0n.append(j);
                            sbA0n.append(',');
                            sbA0n.append(str22);
                            sbA0n.append(',');
                            list.add(AnonymousClass001.A0e(str32, sbA0n));
                            C060003y.A00(c060003y);
                        }
                    }
                }
            });
            return true;
        }
    }

    /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$3 */
    public class C00713 implements C0M3 {

        /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$3$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
                multiSignalANRDetector.mMovedToBackground = false;
                if (multiSignalANRDetector.mProcessAnrErrorMonitorPaused) {
                    C18960nH.A0F(multiSignalANRDetector.mLogTag, "Resuming error state checks");
                    MultiSignalANRDetector.this.mProcessAnrErrorMonitor.resume();
                    MultiSignalANRDetector.this.mProcessAnrErrorMonitorPaused = false;
                }
            }
        }

        /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$3$2 */
        public class AnonymousClass2 implements Runnable {
            public AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C18960nH.A0F(MultiSignalANRDetector.this.mLogTag, "Moving to background");
                MultiSignalANRDetector.this.mMovedToBackground = true;
            }
        }

        public C00713() {
        }

        @Override // p000X.C0M3
        public void onBackground() {
            MultiSignalANRDetector.this.mProcessingThreadHandler.post(new Runnable() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.3.2
                public AnonymousClass2() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C18960nH.A0F(MultiSignalANRDetector.this.mLogTag, "Moving to background");
                    MultiSignalANRDetector.this.mMovedToBackground = true;
                }
            });
        }

        @Override // p000X.C0M3
        public void onForeground() {
            MultiSignalANRDetector.this.mProcessingThreadHandler.post(new Runnable() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.3.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
                    multiSignalANRDetector.mMovedToBackground = false;
                    if (multiSignalANRDetector.mProcessAnrErrorMonitorPaused) {
                        C18960nH.A0F(multiSignalANRDetector.mLogTag, "Resuming error state checks");
                        MultiSignalANRDetector.this.mProcessAnrErrorMonitor.resume();
                        MultiSignalANRDetector.this.mProcessAnrErrorMonitorPaused = false;
                    }
                }
            });
        }
    }

    /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$4 */
    public class RunnableC00724 implements Runnable {
        public final /* synthetic */ AbstractC09290Jw val$appStateUpdater;

        public RunnableC00724(AbstractC09290Jw abstractC09290Jw) {
            abstractC09290Jw = abstractC09290Jw;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!C19510oB.A09() && (C19510oB.A04 == null || !C19510oB.A04.A06)) {
                MultiSignalANRDetector.this.mMovedToBackground = true;
            }
            AbstractC09290Jw abstractC09290Jw = abstractC09290Jw;
            C0M3 c0m3 = MultiSignalANRDetector.this.mForegroundTransitionListener;
            List list = abstractC09290Jw.A00;
            synchronized (list) {
                list.add(c0m3);
            }
        }
    }

    /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$5 */
    public class RunnableC00735 implements Runnable {
        public final /* synthetic */ long val$curTime;
        public final /* synthetic */ boolean val$inForegroundV1;
        public final /* synthetic */ boolean val$inForegroundV2;
        public final /* synthetic */ String val$logData;
        public final /* synthetic */ String val$tracesFileName;
        public final /* synthetic */ long val$uptime;

        public RunnableC00735(String str, long j, String str2, long j2, boolean z, boolean z2) {
            str = str;
            j = j;
            str = str2;
            j = j2;
            z = z;
            z = z2;
        }

        @Override // java.lang.Runnable
        public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
            MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
            ActionOnSigquit actionOnSigquit = multiSignalANRDetector.getActionOnSigquit();
            if (actionOnSigquit == ActionOnSigquit.IGNORE) {
                C18960nH.A0F(multiSignalANRDetector.mLogTag, "Ignoring new sigquit");
                String str = str;
                if (str != null) {
                    AnonymousClass001.A0G(str).delete();
                }
                MultiSignalANRDetector.this.mSigquitDetector.cleanupAppStateFile();
                MultiSignalANRDetector multiSignalANRDetector2 = MultiSignalANRDetector.this;
                if (multiSignalANRDetector2.mHasPendingReport) {
                    C060003y c060003y = multiSignalANRDetector2.mAnrDetectorConfig.A07;
                    c060003y.A06 = j;
                    C060003y.A00(c060003y);
                    return;
                }
                return;
            }
            multiSignalANRDetector.mSigquitReceivedTime = multiSignalANRDetector.mLastSigquitReceivedTime;
            multiSignalANRDetector.mSigquitReceivedUptime = multiSignalANRDetector.mLastSigquitReceivedUptime;
            ActionOnSigquit actionOnSigquit2 = ActionOnSigquit.CLEAR_CURRENT_ERROR_STATE;
            String str2 = multiSignalANRDetector.mLogTag;
            if (actionOnSigquit == actionOnSigquit2) {
                C18960nH.A0F(str2, "Will clear error state");
                MultiSignalANRDetector.this.errorCleared();
            } else {
                C18960nH.A0F(str2, "Will start new report");
            }
            MultiSignalANRDetector multiSignalANRDetector3 = MultiSignalANRDetector.this;
            multiSignalANRDetector3.mSigquitCallbackUptime = j;
            multiSignalANRDetector3.mSigquitData = str;
            multiSignalANRDetector3.mSigquitFileName = str;
            multiSignalANRDetector3.mSigquitCallbackTime = j;
            Event event = Event.SIGQUIT_RECEIVED;
            multiSignalANRDetector3.setCurrentAnrState(event, z, z);
            SigquitRecord.updateRecords(j, MultiSignalANRDetector.this.mAnrDetectorConfig.A00());
            MultiSignalANRDetector.this.maybeStartReport(event);
        }
    }

    /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$6 */
    public class RunnableC00746 implements Runnable {
        public RunnableC00746() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MultiSignalANRDetector.this.mSigquitDetector.cleanupAppStateFile();
        }
    }

    /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$7 */
    public class RunnableC00757 implements Runnable {
        public RunnableC00757() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MultiSignalANRDetector.this.mainThreadUnblocked();
        }
    }

    /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$8 */
    public class C00768 extends Thread {
        public final /* synthetic */ TraceDataHook val$hook;

        public C00768(TraceDataHook traceDataHook) {
            traceDataHook = traceDataHook;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            MultiSignalANRDetector.this.mNativeLibraryInitializedCV.block();
            MultiSignalANRDetector.this.triggerSigquit(traceDataHook);
        }
    }

    public enum ActionOnSigquit {
        IGNORE,
        CLEAR_CURRENT_ERROR_STATE,
        START_REPORT
    }

    public enum Event {
        SIGQUIT_RECEIVED,
        AM_CONFIRMED,
        AM_EXPIRED,
        MT_UNBLOCKED,
        DIALOG_DISMISSED
    }

    public class OnMainThreadUnblockedRunnable implements Runnable {
        public long mUptimeMillisWhenSomethingCouldRunOnMainThread;

        public OnMainThreadUnblockedRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
            MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
            multiSignalANRDetector.mWaitingForMainThreadBlockedCheck = false;
            multiSignalANRDetector.setCurrentAnrState(Event.MT_UNBLOCKED);
            MultiSignalANRDetector multiSignalANRDetector2 = MultiSignalANRDetector.this;
            if (multiSignalANRDetector2.mHasPendingReport) {
                C060003y c060003y = multiSignalANRDetector2.mAnrDetectorConfig.A07;
                c060003y.A07 = this.mUptimeMillisWhenSomethingCouldRunOnMainThread;
                C060003y.A00(c060003y);
            }
            MultiSignalANRDetector multiSignalANRDetector3 = MultiSignalANRDetector.this;
            if (multiSignalANRDetector3.isCurrentStateNoAnrDetected()) {
                multiSignalANRDetector3.errorCleared();
            }
        }

        public void setUptimeMillis(long j) {
            this.mUptimeMillisWhenSomethingCouldRunOnMainThread = j;
        }
    }

    public interface TraceDataHook {
        void handleTracesExternally(String str);
    }

    public class TraceDataResult {
        public String tracesFilePath = null;
        public String errMsg = null;

        public String getErrMsg() {
            return this.errMsg;
        }

        public String getTracesFilePath() {
            return this.tracesFilePath;
        }

        public boolean setError(String str) {
            this.errMsg = str;
            this.tracesFilePath = null;
            return false;
        }

        public boolean setTracesFilePath(String str) {
            this.tracesFilePath = str;
            this.errMsg = null;
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void startReport(Event event) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String blackBoxTraceId;
        String longStallTraceId;
        String str;
        long j;
        long j2;
        long j3;
        long j4;
        String string;
        long j5;
        this.mHasPendingReport = true;
        this.mANRReportTime = SystemClock.uptimeMillis();
        ANRDetectorListener aNRDetectorListener = this.mAnrDetectorListener;
        if (aNRDetectorListener != null) {
            blackBoxTraceId = aNRDetectorListener.getBlackBoxTraceId();
            longStallTraceId = aNRDetectorListener.getLongStallTraceId();
            aNRDetectorListener.onStartANRDataCapture();
        } else {
            blackBoxTraceId = null;
            longStallTraceId = null;
        }
        if (event == Event.SIGQUIT_RECEIVED) {
            string = this.mSigquitData;
            str = this.mSigquitFileName;
            j2 = this.mSigquitCallbackUptime;
            j3 = this.mSigquitCallbackTime;
            j4 = this.mSigquitReceivedUptime;
            j = this.mSigquitReceivedTime;
            boolean z = (string == null && str == null) ? false : true;
            AnonymousClass041 anonymousClass041 = this.mAnrDetectorConfig;
            C060003y c060003y = anonymousClass041.A07;
            boolean zA1T = AnonymousClass001.A1T(this.mANRReportProvider);
            c060003y.A01(this.mDurationHistoryAtSigquitTime, this.mDurationHistoryAtTracesAvailableTime, this.mCurrentState, Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j), this.mSigQuitCode, this.mSigQuitPid, this.mSigQuitUid, blackBoxTraceId, longStallTraceId, string, str, anonymousClass041.A00, SystemClock.uptimeMillis(), this.mDetectorStartTime, zA1T, this.mStartedInForegroundV1, this.mStartedInForegroundV2, z, anonymousClass041.A0I);
            if (event == Event.AM_CONFIRMED) {
                addActivityManagerConfirmationDataToReport();
            }
            j5 = this.mLostErrorDetectionTime;
            if (j5 != 0) {
                C060003y c060003y2 = this.mAnrDetectorConfig.A07;
                c060003y2.A09 = j5;
                c060003y2.A01 = 3;
                C060003y.A00(c060003y2);
            }
            if (aNRDetectorListener == null) {
                aNRDetectorListener.onEndANRDataCapture();
                return;
            }
            return;
        }
        str = null;
        j = 0;
        j2 = 0;
        j3 = 0;
        j4 = 0;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        StackTraceDumper.dumpStackTraces(byteArrayOutputStream, null, null);
        string = byteArrayOutputStream.toString();
        AnonymousClass041 anonymousClass0412 = this.mAnrDetectorConfig;
        C060003y c060003y3 = anonymousClass0412.A07;
        boolean zA1T2 = AnonymousClass001.A1T(this.mANRReportProvider);
        c060003y3.A01(this.mDurationHistoryAtSigquitTime, this.mDurationHistoryAtTracesAvailableTime, this.mCurrentState, Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j), this.mSigQuitCode, this.mSigQuitPid, this.mSigQuitUid, blackBoxTraceId, longStallTraceId, string, str, anonymousClass0412.A00, SystemClock.uptimeMillis(), this.mDetectorStartTime, zA1T2, this.mStartedInForegroundV1, this.mStartedInForegroundV2, z, anonymousClass0412.A0I);
        if (event == Event.AM_CONFIRMED) {
        }
        j5 = this.mLostErrorDetectionTime;
        if (j5 != 0) {
        }
        if (aNRDetectorListener == null) {
        }
    }

    @Override // com.facebook.acra.anr.sigquit.SigquitDetectorListener
    public void onSigquitTracesAvailable(String str, String str2, boolean z, boolean z2) {
        if (this.mPaused) {
            return;
        }
        C18960nH.A0F(this.mLogTag, "On onSigquitTracesAvailable call");
        synchronized (this.mStartStopLock) {
            if (this.mRunning) {
                TraceDataHook traceDataHook = (TraceDataHook) this.mTracesHook.getAndSet(null);
                if (traceDataHook != null) {
                    traceDataHook.handleTracesExternally(str2);
                    return;
                }
                this.mDurationHistoryAtTracesAvailableTime = this.mProcessAnrErrorMonitor.getDurationHistory();
                InterfaceC19420o2 interfaceC19420o2 = this.mAnrStagesListener;
                if (interfaceC19420o2 != null) {
                    interfaceC19420o2.CUZ();
                }
                this.mProcessingThreadHandler.post(new Runnable() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.5
                    public final /* synthetic */ long val$curTime;
                    public final /* synthetic */ boolean val$inForegroundV1;
                    public final /* synthetic */ boolean val$inForegroundV2;
                    public final /* synthetic */ String val$logData;
                    public final /* synthetic */ String val$tracesFileName;
                    public final /* synthetic */ long val$uptime;

                    public RunnableC00735(String str22, long j, String str3, long j2, boolean z3, boolean z22) {
                        str = str22;
                        j = j;
                        str = str3;
                        j = j2;
                        z = z3;
                        z = z22;
                    }

                    @Override // java.lang.Runnable
                    public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                        MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
                        ActionOnSigquit actionOnSigquit = multiSignalANRDetector.getActionOnSigquit();
                        if (actionOnSigquit == ActionOnSigquit.IGNORE) {
                            C18960nH.A0F(multiSignalANRDetector.mLogTag, "Ignoring new sigquit");
                            String str3 = str;
                            if (str3 != null) {
                                AnonymousClass001.A0G(str3).delete();
                            }
                            MultiSignalANRDetector.this.mSigquitDetector.cleanupAppStateFile();
                            MultiSignalANRDetector multiSignalANRDetector2 = MultiSignalANRDetector.this;
                            if (multiSignalANRDetector2.mHasPendingReport) {
                                C060003y c060003y = multiSignalANRDetector2.mAnrDetectorConfig.A07;
                                c060003y.A06 = j;
                                C060003y.A00(c060003y);
                                return;
                            }
                            return;
                        }
                        multiSignalANRDetector.mSigquitReceivedTime = multiSignalANRDetector.mLastSigquitReceivedTime;
                        multiSignalANRDetector.mSigquitReceivedUptime = multiSignalANRDetector.mLastSigquitReceivedUptime;
                        ActionOnSigquit actionOnSigquit2 = ActionOnSigquit.CLEAR_CURRENT_ERROR_STATE;
                        String str22 = multiSignalANRDetector.mLogTag;
                        if (actionOnSigquit == actionOnSigquit2) {
                            C18960nH.A0F(str22, "Will clear error state");
                            MultiSignalANRDetector.this.errorCleared();
                        } else {
                            C18960nH.A0F(str22, "Will start new report");
                        }
                        MultiSignalANRDetector multiSignalANRDetector3 = MultiSignalANRDetector.this;
                        multiSignalANRDetector3.mSigquitCallbackUptime = j;
                        multiSignalANRDetector3.mSigquitData = str;
                        multiSignalANRDetector3.mSigquitFileName = str;
                        multiSignalANRDetector3.mSigquitCallbackTime = j;
                        Event event = Event.SIGQUIT_RECEIVED;
                        multiSignalANRDetector3.setCurrentAnrState(event, z, z);
                        SigquitRecord.updateRecords(j, MultiSignalANRDetector.this.mAnrDetectorConfig.A00());
                        MultiSignalANRDetector.this.maybeStartReport(event);
                    }
                });
            }
        }
    }

    @Override // com.facebook.acra.anr.IANRDetector
    public void pause() {
        this.mPaused = true;
        this.mProcessAnrErrorMonitor.pause();
        this.mSigquitDetector.stopDetector();
    }

    @Override // com.facebook.acra.anr.IANRDetector
    public void resume() {
        this.mPaused = false;
        this.mProcessAnrErrorMonitor.resume();
        this.mSigquitDetector.startDetector();
    }

    /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$9 */
    public abstract /* synthetic */ class AbstractC00779 {
        public static final /* synthetic */ int[] $SwitchMap$com$facebook$reliability$anr$AnrState;

        static {
            int[] iArr = new int[AnonymousClass048.values().length];
            $SwitchMap$com$facebook$reliability$anr$AnrState = iArr;
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[3] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[4] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[5] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[8] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[9] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[6] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[7] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public static /* synthetic */ int access$1912(MultiSignalANRDetector multiSignalANRDetector, int i) {
        int i2 = multiSignalANRDetector.mErrorCheckCounter + i;
        multiSignalANRDetector.mErrorCheckCounter = i2;
        return i2;
    }

    private void addActivityManagerConfirmationDataToReport() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        C060003y c060003y = this.mAnrDetectorConfig.A07;
        String str = this.mSystemErrorMessage;
        String str2 = this.mSystemErrorTag;
        long j = this.mSystemErrorUptime;
        c060003y.A0O = str;
        c060003y.A0P = str2;
        c060003y.A08 = j;
        C060003y.A00(c060003y);
    }

    private void addInfoToReport(Event event) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if (event == Event.SIGQUIT_RECEIVED) {
            addSigquitDataToReport();
        } else {
            if (event != Event.AM_CONFIRMED) {
                throw AnonymousClass001.A0L("Event should be SIGQUIT_RECEIVED or AM_CONFIRMED");
            }
            addActivityManagerConfirmationDataToReport();
        }
    }

    private void addSigquitDataToReport() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        C060003y c060003y = this.mAnrDetectorConfig.A07;
        String str = this.mSigquitData;
        String str2 = this.mSigquitFileName;
        long j = this.mSigquitCallbackUptime;
        long j2 = this.mSigquitCallbackTime;
        long j3 = this.mSigquitReceivedUptime;
        long j4 = this.mSigquitReceivedTime;
        C0FD c0fd = this.mDurationHistoryAtSigquitTime;
        C0FD c0fd2 = this.mDurationHistoryAtTracesAvailableTime;
        c060003y.A0M = str;
        c060003y.A0N = str2;
        c060003y.A0Q = null;
        c060003y.A0V = true;
        c060003y.A0H = Long.valueOf(j);
        c060003y.A0G = Long.valueOf(j2);
        c060003y.A0J = Long.valueOf(j3);
        c060003y.A0I = Long.valueOf(j4);
        c060003y.A0C = c0fd;
        c060003y.A0D = c0fd2;
        C060003y.A00(c060003y);
    }

    public void errorCleared() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        C18960nH.A0O(this.mLogTag, "Clearing error state has pending report %b", Boolean.valueOf(this.mHasPendingReport));
        if (this.mHasPendingReport) {
            long jUptimeMillis = SystemClock.uptimeMillis() - this.mANRReportTime;
            C060003y c060003y = this.mAnrDetectorConfig.A07;
            c060003y.A0B = jUptimeMillis;
            C060003y.A00(c060003y);
            c060003y.A0R = false;
            this.mHasPendingReport = false;
        }
        this.mSystemErrorMessage = null;
        this.mSystemErrorTag = null;
        this.mSystemErrorUptime = 0L;
        this.mSigquitReceivedUptime = 0L;
        this.mSigquitReceivedTime = 0L;
        this.mSigquitCallbackUptime = 0L;
        this.mSigquitData = null;
        this.mSigquitFileName = null;
        this.mSigquitCallbackTime = 0L;
    }

    public ActionOnSigquit getActionOnSigquit() {
        AnonymousClass048 anonymousClass048 = this.mCurrentState;
        return (anonymousClass048 == AnonymousClass048.A04 || anonymousClass048 == AnonymousClass048.A05 || anonymousClass048 == AnonymousClass048.A06) ? ActionOnSigquit.START_REPORT : ActionOnSigquit.IGNORE;
    }

    public static MultiSignalANRDetector getInstance(AnonymousClass041 anonymousClass041, InterfaceC19420o2 interfaceC19420o2) {
        Map map = sInstances;
        MultiSignalANRDetector multiSignalANRDetector = (MultiSignalANRDetector) map.get(anonymousClass041);
        if (multiSignalANRDetector == null) {
            multiSignalANRDetector = new MultiSignalANRDetector(anonymousClass041, interfaceC19420o2);
            map.put(anonymousClass041, multiSignalANRDetector);
        }
        multiSignalANRDetector.mLogTag = AbstractC10760Rg.A0Z("MultiSignalANRDetector", anonymousClass041.A0E ? "Lacrima" : "Acra");
        return multiSignalANRDetector;
    }

    public static MultiSignalANRDetector getTestInstance(AnonymousClass041 anonymousClass041, SigquitDetector sigquitDetector, HandlerThread handlerThread) {
        throw new AssertionError();
    }

    public static void getTraceDataFromHook(TraceDataHook traceDataHook) {
        Iterator it = sInstances.values().iterator();
        if (it.hasNext()) {
            MultiSignalANRDetector multiSignalANRDetector = (MultiSignalANRDetector) it.next();
            if (multiSignalANRDetector.mNativeLibraryInitialized.get()) {
                multiSignalANRDetector.triggerSigquit(traceDataHook);
            } else {
                new Thread() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.8
                    public final /* synthetic */ TraceDataHook val$hook;

                    public C00768(TraceDataHook traceDataHook2) {
                        traceDataHook = traceDataHook2;
                    }

                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        MultiSignalANRDetector.this.mNativeLibraryInitializedCV.block();
                        MultiSignalANRDetector.this.triggerSigquit(traceDataHook);
                    }
                }.start();
            }
        }
    }

    public boolean isCurrentStateNoAnrDetected() {
        return this.mCurrentState == AnonymousClass048.A04;
    }

    private boolean isCurrentStateUnconfirmed() {
        AnonymousClass048 anonymousClass048 = this.mCurrentState;
        return anonymousClass048 == AnonymousClass048.A0A || anonymousClass048 == AnonymousClass048.A0B;
    }

    private boolean isDebuggerConnected() {
        return false;
    }

    public static boolean isTest() {
        return false;
    }

    private void logUnexpectedStateTransition(Event event) {
        ANRReportProvider aNRReportProvider;
        C18960nH.A0O(this.mLogTag, "Unexpected event %s received in state %s", event, this.mCurrentState);
        if (event == Event.SIGQUIT_RECEIVED || (aNRReportProvider = this.mANRReportProvider) == null) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Unexpected event ");
        sbA0k.append(event);
        sbA0k.append(" received in state ");
        aNRReportProvider.reportSoftError("Unexpected event", AnonymousClass001.A0P(AnonymousClass001.A0b(this.mCurrentState, sbA0k)));
    }

    public void mainThreadUnblocked() {
        C18960nH.A0F(this.mLogTag, "Running on the main thread");
        OnMainThreadUnblockedRunnable onMainThreadUnblockedRunnable = this.mOnMainThreadUnblockedRunnable;
        onMainThreadUnblockedRunnable.mUptimeMillisWhenSomethingCouldRunOnMainThread = SystemClock.uptimeMillis();
        this.mProcessingThreadHandler.post(onMainThreadUnblockedRunnable);
    }

    private void maybeStartMainThreadBlockedCheck() {
        if (this.mWaitingForMainThreadBlockedCheck) {
            return;
        }
        AnonymousClass048 anonymousClass048 = this.mCurrentState;
        if (anonymousClass048 == AnonymousClass048.A0A || anonymousClass048 == AnonymousClass048.A05) {
            C18960nH.A0F(this.mLogTag, "Posting main thread check");
            this.mWaitingForMainThreadBlockedCheck = true;
            this.mAnrDetectorConfig.A05.post(new Runnable() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.7
                public RunnableC00757() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    MultiSignalANRDetector.this.mainThreadUnblocked();
                }
            });
        }
    }

    public void maybeStartReport(Event event) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String str;
        C18960nH.A0O(this.mLogTag, "On maybeStartReport event: %s has pending report %b", event, Boolean.valueOf(this.mHasPendingReport));
        if (this.mHasPendingReport) {
            addInfoToReport(event);
            return;
        }
        if (this.mStartedInForegroundV2 || this.mStartedInForegroundV1) {
            boolean zShouldUploadAnrReports = shouldUploadAnrReports();
            maybeStartTimerForActivityManagerConfirmation();
            if (zShouldUploadAnrReports) {
                C18960nH.A0F(this.mLogTag, "Reporting ANR start");
                try {
                    startReport(event);
                    return;
                } catch (IOException e) {
                    C18960nH.A0Q(this.mLogTag, e, "Error starting ANR report");
                    this.mHasPendingReport = false;
                    return;
                }
            }
            C060003y c060003y = this.mAnrDetectorConfig.A07;
            boolean z = this.mStartedInForegroundV1;
            boolean z2 = this.mStartedInForegroundV2;
            c060003y.A0S = z;
            c060003y.A0T = z2;
            C060003y.A00(c060003y);
        }
        if (event != Event.SIGQUIT_RECEIVED || (str = this.mSigquitFileName) == null) {
            return;
        }
        AnonymousClass001.A0G(str).delete();
    }

    private void maybeStartTimerForActivityManagerConfirmation() {
        if (this.mWaitingForConfirmation || this.mAnrDetectorConfig.A03 <= 0 || !isCurrentStateUnconfirmed()) {
            return;
        }
        C18960nH.A0F(this.mLogTag, "Starting timer for AM confirmation");
        this.mWaitingForConfirmation = true;
        this.mProcessingThreadHandler.postDelayed(this.mConfirmationExpiredRunnable, this.mAnrDetectorConfig.A03);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void setASLState(Event event, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = event == Event.SIGQUIT_RECEIVED;
        AbstractC09290Jw abstractC09290Jw = this.mAnrDetectorConfig.A06;
        RunnableC00746 runnableC00746 = null;
        if (z4) {
            RunnableC00746 runnableC007462 = new Runnable() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.6
                public RunnableC00746() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    MultiSignalANRDetector.this.mSigquitDetector.cleanupAppStateFile();
                }
            };
            if (abstractC09290Jw == null) {
                runnableC007462.run();
            } else {
                runnableC00746 = runnableC007462;
            }
        }
        AnonymousClass048 anonymousClass048 = this.mCurrentState;
        if (anonymousClass048 != AnonymousClass048.A0A) {
            z3 = anonymousClass048 == AnonymousClass048.A05;
        }
        if (abstractC09290Jw == null) {
            if (!z3) {
                return;
            }
        } else if (z4 && z3) {
            C059903x.A01(((AnonymousClass040) abstractC09290Jw).A00, anonymousClass048);
            if (runnableC00746 != null) {
                runnableC00746.run();
            }
        } else {
            z2 = C19510oB.A09();
            z = C19510oB.A04 == null ? false : C19510oB.A04.A06;
            C059903x.A01(((AnonymousClass040) abstractC09290Jw).A00, this.mCurrentState);
            if (runnableC00746 != null) {
                runnableC00746.run();
            }
            if (!z3) {
            }
        }
        this.mStartedInForegroundV1 = z;
        this.mStartedInForegroundV2 = z2;
    }

    private boolean shouldUploadAnrReports() {
        ANRReportProvider aNRReportProvider = this.mANRReportProvider;
        return aNRReportProvider != null ? aNRReportProvider.shouldCollectAndUploadANRReports() : this.mAnrDetectorConfig.A0D;
    }

    public void triggerSigquit(TraceDataHook traceDataHook) {
        this.mSigquitHook.set(traceDataHook);
        this.mSigquitDetector.doNotIgnoreNextSiguit();
        Process.sendSignal(Process.myPid(), 3);
    }

    @Override // com.facebook.acra.anr.IANRDetector
    public long getANRReceivedTime() {
        return this.mSigquitReceivedTime;
    }

    @Override // com.facebook.acra.anr.IANRDetector
    public long getANRReceivedUpTime() {
        return this.mSigquitReceivedUptime;
    }

    public AnonymousClass048 getCurrentState() {
        throw new AssertionError();
    }

    public ProcessErrorStateListener getErrorMonitorListener() {
        throw new AssertionError();
    }

    @Override // com.facebook.acra.anr.IANRDetector
    public void nativeLibraryLoaded(boolean z) {
        this.mSigquitDetector.init(this.mAnrDetectorConfig, shouldUploadAnrReports());
        this.mSigquitDetector.installSignalHandler(this.mProcessingThreadHandler, z);
        this.mNativeLibraryInitialized.set(true);
        this.mNativeLibraryInitializedCV.open();
    }

    @Override // com.facebook.acra.anr.sigquit.SigquitDetectorListener
    public void onHookedMethods(boolean z) {
        synchronized (this.mStartStopLock) {
            this.mNativeHookInPlace = z;
        }
    }

    @Override // com.facebook.acra.anr.sigquit.SigquitDetectorListener
    public void onSigquit(boolean z, long j, long j2, long j3) {
        if (this.mPaused) {
            return;
        }
        Object andSet = this.mSigquitHook.getAndSet(null);
        if (andSet != null) {
            this.mTracesHook.set(andSet);
            return;
        }
        this.mLastSigquitReceivedUptime = SystemClock.uptimeMillis();
        this.mLastSigquitReceivedTime = System.currentTimeMillis();
        if (z) {
            this.mSigQuitCode = Long.valueOf(j);
            this.mSigQuitPid = Long.valueOf(j2);
            this.mSigQuitUid = Long.valueOf(j3);
        }
        this.mDurationHistoryAtSigquitTime = this.mProcessAnrErrorMonitor.getDurationHistory();
        InterfaceC19420o2 interfaceC19420o2 = this.mAnrStagesListener;
        if (interfaceC19420o2 != null) {
            interfaceC19420o2.CUY();
        }
    }

    public void setAnrErrorMonitor(ProcessAnrErrorMonitor processAnrErrorMonitor) {
        throw new AssertionError();
    }

    public void setCurrentAnrState(Event event, boolean z, boolean z2) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        AnonymousClass048 anonymousClass048;
        C18960nH.A0O(this.mLogTag, "Transitioning from %s event %s inFgV1: %b inFgV2: %b", this.mCurrentState, event, Boolean.valueOf(z), Boolean.valueOf(z2));
        AnonymousClass048 anonymousClass0482 = this.mCurrentState;
        switch (anonymousClass0482.ordinal()) {
            case 0:
                setCurrentAnrStateFromNoAnrDetected(event);
                break;
            case 1:
            case 2:
            default:
                throw AnonymousClass001.A0P(AnonymousClass001.A0Z(anonymousClass0482, "Unknown state: ", AnonymousClass001.A0k()));
            case 3:
                setCurrentAnrStateFromSigquitReceivedAmUnconfirmedMtBlocked(event);
                break;
            case 4:
                setCurrentAnrStateFromSigquitReceivedAmConfirmedMtBlocked(event);
                break;
            case 5:
                setCurrentAnrStateFromSigquitReceivedAmConfirmedMtUnblocked(event);
                break;
            case 6:
                setCurrentAnrStateFromSigquitReceivedAmUnconfirmedMtUnblocked(event);
                break;
            case 7:
                setCurrentAnrStateFromSigquitReceivedAmExpiredMtBlocked(event);
                break;
            case 8:
                setCurrentAnrStateFromNoSigquitAmConfirmedMtBlocked(event);
                break;
            case 9:
                setCurrentAnrStateFromNoSigquitAmConfirmedMtUnblocked(event);
                break;
        }
        setASLState(event, z, z2);
        maybeStartMainThreadBlockedCheck();
        AnonymousClass048 anonymousClass0483 = this.mCurrentState;
        if (anonymousClass0482 == anonymousClass0483 || anonymousClass0482 == (anonymousClass048 = AnonymousClass048.A04) || anonymousClass0483 == anonymousClass048) {
            return;
        }
        C060003y c060003y = this.mAnrDetectorConfig.A07;
        c060003y.A0E = anonymousClass0483;
        if (c060003y.A0R) {
            C060003y.A00(c060003y);
        }
    }

    public void setInternalState(AnonymousClass048 anonymousClass048) {
        throw new AssertionError();
    }

    @Override // com.facebook.acra.anr.IANRDetector
    public void start() {
        synchronized (this.mStartStopLock) {
            if (!this.mRunning) {
                C18960nH.A0F(this.mLogTag, "Starting");
                this.mRunning = true;
                this.mDetectorStartTime = SystemClock.uptimeMillis();
                this.mProcessAnrErrorMonitor.startMonitoringAfterDelay(this.mErrorMonitorListener, 0L);
                AbstractC09290Jw abstractC09290Jw = this.mAnrDetectorConfig.A06;
                if (abstractC09290Jw != null) {
                    this.mProcessingThreadHandler.post(new Runnable() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.4
                        public final /* synthetic */ AbstractC09290Jw val$appStateUpdater;

                        public RunnableC00724(AbstractC09290Jw abstractC09290Jw2) {
                            abstractC09290Jw = abstractC09290Jw2;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            if (!C19510oB.A09() && (C19510oB.A04 == null || !C19510oB.A04.A06)) {
                                MultiSignalANRDetector.this.mMovedToBackground = true;
                            }
                            AbstractC09290Jw abstractC09290Jw2 = abstractC09290Jw;
                            C0M3 c0m3 = MultiSignalANRDetector.this.mForegroundTransitionListener;
                            List list = abstractC09290Jw2.A00;
                            synchronized (list) {
                                list.add(c0m3);
                            }
                        }
                    });
                }
            }
        }
    }

    public void startForTesting() {
        throw new AssertionError();
    }

    @Override // com.facebook.acra.anr.IANRDetector
    public void stop(IANRDetector.ANRDetectorStopListener aNRDetectorStopListener) {
        synchronized (this.mStartStopLock) {
            if (this.mRunning) {
                C18960nH.A0F(this.mLogTag, "Stopping");
                this.mRunning = false;
                this.mProcessAnrErrorMonitor.stopMonitoring();
                this.mProcessingThreadHandler.removeCallbacks(this.mConfirmationExpiredRunnable);
                if (this.mNativeHookInPlace) {
                    this.mSigquitDetector.stopDetector();
                }
                AbstractC09290Jw abstractC09290Jw = this.mAnrDetectorConfig.A06;
                if (abstractC09290Jw != null) {
                    C0M3 c0m3 = this.mForegroundTransitionListener;
                    List list = abstractC09290Jw.A00;
                    synchronized (list) {
                        list.remove(c0m3);
                    }
                }
                if (aNRDetectorStopListener != null) {
                    aNRDetectorStopListener.onStop();
                }
            }
        }
    }

    public MultiSignalANRDetector(AnonymousClass041 anonymousClass041, SigquitDetector sigquitDetector, HandlerThread handlerThread) {
        this.mLogTag = "MultiSignalANRDetector";
        this.mStartStopLock = AnonymousClass001.A0S();
        this.mNativeLibraryInitialized = new AtomicBoolean(false);
        this.mNativeLibraryInitializedCV = new ConditionVariable();
        this.mSigquitHook = new AtomicReference();
        this.mTracesHook = new AtomicReference();
        this.mDurationHistoryAtSigquitTime = null;
        this.mDurationHistoryAtTracesAvailableTime = null;
        this.mOnMainThreadUnblockedRunnable = new OnMainThreadUnblockedRunnable();
        this.mConfirmationExpiredRunnable = new Runnable() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.1
            public RunnableC00691() {
            }

            @Override // java.lang.Runnable
            public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                C18960nH.A0F(MultiSignalANRDetector.this.mLogTag, "On confirmation expired");
                MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
                if (multiSignalANRDetector.mWaitingForConfirmation) {
                    multiSignalANRDetector.setCurrentAnrState(Event.AM_EXPIRED);
                    MultiSignalANRDetector multiSignalANRDetector2 = MultiSignalANRDetector.this;
                    multiSignalANRDetector2.mWaitingForConfirmation = false;
                    if (multiSignalANRDetector2.mHasPendingReport) {
                        C060003y c060003y = multiSignalANRDetector2.mAnrDetectorConfig.A07;
                        c060003y.A03 = SystemClock.uptimeMillis();
                        C060003y.A00(c060003y);
                    }
                    MultiSignalANRDetector multiSignalANRDetector3 = MultiSignalANRDetector.this;
                    if (multiSignalANRDetector3.isCurrentStateNoAnrDetected()) {
                        multiSignalANRDetector3.errorCleared();
                    }
                }
            }
        };
        this.mErrorMonitorListener = new DefaultProcessErrorStateListener() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.2

            /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$2$1 */
            public class AnonymousClass1 implements Runnable {
                public final /* synthetic */ String val$msg;
                public final /* synthetic */ String val$tag;

                public AnonymousClass1(String str3, String str22) {
                    str = str3;
                    str = str22;
                }

                @Override // java.lang.Runnable
                public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                    MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
                    C18960nH.A0O(multiSignalANRDetector.mLogTag, "On error detected waiting for confirmation %b", Boolean.valueOf(multiSignalANRDetector.mWaitingForConfirmation));
                    MultiSignalANRDetector multiSignalANRDetector2 = MultiSignalANRDetector.this;
                    multiSignalANRDetector2.mSystemErrorMessage = str;
                    multiSignalANRDetector2.mSystemErrorTag = str;
                    multiSignalANRDetector2.mSystemErrorUptime = SystemClock.uptimeMillis();
                    Event event = Event.AM_CONFIRMED;
                    multiSignalANRDetector2.setCurrentAnrState(event);
                    MultiSignalANRDetector multiSignalANRDetector3 = MultiSignalANRDetector.this;
                    if (multiSignalANRDetector3.mWaitingForConfirmation) {
                        multiSignalANRDetector3.mProcessingThreadHandler.removeCallbacks(multiSignalANRDetector3.mConfirmationExpiredRunnable);
                        multiSignalANRDetector3 = MultiSignalANRDetector.this;
                        multiSignalANRDetector3.mWaitingForConfirmation = false;
                    }
                    multiSignalANRDetector3.maybeStartReport(event);
                }
            }

            /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$2$2 */
            public class AnonymousClass2 implements Runnable {
                public AnonymousClass2() {
                }

                @Override // java.lang.Runnable
                public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                    MultiSignalANRDetector.this.setCurrentAnrState(Event.DIALOG_DISMISSED);
                    MultiSignalANRDetector.this.errorCleared();
                }
            }

            /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$2$3 */
            public class AnonymousClass3 implements Runnable {
                public AnonymousClass3() {
                }

                @Override // java.lang.Runnable
                public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                    MultiSignalANRDetector multiSignalANRDetector2 = MultiSignalANRDetector.this;
                    if (multiSignalANRDetector2.mHasPendingReport) {
                        C060003y c060003y = multiSignalANRDetector2.mAnrDetectorConfig.A07;
                        c060003y.A09 = multiSignalANRDetector2.mLostErrorDetectionTime;
                        c060003y.A01 = 3;
                        C060003y.A00(c060003y);
                    }
                }
            }

            /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$2$4 */
            public class AnonymousClass4 implements Runnable {
                public final /* synthetic */ long val$detectionTime;
                public final /* synthetic */ String val$msg;
                public final /* synthetic */ String val$processName;
                public final /* synthetic */ String val$tag;

                public AnonymousClass4(String str4, String str22, String str32, long j) {
                    str = str4;
                    str = str22;
                    str = str32;
                    j = j;
                }

                @Override // java.lang.Runnable
                public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                    MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
                    if (multiSignalANRDetector.mHasPendingReport) {
                        C060003y c060003y = multiSignalANRDetector.mAnrDetectorConfig.A07;
                        String str4 = str;
                        String str22 = str;
                        String str32 = str;
                        long j = j;
                        List list = c060003y.A0e;
                        if (list.size() < 5) {
                            StringBuilder sbA0n = AnonymousClass001.A0n(str4);
                            sbA0n.append(',');
                            sbA0n.append(j);
                            sbA0n.append(',');
                            sbA0n.append(str22);
                            sbA0n.append(',');
                            list.add(AnonymousClass001.A0e(str32, sbA0n));
                            C060003y.A00(c060003y);
                        }
                    }
                }
            }

            /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$2$5 */
            public class AnonymousClass5 implements Runnable {
                public AnonymousClass5() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    MultiSignalANRDetector multiSignalANRDetector2 = MultiSignalANRDetector.this;
                    if (multiSignalANRDetector2.mMovedToBackground) {
                        MultiSignalANRDetector.access$1912(multiSignalANRDetector2, 1);
                        if (multiSignalANRDetector2.mErrorCheckCounter % multiSignalANRDetector2.mAnrDetectorConfig.A01 == 0) {
                            C18960nH.A0F(multiSignalANRDetector2.mLogTag, "Pausing error state checks");
                            MultiSignalANRDetector.this.mProcessAnrErrorMonitor.pause();
                            MultiSignalANRDetector.this.mProcessAnrErrorMonitorPaused = true;
                        }
                    }
                }
            }

            public C00702() {
            }

            @Override // com.facebook.acra.anr.processmonitor.DefaultProcessErrorStateListener, com.facebook.acra.anr.processmonitor.ProcessErrorStateListener
            public void onCheckFailed() {
                C18960nH.A0E(MultiSignalANRDetector.this.mLogTag, "onCheckFailed");
                MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
                multiSignalANRDetector.mLostErrorDetectionTime = SystemClock.uptimeMillis();
                multiSignalANRDetector.mProcessingThreadHandler.post(new Runnable() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.2.3
                    public AnonymousClass3() {
                    }

                    @Override // java.lang.Runnable
                    public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                        MultiSignalANRDetector multiSignalANRDetector2 = MultiSignalANRDetector.this;
                        if (multiSignalANRDetector2.mHasPendingReport) {
                            C060003y c060003y = multiSignalANRDetector2.mAnrDetectorConfig.A07;
                            c060003y.A09 = multiSignalANRDetector2.mLostErrorDetectionTime;
                            c060003y.A01 = 3;
                            C060003y.A00(c060003y);
                        }
                    }
                });
            }

            @Override // com.facebook.acra.anr.processmonitor.DefaultProcessErrorStateListener, com.facebook.acra.anr.processmonitor.ProcessErrorStateListener
            public void onCheckPerformed() {
                MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
                if (multiSignalANRDetector.mAnrDetectorConfig.A01 > 0) {
                    multiSignalANRDetector.mProcessingThreadHandler.post(new Runnable() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.2.5
                        public AnonymousClass5() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            MultiSignalANRDetector multiSignalANRDetector2 = MultiSignalANRDetector.this;
                            if (multiSignalANRDetector2.mMovedToBackground) {
                                MultiSignalANRDetector.access$1912(multiSignalANRDetector2, 1);
                                if (multiSignalANRDetector2.mErrorCheckCounter % multiSignalANRDetector2.mAnrDetectorConfig.A01 == 0) {
                                    C18960nH.A0F(multiSignalANRDetector2.mLogTag, "Pausing error state checks");
                                    MultiSignalANRDetector.this.mProcessAnrErrorMonitor.pause();
                                    MultiSignalANRDetector.this.mProcessAnrErrorMonitorPaused = true;
                                }
                            }
                        }
                    });
                }
            }

            @Override // com.facebook.acra.anr.processmonitor.DefaultProcessErrorStateListener, com.facebook.acra.anr.processmonitor.ProcessErrorStateListener
            public void onErrorCleared() {
                C18960nH.A0F(MultiSignalANRDetector.this.mLogTag, "On onErrorCleared");
                InterfaceC19420o2 interfaceC19420o2 = MultiSignalANRDetector.this.mAnrStagesListener;
                if (interfaceC19420o2 != null) {
                    interfaceC19420o2.CMW();
                }
                MultiSignalANRDetector.this.mProcessingThreadHandler.post(new Runnable() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.2.2
                    public AnonymousClass2() {
                    }

                    @Override // java.lang.Runnable
                    public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                        MultiSignalANRDetector.this.setCurrentAnrState(Event.DIALOG_DISMISSED);
                        MultiSignalANRDetector.this.errorCleared();
                    }
                });
            }

            @Override // com.facebook.acra.anr.processmonitor.DefaultProcessErrorStateListener, com.facebook.acra.anr.processmonitor.ProcessErrorStateListener
            public void onErrorDetected(String str3, String str22) {
                C18960nH.A0O(MultiSignalANRDetector.this.mLogTag, "On error detected %s %s", str3, str22);
                synchronized (MultiSignalANRDetector.this.mStartStopLock) {
                    if (MultiSignalANRDetector.this.mRunning) {
                        InterfaceC19420o2 interfaceC19420o2 = MultiSignalANRDetector.this.mAnrStagesListener;
                        if (interfaceC19420o2 != null) {
                            interfaceC19420o2.CMV();
                        }
                        MultiSignalANRDetector.this.mProcessingThreadHandler.post(new Runnable() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.2.1
                            public final /* synthetic */ String val$msg;
                            public final /* synthetic */ String val$tag;

                            public AnonymousClass1(String str32, String str222) {
                                str = str32;
                                str = str222;
                            }

                            @Override // java.lang.Runnable
                            public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                                MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
                                C18960nH.A0O(multiSignalANRDetector.mLogTag, "On error detected waiting for confirmation %b", Boolean.valueOf(multiSignalANRDetector.mWaitingForConfirmation));
                                MultiSignalANRDetector multiSignalANRDetector2 = MultiSignalANRDetector.this;
                                multiSignalANRDetector2.mSystemErrorMessage = str;
                                multiSignalANRDetector2.mSystemErrorTag = str;
                                multiSignalANRDetector2.mSystemErrorUptime = SystemClock.uptimeMillis();
                                Event event = Event.AM_CONFIRMED;
                                multiSignalANRDetector2.setCurrentAnrState(event);
                                MultiSignalANRDetector multiSignalANRDetector3 = MultiSignalANRDetector.this;
                                if (multiSignalANRDetector3.mWaitingForConfirmation) {
                                    multiSignalANRDetector3.mProcessingThreadHandler.removeCallbacks(multiSignalANRDetector3.mConfirmationExpiredRunnable);
                                    multiSignalANRDetector3 = MultiSignalANRDetector.this;
                                    multiSignalANRDetector3.mWaitingForConfirmation = false;
                                }
                                multiSignalANRDetector3.maybeStartReport(event);
                            }
                        });
                    }
                }
            }

            @Override // com.facebook.acra.anr.processmonitor.DefaultProcessErrorStateListener, com.facebook.acra.anr.processmonitor.ProcessErrorStateListener
            public void onStart() {
                C18960nH.A0F(MultiSignalANRDetector.this.mLogTag, "Started monitoring");
            }

            @Override // com.facebook.acra.anr.processmonitor.DefaultProcessErrorStateListener, com.facebook.acra.anr.processmonitor.ProcessErrorStateListener
            public boolean onErrorDetectOnOtherProcess(String str4, String str22, String str32) {
                MultiSignalANRDetector.this.mProcessingThreadHandler.post(new Runnable() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.2.4
                    public final /* synthetic */ long val$detectionTime;
                    public final /* synthetic */ String val$msg;
                    public final /* synthetic */ String val$processName;
                    public final /* synthetic */ String val$tag;

                    public AnonymousClass4(String str42, String str222, String str322, long j) {
                        str = str42;
                        str = str222;
                        str = str322;
                        j = j;
                    }

                    @Override // java.lang.Runnable
                    public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                        MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
                        if (multiSignalANRDetector.mHasPendingReport) {
                            C060003y c060003y = multiSignalANRDetector.mAnrDetectorConfig.A07;
                            String str42 = str;
                            String str222 = str;
                            String str322 = str;
                            long j = j;
                            List list = c060003y.A0e;
                            if (list.size() < 5) {
                                StringBuilder sbA0n = AnonymousClass001.A0n(str42);
                                sbA0n.append(',');
                                sbA0n.append(j);
                                sbA0n.append(',');
                                sbA0n.append(str222);
                                sbA0n.append(',');
                                list.add(AnonymousClass001.A0e(str322, sbA0n));
                                C060003y.A00(c060003y);
                            }
                        }
                    }
                });
                return true;
            }
        };
        this.mForegroundTransitionListener = new C0M3() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.3

            /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$3$1 */
            public class AnonymousClass1 implements Runnable {
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
                    multiSignalANRDetector.mMovedToBackground = false;
                    if (multiSignalANRDetector.mProcessAnrErrorMonitorPaused) {
                        C18960nH.A0F(multiSignalANRDetector.mLogTag, "Resuming error state checks");
                        MultiSignalANRDetector.this.mProcessAnrErrorMonitor.resume();
                        MultiSignalANRDetector.this.mProcessAnrErrorMonitorPaused = false;
                    }
                }
            }

            /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$3$2 */
            public class AnonymousClass2 implements Runnable {
                public AnonymousClass2() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C18960nH.A0F(MultiSignalANRDetector.this.mLogTag, "Moving to background");
                    MultiSignalANRDetector.this.mMovedToBackground = true;
                }
            }

            public C00713() {
            }

            @Override // p000X.C0M3
            public void onBackground() {
                MultiSignalANRDetector.this.mProcessingThreadHandler.post(new Runnable() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.3.2
                    public AnonymousClass2() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        C18960nH.A0F(MultiSignalANRDetector.this.mLogTag, "Moving to background");
                        MultiSignalANRDetector.this.mMovedToBackground = true;
                    }
                });
            }

            @Override // p000X.C0M3
            public void onForeground() {
                MultiSignalANRDetector.this.mProcessingThreadHandler.post(new Runnable() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.3.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
                        multiSignalANRDetector.mMovedToBackground = false;
                        if (multiSignalANRDetector.mProcessAnrErrorMonitorPaused) {
                            C18960nH.A0F(multiSignalANRDetector.mLogTag, "Resuming error state checks");
                            MultiSignalANRDetector.this.mProcessAnrErrorMonitor.resume();
                            MultiSignalANRDetector.this.mProcessAnrErrorMonitorPaused = false;
                        }
                    }
                });
            }
        };
        this.mAnrDetectorConfig = anonymousClass041;
        this.mSigquitDetector = sigquitDetector;
        this.mCurrentState = AnonymousClass048.A04;
        this.mProcessAnrErrorMonitor = new ProcessAnrErrorMonitor(anonymousClass041.A04, anonymousClass041.A0A, false, anonymousClass041.A02, true, 0, 0, 0);
        this.mProcessingThread = handlerThread;
        this.mAnrStagesListener = null;
        this.mProcessingThreadHandler = AnonymousClass001.A0A(handlerThread);
    }

    private void setCurrentAnrStateFromNoAnrDetected(Event event) {
        AnonymousClass048 anonymousClass048;
        int iOrdinal = event.ordinal();
        if (iOrdinal == 0) {
            anonymousClass048 = AnonymousClass048.A0A;
        } else {
            if (iOrdinal != 1) {
                if (iOrdinal != 3) {
                    logUnexpectedStateTransition(event);
                    return;
                }
                return;
            }
            anonymousClass048 = AnonymousClass048.A05;
        }
        this.mCurrentState = anonymousClass048;
    }

    private void setCurrentAnrStateFromNoSigquitAmConfirmedMtBlocked(Event event) {
        AnonymousClass048 anonymousClass048;
        int iOrdinal = event.ordinal();
        if (iOrdinal == 0) {
            anonymousClass048 = AnonymousClass048.A07;
        } else if (iOrdinal == 3) {
            anonymousClass048 = AnonymousClass048.A06;
        } else {
            if (iOrdinal != 4) {
                logUnexpectedStateTransition(event);
                return;
            }
            anonymousClass048 = AnonymousClass048.A04;
        }
        this.mCurrentState = anonymousClass048;
    }

    private void setCurrentAnrStateFromNoSigquitAmConfirmedMtUnblocked(Event event) {
        AnonymousClass048 anonymousClass048;
        int iOrdinal = event.ordinal();
        if (iOrdinal == 0) {
            anonymousClass048 = AnonymousClass048.A08;
        } else {
            if (iOrdinal != 4) {
                logUnexpectedStateTransition(event);
                return;
            }
            anonymousClass048 = AnonymousClass048.A04;
        }
        this.mCurrentState = anonymousClass048;
    }

    private void setCurrentAnrStateFromSigquitReceivedAmConfirmedMtBlocked(Event event) {
        AnonymousClass048 anonymousClass048;
        int iOrdinal = event.ordinal();
        if (iOrdinal == 3) {
            anonymousClass048 = AnonymousClass048.A08;
        } else {
            if (iOrdinal != 4) {
                logUnexpectedStateTransition(event);
                return;
            }
            anonymousClass048 = AnonymousClass048.A04;
        }
        this.mCurrentState = anonymousClass048;
    }

    private void setCurrentAnrStateFromSigquitReceivedAmConfirmedMtUnblocked(Event event) {
        if (event.ordinal() != 4) {
            logUnexpectedStateTransition(event);
        } else {
            this.mCurrentState = AnonymousClass048.A04;
        }
    }

    private void setCurrentAnrStateFromSigquitReceivedAmExpiredMtBlocked(Event event) {
        AnonymousClass048 anonymousClass048;
        int iOrdinal = event.ordinal();
        if (iOrdinal == 0) {
            anonymousClass048 = AnonymousClass048.A0A;
        } else if (iOrdinal == 1) {
            anonymousClass048 = AnonymousClass048.A07;
        } else {
            if (iOrdinal != 3) {
                logUnexpectedStateTransition(event);
                return;
            }
            anonymousClass048 = AnonymousClass048.A04;
        }
        this.mCurrentState = anonymousClass048;
    }

    private void setCurrentAnrStateFromSigquitReceivedAmUnconfirmedMtBlocked(Event event) {
        AnonymousClass048 anonymousClass048;
        int iOrdinal = event.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                anonymousClass048 = AnonymousClass048.A07;
            } else if (iOrdinal == 2) {
                anonymousClass048 = AnonymousClass048.A09;
            } else {
                if (iOrdinal != 3) {
                    logUnexpectedStateTransition(event);
                    return;
                }
                anonymousClass048 = AnonymousClass048.A0B;
            }
            this.mCurrentState = anonymousClass048;
        }
    }

    private void setCurrentAnrStateFromSigquitReceivedAmUnconfirmedMtUnblocked(Event event) {
        AnonymousClass048 anonymousClass048;
        int iOrdinal = event.ordinal();
        if (iOrdinal == 0) {
            anonymousClass048 = AnonymousClass048.A0A;
        } else if (iOrdinal == 1) {
            anonymousClass048 = AnonymousClass048.A08;
        } else {
            if (iOrdinal != 2) {
                logUnexpectedStateTransition(event);
                return;
            }
            anonymousClass048 = AnonymousClass048.A04;
        }
        this.mCurrentState = anonymousClass048;
    }

    public static /* synthetic */ boolean access$700(MultiSignalANRDetector multiSignalANRDetector) {
        return false;
    }

    @Override // com.facebook.acra.anr.IANRDetector
    public void setANRReportProvider(ANRReportProvider aNRReportProvider) {
        this.mANRReportProvider = aNRReportProvider;
    }

    @Override // com.facebook.acra.anr.IANRDetector
    public void setCheckIntervalMs(long j) {
    }

    @Override // com.facebook.acra.anr.IANRDetector
    public void setListener(ANRDetectorListener aNRDetectorListener) {
        this.mAnrDetectorListener = aNRDetectorListener;
    }

    public static MultiSignalANRDetector getInstance(AnonymousClass041 anonymousClass041) {
        return getInstance(anonymousClass041, null);
    }

    public void setCurrentAnrState(Event event) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        setCurrentAnrState(event, false, false);
    }

    public MultiSignalANRDetector(AnonymousClass041 anonymousClass041, InterfaceC19420o2 interfaceC19420o2) {
        SigquitDetector sigquitDetectorAcra;
        this.mLogTag = "MultiSignalANRDetector";
        this.mStartStopLock = new Object();
        this.mNativeLibraryInitialized = new AtomicBoolean(false);
        this.mNativeLibraryInitializedCV = new ConditionVariable();
        this.mSigquitHook = new AtomicReference();
        this.mTracesHook = new AtomicReference();
        this.mDurationHistoryAtSigquitTime = null;
        this.mDurationHistoryAtTracesAvailableTime = null;
        this.mOnMainThreadUnblockedRunnable = new OnMainThreadUnblockedRunnable();
        this.mConfirmationExpiredRunnable = new Runnable() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.1
            public RunnableC00691() {
            }

            @Override // java.lang.Runnable
            public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                C18960nH.A0F(MultiSignalANRDetector.this.mLogTag, "On confirmation expired");
                MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
                if (multiSignalANRDetector.mWaitingForConfirmation) {
                    multiSignalANRDetector.setCurrentAnrState(Event.AM_EXPIRED);
                    MultiSignalANRDetector multiSignalANRDetector2 = MultiSignalANRDetector.this;
                    multiSignalANRDetector2.mWaitingForConfirmation = false;
                    if (multiSignalANRDetector2.mHasPendingReport) {
                        C060003y c060003y = multiSignalANRDetector2.mAnrDetectorConfig.A07;
                        c060003y.A03 = SystemClock.uptimeMillis();
                        C060003y.A00(c060003y);
                    }
                    MultiSignalANRDetector multiSignalANRDetector3 = MultiSignalANRDetector.this;
                    if (multiSignalANRDetector3.isCurrentStateNoAnrDetected()) {
                        multiSignalANRDetector3.errorCleared();
                    }
                }
            }
        };
        this.mErrorMonitorListener = new DefaultProcessErrorStateListener() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.2

            /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$2$1 */
            public class AnonymousClass1 implements Runnable {
                public final /* synthetic */ String val$msg;
                public final /* synthetic */ String val$tag;

                public AnonymousClass1(String str32, String str222) {
                    str = str32;
                    str = str222;
                }

                @Override // java.lang.Runnable
                public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                    MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
                    C18960nH.A0O(multiSignalANRDetector.mLogTag, "On error detected waiting for confirmation %b", Boolean.valueOf(multiSignalANRDetector.mWaitingForConfirmation));
                    MultiSignalANRDetector multiSignalANRDetector2 = MultiSignalANRDetector.this;
                    multiSignalANRDetector2.mSystemErrorMessage = str;
                    multiSignalANRDetector2.mSystemErrorTag = str;
                    multiSignalANRDetector2.mSystemErrorUptime = SystemClock.uptimeMillis();
                    Event event = Event.AM_CONFIRMED;
                    multiSignalANRDetector2.setCurrentAnrState(event);
                    MultiSignalANRDetector multiSignalANRDetector3 = MultiSignalANRDetector.this;
                    if (multiSignalANRDetector3.mWaitingForConfirmation) {
                        multiSignalANRDetector3.mProcessingThreadHandler.removeCallbacks(multiSignalANRDetector3.mConfirmationExpiredRunnable);
                        multiSignalANRDetector3 = MultiSignalANRDetector.this;
                        multiSignalANRDetector3.mWaitingForConfirmation = false;
                    }
                    multiSignalANRDetector3.maybeStartReport(event);
                }
            }

            /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$2$2 */
            public class AnonymousClass2 implements Runnable {
                public AnonymousClass2() {
                }

                @Override // java.lang.Runnable
                public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                    MultiSignalANRDetector.this.setCurrentAnrState(Event.DIALOG_DISMISSED);
                    MultiSignalANRDetector.this.errorCleared();
                }
            }

            /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$2$3 */
            public class AnonymousClass3 implements Runnable {
                public AnonymousClass3() {
                }

                @Override // java.lang.Runnable
                public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                    MultiSignalANRDetector multiSignalANRDetector2 = MultiSignalANRDetector.this;
                    if (multiSignalANRDetector2.mHasPendingReport) {
                        C060003y c060003y = multiSignalANRDetector2.mAnrDetectorConfig.A07;
                        c060003y.A09 = multiSignalANRDetector2.mLostErrorDetectionTime;
                        c060003y.A01 = 3;
                        C060003y.A00(c060003y);
                    }
                }
            }

            /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$2$4 */
            public class AnonymousClass4 implements Runnable {
                public final /* synthetic */ long val$detectionTime;
                public final /* synthetic */ String val$msg;
                public final /* synthetic */ String val$processName;
                public final /* synthetic */ String val$tag;

                public AnonymousClass4(String str42, String str222, String str322, long j) {
                    str = str42;
                    str = str222;
                    str = str322;
                    j = j;
                }

                @Override // java.lang.Runnable
                public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                    MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
                    if (multiSignalANRDetector.mHasPendingReport) {
                        C060003y c060003y = multiSignalANRDetector.mAnrDetectorConfig.A07;
                        String str42 = str;
                        String str222 = str;
                        String str322 = str;
                        long j = j;
                        List list = c060003y.A0e;
                        if (list.size() < 5) {
                            StringBuilder sbA0n = AnonymousClass001.A0n(str42);
                            sbA0n.append(',');
                            sbA0n.append(j);
                            sbA0n.append(',');
                            sbA0n.append(str222);
                            sbA0n.append(',');
                            list.add(AnonymousClass001.A0e(str322, sbA0n));
                            C060003y.A00(c060003y);
                        }
                    }
                }
            }

            /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$2$5 */
            public class AnonymousClass5 implements Runnable {
                public AnonymousClass5() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    MultiSignalANRDetector multiSignalANRDetector2 = MultiSignalANRDetector.this;
                    if (multiSignalANRDetector2.mMovedToBackground) {
                        MultiSignalANRDetector.access$1912(multiSignalANRDetector2, 1);
                        if (multiSignalANRDetector2.mErrorCheckCounter % multiSignalANRDetector2.mAnrDetectorConfig.A01 == 0) {
                            C18960nH.A0F(multiSignalANRDetector2.mLogTag, "Pausing error state checks");
                            MultiSignalANRDetector.this.mProcessAnrErrorMonitor.pause();
                            MultiSignalANRDetector.this.mProcessAnrErrorMonitorPaused = true;
                        }
                    }
                }
            }

            public C00702() {
            }

            @Override // com.facebook.acra.anr.processmonitor.DefaultProcessErrorStateListener, com.facebook.acra.anr.processmonitor.ProcessErrorStateListener
            public void onCheckFailed() {
                C18960nH.A0E(MultiSignalANRDetector.this.mLogTag, "onCheckFailed");
                MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
                multiSignalANRDetector.mLostErrorDetectionTime = SystemClock.uptimeMillis();
                multiSignalANRDetector.mProcessingThreadHandler.post(new Runnable() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.2.3
                    public AnonymousClass3() {
                    }

                    @Override // java.lang.Runnable
                    public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                        MultiSignalANRDetector multiSignalANRDetector2 = MultiSignalANRDetector.this;
                        if (multiSignalANRDetector2.mHasPendingReport) {
                            C060003y c060003y = multiSignalANRDetector2.mAnrDetectorConfig.A07;
                            c060003y.A09 = multiSignalANRDetector2.mLostErrorDetectionTime;
                            c060003y.A01 = 3;
                            C060003y.A00(c060003y);
                        }
                    }
                });
            }

            @Override // com.facebook.acra.anr.processmonitor.DefaultProcessErrorStateListener, com.facebook.acra.anr.processmonitor.ProcessErrorStateListener
            public void onCheckPerformed() {
                MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
                if (multiSignalANRDetector.mAnrDetectorConfig.A01 > 0) {
                    multiSignalANRDetector.mProcessingThreadHandler.post(new Runnable() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.2.5
                        public AnonymousClass5() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            MultiSignalANRDetector multiSignalANRDetector2 = MultiSignalANRDetector.this;
                            if (multiSignalANRDetector2.mMovedToBackground) {
                                MultiSignalANRDetector.access$1912(multiSignalANRDetector2, 1);
                                if (multiSignalANRDetector2.mErrorCheckCounter % multiSignalANRDetector2.mAnrDetectorConfig.A01 == 0) {
                                    C18960nH.A0F(multiSignalANRDetector2.mLogTag, "Pausing error state checks");
                                    MultiSignalANRDetector.this.mProcessAnrErrorMonitor.pause();
                                    MultiSignalANRDetector.this.mProcessAnrErrorMonitorPaused = true;
                                }
                            }
                        }
                    });
                }
            }

            @Override // com.facebook.acra.anr.processmonitor.DefaultProcessErrorStateListener, com.facebook.acra.anr.processmonitor.ProcessErrorStateListener
            public void onErrorCleared() {
                C18960nH.A0F(MultiSignalANRDetector.this.mLogTag, "On onErrorCleared");
                InterfaceC19420o2 interfaceC19420o22 = MultiSignalANRDetector.this.mAnrStagesListener;
                if (interfaceC19420o22 != null) {
                    interfaceC19420o22.CMW();
                }
                MultiSignalANRDetector.this.mProcessingThreadHandler.post(new Runnable() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.2.2
                    public AnonymousClass2() {
                    }

                    @Override // java.lang.Runnable
                    public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                        MultiSignalANRDetector.this.setCurrentAnrState(Event.DIALOG_DISMISSED);
                        MultiSignalANRDetector.this.errorCleared();
                    }
                });
            }

            @Override // com.facebook.acra.anr.processmonitor.DefaultProcessErrorStateListener, com.facebook.acra.anr.processmonitor.ProcessErrorStateListener
            public void onErrorDetected(String str32, String str222) {
                C18960nH.A0O(MultiSignalANRDetector.this.mLogTag, "On error detected %s %s", str32, str222);
                synchronized (MultiSignalANRDetector.this.mStartStopLock) {
                    if (MultiSignalANRDetector.this.mRunning) {
                        InterfaceC19420o2 interfaceC19420o22 = MultiSignalANRDetector.this.mAnrStagesListener;
                        if (interfaceC19420o22 != null) {
                            interfaceC19420o22.CMV();
                        }
                        MultiSignalANRDetector.this.mProcessingThreadHandler.post(new Runnable() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.2.1
                            public final /* synthetic */ String val$msg;
                            public final /* synthetic */ String val$tag;

                            public AnonymousClass1(String str322, String str2222) {
                                str = str322;
                                str = str2222;
                            }

                            @Override // java.lang.Runnable
                            public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                                MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
                                C18960nH.A0O(multiSignalANRDetector.mLogTag, "On error detected waiting for confirmation %b", Boolean.valueOf(multiSignalANRDetector.mWaitingForConfirmation));
                                MultiSignalANRDetector multiSignalANRDetector2 = MultiSignalANRDetector.this;
                                multiSignalANRDetector2.mSystemErrorMessage = str;
                                multiSignalANRDetector2.mSystemErrorTag = str;
                                multiSignalANRDetector2.mSystemErrorUptime = SystemClock.uptimeMillis();
                                Event event = Event.AM_CONFIRMED;
                                multiSignalANRDetector2.setCurrentAnrState(event);
                                MultiSignalANRDetector multiSignalANRDetector3 = MultiSignalANRDetector.this;
                                if (multiSignalANRDetector3.mWaitingForConfirmation) {
                                    multiSignalANRDetector3.mProcessingThreadHandler.removeCallbacks(multiSignalANRDetector3.mConfirmationExpiredRunnable);
                                    multiSignalANRDetector3 = MultiSignalANRDetector.this;
                                    multiSignalANRDetector3.mWaitingForConfirmation = false;
                                }
                                multiSignalANRDetector3.maybeStartReport(event);
                            }
                        });
                    }
                }
            }

            @Override // com.facebook.acra.anr.processmonitor.DefaultProcessErrorStateListener, com.facebook.acra.anr.processmonitor.ProcessErrorStateListener
            public void onStart() {
                C18960nH.A0F(MultiSignalANRDetector.this.mLogTag, "Started monitoring");
            }

            @Override // com.facebook.acra.anr.processmonitor.DefaultProcessErrorStateListener, com.facebook.acra.anr.processmonitor.ProcessErrorStateListener
            public boolean onErrorDetectOnOtherProcess(String str42, String str222, String str322) {
                MultiSignalANRDetector.this.mProcessingThreadHandler.post(new Runnable() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.2.4
                    public final /* synthetic */ long val$detectionTime;
                    public final /* synthetic */ String val$msg;
                    public final /* synthetic */ String val$processName;
                    public final /* synthetic */ String val$tag;

                    public AnonymousClass4(String str422, String str2222, String str3222, long j) {
                        str = str422;
                        str = str2222;
                        str = str3222;
                        j = j;
                    }

                    @Override // java.lang.Runnable
                    public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                        MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
                        if (multiSignalANRDetector.mHasPendingReport) {
                            C060003y c060003y = multiSignalANRDetector.mAnrDetectorConfig.A07;
                            String str422 = str;
                            String str2222 = str;
                            String str3222 = str;
                            long j = j;
                            List list = c060003y.A0e;
                            if (list.size() < 5) {
                                StringBuilder sbA0n = AnonymousClass001.A0n(str422);
                                sbA0n.append(',');
                                sbA0n.append(j);
                                sbA0n.append(',');
                                sbA0n.append(str2222);
                                sbA0n.append(',');
                                list.add(AnonymousClass001.A0e(str3222, sbA0n));
                                C060003y.A00(c060003y);
                            }
                        }
                    }
                });
                return true;
            }
        };
        this.mForegroundTransitionListener = new C0M3() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.3

            /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$3$1 */
            public class AnonymousClass1 implements Runnable {
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
                    multiSignalANRDetector.mMovedToBackground = false;
                    if (multiSignalANRDetector.mProcessAnrErrorMonitorPaused) {
                        C18960nH.A0F(multiSignalANRDetector.mLogTag, "Resuming error state checks");
                        MultiSignalANRDetector.this.mProcessAnrErrorMonitor.resume();
                        MultiSignalANRDetector.this.mProcessAnrErrorMonitorPaused = false;
                    }
                }
            }

            /* renamed from: com.facebook.acra.anr.multisignal.MultiSignalANRDetector$3$2 */
            public class AnonymousClass2 implements Runnable {
                public AnonymousClass2() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C18960nH.A0F(MultiSignalANRDetector.this.mLogTag, "Moving to background");
                    MultiSignalANRDetector.this.mMovedToBackground = true;
                }
            }

            public C00713() {
            }

            @Override // p000X.C0M3
            public void onBackground() {
                MultiSignalANRDetector.this.mProcessingThreadHandler.post(new Runnable() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.3.2
                    public AnonymousClass2() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        C18960nH.A0F(MultiSignalANRDetector.this.mLogTag, "Moving to background");
                        MultiSignalANRDetector.this.mMovedToBackground = true;
                    }
                });
            }

            @Override // p000X.C0M3
            public void onForeground() {
                MultiSignalANRDetector.this.mProcessingThreadHandler.post(new Runnable() { // from class: com.facebook.acra.anr.multisignal.MultiSignalANRDetector.3.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        MultiSignalANRDetector multiSignalANRDetector = MultiSignalANRDetector.this;
                        multiSignalANRDetector.mMovedToBackground = false;
                        if (multiSignalANRDetector.mProcessAnrErrorMonitorPaused) {
                            C18960nH.A0F(multiSignalANRDetector.mLogTag, "Resuming error state checks");
                            MultiSignalANRDetector.this.mProcessAnrErrorMonitor.resume();
                            MultiSignalANRDetector.this.mProcessAnrErrorMonitorPaused = false;
                        }
                    }
                });
            }
        };
        this.mAnrDetectorConfig = anonymousClass041;
        if (anonymousClass041.A0E) {
            sigquitDetectorAcra = SigquitDetectorLacrima.getInstance(this);
        } else {
            sigquitDetectorAcra = SigquitDetectorAcra.getInstance(this);
        }
        this.mSigquitDetector = sigquitDetectorAcra;
        this.mCurrentState = AnonymousClass048.A04;
        this.mProcessAnrErrorMonitor = new ProcessAnrErrorMonitor(anonymousClass041.A04, anonymousClass041.A0A, false, anonymousClass041.A02, true, 0, 0, 0);
        this.mAnrStagesListener = interfaceC19420o2;
        HandlerThread handlerThread = new HandlerThread(AbstractC10760Rg.A0Z("MultiSignalANRDetectorThread:", C19510oB.A02()));
        AbstractC11190Tg.A00(handlerThread);
        this.mProcessingThread = handlerThread;
        handlerThread.start();
        this.mProcessingThreadHandler = new Handler(handlerThread.getLooper());
    }
}
