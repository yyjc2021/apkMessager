package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.util.Arrays;

/* renamed from: X.63i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C1284763i {
    public transient int A00;
    public transient int A01;
    public transient int[] A02;
    public transient int[] A03;
    public transient long[] A04;
    public transient Object[] A05;
    public transient float A06;
    public transient int A07;

    public C1284763i() {
        A09(3);
    }

    public static int A00(C1284763i c1284763i, Object obj, int i) {
        int length = (r1.length - 1) & i;
        int i2 = c1284763i.A02[length];
        if (i2 != -1) {
            int i3 = -1;
            while (true) {
                if (((int) (c1284763i.A04[i2] >>> 32)) != i || !Objects.equal(obj, c1284763i.A05[i2])) {
                    int i4 = (int) c1284763i.A04[i2];
                    if (i4 == -1) {
                        break;
                    }
                    i3 = i2;
                    i2 = i4;
                } else {
                    int i5 = c1284763i.A03[i2];
                    if (i3 == -1) {
                        c1284763i.A02[length] = (int) c1284763i.A04[i2];
                    } else {
                        long[] jArr = c1284763i.A04;
                        A02(jArr, (int) jArr[i2], i3, jArr[i3]);
                    }
                    c1284763i.A0A(i2);
                    c1284763i.A01--;
                    c1284763i.A00++;
                    return i5;
                }
            }
        }
        return 0;
    }

    private void A01(int newCapacity) {
        if (this.A02.length >= 1073741824) {
            this.A07 = Integer.MAX_VALUE;
            return;
        }
        int i = ((int) (newCapacity * this.A06)) + 1;
        int[] iArr = new int[newCapacity];
        Arrays.fill(iArr, -1);
        long[] jArr = this.A04;
        int i2 = newCapacity - 1;
        for (int i3 = 0; i3 < this.A01; i3++) {
            int i4 = (int) (jArr[i3] >>> 32);
            int i5 = i4 & i2;
            int i6 = iArr[i5];
            iArr[i5] = i3;
            jArr[i3] = (i4 << 32) | (KeyPairVersion.UINT32MAX & i6);
        }
        this.A07 = i;
        this.A02 = iArr;
    }

    public static void A02(long[] jArr, int i, int i2, long j) {
        jArr[i2] = (j & (-4294967296L)) | (KeyPairVersion.UINT32MAX & i);
    }

    public int A03() {
        return this.A01 == 0 ? -1 : 0;
    }

    public int A04(int index) {
        int i = index + 1;
        if (i >= this.A01) {
            return -1;
        }
        return i;
    }

    public int A05(int oldNextIndex, int removedIndex) {
        return oldNextIndex - 1;
    }

    public int A06(Object key) {
        int iA02 = C1AH.A02(key);
        int i = this.A02[(r1.length - 1) & iA02];
        while (i != -1) {
            long j = this.A04[i];
            if (((int) (j >>> 32)) == iA02 && Objects.equal(key, this.A05[i])) {
                return i;
            }
            i = (int) j;
        }
        return -1;
    }

    public void A07() {
        this.A00++;
        Arrays.fill(this.A05, 0, this.A01, (Object) null);
        Arrays.fill(this.A03, 0, this.A01, 0);
        Arrays.fill(this.A02, -1);
        Arrays.fill(this.A04, -1L);
        this.A01 = 0;
    }

    public void A08(int minCapacity) {
        if (minCapacity > this.A04.length) {
            A0B(minCapacity);
        }
        if (minCapacity >= this.A07) {
            A01(Math.max(2, Integer.highestOneBit(minCapacity - 1) << 1));
        }
    }

    public void A09(int i) {
        Preconditions.checkArgument(C18O.A1S(i), "Initial capacity must be non-negative");
        int iA00 = C1AH.A00(i);
        int[] iArr = new int[iA00];
        Arrays.fill(iArr, -1);
        this.A02 = iArr;
        this.A06 = 1.0f;
        this.A05 = new Object[i];
        this.A03 = new int[i];
        long[] jArr = new long[i];
        Arrays.fill(jArr, -1L);
        this.A04 = jArr;
        this.A07 = Math.max(1, (int) (iA00 * 1.0f));
    }

    public void A0A(int dstIndex) {
        int i = this.A01 - 1;
        Object[] objArr = this.A05;
        if (dstIndex >= i) {
            objArr[dstIndex] = null;
            this.A03[dstIndex] = 0;
            this.A04[dstIndex] = -1;
            return;
        }
        objArr[dstIndex] = objArr[i];
        int[] iArr = this.A03;
        iArr[dstIndex] = iArr[i];
        objArr[i] = null;
        iArr[i] = 0;
        long[] jArr = this.A04;
        long j = jArr[i];
        jArr[dstIndex] = j;
        jArr[i] = -1;
        int[] iArr2 = this.A02;
        int length = ((int) (j >>> 32)) & (iArr2.length - 1);
        int i2 = iArr2[length];
        if (i2 == i) {
            iArr2[length] = dstIndex;
            return;
        }
        while (true) {
            long j2 = jArr[i2];
            int i3 = (int) j2;
            if (i3 == i) {
                A02(jArr, dstIndex, i2, j2);
                return;
            }
            i2 = i3;
        }
    }

    public void A0B(int newCapacity) {
        this.A05 = Arrays.copyOf(this.A05, newCapacity);
        this.A03 = Arrays.copyOf(this.A03, newCapacity);
        long[] jArr = this.A04;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, newCapacity);
        if (newCapacity > length) {
            Arrays.fill(jArrCopyOf, length, newCapacity, -1L);
        }
        this.A04 = jArrCopyOf;
    }

    public void A0C(Object key, int value) {
        if (value <= 0) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0h("count", AbstractC50862Ofx.A00(134), value));
        }
        long[] jArr = this.A04;
        Object[] objArr = this.A05;
        int[] iArr = this.A03;
        int iA02 = C1AH.A02(key);
        int[] iArr2 = this.A02;
        int length = (iArr2.length - 1) & iA02;
        int i = this.A01;
        int i2 = iArr2[length];
        if (i2 == -1) {
            iArr2[length] = i;
        } else {
            while (true) {
                long j = jArr[i2];
                if (((int) (j >>> 32)) == iA02 && Objects.equal(key, objArr[i2])) {
                    iArr[i2] = value;
                    return;
                }
                int i3 = (int) j;
                if (i3 == -1) {
                    A02(jArr, i, i2, j);
                    break;
                }
                i2 = i3;
            }
        }
        if (i == Integer.MAX_VALUE) {
            throw AnonymousClass001.A0P("Cannot contain more than Integer.MAX_VALUE elements!");
        }
        int i4 = i + 1;
        int length2 = this.A04.length;
        if (i4 > length2) {
            int iMax = Math.max(1, length2 >>> 1) + length2;
            if (iMax < 0) {
                iMax = Integer.MAX_VALUE;
            } else if (iMax != length2) {
            }
            A0B(iMax);
        }
        A0D(key, i, value, iA02);
        this.A01 = i4;
        if (i >= this.A07) {
            A01(this.A02.length * 2);
        }
        this.A00++;
    }

    public void A0D(Object entryIndex, int key, int value, int hash) {
        this.A04[key] = (hash << 32) | KeyPairVersion.UINT32MAX;
        this.A05[key] = entryIndex;
        this.A03[key] = value;
    }
}
