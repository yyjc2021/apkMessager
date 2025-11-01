package p000X;

/* renamed from: X.2c0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C54592c0 extends AbstractC88624Ba {
    /* JADX WARN: Removed duplicated region for block: B:28:0x0052 A[RETURN] */
    @Override // p000X.AbstractC88624Ba
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A01(CharSequence charSequence, int[] iArr, int i, int i2, int i3) {
        int i4;
        int i5 = 0;
        C24750yX.A0G(iArr, 0);
        int i6 = -1;
        loop0: while (i2 < i3) {
            int iCodePointAt = Character.codePointAt(charSequence, i2);
            if (iCodePointAt <= 8264) {
                while (i5 < i) {
                    if (iCodePointAt > iArr[i5]) {
                        i5 += 2;
                    }
                }
                break loop0;
            }
            int i7 = i - 1;
            while (i5 <= i7) {
                int i8 = ((i5 + i7) >>> 2) << 1;
                int i9 = iArr[i8];
                if (i9 >= iCodePointAt) {
                    if (i9 <= iCodePointAt) {
                        i4 = i8 + 1;
                        break;
                    }
                    i7 = i8 - 2;
                } else {
                    i5 = i8 + 2;
                }
            }
            if (i5 >= i) {
                if (iCodePointAt != 65038) {
                    return -1;
                }
            }
            i4 = i5 + 1;
            int i10 = iArr[i4];
            if (i10 >= 0) {
                i2 += Character.charCount(iCodePointAt);
                i5 = i10 >>> 16;
                i = i10 & 65535;
                if (iArr[i5] == 0 && i2 <= i3) {
                    i6 = i2;
                }
            } else if (iCodePointAt != 65038) {
                break loop0;
            }
        }
        return i6;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0053 A[RETURN] */
    @Override // p000X.AbstractC88624Ba
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A02(int[] iArr, int[] iArr2, int i) {
        int i2;
        int i3 = 0;
        int i4 = 1116;
        int i5 = 0;
        C24750yX.A0G(iArr, 0);
        int i6 = -1;
        loop0: while (i5 < i) {
            int i7 = i5 + 1;
            int i8 = iArr2[i5];
            if (i8 <= 8264) {
                while (i3 < i4) {
                    if (i8 > iArr[i3]) {
                        i3 += 2;
                    }
                }
                break loop0;
            }
            int i9 = i4 - 1;
            while (i3 <= i9) {
                int i10 = ((i3 + i9) >>> 2) << 1;
                int i11 = iArr[i10];
                if (i11 >= i8) {
                    if (i11 <= i8) {
                        i2 = i10 + 1;
                        break;
                    }
                    i9 = i10 - 2;
                } else {
                    i3 = i10 + 2;
                }
            }
            if (i3 >= i4) {
                if (i8 != 65038) {
                    return -1;
                }
            }
            i2 = i3 + 1;
            int i12 = iArr[i2];
            if (i12 >= 0) {
                i3 = i12 >>> 16;
                i4 = i12 & 65535;
                if (iArr[i3] != 0 || i7 > i) {
                    i5 = i7;
                } else {
                    i5 = i7;
                    i6 = i7;
                }
            } else if (i8 != 65038) {
                break loop0;
            }
        }
        return i6;
    }
}
