package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.Multisets$ImmutableEntry;
import java.util.Comparator;

/* renamed from: X.Qnw */
/* loaded from: classes10.dex */
public final class C54077Qnw {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public C54077Qnw A04;
    public C54077Qnw A05;
    public C54077Qnw A06;
    public C54077Qnw A07;
    public final Object A08;

    public C54077Qnw(Object elem, int elemCount) {
        Preconditions.checkArgument(C18O.A1T(elemCount));
        this.A08 = elem;
        this.A01 = elemCount;
        this.A03 = elemCount;
        this.A00 = 1;
        this.A02 = 1;
        this.A04 = null;
        this.A06 = null;
    }

    private C54077Qnw A00() {
        C54077Qnw c54077Qnw;
        int i = this.A01;
        this.A01 = 0;
        C54077Qnw c54077Qnw2 = this.A05;
        c54077Qnw2.getClass();
        C54077Qnw c54077Qnw3 = this.A07;
        c54077Qnw3.getClass();
        c54077Qnw2.A07 = c54077Qnw3;
        c54077Qnw3.A05 = c54077Qnw2;
        C54077Qnw c54077Qnw4 = this.A04;
        C54077Qnw c54077Qnw5 = this.A06;
        if (c54077Qnw4 == null) {
            return c54077Qnw5;
        }
        if (c54077Qnw5 == null) {
            return c54077Qnw4;
        }
        if (c54077Qnw4.A02 >= c54077Qnw5.A02) {
            c54077Qnw = this.A05;
            c54077Qnw.getClass();
            c54077Qnw.A04 = this.A04.A02(c54077Qnw);
            c54077Qnw.A06 = this.A06;
        } else {
            c54077Qnw = this.A07;
            c54077Qnw.getClass();
            c54077Qnw.A06 = this.A06.A03(c54077Qnw);
            c54077Qnw.A04 = this.A04;
        }
        c54077Qnw.A00 = this.A00 - 1;
        c54077Qnw.A03 = this.A03 - i;
        return c54077Qnw.A01();
    }

    private C54077Qnw A01() {
        C54077Qnw c54077Qnw;
        C54077Qnw c54077Qnw2 = this.A04;
        int i = c54077Qnw2 == null ? 0 : c54077Qnw2.A02;
        C54077Qnw c54077Qnw3 = this.A06;
        int i2 = i - (c54077Qnw3 == null ? 0 : c54077Qnw3.A02);
        if (i2 == -2) {
            c54077Qnw3.getClass();
            c54077Qnw = this.A06;
            C54077Qnw c54077Qnw4 = c54077Qnw.A04;
            int i3 = c54077Qnw4 == null ? 0 : c54077Qnw4.A02;
            C54077Qnw c54077Qnw5 = c54077Qnw.A06;
            if (i3 - (c54077Qnw5 == null ? 0 : c54077Qnw5.A02) > 0) {
                Preconditions.checkState(AnonymousClass001.A1S(c54077Qnw4));
                c54077Qnw.A04 = c54077Qnw4.A06;
                c54077Qnw4.A06 = c54077Qnw;
                c54077Qnw4.A03 = c54077Qnw.A03;
                c54077Qnw4.A00 = c54077Qnw.A00;
                c54077Qnw.A06();
                c54077Qnw4.A07();
                this.A06 = c54077Qnw4;
                c54077Qnw = c54077Qnw4;
            }
            Preconditions.checkState(AnonymousClass001.A1S(c54077Qnw));
            this.A06 = c54077Qnw.A04;
            c54077Qnw.A04 = this;
        } else {
            if (i2 != 2) {
                A07();
                return this;
            }
            c54077Qnw2.getClass();
            c54077Qnw = this.A04;
            C54077Qnw c54077Qnw6 = c54077Qnw.A04;
            int i4 = c54077Qnw6 == null ? 0 : c54077Qnw6.A02;
            C54077Qnw c54077Qnw7 = c54077Qnw.A06;
            if (i4 - (c54077Qnw7 == null ? 0 : c54077Qnw7.A02) < 0) {
                Preconditions.checkState(AnonymousClass001.A1S(c54077Qnw7));
                c54077Qnw.A06 = c54077Qnw7.A04;
                c54077Qnw7.A04 = c54077Qnw;
                c54077Qnw7.A03 = c54077Qnw.A03;
                c54077Qnw7.A00 = c54077Qnw.A00;
                c54077Qnw.A06();
                c54077Qnw7.A07();
                this.A04 = c54077Qnw7;
                c54077Qnw = c54077Qnw7;
            }
            Preconditions.checkState(AnonymousClass001.A1S(c54077Qnw));
            this.A04 = c54077Qnw.A06;
            c54077Qnw.A06 = this;
        }
        c54077Qnw.A03 = this.A03;
        c54077Qnw.A00 = this.A00;
        A06();
        c54077Qnw.A07();
        return c54077Qnw;
    }

