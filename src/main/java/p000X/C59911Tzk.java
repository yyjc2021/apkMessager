package p000X;

import com.google.common.base.Preconditions;
import java.util.Queue;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.Tzk */
/* loaded from: classes11.dex */
public final class C59911Tzk extends ReentrantLock {
    public final /* synthetic */ C58565TSt this$0;

    public C59911Tzk(C58565TSt c58565TSt) {
        this.this$0 = c58565TSt;
    }

    @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
    public void unlock() {
        if (getHoldCount() != 1 || this.this$0.A0F.isEmpty()) {
            return;
        }
        try {
            synchronized (this.this$0.A08) {
                C58565TSt c58565TSt = this.this$0;
                while (true) {
                    Queue queue = c58565TSt.A0F;
                    if (!queue.isEmpty()) {
                        Object objRemove = queue.remove();
                        Preconditions.checkNotNull(objRemove);
                        ((Runnable) objRemove).run();
                    }
                }
            }
        } finally {
            super.unlock();
        }
    }
}
