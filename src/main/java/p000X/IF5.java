package p000X;

import android.animation.TimeInterpolator;

/* loaded from: classes8.dex */
public final class IF5 extends C0JW {
    public final float A00;
    public final long A01;
    public final TimeInterpolator A02;

    public IF5(TimeInterpolator timeInterpolator, float f, long j) {
        this.A00 = f;
        this.A02 = timeInterpolator;
        this.A01 = j;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IF5) {
                IF5 if5 = (IF5) obj;
                if (Float.compare(this.A00, if5.A00) != 0 || !C24750yX.areEqual(this.A02, if5.A02) || this.A01 != if5.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A02, AbstractC36435HSq.A09(this.A00)) + C18O.A00(this.A01);
    }
}
