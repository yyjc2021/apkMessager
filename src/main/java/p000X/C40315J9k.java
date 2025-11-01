package p000X;

/* renamed from: X.J9k, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40315J9k {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40315J9k) {
                C40315J9k c40315J9k = (C40315J9k) obj;
                if (!C24750yX.areEqual(this.A00, c40315J9k.A00) || !C24750yX.areEqual(this.A02, c40315J9k.A02) || !C24750yX.areEqual(this.A01, c40315J9k.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC93734aB.A03(this.A00) + C18P.A05(this.A02)) * 31) + AbstractC93734aB.A04(this.A01);
    }

    public String toString() {
        return AbstractC10760Rg.A14("AiScene(id=", this.A00, ", title=", this.A02, ", imageUrl=", this.A01, ')');
    }
}
