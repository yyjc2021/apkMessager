package p000X;

/* loaded from: classes8.dex */
public final class J9I {
    public String A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J9I) {
                J9I j9i = (J9I) obj;
                if (this.A01 != j9i.A01 || !C24750yX.areEqual(this.A00, j9i.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A00, AbstractC93734aB.A06(this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("UIState(regeneratingImage=");
        sbA0k.append(this.A01);
        sbA0k.append(", imageUrl=");
        return AbstractC22360AkL.A0t(this.A00, sbA0k);
    }
}
