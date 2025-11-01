package p000X;

/* loaded from: classes8.dex */
public final class J9X {
    public String A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J9X) {
                J9X j9x = (J9X) obj;
                if (!C24750yX.areEqual(this.A00, j9x.A00) || this.A01 != j9x.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC93734aB.A03(this.A00), this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAISummarizeSection(content=");
        sbA0k.append(this.A00);
        sbA0k.append(", isFinal=");
        return AbstractC36440HSv.A0i(sbA0k, this.A01);
    }
}
