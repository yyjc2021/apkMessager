package p000X;

/* loaded from: classes6.dex */
public final class C0B extends CPB {
    public EnumC25989CMj A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C0B) {
                C0B c0b = (C0B) obj;
                if (!C24750yX.areEqual(this.A01, c0b.A01) || this.A00 != c0b.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AbstractC93734aB.A03(this.A01));
    }
}
