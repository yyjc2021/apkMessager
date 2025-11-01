package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import com.facebook.common.dextricks.StringTreeSet;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;

/* renamed from: X.2li */
/* loaded from: classes2.dex */
public final class C59112li extends AbstractC30253EFc {
    public short A00;
    public C59122lj A01;
    public C58942lE A02;
    public Boolean A03;
    public final byte[] A04;
    public final long A05;
    public final long A06;
    public static final C58942lE A08 = new C58942lE("", (byte) 0, 0);
    public static final byte[] A07 = {0, 0, 1, 3, 7, 0, 4, 0, 5, 0, 6, 8, 12, 11, 10, 9, 0, 0, 0, DalvikInternals.IOPRIO_CLASS_SHIFT};

    public C59112li(C58972lH c58972lH, long j, long j2) {
        super.A00 = c58972lH;
        C59122lj c59122lj = new C59122lj();
        c59122lj.A00 = -1;
        c59122lj.A01 = new short[15];
        this.A01 = c59122lj;
        this.A00 = (short) 0;
        this.A02 = null;
        this.A03 = null;
        this.A04 = new byte[10];
        this.A06 = j;
        this.A05 = j2;
    }

    public static byte A00(byte b) {
        byte b2 = (byte) (b & 15);
        switch (b2) {
            case 0:
                return (byte) 0;
            case 1:
            case 2:
                return (byte) 2;
            case 3:
                return (byte) 3;
            case 4:
                return (byte) 6;
            case 5:
                return (byte) 8;
            case 6:
                return (byte) 10;
            case 7:
                return (byte) 4;
            case 8:
                return (byte) 11;
            case 9:
                return (byte) 15;
            case 10:
                return (byte) 14;
            case 11:
                return DalvikInternals.IOPRIO_CLASS_SHIFT;
            case 12:
                return (byte) 12;
            case 13:
                return (byte) 19;
            default:
                FEj fEj = new FEj(AbstractC10760Rg.A0V("don't know what type: ", b2));
                fEj.type_ = 0;
                throw fEj;
        }
    }

    private int A01() {
        C58982lI c58982lI = C58972lH.A02;
        int i = 0;
        int i2 = 0;
        while (true) {
            byte bA0c = A0c();
            i |= (bA0c & 127) << i2;
            if ((bA0c & 128) != 128) {
                return i;
            }
            i2 += 7;
        }
    }

    private void A02(byte b) throws IOException {
        byte[] bArr = this.A04;
        bArr[0] = b;
        super.A00.A01(bArr, 1);
    }

    private void A03(int i) {
        if (i < 0) {
            throw new FEj(2, AbstractC10760Rg.A0V("Negative length: ", i));
        }
        long j = this.A05;
        if (j > 0 && i > j) {
            throw new FEj(3, String.format("Container length %s exceeded max allowed %s", Integer.valueOf(i), Long.valueOf(j)));
        }
    }

    private void A04(int i) {
        if (i < 0) {
            throw new FEj(2, AbstractC10760Rg.A0V("Negative length: ", i));
        }
        long j = this.A06;
        if (j > 0 && i > j) {
            throw new FEj(3, String.format("String/binary length %s exceeded max allowed %s", Integer.valueOf(i), Long.valueOf(j)));
        }
    }

    private void A05(int i) throws IOException {
        int i2 = 0;
        while (true) {
            int i3 = i & (-128);
            byte[] bArr = this.A04;
            int i4 = i2 + 1;
            if (i3 == 0) {
                bArr[i2] = (byte) i;
                super.A00.A01(bArr, i4);
                return;
            } else {
                bArr[i2] = (byte) ((i & StringTreeSet.OFFSET_BASE_ENCODING) | 128);
                i >>>= 7;
                i2 = i4;
            }
        }
    }

    private void A18(byte b) {
        int i = b & 15;
        if (i == 2 || i == 3 || i == 4 || i == 6 || i == 8) {
            return;
        }
        switch (i) {
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return;
            default:
                throw new FEj(1, AbstractC10760Rg.A0V("Unexpected data type ", (byte) i));
        }
    }

    @Override // p000X.AbstractC30253EFc
    public byte A0c() {
        C58982lI c58982lI = C58972lH.A02;
        C58972lH c58972lH = super.A00;
        byte[] bArr = this.A04;
        c58972lH.A00(bArr, 1);
        return bArr[0];
    }

    @Override // p000X.AbstractC30253EFc
    public double A0d() {
        super.A00.A00(this.A04, 8);
        return Double.longBitsToDouble(((r7[0] & 255) << 56) | ((r7[1] & 255) << 48) | ((r7[2] & 255) << 40) | ((r7[3] & 255) << 32) | ((r7[4] & 255) << 24) | ((r7[5] & 255) << 16) | ((r7[6] & 255) << 8) | (255 & r7[7]));
    }

    @Override // p000X.AbstractC30253EFc
    public float A0e() {
        return Float.intBitsToFloat(C18Q.A02(super.A00, this.A04));
    }

