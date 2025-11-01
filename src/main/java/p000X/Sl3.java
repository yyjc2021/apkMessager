package p000X;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* loaded from: classes11.dex */
public final class Sl3 {
    public long A00;
    public WritableByteChannel A01;

    public void A00() throws IOException {
        long j = this.A00 % 8;
        if (j != 0) {
            A02(ByteBuffer.wrap(new byte[8 - ((int) j)]));
        }
    }

    public void A01(int i) throws IOException {
        A02(ByteBuffer.wrap(new byte[]{(byte) (i >>> 0), (byte) (i >>> 8), (byte) (i >>> 16), (byte) (i >>> 24)}));
    }

    public void A02(ByteBuffer byteBuffer) throws IOException {
        long jRemaining = byteBuffer.remaining();
        while (byteBuffer.hasRemaining()) {
            this.A01.write(byteBuffer);
        }
        this.A00 += jRemaining;
    }
}
