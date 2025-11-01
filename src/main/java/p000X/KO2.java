package p000X;

/* loaded from: classes8.dex */
public final class KO2 implements InterfaceC44184KsS {
    public Object A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof KO2) && C24750yX.areEqual(this.A00, ((KO2) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Success(data=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
