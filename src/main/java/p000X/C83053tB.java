package p000X;

import java.io.IOException;
import java.io.InputStream;
import java.io.Writer;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.3tB */
/* loaded from: classes3.dex */
public final class C83053tB extends C4N6 {
    public char A00;
    public int A01;
    public int A02;
    public int A03;
    public char[] A04;
    public char[] A05;
    public final Writer A06;
    public static final char[] A08 = C38511lY.A02(true);
    public static final char[] A07 = C38511lY.A02(false);

    public C83053tB(AbstractC91914Qt abstractC91914Qt, C39321nI c39321nI, Writer writer, char c, int i) {
        super(abstractC91914Qt, c39321nI, i);
        this.A06 = writer;
        char[] cArrA06 = c39321nI.A06();
        this.A04 = cArrA06;
        this.A01 = cArrA06.length;
        this.A00 = c;
        boolean zA0d = A0d(EnumC83083tE.A01._mappedFeature);
        if (c != '\"' || zA0d) {
            ((C4N6) this).A04 = C38511lY.A03(c, zA0d);
        }
    }

    public static int A00(InputStream inputStream, byte[] bArr, int i, int i2, int i3) {
        int i4;
        int i5 = 0;
        while (i < i2) {
            bArr[i5] = bArr[i];
            i5++;
            i++;
        }
        int iMin = Math.min(i3, bArr.length);
        do {
            int i6 = iMin - i5;
            if (i6 == 0 || (i4 = inputStream.read(bArr, i5, i6)) < 0) {
                break;
            }
            i5 += i4;
        } while (i5 < 3);
        return i5;
    }

    private int A01(char[] cArr, char c, int i, int i2, int i3) throws IOException {
        int i4;
        if (i3 >= 0) {
            if (i > 1 && i < i2) {
                int i5 = i - 2;
                cArr[i5] = '\\';
                cArr[i5 + 1] = (char) i3;
                return i5;
            }
            char[] cArrA09 = this.A05;
            if (cArrA09 == null) {
                cArrA09 = A09();
            }
            cArrA09[1] = (char) i3;
            this.A06.write(cArrA09, 0, 2);
            return i;
        }
        if (i3 == -2) {
            throw AnonymousClass001.A0R("getEscapeSequence");
        }
        char[] cArr2 = ((C4N6) this).A03 ? A08 : A07;
        if (i <= 5 || i >= i2) {
            char[] cArrA092 = this.A05;
            if (cArrA092 == null) {
                cArrA092 = A09();
            }
            this.A02 = this.A03;
            if (c > '\u00ff') {
                A08(cArr2, cArrA092, c);
                this.A06.write(cArrA092, 8, 6);
                return i;
            }
            cArrA092[6] = cArr2[c >> 4];
            cArrA092[7] = cArr2[c & 15];
            this.A06.write(cArrA092, 2, 6);
            return i;
        }
        int i6 = i - 6;
        int i7 = i6 + 1;
        cArr[i6] = '\\';
        int i8 = i7 + 1;
        cArr[i7] = 'u';
        if (c > '\u00ff') {
            int i9 = (c >> '\b') & 255;
            int i10 = i8 + 1;
            cArr[i8] = cArr2[i9 >> 4];
            i4 = i10 + 1;
            cArr[i10] = cArr2[i9 & 15];
            c = (char) (c & '\u00ff');
        } else {
            int i11 = i8 + 1;
            cArr[i8] = '0';
            i4 = i11 + 1;
            cArr[i11] = '0';
        }
        int i12 = i4 + 1;
        cArr[i4] = cArr2[c >> 4];
        cArr[i12] = cArr2[c & 15];
        return i12 - 5;
    }

