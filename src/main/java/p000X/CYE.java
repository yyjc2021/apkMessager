package p000X;

/* loaded from: classes6.dex */
public final class CYE {
    public int A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof CYE)) {
                CYE cye = (CYE) obj;
                if (!C24750yX.areEqual(this.A01, cye.A01) || this.A00 != cye.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC165637oT.A06(this, this.A01, Integer.valueOf(this.A00));
    }
}
