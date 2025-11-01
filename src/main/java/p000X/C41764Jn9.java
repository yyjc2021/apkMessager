package p000X;

/* renamed from: X.Jn9 */
/* loaded from: classes8.dex */
public final class C41764Jn9 {
    public final int A00;
    public final int A01;
    public final InterfaceC44186KsU A02;
    public final C40921JYa A03;
    public final String A04;
    public final String A05;

    public C41764Jn9() {
        this(KOI.A00, null, null, null, 50, 0);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41764Jn9) {
                C41764Jn9 c41764Jn9 = (C41764Jn9) obj;
                if (!C24750yX.areEqual(this.A05, c41764Jn9.A05) || !C24750yX.areEqual(this.A04, c41764Jn9.A04) || !C24750yX.areEqual(this.A02, c41764Jn9.A02) || this.A01 != c41764Jn9.A01 || !C24750yX.areEqual(this.A03, c41764Jn9.A03) || this.A00 != c41764Jn9.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AnonymousClass002.A03(this.A02, ((C18P.A05(this.A05) * 31) + C18P.A05(this.A04)) * 31) + this.A01) * 31) + AbstractC93734aB.A02(this.A03)) * 31) + this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("UIState(promptText=");
        sbA0k.append(this.A05);
        sbA0k.append(", promptContextToken=");
        sbA0k.append(this.A04);
        sbA0k.append(", responseBodyState=");
        sbA0k.append(this.A02);
        sbA0k.append(", bottomSheetHeightPercent=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC22351AkC.A00(203));
        sbA0k.append(this.A03);
        sbA0k.append(", bottomPaddingPx=");
        return AbstractC36440HSv.A0h(sbA0k, this.A00);
    }

    public C41764Jn9(InterfaceC44186KsU interfaceC44186KsU, C40921JYa c40921JYa, String str, String str2, int i, int i2) {
        this.A05 = str;
        this.A04 = str2;
        this.A02 = interfaceC44186KsU;
        this.A01 = i;
        this.A03 = c40921JYa;
        this.A00 = i2;
    }
}
