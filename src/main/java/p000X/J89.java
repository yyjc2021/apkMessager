package p000X;

/* loaded from: classes8.dex */
public final class J89 {
    public C40334JAd A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof J89)) {
                J89 j89 = (J89) obj;
                if (C24750yX.areEqual(this.A01, j89.A01)) {
                    C40334JAd c40334JAd = this.A00;
                    C40334JAd c40334JAd2 = j89.A00;
                    if (c40334JAd != null) {
                        if (!c40334JAd.equals(c40334JAd2)) {
                        }
                    } else if (c40334JAd2 != null) {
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
