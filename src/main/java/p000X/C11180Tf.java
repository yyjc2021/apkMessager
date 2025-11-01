package p000X;

import java.io.IOException;
import java.io.OutputStream;

/* renamed from: X.0Tf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C11180Tf extends AbstractC11210Tj {
    public long A00;
    public OutputStream A01;

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.A01.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.A01.flush();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.A01.write(bArr, i, i2);
        long j = this.A00;
        if (j >= 0) {
            this.A00 = j + i2;
        }
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        this.A01.write(i);
        long j = this.A00;
        if (j >= 0) {
            this.A00 = j + 1;
        }
    }
}
