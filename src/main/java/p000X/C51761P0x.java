package p000X;

/* renamed from: X.P0x, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51761P0x extends C0JW {
    public long A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C51761P0x) {
                C51761P0x c51761P0x = (C51761P0x) obj;
                if (!C24750yX.areEqual(this.A04, c51761P0x.A04) || !C24750yX.areEqual(this.A03, c51761P0x.A03) || !C24750yX.areEqual(this.A02, c51761P0x.A02) || !C24750yX.areEqual(this.A01, c51761P0x.A01) || this.A00 != c51761P0x.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A01(this.A00, (AnonymousClass001.A04(this.A02, AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A04))) + C18P.A05(this.A01)) * 31) + ((int) (0 >>> 32))) * 31) + AbstractC56782gY.A00();
    }
}
