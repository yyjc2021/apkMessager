package p000X;

import android.media.MediaCodec;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class RB6 implements InterfaceC55876RrV {
    public MediaCodec.BufferInfo A00;
    public boolean A01;
    public final int A02;
    public final WeakReference A03;

    public RB6(int i, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        this.A02 = i;
        this.A03 = AbstractC93734aB.A1C(byteBuffer);
        this.A00 = bufferInfo == null ? new MediaCodec.BufferInfo() : bufferInfo;
    }

    @Override // p000X.InterfaceC55876RrV
    public MediaCodec.BufferInfo AcZ() {
        return this.A00;
    }

    @Override // p000X.InterfaceC55876RrV
    public void Cwk(int i, long j, int i2) {
        this.A00.set(0, i, j, i2);
    }

    @Override // p000X.InterfaceC55876RrV
    public ByteBuffer getByteBuffer() {
        return (ByteBuffer) this.A03.get();
    }
}
