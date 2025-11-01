package p000X;

/* renamed from: X.IoE, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39388IoE extends AbstractC40090J0e {
    public int A00;
    public int A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39388IoE) {
                C39388IoE c39388IoE = (C39388IoE) obj;
                if (this.A01 != c39388IoE.A01 || this.A00 != c39388IoE.A00) {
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
        return AbstractC10760Rg.A0g("ThemedColor(lightColor=", ", darkColor=", ')', this.A01, this.A00);
    }
}
