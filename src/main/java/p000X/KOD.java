package p000X;

/* loaded from: classes8.dex */
public final class KOD implements InterfaceC44185KsT {
    public final String A00;

    public KOD(String str) {
        this.A00 = str;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof KOD) && C24750yX.areEqual(this.A00, ((KOD) obj).A00));
    }

    public int hashCode() {
        String str = this.A00;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return AbstractC93764aE.A0b("Completed(response=", this.A00);
    }
}
