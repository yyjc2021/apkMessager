package p000X;

/* renamed from: X.5rQ */
/* loaded from: classes4.dex */
public final class C123385rQ {
    public final C2GT A00;
    public final AnonymousClass488 A01;

    public C123385rQ(C2GT c2gt, AnonymousClass488 anonymousClass488) {
        this.A00 = c2gt;
        this.A01 = anonymousClass488;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C123385rQ c123385rQ = (C123385rQ) obj;
                if (!this.A00.equals(c123385rQ.A00) || !this.A01.equals(c123385rQ.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A00.hashCode() * 31) + this.A01.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PropertyHandle{ mTransitionId='");
        sbA0k.append(this.A00);
        sbA0k.append("', mProperty=");
        sbA0k.append(this.A01);
        return C18O.A0n(sbA0k);
    }
}
