package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.media.attachment.Kaleidoscope;

/* renamed from: X.P7p */
/* loaded from: classes10.dex */
public abstract class AbstractC51874P7p extends AbstractC51876P7r {
    /* JADX WARN: Code restructure failed: missing block: B:409:0x016a, code lost:
    
        if (r9 != '-') goto L410;
     */
    /* JADX WARN: Removed duplicated region for block: B:327:0x002e A[PHI: r24
      0x002e: PHI (r24v1 boolean) = (r24v0 boolean), (r24v3 boolean) binds: [B:324:0x0026, B:326:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0276 A[PHI: r6 r22
      0x0276: PHI (r6v4 int) = (r6v3 int), (r6v7 int), (r6v7 int) binds: [B:378:0x00c4, B:380:0x00ca, B:382:0x00d2] A[DONT_GENERATE, DONT_INLINE]
      0x0276: PHI (r22v1 boolean) = (r22v0 boolean), (r22v3 boolean), (r22v3 boolean) binds: [B:378:0x00c4, B:380:0x00ca, B:382:0x00d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:514:0x02f7 A[PHI: r14
      0x02f7: PHI (r14v1 boolean) = (r14v3 boolean), (r14v4 boolean) binds: [B:513:0x02f5, B:511:0x02f0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:521:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:534:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x0315 A[EDGE_INSN: B:614:0x0315->B:524:0x0315 BREAK  A[LOOP:11: B:518:0x0307->B:615:?, LOOP_LABEL: LOOP:11: B:518:0x0307->B:615:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long A00(char[] cArr, int i, int i2) throws NumberFormatException {
        int i3;
        int i4;
        int i5;
        boolean z;
        int i6;
        double dA00;
        char c;
        boolean z2;
        char c2;
        int iMin;
        boolean z3;
        int i7;
        int i8;
        boolean zA1W;
        int i9;
        float fIntBitsToFloat;
        byte b;
        char c3;
        boolean z4;
        if ((((cArr.length - i2) - i) | i | i2) < 0) {
            throw AnonymousClass001.A0L("offset < 0 or length > str.length");
        }
        int i10 = i2 + i;
        int i11 = i;
        while (i11 < i10 && cArr[i11] <= ' ') {
            i11++;
        }
        if (i11 == i10) {
            throw AbstractC50863Ofy.A0k("illegal syntax");
        }
        char c4 = cArr[i11];
        boolean z5 = true;
        if (c4 != '-') {
            z5 = false;
            if (c4 == '+') {
                i11++;
                if (i11 >= i10 || (c4 = cArr[i11]) == 0) {
                    throw AbstractC50863Ofy.A0k("illegal syntax");
                }
            }
        }
        if (c4 >= 'I') {
            char c5 = cArr[i11];
            if (c5 == 'N') {
                int i12 = i11 + 2;
                if (i12 < i10 && cArr[i11 + 1] == 'a' && cArr[i12] == 'N') {
                    int i13 = i11 + 3;
                    while (i13 < i10 && cArr[i13] <= ' ') {
                        i13++;
                    }
                    if (i13 == i10) {
                        if (this instanceof C91944Qy) {
                            fIntBitsToFloat = Float.NaN;
                            return Float.floatToRawIntBits(fIntBitsToFloat);
                        }
                        dA00 = Double.NaN;
                        return Double.doubleToRawLongBits(dA00);
                    }
                }
                throw AbstractC50863Ofy.A0k("illegal syntax");
            }
            int i14 = i11 + 7;
            if (i14 < i10 && c5 == 'I' && cArr[i11 + 1] == 'n' && cArr[i11 + 2] == 'f' && cArr[i11 + 3] == 'i' && cArr[i11 + 4] == 'n' && cArr[i11 + 5] == 'i' && cArr[i11 + 6] == 't' && cArr[i14] == 'y') {
                int i15 = i11 + 8;
                while (i15 < i10 && cArr[i15] <= ' ') {
                    i15++;
                }
                if (i15 == i10) {
                    boolean z6 = this instanceof C91944Qy;
                    if (z5) {
                        if (z6) {
                            fIntBitsToFloat = Float.NEGATIVE_INFINITY;
                            return Float.floatToRawIntBits(fIntBitsToFloat);
                        }
                        dA00 = Double.NEGATIVE_INFINITY;
                        return Double.doubleToRawLongBits(dA00);
                    }
                    if (z6) {
                        fIntBitsToFloat = Float.POSITIVE_INFINITY;
                        return Float.floatToRawIntBits(fIntBitsToFloat);
                    }
                    dA00 = Double.POSITIVE_INFINITY;
                    return Double.doubleToRawLongBits(dA00);
                }
            }
            throw AbstractC50863Ofy.A0k("illegal syntax");
        }
        boolean z7 = false;
        if (c4 == '0') {
            z7 = true;
            i11++;
            if (i11 >= i10 || (cArr[i11] | ' ') != 120) {
                int iMin2 = Math.min(i10 - 4, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                int i16 = -1;
                int i17 = i11;
                long j = 0;
                char c6 = 0;
                boolean zA1U = false;
                while (true) {
                    if (i17 >= i10) {
                        break;
                    }
                    c6 = cArr[i17];
                    char c7 = (char) (c6 - '0');
                    if (c7 >= '\n') {
                        if (c6 != '.') {
                            break;
                        }
                        zA1U |= C18O.A1S(i16);
                        int i18 = i17;
                        while (i18 < iMin2) {
                            int i19 = i18 + 1;
                            int iA00 = C54045Qmw.A00((cArr[i19 + 3] << 48) | cArr[i19] | (cArr[i19 + 1] << 16) | (cArr[i19 + 2] << 32));
                            if (iA00 < 0) {
                                break;
                            }
                            j = (j * 10000) + iA00;
                            i18 += 4;
                        }
                        i16 = i17;
                        i17 = i18;
                    } else {
                        j = (j * 10) + c7;
                    }
                    i17++;
                }
                int i20 = i17 - i11;
                if (i16 < 0) {
                    i16 = i17;
                    i3 = 0;
                } else {
                    i20--;
                    i3 = (i16 - i17) + 1;
                }
                if ((c6 | ' ') == 101) {
                    i4 = i17 + 1;
                    if (i4 < i10) {
                        c = cArr[i4];
                        z2 = true;
                        if (c == '-') {
                            i4++;
                            c = i4 < i10 ? cArr[i4] : (char) 0;
                            c2 = (char) (c - '0');
                            zA1U |= C18O.A1U(c2, 10);
                            i5 = 0;
                            loop11: while (true) {
                                i5 = (i5 * 10) + c2;
                                do {
                                    i4++;
                                    c6 = i4 >= i10 ? cArr[i4] : (char) 0;
                                    c2 = (char) (c6 - '0');
                                    if (c2 < '\n') {
                                        break loop11;
                                    }
                                } while (i5 >= 1024);
                            }
                            if (z2) {
                                i5 = -i5;
                            }
                            i3 += i5;
                        }
                    } else {
                        c = 0;
                    }
                    z2 = false;
                    if (c == '+') {
                    }
                    c2 = (char) (c - '0');
                    zA1U |= C18O.A1U(c2, 10);
                    i5 = 0;
                    loop11: while (true) {
                        i5 = (i5 * 10) + c2;
                        do {
                            i4++;
                            if (i4 >= i10) {
                            }
                            c2 = (char) (c6 - '0');
                            if (c2 < '\n') {
                            }
                        } while (i5 >= 1024);
                    }
                    if (z2) {
                    }
                    i3 += i5;
                } else {
                    i4 = i17;
                    i5 = 0;
                }
                if ((c6 | '\"') == 102) {
                    i4++;
                }
                while (i4 < i10 && cArr[i4] <= ' ') {
                    i4++;
                }
                if (zA1U || i4 < i10 || (!z7 && i20 == 0)) {
                    throw AbstractC50863Ofy.A0k("illegal syntax");
                }
                if (i20 > 19) {
                    j = 0;
                    int i21 = 0;
                    while (i11 < i17) {
                        char c8 = cArr[i11];
                        if (c8 != '.') {
                            if (AbstractC52893PvH.A00(j, 1000000000000000000L) >= 0) {
                                break;
                            }
                            j = ((j * 10) + c8) - 48;
                        } else {
                            i21++;
                        }
                        i11++;
                    }
                    z = i11 < i17;
                    i6 = (i16 - i11) + i21 + i5;
                } else {
                    z = false;
                    i6 = 0;
                }
                long j2 = j;
                if (this instanceof C91944Qy) {
                    return Float.isNaN(C53961Qjx.A00(i3, i6, j2, z5, z)) ? Float.floatToRawIntBits(Float.parseFloat(AbstractC76803hP.A0J(cArr, i, i10 - i))) : Float.floatToRawIntBits(r1);
                }
                dA00 = C54008Qlh.A00(i3, i6, j2, z5, z);
                if (Double.isNaN(dA00)) {
                    dA00 = Double.parseDouble(AbstractC76803hP.A0J(cArr, i, i10 - i));
                }
            } else {
                int i22 = i11 + 1;
                int i23 = -1;
                int i24 = i22;
                long j3 = 0;
                char c9 = 0;
                boolean zA1U2 = false;
                while (i24 < i10 && (c9 = cArr[i24]) < '\u0080') {
                    byte b2 = AbstractC53640QUk.A00[c9];
                    if (b2 < 0) {
                        if (b2 != -4) {
                            break;
                        }
                        zA1U2 |= C18O.A1S(i23);
                        int i25 = i24;
                        while (i25 < i10 - 8) {
                            int i26 = i25 + 1;
                            long jA03 = C54045Qmw.A03((cArr[i26] << 48) | (cArr[i26 + 1] << 32) | (cArr[i26 + 2] << 16) | cArr[i26 + 3], cArr[i26 + 7] | (cArr[i26 + 4] << 48) | (cArr[i26 + 5] << 32) | (cArr[i26 + 6] << 16));
                            if (jA03 < 0) {
                                break;
                            }
                            j3 = (j3 << 32) + jA03;
                            i25 += 8;
                        }
                        i23 = i24;
                        i24 = i25;
                    } else {
                        j3 = (j3 << 4) | b2;
                    }
                    i24++;
                }
                int i27 = i24 - i22;
                if (i23 < 0) {
                    i23 = i24;
                    iMin = 0;
                } else {
                    i27--;
                    iMin = Math.min((i23 - i24) + 1, 1024) * 4;
                }
                if ((c9 | ' ') == 112) {
                    z3 = true;
                    i7 = i24 + 1;
                    if (i7 < i10) {
                        c3 = cArr[i7];
                        z4 = true;
                    } else {
                        c3 = 0;
                    }
                    z4 = false;
                    if (c3 == '+') {
                        i7++;
                        c3 = i7 < i10 ? cArr[i7] : (char) 0;
                    }
                    char c10 = (char) (c3 - '0');
                    zA1U2 |= C18O.A1U(c10, 10);
                    i8 = 0;
                    loop5: while (true) {
                        i8 = (i8 * 10) + c10;
                        do {
                            i7++;
                            c9 = i7 < i10 ? cArr[i7] : (char) 0;
                            c10 = (char) (c9 - '0');
                            if (c10 >= '\n') {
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
                    i7 = i24;
                    i8 = 0;
                }
                if ((c9 | '\"') == 102) {
                    i7++;
                }
                while (i7 < i10 && cArr[i7] <= ' ') {
                    i7++;
                }
                if (zA1U2 || i7 < i10 || i27 == 0 || !z3) {
                    throw AbstractC50863Ofy.A0k("illegal syntax");
                }
                if (i27 > 16) {
                    i7 = i22;
                    j3 = 0;
                    i9 = 0;
                    while (i7 < i24) {
                        char c11 = cArr[i7];
                        if (c11 < '\u0080' && (b = AbstractC53640QUk.A00[c11]) >= 0) {
                            if (AbstractC52893PvH.A00(j3, 1000000000000000000L) >= 0) {
                                break;
                            }
                            j3 = (j3 << 4) | b;
                        } else {
                            i9++;
                        }
                        i7++;
                    }
                    zA1W = AbstractC22357AkI.A1W(i7, i24);
                } else {
                    zA1W = false;
                    i9 = 0;
                }
                int i28 = (((i23 - i7) + i9) * 4) + i8;
                if (this instanceof C91944Qy) {
                    if (zA1W) {
                        iMin = i28;
                    }
                    if (-126 > iMin || iMin > 127) {
                        fIntBitsToFloat = Float.NaN;
                    } else {
                        fIntBitsToFloat = (j3 + (j3 < 0 ? 1.8446744E19f : 0.0f)) * Float.intBitsToFloat((iMin + StringTreeSet.OFFSET_BASE_ENCODING) << 23);
                        if (z5) {
                            fIntBitsToFloat = -fIntBitsToFloat;
                        }
                    }
                    if (Float.isNaN(fIntBitsToFloat)) {
                        fIntBitsToFloat = Float.parseFloat(AbstractC76803hP.A0J(cArr, i, i10 - i));
                    }
                    return Float.floatToRawIntBits(fIntBitsToFloat);
                }
                dA00 = C54008Qlh.A02(j3, iMin, i28, z5, zA1W);
                if (Double.isNaN(dA00)) {
                    dA00 = Double.parseDouble(AbstractC76803hP.A0J(cArr, i, i10 - i));
                }
            }
        }
        return Double.doubleToRawLongBits(dA00);
    }
}
