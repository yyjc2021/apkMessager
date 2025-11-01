package p000X;

/* renamed from: X.9hD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201449hD {
    public int A00;
    public C113465Tw A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C201449hD)) {
                C201449hD c201449hD = (C201449hD) obj;
                if (C24750yX.areEqual(this.A02, c201449hD.A02) && this.A00 == c201449hD.A00) {
                    C113465Tw c113465Tw = this.A01;
                    C113465Tw c113465Tw2 = c201449hD.A01;
                    if (c113465Tw != null) {
                        if (!c113465Tw.equals(c113465Tw2)) {
                        }
                    } else if (c113465Tw2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC165637oT.A07(this, this.A02, Integer.valueOf(this.A00), this.A01);
    }
}
