package p000X;

/* renamed from: X.7JK, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7JK extends C0JW {
    public final int A00;
    public final String A01;

    public C7JK(int i, String str) {
        this.A00 = i;
        this.A01 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C7JK) {
                C7JK c7jk = (C7JK) obj;
                if (this.A00 != c7jk.A00 || !C24750yX.areEqual(this.A01, c7jk.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A00 * 31) + C18P.A05(this.A01);
    }
}
