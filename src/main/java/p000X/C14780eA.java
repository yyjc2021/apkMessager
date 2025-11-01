package p000X;

/* renamed from: X.0eA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14780eA {
    public int A00;
    public long A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C14780eA c14780eA = (C14780eA) obj;
                if (this.A00 != c14780eA.A00 || this.A01 != c14780eA.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.A01, this.A00 * 31);
    }
}
