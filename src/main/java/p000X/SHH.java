package p000X;

import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class SHH extends C158687cO implements U86 {
    @Override // p000X.U86
    public void AMd(int i, ByteBuffer byteBuffer) {
        this.A00 = byteBuffer.getFloat(i);
        this.A01 = byteBuffer.getFloat(i + 4);
    }
}
