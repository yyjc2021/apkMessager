package p000X;

/* loaded from: classes11.dex */
public final class TGV {
    public final String A00;
    public final C0RO A01;

    public TGV(String str, C0RO c0ro) {
        this.A00 = str;
        this.A01 = c0ro;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TGV) {
                TGV tgv = (TGV) obj;
                if (!C24750yX.areEqual(this.A00, tgv.A00) || !C24750yX.areEqual(this.A01, tgv.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = C18P.A06(this.A00) * 31;
        C0RO c0ro = this.A01;
        return iA06 + (c0ro != null ? c0ro.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AccessibilityAction(label=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC93724aA.A00(52));
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
