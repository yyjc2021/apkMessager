package p000X;

/* renamed from: X.LqR, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46105LqR extends C0JW {
    public final int A00;
    public final int A01;
    public final long A02;
    public final String A03;

    public C46105LqR(int i, int i2, String str, long j) {
        C24750yX.A0G(str, 1);
        this.A03 = str;
        this.A02 = j;
        this.A01 = i;
        this.A00 = i2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46105LqR) {
                C46105LqR c46105LqR = (C46105LqR) obj;
                if (!C24750yX.areEqual(this.A03, c46105LqR.A03) || this.A02 != c46105LqR.A02 || this.A01 != c46105LqR.A01 || this.A00 != c46105LqR.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC22364AkP.A00(this.A02, AbstractC93734aB.A03(this.A03)) + this.A01) * 31) + this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("OdinToken(token=");
        sbA0k.append(this.A03);
        sbA0k.append(", tokenId=");
        sbA0k.append(this.A02);
        sbA0k.append(", startIndex=");
        sbA0k.append(this.A01);
        sbA0k.append(", endIndex=");
        return AbstractC36440HSv.A0h(sbA0k, this.A00);
    }
}
