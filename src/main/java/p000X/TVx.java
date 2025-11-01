package p000X;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class TVx {
    public static final TVx A04 = new TVx(null, new Object[0], 0, 0);
    public int A00;
    public int A01;
    public Object[] A02;
    public final C57731SuC A03;

    public TVx(C57731SuC c57731SuC, Object[] objArr, int i, int i2) {
        this.A00 = i;
        this.A01 = i2;
        this.A03 = c57731SuC;
        this.A02 = objArr;
    }

    private final int A00() {
        if (this.A01 == 0) {
            return this.A02.length / 2;
        }
        int iBitCount = Integer.bitCount(this.A00);
        int length = this.A02.length;
        for (int i = iBitCount * 2; i < length; i++) {
            iBitCount += A0A(i).A00();
        }
        return iBitCount;
    }

    private final int A01(Object obj) {
        C09710Mg c09710MgA13 = AbstractC56225RyY.A13(this.A02.length);
        int i = c09710MgA13.A00;
        int i2 = c09710MgA13.A01;
        int i3 = c09710MgA13.A02;
        if (i3 <= 0 ? !(i3 >= 0 || i2 > i) : i <= i2) {
            while (!AbstractC56224RyX.A1U(obj, this.A02, i)) {
                int i4 = i;
                i += i3;
                if (i4 == i2) {
                }
            }
            return i;
        }
        return -1;
    }

    private final TVx A02(Object obj, Object obj2, Object obj3, Object obj4, C57731SuC c57731SuC, int i, int i2, int i3) {
        if (i3 > 30) {
            return new TVx(c57731SuC, new Object[]{obj, obj2, obj3, obj4}, 0, 0);
        }
        int i4 = (i >> i3) & 31;
        int i5 = (i2 >> i3) & 31;
        if (i4 == i5) {
            return new TVx(c57731SuC, new Object[]{A02(obj, obj2, obj3, obj4, c57731SuC, i, i2, i3 + 5)}, 0, 1 << i4);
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
        return new TVx(c57731SuC, objArr, (1 << i4) | (1 << i5), 0);
    }

    private final TVx A03(U02 u02, int i) {
        u02.A05(u02.size() - 1);
        Object[] objArr = this.A02;
        u02.A02 = objArr[i + 1];
        int length = objArr.length;
        if (length == 2) {
            return null;
        }
        int i2 = length - 2;
        if (this.A03 != u02.A05) {
            Object[] objArr2 = new Object[i2];
            AbstractC56224RyX.A1Q(objArr, objArr2, i, length);
            return new TVx(u02.A05, objArr2, 0, 0);
        }
        Object[] objArr3 = new Object[i2];
        AbstractC56224RyX.A1Q(objArr, objArr3, i, length);
        this.A02 = objArr3;
        return this;
    }

    private final TVx A04(U02 u02, int i, int i2) {
        u02.A05(u02.size() - 1);
        Object[] objArr = this.A02;
        u02.A02 = objArr[i + 1];
        int length = objArr.length;
        if (length == 2) {
            return null;
        }
        int i3 = length - 2;
        if (this.A03 == u02.A05) {
            Object[] objArr2 = new Object[i3];
            AbstractC56224RyX.A1Q(objArr, objArr2, i, length);
            this.A02 = objArr2;
            this.A00 ^= i2;
            return this;
        }
        Object[] objArr3 = new Object[i3];
        AbstractC56224RyX.A1Q(objArr, objArr3, i, length);
        return new TVx(u02.A05, objArr3, i2 ^ this.A00, this.A01);
    }

    private final TVx A05(TVx tVx, TVx tVx2, C57731SuC c57731SuC, int i, int i2) {
        if (tVx2 == null) {
            Object[] objArr = this.A02;
            int length = objArr.length;
            if (length == 1) {
                return null;
            }
            C57731SuC c57731SuC2 = this.A03;
            Object[] objArr2 = new Object[length - 1];
            C14O.A0P(objArr, objArr2, 0, 0, i);
            C14O.A0P(objArr, objArr2, i, i + 1, length);
            if (c57731SuC2 != c57731SuC) {
                return new TVx(c57731SuC, objArr2, this.A00, i2 ^ this.A01);
            }
            this.A02 = objArr2;
            this.A01 ^= i2;
        } else if (tVx != tVx2) {
            return A06(tVx2, c57731SuC, i);
        }
        return this;
    }

    private final TVx A06(TVx tVx, C57731SuC c57731SuC, int i) {
        Object[] objArr = this.A02;
        int length = objArr.length;
        if (length == 1 && tVx.A02.length == 2 && tVx.A01 == 0) {
            tVx.A00 = this.A01;
            return tVx;
        }
        if (this.A03 != c57731SuC) {
            return new TVx(c57731SuC, AbstractC56224RyX.A1a(tVx, objArr, length, i), this.A00, this.A01);
        }
        objArr[i] = tVx;
        return this;
    }

    private final boolean A07(TVx tVx) {
        if (this != tVx) {
            if (this.A01 == tVx.A01 && this.A00 == tVx.A00) {
                Object[] objArr = this.A02;
                int length = objArr.length;
                for (int i = 0; i < length; i++) {
                    if (objArr[i] == tVx.A02[i]) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int A08(int i) {
        return (this.A02.length - 1) - Integer.bitCount((i - 1) & this.A01);
    }

    public final Object A09(int i, int i2, Object obj) {
        int iA01;
        Object[] objArr;
        int i3 = 1 << ((i >> i2) & 31);
        int i4 = this.A00;
        if (AnonymousClass001.A1N(i3 & i4)) {
            iA01 = AbstractC56224RyX.A08(i3, i4);
            if (!AbstractC56224RyX.A1U(obj, this.A02, iA01)) {
                return null;
            }
            objArr = this.A02;
        } else {
            if ((this.A01 & i3) == 0) {
                return null;
            }
            TVx tVxA0A = A0A(A08(i3));
            if (i2 != 30) {
                return tVxA0A.A09(i, i2 + 5, obj);
            }
            iA01 = tVxA0A.A01(obj);
            if (iA01 == -1) {
                return null;
            }
            objArr = tVxA0A.A02;
        }
        return objArr[iA01 + 1];
    }

    public final TVx A0A(int i) {
        Object obj = this.A02[i];
        C24750yX.A0K(obj, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (TVx) obj;
    }

    public final TVx A0B(Object obj, Object obj2, U02 u02, int i, int i2) {
        C57731SuC c57731SuC;
        Object[] objArr;
        int i3;
        int i4;
        TVx tVxA0B;
        Object[] objArrA1a;
        int i5 = 1 << ((i >> i2) & 31);
        int i6 = this.A00;
        if ((i5 & i6) != 0) {
            int iA08 = AbstractC56224RyX.A08(i5, i6);
            if (AbstractC56224RyX.A1U(obj, this.A02, iA08)) {
                Object[] objArr2 = this.A02;
                int i7 = iA08 + 1;
                Object obj3 = objArr2[i7];
                u02.A02 = obj3;
                if (obj3 != obj2) {
                    if (this.A03 != u02.A05) {
                        u02.A00++;
                        return new TVx(u02.A05, AbstractC56224RyX.A1a(obj2, objArr2, objArr2.length, i7), this.A00, this.A01);
                    }
                    objArr2[i7] = obj2;
                }
                return this;
            }
            u02.A05(u02.size() + 1);
            c57731SuC = u02.A05;
            C57731SuC c57731SuC2 = this.A03;
            Object obj4 = this.A02[iA08];
            TVx tVxA02 = A02(obj4, this.A02[iA08 + 1], obj, obj2, c57731SuC, AbstractC56224RyX.A0C(obj4), i, i2 + 5);
            int iA082 = A08(i5) + 1;
            Object[] objArr3 = this.A02;
            int i8 = iA082 - 2;
            int length = objArr3.length;
            objArr = new Object[(length - 2) + 1];
            AbstractC56224RyX.A1Q(objArr3, objArr, iA08, iA082);
            objArr[i8] = tVxA02;
            C14O.A0P(objArr3, objArr, i8 + 1, iA082, length);
            if (c57731SuC2 != c57731SuC) {
                i3 = this.A00 ^ i5;
                i4 = i5 | this.A01;
                return new TVx(c57731SuC, objArr, i3, i4);
            }
            this.A02 = objArr;
            this.A00 ^= i5;
            this.A01 |= i5;
            return this;
        }
        if ((this.A01 & i5) == 0) {
            u02.A05(u02.size() + 1);
            c57731SuC = u02.A05;
            int iA083 = AbstractC56224RyX.A08(i5, this.A00);
            C57731SuC c57731SuC3 = this.A03;
            Object[] objArr4 = this.A02;
            int length2 = objArr4.length;
            int i9 = length2 + 2;
            if (c57731SuC3 == c57731SuC) {
                Object[] objArr5 = new Object[i9];
                C14O.A0P(objArr4, objArr5, 0, 0, iA083);
                C14O.A0P(objArr4, objArr5, iA083 + 2, iA083, length2);
                objArr5[iA083] = obj;
                objArr5[iA083 + 1] = obj2;
                this.A02 = objArr5;
                this.A00 = i5 | this.A00;
                return this;
            }
            objArr = new Object[i9];
            C14O.A0P(objArr4, objArr, 0, 0, iA083);
            C14O.A0P(objArr4, objArr, iA083 + 2, iA083, length2);
            objArr[iA083] = obj;
            objArr[iA083 + 1] = obj2;
            i3 = i5 | this.A00;
            i4 = this.A01;
            return new TVx(c57731SuC, objArr, i3, i4);
        }
        int iA084 = A08(i5);
        TVx tVxA0A = A0A(iA084);
        if (i2 == 30) {
            int iA01 = tVxA0A.A01(obj);
            if (iA01 != -1) {
                Object[] objArr6 = tVxA0A.A02;
                int i10 = iA01 + 1;
                u02.A02 = objArr6[i10];
                if (tVxA0A.A03 == u02.A05) {
                    objArr6[i10] = obj2;
                    tVxA0B = tVxA0A;
                } else {
                    u02.A00++;
                    objArrA1a = AbstractC56224RyX.A1a(obj2, objArr6, objArr6.length, i10);
                }
            } else {
                u02.A05(u02.size() + 1);
                Object[] objArr7 = tVxA0A.A02;
                int length3 = objArr7.length;
                objArrA1a = new Object[length3 + 2];
                C14O.A0P(objArr7, objArrA1a, 0, 0, 0);
                C14O.A0P(objArr7, objArrA1a, 2, 0, length3);
                objArrA1a[0] = obj;
                objArrA1a[1] = obj2;
            }
            tVxA0B = new TVx(u02.A05, objArrA1a, 0, 0);
        } else {
            tVxA0B = tVxA0A.A0B(obj, obj2, u02, i, i2 + 5);
        }
        if (tVxA0A != tVxA0B) {
            return A06(tVxA0B, u02.A05, iA084);
        }
        return this;
    }

    public final TVx A0C(Object obj, Object obj2, U02 u02, int i, int i2) {
        TVx tVxA0C;
        int i3 = 1 << ((i >> i2) & 31);
        int i4 = this.A00;
        if ((i3 & i4) != 0) {
            int iA08 = AbstractC56224RyX.A08(i3, i4);
            if (AbstractC56224RyX.A1U(obj, this.A02, iA08) && AbstractC56224RyX.A1U(obj2, this.A02, iA08 + 1)) {
                return A04(u02, iA08, i3);
            }
        } else if ((this.A01 & i3) != 0) {
            int iA082 = A08(i3);
            TVx tVxA0A = A0A(iA082);
            if (i2 == 30) {
                int iA01 = tVxA0A.A01(obj);
                tVxA0C = (iA01 == -1 || !AbstractC56224RyX.A1U(obj2, tVxA0A.A02, iA01 + 1)) ? tVxA0A : tVxA0A.A03(u02, iA01);
            } else {
                tVxA0C = tVxA0A.A0C(obj, obj2, u02, i, i2 + 5);
            }
            return A05(tVxA0A, tVxA0C, u02.A05, iA082, i3);
        }
        return this;
    }

    public final TVx A0D(Object obj, U02 u02, int i, int i2) {
        TVx tVxA0D;
        int i3 = 1 << ((i >> i2) & 31);
        int i4 = this.A00;
        if ((i3 & i4) != 0) {
            int iA08 = AbstractC56224RyX.A08(i3, i4);
            if (AbstractC56224RyX.A1U(obj, this.A02, iA08)) {
                return A04(u02, iA08, i3);
            }
        } else if ((this.A01 & i3) != 0) {
            int iA082 = A08(i3);
            TVx tVxA0A = A0A(iA082);
            if (i2 == 30) {
                int iA01 = tVxA0A.A01(obj);
                tVxA0D = iA01 != -1 ? tVxA0A.A03(u02, iA01) : tVxA0A;
            } else {
                tVxA0D = tVxA0A.A0D(obj, u02, i, i2 + 5);
            }
            return A05(tVxA0A, tVxA0D, u02.A05, iA082, i3);
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x0170 A[PHI: r9
      0x0170: PHI (r9v22 X.TVx) = (r9v20 X.TVx), (r9v26 X.TVx) binds: [B:163:0x0129, B:171:0x016e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TVx A0E(U02 u02, TVx tVx, TGR tgr, int i) {
        TVx tVxA02;
        C24750yX.A0G(tVx, 0);
        if (this == tVx) {
            tgr.A00 += A00();
        } else if (i > 30) {
            C57731SuC c57731SuC = u02.A05;
            Object[] objArr = this.A02;
            Object[] objArrA1b = AbstractC56224RyX.A1b(objArr, objArr.length + tVx.A02.length);
            int length = this.A02.length;
            C09710Mg c09710MgA13 = AbstractC56225RyY.A13(tVx.A02.length);
            int i2 = c09710MgA13.A00;
            int i3 = c09710MgA13.A01;
            int i4 = c09710MgA13.A02;
            if (i4 <= 0 ? !(i4 >= 0 || i3 > i2) : i2 <= i3) {
                while (true) {
                    if (A01(tVx.A02[i2]) != -1) {
                        tgr.A00++;
                    } else {
                        Object[] objArr2 = tVx.A02;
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
                return length != tVx.A02.length ? length == objArrA1b.length ? new TVx(c57731SuC, objArrA1b, 0, 0) : new TVx(c57731SuC, AbstractC56224RyX.A1b(objArrA1b, length), 0, 0) : tVx;
            }
        } else {
            int i5 = this.A01 | tVx.A01;
            int i6 = this.A00;
            int i7 = tVx.A00;
            int i8 = (i6 ^ i7) & (i5 ^ (-1));
            int i9 = i6 & i7;
            while (i9 != 0) {
                int iLowestOneBit = Integer.lowestOneBit(i9);
                int i10 = iLowestOneBit - 1;
                if (AbstractC56224RyX.A1U(this.A02[Integer.bitCount(this.A00 & i10) * 2], tVx.A02, Integer.bitCount(i10 & tVx.A00) * 2)) {
                    i8 |= iLowestOneBit;
                } else {
                    i5 |= iLowestOneBit;
                }
                i9 ^= iLowestOneBit;
            }
            if ((i5 & i8) != 0) {
                throw C18N.A0k();
            }
            TVx tVx2 = (C24750yX.areEqual(this.A03, u02.A05) && this.A00 == i8 && this.A01 == i5) ? this : new TVx(null, new Object[(Integer.bitCount(i8) * 2) + Integer.bitCount(i5)], i8, i5);
            int i11 = 0;
            int i12 = 0;
            while (i5 != 0) {
                int iLowestOneBit2 = Integer.lowestOneBit(i5);
                Object[] objArr3 = tVx2.A02;
                int length2 = (objArr3.length - 1) - i12;
                if (AnonymousClass001.A1N(this.A01 & iLowestOneBit2)) {
                    tVxA02 = A0A(A08(iLowestOneBit2));
                    if ((tVx.A01 & iLowestOneBit2) != 0) {
                        tVxA02 = tVxA02.A0E(u02, tVx.A0A(tVx.A08(iLowestOneBit2)), tgr, i + 5);
                    } else {
                        int i13 = tVx.A00;
                        if ((iLowestOneBit2 & i13) != 0) {
                            int iA08 = AbstractC56224RyX.A08(iLowestOneBit2, i13);
                            Object[] objArr4 = tVx.A02;
                            Object obj = objArr4[iA08];
                            Object obj2 = objArr4[iA08 + 1];
                            int size = u02.size();
                            tVxA02 = tVxA02.A0B(obj, obj2, u02, obj != null ? obj.hashCode() : 0, i + 5);
                            if (u02.size() == size) {
                                tgr.A00++;
                            }
                        }
                    }
                } else if ((tVx.A01 & iLowestOneBit2) != 0) {
                    tVxA02 = tVx.A0A(tVx.A08(iLowestOneBit2));
                    int i14 = this.A00;
                    if ((iLowestOneBit2 & i14) != 0) {
                        int iA082 = AbstractC56224RyX.A08(iLowestOneBit2, i14);
                        Object obj3 = this.A02[iA082];
                        int i15 = i + 5;
                        if (!tVxA02.A0F(obj3, AnonymousClass001.A03(obj3), i15)) {
                            tVxA02 = tVxA02.A0B(obj3, this.A02[iA082 + 1], u02, AbstractC56224RyX.A0C(obj3), i15);
                        }
                    }
                } else {
                    int i16 = iLowestOneBit2 - 1;
                    int iBitCount = Integer.bitCount(this.A00 & i16) * 2;
                    Object[] objArr5 = this.A02;
                    Object obj4 = objArr5[iBitCount];
                    Object obj5 = objArr5[iBitCount + 1];
                    int iBitCount2 = Integer.bitCount(i16 & tVx.A00) * 2;
                    Object[] objArr6 = tVx.A02;
                    Object obj6 = objArr6[iBitCount2];
                    tVxA02 = A02(obj4, obj5, obj6, objArr6[iBitCount2 + 1], u02.A05, AbstractC56224RyX.A0C(obj4), obj6 != null ? obj6.hashCode() : 0, i + 5);
                }
                objArr3[length2] = tVxA02;
                i12++;
                i5 ^= iLowestOneBit2;
            }
            while (i8 != 0) {
                int iLowestOneBit3 = Integer.lowestOneBit(i8);
                int i17 = i11 * 2;
                int i18 = tVx.A00;
                if ((iLowestOneBit3 & i18) != 0) {
                    int iA083 = AbstractC56224RyX.A08(iLowestOneBit3, i18);
                    Object[] objArr7 = tVx2.A02;
                    Object[] objArr8 = tVx.A02;
                    AbstractC56225RyY.A1J(objArr8[iA083], objArr7, objArr8, i17, iA083);
                    if ((this.A00 & iLowestOneBit3) != 0) {
                        tgr.A00++;
                    }
                } else {
                    int iA084 = AbstractC56224RyX.A08(iLowestOneBit3, this.A00);
                    Object[] objArr9 = tVx2.A02;
                    Object[] objArr10 = this.A02;
                    AbstractC56225RyY.A1J(objArr10[iA084], objArr9, objArr10, i17, iA084);
                }
                i11++;
                i8 ^= iLowestOneBit3;
            }
            if (!A07(tVx2)) {
                return tVx.A07(tVx2) ? tVx : tVx2;
            }
        }
        return this;
    }

    public final boolean A0F(Object obj, int i, int i2) {
        int i3 = 1 << ((i >> i2) & 31);
        int i4 = this.A00;
        if ((i3 & i4) != 0) {
            return AbstractC56224RyX.A1U(obj, this.A02, AbstractC56224RyX.A08(i3, i4));
        }
        if ((this.A01 & i3) == 0) {
            return false;
        }
        TVx tVxA0A = A0A(A08(i3));
        return i2 == 30 ? tVxA0A.A01(obj) != -1 : tVxA0A.A0F(obj, i, i2 + 5);
    }

    public final boolean A0G(Function2 function2, TVx tVx) {
        int i;
        boolean zA0Q = C24750yX.A0Q(0, tVx, function2);
        if (this != tVx) {
            int i2 = this.A00;
            if (i2 == tVx.A00 && (i = this.A01) == tVx.A01) {
                if (i2 == 0 && i == 0) {
                    int length = this.A02.length;
                    if (length == tVx.A02.length) {
                        Iterable iterableA08 = AbstractC066207a.A08(AbstractC066207a.A09(0, length), 2);
                        if (!(iterableA08 instanceof Collection) || !((Collection) iterableA08).isEmpty()) {
                            Iterator it = iterableA08.iterator();
                            while (it.hasNext()) {
                                int iA00 = ((AbstractC09700Me) it).A00();
                                Object[] objArr = tVx.A02;
                                Object obj = objArr[iA00];
                                Object obj2 = objArr[iA00 + 1];
                                int iA01 = A01(obj);
                                if (iA01 == -1 || !AnonymousClass001.A1U(function2.invoke(this.A02[iA01 + 1], obj2))) {
                                    return false;
                                }
                            }
                        }
                    }
                } else {
                    int iBitCount = Integer.bitCount(i2) * 2;
                    C09710Mg c09710MgA08 = AbstractC066207a.A08(AbstractC066207a.A09(0, iBitCount), 2);
                    int i3 = c09710MgA08.A00;
                    int i4 = c09710MgA08.A01;
                    int i5 = c09710MgA08.A02;
                    if (i5 <= 0 ? !(i5 >= 0 || i4 > i3) : i3 <= i4) {
                        while (AbstractC56224RyX.A1U(this.A02[i3], tVx.A02, i3)) {
                            int i6 = i3 + 1;
                            if (!AnonymousClass001.A1U(function2.invoke(this.A02[i6], tVx.A02[i6]))) {
                                break;
                            }
                            if (i3 != i4) {
                                i3 += i5;
                            }
                        }
                    }
                    int length2 = this.A02.length;
                    while (iBitCount < length2) {
                        if (A0A(iBitCount).A0G(function2, tVx.A0A(iBitCount))) {
                            iBitCount++;
                        }
                    }
                }
            }
            return false;
        }
        return zA0Q;
    }
}
