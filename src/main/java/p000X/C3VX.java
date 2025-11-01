package p000X;

/* renamed from: X.3VX */
/* loaded from: classes2.dex */
public final class C3VX implements InterfaceC76593fb {
    public String A00;

    public boolean equals(Object obj) {
        return (obj instanceof C3VX) && C24750yX.areEqual(this.A00, ((C3VX) obj).A00);
    }

    @Override // p000X.InterfaceC76593fb
    public String getValue() {
        return this.A00;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AbstractC10760Rg.A0a("DimensionsToken(value=", this.A00, ')');
    }
}
