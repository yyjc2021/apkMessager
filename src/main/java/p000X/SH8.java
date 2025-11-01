package p000X;

import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class SH8 extends Se1 implements U86 {
    @Override // p000X.U86
    public void AMd(int i, ByteBuffer byteBuffer) {
        byte[] bArrA07 = TW3.A07(byteBuffer, i, 1);
        if (bArrA07 == null) {
            throw AnonymousClass001.A0L("audio content cannot be null");
        }
        this.A00 = bArrA07;
    }
}
