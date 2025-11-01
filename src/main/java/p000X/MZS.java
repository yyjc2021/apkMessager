package p000X;

import android.view.animation.Interpolator;

/* loaded from: classes9.dex */
public final class MZS {
    public Interpolator A00;
    public OYW A01;
    public Integer A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MZS) {
                MZS mzs = (MZS) obj;
                if (!C24750yX.areEqual(this.A01, mzs.A01) || !C24750yX.areEqual(this.A02, mzs.A02) || !C24750yX.areEqual(this.A00, mzs.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((C18N.A06(this.A01) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A02(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FoaLayoutUpdate(newConfig=");
        sbA0k.append(this.A01);
        sbA0k.append(C18M.A00(118));
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC93724aA.A00(222));
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