    private void A02(int i, char c) throws IOException {
        char[] cArr;
        int i2;
        int i3;
        char c2;
        if (i >= 0) {
            int i4 = this.A03;
            if (i4 < 2) {
                char[] cArrA09 = this.A05;
                if (cArrA09 == null) {
                    cArrA09 = A09();
                }
                this.A02 = i4;
                cArrA09[1] = (char) i;
                this.A06.write(cArrA09, 0, 2);
                return;
            }
            int i5 = i4 - 2;
            this.A02 = i5;
            cArr = this.A04;
            i3 = i5 + 1;
            cArr[i5] = '\\';
            c2 = (char) i;
        } else {
            if (i == -2) {
                throw AnonymousClass001.A0R("getEscapeSequence");
            }
            char[] cArr2 = ((C4N6) this).A03 ? A08 : A07;
            int i6 = this.A03;
            if (i6 < 6) {
                char[] cArrA092 = this.A05;
                if (cArrA092 == null) {
                    cArrA092 = A09();
                }
                this.A02 = i6;
                if (c > '\u00ff') {
                    A08(cArr2, cArrA092, c);
                    this.A06.write(cArrA092, 8, 6);
                    return;
                } else {
                    cArrA092[6] = cArr2[c >> 4];
                    cArrA092[7] = cArr2[c & 15];
                    this.A06.write(cArrA092, 2, 6);
                    return;
                }
            }
            cArr = this.A04;
            int i7 = i6 - 6;
            this.A02 = i7;
            cArr[i7] = '\\';
            int i8 = i7 + 1;
            cArr[i8] = 'u';
            if (c > '\u00ff') {
                int i9 = (c >> '\b') & 255;
                int i10 = i8 + 1;
                cArr[i10] = cArr2[i9 >> 4];
                i2 = i10 + 1;
                cArr[i2] = cArr2[i9 & 15];
                c = (char) (c & '\u00ff');
            } else {
                int i11 = i8 + 1;
                cArr[i11] = '0';
                i2 = i11 + 1;
                cArr[i2] = '0';
            }
            int i12 = i2 + 1;
            cArr[i12] = cArr2[c >> 4];
            i3 = i12 + 1;
            c2 = cArr2[c & 15];
        }
        cArr[i3] = c2;
    }

    public static void A03(C83053tB c83053tB) {
        int i = c83053tB.A03;
        int i2 = c83053tB.A02;
        int i3 = i - i2;
        if (i3 > 0) {
            c83053tB.A02 = 0;
            c83053tB.A03 = 0;
            c83053tB.A06.write(c83053tB.A04, i2, i3);
        }
    }

    public static final void A04(C83053tB c83053tB) {
        if (c83053tB.A03 + 4 >= c83053tB.A01) {
            A03(c83053tB);
        }
        int i = c83053tB.A03;
        char[] cArr = c83053tB.A04;
        cArr[i] = 'n';
        int i2 = i + 1;
        cArr[i2] = 'u';
        int i3 = i2 + 1;
        cArr[i3] = 'l';
        int i4 = i3 + 1;
        cArr[i4] = 'l';
        c83053tB.A03 = i4 + 1;
    }

    public static void A05(C83053tB c83053tB, char c, int i) {
        int i2;
        if (i >= 0) {
            if (c83053tB.A03 + 2 > c83053tB.A01) {
                A03(c83053tB);
            }
            char[] cArr = c83053tB.A04;
            int i3 = c83053tB.A03;
            int i4 = i3 + 1;
            c83053tB.A03 = i4;
            cArr[i3] = '\\';
            c83053tB.A03 = i4 + 1;
            cArr[i4] = (char) i;
            return;
        }
        if (i == -2) {
            throw AnonymousClass001.A0R("getEscapeSequence");
        }
        C4MK.A0E(c83053tB, c83053tB.A03 + 5);
        int i5 = c83053tB.A03;
        char[] cArr2 = c83053tB.A04;
        char[] cArr3 = ((C4N6) c83053tB).A03 ? A08 : A07;
        int i6 = i5 + 1;
        cArr2[i5] = '\\';
        int i7 = i6 + 1;
        cArr2[i6] = 'u';
        if (c > '\u00ff') {
            int i8 = 255 & (c >> '\b');
            int i9 = i7 + 1;
            cArr2[i7] = cArr3[i8 >> 4];
            i2 = i9 + 1;
            cArr2[i9] = cArr3[i8 & 15];
            c = (char) (c & '\u00ff');
        } else {
            int i10 = i7 + 1;
            cArr2[i7] = '0';
            i2 = i10 + 1;
            cArr2[i10] = '0';
        }
        int i11 = i2 + 1;
        cArr2[i2] = cArr3[c >> 4];
        cArr2[i11] = cArr3[c & 15];
        c83053tB.A03 = i11 + 1;
    }

