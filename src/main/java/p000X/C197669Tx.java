package p000X;

/* renamed from: X.9Tx */
/* loaded from: classes5.dex */
public final class C197669Tx extends AbstractC185448no {
    public int A00;
    public int A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C197669Tx) {
                C197669Tx c197669Tx = (C197669Tx) obj;
                if (!C24750yX.areEqual(this.A02, c197669Tx.A02) || this.A01 != c197669Tx.A01 || this.A00 != c197669Tx.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC93734aB.A03(this.A02) + this.A01) * 31) + this.A00;
    }
}
