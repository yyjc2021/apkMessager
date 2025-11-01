package p000X;

import android.hardware.Camera;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.QNw, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53556QNw {
    public final QPK A00 = new QPK();
    public final C8F9 A01 = AbstractC50863Ofy.A0U();
    public final C8F9 A02 = AbstractC50863Ofy.A0U();
    public volatile QP5 A03;

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004f, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(boolean z, Camera camera) {
        QPK qpk = this.A00;
        ReentrantLock reentrantLock = qpk.A01;
        reentrantLock.lock();
        if (camera != null) {
            try {
                if (!qpk.A01()) {
                    C0R8.A02(camera);
                    reentrantLock.lock();
                    qpk.A00 = 0;
                    reentrantLock.unlock();
                    QP5 qp5 = this.A03;
                    if (qp5 != null && !qp5.A00.isEmpty()) {
                        C53958Qju.A00(new RN9(qp5));
                    }
                    if (z) {
                        C8F9 c8f9 = this.A02;
                        if (!c8f9.A00.isEmpty()) {
                            C53958Qju.A00(new RR4(this, c8f9.A00));
                        }
                    }
                }
            } finally {
            }
        }
    }
}
