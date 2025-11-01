package p000X;

/* renamed from: X.Amr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22513Amr {
    public final C22423AlN A00;
    public final String A01;

    public C22513Amr(C22423AlN c22423AlN, String str) {
        this.A01 = str;
        this.A00 = c22423AlN;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C22513Amr)) {
                C22513Amr c22513Amr = (C22513Amr) obj;
                if (C24750yX.areEqual(this.A01, c22513Amr.A01)) {
                    C22423AlN c22423AlN = this.A00;
                    C22423AlN c22423AlN2 = c22513Amr.A00;
                    if (c22423AlN != null) {
                        if (!c22423AlN.equals(c22423AlN2)) {
                        }
                    } else if (c22423AlN2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC165637oT.A06(this, this.A01, this.A00);
    }
}
