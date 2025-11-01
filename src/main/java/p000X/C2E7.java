package p000X;

import com.facebook.common.dextricks.DalvikInternals;

/* renamed from: X.2E7 */
/* loaded from: classes2.dex */
public final class C2E7 implements C4B3 {
    public static final byte[] A01;
    public static final byte[] A02;
    public static final byte[] A03;
    public static final byte[] A04;
    public static final byte[] A05;
    public static final byte[] A06;
    public static final byte[] A09;
    public static final byte[] A0A;
    public static final byte[][] A0D;
    public static final int A0E;
    public final int A00;
    public static final byte[] A0B = {-1, -40, -1};
    public static final byte[] A0C = {-119, 80, 78, 71, DalvikInternals.IOPRIO_CLASS_SHIFT, 10, 26, 10};
    public static final byte[] A07 = AbstractC48762Dc.A01("GIF87a");
    public static final byte[] A08 = AbstractC48762Dc.A01("GIF89a");

    static {
        byte[] bArrA01 = AbstractC48762Dc.A01("BM");
        A04 = bArrA01;
        A0E = bArrA01.length;
        A0A = new byte[]{0, 0, 1, 0};
        A09 = AbstractC48762Dc.A01("ftyp");
        A0D = new byte[][]{AbstractC48762Dc.A01("heic"), AbstractC48762Dc.A01("heix"), AbstractC48762Dc.A01("hevc"), AbstractC48762Dc.A01("hevx"), AbstractC48762Dc.A01("mif1"), AbstractC48762Dc.A01("msf1")};
        A05 = new byte[]{73, 73, 42, 0};
        A06 = new byte[]{77, 77, 0, 42};
        A03 = new byte[]{3, 0, 8, 0};
        A01 = AbstractC48762Dc.A01("ftyp");
        A02 = AbstractC48762Dc.A01("avif");
    }

    public C2E7() {
        Integer[] numArr = {21, 20, 3, 8, 6, Integer.valueOf(A0E), 4, 12, 4, 12};
        Integer num = numArr[0];
        int i = 1;
        while (true) {
            Integer num2 = numArr[i];
            num = num.compareTo(num2) < 0 ? num2 : num;
            if (i == 9) {
                break;
            } else {
                i++;
            }
        }
        if (num == null) {
            throw AnonymousClass001.A0O();
        }
        this.A00 = num.intValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:194:0x011b, code lost:
    
        if (p000X.AbstractC48762Dc.A00(r7, 0, r0) != false) goto L195;
     */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0097  */
    @Override // p000X.C4B3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2Da AOA(byte[] bArr, int i) {
        byte[] bArr2;
        if (i < 20 || !AbstractC54362ba.A00(bArr, 0, AbstractC54362ba.A02) || !AbstractC54362ba.A00(bArr, 8, AbstractC54362ba.A01)) {
            byte[] bArr3 = A0B;
            if (i >= 3 && AbstractC48762Dc.A00(bArr, 0, bArr3)) {
                return C2E0.A07;
            }
            byte[] bArr4 = A0C;
            if (i < 8) {
                if (i >= 6) {
                }
                bArr2 = A04;
                if (i < bArr2.length && AbstractC48762Dc.A00(bArr, 0, bArr2)) {
                    return C2E0.A02;
                }
                byte[] bArr5 = A0A;
                if (i >= 4) {
                    if (AbstractC48762Dc.A00(bArr, 0, bArr5)) {
                        return C2E0.A06;
                    }
                    if (i >= 12) {
                        if (bArr.length >= 4) {
                            if (((bArr[3] & 255) | ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8)) >= 8 && AbstractC48762Dc.A00(bArr, 4, A01) && AbstractC48762Dc.A00(bArr, 8, A02)) {
                                return C2E0.A00;
                            }
                        }
                        if (bArr[3] >= 8 && AbstractC48762Dc.A00(bArr, 4, A09)) {
                            byte[][] bArr6 = A0D;
                            int i2 = 0;
                            while (!AbstractC48762Dc.A00(bArr, 8, bArr6[i2])) {
                                i2++;
                                if (i2 < 6) {
                                }
                            }
                            return C2E0.A05;
                        }
                    }
                    byte[] bArr7 = A03;
                    C24750yX.A0G(bArr7, 1);
                    if (AbstractC48762Dc.A00(bArr, 0, bArr7)) {
                        return C2E0.A01;
                    }
                    byte[] bArr8 = A05;
                    C24750yX.A0G(bArr8, 1);
                    if (!AbstractC48762Dc.A00(bArr, 0, bArr8)) {
                        byte[] bArr9 = A06;
                        C24750yX.A0G(bArr9, 1);
                    }
                    return C2E0.A03;
                }
            } else if (AbstractC48762Dc.A00(bArr, 0, bArr4)) {
                return C2E0.A08;
            }
            if (AbstractC48762Dc.A00(bArr, 0, A07) || AbstractC48762Dc.A00(bArr, 0, A08)) {
                return C2E0.A04;
            }
            bArr2 = A04;
            if (i < bArr2.length) {
            }
            byte[] bArr52 = A0A;
            if (i >= 4) {
            }
        } else {
            if (AbstractC54362ba.A00(bArr, 12, AbstractC54362ba.A05)) {
                return C2E0.A0D;
            }
            if (AbstractC54362ba.A00(bArr, 12, AbstractC54362ba.A03)) {
                return C2E0.A0C;
            }
            if (i >= 21 && AbstractC54362ba.A00(bArr, 12, AbstractC54362ba.A04)) {
                byte b = bArr[20];
                return (b & 2) == 2 ? C2E0.A09 : (b & 16) == 16 ? C2E0.A0B : C2E0.A0A;
            }
        }
        return C2Da.A02;
    }

    @Override // p000X.C4B3
    public int ArJ() {
        return this.A00;
    }
}
