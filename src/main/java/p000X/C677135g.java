package p000X;

import java.io.IOException;

/* renamed from: X.35g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C677135g extends AbstractC30253EFc {
    public long A00;
    public long A01;
    public byte[] A02;

    private void A00(int i) {
        if (i < 0) {
            throw new FEj(2, AbstractC10760Rg.A0V("Negative length: ", i));
        }
        long j = this.A00;
        if (j > 0 && i > j) {
            throw new FEj(3, String.format("Container length %s exceeded max allowed %s", Integer.valueOf(i), Long.valueOf(j)));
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
        byte[] bArr = this.A02;
        super.A00.A00(bArr, 1);
        return bArr[0];
    }

    @Override // p000X.AbstractC30253EFc
    public double A0d() {
        return Double.longBitsToDouble(A0g());
    }

    @Override // p000X.AbstractC30253EFc
    public float A0e() {
        return Float.intBitsToFloat(A0f());
    }

    @Override // p000X.AbstractC30253EFc
    public int A0f() {
        byte[] bArr = this.A02;
        C58982lI c58982lI = C58972lH.A02;
        return C18Q.A02(super.A00, bArr);
    }

    @Override // p000X.AbstractC30253EFc
    public long A0g() {
        byte[] bArr = this.A02;
        C58982lI c58982lI = C58972lH.A02;
        super.A00.A00(bArr, 8);
        return (bArr[7] & 255) | ((bArr[0] & 255) << 56) | ((bArr[1] & 255) << 48) | ((bArr[2] & 255) << 40) | ((bArr[3] & 255) << 32) | ((bArr[4] & 255) << 24) | ((bArr[5] & 255) << 16) | ((bArr[6] & 255) << 8);
    }

    @Override // p000X.AbstractC30253EFc
    public C58942lE A0h() {
        byte bA0c = A0c();
        return new C58942lE("", bA0c, bA0c == 0 ? (short) 0 : A0m());
    }

    @Override // p000X.AbstractC30253EFc
    public C83453u7 A0i() {
        byte bA0c = A0c();
        int iA0f = A0f();
        A00(iA0f);
        A18(bA0c);
        C58982lI c58982lI = C58972lH.A02;
        return new C83453u7(iA0f, bA0c);
    }

    @Override // p000X.AbstractC30253EFc
    public C56341S1p A0j() {
        byte bA0c = A0c();
        byte bA0c2 = A0c();
        int iA0f = A0f();
        A00(iA0f);
        A18(bA0c);
        A18(bA0c2);
        C58982lI c58982lI = C58972lH.A02;
        return new C56341S1p(bA0c, bA0c2, iA0f);
    }

    @Override // p000X.AbstractC30253EFc
    public C8NL A0k() {
        byte bA0c = A0c();
        int iA0f = A0f();
        A00(iA0f);
        A18(bA0c);
        C58982lI c58982lI = C58972lH.A02;
        return new C8NL(iA0f, bA0c);
    }

    @Override // p000X.AbstractC30253EFc
    public String A0l() {
        int iA0f = A0f();
        if (iA0f < 0) {
            throw new FEj(2, AbstractC10760Rg.A0V("Negative length: ", iA0f));
        }
        long j = this.A01;
        if (j > 0 && iA0f > j) {
            throw new FEj(3, String.format("String/binary length %s exceeded max allowed %s", Integer.valueOf(iA0f), Long.valueOf(j)));
        }
        C58982lI c58982lI = C58972lH.A02;
        byte[] bArr = new byte[iA0f];
        super.A00.A00(bArr, iA0f);
        return new String(bArr, AbstractC59132lk.A00);
    }

    @Override // p000X.AbstractC30253EFc
    public short A0m() {
        byte[] bArr = this.A02;
        C58982lI c58982lI = C58972lH.A02;
        super.A00.A00(bArr, 2);
        return (short) ((bArr[1] & 255) | ((bArr[0] & 255) << 8));
    }

    @Override // p000X.AbstractC30253EFc
    public void A0o() {
    }

    @Override // p000X.AbstractC30253EFc
    public void A0p() {
    }

    @Override // p000X.AbstractC30253EFc
    public void A0q() {
        A0t((byte) 0);
    }

    @Override // p000X.AbstractC30253EFc
    public void A0r() {
    }

    @Override // p000X.AbstractC30253EFc
    public void A0s() {
    }

    @Override // p000X.AbstractC30253EFc
    public void A0t(byte b) throws IOException {
        byte[] bArr = this.A02;
        bArr[0] = b;
        super.A00.A01(bArr, 1);
    }

    @Override // p000X.AbstractC30253EFc
    public void A0u(double d) {
        A0x(Double.doubleToLongBits(d));
    }

    @Override // p000X.AbstractC30253EFc
    public void A0v(float f) {
        A0w(Float.floatToIntBits(f));
    }

    @Override // p000X.AbstractC30253EFc
    public void A0w(int i) throws IOException {
        byte[] bArr = this.A02;
        bArr[0] = (byte) ((i >> 24) & 255);
        bArr[1] = (byte) ((i >> 16) & 255);
        bArr[2] = (byte) ((i >> 8) & 255);
        bArr[3] = (byte) (i & 255);
        super.A00.A01(bArr, 4);
    }

    @Override // p000X.AbstractC30253EFc
    public void A0x(long j) throws IOException {
        byte[] bArr = this.A02;
        bArr[0] = (byte) ((j >> 56) & 255);
        bArr[1] = (byte) ((j >> 48) & 255);
        bArr[2] = (byte) ((j >> 40) & 255);
        bArr[3] = (byte) ((j >> 32) & 255);
        bArr[4] = (byte) ((j >> 24) & 255);
        bArr[5] = (byte) ((j >> 16) & 255);
        bArr[6] = (byte) ((j >> 8) & 255);
        bArr[7] = (byte) (j & 255);
        super.A00.A01(bArr, 8);
    }

    @Override // p000X.AbstractC30253EFc
    public void A0y(C58942lE c58942lE) {
        A0t(c58942lE.A00);
        A13(c58942lE.A03);
    }

    @Override // p000X.AbstractC30253EFc
    public void A0z(C83453u7 c83453u7) {
        A0t(c83453u7.A00);
        A0w(c83453u7.A01);
    }

    @Override // p000X.AbstractC30253EFc
    public void A10(C56341S1p c56341S1p) {
        A0t(c56341S1p.A00);
        A0t(c56341S1p.A01);
        A0w(c56341S1p.A02);
    }

    @Override // p000X.AbstractC30253EFc
    public void A11(C8NL c8nl) {
        A0t(c8nl.A00);
        A0w(c8nl.A01);
    }

    @Override // p000X.AbstractC30253EFc
    public void A12(String str) throws IOException {
        byte[] bytes = str.getBytes(AbstractC59132lk.A00);
        int length = bytes.length;
        A0w(length);
        super.A00.A01(bytes, length);
    }

    @Override // p000X.AbstractC30253EFc
    public void A13(short s) throws IOException {
        byte[] bArr = this.A02;
        bArr[0] = (byte) ((s >> 8) & 255);
        bArr[1] = (byte) (s & 255);
        super.A00.A01(bArr, 2);
    }

    @Override // p000X.AbstractC30253EFc
    public void A14(boolean z) {
        A0t(z ? (byte) 1 : (byte) 0);
    }

    @Override // p000X.AbstractC30253EFc
    public void A15(byte[] bArr) throws IOException {
        int length = bArr.length;
        A0w(length);
        super.A00.A01(bArr, length);
    }

    @Override // p000X.AbstractC30253EFc
    public boolean A16() {
        return A0c() == 1;
    }

    @Override // p000X.AbstractC30253EFc
    public byte[] A17() {
        int iA0f = A0f();
        C58982lI c58982lI = C58972lH.A02;
        byte[] bArr = new byte[iA0f];
        super.A00.A00(bArr, iA0f);
        return bArr;
    }
}
