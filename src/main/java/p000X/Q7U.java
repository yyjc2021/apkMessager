package p000X;

import android.graphics.ImageFormat;
import android.util.Pair;
import java.nio.ByteBuffer;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class Q7U {
    public static final C52720PsD A00(C52720PsD c52720PsD) {
        long j;
        boolean z;
        int i;
        int i2;
        int i3;
        C52720PsD c52720PsD2;
        int i4;
        InterfaceC55529Rju[] interfaceC55529RjuArr = c52720PsD.A0C;
        int i5 = c52720PsD.A01;
        if (i5 != 35 || interfaceC55529RjuArr == null) {
            byte[] bArr = c52720PsD.A0A;
            if (bArr == null) {
                if (interfaceC55529RjuArr == null || interfaceC55529RjuArr.length != 3) {
                    bArr = null;
                } else {
                    int i6 = c52720PsD.A03;
                    int i7 = c52720PsD.A00;
                    InterfaceC55529Rju interfaceC55529Rju = interfaceC55529RjuArr[0];
                    InterfaceC55529Rju interfaceC55529Rju2 = interfaceC55529RjuArr[1];
                    InterfaceC55529Rju interfaceC55529Rju3 = interfaceC55529RjuArr[2];
                    C24750yX.A0F(interfaceC55529Rju);
                    C24750yX.A0F(interfaceC55529Rju2);
                    C24750yX.A0F(interfaceC55529Rju3);
                    R2Q r2q = (R2Q) interfaceC55529Rju;
                    ByteBuffer byteBuffer = r2q.A02;
                    C24750yX.A0C(byteBuffer);
                    R2Q r2q2 = (R2Q) interfaceC55529Rju2;
                    ByteBuffer byteBuffer2 = r2q2.A02;
                    C24750yX.A0C(byteBuffer2);
                    R2Q r2q3 = (R2Q) interfaceC55529Rju3;
                    ByteBuffer byteBuffer3 = r2q3.A02;
                    C24750yX.A0C(byteBuffer3);
                    int bitsPerPixel = ImageFormat.getBitsPerPixel(i5);
                    int i8 = bitsPerPixel / 8;
                    int i9 = i6 * i7;
                    bArr = new byte[(i9 * bitsPerPixel) / 8];
                    int i10 = r2q2.A01;
                    byte[] bArr2 = new byte[i10];
                    byte[] bArr3 = new byte[r2q3.A01];
                    int i11 = i9 * i8;
                    int i12 = i11 / 4;
                    int i13 = 0;
                    for (int i14 = 0; i14 < i7; i14++) {
                        int i15 = i8 * i6;
                        byteBuffer.get(bArr, i13, i15);
                        if (i7 - i14 != 1) {
                            byteBuffer.position((byteBuffer.position() + r2q.A01) - i15);
                        }
                        i13 += i15;
                        int i16 = i7 / 2;
                        if (i14 < i16) {
                            int i17 = i16 - i14 == 1 ? ((i6 / 2) - r2q2.A00) + 1 : i10;
                            byteBuffer2.get(bArr2, 0, i17);
                            byteBuffer3.get(bArr3, 0, i17);
                            int i18 = i6 / 2;
                            for (int i19 = 0; i19 < i18; i19++) {
                                int i20 = (i14 * i6) / 2;
                                bArr[i20 + i11 + i19] = bArr2[r2q2.A00 * i19];
                                bArr[i11 + i12 + i20 + i19] = bArr3[r2q3.A00 * i19];
                            }
                        }
                    }
                }
            }
            float[] fArr = c52720PsD.A0B;
            Pair pair = c52720PsD.A05;
            Long l = c52720PsD.A08;
            Float f = c52720PsD.A06;
            Long l2 = c52720PsD.A07;
            j = c52720PsD.A04;
            z = c52720PsD.A09;
            i = c52720PsD.A03;
            i2 = c52720PsD.A00;
            i3 = c52720PsD.A02;
            c52720PsD2 = new C52720PsD();
            c52720PsD2.A0A = bArr;
            c52720PsD2.A0C = interfaceC55529RjuArr;
            c52720PsD2.A0B = fArr;
            c52720PsD2.A05 = pair;
            c52720PsD2.A08 = l;
            c52720PsD2.A06 = f;
            c52720PsD2.A07 = l2;
            i4 = i5;
        } else {
            ByteBuffer byteBuffer4 = ((R2Q) interfaceC55529RjuArr[0]).A02;
            C24750yX.A0C(byteBuffer4);
            ByteBuffer byteBuffer5 = ((R2Q) interfaceC55529RjuArr[2]).A02;
            C24750yX.A0C(byteBuffer5);
            int iRemaining = byteBuffer4.remaining();
            int iRemaining2 = byteBuffer5.remaining();
            byte[] bArr4 = new byte[iRemaining + iRemaining2];
            byteBuffer4.get(bArr4, 0, iRemaining);
            byteBuffer5.get(bArr4, iRemaining, iRemaining2);
            float[] fArr2 = c52720PsD.A0B;
            Pair pair2 = c52720PsD.A05;
            Long l3 = c52720PsD.A08;
            Float f2 = c52720PsD.A06;
            Long l4 = c52720PsD.A07;
            j = c52720PsD.A04;
            z = c52720PsD.A09;
            i = c52720PsD.A03;
            i2 = c52720PsD.A00;
            i3 = c52720PsD.A02;
            i4 = 17;
            c52720PsD2 = new C52720PsD();
            c52720PsD2.A0A = bArr4;
            c52720PsD2.A0C = interfaceC55529RjuArr;
            c52720PsD2.A0B = fArr2;
            c52720PsD2.A05 = pair2;
            c52720PsD2.A08 = l3;
            c52720PsD2.A06 = f2;
            c52720PsD2.A07 = l4;
        }
        c52720PsD2.A01 = i4;
        c52720PsD2.A04 = j;
        c52720PsD2.A09 = z;
        c52720PsD2.A03 = i;
        c52720PsD2.A00 = i2;
        c52720PsD2.A02 = i3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52720PsD2;
    }
}
