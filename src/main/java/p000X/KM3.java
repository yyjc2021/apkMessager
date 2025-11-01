package p000X;

/* loaded from: classes8.dex */
public final class KM3 implements InterfaceC44170KsE {
    public String A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof KM3) && C24750yX.areEqual(this.A00, ((KM3) obj).A00));
    }

    public int hashCode() {
        String str = this.A00;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return AbstractC93764aE.A0b("EditMediaRendered(requestId=", this.A00);
    }
}
