package p000X;

import java.io.OutputStream;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class PdE extends OutputStream {
    public ByteBuffer A00;

    @Override // java.io.OutputStream
    public void write(int i) {
        this.A00.put((byte) i);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        this.A00.put(bArr, i, i2);
    }
}
