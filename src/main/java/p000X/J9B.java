package p000X;

/* loaded from: classes8.dex */
public final class J9B {
    public InterfaceC30062E6z A00;
    public JPE A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J9B) {
                J9B j9b = (J9B) obj;
                if (!C24750yX.areEqual(this.A00, j9b.A00) || !C24750yX.areEqual(this.A01, j9b.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PrefetchToken(args=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC93724aA.A00(520));
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
