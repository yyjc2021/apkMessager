package p000X;

/* loaded from: classes8.dex */
public final class J8S {
    public int A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                J8S j8s = (J8S) obj;
                if (this.A00 != j8s.A00 || !this.A01.equals(j8s.A01) || !this.A02.equals(j8s.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36437HSs.A0M(this.A01, Integer.valueOf(this.A00), this.A02);
    }
}
