package p000X;

/* renamed from: X.3VZ */
/* loaded from: classes2.dex */
public final class C3VZ implements InterfaceC76593fb {
    public String A00;

    public boolean equals(Object obj) {
        return (obj instanceof C3VZ) && C24750yX.areEqual(this.A00, ((C3VZ) obj).A00);
    }

    @Override // p000X.InterfaceC76593fb
    public String getValue() {
        return this.A00;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AbstractC10760Rg.A0a("QualityToken(value=", this.A00, ')');
    }
}
