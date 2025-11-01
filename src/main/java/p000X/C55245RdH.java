package p000X;

import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.RdH, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55245RdH extends ReentrantLock implements AutoCloseable {
    public boolean isEnabled;

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.isEnabled) {
            unlock();
        }
    }
}
