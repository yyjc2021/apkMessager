package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TFq {
    public C58741Tbs A03 = null;
    public C58741Tbs A00 = null;
    public C58741Tbs A01 = null;
    public C58741Tbs A02 = null;

    public TFq() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof TFq)) {
                TFq tFq = (TFq) obj;
                if (!C24750yX.areEqual(this.A03, tFq.A03) || !C24750yX.areEqual(this.A00, tFq.A00) || !C24750yX.areEqual(this.A01, tFq.A01) || !C24750yX.areEqual(this.A02, tFq.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = ((((AnonymousClass001.A03(this.A03) * 31) + AnonymousClass001.A03(this.A00)) * 31) + AnonymousClass001.A03(this.A01)) * 31;
        C58741Tbs c58741Tbs = this.A02;
        return iA03 + (c58741Tbs != null ? c58741Tbs.hashCode() : 0);
    }
}
