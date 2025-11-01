package p000X;

/* loaded from: classes8.dex */
public final class J9U {
    public J16 A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J9U) {
                J9U j9u = (J9U) obj;
                if (!C24750yX.areEqual(this.A01, j9u.A01) || !C24750yX.areEqual(this.A00, j9u.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AbstractC93734aB.A03(this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DeterministicAskMetaAiUIState(prompt=");
        sbA0k.append(this.A01);
        sbA0k.append(", content=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
