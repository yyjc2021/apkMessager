package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;
import java.util.Arrays;

/* renamed from: X.POa, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51926POa extends C1284763i {
    public transient long[] A00;
    public transient int A01;
    public transient int A02;

    public C51926POa() {
        A09(3);
    }

    private void A01(int pred, int succ) {
        if (pred == -2) {
            this.A01 = succ;
        } else {
            long[] jArr = this.A00;
            jArr[pred] = (jArr[pred] & (-4294967296L)) | (succ & KeyPairVersion.UINT32MAX);
        }
        if (succ == -2) {
            this.A02 = pred;
        } else {
            long[] jArr2 = this.A00;
            jArr2[succ] = (jArr2[succ] & KeyPairVersion.UINT32MAX) | (pred << 32);
        }
    }

    @Override // p000X.C1284763i
    public int A03() {
        int i = this.A01;
        if (i == -2) {
            return -1;
        }
        return i;
    }

    @Override // p000X.C1284763i
    public int A04(int index) {
        int i = (int) this.A00[index];
        if (i == -2) {
            return -1;
        }
        return i;
    }

    @Override // p000X.C1284763i
    public int A05(int oldNextIndex, int removedIndex) {
        return oldNextIndex == super.A01 ? removedIndex : oldNextIndex;
    }

    @Override // p000X.C1284763i
    public void A07() {
        super.A07();
        this.A01 = -2;
        this.A02 = -2;
    }

    @Override // p000X.C1284763i
    public void A09(int i) {
        super.A09(i);
        this.A01 = -2;
        this.A02 = -2;
        long[] jArr = new long[i];
        this.A00 = jArr;
        Arrays.fill(jArr, -1L);
    }

    @Override // p000X.C1284763i
    public void A0A(int dstIndex) {
        int i = super.A01 - 1;
        long[] jArr = this.A00;
        long j = jArr[dstIndex];
        A01((int) (j >>> 32), (int) j);
        if (dstIndex < i) {
            A01((int) (jArr[i] >>> 32), dstIndex);
            A01(dstIndex, (int) jArr[i]);
        }
        super.A0A(dstIndex);
    }

    @Override // p000X.C1284763i
    public void A0B(int newCapacity) {
        super.A0B(newCapacity);
        long[] jArr = this.A00;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, newCapacity);
        this.A00 = jArrCopyOf;
        Arrays.fill(jArrCopyOf, length, newCapacity, -1L);
    }

    @Override // p000X.C1284763i
    public void A0D(Object entryIndex, int key, int value, int hash) {
        super.A0D(entryIndex, key, value, hash);
        A01(this.A02, key);
        A01(key, -2);
    }
}
