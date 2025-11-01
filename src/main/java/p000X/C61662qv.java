package p000X;

/* renamed from: X.2qv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61662qv extends C0JW {

    /* renamed from: $t */
    public final int f97$t;
    public final int A00;
    public final String A01;
    public final String A02;

    public C61662qv(int i, int i2, String str, String str2) {
        this.f97$t = i2;
        this.A02 = str;
        this.A00 = i;
        this.A01 = str2;
    }

    public boolean equals(Object obj) {
        if (this.f97$t != 0) {
            return super.equals(obj);
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C61662qv)) {
            return false;
        }
        C61662qv c61662qv = (C61662qv) obj;
        return c61662qv.f97$t == 0 && C24750yX.areEqual(this.A02, c61662qv.A02) && C24750yX.areEqual(this.A01, c61662qv.A01) && this.A00 == c61662qv.A00;
    }

    public int hashCode() {
        return this.f97$t != 0 ? super.hashCode() : (((this.A02.hashCode() * 31) + this.A01.hashCode()) * 31) + this.A00;
    }
}
