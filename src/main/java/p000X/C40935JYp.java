package p000X;

/* renamed from: X.JYp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40935JYp {
    public final String A00;
    public final String A01;

    public C40935JYp(String str, String str2) {
        this.A00 = str;
        this.A01 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40935JYp) {
                C40935JYp c40935JYp = (C40935JYp) obj;
                if (!C24750yX.areEqual(this.A00, c40935JYp.A00) || !C24750yX.areEqual(this.A01, c40935JYp.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AbstractC93734aB.A03(this.A00));
    }

    public String toString() {
        return AbstractC36439HSu.A0s("RichResponseCodeBlock(code=", this.A00, ", type=", this.A01);
    }
}
