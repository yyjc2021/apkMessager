package p000X;

import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public abstract class SHF extends C7JD implements U86 {
    private Class A00() {
        return this instanceof SH5 ? SHK.class : this instanceof SH4 ? SHH.class : this instanceof SH3 ? SHG.class : this instanceof SH2 ? SHB.class : SHA.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    @Override // p000X.U86
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AMd(int i, ByteBuffer byteBuffer) {
        int i2;
        if (this instanceof SH5) {
            i2 = -1;
        } else if (this instanceof SH4) {
            i2 = 8;
        } else if (!(this instanceof SH3) && !(this instanceof SH2)) {
            i2 = 4;
        }
        U86[] u86ArrA0B = i2 != -1 ? TW3.A0B(A00(), byteBuffer, i, 0, i2) : TW3.A0A(A00(), byteBuffer, i, 0);
        if (u86ArrA0B == null) {
            throw AnonymousClass001.A0L("values cannot be null");
        }
        ((C7JD) this).A00 = u86ArrA0B;
        float[] fArrA08 = TW3.A08(byteBuffer, i, 1);
        if (fArrA08 == null) {
            throw AnonymousClass001.A0L("keyframes cannot be null");
        }
        ((C7Pn) this).A00 = fArrA08;
        C7QW[] c7qwArr = (C7QW[]) TW3.A0A(SHN.class, byteBuffer, i, 2);
        if (c7qwArr == null) {
            throw AnonymousClass001.A0L("tweens cannot be null");
        }
        this.A01 = c7qwArr;
    }
}
