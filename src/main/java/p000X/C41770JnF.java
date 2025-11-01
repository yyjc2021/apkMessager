package p000X;

/* renamed from: X.JnF */
/* loaded from: classes8.dex */
public final class C41770JnF {
    public final String A00;
    public final String A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;

    public C41770JnF() {
        this(null, null, false, false, false, false, true, false);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41770JnF) {
                C41770JnF c41770JnF = (C41770JnF) obj;
                if (this.A03 != c41770JnF.A03 || !C24750yX.areEqual(this.A01, c41770JnF.A01) || !C24750yX.areEqual(this.A00, c41770JnF.A00) || this.A04 != c41770JnF.A04 || this.A07 != c41770JnF.A07 || this.A02 != c41770JnF.A02 || this.A05 != c41770JnF.A05 || this.A06 != c41770JnF.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((((AbstractC93734aB.A06(this.A03) + C18P.A05(this.A01)) * 31) + AbstractC93734aB.A04(this.A00)) * 31, this.A04), this.A07), this.A02), this.A05), this.A06);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineFooterUiState(isDisabled=");
        sbA0k.append(this.A03);
        sbA0k.append(", prompt=");
        sbA0k.append(this.A01);
        sbA0k.append(", displayPrompt=");
        sbA0k.append(this.A00);
        sbA0k.append(", isTypedText=");
        sbA0k.append(this.A04);
        sbA0k.append(", useTextInputForDisabledPrompt=");
        sbA0k.append(this.A07);
        sbA0k.append(", alwaysShowAddOn=");
        sbA0k.append(this.A02);
        sbA0k.append(", shouldAutoFocusTextInput=");
        sbA0k.append(this.A05);
        sbA0k.append(", shouldClearTextOnFocus=");
        return AbstractC36440HSv.A0i(sbA0k, this.A06);
    }

    public C41770JnF(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.A03 = z;
        this.A01 = str;
        this.A00 = str2;
        this.A04 = z2;
        this.A07 = z3;
        this.A02 = z4;
        this.A05 = z5;
        this.A06 = z6;
    }
}
