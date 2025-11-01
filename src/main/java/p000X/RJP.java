package p000X;

import java.io.Closeable;

/* loaded from: classes10.dex */
public final class RJP implements Closeable {
    public final /* synthetic */ C54495R8c A00;

    public RJP(C54495R8c c54495R8c) {
        this.A00 = c54495R8c;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.A00.A04.clear();
    }
}
