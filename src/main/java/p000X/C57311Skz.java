package p000X;

/* renamed from: X.Skz, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57311Skz {
    public int A00;
    public int A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C57311Skz) {
                C57311Skz c57311Skz = (C57311Skz) obj;
                if (this.A01 != c57311Skz.A01 || this.A00 != c57311Skz.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A01 * 31) + this.A00;
    }

    public String toString() {
        return AbstractC10760Rg.A0g("Interval(start=", ", end=", ')', this.A01, this.A00);
    }
}
