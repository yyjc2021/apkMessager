package p000X;

/* loaded from: classes8.dex */
public final class J9S {
    public int A00;
    public C41906JrU A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J9S) {
                J9S j9s = (J9S) obj;
                if (this.A00 != j9s.A00 || !C24750yX.areEqual(this.A01, j9s.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, this.A00 * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ResultItem(id=");
        sbA0k.append(this.A00);
        sbA0k.append(", mediaItem=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
