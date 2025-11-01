package p000X;

/* loaded from: classes8.dex */
public final class KPJ implements InterfaceC44398Kw1 {
    public int A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof KPJ) && this.A00 == ((KPJ) obj).A00);
    }

    @Override // p000X.InterfaceC44398Kw1
    public int getIndex() {
        return this.A00;
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        return AbstractC36439HSu.A0r("PastTaskManagementHeader(index=", this.A00);
    }
}
