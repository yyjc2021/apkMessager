package p000X;

/* loaded from: classes8.dex */
public final class J9N {
    public CharSequence A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J9N) {
                J9N j9n = (J9N) obj;
                if (!C24750yX.areEqual(this.A00, j9n.A00) || this.A01 != j9n.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(C18N.A06(this.A00), this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TruncationResult(text=");
        sbA0k.append((Object) this.A00);
        sbA0k.append(", wasTruncated=");
        return AbstractC36440HSv.A0i(sbA0k, this.A01);
    }
}
