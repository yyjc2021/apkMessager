package p000X;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1lZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C38521lZ {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public boolean A07;
    public int[] A08;
    public String[] A09;
    public final int A0A;
    public final C38521lZ A0B;
    public final C39471nj A0C;
    public final AtomicReference A0D;
    public final boolean A0E;

    public C38521lZ(C38531la c38531la) {
        this.A0B = null;
        this.A0A = 0;
        this.A0C = null;
        this.A0E = true;
        this.A0D = null;
        this.A00 = -1;
        int[] iArr = c38531la.A05;
        this.A08 = iArr;
        this.A09 = c38531la.A06;
        this.A01 = c38531la.A02;
        int length = iArr.length;
        this.A03 = length;
        this.A06 = length;
        this.A05 = 1;
        this.A04 = length;
        this.A02 = length;
        this.A07 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A00(C38521lZ c38521lZ, int i) throws C79403mW {
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5 = c38521lZ.A01;
        int i6 = (i & (i5 - 1)) << 2;
        int[] iArr2 = c38521lZ.A08;
        if (iArr2[i6 + 3] != 0) {
            int i7 = c38521lZ.A00;
            if (i7 > (i5 >> 1)) {
                int i8 = c38521lZ.A04;
                int i9 = i5 << 3;
                if (((i8 - (i9 - i5)) >> 2) > ((i7 + 1) >> 7) || i7 > C18N.A02(i5 * 3435973837L)) {
                    c38521lZ.A07 = false;
                    String[] strArr = c38521lZ.A09;
                    i3 = i5 + i5;
                    if (i3 <= 65536) {
                        c38521lZ.A00 = 0;
                        c38521lZ.A04 = i9 - i5;
                        c38521lZ.A02 = i9;
                        Arrays.fill(iArr2, 0);
                        Arrays.fill(c38521lZ.A09, (Object) null);
                    } else {
                        c38521lZ.A08 = new int[iArr2.length + (i5 << 3)];
                        c38521lZ.A01 = i3;
                        int i10 = i3 << 2;
                        c38521lZ.A03 = i10;
                        c38521lZ.A06 = i10 + (i10 >> 1);
                        int i11 = i3 >> 2;
                        if (i11 < 64) {
                            i4 = 4;
                        } else if (i11 <= 256) {
                            i4 = 5;
                        } else {
                            i4 = 7;
                            if (i11 <= 1024) {
                                i4 = 6;
                            }
                        }
                        c38521lZ.A05 = i4;
                        c38521lZ.A09 = new String[strArr.length << 1];
                        c38521lZ.A00 = 0;
                        int i12 = i3 << 3;
                        c38521lZ.A04 = i12 - i3;
                        c38521lZ.A02 = i12;
                        int[] iArr3 = new int[16];
                        int i13 = 0;
                        for (int i14 = 0; i14 < i8; i14 += 4) {
                            int i15 = iArr2[i14 + 3];
                            if (i15 != 0) {
                                i13++;
                                String str = strArr[i14 >> 2];
                                if (i15 == 1) {
                                    iArr3[0] = iArr2[i14];
                                    c38521lZ.A08(str, iArr3, 1);
                                } else if (i15 == 2) {
                                    iArr3[0] = iArr2[i14];
                                    iArr3[1] = iArr2[i14 + 1];
                                    c38521lZ.A08(str, iArr3, 2);
                                } else if (i15 != 3) {
                                    if (i15 > iArr3.length) {
                                        iArr3 = new int[i15];
                                    }
                                    System.arraycopy(iArr2, iArr2[i14 + 1], iArr3, 0, i15);
                                    c38521lZ.A08(str, iArr3, i15);
                                } else {
                                    iArr3[0] = iArr2[i14];
                                    iArr3[1] = iArr2[i14 + 1];
                                    iArr3[2] = iArr2[i14 + 2];
                                    c38521lZ.A08(str, iArr3, 3);
                                }
                            }
                        }
                        if (i13 != i7) {
                            throw AnonymousClass001.A0P(AbstractC10760Rg.A0C(i7, i13, "Internal error: Failed rehash(), old count=", ", copyCount="));
                        }
                    }
                    i2 = (i & (c38521lZ.A01 - 1)) << 2;
                    iArr = c38521lZ.A08;
                    if (iArr[i2 + 3] != 0) {
                        int i16 = c38521lZ.A03 + ((i2 >> 3) << 2);
                        if (iArr[i16 + 3] != 0) {
                            int i17 = c38521lZ.A06;
                            int i18 = c38521lZ.A05;
                            i16 = i17 + ((i2 >> (i18 + 2)) << i18);
                            int i19 = (1 << i18) + i16;
                            while (i16 < i19) {
                                if (iArr[i16 + 3] != 0) {
                                    i16 += 4;
                                }
                            }
                            int i20 = c38521lZ.A04;
                            c38521lZ.A04 = i20 + 4;
                            return i20;
                        }
                        return i16;
                    }
                } else {
                    i2 = c38521lZ.A03 + ((i6 >> 3) << 2);
                    if (iArr2[i2 + 3] != 0) {
                        int i21 = c38521lZ.A06;
                        int i22 = c38521lZ.A05;
                        i2 = i21 + ((i6 >> (i22 + 2)) << i22);
                        int i23 = (1 << i22) + i2;
                        while (i2 < i23) {
                            if (iArr2[i2 + 3] == 0) {
                                break;
                            }
                            i2 += 4;
                        }
                        i6 = c38521lZ.A04;
                        i8 = i6 + 4;
                        c38521lZ.A04 = i8;
                        i9 = i5 << 3;
                        if (i8 >= i9) {
                            if (c38521lZ.A0E && i5 > 1024) {
                                throw new C79403mW(AbstractC10760Rg.A10("Spill-over slots in symbol table with ", " entries, hash area of ", " slots is now full (all ", " slots -- suspect a DoS attack based on hash collisions. You can disable the check via `JsonFactory.Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW`", i7, i5, i5 >> 3));
                            }
                            c38521lZ.A07 = false;
                            String[] strArr2 = c38521lZ.A09;
                            i3 = i5 + i5;
                            if (i3 <= 65536) {
                            }
                            i2 = (i & (c38521lZ.A01 - 1)) << 2;
                            iArr = c38521lZ.A08;
                            if (iArr[i2 + 3] != 0) {
                            }
                        }
                    }
                }
            }
            return i2;
        }
        return i6;
    }

    private int A01(int[] iArr, int i) {
        if (i < 4) {
            throw AnonymousClass001.A0L("qlen is too short, needs to be at least 4");
        }
        int i2 = iArr[0] ^ this.A0A;
        int i3 = i2 + (i2 >>> 9) + iArr[1];
        int i4 = ((i3 + (i3 >>> 15)) * 33) ^ iArr[2];
        int i5 = i4 + (i4 >>> 4);
        int i6 = 3;
        do {
            int i7 = iArr[i6];
            i5 += i7 ^ (i7 >> 21);
            i6++;
        } while (i6 < i);
        int i8 = i5 * 65599;
        int i9 = i8 + (i8 >>> 19);
        return (i9 << 5) ^ i9;
    }

    public static void A02(C38521lZ c38521lZ) {
        if (c38521lZ.A07) {
            if (c38521lZ.A0B == null) {
                if (c38521lZ.A00 != 0) {
                    throw AnonymousClass001.A0P("Internal error: Cannot add names to Placeholder symbol table");
                }
                throw AnonymousClass001.A0P("Internal error: Cannot add names to Root symbol table");
            }
            int[] iArr = c38521lZ.A08;
            c38521lZ.A08 = Arrays.copyOf(iArr, iArr.length);
            String[] strArr = c38521lZ.A09;
            c38521lZ.A09 = (String[]) Arrays.copyOf(strArr, strArr.length);
            c38521lZ.A07 = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03(int[] iArr, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int[] iArr2 = this.A08;
        switch (i) {
            case 4:
                i3 = 0;
                int i8 = i3 + 1;
                i7 = iArr[i3];
                int i9 = i2 + 1;
                if (i7 == iArr2[i2]) {
                    int i10 = i8 + 1;
                    int i11 = iArr[i8];
                    int i12 = i9 + 1;
                    if (i11 == iArr2[i9]) {
                        return iArr[i10] == iArr2[i12] && iArr[i10 + 1] == iArr2[i12 + 1];
                    }
                }
                return false;
            case 5:
                i4 = 0;
                i3 = i4 + 1;
                int i13 = i2 + 1;
                if (iArr[i4] == iArr2[i2]) {
                    i2 = i13;
                    int i82 = i3 + 1;
                    i7 = iArr[i3];
                    int i92 = i2 + 1;
                    if (i7 == iArr2[i2]) {
                    }
                }
                return false;
            case 6:
                i5 = 0;
                i4 = i5 + 1;
                int i14 = i2 + 1;
                if (iArr[i5] == iArr2[i2]) {
                    i2 = i14;
                    i3 = i4 + 1;
                    int i132 = i2 + 1;
                    if (iArr[i4] == iArr2[i2]) {
                    }
                }
                return false;
            case 7:
                i6 = 0;
                i5 = i6 + 1;
                int i15 = i2 + 1;
                if (iArr[i6] == iArr2[i2]) {
                    i2 = i15;
                    i4 = i5 + 1;
                    int i142 = i2 + 1;
                    if (iArr[i5] == iArr2[i2]) {
                    }
                }
                return false;
            case 8:
                i6 = 1;
                int i16 = i2 + 1;
                if (iArr[0] == iArr2[i2]) {
                    i2 = i16;
                    i5 = i6 + 1;
                    int i152 = i2 + 1;
                    if (iArr[i6] == iArr2[i2]) {
                    }
                }
                return false;
            default:
                int i17 = 0;
                while (true) {
                    int i18 = i17 + 1;
                    int i19 = i2 + 1;
                    if (iArr[i17] != iArr2[i2]) {
                        break;
                    } else if (i18 < i) {
                        i17 = i18;
                        i2 = i19;
                    }
                }
        }
    }

    public C38521lZ A04(int i) {
        if (!EnumC38451lS.CANONICALIZE_FIELD_NAMES.AQn(i)) {
            return new C38521lZ((C38531la) this.A0D.get());
        }
        return new C38521lZ((C38531la) this.A0D.get(), this, this.A0A, EnumC38451lS.INTERN_FIELD_NAMES.AQn(i), EnumC38451lS.FAIL_ON_SYMBOL_HASH_OVERFLOW.AQn(i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0064, code lost:
    
        return r8.A09[r1 >> 2];
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A05(int i) {
        String[] strArr;
        int i2;
        int i3 = i ^ this.A0A;
        int i4 = i3 + (i3 >>> 16);
        int i5 = i4 ^ (i4 << 3);
        int i6 = this.A01;
        int i7 = ((i5 + (i5 >>> 12)) & (i6 - 1)) << 2;
        int[] iArr = this.A08;
        int i8 = iArr[i7 + 3];
        if (i8 == 1) {
            if (iArr[i7] == i) {
                strArr = this.A09;
                i2 = i7 >> 2;
            }
            return strArr[i2];
        }
        if (i8 == 0) {
            return null;
        }
        int i9 = this.A03 + ((i7 >> 3) << 2);
        int i10 = iArr[i9 + 3];
        if (i10 == 1) {
            if (iArr[i9] == i) {
                strArr = this.A09;
                i2 = i9 >> 2;
                return strArr[i2];
            }
        } else if (i10 == 0) {
            return null;
        }
        int i11 = this.A06;
        int i12 = this.A05;
        int i13 = i11 + ((i7 >> (i12 + 2)) << i12);
        int i14 = (1 << i12) + i13;
        while (true) {
            if (i13 >= i14) {
                i13 = (i6 << 3) - i6;
                while (i13 < this.A04) {
                    if (i != iArr[i13] || 1 != iArr[i13 + 3]) {
                        i13 += 4;
                    }
                }
                return null;
            }
            int i15 = iArr[i13 + 3];
            if (i == iArr[i13] && 1 == i15) {
                break;
            }
            if (i15 == 0) {
                return null;
            }
            i13 += 4;
        }
    }

    public String A06(int i, int i2) {
        String[] strArr;
        int i3;
        int i4 = i + (i >>> 15);
        int i5 = ((i4 ^ (i4 >>> 9)) + (i2 * 33)) ^ this.A0A;
        int i6 = i5 + (i5 >>> 16);
        int i7 = i6 ^ (i6 >>> 4);
        int i8 = this.A01;
        int i9 = ((i7 + (i7 << 3)) & (i8 - 1)) << 2;
        int[] iArr = this.A08;
        int i10 = iArr[i9 + 3];
        if (i10 == 2) {
            if (i == iArr[i9] && i2 == iArr[i9 + 1]) {
                strArr = this.A09;
                i3 = i9 >> 2;
            }
            return strArr[i3];
        }
        if (i10 == 0) {
            return null;
        }
        int i11 = this.A03 + ((i9 >> 3) << 2);
        int i12 = iArr[i11 + 3];
        if (i12 == 2) {
            if (i == iArr[i11] && i2 == iArr[i11 + 1]) {
                strArr = this.A09;
                i3 = i11 >> 2;
                return strArr[i3];
            }
        } else if (i12 == 0) {
            return null;
        }
        int i13 = this.A06;
        int i14 = this.A05;
        int i15 = i13 + ((i9 >> (i14 + 2)) << i14);
        int i16 = (1 << i14) + i15;
        while (true) {
            if (i15 >= i16) {
                i15 = (i8 << 3) - i8;
                while (i15 < this.A04) {
                    if (i != iArr[i15] || i2 != iArr[i15 + 1] || 2 != iArr[i15 + 3]) {
                        i15 += 4;
                    }
                }
                return null;
            }
            int i17 = iArr[i15 + 3];
            if (i == iArr[i15] && i2 == iArr[i15 + 1] && 2 == i17) {
                break;
            }
            if (i17 == 0) {
                return null;
            }
            i15 += 4;
        }
        return this.A09[i15 >> 2];
    }

    public String A07(int i, int i2, int i3) {
        String[] strArr;
        int i4;
        int i5 = i ^ this.A0A;
        int i6 = (((i5 + (i5 >>> 9)) * 31) + i2) * 33;
        int i7 = (i6 + (i6 >>> 15)) ^ i3;
        int i8 = i7 + (i7 >>> 4);
        int i9 = i8 + (i8 >>> 15);
        int i10 = this.A01;
        int i11 = ((i9 ^ (i9 << 9)) & (i10 - 1)) << 2;
        int[] iArr = this.A08;
        int i12 = iArr[i11 + 3];
        if (i12 == 3) {
            if (i == iArr[i11] && iArr[i11 + 1] == i2 && iArr[i11 + 2] == i3) {
                strArr = this.A09;
                i4 = i11 >> 2;
            }
            return strArr[i4];
        }
        if (i12 == 0) {
            return null;
        }
        int i13 = this.A03 + ((i11 >> 3) << 2);
        int i14 = iArr[i13 + 3];
        if (i14 == 3) {
            if (i == iArr[i13] && iArr[i13 + 1] == i2 && iArr[i13 + 2] == i3) {
                strArr = this.A09;
                i4 = i13 >> 2;
                return strArr[i4];
            }
        } else if (i14 == 0) {
            return null;
        }
        int i15 = this.A06;
        int i16 = this.A05;
        int i17 = i15 + ((i11 >> (i16 + 2)) << i16);
        int i18 = (1 << i16) + i17;
        while (true) {
            if (i17 >= i18) {
                i17 = (i10 << 3) - i10;
                while (i17 < this.A04) {
                    if (i != iArr[i17] || i2 != iArr[i17 + 1] || i3 != iArr[i17 + 2] || 3 != iArr[i17 + 3]) {
                        i17 += 4;
                    }
                }
                return null;
            }
            int i19 = iArr[i17 + 3];
            if (i == iArr[i17] && i2 == iArr[i17 + 1] && i3 == iArr[i17 + 2] && 3 == i19) {
                break;
            }
            if (i19 == 0) {
                return null;
            }
            i17 += 4;
        }
        return this.A09[i17 >> 2];
    }

    public String A08(String str, int[] iArr, int i) {
        int iA00;
        A02(this);
        C39471nj c39471nj = this.A0C;
        if (c39471nj != null) {
            str = c39471nj.A00(str);
        }
        if (i == 1) {
            int i2 = iArr[0] ^ this.A0A;
            int i3 = i2 + (i2 >>> 16);
            int i4 = i3 ^ (i3 << 3);
            iA00 = A00(this, i4 + (i4 >>> 12));
            int[] iArr2 = this.A08;
            iArr2[iA00] = iArr[0];
            iArr2[iA00 + 3] = 1;
        } else if (i == 2) {
            int i5 = iArr[0];
            int i6 = i5 + (i5 >>> 15);
            int i7 = ((i6 ^ (i6 >>> 9)) + (iArr[1] * 33)) ^ this.A0A;
            int i8 = i7 + (i7 >>> 16);
            int i9 = i8 ^ (i8 >>> 4);
            iA00 = A00(this, i9 + (i9 << 3));
            int[] iArr3 = this.A08;
            iArr3[iA00] = iArr[0];
            iArr3[iA00 + 1] = iArr[1];
            iArr3[iA00 + 3] = 2;
        } else if (i != 3) {
            int iA01 = A01(iArr, i);
            iA00 = A00(this, iA01);
            int[] iArrCopyOf = this.A08;
            iArrCopyOf[iA00] = iA01;
            int i10 = this.A02;
            int i11 = i10 + i;
            int length = iArrCopyOf.length;
            if (i11 > length) {
                iArrCopyOf = Arrays.copyOf(iArrCopyOf, length + Math.max(i11 - length, Math.min(4096, this.A01)));
                this.A08 = iArrCopyOf;
            }
            System.arraycopy(iArr, 0, iArrCopyOf, i10, i);
            this.A02 += i;
            int[] iArr4 = this.A08;
            iArr4[iA00 + 1] = i10;
            iArr4[iA00 + 3] = i;
        } else {
            int i12 = iArr[0];
            int i13 = iArr[1];
            int i14 = iArr[2];
            int i15 = i12 ^ this.A0A;
            int i16 = (((i15 + (i15 >>> 9)) * 31) + i13) * 33;
            int i17 = (i16 + (i16 >>> 15)) ^ i14;
            int i18 = i17 + (i17 >>> 4);
            int i19 = i18 + (i18 >>> 15);
            iA00 = A00(this, i19 ^ (i19 << 9));
            int[] iArr5 = this.A08;
            iArr5[iA00] = iArr[0];
            iArr5[iA00 + 1] = iArr[1];
            iArr5[iA00 + 2] = iArr[2];
            iArr5[iA00 + 3] = 3;
        }
        this.A09[iA00 >> 2] = str;
        this.A00++;
        return str;
    }

    public String A09(int[] iArr, int i) {
        String[] strArr;
        int i2;
        if (i < 4) {
            return i != 1 ? i != 2 ? i != 3 ? "" : A07(iArr[0], iArr[1], iArr[2]) : A06(iArr[0], iArr[1]) : A05(iArr[0]);
        }
        int iA01 = A01(iArr, i);
        int i3 = this.A01;
        int i4 = ((i3 - 1) & iA01) << 2;
        int[] iArr2 = this.A08;
        int i5 = iArr2[i4 + 3];
        if (iA01 == iArr2[i4] && i5 == i) {
            if (A03(iArr, i, iArr2[i4 + 1])) {
                return this.A09[i4 >> 2];
            }
        } else if (i5 == 0) {
            return null;
        }
        int i6 = this.A03 + ((i4 >> 3) << 2);
        int i7 = iArr2[i6 + 3];
        if (iA01 == iArr2[i6] && i7 == i && A03(iArr, i, iArr2[i6 + 1])) {
            strArr = this.A09;
            i2 = i6 >> 2;
        } else {
            int i8 = this.A06;
            int i9 = this.A05;
            int i10 = i8 + ((i4 >> (i9 + 2)) << i9);
            int i11 = (1 << i9) + i10;
            while (true) {
                if (i10 >= i11) {
                    i10 = (i3 << 3) - i3;
                    while (i10 < this.A04) {
                        if (iA01 != iArr2[i10] || i != iArr2[i10 + 3] || !A03(iArr, i, iArr2[i10 + 1])) {
                            i10 += 4;
                        }
                    }
                    return null;
                }
                int i12 = iArr2[i10 + 3];
                if (iA01 == iArr2[i10] && i == i12) {
                    if (A03(iArr, i, iArr2[i10 + 1])) {
                        break;
                    }
                } else if (i12 == 0) {
                    return null;
                }
                i10 += 4;
            }
            strArr = this.A09;
            i2 = i10 >> 2;
        }
        return strArr[i2];
    }

    public void A0A() {
        C38521lZ c38521lZ = this.A0B;
        if (c38521lZ == null || !(!this.A07)) {
            return;
        }
        C38531la c38531la = new C38531la(this);
        int i = c38531la.A00;
        AtomicReference atomicReference = c38521lZ.A0D;
        C38531la c38531la2 = (C38531la) atomicReference.get();
        if (i != c38531la2.A00) {
            if (i > 6000) {
                c38531la = new C38531la(new int[512], new String[128]);
            }
            C1GT.A00(atomicReference, c38531la2, c38531la);
        }
        this.A07 = true;
    }

    public String toString() {
        int i = this.A03;
        int i2 = 0;
        for (int i3 = 3; i3 < i; i3 += 4) {
            if (this.A08[i3] != 0) {
                i2++;
            }
        }
        int i4 = this.A06;
        int i5 = 0;
        for (int i6 = i + 3; i6 < i4; i6 += 4) {
            if (this.A08[i6] != 0) {
                i5++;
            }
        }
        int i7 = i4 + 3;
        int i8 = this.A01;
        int i9 = i8 + i7;
        int i10 = 0;
        while (i7 < i9) {
            if (this.A08[i7] != 0) {
                i10++;
            }
            i7 += 4;
        }
        int i11 = (this.A04 - ((i8 << 3) - i8)) >> 2;
        int i12 = i8 << 3;
        int i13 = 0;
        for (int i14 = 3; i14 < i12; i14 += 4) {
            if (this.A08[i14] != 0) {
                i13++;
            }
        }
        return String.format("[%s: size=%d, hashSize=%d, %d/%d/%d/%d pri/sec/ter/spill (=%s), total:%d]", AnonymousClass001.A0Y(this), Integer.valueOf(this.A00), Integer.valueOf(i8), Integer.valueOf(i2), Integer.valueOf(i5), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i2 + i5 + i10 + i11), Integer.valueOf(i13));
    }

    public C38521lZ(int i) {
        this.A0B = null;
        this.A00 = 0;
        this.A07 = true;
        this.A0A = i;
        this.A0C = null;
        this.A0E = true;
        this.A0D = new AtomicReference(new C38531la(new int[512], new String[128]));
    }

    public C38521lZ(C38531la c38531la, C38521lZ c38521lZ, int i, boolean z, boolean z2) {
        C39471nj c39471nj;
        this.A0B = c38521lZ;
        this.A0A = i;
        if (z) {
            c39471nj = C39471nj.A00;
        } else {
            c39471nj = null;
        }
        this.A0C = c39471nj;
        this.A0E = z2;
        this.A0D = null;
        this.A00 = c38531la.A00;
        int i2 = c38531la.A02;
        this.A01 = i2;
        int i3 = i2 << 2;
        this.A03 = i3;
        this.A06 = i3 + (i3 >> 1);
        this.A05 = c38531la.A04;
        this.A08 = c38531la.A05;
        this.A09 = c38531la.A06;
        this.A04 = c38531la.A03;
        this.A02 = c38531la.A01;
        this.A07 = true;
    }
}
