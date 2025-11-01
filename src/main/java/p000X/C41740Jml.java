package p000X;

import java.util.List;

/* renamed from: X.Jml */
/* loaded from: classes8.dex */
public final class C41740Jml {
    public final int A00;
    public final List A01;

    public C41740Jml(List list, int i) {
        this.A01 = list;
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41740Jml) {
                C41740Jml c41740Jml = (C41740Jml) obj;
                if (!C24750yX.areEqual(this.A01, c41740Jml.A01) || this.A00 != c41740Jml.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A01) + this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EditHistoryState(history=");
        sbA0k.append(this.A01);
        sbA0k.append(", currentIndex=");
        return AbstractC36440HSv.A0h(sbA0k, this.A00);
    }

    public C41740Jml() {
        this(AnonymousClass001.A0t(), -1);
    }
}
