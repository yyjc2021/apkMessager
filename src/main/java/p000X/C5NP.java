package p000X;

/* renamed from: X.5NP, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5NP {
    public final Object A00;
    public final Throwable A01;

    public C5NP(Object obj) {
        this.A00 = obj;
        this.A01 = null;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof C5NP)) {
                return false;
            }
            C5NP c5np = (C5NP) obj;
            Object obj2 = this.A00;
            if (obj2 == null || !obj2.equals(c5np.A00)) {
                Throwable th = this.A01;
                if (th == null || c5np.A01 == null) {
                    return false;
                }
                return th.toString().equals(th.toString());
            }
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A00, this.A01);
    }

    public C5NP(Throwable th) {
        this.A01 = th;
        this.A00 = null;
    }
}
