package p000X;

/* renamed from: X.BVd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23964BVd extends C0JW implements InterfaceC30040E6d {
    public int A00;
    public int A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23964BVd) {
                C23964BVd c23964BVd = (C23964BVd) obj;
                if (this.A01 != c23964BVd.A01 || this.A00 != c23964BVd.A00) {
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
