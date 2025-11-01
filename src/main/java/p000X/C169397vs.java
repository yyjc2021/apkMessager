package p000X;

/* renamed from: X.7vs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169397vs extends C0JW {
    public static final C169397vs A02 = new C169397vs(0, 0);
    public final int A00;
    public final int A01;

    public C169397vs(int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C169397vs) {
                C169397vs c169397vs = (C169397vs) obj;
                if (this.A01 != c169397vs.A01 || this.A00 != c169397vs.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A01 * 31) + this.A00;
    }
}
