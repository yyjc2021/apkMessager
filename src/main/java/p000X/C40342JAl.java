package p000X;

/* renamed from: X.JAl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40342JAl {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public boolean A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40342JAl) {
                C40342JAl c40342JAl = (C40342JAl) obj;
                if (!C24750yX.areEqual(this.A00, c40342JAl.A00) || !C24750yX.areEqual(this.A04, c40342JAl.A04) || this.A07 != c40342JAl.A07 || !C24750yX.areEqual(this.A06, c40342JAl.A06) || !C24750yX.areEqual(this.A05, c40342JAl.A05) || !C24750yX.areEqual(this.A01, c40342JAl.A01) || !C24750yX.areEqual(this.A03, c40342JAl.A03) || !C24750yX.areEqual(this.A02, c40342JAl.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((AbstractC56782gY.A01(AnonymousClass001.A04(this.A04, AbstractC93734aB.A03(this.A00)), this.A07) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A01)) * 31) + C18P.A05(this.A03)) * 31) + AbstractC93734aB.A04(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CanvasBottomsheetItemUiState(displayPrompt=");
        AbstractC36440HSv.A1H(sbA0k, this.A00);
        sbA0k.append(this.A04);
        sbA0k.append(", isSelected=");
        sbA0k.append(this.A07);
        sbA0k.append(", promptId=");
        sbA0k.append(this.A06);
        sbA0k.append(", promptFbt=");
        AbstractC36440HSv.A1J(sbA0k, this.A05);
        AbstractC36440HSv.A1L(sbA0k, this.A01);
        sbA0k.append(this.A03);
        sbA0k.append(", imagineType=");
        return AbstractC22360AkL.A0t(this.A02, sbA0k);
    }
}
