package p000X;

import java.util.List;

/* renamed from: X.7ee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159957ee implements InterfaceC44494Kxb {
    public List A00;
    public boolean A01;

    @Override // p000X.InterfaceC44494Kxb
    public String AgR() {
        return "action_row";
    }

    @Override // p000X.InterfaceC44494Kxb
    public boolean Ar2() {
        return this.A01;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C159957ee) && C24750yX.areEqual(this.A00, ((C159957ee) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ActionRowSectionContent(items=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