    private C54077Qnw A02(C54077Qnw node) {
        C54077Qnw c54077Qnw = this.A06;
        if (c54077Qnw == null) {
            return this.A04;
        }
        this.A06 = c54077Qnw.A02(node);
        this.A00--;
        this.A03 -= node.A01;
        return A01();
    }

    private C54077Qnw A03(C54077Qnw node) {
        C54077Qnw c54077Qnw = this.A04;
        if (c54077Qnw == null) {
            return this.A06;
        }
        this.A04 = c54077Qnw.A03(node);
        this.A00--;
        this.A03 -= node.A01;
        return A01();
    }

    public static C54077Qnw A04(C54077Qnw c54077Qnw, Object obj, Comparator comparator) {
        C54077Qnw c54077QnwA04;
        int iCompare = comparator.compare(obj, c54077Qnw.A08);
        if (iCompare < 0) {
            C54077Qnw c54077Qnw2 = c54077Qnw.A04;
            if (c54077Qnw2 != null && (c54077QnwA04 = A04(c54077Qnw2, obj, comparator)) != null) {
                return c54077QnwA04;
            }
        } else if (iCompare != 0) {
            C54077Qnw c54077Qnw3 = c54077Qnw.A06;
            if (c54077Qnw3 == null) {
                return null;
            }
            return A04(c54077Qnw3, obj, comparator);
        }
        return c54077Qnw;
    }

    public static C54077Qnw A05(C54077Qnw c54077Qnw, Object obj, Comparator comparator) {
        C54077Qnw c54077QnwA05;
        int iCompare = comparator.compare(obj, c54077Qnw.A08);
        if (iCompare > 0) {
            C54077Qnw c54077Qnw2 = c54077Qnw.A06;
            if (c54077Qnw2 != null && (c54077QnwA05 = A05(c54077Qnw2, obj, comparator)) != null) {
                return c54077QnwA05;
            }
        } else if (iCompare != 0) {
            C54077Qnw c54077Qnw3 = c54077Qnw.A04;
            if (c54077Qnw3 == null) {
                return null;
            }
            return A05(c54077Qnw3, obj, comparator);
        }
        return c54077Qnw;
    }

    private void A06() {
        C54077Qnw c54077Qnw = this.A04;
        int i = (c54077Qnw == null ? 0 : c54077Qnw.A00) + 1;
        C54077Qnw c54077Qnw2 = this.A06;
        this.A00 = i + (c54077Qnw2 == null ? 0 : c54077Qnw2.A00);
        this.A03 = this.A01 + (c54077Qnw == null ? 0L : c54077Qnw.A03) + (c54077Qnw2 == null ? 0L : c54077Qnw2.A03);
        A07();
    }

    private void A07() {
        C54077Qnw c54077Qnw = this.A04;
        int i = c54077Qnw == null ? 0 : c54077Qnw.A02;
        C54077Qnw c54077Qnw2 = this.A06;
        this.A02 = Math.max(i, c54077Qnw2 == null ? 0 : c54077Qnw2.A02) + 1;
    }

