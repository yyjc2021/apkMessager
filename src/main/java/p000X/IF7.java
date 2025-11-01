package p000X;

import android.animation.Animator;

/* loaded from: classes8.dex */
public final class IF7 extends C0JW {
    public String A03 = "";
    public boolean A04 = true;
    public int A01 = 1;
    public Animator.AnimatorListener A02 = null;
    public float A00 = 0.0f;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IF7) {
                IF7 if7 = (IF7) obj;
                if (!C24750yX.areEqual(this.A03, if7.A03) || this.A04 != if7.A04 || this.A01 != if7.A01 || !C24750yX.areEqual(this.A02, if7.A02) || Float.compare(this.A00, if7.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B((((AbstractC56782gY.A01(AbstractC93734aB.A03(this.A03), this.A04) + this.A01) * 31) + AnonymousClass001.A00(this.A02)) * 31, this.A00);
    }
}
