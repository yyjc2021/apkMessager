package p000X;

import android.media.MediaCodec;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;

/* renamed from: X.R9z, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54538R9z implements InterfaceC55817RqD {
    public boolean A00 = false;
    public MediaCodec.BufferInfo A01;
    public final int A02;
    public final WeakReference A03;

    public C54538R9z(int i, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        this.A03 = AbstractC93734aB.A1C(byteBuffer);
        this.A02 = i;
        this.A01 = bufferInfo;
    }

    public void A00(int i, long j, int i2) {
        MediaCodec.BufferInfo bufferInfo = this.A01;
        if (bufferInfo == null) {
            bufferInfo = new MediaCodec.BufferInfo();
        }
        bufferInfo.set(0, i, j, i2);
        this.A01 = bufferInfo;
    }

    @Override // p000X.InterfaceC55817RqD
    public MediaCodec.BufferInfo AcZ() {
        MediaCodec.BufferInfo bufferInfo = this.A01;
        return bufferInfo == null ? new MediaCodec.BufferInfo() : bufferInfo;
    }

    @Override // p000X.InterfaceC55817RqD
    public ByteBuffer getByteBuffer() {
        Object obj = this.A03.get();
        if (obj != null) {
            return (ByteBuffer) obj;
        }
        throw AnonymousClass001.A0O();
    }
}
