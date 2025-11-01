package p000X;

import java.util.List;

/* renamed from: X.An1, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22523An1 {
    public final String A00;
    public final List A01;

    public C22523An1(String str, List list) {
        this.A00 = str;
        this.A01 = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C22523An1)) {
                C22523An1 c22523An1 = (C22523An1) obj;
                if (C24750yX.areEqual(this.A00, c22523An1.A00)) {
                    List list = this.A01;
                    List list2 = c22523An1.A01;
                    if (list != null) {
                        if (!list.equals(list2)) {
                        }
                    } else if (list2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC165637oT.A06(this, this.A00, this.A01);
    }
}
