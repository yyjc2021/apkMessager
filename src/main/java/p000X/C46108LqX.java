package p000X;

/* renamed from: X.LqX, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46108LqX extends C0JW {

    /* renamed from: $t */
    public final int f2758$t;
    public boolean A00;

    public C46108LqX(int i) {
        boolean z;
        this.f2758$t = i;
        if (i != 0) {
            this.f2758$t = 1;
            z = false;
            this.f2758$t = 1;
        } else {
            z = false;
            this.f2758$t = 0;
            this.f2758$t = 0;
        }
        this.A00 = z;
    }

    public boolean equals(Object obj) {
        int i;
        switch (this.f2758$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                break;
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                break;
            default:
                return super.equals(obj);
        }
        if (!(obj instanceof C46108LqX)) {
            return false;
        }
        C46108LqX c46108LqX = (C46108LqX) obj;
        return c46108LqX.f2758$t == i && this.A00 == c46108LqX.A00;
    }

    public int hashCode() {
        int iA00;
        switch (this.f2758$t) {
            case 0:
                int iA002 = AbstractC56782gY.A00();
                iA00 = AbstractC93734aB.A00(((iA002 * 31) + iA002) * 31, this.A00);
                break;
            case 1:
                int iA003 = AbstractC56782gY.A00();
                iA00 = AbstractC93734aB.A00(((iA003 * 31) + iA003) * 31, this.A00);
                break;
            default:
                return super.hashCode();
        }
        return (iA00 * 31) + 1237;
    }

    public C46108LqX() {
        this.f2758$t = 1;
        this.f2758$t = 1;
        this.A00 = false;
    }
}
