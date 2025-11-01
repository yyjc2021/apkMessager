package p000X;

/* renamed from: X.JAk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40341JAk {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40341JAk) {
                C40341JAk c40341JAk = (C40341JAk) obj;
                if (!C24750yX.areEqual(this.A06, c40341JAk.A06) || !C24750yX.areEqual(this.A07, c40341JAk.A07) || !C24750yX.areEqual(this.A00, c40341JAk.A00) || !C24750yX.areEqual(this.A04, c40341JAk.A04) || !C24750yX.areEqual(this.A05, c40341JAk.A05) || !C24750yX.areEqual(this.A01, c40341JAk.A01) || !C24750yX.areEqual(this.A03, c40341JAk.A03) || !C24750yX.areEqual(this.A02, c40341JAk.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AnonymousClass001.A04(this.A04, AnonymousClass001.A04(this.A00, ((C18P.A05(this.A06) * 31) + C18P.A05(this.A07)) * 31)) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A01)) * 31) + C18P.A05(this.A03)) * 31) + AbstractC93734aB.A04(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EditCanvasSuggestionItem(promptId=");
        sbA0k.append(this.A06);
        sbA0k.append(", promptSuperscript=");
        sbA0k.append(this.A07);
        sbA0k.append(", displayPrompt=");
        AbstractC36440HSv.A1H(sbA0k, this.A00);
        sbA0k.append(this.A04);
        sbA0k.append(", promptFbt=");
        AbstractC36440HSv.A1J(sbA0k, this.A05);
        AbstractC36440HSv.A1L(sbA0k, this.A01);
        sbA0k.append(this.A03);
        sbA0k.append(", imagineType=");
        return AbstractC22360AkL.A0t(this.A02, sbA0k);
    }
}
