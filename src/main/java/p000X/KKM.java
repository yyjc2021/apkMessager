package p000X;

/* loaded from: classes8.dex */
public final class KKM implements InterfaceC44161Ks5 {
    public C1GB A00;
    public Object A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KKM) {
                KKM kkm = (KKM) obj;
                if (!C24750yX.areEqual(this.A00, kkm.A00) || !C24750yX.areEqual(this.A01, kkm.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A00) + AnonymousClass001.A00(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Child(component=");
        sbA0k.append(this.A00);
        sbA0k.append(", id=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
