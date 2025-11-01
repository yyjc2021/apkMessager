package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class KOZ implements InterfaceC44494Kxb {
    public List A00;

    @Override // p000X.InterfaceC44494Kxb
    public String AgR() {
        return "table";
    }

    @Override // p000X.InterfaceC44494Kxb
    public boolean Ar2() {
        return false;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof KOZ) && C24750yX.areEqual(this.A00, ((KOZ) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TableSectionContent(rows=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
