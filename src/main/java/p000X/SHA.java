package p000X;

import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class SHA extends C58929TfC implements U86 {
    @Override // p000X.U86
    public void AMd(int i, ByteBuffer byteBuffer) {
        this.A03 = byteBuffer.get(i) & 255;
        this.A02 = byteBuffer.get(i + 1) & 255;
        this.A01 = byteBuffer.get(i + 2) & 255;
        this.A00 = byteBuffer.get(i + 3) & 255;
    }
}
