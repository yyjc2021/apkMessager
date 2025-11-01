package p000X;

import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class SHE extends AbstractC56263RzF implements U86 {
    public static int A00(ByteBuffer byteBuffer, int i, int i2) {
        int iA02 = TW3.A02(byteBuffer, i, i2);
        if (iA02 != 0) {
            return byteBuffer.getInt(iA02);
        }
        return -1;
    }

    public static boolean A01(int i, int i2, ByteBuffer byteBuffer) {
        int iA02 = TW3.A02(byteBuffer, i, i2);
        return iA02 != 0 && byteBuffer.get(iA02) == 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.U86
    public void AMd(int i, ByteBuffer byteBuffer) {
        String[] strArr;
        int iA02 = TW3.A02(byteBuffer, i, 0);
        this.A0M = iA02 != 0 ? byteBuffer.getInt(iA02) : 0;
        TW3.A06(byteBuffer, i, 1);
        int iA022 = TW3.A02(byteBuffer, i, 2);
        if (iA022 == 0) {
            strArr = null;
        } else {
            int i2 = byteBuffer.getInt(byteBuffer.getInt(iA022) + iA022);
            int i3 = iA022 + byteBuffer.getInt(iA022) + 4;
            strArr = new String[i2];
            for (int i4 = 0; i4 < i2; i4++) {
                int i5 = (i4 * 4) + i3;
                int i6 = byteBuffer.getInt(i5);
                if (i6 != 0) {
                    strArr[i4] = TW3.A05(byteBuffer, i5 + i6);
                }
            }
        }
        this.A0z = strArr;
        this.A0W = (AbstractC56263RzF) TW3.A03(SHE.class, byteBuffer, i, 3);
        this.A0x = (AbstractC56263RzF[]) TW3.A0A(SHE.class, byteBuffer, i, 4);
        this.A0N = A00(byteBuffer, i, 5);
        this.A10 = TW3.A09(byteBuffer, i, 6);
        this.A0P = A00(byteBuffer, i, 7);
        int iA023 = TW3.A02(byteBuffer, i, 8);
        if (iA023 != 0) {
            byteBuffer.get(iA023);
        }
        this.A04 = TW3.A01(byteBuffer, i, 9);
        int iA024 = TW3.A02(byteBuffer, i, 10);
        this.A0E = iA024 != 0 ? byteBuffer.getFloat(iA024) : 1.0f;
        this.A07 = TW3.A01(byteBuffer, i, 11);
        this.A0g = (C158687cO) TW3.A04(SHH.class, byteBuffer, i, 12);
        this.A0X = (C7JD) TW3.A03(SH4.class, byteBuffer, i, 13);
        this.A0I = TW3.A01(byteBuffer, i, 14);
        this.A0p = (C7JE) TW3.A03(SHJ.class, byteBuffer, i, 15);
        this.A0J = TW3.A01(byteBuffer, i, 16);
        this.A0q = (C7JE) TW3.A03(SHJ.class, byteBuffer, i, 17);
        this.A0b = (C7JD) TW3.A03(SH3.class, byteBuffer, i, 18);
        this.A08 = TW3.A01(byteBuffer, i, 19);
        this.A0k = (C7JE) TW3.A03(SHJ.class, byteBuffer, i, 20);
        this.A0h = (C158687cO) TW3.A04(SHH.class, byteBuffer, i, 21);
        this.A0c = (C7JD) TW3.A03(SH4.class, byteBuffer, i, 22);
        int iA025 = TW3.A02(byteBuffer, i, 23);
        this.A06 = iA025 != 0 ? byteBuffer.getFloat(iA025) : 1.0f;
        this.A0j = (C7JE) TW3.A03(SHJ.class, byteBuffer, i, 24);
        this.A0f = (C158697cP) TW3.A03(SHG.class, byteBuffer, i, 25);
        this.A0a = (C7JD) TW3.A03(SH3.class, byteBuffer, i, 26);
        this.A0H = TW3.A01(byteBuffer, i, 27);
        this.A0o = (C7JE) TW3.A03(SHJ.class, byteBuffer, i, 28);
        this.A0F = TW3.A01(byteBuffer, i, 29);
        this.A0m = (C7JE) TW3.A03(SHJ.class, byteBuffer, i, 30);
        this.A0G = TW3.A01(byteBuffer, i, 31);
        this.A0n = (C7JE) TW3.A03(SHJ.class, byteBuffer, i, 32);
        this.A0S = (C58929TfC) TW3.A04(SHA.class, byteBuffer, i, 33);
        this.A0Z = (C7JD) TW3.A03(SH1.class, byteBuffer, i, 34);
        this.A0V = (C7Se) TW3.A03(SHD.class, byteBuffer, i, 35);
        this.A0T = (C58929TfC) TW3.A04(SHA.class, byteBuffer, i, 36);
        this.A0d = (C7JD) TW3.A03(SH1.class, byteBuffer, i, 37);
        this.A09 = TW3.A01(byteBuffer, i, 38);
        this.A0l = (C7JE) TW3.A03(SHJ.class, byteBuffer, i, 39);
        this.A00 = TW3.A00(byteBuffer, i, 40);
        this.A01 = TW3.A00(byteBuffer, i, 41);
        int iA026 = TW3.A02(byteBuffer, i, 42);
        this.A05 = iA026 != 0 ? byteBuffer.getFloat(iA026) : -1.0f;
        this.A0i = (C7JE) TW3.A03(SHJ.class, byteBuffer, i, 43);
        this.A03 = TW3.A00(byteBuffer, i, 44);
        this.A0e = (C158697cP) TW3.A03(SHG.class, byteBuffer, i, 45);
        this.A0Y = (C7JD) TW3.A03(SH3.class, byteBuffer, i, 46);
        this.A0u = A01(i, 47, byteBuffer);
        this.A02 = TW3.A00(byteBuffer, i, 48);
        this.A0O = A00(byteBuffer, i, 49);
        this.A0L = A00(byteBuffer, i, 50);
        this.A0w = TW3.A08(byteBuffer, i, 51);
        this.A0y = (C7JE[]) TW3.A0A(SHJ.class, byteBuffer, i, 52);
        this.A0K = A00(byteBuffer, i, 53);
        this.A0s = TW3.A06(byteBuffer, i, 57);
        TW3.A06(byteBuffer, i, 58);
        this.A0C = TW3.A01(byteBuffer, i, 59);
        this.A0U = (C58929TfC) TW3.A04(SHA.class, byteBuffer, i, 60);
        this.A0A = TW3.A01(byteBuffer, i, 61);
        int iA027 = TW3.A02(byteBuffer, i, 62);
        if (iA027 != 0) {
            byteBuffer.getFloat(iA027);
        }
        this.A0D = TW3.A01(byteBuffer, i, 63);
        this.A0B = TW3.A01(byteBuffer, i, 64);
        this.A0v = A01(i, 65, byteBuffer);
        this.A0R = (C58927TfA) TW3.A04(C58927TfA.class, byteBuffer, i, 66);
        this.A0r = (Sf3) TW3.A04(SHM.class, byteBuffer, i, 67);
        this.A0t = A01(i, 68, byteBuffer);
        this.A0Q = (C58926Tf8) TW3.A03(C58926Tf8.class, byteBuffer, i, 122);
    }
}
