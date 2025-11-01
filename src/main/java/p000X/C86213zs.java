package p000X;

/* renamed from: X.3zs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C86213zs extends C0JW {
    public final int A00;
    public final String A01;

    public C86213zs(int i, String str) {
        this.A00 = i;
        this.A01 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C86213zs) {
                C86213zs c86213zs = (C86213zs) obj;
                if (this.A00 != c86213zs.A00 || !C24750yX.areEqual(this.A01, c86213zs.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.A00 * 31;
        String str = this.A01;
        return i + (str == null ? 0 : str.hashCode());
    }
}
