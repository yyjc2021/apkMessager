package p000X;

import java.io.Closeable;

/* renamed from: X.4no */
/* loaded from: classes4.dex */
public final class C101104no implements Closeable {
    public final /* synthetic */ C101094nn A00;

    public C101104no(C101094nn c101094nn) {
        this.A00 = c101094nn;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.A00.A00.writeLock().unlock();
    }
}
