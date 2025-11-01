package p000X;

/* loaded from: classes8.dex */
public final class KO3 implements InterfaceC44184KsS {
    public final String A00;

    public KO3(String str) {
        C24750yX.A0G(str, 1);
        this.A00 = str;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof KO3) && C24750yX.areEqual(this.A00, ((KO3) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AbstractC93764aE.A0b("Error(errorMessage=", this.A00);
    }
}
