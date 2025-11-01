package p000X;

import java.util.List;

/* renamed from: X.JYq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40936JYq {
    public final List A00;
    public final boolean A01;

    public C40936JYq(List list, boolean z) {
        this.A01 = z;
        this.A00 = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40936JYq) {
                C40936JYq c40936JYq = (C40936JYq) obj;
                if (this.A01 != c40936JYq.A01 || !C24750yX.areEqual(this.A00, c40936JYq.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AbstractC93734aB.A06(this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RichResponseTableRow(isHeader=");
        sbA0k.append(this.A01);
        sbA0k.append(", cells=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
