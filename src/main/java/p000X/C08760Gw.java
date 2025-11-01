package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.facebook.common.dextricks.stats.ClassLoadingStats;
import com.facebook.profilo.init.DiskLatencyPeriodicRunnable;
import com.facebook.profilo.logger.MultiBufferLogger;
import com.facebook.profilo.provider.systemcounters.SystemCounterThread;

/* renamed from: X.0Gw */
/* loaded from: classes.dex */
public final class C08760Gw {
    public boolean A00;
    public final Handler A01;
    public final HandlerThread A02;
    public final SystemCounterThread A03;

    public C08760Gw(SystemCounterThread systemCounterThread) {
        this.A03 = systemCounterThread;
        HandlerThread handlerThread = new HandlerThread("Prflo:Counters");
        AbstractC11190Tg.A00(handlerThread);
        this.A02 = handlerThread;
        handlerThread.start();
        final Looper looper = handlerThread.getLooper();
        if (looper == null) {
            AnonymousClass066.A00(looper);
            throw C0RU.createAndThrow();
        }
        this.A01 = new Handler(looper) { // from class: X.0Gx
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                C08750Gv c08750Gv;
                C08760Gw c08760Gw = this;
                int i = message.what;
                int i2 = message.arg1;
                SystemCounterThread systemCounterThread2 = c08760Gw.A03;
                synchronized (systemCounterThread2) {
                    if (c08760Gw.A00) {
                        if (i == 1) {
                            if (systemCounterThread2.mLogAllocationStats && (c08750Gv = systemCounterThread2.mSystemCounterLogger) != null) {
                                c08750Gv.A02();
                            }
                            systemCounterThread2.logCounters();
                            C00r c00r = systemCounterThread2.mCounterCollector;
                            if (c00r != null) {
                                MultiBufferLogger logger = systemCounterThread2.getLogger();
                                if (c00r.A00 == null) {
                                    DiskLatencyPeriodicRunnable diskLatencyPeriodicRunnable = new DiskLatencyPeriodicRunnable();
                                    diskLatencyPeriodicRunnable.LOG_TAG = "DiskLatencyPeriodicRunnable";
                                    if (diskLatencyPeriodicRunnable.mHybridData == null) {
                                        C20050pB.loadLibrary("profilo_disk");
                                        diskLatencyPeriodicRunnable.mHybridData = DiskLatencyPeriodicRunnable.initHybrid(logger);
                                    }
                                    c00r.A00 = diskLatencyPeriodicRunnable;
                                }
                                ClassLoadingStats.SnapshotStats snapshotStatsA01 = ClassLoadingStats.A00().A01();
                                logger.writeStandardEntry(6, 44, 0L, 0, 9240583, 0, snapshotStatsA01.A00);
                                logger.writeStandardEntry(6, 44, 0L, 0, 9240584, 0, snapshotStatsA01.A02);
                                c00r.A00.run();
                            }
                        } else if (i == 2) {
                            systemCounterThread2.logHighFrequencyThreadCounters();
                        } else {
                            if (i != 3) {
                                throw AnonymousClass001.A0L("Unknown message type");
                            }
                            systemCounterThread2.logExpensiveCounters();
                        }
                        Handler handler = c08760Gw.A01;
                        if (handler == null) {
                            AnonymousClass066.A00(handler);
                            throw C0RU.createAndThrow();
                        }
                        handler.sendMessageDelayed(handler.obtainMessage(i, i2, 0), i2);
                    }
                }
            }
        };
        this.A00 = true;
    }
}
