package p000X;

import java.io.OutputStream;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class PdI extends OutputStream {
    public final ByteBuffer A00;

    public PdI(ByteBuffer byteBuffer) {
        C24750yX.A0G(byteBuffer, 1);
        this.A00 = byteBuffer;
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        this.A00.put((byte) i);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        C24750yX.A0G(bArr, 0);
        this.A00.put(bArr, i, i2);
    }
}
