package p000X;

import java.util.List;

/* loaded from: classes6.dex */
public final class BV7 extends C0JW implements E6L {
    public BTJ A00;
    public List A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BV7) {
                BV7 bv7 = (BV7) obj;
                if (!C24750yX.areEqual(this.A00, bv7.A00) || !C24750yX.areEqual(this.A01, bv7.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }
}
