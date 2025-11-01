package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.google.repack.protobuf.CodedOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes10.dex */
public final class PTR extends CodedOutputStream {
    public int A00;
    public int A01;
    public int A02;
    public OutputStream A03;
    public byte[] A04;

    public static void A00(PTR ptr) throws IOException {
        ptr.A03.write(ptr.A04, 0, ptr.A01);
        ptr.A01 = 0;
    }

    public static void A06(PTR ptr, int i) throws IOException {
        if (ptr.A00 - ptr.A01 < i) {
            A00(ptr);
        }
    }

    public static void A07(PTR ptr, byte[] bArr, int i, int i2) throws IOException {
        int i3 = ptr.A00;
        int i4 = ptr.A01;
        int i5 = i3 - i4;
        byte[] bArr2 = ptr.A04;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, bArr2, i4, i2);
            ptr.A01 += i2;
        } else {
            System.arraycopy(bArr, i, bArr2, i4, i5);
            int i6 = i + i5;
            i2 -= i5;
            ptr.A01 = i3;
            ptr.A02 += i5;
            A00(ptr);
            if (i2 <= i3) {
                System.arraycopy(bArr, i6, bArr2, 0, i2);
                ptr.A01 = i2;
            } else {
                ptr.A03.write(bArr, i6, i2);
            }
        }
        ptr.A02 += i2;
    }

    public final void A0J(int value) {
        byte[] bArr = this.A04;
        int i = this.A01;
        int i2 = i + 1;
        this.A01 = i2;
        AbstractC50863Ofy.A1C(value, bArr, i);
        int i3 = i2 + 1;
        this.A01 = i3;
        AbstractC50863Ofy.A1C(value >> 8, bArr, i2);
        int i4 = i3 + 1;
        this.A01 = i4;
        AbstractC50863Ofy.A1C(value >> 16, bArr, i3);
        this.A01 = i4 + 1;
        AbstractC50863Ofy.A1C(value >> 24, bArr, i4);
        this.A02 += 4;
    }

    public final void A0K(int value) {
        byte[] bArr;
        int i;
        int i2;
        byte[] bArr2;
        long j;
        if (CodedOutputStream.A02) {
            long j2 = this.A01;
            while (true) {
                int i3 = value & (-128);
                bArr2 = this.A04;
                int i4 = this.A01;
                this.A01 = i4 + 1;
                j = i4;
                if (i3 == 0) {
                    break;
                }
                C51188OmG.A07(bArr2, (byte) ((value & StringTreeSet.OFFSET_BASE_ENCODING) | 128), j);
                value >>>= 7;
            }
            C51188OmG.A07(bArr2, (byte) value, j);
            i2 = this.A02 + ((int) (this.A01 - j2));
        } else {
            while (true) {
                int i5 = value & (-128);
                bArr = this.A04;
                i = this.A01;
                this.A01 = i + 1;
                if (i5 == 0) {
                    break;
                }
                bArr[i] = (byte) ((value & StringTreeSet.OFFSET_BASE_ENCODING) | 128);
                this.A02++;
                value >>>= 7;
            }
            bArr[i] = (byte) value;
            i2 = this.A02 + 1;
        }
        this.A02 = i2;
    }

    public final void A0L(long value) {
        byte[] bArr = this.A04;
        int i = this.A01;
        int i2 = i + 1;
        this.A01 = i2;
        int iA08 = AbstractC50863Ofy.A08((int) (value & 255), bArr, i, i2);
        this.A01 = iA08;
        int iA082 = AbstractC50863Ofy.A08((int) ((value >> 8) & 255), bArr, i2, iA08);
        this.A01 = iA082;
        int iA083 = AbstractC50863Ofy.A08((int) ((value >> 16) & 255), bArr, iA08, iA082);
        this.A01 = iA083;
        int iA084 = AbstractC50863Ofy.A08((int) (255 & (value >> 24)), bArr, iA082, iA083);
        this.A01 = iA084;
        AbstractC50866Og1.A0w(value, bArr, 32, iA083);
        int i3 = iA084 + 1;
        this.A01 = i3;
        AbstractC50866Og1.A0w(value, bArr, 40, iA084);
        int i4 = i3 + 1;
        this.A01 = i4;
        AbstractC50866Og1.A0w(value, bArr, 48, i3);
        this.A01 = i4 + 1;
        AbstractC50866Og1.A0w(value, bArr, 56, i4);
        this.A02 += 8;
    }

    public final void A0M(long value) {
        byte[] bArr;
        int i;
        int i2;
        int i3;
        byte[] bArr2;
        long j;
        int i4;
        if (CodedOutputStream.A02) {
            long j2 = this.A01;
            while (true) {
                long j3 = value & (-128);
                bArr2 = this.A04;
                int i5 = this.A01;
                this.A01 = i5 + 1;
                j = i5;
                i4 = (int) value;
                if (j3 == 0) {
                    break;
                }
                C51188OmG.A07(bArr2, (byte) ((i4 & StringTreeSet.OFFSET_BASE_ENCODING) | 128), j);
                value >>>= 7;
            }
            C51188OmG.A07(bArr2, (byte) i4, j);
            i3 = this.A02 + ((int) (this.A01 - j2));
        } else {
            while (true) {
                long j4 = value & (-128);
                bArr = this.A04;
                i = this.A01;
                this.A01 = i + 1;
                i2 = (int) value;
                if (j4 == 0) {
                    break;
                }
                bArr[i] = (byte) ((i2 & StringTreeSet.OFFSET_BASE_ENCODING) | 128);
                this.A02++;
                value >>>= 7;
            }
            bArr[i] = (byte) i2;
            i3 = this.A02 + 1;
        }
        this.A02 = i3;
    }
}
