package p000X;

/* renamed from: X.Oir, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51033Oir extends C0JW {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;

    public C51033Oir(int i, int i2, int i3, int i4) {
        this.A01 = i;
        this.A03 = i2;
        this.A02 = i3;
        this.A00 = i4;
    }

    public final float A00(C51033Oir c51033Oir) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = c51033Oir.A02;
        int i6 = c51033Oir.A01;
        if (i5 - i6 != 0) {
            int i7 = c51033Oir.A00;
            int i8 = c51033Oir.A03;
            if (i7 - i8 != 0 && (i = this.A01) < i5 && i6 < (i2 = this.A02) && (i3 = this.A03) < i7 && i8 < (i4 = this.A00)) {
                if (i < i6) {
                    i = i6;
                }
                if (i3 < i8) {
                    i3 = i8;
                }
                if (i2 <= i5) {
                    i5 = i2;
                }
                if (i4 <= i7) {
                    i7 = i4;
                }
                return ((i5 - i) * (i7 - i3)) / ((i2 - i) * (i4 - i3));
            }
        }
        return 0.0f;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C51033Oir) {
                C51033Oir c51033Oir = (C51033Oir) obj;
                if (this.A01 != c51033Oir.A01 || this.A03 != c51033Oir.A03 || this.A02 != c51033Oir.A02 || this.A00 != c51033Oir.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((this.A01 * 31) + this.A03) * 31) + this.A02) * 31) + this.A00;
    }

    public String toString() {
        return AbstractC10760Rg.A0z("ImmutableRect(left=", ", top=", ", right=", ", bottom=", ')', this.A01, this.A03, this.A02, this.A00);
    }
}
