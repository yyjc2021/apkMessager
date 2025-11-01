package p000X;

import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D5U {
    public KQA A00;
    public KQA A01;
    public Set A02;
    public boolean A03;

    public D5U() {
        C18170lm c18170lm = C18170lm.A00;
        boolean zA1a = AbstractC22357AkI.A1a(c18170lm);
        this.A00 = null;
        this.A01 = null;
        this.A02 = c18170lm;
        this.A03 = zA1a;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final D5U A00(KQA kqa, KQA kqa2, Set set, boolean z) {
        C24750yX.A0G(set, 2);
        D5U d5u = new D5U();
        d5u.A00 = kqa;
        d5u.A01 = kqa2;
        d5u.A02 = set;
        d5u.A03 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return d5u;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof D5U) {
                D5U d5u = (D5U) obj;
                if (!C24750yX.areEqual(this.A00, d5u.A00) || !C24750yX.areEqual(this.A01, d5u.A01) || !C24750yX.areEqual(this.A02, d5u.A02) || this.A03 != d5u.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A02, ((AnonymousClass001.A00(this.A00) * 31) + AbstractC93734aB.A02(this.A01)) * 31), this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AutoplayState(currentPlayingIndex=");
        sbA0k.append(this.A00);
        sbA0k.append(", nextToPlay=");
        sbA0k.append(this.A01);
        sbA0k.append(", completedItems=");
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC36434HSp.A00(64));
        sbA0k.append(this.A03);
        return C18P.A0o(sbA0k);
    }
}
