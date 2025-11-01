package p000X;

/* renamed from: X.Jmr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41746Jmr {
    public final String A00;
    public final boolean A01;

    public C41746Jmr(String str, boolean z) {
        this.A00 = str;
        this.A01 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41746Jmr) {
                C41746Jmr c41746Jmr = (C41746Jmr) obj;
                if (!C24750yX.areEqual(this.A00, c41746Jmr.A00) || this.A01 != c41746Jmr.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(C18P.A05(this.A00) * 31, this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ErrorInfo(errorMessage=");
        sbA0k.append(this.A00);
        sbA0k.append(", canRetry=");
        return AbstractC36440HSv.A0i(sbA0k, this.A01);
    }

    public C41746Jmr() {
        this(null, true);
    }
}
