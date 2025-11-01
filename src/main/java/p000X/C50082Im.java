package p000X;

/* renamed from: X.2Im, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C50082Im extends AbstractC88624Ba {
    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a A[EDGE_INSN: B:27:0x004a->B:23:0x004a BREAK  A[LOOP:0: B:3:0x0005->B:30:0x0005], SYNTHETIC] */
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
            if (i - i5 < 22) {
                while (i5 < i) {
                    if (iCodePointAt != iArr[i5]) {
                        i5 += 2;
                    } else {
                        i4 = iArr[i5 + 1];
                        if (i4 >= 0) {
                        }
                    }
                }
                break loop0;
            }
            int i7 = i5;
            int i8 = i - 1;
            while (i7 <= i8) {
                i5 = ((i7 + i8) >>> 2) << 1;
                int i9 = iArr[i5];
                if (i9 >= iCodePointAt) {
                    if (i9 <= iCodePointAt) {
                        i4 = iArr[i5 + 1];
                        if (i4 >= 0) {
                            break;
                        }
                        i2 += Character.charCount(iCodePointAt);
                        i5 = i4 >>> 16;
                        i = i4 & 65535;
                        if (iArr[i5] == 0 && i2 <= i3) {
                            i6 = i2;
                        }
                    } else {
                        i8 = i5 - 2;
                    }
                } else {
                    i7 = i5 + 2;
                }
            }
            break loop0;
        }
        return i6;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b A[EDGE_INSN: B:28:0x004b->B:24:0x004b BREAK  A[LOOP:0: B:3:0x0008->B:32:0x0008], SYNTHETIC] */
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
            if (i4 - i3 < 22) {
                while (i3 < i4) {
                    if (i8 != iArr[i3]) {
                        i3 += 2;
                    } else {
                        i2 = iArr[i3 + 1];
                        if (i2 >= 0) {
                        }
                    }
                }
                break loop0;
            }
            int i9 = i3;
            int i10 = i4 - 1;
            while (i9 <= i10) {
                i3 = ((i9 + i10) >>> 2) << 1;
                int i11 = iArr[i3];
                if (i11 >= i8) {
                    if (i11 <= i8) {
                        i2 = iArr[i3 + 1];
                        if (i2 >= 0) {
                            break;
                        }
                        i3 = i2 >>> 16;
                        i4 = i2 & 65535;
                        if (iArr[i3] != 0 || i7 > i) {
                            i5 = i7;
                        } else {
                            i5 = i7;
                            i6 = i7;
                        }
                    } else {
                        i10 = i3 - 2;
                    }
                } else {
                    i9 = i3 + 2;
                }
            }
            break loop0;
        }
        return i6;
    }
}
