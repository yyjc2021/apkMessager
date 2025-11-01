package p000X;

import android.view.DisplayCutout;

/* renamed from: X.0Jr */
/* loaded from: classes.dex */
public class C09260Jr extends AbstractC09120Jb {
    @Override // p000X.C08290Eo
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C09260Jr) {
                C0NR c0nr = (C0NR) obj;
                if (!C0FU.A00(this.A04, c0nr.A04) || !C0FU.A00(((C0NR) this).A00, c0nr.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C08290Eo
    public C0UL A05() {
        DisplayCutout displayCutout = this.A04.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new C0UL(displayCutout);
    }

    @Override // p000X.C08290Eo
    public C0A1 A06() {
        return C0A1.A01(null, this.A04.consumeDisplayCutout());
    }

    @Override // p000X.C08290Eo
    public int hashCode() {
        return this.A04.hashCode();
    }
}
