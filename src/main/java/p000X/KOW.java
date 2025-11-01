package p000X;

/* loaded from: classes8.dex */
public final class KOW implements InterfaceC44494Kxb {
    public KOS A00;

    @Override // p000X.InterfaceC44494Kxb
    public String AgR() {
        return "map";
    }

    @Override // p000X.InterfaceC44494Kxb
    public boolean Ar2() {
        return true;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof KOW) && C24750yX.areEqual(this.A00, ((KOW) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MapSectionContent(mapParams=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
