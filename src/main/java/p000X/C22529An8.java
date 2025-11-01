package p000X;

import java.util.List;
import java.util.Set;

/* renamed from: X.An8, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22529An8 {
    public final String A00;
    public final List A01;
    public final Set A02;

    public C22529An8(String str, List list, Set set) {
        this.A00 = str;
        this.A02 = set;
        this.A01 = list;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
    
        if (r1.equals(r0) == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C22529An8)) {
                C22529An8 c22529An8 = (C22529An8) obj;
                if (C24750yX.areEqual(this.A00, c22529An8.A00)) {
                    Set set = this.A02;
                    Set set2 = c22529An8.A02;
                    if (set == null) {
                        if (set2 != null) {
                            return false;
                        }
                    }
                    List list = this.A01;
                    List list2 = c22529An8.A01;
                    if (list != null) {
                        if (!list.equals(list2)) {
                            return false;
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
        return AbstractC165637oT.A07(this, this.A00, this.A02, this.A01);
    }
}
