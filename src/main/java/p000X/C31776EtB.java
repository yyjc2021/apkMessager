package p000X;

/* renamed from: X.EtB */
/* loaded from: classes7.dex */
public final class C31776EtB extends C0JW implements HPI {
    public final String A00;
    public final boolean A01;

    public C31776EtB(boolean z, String str) {
        this.A01 = z;
        this.A00 = str;
    }

    @Override // p000X.HPI
    public boolean Adr() {
        return this.A01;
    }

    @Override // p000X.HPI
    public String BBC() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31776EtB) {
                C31776EtB c31776EtB = (C31776EtB) obj;
                if (this.A01 != c31776EtB.A01 || !C24750yX.areEqual(this.A00, c31776EtB.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A06(this.A01) + C18P.A05(this.A00);
    }

    public C31776EtB() {
        this(false, null);
    }
}
