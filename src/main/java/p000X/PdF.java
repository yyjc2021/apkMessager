package p000X;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes10.dex */
public final class PdF extends OutputStream {
    public FileOutputStream A00;
    public boolean A01;

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.A01) {
            return;
        }
        this.A01 = true;
        flush();
        try {
            this.A00.getFD().sync();
        } catch (IOException e) {
            AbstractC116545dq.A06("AtomicFile", "Failed to sync file descriptor:", e);
        }
        this.A00.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.A00.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        this.A00.write(i);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.A00.write(bArr, i, i2);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.A00.write(bArr);
    }
}
