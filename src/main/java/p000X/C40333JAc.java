package p000X;

/* renamed from: X.JAc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40333JAc {
    public int A00;
    public Integer A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40333JAc) {
                C40333JAc c40333JAc = (C40333JAc) obj;
                if (this.A00 != c40333JAc.A00 || !C24750yX.areEqual(this.A03, c40333JAc.A03) || !C24750yX.areEqual(this.A05, c40333JAc.A05) || !C24750yX.areEqual(this.A04, c40333JAc.A04) || !C24750yX.areEqual(this.A02, c40333JAc.A02) || !C24750yX.areEqual(this.A01, c40333JAc.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AnonymousClass001.A04(this.A05, AnonymousClass001.A04(this.A03, this.A00 * 31)) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A02)) * 31) + AbstractC93734aB.A02(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VoiceItem(index=");
        sbA0k.append(this.A00);
        sbA0k.append(", id=");
        AbstractC36440HSv.A1G(sbA0k, this.A03);
        sbA0k.append(this.A05);
        sbA0k.append(AbstractC22351AkC.A00(32));
        sbA0k.append(this.A04);
        sbA0k.append(", description=");
        sbA0k.append(this.A02);
        sbA0k.append(", backgroundColor=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
