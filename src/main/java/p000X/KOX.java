package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class KOX implements InterfaceC44494Kxb {
    public List A00;

    @Override // p000X.InterfaceC44494Kxb
    public String AgR() {
        return "media_grid";
    }

    @Override // p000X.InterfaceC44494Kxb
    public boolean Ar2() {
        return true;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof KOX) && C24750yX.areEqual(this.A00, ((KOX) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MediaGridSectionContent(items=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
