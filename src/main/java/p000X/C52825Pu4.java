package p000X;

import com.google.common.base.Objects;

/* renamed from: X.Pu4 */
/* loaded from: classes10.dex */
public final class C52825Pu4 {
    public int A00;
    public int A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C52825Pu4) {
                C52825Pu4 c52825Pu4 = (C52825Pu4) obj;
                if (this.A00 != c52825Pu4.A00 || this.A01 != c52825Pu4.A01 || !Objects.equal(this.A03, c52825Pu4.A03) || !Objects.equal(this.A02, c52825Pu4.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC44814L6t.A03(this.A03, this.A02, Integer.valueOf(this.A00), Integer.valueOf(this.A01));
    }
}
