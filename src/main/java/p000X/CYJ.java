package p000X;

/* loaded from: classes6.dex */
public final class CYJ {
    public C57162hE A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof CYJ)) {
                CYJ cyj = (CYJ) obj;
                if (C24750yX.areEqual(this.A01, cyj.A01)) {
                    C57162hE c57162hE = this.A00;
                    C57162hE c57162hE2 = cyj.A00;
                    if (c57162hE != null) {
                        if (!c57162hE.equals(c57162hE2)) {
                        }
                    } else if (c57162hE2 != null) {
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
