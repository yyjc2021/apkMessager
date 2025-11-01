package p000X;

/* renamed from: X.Lqj, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46116Lqj extends C0JW {

    /* renamed from: $t */
    public final int f2763$t;
    public final int A00;
    public final int A01;
    public final String A02;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C46116Lqj(int i) {
        this(0, 0, null);
        this.f2763$t = i;
        this.f2763$t = 1;
    }

    public boolean equals(Object obj) {
        int i;
        switch (this.f2763$t) {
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
                if (!(obj instanceof C46116Lqj)) {
                    return false;
                }
                C46116Lqj c46116Lqj = (C46116Lqj) obj;
                return c46116Lqj.f2763$t == 1 && this.A01 == c46116Lqj.A01 && this.A00 == c46116Lqj.A00 && C24750yX.areEqual(this.A02, c46116Lqj.A02);
            case 2:
                if (this == obj) {
                    return true;
                }
                i = 2;
                break;
            default:
                return super.equals(obj);
        }
        if (!(obj instanceof C46116Lqj)) {
            return false;
        }
        C46116Lqj c46116Lqj2 = (C46116Lqj) obj;
        return c46116Lqj2.f2763$t == i && C24750yX.areEqual(this.A02, c46116Lqj2.A02) && this.A01 == c46116Lqj2.A01 && this.A00 == c46116Lqj2.A00;
    }

    public int hashCode() {
        int iA03;
        int iA05;
        switch (this.f2763$t) {
            case 0:
            case 2:
                iA03 = (AbstractC93734aB.A03(this.A02) + this.A01) * 31;
                iA05 = this.A00;
                break;
            case 1:
                iA03 = ((this.A01 * 31) + this.A00) * 31;
                iA05 = C18P.A05(this.A02);
                break;
            default:
                return super.hashCode();
        }
        return iA03 + iA05;
    }

    public String toString() {
        if (2 - this.f2763$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BasicToken(token=");
        sbA0k.append(this.A02);
        sbA0k.append(", startIndex=");
        sbA0k.append(this.A01);
        sbA0k.append(", endIndex=");
        return AbstractC36440HSv.A0h(sbA0k, this.A00);
    }

    public C46116Lqj(int i, int i2, String str) {
        this.f2763$t = 1;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = str;
    }

    public C46116Lqj(String str, int i, int i2, int i3) {
        this.f2763$t = i3;
        this.A02 = str;
        this.A01 = i;
        this.A00 = i2;
    }
}
