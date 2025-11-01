package p000X;

import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class SHB extends C56268RzK implements U86 {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.U86
    public void AMd(int i, ByteBuffer byteBuffer) {
        C58929TfC[] c58929TfCArr = (C58929TfC[]) TW3.A0B(SHA.class, byteBuffer, i, 0, 4);
        if (c58929TfCArr == null) {
            throw AnonymousClass001.A0L(AbstractC93724aA.A00(1024));
        }
        this.A01 = c58929TfCArr;
        this.A00 = c58929TfCArr.length;
    }
}
