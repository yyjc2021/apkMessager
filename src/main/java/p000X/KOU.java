package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* loaded from: classes8.dex */
public final class KOU implements InterfaceC44494Kxb {
    public Integer A00;

    @Override // p000X.InterfaceC44494Kxb
    public String AgR() {
        return "divider";
    }

    @Override // p000X.InterfaceC44494Kxb
    public boolean Ar2() {
        return false;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof KOU) && this.A00 == ((KOU) obj).A00);
    }

    public int hashCode() {
        int iIntValue = this.A00.intValue();
        return AbstractC22353AkE.A04(1 != iIntValue ? "HORIZONTAL_LINE" : "DOT", iIntValue);
    }

    public String toString() {
        Integer num = this.A00;
        return AbstractC93764aE.A0b("DividerSectionContent(type=", num != null ? 1 - num.intValue() != 0 ? "HORIZONTAL_LINE" : "DOT" : StrictModeDI.empty);
    }
}
