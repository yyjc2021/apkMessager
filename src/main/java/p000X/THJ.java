package p000X;

/* loaded from: classes11.dex */
public final class THJ {
    public final TNF A00;
    public final int[] A01;

    public THJ(TNF tnf, int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            throw new IllegalArgumentException();
        }
        this.A00 = tnf;
        if (length <= 1 || iArr[0] != 0) {
            this.A01 = iArr;
            return;
        }
        int i = 1;
        while (iArr[i] == 0 && (i = i + 1) < length) {
        }
        if (i == length) {
            this.A01 = new int[]{0};
            return;
        }
        int i2 = length - i;
        int[] iArr2 = new int[i2];
        this.A01 = iArr2;
        System.arraycopy(iArr, i, iArr2, 0, i2);
    }

    public int A00(int i) {
        if (i == 0) {
            return this.A01[r1.length - 1];
        }
        int[] iArr = this.A01;
        if (i == 1) {
            int i2 = 0;
            for (int i3 : iArr) {
                i2 ^= i3;
            }
            return i2;
        }
        int iA01 = iArr[0];
        int length = iArr.length;
        for (int i4 = 1; i4 < length; i4++) {
            iA01 = this.A00.A01(i, iA01) ^ iArr[i4];
        }
        return iA01;
    }

    public THJ A01(int i) {
        if (i == 0) {
            return this.A00.A03;
        }
        if (i == 1) {
            return this;
        }
        int[] iArr = this.A01;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr2[i2] = this.A00.A01(iArr[i2], i);
        }
        return new THJ(this.A00, iArr2);
    }

    public THJ A02(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        if (i2 == 0) {
            return this.A00.A03;
        }
        int[] iArr = this.A01;
        int length = iArr.length;
        int[] iArr2 = new int[i + length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr2[i3] = this.A00.A01(iArr[i3], i2);
        }
        return new THJ(this.A00, iArr2);
    }

    public THJ A03(THJ thj) {
        TNF tnf = this.A00;
        if (!tnf.equals(thj.A00)) {
            throw AnonymousClass001.A0L("GenericGFPolys do not have same GenericGF field");
        }
        int[] iArr = this.A01;
        if (iArr[0] == 0) {
            return thj;
        }
        int[] iArr2 = thj.A01;
        if (iArr2[0] == 0) {
            return this;
        }
        int[] iArr3 = iArr;
        if (iArr.length <= iArr2.length) {
            iArr3 = iArr2;
            iArr2 = iArr;
        }
        int length = iArr3.length;
        int[] iArr4 = new int[length];
        int length2 = length - iArr2.length;
        System.arraycopy(iArr3, 0, iArr4, 0, length2);
        for (int i = length2; i < length; i++) {
            iArr4[i] = iArr2[i - length2] ^ iArr3[i];
        }
        return new THJ(tnf, iArr4);
    }

    public THJ A04(THJ thj) {
        TNF tnf = this.A00;
        if (!tnf.equals(thj.A00)) {
            throw AnonymousClass001.A0L("GenericGFPolys do not have same GenericGF field");
        }
        int[] iArr = this.A01;
        if (iArr[0] != 0) {
            int[] iArr2 = thj.A01;
            if (iArr2[0] != 0) {
                int length = iArr.length;
                int length2 = iArr2.length;
                int[] iArr3 = new int[(length + length2) - 1];
                for (int i = 0; i < length; i++) {
                    int i2 = iArr[i];
                    for (int i3 = 0; i3 < length2; i3++) {
                        int i4 = i + i3;
                        iArr3[i4] = iArr3[i4] ^ tnf.A01(i2, iArr2[i3]);
                    }
                }
                return new THJ(tnf, iArr3);
            }
        }
        return tnf.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0065 A[EDGE_INSN: B:72:0x0065->B:68:0x0065 BREAK  A[LOOP:0: B:41:0x000c->B:58:0x0039], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        char c;
        int[] iArr = this.A01;
        int length = iArr.length - 1;
        StringBuilder sbA0l = AnonymousClass001.A0l(length * 8);
        for (int i = length; i >= 0; i--) {
            int i2 = iArr[length - i];
            if (i2 != 0) {
                if (i2 < 0) {
                    sbA0l.append(" - ");
                    i2 = -i2;
                } else if (sbA0l.length() > 0) {
                    sbA0l.append(" + ");
                }
                if (i == 0 || i2 != 1) {
                    TNF tnf = this.A00;
                    if (i2 == 0) {
                        throw new IllegalArgumentException();
                    }
                    int i3 = tnf.A05[i2];
                    if (i3 == 0) {
                        c = '1';
                    } else if (i3 != 1) {
                        sbA0l.append("a^");
                        sbA0l.append(i3);
                        if (i == 0) {
                            break;
                        }
                    } else {
                        c = 'a';
                    }
                    sbA0l.append(c);
                    if (i == 0) {
                    }
                }
                if (i == 1) {
                    sbA0l.append('x');
                } else {
                    sbA0l.append("x^");
                    sbA0l.append(i);
                }
            }
        }
        return sbA0l.toString();
    }
}
