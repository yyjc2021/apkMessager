package p000X;

import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class SHI extends SgE implements U86 {
    @Override // p000X.U86
    public void AMd(int i, ByteBuffer byteBuffer) {
        String strA06 = TW3.A06(byteBuffer, i, 0);
        if (strA06 == null) {
            throw AnonymousClass001.A0L(AbstractC93724aA.A00(1410));
        }
        this.A02 = strA06;
        this.A01 = TW3.A01(byteBuffer, i, 1);
        this.A00 = TW3.A01(byteBuffer, i, 2);
    }
}
