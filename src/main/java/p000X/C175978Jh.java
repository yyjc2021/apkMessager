package p000X;

/* renamed from: X.8Jh */
/* loaded from: classes5.dex */
public final class C175978Jh extends C0JW {
    public long A00;
    public final long A01;
    public final String A02;

    public C175978Jh(long j, String str) {
        this.A01 = j;
        this.A02 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C175978Jh) {
                C175978Jh c175978Jh = (C175978Jh) obj;
                if (this.A01 != c175978Jh.A01 || !C24750yX.areEqual(this.A02, c175978Jh.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A02, C18O.A00(this.A01) * 31);
    }
}
