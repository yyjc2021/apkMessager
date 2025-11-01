package com.facebook.profilo.provider.perfevents;

import com.facebook.profilo.logger.MultiBufferLogger;
import com.facebook.profilo.provider.perfevents.PerfEventsSession;
import p000X.AnonymousClass001;
import p000X.C0DX;

/* loaded from: classes.dex */
public class PerfEventsSession {
    public long mNativeHandle;
    public final Runnable mSessionRunnable = new Runnable() { // from class: X.0zR
        public static final String __redex_internal_original_name = "PerfEventsSession$1";

        @Override // java.lang.Runnable
        public void run() {
            AbstractC13400bm.A00(5, -1526527303);
            PerfEventsSession.nativeRun(this.A00.mNativeHandle);
        }
    };
    public Thread mThread;

    public static native long nativeAttach(boolean z, int i, int i2, float f, MultiBufferLogger multiBufferLogger);

    public static native void nativeDetach(long j);

    public static native void nativeRun(long j);

    public static native void nativeStop(long j);

    public synchronized void stop() {
        long j = this.mNativeHandle;
        if (j != 0) {
            nativeStop(j);
            try {
                this.mThread.join();
                this.mThread = null;
            } catch (InterruptedException e) {
            }
        } else if (this.mThread != null) {
            throw AnonymousClass001.A0P("Inconsistent state: have thread but no handle");
        }
    }

    public void finalize() {
        int iA03 = C0DX.A03(1734357246);
        stop();
        synchronized (this) {
            try {
                long j = this.mNativeHandle;
                if (j != 0) {
                    nativeDetach(j);
                }
            } catch (Throwable th) {
                C0DX.A09(1111556274, iA03);
                throw th;
            }
        }
        C0DX.A09(76533778, iA03);
    }
}
