package p000X;

import android.media.MediaCodec;
import com.facebook.common.dextricks.Constants;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class RB5 implements InterfaceC55876RrV {
    public final ByteBuffer A01 = ByteBuffer.allocateDirect(Constants.LOAD_RESULT_NEED_REOPTIMIZATION);
    public final MediaCodec.BufferInfo A00 = new MediaCodec.BufferInfo();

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
        return this.A01;
    }
}
