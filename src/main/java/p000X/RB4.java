package p000X;

import android.media.MediaCodec;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class RB4 implements InterfaceC55876RrV {
    public MediaCodec.BufferInfo A00;
    public ByteBuffer A01;

    @Override // p000X.InterfaceC55876RrV
    public MediaCodec.BufferInfo AcZ() {
        return this.A00;
    }

    @Override // p000X.InterfaceC55876RrV
    public void Cwk(int i, long j, int i2) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC55876RrV
    public ByteBuffer getByteBuffer() {
        return this.A01;
    }
}
