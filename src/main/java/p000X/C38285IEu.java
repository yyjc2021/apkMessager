package p000X;

/* renamed from: X.IEu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38285IEu extends C0JW {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public Integer A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C38285IEu) {
                C38285IEu c38285IEu = (C38285IEu) obj;
                if (this.A05 != c38285IEu.A05 || this.A02 != c38285IEu.A02 || this.A00 != c38285IEu.A00 || this.A01 != c38285IEu.A01 || this.A04 != c38285IEu.A04 || this.A03 != c38285IEu.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A05;
        return (((((((((C18Q.A03(num, JEH.A00(num)) * 31) + this.A02) * 31) + this.A00) * 31) + this.A01) * 31) + this.A04) * 31) + this.A03;
    }
}