    @Override // p000X.AbstractC30253EFc
    public int A0f() {
        int iA01 = A01();
        return (-(iA01 & 1)) ^ (iA01 >>> 1);
    }

    @Override // p000X.AbstractC30253EFc
    public long A0g() {
        C58982lI c58982lI = C58972lH.A02;
        int i = 0;
        long j = 0;
        while (true) {
            j |= (r2 & 127) << i;
            if ((A0c() & 128) != 128) {
                return (-(j & 1)) ^ (j >>> 1);
            }
            i += 7;
        }
    }

    @Override // p000X.AbstractC30253EFc
    public C58942lE A0h() {
        byte bA0c = A0c();
        if (bA0c == 0) {
            return A08;
        }
        short s = (short) ((bA0c & 240) >> 4);
        int i = bA0c & 15;
        byte b = (byte) i;
        C58942lE c58942lE = new C58942lE("", A00(b), s == 0 ? A0m() : (short) (this.A00 + s));
        if (i == 1 || i == 2) {
            this.A03 = b == 1 ? Boolean.TRUE : Boolean.FALSE;
        }
        this.A00 = c58942lE.A03;
        return c58942lE;
    }

    @Override // p000X.AbstractC30253EFc
    public C83453u7 A0i() {
        byte bA0c = A0c();
        int iA01 = (bA0c >> 4) & 15;
        if (iA01 == 15) {
            iA01 = A01();
        }
        A03(iA01);
        byte bA00 = A00(bA0c);
        A18(bA00);
        C58982lI c58982lI = C58972lH.A02;
        return new C83453u7(iA01, bA00);
    }

    @Override // p000X.AbstractC30253EFc
    public C56341S1p A0j() {
        int iA01 = A01();
        A03(iA01);
        byte bA0c = iA01 == 0 ? (byte) 0 : A0c();
        byte bA00 = A00((byte) (bA0c >> 4));
        byte bA002 = A00((byte) (bA0c & 15));
        if (iA01 > 0) {
            A18(bA00);
            A18(bA002);
            C58982lI c58982lI = C58972lH.A02;
        }
        return new C56341S1p(bA00, bA002, iA01);
    }

    @Override // p000X.AbstractC30253EFc
    public C8NL A0k() {
        C83453u7 c83453u7A0i = A0i();
        return new C8NL(c83453u7A0i.A01, c83453u7A0i.A00);
    }

    @Override // p000X.AbstractC30253EFc
    public String A0l() {
        int iA01 = A01();
        A04(iA01);
        if (iA01 == 0) {
            return "";
        }
        C58982lI c58982lI = C58972lH.A02;
        if (-1 >= iA01) {
            return new String((byte[]) null, 0, iA01, AbstractC59132lk.A00);
        }
        byte[] bArr = new byte[iA01];
        super.A00.A00(bArr, iA01);
        return new String(bArr, AbstractC59132lk.A00);
    }

    @Override // p000X.AbstractC30253EFc
    @NeverInline
    public short A0m() {
        int iA01 = A01();
        return (short) ((-(iA01 & 1)) ^ (iA01 >>> 1));
    }

    @Override // p000X.AbstractC30253EFc
    public void A0o() {
        this.A01.A00(this.A00);
        this.A00 = (short) 0;
    }

    @Override // p000X.AbstractC30253EFc
    public void A0p() {
        C59122lj c59122lj = this.A01;
        short[] sArr = c59122lj.A01;
        int i = c59122lj.A00;
        c59122lj.A00 = i - 1;
        this.A00 = sArr[i];
    }

    @Override // p000X.AbstractC30253EFc
    public void A0q() throws IOException {
        A02((byte) 0);
    }

    @Override // p000X.AbstractC30253EFc
    public void A0r() {
        this.A01.A00(this.A00);
        this.A00 = (short) 0;
    }

    @Override // p000X.AbstractC30253EFc
    public void A0s() {
        C59122lj c59122lj = this.A01;
        short[] sArr = c59122lj.A01;
        int i = c59122lj.A00;
        c59122lj.A00 = i - 1;
        this.A00 = sArr[i];
    }

    @Override // p000X.AbstractC30253EFc
    public void A0t(byte b) throws IOException {
        A02(b);
    }

    @Override // p000X.AbstractC30253EFc
    public void A0u(double d) throws IOException {
        long jDoubleToLongBits = Double.doubleToLongBits(d);
        byte[] bArr = this.A04;
        bArr[0] = (byte) ((jDoubleToLongBits >> 56) & 255);
        bArr[1] = (byte) ((jDoubleToLongBits >> 48) & 255);
        bArr[2] = (byte) ((jDoubleToLongBits >> 40) & 255);
        bArr[3] = (byte) ((jDoubleToLongBits >> 32) & 255);
        bArr[4] = (byte) ((jDoubleToLongBits >> 24) & 255);
        bArr[5] = (byte) ((jDoubleToLongBits >> 16) & 255);
        bArr[6] = (byte) ((jDoubleToLongBits >> 8) & 255);
        bArr[7] = (byte) (jDoubleToLongBits & 255);
        super.A00.A01(bArr, 8);
    }

