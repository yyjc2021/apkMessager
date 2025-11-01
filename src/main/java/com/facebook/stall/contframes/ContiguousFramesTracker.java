package com.facebook.stall.contframes;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.concurrent.TimeUnit;
import p000X.C0Js;
import p000X.C0M4;
import p000X.C18N;
import p000X.C20050pB;
import p000X.C271818c;
import p000X.C2TX;
import p000X.T9L;
import p000X.TN0;
import p000X.TSC;

/* loaded from: classes11.dex */
public class ContiguousFramesTracker {
    public TSC mCUTracker;
    public TN0 mContiguousFrameBuckets;
    public long mContiguousUpdateStartQplTime;
    public int mContiguousUpdates;
    public TN0 mFirstFrameBuckets;
    public int mFirstFrameDurationMs;
    public TN0 mFrameBuckets;
    public volatile boolean mHookSetup;
    public boolean mInContiguousUpdate;
    public final C0M4 mMonotonicClock;
    public long mNativeContext;
    public TN0 mPendingBuckets;
    public IntBuffer mSharedBuffer;
    public int mStateDurationWhilePendingMs;
    public int mTotalStateDurationWhilePendingMs;
    public final C0M4 mQpl = C271818c.A00(16494);
    public final C0M4 mCurrentModuleHolder = C271818c.A00(16795);
    public final C0M4 mAndroidThreadUtil = C271818c.A00(16424);

    static {
        C20050pB.loadLibrary("ContiguousFramesTracker");
    }

    public ContiguousFramesTracker() {
        C271818c c271818cA00 = C271818c.A00(65750);
        this.mMonotonicClock = c271818cA00;
        this.mCUTracker = new TSC((C0Js) c271818cA00.get());
        int[] iArr = T9L.A01;
        this.mFrameBuckets = new TN0(iArr);
        this.mFirstFrameBuckets = new TN0(iArr);
        this.mContiguousFrameBuckets = new TN0(iArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void endContiguousUpdate(FbUserSession fbUserSession) {
        this.mContiguousUpdates = 0;
        if (this.mInContiguousUpdate) {
            this.mInContiguousUpdate = false;
            C18N.A0V(this.mQpl).markerEnd(44826638, 0, (short) 2);
            this.mCUTracker.A03(false);
        }
    }

    public static native long initializeNative(ByteBuffer byteBuffer);

    public void onFrameDuration(FbUserSession fbUserSession, int i) {
        IntBuffer intBuffer = this.mSharedBuffer;
        if (intBuffer != null) {
            int i2 = 0;
            if (intBuffer.get(0) == 0) {
                if (this.mContiguousUpdates != 0) {
                    endContiguousUpdate(fbUserSession);
                    return;
                }
                return;
            }
            this.mSharedBuffer.put(0, 0);
            TN0 tn0 = this.mFrameBuckets;
            while (true) {
                int[] iArr = tn0.A01;
                if (i2 >= 5 || i < iArr[i2]) {
                    break;
                } else {
                    i2++;
                }
            }
            tn0.A01(i2, i);
            if (this.mContiguousUpdates == 0) {
                long jCurrentMonotonicTimestamp = C18N.A0V(this.mQpl).currentMonotonicTimestamp();
                this.mFirstFrameDurationMs = i;
                this.mContiguousUpdateStartQplTime = jCurrentMonotonicTimestamp - i;
                int[] iArr2 = this.mPendingBuckets.A00;
                int i3 = 0;
                do {
                    iArr2[i3] = 0;
                    i3++;
                } while (i3 < 12);
                this.mStateDurationWhilePendingMs = 0;
            }
            int i4 = this.mContiguousUpdates + 1;
            this.mContiguousUpdates = i4;
            if (this.mInContiguousUpdate) {
                this.mContiguousFrameBuckets.A01(i2, i);
                return;
            }
            TN0 tn02 = this.mPendingBuckets;
            tn02.A01(i2, i);
            int i5 = this.mStateDurationWhilePendingMs + i;
            this.mStateDurationWhilePendingMs = i5;
            if (i4 >= 5) {
                this.mInContiguousUpdate = true;
                int[] iArr3 = this.mContiguousFrameBuckets.A00;
                int i6 = 0;
                do {
                    iArr3[i6] = iArr3[i6] + tn02.A00[i6];
                    i6++;
                } while (i6 < 12);
                this.mTotalStateDurationWhilePendingMs += i5;
                this.mFirstFrameBuckets.A00(this.mFirstFrameDurationMs);
                ((QuickPerformanceLogger) this.mQpl.get()).markerStart(44826638, 0, "surface", ((C2TX) this.mCurrentModuleHolder.get()).A02(), this.mContiguousUpdateStartQplTime, TimeUnit.MILLISECONDS);
                this.mCUTracker.A03(true);
            }
        }
    }
}
