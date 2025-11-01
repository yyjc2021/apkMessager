package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class J9T {
    public String A00;
    public List A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J9T) {
                J9T j9t = (J9T) obj;
                if (!C24750yX.areEqual(this.A00, j9t.A00) || !C24750yX.areEqual(this.A01, j9t.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AbstractC93734aB.A03(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineVideoPromptPiecesSection(title=");
        sbA0k.append(this.A00);
        sbA0k.append(", promptPieces=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
