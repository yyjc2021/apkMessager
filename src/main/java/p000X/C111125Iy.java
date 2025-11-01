package p000X;

/* renamed from: X.5Iy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C111125Iy {
    public boolean A00 = true;
    public final UBV A01;

    public C111125Iy(UBV ubv) {
        this.A01 = ubv;
    }

    public void A00() {
        if (!(this instanceof C5J1)) {
            this.A00 = false;
            return;
        }
        C5J1 c5j1 = (C5J1) this;
        ((C111125Iy) c5j1).A00 = false;
        c5j1.A03("\n");
        int i = c5j1.A00;
        for (int i2 = 0; i2 < i; i2++) {
            c5j1.A03(c5j1.A01.A00.A02);
        }
    }

    public final void A01(char c) {
        C111095Iv c111095Iv = (C111095Iv) this.A01;
        int i = c111095Iv.A00;
        if (c111095Iv.A01.length <= i + 1) {
            C111095Iv.A00(c111095Iv, i, 1);
        }
        char[] cArr = c111095Iv.A01;
        int i2 = c111095Iv.A00;
        c111095Iv.A00 = i2 + 1;
        cArr[i2] = c;
    }

    public void A02(String str) {
        int i;
        byte b;
        C24750yX.A0G(str, 0);
        C111095Iv c111095Iv = (C111095Iv) this.A01;
        int length = str.length();
        int i2 = length + 2;
        int i3 = c111095Iv.A00;
        if (c111095Iv.A01.length <= i2 + i3) {
            C111095Iv.A00(c111095Iv, i3, i2);
        }
        char[] cArr = c111095Iv.A01;
        int i4 = c111095Iv.A00;
        int i5 = i4 + 1;
        cArr[i4] = '\"';
        str.getChars(0, length, cArr, i5);
        int i6 = i5 + length;
        int i7 = i5;
        while (true) {
            if (i7 >= i6) {
                i = i6 + 1;
                cArr[i6] = '\"';
                break;
            }
            char c = cArr[i7];
            byte[] bArr = C5J2.A00;
            if (c >= ']' || bArr[c] == 0) {
                i7++;
            } else {
                for (int i8 = i7 - i5; i8 < length; i8++) {
                    C111095Iv.A00(c111095Iv, i7, 2);
                    char cCharAt = str.charAt(i8);
                    if (cCharAt >= ']' || (b = bArr[cCharAt]) == 0) {
                        c111095Iv.A01[i7] = cCharAt;
                        i7++;
                    } else {
                        if (b == 1) {
                            String str2 = C5J2.A01[cCharAt];
                            C24750yX.A0F(str2);
                            int length2 = str2.length();
                            C111095Iv.A00(c111095Iv, i7, length2);
                            str2.getChars(0, length2, c111095Iv.A01, i7);
                            i7 += length2;
                        } else {
                            char[] cArr2 = c111095Iv.A01;
                            cArr2[i7] = '\\';
                            cArr2[i7 + 1] = (char) b;
                            i7 += 2;
                        }
                        c111095Iv.A00 = i7;
                    }
                }
                C111095Iv.A00(c111095Iv, i7, 1);
                i = i7 + 1;
                c111095Iv.A01[i7] = '\"';
            }
        }
        c111095Iv.A00 = i;
    }

    public final void A03(String str) {
        C24750yX.A0G(str, 0);
        this.A01.DM6(str);
    }
}
