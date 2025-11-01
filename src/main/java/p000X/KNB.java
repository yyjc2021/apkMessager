package p000X;

/* loaded from: classes8.dex */
public final class KNB implements InterfaceC44174KsI {
    public C40317J9m A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KNB) {
                KNB knb = (KNB) obj;
                if (!C24750yX.areEqual(this.A01, knb.A01) || !C24750yX.areEqual(this.A00, knb.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AbstractC93734aB.A03(this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Success(prompt=");
        sbA0k.append(this.A01);
        sbA0k.append(", profilePhoto=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