    @Override // p000X.AbstractC30253EFc
    public void A0v(float f) throws IOException {
        int iFloatToIntBits = Float.floatToIntBits(f);
        byte[] bArr = this.A04;
        bArr[0] = (byte) ((iFloatToIntBits >> 24) & 255);
        bArr[1] = (byte) ((iFloatToIntBits >> 16) & 255);
        bArr[2] = (byte) ((iFloatToIntBits >> 8) & 255);
        bArr[3] = (byte) (iFloatToIntBits & 255);
        super.A00.A01(bArr, 4);
    }

    @Override // p000X.AbstractC30253EFc
    public void A0w(int i) throws IOException {
        A05((i >> 31) ^ (i << 1));
    }

    @Override // p000X.AbstractC30253EFc
    public void A0x(long j) throws IOException {
        long j2 = (j >> 63) ^ (j << 1);
        int i = 0;
        while (true) {
            long j3 = (-128) & j2;
            byte[] bArr = this.A04;
            int i2 = i + 1;
            if (j3 == 0) {
                bArr[i] = (byte) j2;
                super.A00.A01(bArr, i2);
                return;
            } else {
                bArr[i] = (byte) ((127 & j2) | 128);
                j2 >>>= 7;
                i = i2;
            }
        }
    }

    @Override // p000X.AbstractC30253EFc
    public void A0y(C58942lE c58942lE) throws IOException {
        int i;
        byte b = c58942lE.A00;
        if (b == 2) {
            this.A02 = c58942lE;
            return;
        }
        byte b2 = A07[b];
        short s = c58942lE.A03;
        short s2 = this.A00;
        if (s <= s2 || (i = s - s2) > 15) {
            A02(b2);
            A13(s);
        } else {
            A02((byte) (b2 | (i << 4)));
        }
        this.A00 = s;
    }

    @Override // p000X.AbstractC30253EFc
    public void A0z(C83453u7 c83453u7) throws IOException {
        byte b = c83453u7.A00;
        int i = c83453u7.A01;
        if (i <= 14) {
            A02((byte) (A07[b] | (i << 4)));
        } else {
            A02((byte) (A07[b] | 240));
            A05(i);
        }
    }

    @Override // p000X.AbstractC30253EFc
    public void A10(C56341S1p c56341S1p) throws IOException {
        int i;
        int i2 = c56341S1p.A02;
        if (i2 == 0) {
            i = 0;
        } else {
            A05(i2);
            byte b = c56341S1p.A00;
            byte[] bArr = A07;
            i = bArr[c56341S1p.A01] | (bArr[b] << 4);
        }
        A02((byte) i);
    }

    @Override // p000X.AbstractC30253EFc
    public void A11(C8NL c8nl) throws IOException {
        byte b = c8nl.A00;
        int i = c8nl.A01;
        if (i <= 14) {
            A02((byte) (A07[b] | (i << 4)));
        } else {
            A02((byte) (A07[b] | 240));
            A05(i);
        }
    }

    @Override // p000X.AbstractC30253EFc
    public void A12(String str) throws IOException {
        byte[] bytes = str.getBytes(AbstractC59132lk.A00);
        int length = bytes.length;
        A05(length);
        super.A00.A01(bytes, length);
    }

    @Override // p000X.AbstractC30253EFc
    @NeverInline
    public void A13(short s) throws IOException {
        A05((s >> 31) ^ (s << 1));
    }

    @Override // p000X.AbstractC30253EFc
    public void A14(boolean z) throws IOException {
        int i;
        C58942lE c58942lE = this.A02;
        if (c58942lE == null) {
            A02(z ? (byte) 1 : (byte) 2);
            return;
        }
        byte b = z ? (byte) 1 : (byte) 2;
        short s = c58942lE.A03;
        short s2 = this.A00;
        if (s <= s2 || (i = s - s2) > 15) {
            A02(b);
            A13(s);
        } else {
            A02((byte) (b | (i << 4)));
        }
        this.A00 = s;
        this.A02 = null;
    }

    @Override // p000X.AbstractC30253EFc
    public void A15(byte[] bArr) throws IOException {
        int length = bArr.length;
        A05(length);
        super.A00.A01(bArr, length);
    }

    @Override // p000X.AbstractC30253EFc
    public boolean A16() {
        Boolean bool = this.A03;
        if (bool == null) {
            return A0c() == 1;
        }
        boolean zBooleanValue = bool.booleanValue();
        this.A03 = null;
        return zBooleanValue;
    }

    @Override // p000X.AbstractC30253EFc
    public byte[] A17() {
        int iA01 = A01();
        A04(iA01);
        if (iA01 == 0) {
            return new byte[0];
        }
        C58982lI c58982lI = C58972lH.A02;
        byte[] bArr = new byte[iA01];
        super.A00.A00(bArr, iA01);
        return bArr;
    }
}
