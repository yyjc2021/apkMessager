package p000X;

import java.util.List;

/* renamed from: X.8pS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186108pS {
    public String A00;
    public List A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C186108pS)) {
                C186108pS c186108pS = (C186108pS) obj;
                if (C24750yX.areEqual(this.A00, c186108pS.A00)) {
                    List list = this.A01;
                    List list2 = c186108pS.A01;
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
