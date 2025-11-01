package p000X;

/* renamed from: X.KOh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42859KOh implements InterfaceC44494Kxb {
    public final String A00;

    public C42859KOh(String str) {
        C24750yX.A0G(str, 1);
        this.A00 = str;
    }

    @Override // p000X.InterfaceC44494Kxb
    public String AgR() {
        return "markdown";
    }

    @Override // p000X.InterfaceC44494Kxb
    public boolean Ar2() {
        return false;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C42859KOh) && C24750yX.areEqual(this.A00, ((C42859KOh) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AbstractC93764aE.A0b("FoaMarkdownSectionContent(text=", this.A00);
    }
}