    public int A08(Object comparator, Comparator e) {
        C54077Qnw c54077Qnw;
        int iCompare = e.compare(comparator, this.A08);
        if (iCompare < 0) {
            c54077Qnw = this.A04;
        } else {
            if (iCompare <= 0) {
                return this.A01;
            }
            c54077Qnw = this.A06;
        }
        if (c54077Qnw != null) {
            return c54077Qnw.A08(comparator, e);
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C54077Qnw A09(Object obj, Comparator comparator, int[] iArr) {
        int iCompare = comparator.compare(obj, this.A08);
        if (iCompare < 0) {
            C54077Qnw c54077Qnw = this.A04;
            if (c54077Qnw != null) {
                this.A04 = c54077Qnw.A09(obj, comparator, iArr);
                if (iArr[0] != 0) {
                    this.A00--;
                }
                this.A03 += -r1;
                return A01();
            }
            iArr[0] = 0;
            return this;
        }
        if (iCompare <= 0) {
            iArr[0] = this.A01;
            return A00();
        }
        C54077Qnw c54077Qnw2 = this.A06;
        if (c54077Qnw2 != null) {
            this.A06 = c54077Qnw2.A09(obj, comparator, iArr);
            if (iArr[0] != 0) {
            }
            this.A03 += -r1;
            return A01();
        }
        iArr[0] = 0;
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C54077Qnw A0A(Object comparator, Comparator e, int[] count, int result) {
        long j;
        int i;
        C54077Qnw c54077QnwA0A;
        int iCompare = e.compare(comparator, this.A08);
        if (iCompare < 0) {
            C54077Qnw c54077Qnw = this.A04;
            if (c54077Qnw == null) {
                count[0] = 0;
                this.A04 = new C54077Qnw(comparator, result);
                C54077Qnw c54077Qnw2 = this.A05;
                c54077Qnw2.getClass();
                C54077Qnw c54077Qnw3 = this.A04;
                c54077Qnw2.A07 = c54077Qnw3;
                c54077Qnw3.A05 = c54077Qnw2;
                c54077Qnw3.A07 = this;
                this.A05 = c54077Qnw3;
                this.A02 = Math.max(2, this.A02);
                this.A00++;
                j = this.A03 + result;
                this.A03 = j;
            } else {
                i = c54077Qnw.A02;
                c54077QnwA0A = c54077Qnw.A0A(comparator, e, count, result);
                this.A04 = c54077QnwA0A;
                if (count[0] == 0) {
                    this.A00++;
                }
                this.A03 += result;
                if (c54077QnwA0A.A02 != i) {
                    return A01();
                }
            }
        } else if (iCompare > 0) {
            C54077Qnw c54077Qnw4 = this.A06;
            if (c54077Qnw4 == null) {
                count[0] = 0;
                C54077Qnw c54077Qnw5 = new C54077Qnw(comparator, result);
                this.A06 = c54077Qnw5;
                C54077Qnw c54077Qnw6 = this.A07;
                c54077Qnw6.getClass();
                this.A07 = c54077Qnw5;
                c54077Qnw5.A05 = this;
                c54077Qnw5.A07 = c54077Qnw6;
                c54077Qnw6.A05 = c54077Qnw5;
                this.A02 = Math.max(2, this.A02);
                this.A00++;
                j = this.A03 + result;
                this.A03 = j;
            } else {
                i = c54077Qnw4.A02;
                c54077QnwA0A = c54077Qnw4.A0A(comparator, e, count, result);
                this.A06 = c54077QnwA0A;
                if (count[0] == 0) {
                }
                this.A03 += result;
                if (c54077QnwA0A.A02 != i) {
                }
            }
        } else {
            int i2 = this.A01;
            count[0] = i2;
            long j2 = result;
            Preconditions.checkArgument(((long) i2) + j2 <= 2147483647L);
            this.A01 += result;
            j = this.A03 + j2;
            this.A03 = j;
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x002a A[PHI: r1
      0x002a: PHI (r1v2 int) = (r1v1 int), (r1v3 int) binds: [B:43:0x0028, B:36:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C54077Qnw A0B(Object comparator, Comparator e, int[] count, int result) {
        int i;
        long j;
        long j2;
        int iCompare = e.compare(comparator, this.A08);
        if (iCompare >= 0) {
            if (iCompare > 0) {
                C54077Qnw c54077Qnw = this.A06;
                if (c54077Qnw != null) {
                    this.A06 = c54077Qnw.A0B(comparator, e, count, result);
                    i = count[0];
                    if (i > 0) {
                    }
                }
                count[0] = 0;
                return this;
            }
            int i2 = this.A01;
            count[0] = i2;
            if (result >= i2) {
                return A00();
            }
            this.A01 = i2 - result;
            this.A03 -= result;
            return this;
        }
        C54077Qnw c54077Qnw2 = this.A04;
        if (c54077Qnw2 != null) {
            this.A04 = c54077Qnw2.A0B(comparator, e, count, result);
            i = count[0];
            if (i > 0) {
                if (result >= i) {
                    this.A00--;
                    j = this.A03;
                    j2 = i;
                } else {
                    j = this.A03;
                    j2 = result;
                }
                this.A03 = j - j2;
            } else if (i == 0) {
                return this;
            }
        }
        count[0] = 0;
        return this;
        return A01();
    }

    public C54077Qnw A0C(Object obj, Comparator comparator, int[] iArr, int i) {
        int iCompare = comparator.compare(obj, this.A08);
        if (iCompare < 0) {
            C54077Qnw c54077Qnw = this.A04;
            if (c54077Qnw != null) {
                this.A04 = c54077Qnw.A0C(obj, comparator, iArr, i);
                if (iArr[0] == i) {
                    this.A00--;
                    this.A03 += -r1;
                }
                return A01();
            }
            iArr[0] = 0;
        } else if (iCompare > 0) {
            C54077Qnw c54077Qnw2 = this.A06;
            if (c54077Qnw2 != null) {
                this.A06 = c54077Qnw2.A0C(obj, comparator, iArr, i);
                if (iArr[0] == i) {
                    this.A00--;
                    this.A03 += -r1;
                }
                return A01();
            }
            iArr[0] = 0;
        } else {
            int i2 = this.A01;
            iArr[0] = i2;
            if (i == i2) {
                return A00();
            }
        }
        return this;
    }

    public String toString() {
        return new Multisets$ImmutableEntry(this.A08, this.A01).toString();
    }

    public C54077Qnw() {
        this.A08 = null;
        this.A01 = 1;
    }
}
