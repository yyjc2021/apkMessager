package p000X;

/* renamed from: X.SHd, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56546SHd extends C0JW implements U6Y {
    public final String A00;
    public final String A01;

    public C56546SHd(String str, String str2) {
        C24750yX.A0G(str, 1);
        this.A01 = str;
        this.A00 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C56546SHd) {
                C56546SHd c56546SHd = (C56546SHd) obj;
                if (!C24750yX.areEqual(this.A01, c56546SHd.A01) || !C24750yX.areEqual(this.A00, c56546SHd.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A01) + C18P.A05(this.A00);
    }
}
