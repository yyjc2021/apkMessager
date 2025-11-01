package androidx.compose.p002ui.unit;

import p000X.AbstractC22360AkL;
import p000X.AnonymousClass001;
import p000X.C18M;
import p000X.C18O;

/* loaded from: classes11.dex */
public final class Constraints {
    public final long A00;

    public /* synthetic */ Constraints(long j) {
        this.A00 = j;
    }

    public static final int A00(long j) {
        int i = (int) (3 & j);
        int i2 = ((i & 1) << 1) + (((i & 2) >> 1) * 3);
        int i3 = ((int) (j >> ((i2 + 15) + 31))) & ((1 << (18 - i2)) - 1);
        if (i3 == 0) {
            return Integer.MAX_VALUE;
        }
        return i3 - 1;
    }

    public static final int A01(long j) {
        int i = (int) (3 & j);
        int i2 = ((int) (j >> 33)) & ((1 << ((((i & 1) << 1) + (((i & 2) >> 1) * 3)) + 13)) - 1);
        if (i2 == 0) {
            return Integer.MAX_VALUE;
        }
        return i2 - 1;
    }

    public static final int A02(long j) {
        int i = (int) (3 & j);
        int i2 = ((i & 1) << 1) + (((i & 2) >> 1) * 3);
        return ((int) (j >> (i2 + 15))) & ((1 << (18 - i2)) - 1);
    }

    public static final int A03(long j) {
        int i = (int) (3 & j);
        return ((int) (j >> 2)) & ((1 << ((((i & 1) << 1) + (((i & 2) >> 1) * 3)) + 13)) - 1);
    }

    public static String A04(long j) {
        int iA01 = A01(j);
        String strValueOf = iA01 == Integer.MAX_VALUE ? "Infinity" : String.valueOf(iA01);
        int iA00 = A00(j);
        String strValueOf2 = iA00 != Integer.MAX_VALUE ? String.valueOf(iA00) : "Infinity";
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Constraints(minWidth = ");
        sbA0k.append(A03(j));
        sbA0k.append(C18M.A00(648));
        sbA0k.append(strValueOf);
        sbA0k.append(C18M.A00(649));
        sbA0k.append(A02(j));
        sbA0k.append(C18M.A00(647));
        return AbstractC22360AkL.A0t(strValueOf2, sbA0k);
    }

    public static final boolean A05(long j) {
        int i = (int) (3 & j);
        int i2 = ((i & 1) << 1) + (((i & 2) >> 1) * 3);
        return (((int) (j >> ((i2 + 15) + 31))) & ((1 << (18 - i2)) - 1)) != 0;
    }

    public static final boolean A06(long j) {
        int i = (int) (3 & j);
        return (((int) (j >> 33)) & ((1 << ((((i & 1) << 1) + (((i & 2) >> 1) * 3)) + 13)) - 1)) != 0;
    }

    public static final boolean A07(long j) {
        int i = (int) (3 & j);
        int i2 = ((i & 1) << 1) + (((i & 2) >> 1) * 3);
        int i3 = (1 << (18 - i2)) - 1;
        int i4 = i2 + 15;
        int i5 = ((int) (j >> i4)) & i3;
        int i6 = ((int) (j >> (i4 + 31))) & i3;
        int i7 = i6 - 1;
        if (i6 == 0) {
            i7 = Integer.MAX_VALUE;
        }
        return i5 == i7;
    }

    public static final boolean A08(long j) {
        int i = (int) (3 & j);
        int i2 = (1 << ((((i & 1) << 1) + (((i & 2) >> 1) * 3)) + 13)) - 1;
        int i3 = ((int) (j >> 2)) & i2;
        int i4 = ((int) (j >> 33)) & i2;
        int i5 = i4 - 1;
        if (i4 == 0) {
            i5 = Integer.MAX_VALUE;
        }
        return i3 == i5;
    }

    public boolean equals(Object obj) {
        return (obj instanceof Constraints) && this.A00 == ((Constraints) obj).A00;
    }

    public int hashCode() {
        return C18O.A00(this.A00);
    }

    public String toString() {
        return A04(this.A00);
    }
}
