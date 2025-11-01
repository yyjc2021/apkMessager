package p000X;

import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class SHD extends C7Se implements U86 {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.U86
    public void AMd(int i, ByteBuffer byteBuffer) {
        this.A00 = TW3.A00(byteBuffer, i, 0);
        this.A07 = (C158687cO) TW3.A04(SHH.class, byteBuffer, i, 1);
        this.A05 = (C7JD) TW3.A03(SH4.class, byteBuffer, i, 2);
        this.A06 = (C158687cO) TW3.A04(SHH.class, byteBuffer, i, 3);
        this.A04 = (C7JD) TW3.A03(SH4.class, byteBuffer, i, 4);
        C58929TfC[] c58929TfCArr = (C58929TfC[]) TW3.A0B(SHA.class, byteBuffer, i, 5, 4);
        if (c58929TfCArr != null) {
            C56268RzK c56268RzK = new C56268RzK();
            c56268RzK.A01 = c58929TfCArr;
            c56268RzK.A00 = c58929TfCArr.length;
            this.A01 = c56268RzK;
        }
        this.A02 = (C7JD) TW3.A03(SH2.class, byteBuffer, i, 6);
        float[] fArrA08 = TW3.A08(byteBuffer, i, 7);
        if (fArrA08 != null) {
            C58928TfB c58928TfB = new C58928TfB();
            c58928TfB.A01 = fArrA08;
            c58928TfB.A00 = fArrA08.length;
            this.A08 = c58928TfB;
        }
        this.A03 = (C7JD) TW3.A03(SH5.class, byteBuffer, i, 8);
    }
}
