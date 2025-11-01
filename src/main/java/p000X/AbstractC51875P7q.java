package p000X;

import com.facebook.common.dextricks.StringTreeSet;

/* renamed from: X.P7q */
/* loaded from: classes10.dex */
public abstract class AbstractC51875P7q extends AbstractC51876P7r {
    /* JADX WARN: Code restructure failed: missing block: B:400:0x01a3, code lost:
    
        if (r3 != '-') goto L401;
     */
    /* JADX WARN: Code restructure failed: missing block: B:468:0x027f, code lost:
    
        if (r2 != '-') goto L469;
     */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0030 A[PHI: r24
      0x0030: PHI (r24v1 boolean) = (r24v0 boolean), (r24v3 boolean) binds: [B:314:0x0028, B:316:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:537:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x0393  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long A00(CharSequence charSequence, int i) throws NumberFormatException {
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        double dA00;
        float fA00;
        char cCharAt;
        boolean z2;
        int iMin;
        boolean z3;
        int i7;
        int i8;
        boolean zA1W;
        byte b;
        char cCharAt2;
        boolean z4;
        if (((charSequence.length() - i) | i) < 0) {
            throw AnonymousClass001.A0L("offset < 0 or length > str.length");
        }
        int i9 = 0;
        while (i9 < i && charSequence.charAt(i9) <= ' ') {
            i9++;
        }
        if (i9 == i) {
            throw AbstractC50863Ofy.A0k("illegal syntax");
        }
        char cCharAt3 = charSequence.charAt(i9);
        boolean z5 = true;
        if (cCharAt3 != '-') {
            z5 = false;
            if (cCharAt3 == '+') {
                i9++;
                if (i9 >= i || (cCharAt3 = charSequence.charAt(i9)) == 0) {
                    throw AbstractC50863Ofy.A0k("illegal syntax");
                }
            }
        }
        if (cCharAt3 >= 'I') {
            if (charSequence.charAt(i9) == 'N') {
                int i10 = i9 + 2;
                if (i10 < i && charSequence.charAt(i9 + 1) == 'a' && charSequence.charAt(i10) == 'N') {
                    int i11 = i9 + 3;
                    while (i11 < i && charSequence.charAt(i11) <= ' ') {
                        i11++;
                    }
                    if (i11 == i) {
                        if (this instanceof C4R0) {
                            fA00 = Float.NaN;
                            return Float.floatToRawIntBits(fA00);
                        }
                        dA00 = Double.NaN;
                        return Double.doubleToRawLongBits(dA00);
                    }
                }
                throw AbstractC50863Ofy.A0k("illegal syntax");
            }
            int i12 = i9 + 7;
            if (i12 < i && charSequence.charAt(i9) == 'I' && charSequence.charAt(i9 + 1) == 'n' && charSequence.charAt(i9 + 2) == 'f' && charSequence.charAt(i9 + 3) == 'i' && charSequence.charAt(i9 + 4) == 'n' && charSequence.charAt(i9 + 5) == 'i' && charSequence.charAt(i9 + 6) == 't' && charSequence.charAt(i12) == 'y') {
                int i13 = i9 + 8;
                while (i13 < i && charSequence.charAt(i13) <= ' ') {
                    i13++;
                }
                if (i13 == i) {
                    boolean z6 = this instanceof C4R0;
                    if (z5) {
                        if (z6) {
                            fA00 = Float.NEGATIVE_INFINITY;
                            return Float.floatToRawIntBits(fA00);
                        }
                        dA00 = Double.NEGATIVE_INFINITY;
                        return Double.doubleToRawLongBits(dA00);
                    }
                    if (z6) {
                        fA00 = Float.POSITIVE_INFINITY;
                        return Float.floatToRawIntBits(fA00);
                    }
                    dA00 = Double.POSITIVE_INFINITY;
                    return Double.doubleToRawLongBits(dA00);
                }
            }
            throw AbstractC50863Ofy.A0k("illegal syntax");
        }
        boolean z7 = false;
        if (cCharAt3 == '0') {
            z7 = true;
            i9++;
            if (i9 < i && (charSequence.charAt(i9) | ' ') == 120) {
                int i14 = i9 + 1;
                int i15 = -1;
                int i16 = i14;
                long j = 0;
                char cCharAt4 = 0;
                boolean zA1U = false;
                while (i16 < i && (cCharAt4 = charSequence.charAt(i16)) < '\u0080') {
                    byte b2 = AbstractC53640QUk.A00[cCharAt4];
                    if (b2 < 0) {
                        if (b2 != -4) {
                            break;
                        }
                        zA1U |= C18O.A1S(i15);
                        int i17 = i16;
                        while (i17 < i - 8) {
                            int i18 = i17 + 1;
                            long jA03 = C54045Qmw.A03((charSequence.charAt(i18) << 48) | (charSequence.charAt(i18 + 1) << 32) | (charSequence.charAt(i18 + 2) << 16) | charSequence.charAt(i18 + 3), charSequence.charAt(i18 + 7) | (charSequence.charAt(i18 + 4) << 48) | (charSequence.charAt(i18 + 5) << 32) | (charSequence.charAt(i18 + 6) << 16));
                            if (jA03 < 0) {
                                break;
                            }
                            j = (j << 32) + jA03;
                            i17 += 8;
                        }
                        i15 = i16;
                        i16 = i17;
                    } else {
                        j = (j << 4) | b2;
                    }
                    i16++;
                }
                int i19 = i16 - i14;
                if (i15 < 0) {
                    i15 = i16;
                    iMin = 0;
                } else {
                    i19--;
                    iMin = Math.min((i15 - i16) + 1, 1024) * 4;
                }
                if ((cCharAt4 | ' ') == 112) {
                    z3 = true;
                    i7 = i16 + 1;
                    if (i7 < i) {
                        cCharAt2 = charSequence.charAt(i7);
                        z4 = true;
                    } else {
                        cCharAt2 = 0;
                    }
                    z4 = false;
                    if (cCharAt2 == '+') {
                        i7++;
                        cCharAt2 = i7 < i ? charSequence.charAt(i7) : (char) 0;
                    }
                    char c = (char) (cCharAt2 - '0');
                    zA1U |= C18O.A1U(c, 10);
                    i8 = 0;
                    loop5: while (true) {
                        i8 = (i8 * 10) + c;
                        do {
                            i7++;
                            if (i7 >= i) {
                                cCharAt4 = 0;
                                break loop5;
                            }
                            cCharAt4 = charSequence.charAt(i7);
                            c = (char) (cCharAt4 - '0');
                            if (c >= '\n') {
                                break loop5;
                            }
                        } while (i8 >= 1024);
                    }
                    if (z4) {
                        i8 = -i8;
                    }
                    iMin += i8;
                } else {
                    z3 = false;
                    i7 = i16;
                    i8 = 0;
                }
                if ((cCharAt4 | '\"') == 102) {
                    i7++;
                }
                while (i7 < i && charSequence.charAt(i7) <= ' ') {
                    i7++;
                }
                if (zA1U || i7 < i || i19 == 0 || !z3) {
                    throw AbstractC50863Ofy.A0k("illegal syntax");
                }
                int i20 = 0;
                if (i19 > 16) {
                    j = 0;
                    while (i14 < i16) {
                        char cCharAt5 = charSequence.charAt(i14);
                        if (cCharAt5 < '\u0080' && (b = AbstractC53640QUk.A00[cCharAt5]) >= 0) {
                            if (AbstractC52893PvH.A00(j, 1000000000000000000L) >= 0) {
                                break;
                            }
                            j = (j << 4) | b;
                        } else {
                            i20++;
                        }
                        i14++;
                    }
                    zA1W = AbstractC22357AkI.A1W(i14, i16);
                    i7 = i14;
                } else {
                    zA1W = false;
                }
                int i21 = (((i15 - i7) + i20) * 4) + i8;
                i6 = 0;
                if (!(this instanceof C4R0)) {
                    dA00 = C54008Qlh.A02(j, iMin, i21, z5, zA1W);
                    if (Double.isNaN(dA00)) {
                        dA00 = Double.parseDouble(charSequence.subSequence(i6, i).toString());
                    }
                    return Double.doubleToRawLongBits(dA00);
                }
                if (zA1W) {
                    iMin = i21;
                }
                if (-126 > iMin || iMin > 127) {
                    fA00 = Float.NaN;
                } else {
                    fA00 = (j + (j < 0 ? 1.8446744E19f : 0.0f)) * Float.intBitsToFloat((iMin + StringTreeSet.OFFSET_BASE_ENCODING) << 23);
                    if (z5) {
                        fA00 = -fA00;
                    }
                }
                if (Float.isNaN(fA00)) {
                    fA00 = Float.parseFloat(charSequence.subSequence(i6, i).toString());
                }
                return Float.floatToRawIntBits(fA00);
            }
        }
        int i22 = -1;
        int i23 = i9;
        long j2 = 0;
        char cCharAt6 = 0;
        boolean zA1U2 = false;
        while (true) {
            if (i23 >= i) {
                break;
            }
            cCharAt6 = charSequence.charAt(i23);
            char c2 = (char) (cCharAt6 - '0');
            if (c2 >= '\n') {
                if (cCharAt6 != '.') {
                    break;
                }
                zA1U2 |= i22 >= 0;
                i22 = i23;
            } else {
                j2 = (j2 * 10) + c2;
            }
            i23++;
        }
        int i24 = i23 - i9;
        if (i22 < 0) {
            i22 = i23;
            i2 = 0;
        } else {
            i24--;
            i2 = (i22 - i23) + 1;
        }
        if ((cCharAt6 | ' ') == 101) {
            i3 = i23 + 1;
            if (i3 < i) {
                cCharAt = charSequence.charAt(i3);
                z2 = true;
            } else {
                cCharAt = 0;
            }
            z2 = false;
            if (cCharAt == '+') {
                i3++;
                cCharAt = i3 < i ? charSequence.charAt(i3) : (char) 0;
            }
            char c3 = (char) (cCharAt - '0');
            zA1U2 |= C18O.A1U(c3, 10);
            i4 = 0;
            loop10: while (true) {
                i4 = (i4 * 10) + c3;
                do {
                    i3++;
                    if (i3 >= i) {
                        cCharAt6 = 0;
                        break loop10;
                    }
                    cCharAt6 = charSequence.charAt(i3);
                    c3 = (char) (cCharAt6 - '0');
                    if (c3 >= '\n') {
                        break loop10;
                    }
                } while (i4 >= 1024);
            }
            if (z2) {
                i4 = -i4;
            }
            i2 += i4;
        } else {
            i3 = i23;
            i4 = 0;
        }
        if ((cCharAt6 | '\"') == 102) {
            i3++;
        }
        while (i3 < i && charSequence.charAt(i3) <= ' ') {
            i3++;
        }
        if (zA1U2 || i3 < i || (!z7 && i24 == 0)) {
            throw AbstractC50863Ofy.A0k("illegal syntax");
        }
        if (i24 > 19) {
            int i25 = 0;
            j2 = 0;
            while (i9 < i23) {
                char cCharAt7 = charSequence.charAt(i9);
                if (cCharAt7 != '.') {
                    if (AbstractC52893PvH.A00(j2, 1000000000000000000L) >= 0) {
                        break;
                    }
                    j2 = ((j2 * 10) + cCharAt7) - 48;
                } else {
                    i25++;
                }
                i9++;
            }
            z = i9 < i23;
            i5 = (i22 - i9) + i25 + i4;
        } else {
            z = false;
            i5 = 0;
        }
        i6 = 0;
        long j3 = j2;
        if (this instanceof C4R0) {
            fA00 = C53961Qjx.A00(i2, i5, j3, z5, z);
            if (Float.isNaN(fA00)) {
            }
            return Float.floatToRawIntBits(fA00);
        }
        dA00 = C54008Qlh.A00(i2, i5, j3, z5, z);
        if (Double.isNaN(dA00)) {
        }
        return Double.doubleToRawLongBits(dA00);
    }
}
