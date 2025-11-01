package p000X;

/* renamed from: X.9gu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201339gu {
    public C147186tn A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C201339gu)) {
                C201339gu c201339gu = (C201339gu) obj;
                if (C24750yX.areEqual(this.A01, c201339gu.A01)) {
                    C147186tn c147186tn = this.A00;
                    C147186tn c147186tn2 = c201339gu.A00;
                    if (c147186tn != null) {
                        if (!c147186tn.equals(c147186tn2)) {
                        }
                    } else if (c147186tn2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC165637oT.A06(this, this.A01, this.A00);
    }
}
