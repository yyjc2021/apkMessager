package p000X;

/* loaded from: classes11.dex */
public abstract class Sl6 {
    public int A00;
    public int A01;

    public byte[] A00() {
        if (!(this instanceof SSW)) {
            SSV ssv = (SSV) this;
            byte[] bArrA00 = ssv.A00.A00();
            int i = ssv.A01 * ((Sl6) ssv).A00;
            byte[] bArr = new byte[i];
            for (int i2 = 0; i2 < i; i2++) {
                bArr[i2] = (byte) (255 - (bArrA00[i2] & 255));
            }
            return bArr;
        }
        SSW ssw = (SSW) this;
        int i3 = ((Sl6) ssw).A01;
        int i4 = ((Sl6) ssw).A00;
        int i5 = ssw.A01;
        if (i3 == i5 && i4 == ssw.A00) {
            return ssw.A02;
        }
        int i6 = i3 * i4;
        byte[] bArr2 = new byte[i6];
        int i7 = 0;
        if (i3 == i5) {
            System.arraycopy(ssw.A02, 0, bArr2, 0, i6);
            return bArr2;
        }
        for (int i8 = 0; i8 < i4; i8++) {
            System.arraycopy(ssw.A02, i7, bArr2, i8 * i3, i3);
            i7 += i5;
        }
        return bArr2;
    }

    public byte[] A01(byte[] bArr, int i) {
        if (this instanceof SSW) {
            SSW ssw = (SSW) this;
            if (i < 0 || i >= ((Sl6) ssw).A00) {
                throw AnonymousClass001.A0L("Requested row is outside the image: ".concat(String.valueOf(i)));
            }
            int i2 = ((Sl6) ssw).A01;
            if (bArr == null || bArr.length < i2) {
                bArr = new byte[i2];
            }
            System.arraycopy(ssw.A02, i * ssw.A01, bArr, 0, i2);
        } else {
            SSV ssv = (SSV) this;
            bArr = ssv.A00.A01(bArr, i);
            int i3 = ssv.A01;
            for (int i4 = 0; i4 < i3; i4++) {
                bArr[i4] = (byte) (255 - (bArr[i4] & 255));
            }
        }
        return bArr;
    }

    public final String toString() {
        char c;
        int i = this.A01;
        byte[] bArrA01 = new byte[i];
        int i2 = this.A00;
        StringBuilder sbA0l = AnonymousClass001.A0l((i + 1) * i2);
        for (int i3 = 0; i3 < i2; i3++) {
            bArrA01 = A01(bArrA01, i3);
            for (int i4 = 0; i4 < i; i4++) {
                int i5 = bArrA01[i4] & 255;
                if (i5 < 64) {
                    c = '#';
                } else if (i5 < 128) {
                    c = '+';
                } else {
                    c = ' ';
                    if (i5 < 192) {
                        c = '.';
                    }
                }
                sbA0l.append(c);
            }
            sbA0l.append('\n');
        }
        return sbA0l.toString();
    }
}
