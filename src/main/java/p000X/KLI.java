package p000X;

/* loaded from: classes8.dex */
public final class KLI implements InterfaceC44389Kvs {
    public AbstractC40100J0p A00;
    public CharSequence A01;
    public String A02;

    @Override // p000X.InterfaceC44389Kvs
    public boolean BbX() {
        return true;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KLI) {
                KLI kli = (KLI) obj;
                if (!C24750yX.areEqual(this.A01, kli.A01) || !C24750yX.areEqual(this.A02, kli.A02) || !C24750yX.areEqual(this.A00, kli.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, ((AnonymousClass001.A00(this.A01) * 31) + AbstractC93734aB.A04(this.A02)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Error(errorMessage=");
        sbA0k.append((Object) this.A01);
        sbA0k.append(", errorCta=");
        sbA0k.append(this.A02);
        sbA0k.append(", error=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
