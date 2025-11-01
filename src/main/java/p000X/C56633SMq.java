package p000X;

/* renamed from: X.SMq, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56633SMq extends AbstractC46464M2w {
    public final long A00;
    public final String A01;

    public C56633SMq(String str, long j) {
        C24750yX.A0G(str, 1);
        this.A01 = str;
        this.A00 = j;
    }

    @Override // p000X.AbstractC46464M2w
    public long A00() {
        return this.A00;
    }

    @Override // p000X.AbstractC46464M2w
    public String A01() {
        return this.A01;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C56633SMq) {
                C56633SMq c56633SMq = (C56633SMq) obj;
                if (!C24750yX.areEqual(this.A01, c56633SMq.A01) || this.A00 != c56633SMq.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A01) + C18O.A00(this.A00);
    }
}
