package p000X;

import java.nio.ByteBuffer;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes10.dex */
public final class ROL implements Runnable {
    public static final String __redex_internal_original_name = "AsyncAudioDemuxDecodeWrapper$seekTo$1$1";
    public final /* synthetic */ C54588RBx A00;

    public ROL(C54588RBx c54588RBx) {
        this.A00 = c54588RBx;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C54588RBx c54588RBx = this.A00;
        ByteBuffer byteBuffer = C54588RBx.A0L;
        ReentrantLock reentrantLock = c54588RBx.A0D;
        reentrantLock.lock();
        try {
            long j = c54588RBx.A00 - 1;
            c54588RBx.A00 = j;
            if (j <= 0) {
                if (j < 0) {
                    throw AnonymousClass001.A0P("pendingDisableCallbacksCount is negative");
                }
                c54588RBx.A0E = false;
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
