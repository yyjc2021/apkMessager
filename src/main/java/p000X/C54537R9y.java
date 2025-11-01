package p000X;

import android.media.MediaCodec;
import com.facebook.common.dextricks.Constants;
import java.nio.ByteBuffer;

/* renamed from: X.R9y, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54537R9y implements InterfaceC55817RqD {
    public final MediaCodec.BufferInfo A00;
    public final ByteBuffer A01;

    public C54537R9y() {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(Constants.LOAD_RESULT_NEED_REOPTIMIZATION);
        C24750yX.A0C(byteBufferAllocateDirect);
        this.A01 = byteBufferAllocateDirect;
        this.A00 = new MediaCodec.BufferInfo();
    }

    @Override // p000X.InterfaceC55817RqD
    public MediaCodec.BufferInfo AcZ() {
        return this.A00;
    }

    @Override // p000X.InterfaceC55817RqD
    public ByteBuffer getByteBuffer() {
        return this.A01;
    }
}
