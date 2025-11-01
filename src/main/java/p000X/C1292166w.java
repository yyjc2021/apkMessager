package p000X;

/* renamed from: X.66w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1292166w extends C0JW {
    public final Integer A00;
    public final Integer A01;
    public final Integer A02;
    public final boolean A03;

    public C1292166w(Integer num, Integer num2, Integer num3, boolean z) {
        C24750yX.A0G(num, 1);
        C24750yX.A0G(num2, 2);
        this.A02 = num;
        this.A00 = num2;
        this.A01 = num3;
        this.A03 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1292166w) {
                C1292166w c1292166w = (C1292166w) obj;
                if (this.A02 != c1292166w.A02 || this.A00 != c1292166w.A00 || !C24750yX.areEqual(this.A01, c1292166w.A01) || this.A03 != c1292166w.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        String str2;
        int iIntValue = this.A02.intValue();
        switch (iIntValue) {
            case 1:
                str = "IMAGE";
                break;
            case 2:
                str = "VIDEO";
                break;
            case 3:
                str = "VIDEO_COVER_IMAGE";
                break;
            case 4:
                str = "OTHER";
                break;
            default:
                str = "UNDEFINED";
                break;
        }
        int iHashCode = (str.hashCode() + iIntValue) * 31;
        int iIntValue2 = this.A00.intValue();
        switch (iIntValue2) {
            case 1:
                str2 = "OFF_SCREEN";
                break;
            case 2:
                str2 = "ON_SCREEN";
                break;
            default:
                str2 = "UNDEFINED";
                break;
        }
        return AbstractC93734aB.A00((AbstractC93754aD.A05(str2, iIntValue2, iHashCode) + AnonymousClass001.A00(this.A01)) * 31, this.A03);
    }

    public String toString() {
        int iA00 = AbstractC152277Ak.A00(this.A02);
        int iA002 = AbstractC152287Al.A00(this.A00);
        Integer num = this.A01;
        String strA0Z = num != null ? AnonymousClass001.A0Z(num, ", d=", AnonymousClass001.A0k()) : "";
        String str = this.A03 ? ", cr" : "";
        StringBuilder sbA0n = AnonymousClass001.A0n("c=");
        sbA0n.append(iA00);
        sbA0n.append(", b=");
        sbA0n.append(iA002);
        sbA0n.append(strA0Z);
        return AnonymousClass001.A0e(str, sbA0n);
    }
}
