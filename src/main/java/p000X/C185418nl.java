package p000X;

import java.util.Set;

/* renamed from: X.8nl */
/* loaded from: classes5.dex */
public final class C185418nl extends C0JW {
    public final int A00;
    public final int A01;
    public final Set A02;
    public final Set A03;
    public final boolean A04;

    public C185418nl(Set set, Set set2, int i, int i2, boolean z) {
        this.A04 = z;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = set;
        this.A03 = set2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C185418nl) {
                C185418nl c185418nl = (C185418nl) obj;
                if (this.A04 != c185418nl.A04 || this.A01 != c185418nl.A01 || this.A00 != c185418nl.A00 || !C24750yX.areEqual(this.A02, c185418nl.A02) || !C24750yX.areEqual(this.A03, c185418nl.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A03, AnonymousClass002.A03(this.A02, (((AbstractC93734aB.A06(this.A04) + this.A01) * 31) + this.A00) * 31));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("GridConfigurationUpdatedAction(scrollable=");
        sbA0k.append(this.A04);
        sbA0k.append(", rowCount=");
        sbA0k.append(this.A01);
        sbA0k.append(", columnCount=");
        sbA0k.append(this.A00);
        sbA0k.append(", participantsInBottomRow=");
        sbA0k.append(this.A02);
        sbA0k.append(", participantsInTopRow=");
        return AnonymousClass001.A0a(this.A03, sbA0k);
    }
}
