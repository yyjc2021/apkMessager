package p000X;

import java.util.List;

/* renamed from: X.KNy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42853KNy implements InterfaceC44182KsQ {
    public J90 A00;
    public List A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42853KNy) {
                C42853KNy c42853KNy = (C42853KNy) obj;
                if (!C24750yX.areEqual(this.A01, c42853KNy.A01) || !C24750yX.areEqual(this.A00, c42853KNy.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, C18N.A06(this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Success(suggestions=");
        sbA0k.append(this.A01);
        sbA0k.append(", spotlightUnit=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
