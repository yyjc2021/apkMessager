package p000X;

import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class Pd7 extends InputStream {
    public ByteBuffer A00;

    @Override // java.io.InputStream
    public int available() {
        return this.A00.remaining();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        C24750yX.A0G(bArr, 0);
        ByteBuffer byteBuffer = this.A00;
        if (!byteBuffer.hasRemaining()) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), i2);
        byteBuffer.get(bArr, i, iMin);
        return iMin;
    }

    @Override // java.io.InputStream
    public int read() {
        return this.A00.get();
    }
}
