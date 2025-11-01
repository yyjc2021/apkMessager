package p000X;

/* loaded from: classes8.dex */
public final class KPV implements InterfaceC44196Kse {
    public int A00;
    public JZ7 A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KPV) {
                KPV kpv = (KPV) obj;
                if (this.A00 != kpv.A00 || !C24750yX.areEqual(this.A01, kpv.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, this.A00 * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Populated(index=");
        sbA0k.append(this.A00);
        sbA0k.append(", suggestion=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
