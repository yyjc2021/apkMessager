package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8tS, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8tS extends C0JW {
    public final int A04;
    public final long A05;
    public final String A06;
    public long A02 = -1;
    public long A03 = -1;
    public int A01 = -1;
    public int A00 = -1;

    @NeverInline
    public C8tS(String str, int i, long j) {
        this.A04 = i;
        this.A05 = j;
        this.A06 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C8tS) {
                C8tS c8tS = (C8tS) obj;
                if (this.A04 != c8tS.A04 || this.A05 != c8tS.A05 || !C24750yX.areEqual(this.A06, c8tS.A06) || this.A02 != c8tS.A02 || this.A03 != c8tS.A03 || this.A01 != c8tS.A01 || this.A00 != c8tS.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A01(this.A03, AnonymousClass002.A01(this.A02, AnonymousClass001.A04(this.A06, AnonymousClass002.A01(this.A05, this.A04 * 31)))) + this.A01) * 31) + this.A00;
    }
}
