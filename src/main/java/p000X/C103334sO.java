package p000X;

/* renamed from: X.4sO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C103334sO {
    public EnumC101844pI A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C103334sO) {
                C103334sO c103334sO = (C103334sO) obj;
                if (!C24750yX.areEqual(this.A01, c103334sO.A01) || this.A00 != c103334sO.A00) {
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
        sbA0k.append("IdAndState(id=");
        sbA0k.append(this.A01);
        sbA0k.append(", state=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
