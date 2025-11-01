package p000X;

import android.media.MediaCodec;
import java.io.Closeable;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes10.dex */
public final class RJS implements Closeable {
    public final ByteBuffer A02;
    public final int A03;
    public final MediaCodec A04;
    public final AtomicBoolean A05 = AbstractC36435HSq.A1K(false);
    public int A00 = 0;
    public long A01 = 0;

    public RJS(MediaCodec mediaCodec, ByteBuffer byteBuffer, int i) {
        this.A04 = mediaCodec;
        this.A03 = i;
        this.A02 = byteBuffer;
    }

    public void A00() throws MediaCodec.CryptoException {
        int i;
        if (!this.A05.compareAndSet(false, true) || (i = this.A03) < 0) {
            return;
        }
        this.A04.queueInputBuffer(i, 0, this.A00, this.A01, 0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws MediaCodec.CryptoException {
        A00();
    }
}
