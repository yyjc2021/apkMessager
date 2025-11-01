package p000X;

import com.facebook.media.attachment.Kaleidoscope;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class TWI {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public C56373S3s A0C;
    public C56373S3s A0D;
    public TH6 A0E;
    public TH6 A0F;
    public TH6 A0G;
    public TsZ A0H;
    public ArrayList A0I;
    public HashMap A0J;
    public boolean A0K;
    public int[] A0L;
    public Object[] A0M;
    public C56372S3r A0N;

    public static final int A00(C56372S3r c56372S3r) {
        int iA01;
        int iA012 = c56372S3r.A01(0);
        while (c56372S3r.A00 != 0 && c56372S3r.A01(0) == iA012) {
            int i = c56372S3r.A00;
            if (i == 0) {
                throw new NoSuchElementException("IntList is empty.");
            }
            c56372S3r.A04(0, c56372S3r.A01[i - 1]);
            c56372S3r.A03(c56372S3r.A00 - 1);
            int i2 = c56372S3r.A00;
            int i3 = i2 >>> 1;
            int i4 = 0;
            while (i4 < i3) {
                int iA013 = c56372S3r.A01(i4);
                int i5 = (i4 + 1) * 2;
                int i6 = i5 - 1;
                int iA014 = c56372S3r.A01(i6);
                if (i5 >= i2 || (iA01 = c56372S3r.A01(i5)) <= iA014) {
                    if (iA014 > iA013) {
                        c56372S3r.A04(i4, iA014);
                        c56372S3r.A04(i6, iA013);
                        i4 = i6;
                    }
                } else if (iA01 > iA013) {
                    c56372S3r.A04(i4, iA01);
                    c56372S3r.A04(i5, iA013);
                    i4 = i5;
                }
            }
        }
        return iA012;
    }

    public static int A01(TWI twi) {
        return (twi.A0L.length / 5) - twi.A04;
    }

    public static final int A02(TWI twi, int i) {
        return i + (twi.A09 * (i < twi.A0B ? 0 : 1));
    }

    public static final int A03(TWI twi, int i) {
        return i + (twi.A04 * (i < twi.A05 ? 0 : 1));
    }

    public static int A04(TWI twi, int[] iArr, int i) {
        return A05(twi, iArr, A03(twi, i));
    }

    public static final int A05(TWI twi, int[] iArr, int i) {
        if (i >= twi.A0L.length / 5) {
            return twi.A0M.length - twi.A09;
        }
        int i2 = iArr[(i * 5) + 4];
        return i2 < 0 ? (twi.A0M.length - twi.A09) + i2 + 1 : i2;
    }

    public static final int A06(TWI twi, int[] iArr, int i) {
        int i2 = iArr[(A03(twi, i) * 5) + 2];
        return i2 > -2 ? i2 : A01(twi) + i2 + 2;
    }

    public static final int A07(TWI twi, int[] iArr, int i) {
        if (i >= twi.A0L.length / 5) {
            return twi.A0M.length - twi.A09;
        }
        int iA06 = AbstractC56226RyZ.A06(i * 5, iArr);
        return iA06 < 0 ? (twi.A0M.length - twi.A09) + iA06 + 1 : iA06;
    }

    public static final void A08(C56372S3r c56372S3r, int i) {
        if (c56372S3r.A00 == 0 || !(c56372S3r.A01(0) == i || c56372S3r.A01(c56372S3r.A00 - 1) == i)) {
            int i2 = c56372S3r.A00;
            c56372S3r.A02(i);
            while (i2 > 0) {
                int i3 = ((i2 + 1) >>> 1) - 1;
                int iA01 = c56372S3r.A01(i3);
                if (i <= iA01) {
                    break;
                }
                c56372S3r.A04(i2, iA01);
                i2 = i3;
            }
            c56372S3r.A04(i2, i);
        }
    }

    public static final void A09(TWI twi) {
        int i;
        C56372S3r c56372S3r = twi.A0N;
        if (c56372S3r != null) {
            while (c56372S3r.A00 != 0) {
                int iA00 = A00(c56372S3r);
                int iA03 = A03(twi, iA00);
                int i2 = iA00 + 1;
                int[] iArr = twi.A0L;
                int i3 = iA00 + iArr[(iA03 * 5) + 3];
                while (true) {
                    if (i2 >= i3) {
                        i = 0;
                        break;
                    }
                    i = 1;
                    if ((iArr[(A03(twi, i2) * 5) + 1] & 201326592) != 0) {
                        break;
                    } else {
                        i2 += iArr[(A03(twi, i2) * 5) + 3];
                    }
                }
                int i4 = (iA03 * 5) + 1;
                int i5 = iArr[i4];
                if (((67108864 & i5) == 0 ? 0 : 1) != i) {
                    iArr[i4] = (i << 26) | (i5 & (-67108865));
                    int iA06 = A06(twi, iArr, iA00);
                    if (iA06 >= 0) {
                        A08(c56372S3r, iA06);
                    }
                }
            }
        }
    }

    public static /* synthetic */ void A0A(TWI twi) {
        int i = twi.A08;
        int iA03 = A03(twi, i);
        int[] iArr = twi.A0L;
        int i2 = (iA03 * 5) + 1;
        int i3 = iArr[i2];
        if ((i3 & 134217728) == 0) {
            int i4 = 134217728 | (i3 & (-134217729));
            iArr[i2] = i4;
            if ((i4 & 67108864) == 0) {
                A0D(twi, A06(twi, iArr, i));
            }
        }
    }

    public static final void A0B(TWI twi, int i) {
        if (i > 0) {
            int i2 = twi.A00;
            A0C(twi, i2);
            int i3 = twi.A05;
            int i4 = twi.A04;
            int[] iArr = twi.A0L;
            int length = iArr.length / 5;
            int i5 = length - i4;
            if (i4 < i) {
                int iMax = Math.max(Math.max(length * 2, i5 + i), 32);
                int[] iArr2 = new int[iMax * 5];
                int i6 = iMax - i5;
                C14O.A0N(iArr, iArr2, 0, 0, i3 * 5);
                C14O.A0N(iArr, iArr2, (i3 + i6) * 5, (i4 + i3) * 5, length * 5);
                twi.A0L = iArr2;
                iArr = iArr2;
                i4 = i6;
            }
            int i7 = twi.A01;
            if (i7 >= i3) {
                twi.A01 = i7 + i;
            }
            int i8 = i3 + i;
            twi.A05 = i8;
            twi.A04 = i4 - i;
            int iA04 = i5 > 0 ? A04(twi, iArr, i2 + i) : 0;
            int i9 = twi.A0A;
            int i10 = i9 >= i3 ? twi.A0B : 0;
            int i11 = twi.A09;
            int length2 = twi.A0M.length;
            if (iA04 > i10) {
                iA04 = -(((length2 - i11) - iA04) + 1);
            }
            for (int i12 = i3; i12 < i8; i12++) {
                iArr[(i12 * 5) + 4] = iA04;
            }
            if (i9 >= i3) {
                twi.A0A = i9 + i;
            }
        }
    }

    public static final void A0C(TWI twi, int i) {
        C57296Skj c57296Skj;
        int i2;
        C57296Skj c57296Skj2;
        int i3;
        int i4;
        int i5 = twi.A04;
        int i6 = twi.A05;
        if (i6 != i) {
            if (!twi.A0I.isEmpty()) {
                int length = (twi.A0L.length / 5) - twi.A04;
                ArrayList arrayList = twi.A0I;
                if (i6 < i) {
                    int iA00 = AbstractC57374SmE.A00(arrayList, i6, length);
                    if (iA00 < 0) {
                        iA00 = -(iA00 + 1);
                    }
                    while (iA00 < arrayList.size() && (i3 = (c57296Skj2 = (C57296Skj) arrayList.get(iA00)).A00) < 0 && (i4 = i3 + length) < i) {
                        c57296Skj2.A00 = i4;
                        iA00++;
                    }
                } else {
                    int iA002 = AbstractC57374SmE.A00(arrayList, i, length);
                    if (iA002 < 0) {
                        iA002 = -(iA002 + 1);
                    }
                    while (iA002 < arrayList.size() && (i2 = (c57296Skj = (C57296Skj) arrayList.get(iA002)).A00) >= 0) {
                        c57296Skj.A00 = -(length - i2);
                        iA002++;
                    }
                }
            }
            if (i5 > 0) {
                int[] iArr = twi.A0L;
                int i7 = i * 5;
                int i8 = i5 * 5;
                int i9 = i6 * 5;
                if (i < i6) {
                    C14O.A0N(iArr, iArr, i8 + i7, i7, i9);
                } else {
                    C14O.A0N(iArr, iArr, i9, i9 + i8, i7 + i8);
                }
            }
            if (i < i6) {
                i6 = i + i5;
            }
            int[] iArr2 = twi.A0L;
            int length2 = iArr2.length / 5;
            if (i6 >= length2) {
                AbstractC11020Sm.A0H("Check failed");
                throw C0RU.createAndThrow();
            }
            while (i6 < length2) {
                int i10 = iArr2[(i6 * 5) + 2];
                int i11 = i10;
                if (i10 <= -2) {
                    i11 = (length2 - twi.A04) + i10 + 2;
                }
                if (i11 >= i) {
                    i11 = -(((length2 - twi.A04) - i11) + 2);
                }
                if (i11 != i10) {
                    iArr2[(i6 * 5) + 2] = i11;
                }
                i6++;
                if (i6 == i) {
                    i6 += i5;
                }
            }
        }
        twi.A05 = i;
    }

    public static final void A0D(TWI twi, int i) {
        if (i >= 0) {
            C56372S3r c56372S3r = twi.A0N;
            if (c56372S3r == null) {
                c56372S3r = new C56372S3r();
                c56372S3r.A01 = new int[16];
                twi.A0N = c56372S3r;
            }
            A08(c56372S3r, i);
        }
    }

    public static final void A0E(TWI twi, int i, int i2) {
        if (i > 0) {
            A0F(twi, twi.A02, i2);
            int i3 = twi.A0B;
            int i4 = twi.A09;
            if (i4 < i) {
                Object[] objArr = twi.A0M;
                int length = objArr.length;
                int i5 = length - i4;
                int iMax = Math.max(Math.max(length * 2, i5 + i), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i6 = 0; i6 < iMax; i6++) {
                    objArr2[i6] = null;
                }
                int i7 = iMax - i5;
                int i8 = i4 + i3;
                System.arraycopy(objArr, 0, objArr2, 0, i3);
                System.arraycopy(objArr, i8, objArr2, i3 + i7, length - i8);
                twi.A0M = objArr2;
                i4 = i7;
            }
            int i9 = twi.A03;
            if (i9 >= i3) {
                twi.A03 = i9 + i;
            }
            twi.A0B = i3 + i;
            twi.A09 = i4 - i;
        }
    }

    public static final void A0F(TWI twi, int i, int i2) {
        String str;
        int i3 = twi.A09;
        int i4 = twi.A0B;
        int i5 = twi.A0A;
        if (i4 != i) {
            Object[] objArr = twi.A0M;
            if (i < i4) {
                System.arraycopy(objArr, i, objArr, i + i3, i4 - i);
            } else {
                int i6 = i4 + i3;
                System.arraycopy(objArr, i6, objArr, i4, (i + i3) - i6);
            }
        }
        int[] iArr = twi.A0L;
        int length = iArr.length / 5;
        int i7 = twi.A04;
        int iA07 = AbstractC50863Ofy.A07(length, i7, i2 + 1);
        if (i5 != iA07) {
            int length2 = twi.A0M.length - i3;
            if (iA07 < i5) {
                int iA03 = A03(twi, iA07);
                int iA032 = A03(twi, i5);
                int i8 = twi.A05;
                while (iA03 < iA032) {
                    int i9 = (iA03 * 5) + 4;
                    int i10 = iArr[i9];
                    if (i10 < 0) {
                        str = "Unexpected anchor value, expected a positive anchor";
                        AbstractC11020Sm.A0H(str);
                        throw C0RU.createAndThrow();
                    }
                    iArr[i9] = -((length2 - i10) + 1);
                    iA03++;
                    if (iA03 == i8) {
                        iA03 += i7;
                    }
                }
                twi.A0A = iA07;
            } else {
                int iA033 = A03(twi, i5);
                int iA034 = A03(twi, iA07);
                while (iA033 < iA034) {
                    int i11 = iArr[(iA033 * 5) + 4];
                    if (i11 >= 0) {
                        str = "Unexpected anchor value, expected a negative anchor";
                        AbstractC11020Sm.A0H(str);
                        throw C0RU.createAndThrow();
                    }
                    iArr[(iA033 * 5) + 4] = i11 + length2 + 1;
                    iA033++;
                    if (iA033 == twi.A05) {
                        iA033 += i7;
                    }
                }
                twi.A0A = iA07;
            }
        }
        twi.A0B = i;
    }

    public static final void A0G(TWI twi, int i, int i2, int i3) {
        if (i >= twi.A05) {
            i = -((A01(twi) - i) + 2);
        }
        while (i3 < i2) {
            int[] iArr = twi.A0L;
            int iA03 = A03(twi, i3) * 5;
            iArr[iA03 + 2] = i;
            int i4 = iArr[iA03 + 3] + i3;
            A0G(twi, i3, i4, i3 + 1);
            i3 = i4;
        }
    }

    public static final void A0H(TWI twi, int i, int i2, int i3) {
        if (i2 > 0) {
            int i4 = twi.A09;
            int i5 = i + i2;
            A0F(twi, i5, i3);
            twi.A0B = i;
            twi.A09 = i4 + i2;
            C14O.A0O(twi.A0M, i, i5);
            int i6 = twi.A03;
            if (i6 >= i) {
                twi.A03 = i6 - i2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0I(TWI twi, int i, Object obj, Object obj2, boolean z) {
        int i2;
        int i3 = twi.A08;
        boolean zA1T = C18O.A1T(twi.A06);
        twi.A0F.A04(twi.A07);
        if (zA1T) {
            int i4 = twi.A00;
            int iA04 = A04(twi, twi.A0L, i4);
            A0B(twi, 1);
            twi.A02 = iA04;
            twi.A03 = iA04;
            int iA03 = A03(twi, i4);
            Object obj3 = C10950Sf.A00;
            boolean zA1X = AbstractC93744aC.A1X(obj, obj3);
            if (!z) {
                int i5 = obj2 == obj3 ? 0 : 1;
                int i6 = twi.A09;
                int i7 = twi.A0B;
                int length = twi.A0M.length;
                if (iA04 > i7) {
                    iA04 = -(((length - i6) - iA04) + 1);
                }
                if (iA04 >= 0 && twi.A0A < i4) {
                    iA04 = -(((length - i6) - iA04) + 1);
                }
                int[] iArr = twi.A0L;
                int i8 = twi.A08;
                int i9 = iA03 * 5;
                iArr[i9] = i;
                iArr[i9 + 1] = ((z ? 1 : 0) << 30) | ((zA1X ? 1 : 0) << 29) | (i5 << 28);
                iArr[i9 + 2] = i8;
                iArr[i9 + 3] = 0;
                iArr[i9 + 4] = iA04;
                int i10 = (z ? 1 : 0) + (zA1X ? 1 : 0) + i5;
                if (i10 > 0) {
                    A0E(twi, i10, i4);
                    Object[] objArr = twi.A0M;
                    int i11 = twi.A02;
                    if (z) {
                        objArr[i11] = obj2;
                        i11++;
                    }
                    if (zA1X) {
                        objArr[i11] = obj;
                        i11++;
                    }
                    if (i5 != 0) {
                        objArr[i11] = obj2;
                        i11++;
                    }
                    twi.A02 = i11;
                }
                twi.A07 = 0;
                i2 = i4 + 1;
                twi.A08 = i4;
                twi.A00 = i2;
                if (i3 >= 0) {
                    twi.A0b(i3);
                }
            }
        } else {
            twi.A0G.A04(i3);
            twi.A0E.A04(A01(twi) - twi.A01);
            int i12 = twi.A00;
            int iA032 = A03(twi, i12);
            if (!C24750yX.areEqual(obj2, C10950Sf.A00)) {
                if (z) {
                    A0J(twi, obj2, twi.A00);
                } else {
                    twi.A0g(obj2);
                }
            }
            int[] iArr2 = twi.A0L;
            twi.A02 = A07(twi, iArr2, iA032);
            twi.A03 = A04(twi, iArr2, twi.A00 + 1);
            int i13 = iA032 * 5;
            twi.A07 = iArr2[i13 + 1] & 67108863;
            twi.A08 = i12;
            twi.A00 = i12 + 1;
            i2 = i12 + iArr2[i13 + 3];
        }
        twi.A01 = i2;
    }

    public static final void A0J(TWI twi, Object obj, int i) {
        int iA03 = A03(twi, i);
        int[] iArr = twi.A0L;
        if (iA03 >= iArr.length || AbstractC56225RyY.A0G(iA03 * 5, iArr) == 0) {
            AbstractC11020Sm.A0H(AbstractC10760Rg.A0i("Updating the node of a group at ", " that was not created with as a node group", i));
            throw C0RU.createAndThrow();
        }
        twi.A0M[A02(twi, A05(twi, iArr, iA03))] = obj;
    }

    public static final boolean A0K(TWI twi, int i, int i2) {
        boolean z = false;
        if (i2 > 0) {
            ArrayList arrayList = twi.A0I;
            A0C(twi, i);
            if (!arrayList.isEmpty()) {
                HashMap map = twi.A0J;
                int i3 = i + i2;
                int length = (twi.A0L.length / 5) - twi.A04;
                ArrayList arrayList2 = twi.A0I;
                int iA00 = AbstractC57374SmE.A00(arrayList2, i3, length);
                if (iA00 < 0) {
                    iA00 = -(iA00 + 1);
                }
                if (iA00 >= arrayList2.size()) {
                    iA00--;
                }
                int i4 = iA00 + 1;
                int i5 = 0;
                while (iA00 >= 0) {
                    C57296Skj c57296Skj = (C57296Skj) twi.A0I.get(iA00);
                    int iA01 = c57296Skj.A00;
                    if (iA01 < 0) {
                        iA01 += A01(twi);
                    }
                    if (iA01 < i) {
                        break;
                    }
                    if (iA01 < i3) {
                        c57296Skj.A00 = Integer.MIN_VALUE;
                        if (map != null) {
                            map.remove(c57296Skj);
                        }
                        if (i5 == 0) {
                            i5 = iA00 + 1;
                        }
                        i4 = iA00;
                    }
                    iA00--;
                }
                if (i4 < i5) {
                    z = true;
                    twi.A0I.subList(i4, i5).clear();
                }
            }
            twi.A05 = i;
            twi.A04 += i2;
            int i6 = twi.A0A;
            if (i6 > i) {
                twi.A0A = Math.max(i, i6 - i2);
            }
            int i7 = twi.A01;
            if (i7 >= i) {
                twi.A01 = i7 - i2;
            }
            int i8 = twi.A08;
            if (i8 >= 0 && (twi.A0L[(A03(twi, i8) * 5) + 1] & 67108864) != 0) {
                A0D(twi, i8);
            }
        }
        return z;
    }

    public final int A0L() {
        return this.A00;
    }

    public final int A0M() {
        return this.A08;
    }

    public final int A0N(int i) {
        return this.A0L[A03(this, i) * 5];
    }

    public final int A0O(int i) {
        return A06(this, this.A0L, i);
    }

    public final C57296Skj A0P(int i) {
        ArrayList arrayList = this.A0I;
        int iA01 = A01(this);
        int iA00 = AbstractC57374SmE.A00(arrayList, i, iA01);
        if (iA00 >= 0) {
            return (C57296Skj) arrayList.get(iA00);
        }
        if (i > this.A05) {
            i = -(iA01 - i);
        }
        C57296Skj c57296Skj = new C57296Skj();
        c57296Skj.A00 = i;
        arrayList.add(-(iA00 + 1), c57296Skj);
        return c57296Skj;
    }

    public final Object A0Q(int i) {
        int iA02 = A02(this, i);
        Object[] objArr = this.A0M;
        Object obj = objArr[iA02];
        objArr[iA02] = C10950Sf.A00;
        return obj;
    }

    public final Object A0R(int i) {
        int iA03 = A03(this, i);
        int[] iArr = this.A0L;
        int i2 = iArr[(iA03 * 5) + 1];
        return (268435456 & i2) != 0 ? this.A0M[A05(this, iArr, iA03) + Integer.bitCount(i2 >> 29)] : C10950Sf.A00;
    }

    public final Object A0S(int i) {
        int iA03 = A03(this, i);
        int[] iArr = this.A0L;
        int i2 = iA03 * 5;
        int i3 = iArr[i2 + 1];
        if ((536870912 & i3) != 0) {
            return this.A0M[iArr[i2 + 4] + Integer.bitCount(i3 >> 30)];
        }
        return null;
    }

    public final Object A0T(int i, int i2, Object obj) {
        int iA03 = A03(this, i);
        int[] iArr = this.A0L;
        int iA07 = A07(this, iArr, iA03);
        int iA04 = A04(this, iArr, i + 1);
        int i3 = iA07 + i2;
        if (i3 < iA07 || i3 >= iA04) {
            AbstractC11020Sm.A0H(AbstractC10760Rg.A0C(i2, i, "Write to an invalid slot index ", " for group "));
            throw C0RU.createAndThrow();
        }
        int iA02 = A02(this, i3);
        Object[] objArr = this.A0M;
        Object obj2 = objArr[iA02];
        objArr[iA02] = obj;
        return obj2;
    }

    public final void A0U() {
        int i = this.A06;
        this.A06 = i + 1;
        if (i == 0) {
            this.A0E.A04(A01(this) - this.A01);
        }
    }

    public final void A0V() {
        String str;
        int i;
        TH5 th5;
        boolean zA1T = C18O.A1T(this.A06);
        int i2 = this.A00;
        int i3 = this.A01;
        int i4 = this.A08;
        int iA03 = A03(this, i4);
        int i5 = this.A07;
        int i6 = i2 - i4;
        int[] iArr = this.A0L;
        int i7 = iA03 * 5;
        int i8 = i7 + 1;
        int i9 = iArr[i8];
        boolean zA1N = AnonymousClass001.A1N(i9 & Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        if (zA1T) {
            C56373S3s c56373S3s = this.A0D;
            if (c56373S3s != null && (th5 = (TH5) c56373S3s.A02(i4)) != null) {
                Object[] objArr = th5.A01;
                int i10 = th5.A00;
                for (int i11 = 0; i11 < i10; i11++) {
                    Object obj = objArr[i11];
                    if (this.A06 > 0) {
                        A0E(this, 1, this.A08);
                    }
                    int i12 = this.A02 + 1;
                    this.A02 = i12;
                    if (i12 <= this.A03) {
                        this.A0M[A02(this, i12 - 1)] = obj;
                    } else {
                        str = "Writing to an invalid slot";
                    }
                }
                c56373S3s.A05(i4);
            }
            int[] iArr2 = this.A0L;
            iArr2[i7 + 3] = i6;
            iArr2[i8] = (iArr2[i8] & (-67108864)) | i5;
            int iA02 = this.A0F.A02();
            if (zA1N) {
                i5 = 1;
            }
            this.A07 = iA02 + i5;
            int iA06 = A06(this, iArr2, i4);
            this.A08 = iA06;
            int length = iA06 < 0 ? (iArr2.length / 5) - this.A04 : A03(this, iA06 + 1);
            int iA05 = length >= 0 ? A05(this, iArr2, length) : 0;
            this.A02 = iA05;
            this.A03 = iA05;
            return;
        }
        if (i2 == i3) {
            int i13 = i7 + 3;
            int i14 = iArr[i13];
            int i15 = i9 & 67108863;
            iArr[i13] = i6;
            iArr[i8] = (iArr[i8] & (-67108864)) | i5;
            int iA022 = this.A0G.A02();
            this.A01 = ((iArr.length / 5) - this.A04) - this.A0E.A02();
            this.A08 = iA022;
            int iA062 = A06(this, iArr, i4);
            int iA023 = this.A0F.A02();
            this.A07 = iA023;
            if (iA062 == iA022) {
                i = iA023 + (zA1N ? 0 : i5 - i15);
            } else {
                int i16 = i6 - i14;
                int i17 = i5 - i15;
                if (zA1N) {
                    i17 = 0;
                }
                if (i16 != 0 || i17 != 0) {
                    while (iA062 != 0 && iA062 != iA022 && (i17 != 0 || i16 != 0)) {
                        int iA032 = A03(this, iA062);
                        if (i16 != 0) {
                            int i18 = (iA032 * 5) + 3;
                            iArr[i18] = iArr[i18] + i16;
                        }
                        if (i17 != 0) {
                            int i19 = (iA032 * 5) + 1;
                            int i20 = iArr[i19];
                            iArr[i19] = (i20 & (-67108864)) | ((i20 & 67108863) + i17);
                        }
                        if ((iArr[(iA032 * 5) + 1] & Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING) != 0) {
                            i17 = 0;
                        }
                        iA062 = A06(this, iArr, iA062);
                    }
                }
                i = iA023 + i17;
            }
            this.A07 = i;
            return;
        }
        str = "Expected to be at the end of a group";
        AbstractC11020Sm.A0H(str);
        throw C0RU.createAndThrow();
    }

    public final void A0W() {
        int i = this.A06;
        if (i <= 0) {
            throw AnonymousClass001.A0P("Unbalanced begin/end insert");
        }
        int i2 = i - 1;
        this.A06 = i2;
        if (i2 == 0) {
            if (this.A0F.A00 == this.A0G.A00) {
                this.A01 = A01(this) - this.A0E.A02();
            } else {
                AbstractC11020Sm.A0H("startGroup/endGroup mismatch while inserting");
                throw C0RU.createAndThrow();
            }
        }
    }

    public final void A0X() {
        if (this.A06 != 0) {
            AbstractC11020Sm.A0H("Cannot remove group while inserting");
            throw C0RU.createAndThrow();
        }
        int i = this.A00;
        int i2 = this.A02;
        int[] iArr = this.A0L;
        int iA03 = A03(this, i);
        int iA05 = A05(this, iArr, iA03);
        int i3 = iA03 * 5;
        int i4 = iArr[i3 + 3] + i;
        this.A00 = i4;
        this.A02 = A04(this, iArr, i4);
        int i5 = iArr[i3 + 1];
        int i6 = (1073741824 & i5) == 0 ? i5 & 67108863 : 1;
        A0b(this.A08);
        C56372S3r c56372S3r = this.A0N;
        if (c56372S3r != null) {
            while (c56372S3r.A00 != 0) {
                if (c56372S3r.A00 != 0) {
                    if (c56372S3r.A01[0] < i) {
                        break;
                    } else {
                        A00(c56372S3r);
                    }
                } else {
                    throw new NoSuchElementException("IntList is empty.");
                }
            }
        }
        A0K(this, i, this.A00 - i);
        A0H(this, iA05, this.A02 - iA05, i - 1);
        this.A00 = i;
        this.A02 = i2;
        this.A07 -= i6;
    }

    public final void A0Y() {
        int i = this.A01;
        this.A00 = i;
        this.A02 = A04(this, this.A0L, i);
    }

    public final void A0Z() {
        TsZ tsZ = this.A0H;
        this.A0J = tsZ.A06;
        this.A0C = tsZ.A04;
    }

    public final void A0a(int i) {
        String strA0h;
        if (i < 0) {
            strA0h = "Cannot seek backwards";
        } else {
            if (this.A06 > 0) {
                throw AnonymousClass001.A0P("Cannot call seek() while inserting");
            }
            if (i == 0) {
                return;
            }
            int i2 = this.A00 + i;
            int i3 = this.A08;
            if (i2 >= i3 && i2 <= this.A01) {
                this.A00 = i2;
                int iA04 = A04(this, this.A0L, i2);
                this.A02 = iA04;
                this.A03 = iA04;
                return;
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Cannot seek outside the current group (");
            sbA0k.append(i3);
            sbA0k.append('-');
            strA0h = AbstractC36440HSv.A0h(sbA0k, this.A01);
        }
        AbstractC11020Sm.A0H(strA0h);
        throw C0RU.createAndThrow();
    }

    public final void A0b(int i) {
        int iA01;
        ArrayList arrayList;
        int iA00;
        Object obj;
        HashMap map = this.A0J;
        if (map == null || i < 0 || i >= (iA01 = A01(this)) || (iA00 = AbstractC57374SmE.A00((arrayList = this.A0I), i, iA01)) < 0 || (obj = arrayList.get(iA00)) == null) {
            return;
        }
        map.get(obj);
    }

    public final void A0c(int i, Object obj) {
        A0I(this, i, obj, C10950Sf.A00, false);
    }

    public final void A0d(int i, Object obj) {
        A0I(this, i, obj, C10950Sf.A00, true);
    }

    public final void A0e(int i, Object obj, Object obj2) {
        A0I(this, i, obj, obj2, false);
    }

    public final void A0f(Object obj) {
        if (this.A06 > 0) {
            if (this.A02 != this.A0B) {
                C56373S3s c56373S3s = this.A0D;
                if (c56373S3s == null) {
                    c56373S3s = new C56373S3s(6);
                }
                this.A0D = c56373S3s;
                int i = this.A08;
                Object objA02 = c56373S3s.A02(i);
                if (objA02 == null) {
                    objA02 = new C56376S3v(16);
                    c56373S3s.A06(i, objA02);
                }
                ((C56376S3v) objA02).A06(obj);
                return;
            }
            A0E(this, 1, this.A08);
        }
        int i2 = this.A02 + 1;
        this.A02 = i2;
        if (i2 <= this.A03) {
            this.A0M[A02(this, i2 - 1)] = obj;
        } else {
            AbstractC11020Sm.A0H("Writing to an invalid slot");
            throw C0RU.createAndThrow();
        }
    }

    public final void A0g(Object obj) {
        int iA03 = A03(this, this.A00);
        int[] iArr = this.A0L;
        int i = iArr[(iA03 * 5) + 1];
        if ((268435456 & i) != 0) {
            this.A0M[A02(this, A05(this, iArr, iA03) + Integer.bitCount(i >> 29))] = obj;
        } else {
            AbstractC11020Sm.A0H("Updating the data of a group that was not created with a data slot");
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:128:0x00f2, code lost:
    
        p000X.THX.A01("Index must be between 0 and size");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0h(Function2 function2, int i) {
        int i2;
        C57296Skj c57296Skj;
        int[] iArr = this.A0L;
        int iA06 = A06(this, iArr, i);
        int length = (iArr.length / 5) - this.A04;
        int i3 = iArr[(A03(this, i) * 5) + 3] + i;
        S1G s1g = null;
        int i4 = i;
        C56372S3r c56372S3r = null;
        loop0: while (i4 < i3) {
            int[] iArr2 = this.A0L;
            int iA04 = A04(this, iArr2, i4 + 1);
            for (int iA042 = A04(this, iArr2, i4); iA042 < iA04; iA042++) {
                Object obj = this.A0M[A02(this, iA042)];
                if ((obj instanceof TEg) && (c57296Skj = ((TEg) obj).A00) != null && c57296Skj.A01()) {
                    int iA01 = c57296Skj.A00;
                    if (iA01 < 0) {
                        iA01 += A01(this);
                    }
                    if (s1g == null) {
                        int[] iArr3 = S1T.A00;
                        s1g = new S1G(6);
                    }
                    if (c56372S3r == null) {
                        c56372S3r = new C56372S3r();
                        c56372S3r.A01 = new int[16];
                    }
                    s1g.A05(iA01);
                    c56372S3r.A02(iA01);
                    c56372S3r.A02(iA042);
                } else {
                    function2.invoke(Integer.valueOf(iA042), obj);
                }
            }
            int i5 = i4 + 1;
            int iA062 = i5 < length ? A06(this, this.A0L, i5) : -1;
            if (iA062 != i4) {
                while (true) {
                    if (c56372S3r != null && s1g != null && s1g.A06(i4)) {
                        int i6 = c56372S3r.A00;
                        int i7 = i6 / 2;
                        int i8 = 0;
                        for (int i9 = 0; i9 < i7; i9++) {
                            int i10 = i9 * 2;
                            int iA012 = c56372S3r.A01(i10);
                            if (iA012 == i4) {
                                int iA013 = c56372S3r.A01(i10 + 1);
                                function2.invoke(Integer.valueOf(iA013), this.A0M[A02(this, iA013)]);
                            } else if (i10 != i8) {
                                int i11 = i8 + 1;
                                c56372S3r.A04(i8, iA012);
                                i8 = i11 + 1;
                                c56372S3r.A04(i11, c56372S3r.A01(i10 + 1));
                            } else {
                                i8 += 2;
                            }
                        }
                        if (i8 != i6) {
                            if (i8 < 0 || i8 > (i2 = c56372S3r.A00) || i6 < 0 || i6 > i2) {
                                break loop0;
                            }
                            if (i6 < i8) {
                                THX.A00("The end index must be < start index");
                                break loop0;
                            }
                            if (i6 < i2) {
                                int[] iArr4 = c56372S3r.A01;
                                C14O.A0N(iArr4, iArr4, i8, i6, i2);
                            }
                            c56372S3r.A00 -= i6 - i8;
                        }
                    }
                    if (i4 == i || iA06 == iA062) {
                        break;
                    }
                    i4 = iA06;
                    iA06 = A06(this, this.A0L, iA06);
                }
                throw C0RU.createAndThrow();
            }
            i4 = i5;
            iA06 = iA062;
        }
    }

    public final void A0i(boolean z) {
        this.A0K = true;
        if (z && this.A0G.A00 == 0) {
            A0C(this, A01(this));
            A0F(this, this.A0M.length - this.A09, this.A05);
            int i = this.A0B;
            C14O.A0O(this.A0M, i, this.A09 + i);
            A09(this);
        }
        TsZ tsZ = this.A0H;
        int[] iArr = this.A0L;
        int i2 = this.A05;
        Object[] objArr = this.A0M;
        int i3 = this.A0B;
        ArrayList arrayList = this.A0I;
        HashMap map = this.A0J;
        C56373S3s c56373S3s = this.A0C;
        if (!tsZ.A07) {
            throw AnonymousClass001.A0L("Unexpected writer close()");
        }
        tsZ.A07 = false;
        tsZ.A08 = iArr;
        tsZ.A00 = i2;
        tsZ.A09 = objArr;
        tsZ.A02 = i3;
        tsZ.A05 = arrayList;
        tsZ.A06 = map;
        tsZ.A04 = c56373S3s;
    }

    public final boolean A0j() {
        return this.A0K;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SlotWriter(current = ");
        sbA0k.append(this.A00);
        sbA0k.append(" end=");
        sbA0k.append(this.A01);
        sbA0k.append(" size = ");
        int length = this.A0L.length / 5;
        int i = this.A04;
        sbA0k.append(length - i);
        sbA0k.append(" gap=");
        int i2 = this.A05;
        sbA0k.append(i2);
        sbA0k.append('-');
        return AbstractC36440HSv.A0h(sbA0k, i2 + i);
    }
}
