package p000X;

/* renamed from: X.MYp, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46970MYp {
    public Object A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46970MYp) {
                C46970MYp c46970MYp = (C46970MYp) obj;
                if (this.A00 != c46970MYp.A00 || !this.A01.equals(c46970MYp.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, System.identityHashCode(this.A00) * 31);
    }
}
