package p000X;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes10.dex */
public final class PdG extends OutputStream {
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
    public void write(int i) throws IOException {
        this.A00++;
        this.A01.write(i);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.A00 += i2;
        this.A01.write(bArr, i, i2);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.A00 += bArr.length;
        this.A01.write(bArr);
    }
}
