package p000X;

/* renamed from: X.Amq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22512Amq {
    public final C22423AlN A00;
    public final String A01;

    public C22512Amq(C22423AlN c22423AlN, String str) {
        this.A01 = str;
        this.A00 = c22423AlN;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C22512Amq)) {
                C22512Amq c22512Amq = (C22512Amq) obj;
                if (C24750yX.areEqual(this.A01, c22512Amq.A01)) {
                    C22423AlN c22423AlN = this.A00;
                    C22423AlN c22423AlN2 = c22512Amq.A00;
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
