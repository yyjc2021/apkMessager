package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C3M extends C3N implements E7Y {
    public final long A00;
    public final long A01;
    public final String A02;

    public C3M(String str, long j, long j2) {
        C24750yX.A0G(str, 1);
        super.A00 = "ShowCode";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = str;
        this.A01 = j;
        this.A00 = j2;
    }

    @Override // p000X.E7Y
    public long B8I() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3M) {
                C3M c3m = (C3M) obj;
                if (!C24750yX.areEqual(this.A02, c3m.A02) || this.A01 != c3m.A01 || this.A00 != c3m.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = AnonymousClass002.A01(this.A01, AbstractC93734aB.A03(this.A02));
        long j = this.A00;
        return iA01 + ((int) (j ^ (j >>> 32)));
    }
}
