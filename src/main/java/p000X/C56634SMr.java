package p000X;

/* renamed from: X.SMr, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56634SMr extends AbstractC39277Il6 {
    public String A00;

    @Override // p000X.AbstractC39277Il6
    public String A00() {
        return this.A00;
    }

    @Override // p000X.AbstractC39277Il6
    public String A01() {
        return "Thread data is null";
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof C56634SMr) || !C24750yX.areEqual(this.A00, ((C56634SMr) obj).A00)) {
                return false;
            }
            "Thread data is null".equals("Thread data is null");
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A00) + 411942525;
    }
}
