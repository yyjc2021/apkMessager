package p000X;

/* renamed from: X.9HD */
/* loaded from: classes5.dex */
public final class C9HD extends C0JW {
    public long A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9HD) {
                C9HD c9hd = (C9HD) obj;
                if (this.A00 != c9hd.A00 || this.A01 != c9hd.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(C18O.A00(this.A00) * 31 * 31, this.A01);
    }
}
