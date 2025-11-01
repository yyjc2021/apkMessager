package p000X;

/* loaded from: classes10.dex */
public final class P1o extends AbstractC46705MMl {
    public final String A00;
    public final Throwable A01;

    public P1o(String str, Throwable th) {
        this.A00 = str;
        this.A01 = th;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof P1o) {
                P1o p1o = (P1o) obj;
                if (!C24750yX.areEqual(this.A00, p1o.A00) || !C24750yX.areEqual(this.A01, p1o.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A00) + AnonymousClass001.A00(this.A01);
    }
}
