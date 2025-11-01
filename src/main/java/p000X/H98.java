package p000X;

import java.io.Closeable;

/* loaded from: classes7.dex */
public final class H98 implements Closeable {
    public final /* synthetic */ GA8 A00;

    public H98(GA8 ga8) {
        this.A00 = ga8;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            AnonymousClass001.A1M(this.A00.A01);
        } catch (IllegalMonitorStateException unused) {
        }
    }
}
