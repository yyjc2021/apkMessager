package p000X;

/* renamed from: X.J9a, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40305J9a {
    public int A00;
    public JZ7 A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40305J9a) {
                C40305J9a c40305J9a = (C40305J9a) obj;
                if (this.A00 != c40305J9a.A00 || !C24750yX.areEqual(this.A01, c40305J9a.A01)) {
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
        sbA0k.append("SuggestionStream(index=");
        sbA0k.append(this.A00);
        sbA0k.append(", suggestion=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
