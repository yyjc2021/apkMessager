package p000X;

/* loaded from: classes7.dex */
public final class EJS extends FQX {
    public final String A00;
    public final String A01;

    public EJS(String str, String str2) {
        this.A00 = str;
        this.A01 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EJS) {
                EJS ejs = (EJS) obj;
                if (!C24750yX.areEqual(this.A00, ejs.A00) || !C24750yX.areEqual(this.A01, ejs.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AbstractC93734aB.A03(this.A00));
    }
}
