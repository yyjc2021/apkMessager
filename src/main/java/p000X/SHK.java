package p000X;

import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class SHK extends C58928TfB implements U86 {
    @Override // p000X.U86
    public void AMd(int i, ByteBuffer byteBuffer) {
        float[] fArrA08 = TW3.A08(byteBuffer, i, 0);
        if (fArrA08 == null) {
            throw AnonymousClass001.A0L("values cannot be null");
        }
        this.A01 = fArrA08;
        this.A00 = fArrA08.length;
    }
}
