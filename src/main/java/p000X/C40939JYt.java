package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.JYt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40939JYt {
    public Integer A00;
    public String A01;

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "KEYWORD";
            case 2:
                return "STRING";
            case 3:
                return "COMMENT";
            case 4:
                return "FUNCTION";
            case 5:
                return "NUMBER";
            case 6:
                return "OPERATOR";
            default:
                return "CODE";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40939JYt) {
                C40939JYt c40939JYt = (C40939JYt) obj;
                if (!C24750yX.areEqual(this.A01, c40939JYt.A01) || this.A00 != c40939JYt.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = AbstractC93734aB.A03(this.A01);
        Integer num = this.A00;
        return iA03 + C18Q.A03(num, A00(num));
    }

    public String toString() {
        String str = this.A01;
        Integer num = this.A00;
        return AbstractC36439HSu.A0s("SyntaxHighlightedCodeSnippet(snippetText=", str, ", syntaxType=", num != null ? A00(num) : StrictModeDI.empty);
    }
}
