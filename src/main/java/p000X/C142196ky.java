package p000X;

/* renamed from: X.6ky */
/* loaded from: classes4.dex */
public final class C142196ky {
    public final int A00;
    public final String A01;

    public C142196ky(int i, String str) {
        this.A00 = i;
        this.A01 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C142196ky) {
                C142196ky c142196ky = (C142196ky) obj;
                if (this.A00 != c142196ky.A00 || !C24750yX.areEqual(this.A01, c142196ky.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, this.A00 * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MarkerIdentifier(id=");
        sbA0k.append(this.A00);
        sbA0k.append(", name=");
        sbA0k.append(this.A01);
        return C18P.A0o(sbA0k);
    }
}
