package p000X;

/* loaded from: classes8.dex */
public final class KOY implements InterfaceC44494Kxb {
    public String A00;

    @Override // p000X.InterfaceC44494Kxb
    public String AgR() {
        return "meta_data_text";
    }

    @Override // p000X.InterfaceC44494Kxb
    public boolean Ar2() {
        return false;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof KOY) && C24750yX.areEqual(this.A00, ((KOY) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AbstractC93764aE.A0b("MetaDataTextSectionContent(text=", this.A00);
    }
}
