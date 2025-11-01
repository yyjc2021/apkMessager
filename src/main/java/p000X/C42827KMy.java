package p000X;

/* renamed from: X.KMy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42827KMy implements InterfaceC44173KsH {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42827KMy) {
                C42827KMy c42827KMy = (C42827KMy) obj;
                if (!C24750yX.areEqual(this.A00, c42827KMy.A00) || !C24750yX.areEqual(this.A01, c42827KMy.A01) || !C24750yX.areEqual(this.A02, c42827KMy.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A02, AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A00)));
    }

    public String toString() {
        return AbstractC10760Rg.A14("LogSuggestionTileImpression(id=", this.A00, ", prompt=", this.A01, ", tileIndex=", this.A02, ')');
    }
}
