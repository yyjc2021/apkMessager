package p000X;

/* loaded from: classes10.dex */
public final class P1K extends C0JW {

    /* renamed from: $t */
    public final int f3111$t;
    public int A00;
    public int A01;
    public int A02;
    public int A03;

    /* JADX WARN: Illegal instructions before constructor call */
    public P1K(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.f3111$t = i;
        if (i != 0) {
            i6 = 2;
            this.f3111$t = 2;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
        } else {
            i2 = 0;
            this.f3111$t = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
        }
        this(i2, i3, i4, i5, i6);
    }

    public final void A00(Integer num) {
        C24750yX.A0G(num, 0);
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            this.A02++;
            return;
        }
        if (iIntValue == 1) {
            this.A00++;
        } else if (iIntValue != 2) {
            this.A03++;
        } else {
            this.A01++;
        }
    }

    public boolean equals(Object obj) {
        int i;
        int i2;
        switch (this.f3111$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof P1K)) {
                    return false;
                }
                P1K p1k = (P1K) obj;
                if (p1k.f3111$t != 0 || this.A01 != p1k.A01 || this.A02 != p1k.A02 || this.A03 != p1k.A03) {
                    return false;
                }
                i = this.A00;
                i2 = p1k.A00;
                break;
                break;
            case 1:
            default:
                return super.equals(obj);
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof P1K)) {
                    return false;
                }
                P1K p1k2 = (P1K) obj;
                if (p1k2.f3111$t != 2 || this.A02 != p1k2.A02 || this.A00 != p1k2.A00 || this.A01 != p1k2.A01) {
                    return false;
                }
                i = this.A03;
                i2 = p1k2.A03;
                break;
        }
        return i == i2;
    }

    public int hashCode() {
        int i;
        int i2;
        switch (this.f3111$t) {
            case 0:
                i = ((((this.A01 * 31) + this.A02) * 31) + this.A03) * 31;
                i2 = this.A00;
                break;
            case 1:
            default:
                return super.hashCode();
            case 2:
                i = ((((this.A02 * 31) + this.A00) * 31) + this.A01) * 31;
                i2 = this.A03;
                break;
        }
        return i + i2;
    }

    public String toString() {
        return 2 - this.f3111$t != 0 ? super.toString() : AbstractC10760Rg.A0z("BucketCounts(good=", ", acceptable=", ", bad=", ", veryBad=", ')', this.A02, this.A00, this.A01, this.A03);
    }

    public P1K(int i, int i2, int i3, int i4, int i5) {
        this.f3111$t = i5;
        switch (i5) {
            case 0:
                this.A01 = i;
                this.A02 = i2;
                this.A03 = i3;
                this.A00 = i4;
                return;
            case 1:
                this.A01 = i;
                this.A00 = i2;
                this.A02 = i3;
                break;
            default:
                this.A02 = i;
                this.A00 = i2;
                this.A01 = i3;
                break;
        }
        this.A03 = i4;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public P1K() {
        this(0, 0, 0, 0, 2);
        this.f3111$t = 2;
    }
}
