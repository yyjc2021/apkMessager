package p000X;

/* renamed from: X.ErW, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31731ErW extends C0JW {
    public int A00;
    public long A01;
    public long A02;
    public String A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31731ErW) {
                C31731ErW c31731ErW = (C31731ErW) obj;
                if (this.A02 != c31731ErW.A02 || this.A01 != c31731ErW.A01 || !C24750yX.areEqual(this.A03, c31731ErW.A03) || !C24750yX.areEqual(this.A04, c31731ErW.A04) || this.A00 != c31731ErW.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A02;
        return AnonymousClass001.A04(this.A04, (AnonymousClass002.A01(this.A01, ((int) (j ^ (j >>> 32))) * 31) + C18P.A05(this.A03)) * 31) + this.A00;
    }
}
