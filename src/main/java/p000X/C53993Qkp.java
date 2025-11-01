package p000X;

import java.util.Arrays;

/* renamed from: X.Qkp */
/* loaded from: classes10.dex */
public final class C53993Qkp {
    public static final C53993Qkp A04;
    public int A00 = 0;
    public int[] A02 = new int[8];
    public Object[] A03 = new Object[8];
    public boolean A01 = true;

    static {
        C53993Qkp c53993Qkp = new C53993Qkp();
        c53993Qkp.A00 = 0;
        c53993Qkp.A02 = new int[0];
        c53993Qkp.A03 = new Object[0];
        c53993Qkp.A01 = false;
        A04 = c53993Qkp;
    }

    public static C53993Qkp A00() {
        C53993Qkp c53993Qkp = new C53993Qkp();
        c53993Qkp.A00 = 0;
        c53993Qkp.A02 = new int[8];
        c53993Qkp.A03 = new Object[8];
        c53993Qkp.A01 = true;
        return c53993Qkp;
    }

    public static final void A01(C53993Qkp c53993Qkp, int i) {
        int[] iArr = c53993Qkp.A02;
        if (i > iArr.length) {
            int i2 = c53993Qkp.A00;
            int i3 = i2 + (i2 / 2);
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            c53993Qkp.A02 = Arrays.copyOf(iArr, i);
            c53993Qkp.A03 = Arrays.copyOf(c53993Qkp.A03, i);
        }
    }

    public final void A02(int i, Object obj) {
        if (!this.A01) {
            throw AnonymousClass001.A0p();
        }
        A01(this, this.A00 + 1);
        int[] iArr = this.A02;
        int i2 = this.A00;
        iArr[i2] = i;
        this.A03[i2] = obj;
        this.A00 = i2 + 1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C53993Qkp)) {
                C53993Qkp c53993Qkp = (C53993Qkp) obj;
                int i = this.A00;
                if (i == c53993Qkp.A00) {
                    int[] iArr = this.A02;
                    int[] iArr2 = c53993Qkp.A02;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= i) {
                            Object[] objArr = this.A03;
                            Object[] objArr2 = c53993Qkp.A03;
                            for (int i3 = 0; i3 < i; i3++) {
                                if (objArr[i3].equals(objArr2[i3])) {
                                }
                            }
                        } else {
                            if (iArr[i2] != iArr2[i2]) {
                                break;
                            }
                            i2++;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i = this.A00;
        int i2 = i + 527;
        int[] iArr = this.A02;
        int iA07 = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = ((i2 * 31) + i3) * 31;
        Object[] objArr = this.A03;
        for (int i6 = 0; i6 < i; i6++) {
            iA07 = C18N.A07(objArr[i6], iA07 * 31);
        }
        return i5 + iA07;
    }
}
