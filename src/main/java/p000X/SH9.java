package p000X;

import android.graphics.BitmapFactory;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class SH9 extends C58364TBq implements U86 {
    @Override // p000X.U86
    public void AMd(int i, ByteBuffer byteBuffer) {
        Sf3 sf3 = (Sf3) TW3.A04(SHM.class, byteBuffer, i, 0);
        if (sf3 == null) {
            throw AnonymousClass001.A0L(AbstractC93724aA.A00(998));
        }
        this.A01 = sf3;
        byte[] bArrA07 = TW3.A07(byteBuffer, i, 1);
        if (bArrA07 == null) {
            throw AnonymousClass001.A0L(AbstractC93724aA.A00(997));
        }
        this.A00 = BitmapFactory.decodeByteArray(bArrA07, 0, bArrA07.length);
        TW3.A06(byteBuffer, i, 2);
    }
}
