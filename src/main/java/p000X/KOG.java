package p000X;

/* loaded from: classes8.dex */
public final class KOG implements InterfaceC44186KsU {
    public String A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof KOG) && C24750yX.areEqual(this.A00, ((KOG) obj).A00));
    }

    public int hashCode() {
        String str = this.A00;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return AbstractC93764aE.A0b("Streaming(content=", this.A00);
    }
}