    public static void A06(C83053tB c83053tB, String str) {
        int i = c83053tB.A03;
        int i2 = c83053tB.A01;
        if (i >= i2) {
            A03(c83053tB);
        }
        char cA0A = C4MK.A0A(c83053tB);
        c83053tB.A18(str);
        if (c83053tB.A03 >= i2) {
            A03(c83053tB);
        }
        C4MK.A0D(c83053tB, cA0A);
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x0061 A[PHI: r20
      0x0061: PHI (r20v7 int) = (r20v4 int), (r20v8 int) binds: [B:135:0x005c, B:126:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x00d3 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A07(C83053tB c83053tB, String str) throws IOException {
        int i;
        int i2;
        char[] cArr;
        char c;
        char[] cArr2;
        char c2;
        int length = str.length();
        int i3 = c83053tB.A01;
        if (length > i3) {
            A03(c83053tB);
            int i4 = 0;
            do {
                int i5 = i3;
                if (i4 + i3 > length) {
                    i5 = length - i4;
                }
                str.getChars(i4, i4 + i5, c83053tB.A04, 0);
                int i6 = ((C4N6) c83053tB).A00;
                if (i6 != 0) {
                    int[] iArr = ((C4N6) c83053tB).A04;
                    int iMin = Math.min(iArr.length, i6 + 1);
                    int i7 = 0;
                    int iA01 = 0;
                    int i8 = 0;
                    while (i7 < i5) {
                        while (true) {
                            cArr2 = c83053tB.A04;
                            c2 = cArr2[i7];
                            if (c2 < iMin) {
                                i8 = iArr[c2];
                                if (i8 != 0) {
                                    break;
                                }
                                i7++;
                                if (i7 >= i5) {
                                    break;
                                }
                            } else if (c2 > i6) {
                                i8 = -1;
                                break;
                            }
                        }
                        int i9 = i7 - iA01;
                        if (i9 > 0) {
                            c83053tB.A06.write(cArr2, iA01, i9);
                            if (i7 >= i5) {
                                break;
                            }
                        }
                        i7++;
                        iA01 = c83053tB.A01(c83053tB.A04, c2, i7, i5, i8);
                    }
                } else {
                    int[] iArr2 = ((C4N6) c83053tB).A04;
                    int length2 = iArr2.length;
                    int i10 = 0;
                    int iA012 = 0;
                    while (i10 < i5) {
                        do {
                            cArr = c83053tB.A04;
                            c = cArr[i10];
                            if (c < length2 && iArr2[c] != 0) {
                                break;
                            } else {
                                i10++;
                            }
                        } while (i10 < i5);
                        int i11 = i10 - iA012;
                        if (i11 > 0) {
                            c83053tB.A06.write(cArr, iA012, i11);
                            if (i10 >= i5) {
                                break;
                            }
                        }
                        i10++;
                        iA012 = c83053tB.A01(c83053tB.A04, c, i10, i5, iArr2[c]);
                    }
                }
                i4 += i5;
            } while (i4 < length);
            return;
        }
        if (c83053tB.A03 + length > i3) {
            A03(c83053tB);
        }
        str.getChars(0, length, c83053tB.A04, c83053tB.A03);
        int i12 = ((C4N6) c83053tB).A00;
        int i13 = c83053tB.A03 + length;
        int[] iArr3 = ((C4N6) c83053tB).A04;
        if (i12 == 0) {
            int length3 = iArr3.length;
            while (true) {
                int i14 = c83053tB.A03;
                if (i14 < i13) {
                    do {
                        char[] cArr3 = c83053tB.A04;
                        char c3 = cArr3[i14];
                        if (c3 >= length3 || iArr3[c3] == 0) {
                            i14++;
                            c83053tB.A03 = i14;
                        } else {
                            int i15 = c83053tB.A02;
                            int i16 = i14 - i15;
                            if (i16 > 0) {
                                c83053tB.A06.write(cArr3, i15, i16);
                            }
                            char[] cArr4 = c83053tB.A04;
                            int i17 = c83053tB.A03;
                            c83053tB.A03 = i17 + 1;
                            char c4 = cArr4[i17];
                            c83053tB.A02(iArr3[c4], c4);
                        }
                    } while (i14 < i13);
                    return;
                }
                return;
            }
        }
        int iMin2 = Math.min(iArr3.length, i12 + 1);
        while (true) {
            int i18 = c83053tB.A03;
            if (i18 < i13) {
                do {
                    char[] cArr5 = c83053tB.A04;
                    char c5 = cArr5[i18];
                    if (c5 < iMin2) {
                        i = iArr3[c5];
                        if (i != 0) {
                            int i19 = c83053tB.A02;
                            i2 = i18 - i19;
                            if (i2 <= 0) {
                                c83053tB.A06.write(cArr5, i19, i2);
                            }
                            c83053tB.A03++;
                            c83053tB.A02(i, c5);
                        }
                        i18++;
                        c83053tB.A03 = i18;
                    } else {
                        if (c5 > i12) {
                            i = -1;
                            int i192 = c83053tB.A02;
                            i2 = i18 - i192;
                            if (i2 <= 0) {
                            }
                            c83053tB.A03++;
                            c83053tB.A02(i, c5);
                        }
                        i18++;
                        c83053tB.A03 = i18;
                    }
                } while (i18 < i13);
                return;
            }
            return;
        }
    }

    public static void A08(char[] cArr, char[] cArr2, int i) {
        int i2 = (i >> 8) & 255;
        int i3 = i & 255;
        cArr2[10] = cArr[i2 >> 4];
        cArr2[11] = cArr[i2 & 15];
        cArr2[12] = cArr[i3 >> 4];
        cArr2[13] = cArr[i3 & 15];
    }

    private char[] A09() {
        char[] cArr = {'\\', 0, '\\', 'u', '0', '0', 0, 0, '\\', 'u', 0, 0, 0, 0};
        this.A05 = cArr;
        return cArr;
    }

    @Override // p000X.C4N7, p000X.C4MK, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        super.close();
        try {
            if (this.A04 != null && A0d(EnumC38481lV.AUTO_CLOSE_JSON_CONTENT)) {
                while (true) {
                    int i = A0h().A02;
                    if (i != 1) {
                        if (i != 2) {
                            break;
                        } else {
                            A0j();
                        }
                    } else {
                        A0i();
                    }
                }
            }
            A03(this);
            e = null;
        } catch (IOException e) {
            e = e;
        }
        this.A02 = 0;
        this.A03 = 0;
        Writer writer = this.A06;
        if (writer != null) {
            try {
                if (((C4N7) this).A05.A0E || A0d(EnumC38481lV.AUTO_CLOSE_TARGET)) {
                    writer.close();
                } else if (A0d(EnumC38481lV.FLUSH_PASSED_TO_STREAM)) {
                    writer.flush();
                }
            } catch (IOException | RuntimeException e2) {
                if (e != null) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(e2, e);
                }
                throw e2;
            }
        }
        char[] cArr = this.A04;
        if (cArr != null) {
            this.A04 = null;
            ((C4N7) this).A05.A04(cArr);
        }
        if (e != null) {
            throw e;
        }
    }
}
