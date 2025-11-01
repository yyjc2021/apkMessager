package p000X;

/* loaded from: classes8.dex */
public final class J9A {
    public boolean A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J9A) {
                J9A j9a = (J9A) obj;
                if (this.A00 != j9a.A00 || this.A01 != j9a.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC93734aB.A06(this.A00), this.A01);
    }

    public String toString() {
        return AbstractC10760Rg.A1B("BloksComponentQueryNetworkResponseEvent(isFirst=", ", isLast=", this.A00, this.A01);
    }
}
