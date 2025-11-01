package com.facebook.acra.anr.processmonitor.detector;

import android.os.Looper;
import android.os.SystemClock;
import com.facebook.acra.anr.ANRException;
import com.facebook.acra.anr.IANRDetector;
import com.facebook.acra.anr.StackTraceDumper;
import com.facebook.acra.anr.base.AbstractANRDetector;
import com.facebook.acra.anr.processmonitor.ProcessAnrErrorMonitor;
import com.facebook.acra.anr.processmonitor.ProcessErrorStateListener;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import p000X.AbstractC09290Jw;
import p000X.AnonymousClass001;
import p000X.AnonymousClass040;
import p000X.AnonymousClass041;
import p000X.AnonymousClass048;
import p000X.C059903x;
import p000X.C060003y;
import p000X.C18960nH;
import p000X.C19510oB;

/* loaded from: classes.dex */
public class ProcessErrorMonitorANRDetector extends AbstractANRDetector implements ProcessErrorStateListener {
    public static final String LOG_TAG = "ProcessErrorMonitorANRDetector";
    public static final int START_DELAY_MS = 4000;
    public static ProcessErrorMonitorANRDetector sInstance;
    public final ProcessAnrErrorMonitor mAnrErrorMonitor;
    public final Object mAnrRecoveredLock;
    public long mDetectorStartTime;
    public volatile boolean mErrorCleared;
    public boolean mFirstStart;
    public boolean mInAnr;
    public final Runnable mNotifyANRRecoveredRunnable;
    public final Object mReportLock;
    public boolean mShouldReport;

    public class ThreadProvider {
        public static void runOnNewThread(Runnable runnable) {
            new Thread(runnable, "ProcessErrorMonitorANRDetectorThread").start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void endAndProcessANRDataCapture() {
        if (this.mInAnr) {
            this.mInAnr = false;
            ThreadProvider.runOnNewThread(this.mNotifyANRRecoveredRunnable);
        }
    }

    @Override // com.facebook.acra.anr.processmonitor.ProcessErrorStateListener
    public void onErrorCleared() {
        boolean z;
        synchronized (this) {
            z = this.mShouldReport;
            if (!this.mErrorCleared) {
                this.mErrorCleared = true;
                notifyStateListeners(AnonymousClass048.A04);
            }
        }
        synchronized (this.mReportLock) {
            anrHasEnded(z);
        }
    }

    @Override // com.facebook.acra.anr.processmonitor.ProcessErrorStateListener
    public void onErrorDetected(String str, String str2) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        synchronized (this) {
            z = true;
            this.mInAnr = true;
            this.mErrorCleared = false;
            notifyStateListeners(AnonymousClass048.A03);
            if (!this.mInForegroundV2 && !this.mInForegroundV1) {
                z = false;
            }
            boolean zShouldCollectAndUploadANRReportsNow = shouldCollectAndUploadANRReportsNow();
            this.mShouldReport = zShouldCollectAndUploadANRReportsNow;
            if (zShouldCollectAndUploadANRReportsNow) {
                C060003y c060003y = this.mANRConfig.A07;
                long jUptimeMillis = SystemClock.uptimeMillis();
                c060003y.A0O = str;
                c060003y.A0P = str2;
                c060003y.A08 = jUptimeMillis;
                C060003y.A00(c060003y);
            }
        }
        this.mANRConfig.A05.post(new Runnable() { // from class: com.facebook.acra.anr.processmonitor.detector.ProcessErrorMonitorANRDetector.2
            @Override // java.lang.Runnable
            public void run() {
                ProcessErrorMonitorANRDetector.this.endAndProcessANRDataCapture();
            }
        });
        if (this.mShouldReport) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            StackTraceDumper.dumpStackTraces(byteArrayOutputStream, null, null);
            String string = byteArrayOutputStream.toString();
            synchronized (this.mReportLock) {
                try {
                    startReport(string, null, null, false);
                } catch (IOException unused) {
                }
            }
            return;
        }
        if (z) {
            C060003y c060003y2 = this.mANRConfig.A07;
            boolean z2 = this.mInForegroundV1;
            boolean z3 = this.mInForegroundV2;
            c060003y2.A0S = z2;
            c060003y2.A0T = z3;
            C060003y.A00(c060003y2);
        }
    }

    @Override // com.facebook.acra.anr.base.AbstractANRDetector
    public synchronized void start(long j) {
        if (this.mDetectorStartTime <= 0) {
            this.mDetectorStartTime = j;
        }
        if (this.mFirstStart) {
            this.mFirstStart = false;
            this.mAnrErrorMonitor.startMonitoringAfterDelay(this, 4000L);
        }
    }

