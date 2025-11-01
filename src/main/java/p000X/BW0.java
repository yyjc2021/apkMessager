package p000X;

import java.util.List;

/* loaded from: classes6.dex */
public final class BW0 extends C0JW implements InterfaceC21880Abz {
    public EnumC25967CLn A00;
    public String A01;
    public List A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BW0) {
                BW0 bw0 = (BW0) obj;
                if (this.A00 != bw0.A00 || !C24750yX.areEqual(this.A02, bw0.A02) || this.A03 != bw0.A03 || !C24750yX.areEqual(this.A01, bw0.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AnonymousClass002.A03(this.A02, C18N.A06(this.A00)), this.A03) + C18P.A05(this.A01);
    }
}
