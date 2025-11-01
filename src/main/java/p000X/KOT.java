package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class KOT implements InterfaceC44494Kxb {
    public List A00;

    @Override // p000X.InterfaceC44494Kxb
    public String AgR() {
        return "planner";
    }

    @Override // p000X.InterfaceC44494Kxb
    public boolean Ar2() {
        return false;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof KOT) && C24750yX.areEqual(this.A00, ((KOT) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AiPlannerSectionContent(steps=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