    @Override // com.facebook.acra.anr.base.AbstractANRDetector, com.facebook.acra.anr.IANRDetector
    public void stop(IANRDetector.ANRDetectorStopListener aNRDetectorStopListener) {
        synchronized (this) {
            this.mAnrErrorMonitor.stopMonitoring();
        }
        if (aNRDetectorStopListener != null) {
            aNRDetectorStopListener.onStop();
        }
    }

    public static synchronized ProcessErrorMonitorANRDetector getInstance(AnonymousClass041 anonymousClass041, int i) {
        ProcessErrorMonitorANRDetector processErrorMonitorANRDetector;
        processErrorMonitorANRDetector = sInstance;
        if (processErrorMonitorANRDetector == null) {
            processErrorMonitorANRDetector = new ProcessErrorMonitorANRDetector(anonymousClass041, i);
            sInstance = processErrorMonitorANRDetector;
        }
        return processErrorMonitorANRDetector;
    }

    public static synchronized void resetInstance() {
        sInstance = null;
    }

    @Override // com.facebook.acra.anr.base.AbstractANRDetector
    public void notifyStateListeners(AnonymousClass048 anonymousClass048) {
        AbstractC09290Jw abstractC09290Jw = this.mANRConfig.A06;
        if (abstractC09290Jw != null) {
            AnonymousClass048 anonymousClass0482 = AnonymousClass048.A03;
            if (anonymousClass048 == anonymousClass0482) {
                synchronized (this.mAnrRecoveredLock) {
                    this.mInForegroundV2 = C19510oB.A09();
                    this.mInForegroundV1 = C19510oB.A04 == null ? false : C19510oB.A04.A06;
                    C059903x.A01(((AnonymousClass040) abstractC09290Jw).A00, anonymousClass0482);
                }
                return;
            }
            AnonymousClass048 anonymousClass0483 = AnonymousClass048.A02;
            if (anonymousClass048 != anonymousClass0483) {
                anonymousClass0483 = AnonymousClass048.A04;
            }
            synchronized (this.mAnrRecoveredLock) {
                C059903x.A01(((AnonymousClass040) abstractC09290Jw).A00, anonymousClass0483);
            }
        }
    }

    @Override // com.facebook.acra.anr.processmonitor.ProcessErrorStateListener
    public void onCheckFailed() {
    }

    @Override // com.facebook.acra.anr.processmonitor.ProcessErrorStateListener
    public void onCheckPerformed() {
    }

    @Override // com.facebook.acra.anr.processmonitor.ProcessErrorStateListener
    public void onMaxChecksReachedAfterError() {
    }

    @Override // com.facebook.acra.anr.processmonitor.ProcessErrorStateListener
    public void onMaxChecksReachedBeforeError() {
    }

    @Override // com.facebook.acra.anr.processmonitor.ProcessErrorStateListener
    public void onStart() {
    }

    @Override // com.facebook.acra.anr.IANRDetector
    public void pause() {
        this.mAnrErrorMonitor.pause();
    }

    @Override // com.facebook.acra.anr.IANRDetector
    public void resume() {
        this.mAnrErrorMonitor.resume();
    }

    public ProcessErrorMonitorANRDetector(AnonymousClass041 anonymousClass041, int i) {
        super(anonymousClass041);
        this.mFirstStart = true;
        this.mReportLock = AnonymousClass001.A0S();
        this.mAnrRecoveredLock = AnonymousClass001.A0S();
        this.mAnrErrorMonitor = new ProcessAnrErrorMonitor(anonymousClass041.A04, anonymousClass041.A0A, false, i, true, 0, 0, 0);
        this.mNotifyANRRecoveredRunnable = new Runnable() { // from class: com.facebook.acra.anr.processmonitor.detector.ProcessErrorMonitorANRDetector.1
            @Override // java.lang.Runnable
            public void run() {
                if (ProcessErrorMonitorANRDetector.this.mErrorCleared) {
                    return;
                }
                ProcessErrorMonitorANRDetector.this.notifyStateListeners(AnonymousClass048.A02);
            }
        };
    }

    @Override // com.facebook.acra.anr.base.AbstractANRDetector
    public void collectStackTrace() {
        StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
        ANRException aNRException = new ANRException("ANR detected by ProcessErrorMonitorAnrDetector");
        aNRException.setStackTrace(stackTrace);
        C18960nH.A0Q(LOG_TAG, aNRException, "Generating ANR Report");
    }

    @Override // com.facebook.acra.anr.processmonitor.ProcessErrorStateListener
    public boolean onErrorDetectOnOtherProcess(String str, String str2, String str3) {
        return true;
    }
}
