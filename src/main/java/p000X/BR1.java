package p000X;

/* loaded from: classes6.dex */
public final class BR1 extends C0JW {
    public final HTZ A00;
    public final InterfaceC44543KyP A01;
    public final String A02;

    public BR1(HTZ htz, InterfaceC44543KyP interfaceC44543KyP, String str) {
        this.A02 = str;
        this.A01 = interfaceC44543KyP;
        this.A00 = htz;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BR1) {
                BR1 br1 = (BR1) obj;
                if (!C24750yX.areEqual(this.A02, br1.A02) || !C24750yX.areEqual(this.A01, br1.A01) || !C24750yX.areEqual(this.A00, br1.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AnonymousClass002.A03(this.A01, AbstractC93734aB.A03(this.A02)));
    }
}
