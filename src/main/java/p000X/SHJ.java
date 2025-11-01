package p000X;

import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class SHJ extends C7JE implements U86 {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.U86
    public void AMd(int i, ByteBuffer byteBuffer) {
        float[] fArrA08 = TW3.A08(byteBuffer, i, 0);
        if (fArrA08 == null) {
            throw AnonymousClass001.A0L("values cannot be null");
        }
        ((C7JE) this).A00 = fArrA08;
        float[] fArrA082 = TW3.A08(byteBuffer, i, 1);
        if (fArrA082 == null) {
            throw AnonymousClass001.A0L("keyframes cannot be null");
        }
        ((C7Pn) this).A00 = fArrA082;
        C7QW[] c7qwArr = (C7QW[]) TW3.A0A(SHN.class, byteBuffer, i, 2);
        if (c7qwArr == null) {
            throw AnonymousClass001.A0L("tweens cannot be null");
        }
        this.A01 = c7qwArr;
    }
}
