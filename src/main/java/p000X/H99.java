package p000X;

import java.io.Closeable;

/* loaded from: classes7.dex */
public final class H99 implements Closeable {
    public final /* synthetic */ GA8 A00;

    public H99(GA8 ga8) {
        this.A00 = ga8;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.A00.A01.writeLock().unlock();
        } catch (IllegalMonitorStateException unused) {
        }
    }
}
