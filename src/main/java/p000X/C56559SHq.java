package p000X;

/* renamed from: X.SHq, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56559SHq extends C0JW implements OSF {
    public SZY A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C56559SHq) {
                C56559SHq c56559SHq = (C56559SHq) obj;
                if (!C24750yX.areEqual(this.A00, c56559SHq.A00) || !C24750yX.areEqual(this.A01, c56559SHq.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A00) + C18P.A05(this.A01);
    }
}
