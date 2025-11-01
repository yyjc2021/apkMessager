package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes6.dex */
public final class CYH {
    public ImmutableList A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof CYH)) {
                CYH cyh = (CYH) obj;
                if (C24750yX.areEqual(this.A01, cyh.A01)) {
                    ImmutableList immutableList = this.A00;
                    ImmutableList immutableList2 = cyh.A00;
                    if (immutableList != null) {
                        if (!immutableList.equals(immutableList2)) {
                        }
                    } else if (immutableList2 != null) {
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
