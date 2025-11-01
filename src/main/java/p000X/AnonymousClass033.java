package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;

/* renamed from: X.033 */
/* loaded from: classes.dex */
public final class AnonymousClass033 implements Cloneable {
    public /* synthetic */ int A00;
    public /* synthetic */ boolean A01;
    public /* synthetic */ long[] A02;
    public /* synthetic */ Object[] A03;

    public long A03(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.A00)) {
            THX.A00(AbstractC10760Rg.A0V("Expected index to be within 0..size()-1, but was ", i));
            throw C0RU.createAndThrow();
        }
        if (this.A01) {
            long[] jArr = this.A02;
            Object[] objArr = this.A03;
            int i3 = 0;
            int i4 = 0;
            do {
                Object obj = objArr[i3];
                if (obj != C0CR.A00) {
                    A00(obj, jArr, objArr, i3, i4);
                    i4++;
                }
                i3++;
            } while (i3 < i2);
            this.A01 = false;
            this.A00 = i4;
        }
        return this.A02[i];
    }

    public Object A05(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.A00)) {
            THX.A00(AbstractC10760Rg.A0V("Expected index to be within 0..size()-1, but was ", i));
            throw C0RU.createAndThrow();
        }
        if (this.A01) {
            long[] jArr = this.A02;
            Object[] objArr = this.A03;
            int i3 = 0;
            int i4 = 0;
            do {
                Object obj = objArr[i3];
                if (obj != C0CR.A00) {
                    if (i3 != i4) {
                        jArr[i4] = jArr[i3];
                        objArr[i4] = obj;
                        objArr[i3] = null;
                    }
                    i4++;
                }
                i3++;
            } while (i3 < i2);
            this.A01 = false;
            this.A00 = i4;
        }
        return this.A03[i];
    }

    public void A0A(int i, Object obj) {
        int i2;
        if (i < 0 || i >= (i2 = this.A00)) {
            THX.A00(AbstractC10760Rg.A0V("Expected index to be within 0..size()-1, but was ", i));
            throw C0RU.createAndThrow();
        }
        if (this.A01) {
            long[] jArr = this.A02;
            Object[] objArr = this.A03;
            int i3 = 0;
            int i4 = 0;
            do {
                Object obj2 = objArr[i3];
                if (obj2 != C0CR.A00) {
                    A00(obj2, jArr, objArr, i3, i4);
                    i4++;
                }
                i3++;
            } while (i3 < i2);
            this.A01 = false;
            this.A00 = i4;
        }
        this.A03[i] = obj;
    }

    @NeverInline
    public static void A00(Object obj, long[] jArr, Object[] objArr, int i, int i2) {
        if (i != i2) {
            jArr[i2] = jArr[i];
            objArr[i2] = obj;
            objArr[i] = null;
        }
    }

    public int A01() {
        if (this.A01) {
            int i = this.A00;
            long[] jArr = this.A02;
            Object[] objArr = this.A03;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != C0CR.A00) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.A01 = false;
            this.A00 = i2;
        }
        return this.A00;
    }

    public int A02(long j) {
        if (this.A01) {
            int i = this.A00;
            long[] jArr = this.A02;
            Object[] objArr = this.A03;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != C0CR.A00) {
                    A00(obj, jArr, objArr, i3, i2);
                    i2++;
                }
            }
            this.A01 = false;
            this.A00 = i2;
        }
        return AbstractC10900Sa.A01(this.A02, this.A00, j);
    }

    public Object A06(long j) {
        Object obj;
        int iA01 = AbstractC10900Sa.A01(this.A02, this.A00, j);
        if (iA01 < 0 || (obj = this.A03[iA01]) == C0CR.A00) {
            return null;
        }
        return obj;
    }

    public Object A07(Object obj, long j) {
        Object obj2;
        int iA01 = AbstractC10900Sa.A01(this.A02, this.A00, j);
        return (iA01 < 0 || (obj2 = this.A03[iA01]) == C0CR.A00) ? obj : obj2;
    }

    public void A08() {
        int i = this.A00;
        Object[] objArr = this.A03;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.A00 = 0;
        this.A01 = false;
    }

    @NeverInline
    public void A09(int i) {
        Object[] objArr = this.A03;
        Object obj = objArr[i];
        Object obj2 = C0CR.A00;
        if (obj != obj2) {
            objArr[i] = obj2;
            this.A01 = true;
        }
    }

    public void A0B(long j) {
        int iA01 = AbstractC10900Sa.A01(this.A02, this.A00, j);
        if (iA01 >= 0) {
            Object[] objArr = this.A03;
            Object obj = objArr[iA01];
            Object obj2 = C0CR.A00;
            if (obj != obj2) {
                objArr[iA01] = obj2;
                this.A01 = true;
            }
        }
    }

    public void A0C(long j, Object obj) {
        int i;
        int i2 = this.A00;
        if (i2 != 0 && j <= this.A02[i2 - 1]) {
            A0D(j, obj);
            return;
        }
        if (this.A01) {
            long[] jArr = this.A02;
            if (i2 >= jArr.length) {
                Object[] objArr = this.A03;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj2 = objArr[i4];
                    if (obj2 != C0CR.A00) {
                        A00(obj2, jArr, objArr, i4, i3);
                        i3++;
                    }
                }
                this.A01 = false;
                this.A00 = i3;
                i2 = i3;
            }
        }
        long[] jArr2 = this.A02;
        if (i2 >= jArr2.length) {
            int i5 = (i2 + 1) * 8;
            int i6 = 4;
            while (true) {
                i = (1 << i6) - 12;
                if (i5 <= i) {
                    break;
                }
                i6++;
                if (i6 >= 32) {
                    i = i5;
                    break;
                }
            }
            int i7 = i / 8;
            long[] jArrCopyOf = Arrays.copyOf(jArr2, i7);
            C24750yX.A0C(jArrCopyOf);
            this.A02 = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.A03, i7);
            C24750yX.A0C(objArrCopyOf);
            this.A03 = objArrCopyOf;
        }
        this.A02[i2] = j;
        this.A03[i2] = obj;
        this.A00 = i2 + 1;
    }

    public void A0D(long j, Object obj) {
        int i;
        int iA01 = AbstractC10900Sa.A01(this.A02, this.A00, j);
        if (iA01 < 0) {
            iA01 ^= -1;
            int i2 = this.A00;
            if (iA01 >= i2 || this.A03[iA01] != C0CR.A00) {
                if (this.A01) {
                    long[] jArr = this.A02;
                    if (i2 >= jArr.length) {
                        Object[] objArr = this.A03;
                        int i3 = 0;
                        for (int i4 = 0; i4 < i2; i4++) {
                            Object obj2 = objArr[i4];
                            if (obj2 != C0CR.A00) {
                                if (i4 != i3) {
                                    jArr[i3] = jArr[i4];
                                    objArr[i3] = obj2;
                                    objArr[i4] = null;
                                }
                                i3++;
                            }
                        }
                        this.A01 = false;
                        this.A00 = i3;
                        iA01 = AbstractC10900Sa.A01(jArr, i3, j) ^ (-1);
                    }
                }
                int i5 = this.A00;
                long[] jArr2 = this.A02;
                if (i5 >= jArr2.length) {
                    int i6 = (i5 + 1) * 8;
                    int i7 = 4;
                    while (true) {
                        i = (1 << i7) - 12;
                        if (i6 <= i) {
                            break;
                        }
                        i7++;
                        if (i7 >= 32) {
                            i = i6;
                            break;
                        }
                    }
                    int i8 = i / 8;
                    long[] jArrCopyOf = Arrays.copyOf(jArr2, i8);
                    C24750yX.A0C(jArrCopyOf);
                    this.A02 = jArrCopyOf;
                    Object[] objArrCopyOf = Arrays.copyOf(this.A03, i8);
                    C24750yX.A0C(objArrCopyOf);
                    this.A03 = objArrCopyOf;
                }
                int i9 = this.A00;
                if (i9 - iA01 != 0) {
                    long[] jArr3 = this.A02;
                    int i10 = iA01 + 1;
                    C24750yX.A0G(jArr3, 0);
                    System.arraycopy(jArr3, iA01, jArr3, i10, i9 - iA01);
                    Object[] objArr2 = this.A03;
                    C14O.A0P(objArr2, objArr2, i10, iA01, this.A00);
                }
                this.A02[iA01] = j;
                this.A03[iA01] = obj;
                this.A00++;
                return;
            }
            this.A02[iA01] = j;
        }
        this.A03[iA01] = obj;
    }

    public AnonymousClass033(int i) {
        int i2;
        Object[] objArr;
        if (i == 0) {
            this.A02 = AbstractC10900Sa.A01;
            objArr = AbstractC10900Sa.A02;
        } else {
            int i3 = i * 8;
            int i4 = 4;
            while (true) {
                i2 = (1 << i4) - 12;
                if (i3 <= i2) {
                    break;
                }
                i4++;
                if (i4 >= 32) {
                    i2 = i3;
                    break;
                }
            }
            int i5 = i2 / 8;
            this.A02 = new long[i5];
            objArr = new Object[i5];
        }
        this.A03 = objArr;
    }

    /* renamed from: A04 */
    public AnonymousClass033 clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        C24750yX.A0K(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        AnonymousClass033 anonymousClass033 = (AnonymousClass033) objClone;
        anonymousClass033.A02 = (long[]) this.A02.clone();
        anonymousClass033.A03 = (Object[]) this.A03.clone();
        return anonymousClass033;
    }

    public String toString() {
        if (A01() <= 0) {
            return "{}";
        }
        int i = this.A00;
        StringBuilder sbA0l = AnonymousClass001.A0l(i * 28);
        sbA0l.append('{');
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                AnonymousClass001.A1G(sbA0l);
            }
            sbA0l.append(A03(i2));
            sbA0l.append('=');
            Object objA05 = A05(i2);
            if (objA05 != sbA0l) {
                sbA0l.append(objA05);
            } else {
                sbA0l.append("(this Map)");
            }
        }
        String strA0f = AnonymousClass001.A0f(sbA0l);
        C24750yX.A0C(strA0f);
        return strA0f;
    }

    public AnonymousClass033() {
        this(10);
    }
}
