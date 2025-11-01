package p000X;

import java.util.Arrays;

/* renamed from: X.TsP, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59560TsP implements Cloneable {
    public int A00 = 0;
    public int[] A01 = new int[1];

    public static void A00(C59560TsP c59560TsP, int i) {
        int[] iArr = c59560TsP.A01;
        int length = iArr.length;
        if (i > (length << 5)) {
            int[] iArr2 = new int[(i + 31) / 32];
            System.arraycopy(iArr, 0, iArr2, 0, length);
            c59560TsP.A01 = iArr2;
        }
    }

    public void A01(int i, int i2) {
        if (i2 < 0 || i2 > 32) {
            throw AnonymousClass001.A0L("Num bits must be between 0 and 32");
        }
        A00(this, this.A00 + i2);
        while (i2 > 0) {
            boolean z = true;
            if (((i >> (i2 - 1)) & 1) != 1) {
                z = false;
            }
            A02(z);
            i2--;
        }
    }

    public void A02(boolean z) {
        A00(this, this.A00 + 1);
        if (z) {
            int[] iArr = this.A01;
            int i = this.A00;
            int i2 = i / 32;
            iArr[i2] = (1 << (i & 31)) | iArr[i2];
        }
        this.A00++;
    }

    public boolean A03(int i) {
        return ((1 << (i & 31)) & this.A01[i / 32]) != 0;
    }

    public /* bridge */ /* synthetic */ Object clone() {
        int[] iArr = (int[]) this.A01.clone();
        int i = this.A00;
        C59560TsP c59560TsP = new C59560TsP();
        c59560TsP.A01 = iArr;
        c59560TsP.A00 = i;
        return c59560TsP;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C59560TsP)) {
            return false;
        }
        C59560TsP c59560TsP = (C59560TsP) obj;
        return this.A00 == c59560TsP.A00 && Arrays.equals(this.A01, c59560TsP.A01);
    }

    public int hashCode() {
        return (this.A00 * 31) + Arrays.hashCode(this.A01);
    }

    public String toString() {
        int i = this.A00;
        StringBuilder sbA0l = AnonymousClass001.A0l((i / 8) + i + 1);
        for (int i2 = 0; i2 < i; i2++) {
            if ((i2 & 7) == 0) {
                sbA0l.append(' ');
            }
            char c = '.';
            if (A03(i2)) {
                c = 'X';
            }
            sbA0l.append(c);
        }
        return sbA0l.toString();
    }
}
