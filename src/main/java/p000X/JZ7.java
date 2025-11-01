package p000X;

/* loaded from: classes8.dex */
public final class JZ7 {
    public final String A00;
    public final String A01;
    public final boolean A02;

    public JZ7(String str, String str2, boolean z) {
        C24750yX.A0G(str, 1);
        this.A01 = str;
        this.A00 = str2;
        this.A02 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZ7) {
                JZ7 jz7 = (JZ7) obj;
                if (!C24750yX.areEqual(this.A01, jz7.A01) || !C24750yX.areEqual(this.A00, jz7.A00) || this.A02 != jz7.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((AbstractC93734aB.A03(this.A01) + C18P.A05(this.A00)) * 31, this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("WriteSuggestion(text=");
        sbA0k.append(this.A01);
        sbA0k.append(", suggestionId=");
        sbA0k.append(this.A00);
        sbA0k.append(", isPrefetched=");
        return AbstractC36440HSv.A0i(sbA0k, this.A02);
    }
}
