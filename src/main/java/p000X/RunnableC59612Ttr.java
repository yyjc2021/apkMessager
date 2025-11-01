package p000X;

import com.facebook.stall.contframes.ContiguousFramesTracker;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: X.Ttr, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59612Ttr implements Runnable {
    public static final String __redex_internal_original_name = "ContiguousFramesTracker$1";
    public final /* synthetic */ ContiguousFramesTracker A00;

    public RunnableC59612Ttr(ContiguousFramesTracker contiguousFramesTracker) {
        this.A00 = contiguousFramesTracker;
    }

    @Override // java.lang.Runnable
    public void run() {
        ContiguousFramesTracker contiguousFramesTracker = this.A00;
        if (contiguousFramesTracker.mHookSetup) {
            return;
        }
        contiguousFramesTracker.mHookSetup = true;
        contiguousFramesTracker.mPendingBuckets = new TN0(T9L.A01);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        contiguousFramesTracker.mSharedBuffer = byteBufferAllocateDirect.asIntBuffer();
        contiguousFramesTracker.mNativeContext = ContiguousFramesTracker.initializeNative(byteBufferAllocateDirect);
    }
}
