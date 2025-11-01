package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.6QE, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6QE extends C158697cP implements InterfaceC162237iP {
    @Override // p000X.InterfaceC162237iP
    public void AMd(int i, ByteBuffer byteBuffer) {
        int i2;
        C6QB c6qb;
        C6QF[] c6qfArr = (C6QF[]) C6Q8.A06(C6QF.class, byteBuffer, i, 0);
        if (c6qfArr != null) {
            int length = c6qfArr.length;
            this.A00 = length;
            byte[] bArr = new byte[length];
            this.A02 = bArr;
            this.A01 = 0;
            int i3 = 0;
            for (C6QF c6qf : c6qfArr) {
                byte b = c6qf.A00;
                if (b == 0 || b == 1) {
                    i3 += 2;
                } else if (b == 2) {
                    i3 += 4;
                } else if (b == 3) {
                    i3 += 6;
                }
                this.A01 = i3;
            }
            float[] fArr = new float[i3];
            this.A03 = fArr;
            int i4 = 0;
            for (int i5 = 0; i5 < length; i5++) {
                byte b2 = c6qfArr[i5].A00;
                bArr[i5] = b2;
                if (b2 == 0 || b2 == 1) {
                    i2 = i4 + 1;
                    c6qb = c6qfArr[i5].A03;
                } else if (b2 == 2) {
                    int i6 = i4 + 1;
                    C6QF c6qf2 = c6qfArr[i5];
                    C6QB c6qb2 = c6qf2.A03;
                    fArr[i4] = c6qb2.A00;
                    i4 = i6 + 1;
                    fArr[i6] = c6qb2.A01;
                    i2 = i4 + 1;
                    c6qb = c6qf2.A01;
                } else if (b2 == 3) {
                    int i7 = i4 + 1;
                    C6QF c6qf3 = c6qfArr[i5];
                    C6QB c6qb3 = c6qf3.A03;
                    fArr[i4] = c6qb3.A00;
                    int i8 = i7 + 1;
                    fArr[i7] = c6qb3.A01;
                    int i9 = i8 + 1;
                    C6QB c6qb4 = c6qf3.A01;
                    fArr[i8] = c6qb4.A00;
                    i4 = i9 + 1;
                    fArr[i9] = c6qb4.A01;
                    i2 = i4 + 1;
                    c6qb = c6qf3.A02;
                }
                fArr[i4] = c6qb.A00;
                i4 = i2 + 1;
                fArr[i2] = c6qb.A01;
            }
        }
    }
}
