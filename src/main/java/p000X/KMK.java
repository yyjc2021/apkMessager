package p000X;

/* loaded from: classes8.dex */
public final class KMK implements InterfaceC44170KsE {
    public final CharSequence A00;
    public final String A01;

    public KMK(String str, CharSequence charSequence) {
        C24750yX.A0G(charSequence, 1);
        this.A00 = charSequence;
        this.A01 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KMK) {
                KMK kmk = (KMK) obj;
                if (!C24750yX.areEqual(this.A00, kmk.A00) || !C24750yX.areEqual(this.A01, kmk.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A00) + C18P.A05(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PromptSubmitted(prompt=");
        sbA0k.append((Object) this.A00);
        sbA0k.append(", displayPrompt=");
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }
}
