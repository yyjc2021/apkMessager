package p000X;

/* renamed from: X.0EX, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0EX extends C0JW {
    public final String A00;
    public final boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C0EX) {
                C0EX c0ex = (C0EX) obj;
                if (!C24750yX.areEqual(this.A00, c0ex.A00) || this.A01 != c0ex.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A00.hashCode() * 31) + (this.A01 ? 1231 : 1237);
    }

    public C0EX(String str, boolean z) {
        this.A00 = str;
        this.A01 = z;
    }
}
