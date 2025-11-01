package p000X;

/* renamed from: X.9hM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201539hM {
    public int A00;
    public int A01;
    public C113465Tw A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C201539hM)) {
                C201539hM c201539hM = (C201539hM) obj;
                if (C24750yX.areEqual(this.A03, c201539hM.A03) && this.A00 == c201539hM.A00 && this.A01 == c201539hM.A01) {
                    C113465Tw c113465Tw = this.A02;
                    C113465Tw c113465Tw2 = c201539hM.A02;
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
        return AbstractC165637oT.A08(this, this.A03, Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A02);
    }
}
