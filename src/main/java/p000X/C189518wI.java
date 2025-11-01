package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Set;

/* renamed from: X.8wI */
/* loaded from: classes5.dex */
public final class C189518wI extends C0JW {
    public final int A00;
    public final int A01;
    public final AbstractC198759aF A02;
    public final Set A03;
    public final Set A04;
    public final boolean A05;

    @NeverInline
    public C189518wI(AbstractC198759aF abstractC198759aF, Set set, Set set2, int i, int i2, boolean z) {
        this.A02 = abstractC198759aF;
        this.A05 = z;
        this.A01 = i;
        this.A00 = i2;
        this.A03 = set;
        this.A04 = set2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C189518wI) {
                C189518wI c189518wI = (C189518wI) obj;
                if (!C24750yX.areEqual(this.A02, c189518wI.A02) || this.A05 != c189518wI.A05 || this.A01 != c189518wI.A01 || this.A00 != c189518wI.A00 || !C24750yX.areEqual(this.A03, c189518wI.A03) || !C24750yX.areEqual(this.A04, c189518wI.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A04, AnonymousClass002.A03(this.A03, (((AbstractC56782gY.A01(C18N.A06(this.A02), this.A05) + this.A01) * 31) + this.A00) * 31));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("GridState(layoutState=");
        sbA0k.append(this.A02);
        sbA0k.append(", scrollable=");
        sbA0k.append(this.A05);
        sbA0k.append(", rowCount=");
        sbA0k.append(this.A01);
        sbA0k.append(", columnCount=");
        sbA0k.append(this.A00);
        sbA0k.append(", participantsInBottomRow=");
        sbA0k.append(this.A03);
        sbA0k.append(", participantsInTopRow=");
        return AnonymousClass001.A0a(this.A04, sbA0k);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C189518wI() {
        C93R c93r = C93R.A00;
        C18170lm c18170lm = C18170lm.A00;
        this(c93r, c18170lm, c18170lm, 0, 0, false);
    }
}
