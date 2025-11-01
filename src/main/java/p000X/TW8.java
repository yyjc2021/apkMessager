package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TW8 {
    public static final TW8 A04 = new TW8(null, new Object[0], 0, 0);
    public int A00;
    public int A01;
    public Object[] A02;
    public final C57378SmI A03;

    public TW8(C57378SmI c57378SmI, Object[] objArr, int i, int i2) {
        this.A00 = i;
        this.A01 = i2;
        this.A03 = c57378SmI;
        this.A02 = objArr;
    }

    private final int A00() {
        if (this.A01 == 0) {
            return this.A02.length / 2;
        }
        int iBitCount = Integer.bitCount(this.A00);
        int length = this.A02.length;
        for (int i = iBitCount * 2; i < length; i++) {
            iBitCount += A0E(i).A00();
        }
        return iBitCount;
    }

    private final TW8 A01(U00 u00, int i) {
        u00.A04(u00.size() - 1);
        Object[] objArr = this.A02;
        u00.A05 = objArr[i + 1];
        int length = objArr.length;
        if (length == 2) {
            return null;
        }
        int i2 = length - 2;
        if (this.A03 != u00.A04) {
            Object[] objArr2 = new Object[i2];
            AbstractC56224RyX.A1Q(objArr, objArr2, i, length);
            return new TW8(u00.A04, objArr2, 0, 0);
        }
        Object[] objArr3 = new Object[i2];
        AbstractC56224RyX.A1Q(objArr, objArr3, i, length);
        this.A02 = objArr3;
        return this;
    }

    private final TW8 A02(U00 u00, int i, int i2) {
        u00.A04(u00.size() - 1);
        Object[] objArr = this.A02;
        u00.A05 = objArr[i + 1];
        int length = objArr.length;
        if (length == 2) {
            return null;
        }
        int i3 = length - 2;
        if (this.A03 == u00.A04) {
            Object[] objArr2 = new Object[i3];
            AbstractC56224RyX.A1Q(objArr, objArr2, i, length);
            this.A02 = objArr2;
            this.A00 ^= i2;
            return this;
        }
        Object[] objArr3 = new Object[i3];
        AbstractC56224RyX.A1Q(objArr, objArr3, i, length);
        return new TW8(u00.A04, objArr3, i2 ^ this.A00, this.A01);
    }

    private final TW8 A03(TW8 tw8, int i, int i2) {
        Object[] objArrA1a;
        int i3;
        int i4;
        Object[] objArr = tw8.A02;
        if (objArr.length == 2 && tw8.A01 == 0) {
            Object[] objArr2 = this.A02;
            int length = objArr2.length;
            if (length == 1) {
                tw8.A00 = this.A01;
                return tw8;
            }
            int iA08 = AbstractC56224RyX.A08(i2, this.A00);
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            objArrA1a = AbstractC56224RyX.A1b(objArr2, length + 1);
            int i5 = i + 1;
            System.arraycopy(objArrA1a, i5, objArrA1a, i + 2, length - i5);
            System.arraycopy(objArrA1a, iA08, objArrA1a, iA08 + 2, i - iA08);
            objArrA1a[iA08] = obj;
            objArrA1a[iA08 + 1] = obj2;
            i3 = this.A00 ^ i2;
            i4 = i2 ^ this.A01;
        } else {
            Object[] objArr3 = this.A02;
            objArrA1a = AbstractC56224RyX.A1a(tw8, objArr3, objArr3.length, i);
            i3 = this.A00;
            i4 = this.A01;
        }
        return new TW8(null, objArrA1a, i3, i4);
    }

    private final TW8 A04(TW8 tw8, TW8 tw82, C57378SmI c57378SmI, int i, int i2) {
        if (tw82 == null) {
            Object[] objArr = this.A02;
            int length = objArr.length;
            if (length == 1) {
                return null;
            }
            C57378SmI c57378SmI2 = this.A03;
            Object[] objArr2 = new Object[length - 1];
            C14O.A0P(objArr, objArr2, 0, 0, i);
            C14O.A0P(objArr, objArr2, i, i + 1, length);
            if (c57378SmI2 != c57378SmI) {
                return new TW8(c57378SmI, objArr2, this.A00, i2 ^ this.A01);
            }
            this.A02 = objArr2;
            this.A01 ^= i2;
        } else if (this.A03 == c57378SmI || tw8 != tw82) {
            return A05(tw82, c57378SmI, i);
        }
        return this;
    }

    private final TW8 A05(TW8 tw8, C57378SmI c57378SmI, int i) {
        Object[] objArr = this.A02;
        int length = objArr.length;
        if (length == 1 && tw8.A02.length == 2 && tw8.A01 == 0) {
            tw8.A00 = this.A01;
            return tw8;
        }
        if (this.A03 != c57378SmI) {
            return new TW8(c57378SmI, AbstractC56224RyX.A1a(tw8, objArr, length, i), this.A00, this.A01);
        }
        objArr[i] = tw8;
        return this;
    }

    private final TW8 A06(C57378SmI c57378SmI, Object obj, Object obj2, Object obj3, Object obj4, int i, int i2, int i3) {
        if (i3 > 30) {
            return new TW8(c57378SmI, new Object[]{obj, obj2, obj3, obj4}, 0, 0);
        }
        int i4 = (i >> i3) & 31;
        int i5 = (i2 >> i3) & 31;
        if (i4 == i5) {
            return new TW8(c57378SmI, new Object[]{A06(c57378SmI, obj, obj2, obj3, obj4, i, i2, i3 + 5)}, 0, 1 << i4);
        }
        Object[] objArr = new Object[4];
        if (i4 < i5) {
            objArr[0] = obj;
            objArr[1] = obj2;
            objArr[2] = obj3;
            objArr[3] = obj4;
        } else {
            objArr[0] = obj3;
            objArr[1] = obj4;
            objArr[2] = obj;
            objArr[3] = obj2;
        }
        return new TW8(c57378SmI, objArr, (1 << i4) | (1 << i5), 0);
    }

    private final boolean A07(TW8 tw8) {
        if (this != tw8) {
            if (this.A01 == tw8.A01 && this.A00 == tw8.A00) {
                Object[] objArr = this.A02;
                int length = objArr.length;
                for (int i = 0; i < length; i++) {
                    if (objArr[i] == tw8.A02[i]) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static boolean A08(TW8 tw8, Object obj, int i) {
        return C24750yX.areEqual(obj, tw8.A02[i]);
    }

    private final boolean A09(Object obj) {
        C09710Mg c09710MgA13 = AbstractC56225RyY.A13(this.A02.length);
        int i = c09710MgA13.A00;
        int i2 = c09710MgA13.A01;
        int i3 = c09710MgA13.A02;
        if (i3 <= 0 ? !(i3 >= 0 || i2 > i) : i <= i2) {
            while (!A08(this, obj, i)) {
                if (i != i2) {
                    i += i3;
                }
            }
            return true;
        }
        return false;
    }

    private final Object[] A0A(C57378SmI c57378SmI, Object obj, Object obj2, int i, int i2, int i3, int i4) {
        Object obj3 = this.A02[i];
        TW8 tw8A06 = A06(c57378SmI, obj3, this.A02[i + 1], obj, obj2, AbstractC56224RyX.A0C(obj3), i3, i4 + 5);
        int iA0C = A0C(i2) + 1;
        Object[] objArr = this.A02;
        int i5 = iA0C - 2;
        int length = objArr.length;
        Object[] objArr2 = new Object[(length - 2) + 1];
        AbstractC56224RyX.A1Q(objArr, objArr2, i, iA0C);
        objArr2[i5] = tw8A06;
        C14O.A0P(objArr, objArr2, i5 + 1, iA0C, length);
        return objArr2;
    }

    public static final Object[] A0B(Object obj, Object obj2, Object[] objArr, int i) {
        int length = objArr.length;
        Object[] objArr2 = new Object[length + 2];
        C14O.A0P(objArr, objArr2, 0, 0, i);
        C14O.A0P(objArr, objArr2, i + 2, i, length);
        objArr2[i] = obj;
        objArr2[i + 1] = obj2;
        return objArr2;
    }

    public final int A0C(int i) {
        return (this.A02.length - 1) - Integer.bitCount((i - 1) & this.A01);
    }

    public final C57123Ses A0D(Object obj, Object obj2, int i, int i2) {
        TW8 tw8;
        C57123Ses c57123SesA0D;
        int i3;
        int i4 = 1 << ((i >> i2) & 31);
        if (AnonymousClass001.A1N(this.A00 & i4)) {
            int iA08 = AbstractC56224RyX.A08(i4, this.A00);
            if (A08(this, obj, iA08)) {
                Object[] objArr = this.A02;
                int i5 = iA08 + 1;
                if (objArr[i5] != obj2) {
                    tw8 = new TW8(null, AbstractC56224RyX.A1a(obj2, objArr, objArr.length, i5), this.A00, this.A01);
                    i3 = 0;
                }
                return null;
            }
            tw8 = new TW8(null, A0A(null, obj, obj2, iA08, i4, i, i2), this.A00 ^ i4, i4 | this.A01);
            i3 = 1;
        } else {
            if ((this.A01 & i4) != 0) {
                int iA0C = A0C(i4);
                TW8 tw8A0E = A0E(iA0C);
                if (i2 == 30) {
                    C09710Mg c09710MgA13 = AbstractC56225RyY.A13(tw8A0E.A02.length);
                    int i6 = c09710MgA13.A00;
                    int i7 = c09710MgA13.A01;
                    int i8 = c09710MgA13.A02;
                    if (i8 <= 0 ? !(i8 >= 0 || i7 > i6) : i6 <= i7) {
                        while (!A08(tw8A0E, obj, i6)) {
                            if (i6 == i7) {
                                TW8 tw82 = new TW8(null, A0B(obj, obj2, tw8A0E.A02, 0), 0, 0);
                                c57123SesA0D = new C57123Ses();
                                c57123SesA0D.A01 = tw82;
                                c57123SesA0D.A00 = 1;
                                break;
                            }
                            i6 += i8;
                        }
                        Object[] objArr2 = tw8A0E.A02;
                        int i9 = i6 + 1;
                        if (obj2 != objArr2[i9]) {
                            TW8 tw83 = new TW8(null, AbstractC56224RyX.A1a(obj2, objArr2, objArr2.length, i9), 0, 0);
                            c57123SesA0D = new C57123Ses();
                            c57123SesA0D.A01 = tw83;
                            c57123SesA0D.A00 = 0;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                        return null;
                    }
                    TW8 tw822 = new TW8(null, A0B(obj, obj2, tw8A0E.A02, 0), 0, 0);
                    c57123SesA0D = new C57123Ses();
                    c57123SesA0D.A01 = tw822;
                    c57123SesA0D.A00 = 1;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    c57123SesA0D = tw8A0E.A0D(obj, obj2, i, i2 + 5);
                    if (c57123SesA0D == null) {
                        return null;
                    }
                }
                c57123SesA0D.A01 = A03(c57123SesA0D.A01, iA0C, i4);
                return c57123SesA0D;
            }
            tw8 = new TW8(null, A0B(obj, obj2, this.A02, AbstractC56224RyX.A08(i4, this.A00)), i4 | this.A00, this.A01);
            i3 = 1;
        }
        C57123Ses c57123Ses = new C57123Ses();
        c57123Ses.A01 = tw8;
        c57123Ses.A00 = i3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57123Ses;
    }

    public final TW8 A0E(int i) {
        Object obj = this.A02[i];
        C24750yX.A0K(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (TW8) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x0164 A[PHI: r9
      0x0164: PHI (r9v19 X.TW8) = (r9v17 X.TW8), (r9v23 X.TW8) binds: [B:163:0x011d, B:171:0x0162] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TW8 A0F(U00 u00, TW8 tw8, TGE tge, int i) {
        TW8 tw8A06;
        if (this == tw8) {
            tge.A00 += A00();
        } else if (i > 30) {
            C57378SmI c57378SmI = u00.A04;
            Object[] objArr = this.A02;
            Object[] objArrA1b = AbstractC56224RyX.A1b(objArr, objArr.length + tw8.A02.length);
            int length = this.A02.length;
            C09710Mg c09710MgA13 = AbstractC56225RyY.A13(tw8.A02.length);
            int i2 = c09710MgA13.A00;
            int i3 = c09710MgA13.A01;
            int i4 = c09710MgA13.A02;
            if (i4 <= 0 ? !(i4 >= 0 || i3 > i2) : i2 <= i3) {
                while (true) {
                    if (A09(tw8.A02[i2])) {
                        tge.A00++;
                    } else {
                        Object[] objArr2 = tw8.A02;
                        AbstractC56225RyY.A1J(objArr2[i2], objArrA1b, objArr2, length, i2);
                        length += 2;
                    }
                    if (i2 == i3) {
                        break;
                    }
                    i2 += i4;
                }
            }
            if (length != this.A02.length) {
                return length != tw8.A02.length ? length == objArrA1b.length ? new TW8(c57378SmI, objArrA1b, 0, 0) : new TW8(c57378SmI, AbstractC56224RyX.A1b(objArrA1b, length), 0, 0) : tw8;
            }
        } else {
            int i5 = this.A01 | tw8.A01;
            int i6 = this.A00;
            int i7 = tw8.A00;
            int i8 = (i6 ^ i7) & (i5 ^ (-1));
            int i9 = i6 & i7;
            while (i9 != 0) {
                int iLowestOneBit = Integer.lowestOneBit(i9);
                if (A08(tw8, this.A02[AbstractC56224RyX.A08(iLowestOneBit, this.A00)], AbstractC56224RyX.A08(iLowestOneBit, tw8.A00))) {
                    i8 |= iLowestOneBit;
                } else {
                    i5 |= iLowestOneBit;
                }
                i9 ^= iLowestOneBit;
            }
            int i10 = 0;
            if ((i5 & i8) != 0) {
                throw C18N.A0k();
            }
            TW8 tw82 = (C24750yX.areEqual(this.A03, u00.A04) && this.A00 == i8 && this.A01 == i5) ? this : new TW8(null, new Object[(Integer.bitCount(i8) * 2) + Integer.bitCount(i5)], i8, i5);
            int i11 = 0;
            while (i5 != 0) {
                int iLowestOneBit2 = Integer.lowestOneBit(i5);
                Object[] objArr3 = tw82.A02;
                int length2 = (objArr3.length - 1) - i11;
                if (AnonymousClass001.A1N(this.A01 & iLowestOneBit2)) {
                    tw8A06 = A0E(A0C(iLowestOneBit2));
                    if ((tw8.A01 & iLowestOneBit2) != 0) {
                        tw8A06 = tw8A06.A0F(u00, tw8.A0E(tw8.A0C(iLowestOneBit2)), tge, i + 5);
                    } else {
                        int i12 = tw8.A00;
                        if ((iLowestOneBit2 & i12) != 0) {
                            int iA08 = AbstractC56224RyX.A08(iLowestOneBit2, i12);
                            Object[] objArr4 = tw8.A02;
                            Object obj = objArr4[iA08];
                            Object obj2 = objArr4[iA08 + 1];
                            int size = u00.size();
                            tw8A06 = tw8A06.A0H(u00, obj, obj2, obj != null ? obj.hashCode() : 0, i + 5);
                            if (u00.size() == size) {
                                tge.A00++;
                            }
                        }
                    }
                } else if ((tw8.A01 & iLowestOneBit2) != 0) {
                    tw8A06 = tw8.A0E(tw8.A0C(iLowestOneBit2));
                    int i13 = this.A00;
                    if ((iLowestOneBit2 & i13) != 0) {
                        int iA082 = AbstractC56224RyX.A08(iLowestOneBit2, i13);
                        Object obj3 = this.A02[iA082];
                        int i14 = i + 5;
                        if (!tw8A06.A0L(obj3, AnonymousClass001.A03(obj3), i14)) {
                            tw8A06 = tw8A06.A0H(u00, obj3, this.A02[iA082 + 1], AbstractC56224RyX.A0C(obj3), i14);
                        }
                    }
                } else {
                    int iA083 = AbstractC56224RyX.A08(iLowestOneBit2, this.A00);
                    Object[] objArr5 = this.A02;
                    Object obj4 = objArr5[iA083];
                    Object obj5 = objArr5[iA083 + 1];
                    int iA084 = AbstractC56224RyX.A08(iLowestOneBit2, tw8.A00);
                    Object[] objArr6 = tw8.A02;
                    Object obj6 = objArr6[iA084];
                    tw8A06 = A06(u00.A04, obj4, obj5, obj6, objArr6[iA084 + 1], AbstractC56224RyX.A0C(obj4), obj6 != null ? obj6.hashCode() : 0, i + 5);
                }
                objArr3[length2] = tw8A06;
                i11++;
                i5 ^= iLowestOneBit2;
            }
            while (i8 != 0) {
                int iLowestOneBit3 = Integer.lowestOneBit(i8);
                int i15 = i10 * 2;
                int i16 = tw8.A00;
                if ((iLowestOneBit3 & i16) != 0) {
                    int iA085 = AbstractC56224RyX.A08(iLowestOneBit3, i16);
                    Object[] objArr7 = tw82.A02;
                    Object[] objArr8 = tw8.A02;
                    AbstractC56225RyY.A1J(objArr8[iA085], objArr7, objArr8, i15, iA085);
                    if ((this.A00 & iLowestOneBit3) != 0) {
                        tge.A00++;
                    }
                } else {
                    int iA086 = AbstractC56224RyX.A08(iLowestOneBit3, this.A00);
                    Object[] objArr9 = tw82.A02;
                    Object[] objArr10 = this.A02;
                    AbstractC56225RyY.A1J(objArr10[iA086], objArr9, objArr10, i15, iA086);
                }
                i10++;
                i8 ^= iLowestOneBit3;
            }
            if (!A07(tw82)) {
                return tw8.A07(tw82) ? tw8 : tw82;
            }
        }
        return this;
    }

    public final TW8 A0G(U00 u00, Object obj, int i, int i2) {
        TW8 tw8A0G;
        int i3 = 1 << ((i >> i2) & 31);
        int i4 = this.A00;
        if ((i3 & i4) != 0) {
            int iA08 = AbstractC56224RyX.A08(i3, i4);
            if (A08(this, obj, iA08)) {
                return A02(u00, iA08, i3);
            }
        } else if ((this.A01 & i3) != 0) {
            int iA0C = A0C(i3);
            TW8 tw8A0E = A0E(iA0C);
            if (i2 == 30) {
                C09710Mg c09710MgA13 = AbstractC56225RyY.A13(tw8A0E.A02.length);
                int i5 = c09710MgA13.A00;
                int i6 = c09710MgA13.A01;
                int i7 = c09710MgA13.A02;
                if (i7 <= 0 ? i7 >= 0 || i6 > i5 : i5 > i6) {
                    tw8A0G = tw8A0E;
                    break;
                }
                while (!A08(tw8A0E, obj, i5)) {
                    if (i5 == i6) {
                        tw8A0G = tw8A0E;
                        break;
                    }
                    i5 += i7;
                }
                tw8A0G = tw8A0E.A01(u00, i5);
            } else {
                tw8A0G = tw8A0E.A0G(u00, obj, i, i2 + 5);
            }
            return A04(tw8A0E, tw8A0G, u00.A04, iA0C, i3);
        }
        return this;
    }

    public final TW8 A0H(U00 u00, Object obj, Object obj2, int i, int i2) {
        C57378SmI c57378SmI;
        Object[] objArrA0B;
        int i3;
        int i4;
        TW8 tw8A0H;
        Object[] objArrA1a;
        int i5 = 1 << ((i >> i2) & 31);
        int i6 = this.A00;
        if ((i5 & i6) != 0) {
            int iA08 = AbstractC56224RyX.A08(i5, i6);
            if (!A08(this, obj, iA08)) {
                u00.A04(u00.size() + 1);
                c57378SmI = u00.A04;
                C57378SmI c57378SmI2 = this.A03;
                objArrA0B = A0A(c57378SmI, obj, obj2, iA08, i5, i, i2);
                if (c57378SmI2 != c57378SmI) {
                    i3 = this.A00 ^ i5;
                    i4 = i5 | this.A01;
                    return new TW8(c57378SmI, objArrA0B, i3, i4);
                }
                this.A02 = objArrA0B;
                this.A00 ^= i5;
                this.A01 |= i5;
                return this;
            }
            Object[] objArr = this.A02;
            int i7 = iA08 + 1;
            Object obj3 = objArr[i7];
            u00.A05 = obj3;
            if (obj3 != obj2) {
                if (this.A03 != u00.A04) {
                    u00.A00++;
                    return new TW8(u00.A04, AbstractC56224RyX.A1a(obj2, objArr, objArr.length, i7), this.A00, this.A01);
                }
                objArr[i7] = obj2;
            }
            return this;
        }
        if ((this.A01 & i5) == 0) {
            u00.A04(u00.size() + 1);
            c57378SmI = u00.A04;
            int iA082 = AbstractC56224RyX.A08(i5, this.A00);
            C57378SmI c57378SmI3 = this.A03;
            Object[] objArr2 = this.A02;
            if (c57378SmI3 == c57378SmI) {
                this.A02 = A0B(obj, obj2, objArr2, iA082);
                this.A00 = i5 | this.A00;
                return this;
            }
            objArrA0B = A0B(obj, obj2, objArr2, iA082);
            i3 = i5 | this.A00;
            i4 = this.A01;
            return new TW8(c57378SmI, objArrA0B, i3, i4);
        }
        int iA0C = A0C(i5);
        TW8 tw8A0E = A0E(iA0C);
        if (i2 == 30) {
            C09710Mg c09710MgA13 = AbstractC56225RyY.A13(tw8A0E.A02.length);
            int i8 = c09710MgA13.A00;
            int i9 = c09710MgA13.A01;
            int i10 = c09710MgA13.A02;
            if (i10 <= 0 ? i10 >= 0 || i9 > i8 : i8 > i9) {
                u00.A04(u00.size() + 1);
                objArrA1a = A0B(obj, obj2, tw8A0E.A02, 0);
                tw8A0H = new TW8(u00.A04, objArrA1a, 0, 0);
            } else {
                while (!A08(tw8A0E, obj, i8)) {
                    if (i8 == i9) {
                        u00.A04(u00.size() + 1);
                        objArrA1a = A0B(obj, obj2, tw8A0E.A02, 0);
                        break;
                    }
                    i8 += i10;
                }
                Object[] objArr3 = tw8A0E.A02;
                int i11 = i8 + 1;
                u00.A05 = objArr3[i11];
                if (tw8A0E.A03 == u00.A04) {
                    objArr3[i11] = obj2;
                    tw8A0H = tw8A0E;
                } else {
                    u00.A00++;
                    objArrA1a = AbstractC56224RyX.A1a(obj2, objArr3, objArr3.length, i11);
                    tw8A0H = new TW8(u00.A04, objArrA1a, 0, 0);
                }
            }
            return this;
        }
        tw8A0H = tw8A0E.A0H(u00, obj, obj2, i, i2 + 5);
        if (tw8A0E != tw8A0H) {
            return A05(tw8A0H, u00.A04, iA0C);
        }
        return this;
    }

    public final TW8 A0I(U00 u00, Object obj, Object obj2, int i, int i2) {
        TW8 tw8A0I;
        int i3 = 1 << ((i >> i2) & 31);
        int i4 = this.A00;
        if ((i3 & i4) != 0) {
            int iA08 = AbstractC56224RyX.A08(i3, i4);
            if (A08(this, obj, iA08) && AbstractC56224RyX.A1U(obj2, this.A02, iA08 + 1)) {
                return A02(u00, iA08, i3);
            }
        } else if ((this.A01 & i3) != 0) {
            int iA0C = A0C(i3);
            TW8 tw8A0E = A0E(iA0C);
            if (i2 == 30) {
                C09710Mg c09710MgA13 = AbstractC56225RyY.A13(tw8A0E.A02.length);
                int i5 = c09710MgA13.A00;
                int i6 = c09710MgA13.A01;
                int i7 = c09710MgA13.A02;
                if (i7 <= 0 ? i7 >= 0 || i6 > i5 : i5 > i6) {
                    tw8A0I = tw8A0E;
                } else {
                    while (true) {
                        if (!A08(tw8A0E, obj, i5) || !AbstractC56224RyX.A1U(obj2, tw8A0E.A02, i5 + 1)) {
                            if (i5 == i6) {
                                break;
                            }
                            i5 += i7;
                        } else {
                            tw8A0I = tw8A0E.A01(u00, i5);
                            break;
                        }
                    }
                    tw8A0I = tw8A0E;
                }
            } else {
                tw8A0I = tw8A0E.A0I(u00, obj, obj2, i, i2 + 5);
            }
            return A04(tw8A0E, tw8A0I, u00.A04, iA0C, i3);
        }
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x0088, code lost:
    
        if (r0 == null) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TW8 A0J(Object obj, int i, int i2) {
        TW8 tw8A0J;
        Object[] objArr;
        int i3;
        int i4;
        int i5 = 1 << ((i >> i2) & 31);
        int i6 = this.A00;
        if ((i5 & i6) != 0) {
            int iA08 = AbstractC56224RyX.A08(i5, i6);
            if (A08(this, obj, iA08)) {
                Object[] objArr2 = this.A02;
                int length = objArr2.length;
                if (length == 2) {
                    return null;
                }
                objArr = new Object[length - 2];
                AbstractC56224RyX.A1Q(objArr2, objArr, iA08, length);
                i3 = i5 ^ this.A00;
                i4 = this.A01;
                return new TW8(null, objArr, i3, i4);
            }
            return this;
        }
        if ((this.A01 & i5) != 0) {
            int iA0C = A0C(i5);
            TW8 tw8A0E = A0E(iA0C);
            if (i2 == 30) {
                C09710Mg c09710MgA08 = AbstractC066207a.A08(AbstractC066207a.A09(0, tw8A0E.A02.length), 2);
                int i7 = c09710MgA08.A00;
                int i8 = c09710MgA08.A01;
                int i9 = c09710MgA08.A02;
                if (i9 <= 0 ? !(i9 >= 0 || i8 > i7) : i7 <= i8) {
                    while (!A08(tw8A0E, obj, i7)) {
                        if (i7 == i8) {
                            tw8A0J = tw8A0E;
                            break;
                        }
                        i7 += i9;
                    }
                    Object[] objArr3 = tw8A0E.A02;
                    int length2 = objArr3.length;
                    if (length2 != 2) {
                        Object[] objArr4 = new Object[length2 - 2];
                        AbstractC56224RyX.A1Q(objArr3, objArr4, i7, length2);
                        tw8A0J = new TW8(null, objArr4, 0, 0);
                        if (tw8A0E != tw8A0J) {
                        }
                    }
                    Object[] objArr5 = this.A02;
                    int length3 = objArr5.length;
                    if (length3 == 1) {
                        return null;
                    }
                    objArr = new Object[length3 - 1];
                    C14O.A0P(objArr5, objArr, 0, 0, iA0C);
                    C14O.A0P(objArr5, objArr, iA0C, iA0C + 1, length3);
                    i3 = this.A00;
                    i4 = i5 ^ this.A01;
                    return new TW8(null, objArr, i3, i4);
                }
                tw8A0J = tw8A0E;
                if (tw8A0E != tw8A0J) {
                    return A03(tw8A0J, iA0C, i5);
                }
            } else {
                tw8A0J = tw8A0E.A0J(obj, i, i2 + 5);
            }
        }
        return this;
    }

    public final Object A0K(int i, int i2, Object obj) {
        int iA08;
        Object[] objArr;
        int i3 = 1 << ((i >> i2) & 31);
        if (AnonymousClass001.A1N(this.A00 & i3)) {
            iA08 = AbstractC56224RyX.A08(i3, this.A00);
            if (A08(this, obj, iA08)) {
                objArr = this.A02;
                return objArr[iA08 + 1];
            }
            return null;
        }
        if ((this.A01 & i3) != 0) {
            TW8 tw8A0E = A0E(A0C(i3));
            if (i2 != 30) {
                return tw8A0E.A0K(i, i2 + 5, obj);
            }
            C09710Mg c09710MgA13 = AbstractC56225RyY.A13(tw8A0E.A02.length);
            iA08 = c09710MgA13.A00;
            int i4 = c09710MgA13.A01;
            int i5 = c09710MgA13.A02;
            if (i5 <= 0 ? !(i5 >= 0 || i4 > iA08) : iA08 <= i4) {
                while (!A08(tw8A0E, obj, iA08)) {
                    if (iA08 != i4) {
                        iA08 += i5;
                    }
                }
                objArr = tw8A0E.A02;
                return objArr[iA08 + 1];
            }
        }
        return null;
    }

    public final boolean A0L(Object obj, int i, int i2) {
        int i3 = 1 << ((i >> i2) & 31);
        int i4 = this.A00;
        if ((i3 & i4) != 0) {
            return A08(this, obj, AbstractC56224RyX.A08(i3, i4));
        }
        if ((this.A01 & i3) == 0) {
            return false;
        }
        TW8 tw8A0E = A0E(A0C(i3));
        return i2 == 30 ? tw8A0E.A09(obj) : tw8A0E.A0L(obj, i, i2 + 5);
    }
}
