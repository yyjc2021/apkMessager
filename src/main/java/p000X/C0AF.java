package p000X;

import java.util.Arrays;

/* renamed from: X.0AF, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0AF implements Cloneable {
    public /* synthetic */ int A00;
    public /* synthetic */ boolean A01;
    public /* synthetic */ int[] A02;
    public /* synthetic */ Object[] A03;

    public int A00() {
        if (this.A01) {
            AbstractC07690Bw.A01(this);
        }
        return this.A00;
    }

    public int A01(int i) {
        if (this.A01) {
            AbstractC07690Bw.A01(this);
        }
        return AbstractC10900Sa.A00(this.A02, this.A00, i);
    }

    public int A02(int i) {
        if (this.A01) {
            AbstractC07690Bw.A01(this);
        }
        return this.A02[i];
    }

    public int A03(Object obj) {
        if (this.A01) {
            AbstractC07690Bw.A01(this);
        }
        int i = this.A00;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.A03[i2] == obj) {
                return i2;
            }
        }
        return -1;
    }

    public Object A05(int i) {
        if (this.A01) {
            AbstractC07690Bw.A01(this);
        }
        Object[] objArr = this.A03;
        if (i < objArr.length) {
            return objArr[i];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public void A06() {
        int i = this.A00;
        Object[] objArr = this.A03;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.A00 = 0;
        this.A01 = false;
    }

    public void A07(int i) {
        int iA00 = AbstractC10900Sa.A00(this.A02, this.A00, i);
        if (iA00 >= 0) {
            Object[] objArr = this.A03;
            Object obj = objArr[iA00];
            Object obj2 = AbstractC07690Bw.A00;
            if (obj != obj2) {
                objArr[iA00] = obj2;
                this.A01 = true;
            }
        }
    }

    public void A08(int i, Object obj) {
        int i2;
        int iA00 = AbstractC10900Sa.A00(this.A02, this.A00, i);
        if (iA00 < 0) {
            iA00 ^= -1;
            int i3 = this.A00;
            if (iA00 >= i3 || this.A03[iA00] != AbstractC07690Bw.A00) {
                if (this.A01) {
                    int[] iArr = this.A02;
                    if (i3 >= iArr.length) {
                        AbstractC07690Bw.A01(this);
                        iA00 = AbstractC10900Sa.A00(iArr, this.A00, i) ^ (-1);
                    }
                }
                int i4 = this.A00;
                int[] iArr2 = this.A02;
                if (i4 >= iArr2.length) {
                    int i5 = (i4 + 1) * 4;
                    int i6 = 4;
                    while (true) {
                        i2 = (1 << i6) - 12;
                        if (i5 <= i2) {
                            break;
                        }
                        i6++;
                        if (i6 >= 32) {
                            i2 = i5;
                            break;
                        }
                    }
                    int i7 = i2 / 4;
                    int[] iArrCopyOf = Arrays.copyOf(iArr2, i7);
                    C24750yX.A0C(iArrCopyOf);
                    this.A02 = iArrCopyOf;
                    Object[] objArrCopyOf = Arrays.copyOf(this.A03, i7);
                    C24750yX.A0C(objArrCopyOf);
                    this.A03 = objArrCopyOf;
                }
                int i8 = this.A00;
                if (i8 - iA00 != 0) {
                    int[] iArr3 = this.A02;
                    int i9 = iA00 + 1;
                    C14O.A0N(iArr3, iArr3, i9, iA00, i8);
                    Object[] objArr = this.A03;
                    C14O.A0P(objArr, objArr, i9, iA00, this.A00);
                }
                this.A02[iA00] = i;
                this.A03[iA00] = obj;
                this.A00++;
                return;
            }
            this.A02[iA00] = i;
        }
        this.A03[iA00] = obj;
    }

    public C0AF(int i) {
        int i2;
        Object[] objArr;
        if (i == 0) {
            this.A02 = AbstractC10900Sa.A00;
            objArr = AbstractC10900Sa.A02;
        } else {
            int i3 = i * 4;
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
            int i5 = i2 / 4;
            this.A02 = new int[i5];
            objArr = new Object[i5];
        }
        this.A03 = objArr;
    }

    /* renamed from: A04, reason: merged with bridge method [inline-methods] */
    public C0AF clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        C24750yX.A0K(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        C0AF c0af = (C0AF) objClone;
        c0af.A02 = (int[]) this.A02.clone();
        c0af.A03 = (Object[]) this.A03.clone();
        return c0af;
    }

    public String toString() {
        if (A00() <= 0) {
            return "{}";
        }
        int i = this.A00;
        StringBuilder sbA0l = AnonymousClass001.A0l(i * 28);
        sbA0l.append('{');
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                AnonymousClass001.A1G(sbA0l);
            }
            sbA0l.append(A02(i2));
            sbA0l.append('=');
            Object objA05 = A05(i2);
            if (objA05 != this) {
                sbA0l.append(objA05);
            } else {
                sbA0l.append("(this Map)");
            }
        }
        String strA0f = AnonymousClass001.A0f(sbA0l);
        C24750yX.A0C(strA0f);
        return strA0f;
    }

    public C0AF() {
        this(10);
    }
}
