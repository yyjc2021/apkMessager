package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.LinkedHashSet;

/* renamed from: X.JXu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40917JXu {
    public int A00 = -1;
    public LinkedHashSet A01;
    public final long[] A02;

    @NeverInline
    public C40917JXu(long[] jArr) {
        this.A02 = jArr;
    }

    public final void A00(long j) {
        long[] jArr = this.A02;
        if (jArr == null) {
            LinkedHashSet linkedHashSetA1B = this.A01;
            if (linkedHashSetA1B == null) {
                linkedHashSetA1B = AbstractC165607oQ.A1B();
            }
            C18N.A1R(linkedHashSetA1B, j);
            if (this.A01 == null) {
                this.A01 = linkedHashSetA1B;
                return;
            }
            return;
        }
        LinkedHashSet linkedHashSetA1B2 = this.A01;
        if (linkedHashSetA1B2 == null) {
            int i = this.A00 + 1;
            this.A00 = i;
            if (i < jArr.length && jArr[i] == j) {
                return;
            }
            linkedHashSetA1B2 = AbstractC165607oQ.A1B();
            int i2 = this.A00;
            for (int i3 = 0; i3 < i2; i3++) {
                C18N.A1R(linkedHashSetA1B2, jArr[i3]);
            }
            this.A01 = linkedHashSetA1B2;
        }
        C18N.A1R(linkedHashSetA1B2, j);
    }

    public final long[] A01() {
        long[] jArr;
        LinkedHashSet linkedHashSet = this.A01;
        if (linkedHashSet != null) {
            return AbstractC12100Xa.A19(linkedHashSet);
        }
        int i = this.A00;
        if (i == -1 || (jArr = this.A02) == null) {
            return null;
        }
        int length = jArr.length;
        if (i >= length - 1) {
            return jArr;
        }
        int i2 = i + 1;
        C10H.A0L(i2, length);
        long[] jArrCopyOfRange = Arrays.copyOfRange(jArr, 0, i2);
        C24750yX.A0C(jArrCopyOfRange);
        return jArrCopyOfRange;
    }
}
