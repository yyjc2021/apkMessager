package p000X;

/* renamed from: X.Lpd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46076Lpd extends C0JW {
    public int A00;
    public C46075Lpc A01;
    public C46090Lpv A02;
    public String A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46076Lpd) {
                C46076Lpd c46076Lpd = (C46076Lpd) obj;
                if (this.A00 != c46076Lpd.A00 || !C24750yX.areEqual(this.A03, c46076Lpd.A03) || !C24750yX.areEqual(this.A04, c46076Lpd.A04) || !C24750yX.areEqual(this.A02, c46076Lpd.A02) || !C24750yX.areEqual(this.A01, c46076Lpd.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AnonymousClass002.A03(this.A02, AnonymousClass001.A04(this.A04, AnonymousClass001.A04(this.A03, this.A00 * 31))));
    }
}
