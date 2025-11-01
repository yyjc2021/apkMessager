package p000X;

import java.util.List;

/* renamed from: X.Ipi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39479Ipi extends AbstractC40107J0w {
    public int A00;
    public List A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39479Ipi) {
                C39479Ipi c39479Ipi = (C39479Ipi) obj;
                if (!C24750yX.areEqual(this.A01, c39479Ipi.A01) || this.A00 != c39479Ipi.A00) {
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
        sbA0k.append("Success(listItems=");
        sbA0k.append(this.A01);
        sbA0k.append(", firstVScrollIndex=");
        return AbstractC36440HSv.A0h(sbA0k, this.A00);
    }
}
