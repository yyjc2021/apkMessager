package p000X;

import java.io.Writer;

/* loaded from: classes10.dex */
public final class PdN extends Writer {
    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new AssertionError();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        throw new AssertionError();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        throw new AssertionError();
    }
}
