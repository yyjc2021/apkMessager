package p000X;

/* loaded from: classes6.dex */
public final class C0G extends AbstractC26073CQq {
    public C23924BRb A00;
    public C41769JnE A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C0G) {
                C0G c0g = (C0G) obj;
                if (!C24750yX.areEqual(this.A00, c0g.A00) || !C24750yX.areEqual(this.A01, c0g.A01) || !C24750yX.areEqual(this.A02, c0g.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A02, AnonymousClass002.A03(this.A01, C18N.A06(this.A00)));
    }
}
