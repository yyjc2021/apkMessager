package p000X;

/* loaded from: classes6.dex */
public final class C4V extends AbstractC26039CPi {
    public final Object A00;
    public final Throwable A01;

    public C4V(Object obj, Throwable th) {
        C24750yX.A0G(th, 1);
        this.A01 = th;
        this.A00 = obj;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4V) {
                C4V c4v = (C4V) obj;
                if (!C24750yX.areEqual(this.A01, c4v.A01) || !C24750yX.areEqual(this.A00, c4v.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A01) + AnonymousClass001.A00(this.A00);
    }
}
