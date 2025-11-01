package p000X;

/* loaded from: classes8.dex */
public final class KOV implements InterfaceC44494Kxb {
    public J94 A00;

    @Override // p000X.InterfaceC44494Kxb
    public String AgR() {
        return "latex";
    }

    @Override // p000X.InterfaceC44494Kxb
    public boolean Ar2() {
        return true;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof KOV) && C24750yX.areEqual(this.A00, ((KOV) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LatexSectionContent(blockLatexWidgetParams=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
