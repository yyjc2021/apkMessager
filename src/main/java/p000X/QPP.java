package p000X;

/* loaded from: classes10.dex */
public final class QPP {
    public C53682QWp A00;
    public C53682QWp A01;

    public synchronized C53682QWp A00() {
        C53682QWp c53682QWp;
        c53682QWp = this.A00;
        if (c53682QWp != null) {
            C53682QWp c53682QWp2 = c53682QWp.A01;
            this.A00 = c53682QWp2;
            if (c53682QWp2 == null) {
                this.A01 = null;
            }
        }
        return c53682QWp;
    }

    public synchronized void A01(C53682QWp c53682QWp) {
        C53682QWp c53682QWp2 = this.A01;
        if (c53682QWp2 != null) {
            c53682QWp2.A01 = c53682QWp;
            this.A01 = c53682QWp;
        } else {
            if (this.A00 != null) {
                throw AnonymousClass001.A0P("Head present, but no tail");
            }
            this.A01 = c53682QWp;
            this.A00 = c53682QWp;
        }
        notifyAll();
    }
}
