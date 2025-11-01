package p000X;

import java.util.List;

/* renamed from: X.Jmn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41742Jmn {
    public final int A00;
    public final List A01;

    public C41742Jmn(List list, int i) {
        this.A01 = list;
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41742Jmn) {
                C41742Jmn c41742Jmn = (C41742Jmn) obj;
                if (!C24750yX.areEqual(this.A01, c41742Jmn.A01) || this.A00 != c41742Jmn.A00) {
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
        sbA0k.append("EditCanvasHistoryState(history=");
        sbA0k.append(this.A01);
        sbA0k.append(", currentIndex=");
        return AbstractC36440HSv.A0h(sbA0k, this.A00);
    }

    public C41742Jmn() {
        this(AnonymousClass001.A0t(), -1);
    }
}
