package p000X;

/* loaded from: classes8.dex */
public final class J88 {
    public C40334JAd A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof J88)) {
                J88 j88 = (J88) obj;
                if (C24750yX.areEqual(this.A01, j88.A01)) {
                    C40334JAd c40334JAd = this.A00;
                    C40334JAd c40334JAd2 = j88.A00;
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
