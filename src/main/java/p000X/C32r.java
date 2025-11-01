package p000X;

/* renamed from: X.32r */
/* loaded from: classes2.dex */
public final class C32r extends C0JW {

    /* renamed from: $t */
    public final int f291$t;
    public int A00;
    public int A01;
    public long A02;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C32r(int i) {
        this(0, 0, 0L, 1);
        this.f291$t = i;
        this.f291$t = 1;
    }

    public final int A00() {
        return this.A00;
    }

    public final int A01() {
        return this.A01;
    }

    public final long A02() {
        return this.A02;
    }

    public boolean equals(Object obj) {
        if (this.f291$t != 0) {
            return super.equals(obj);
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C32r)) {
            return false;
        }
        C32r c32r = (C32r) obj;
        return c32r.f291$t == 0 && this.A01 == c32r.A01 && this.A00 == c32r.A00 && this.A02 == c32r.A02;
    }

    public int hashCode() {
        return this.f291$t != 0 ? super.hashCode() : (((this.A01 * 31) + this.A00) * 31) + C18O.A00(this.A02);
    }

    public String toString() {
        if (this.f291$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("QPLEventForMQD(markerId=");
        sbA0k.append(this.A01);
        sbA0k.append(AnonymousClass000.A00(86));
        sbA0k.append(this.A00);
        sbA0k.append(", ageNs=");
        sbA0k.append(this.A02);
        return C18P.A0o(sbA0k);
    }

    public C32r(int i, int i2, long j, int i3) {
        this.f291$t = i3;
        if (i3 != 0) {
            this.A00 = i;
            this.A01 = i2;
        } else {
            this.A01 = i;
            this.A00 = i2;
        }
        this.A02 = j;
    }
}
