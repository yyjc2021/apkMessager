package p000X;

import java.util.Arrays;

/* renamed from: X.S3r, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56372S3r extends AbstractC57332SlW {
    public C56372S3r() {
        this.A01 = new int[16];
    }

    public static final void A00(C56372S3r c56372S3r, int i) {
        int[] iArr = c56372S3r.A01;
        int length = iArr.length;
        if (length < i) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, Math.max(i, (length * 3) / 2));
            C24750yX.A0C(iArrCopyOf);
            c56372S3r.A01 = iArrCopyOf;
        }
    }

    public final void A02(int i) {
        A00(this, this.A00 + 1);
        int[] iArr = this.A01;
        int i2 = this.A00;
        iArr[i2] = i;
        this.A00 = i2 + 1;
    }

    public final void A03(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.A00)) {
            THX.A01("Index must be between 0 and size");
            throw C0RU.createAndThrow();
        }
        int[] iArr = this.A01;
        if (i != i2 - 1) {
            int i3 = i + 1;
            System.arraycopy(iArr, i3, iArr, i, i2 - i3);
        }
        this.A00--;
    }

    public final void A04(int i, int i2) {
        if (i < 0 || i >= this.A00) {
            THX.A01("Index must be between 0 and size");
            throw C0RU.createAndThrow();
        }
        this.A01[i] = i2;
    }
}
