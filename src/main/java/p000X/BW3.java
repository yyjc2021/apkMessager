package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BW3 extends C0JW implements InterfaceC21880Abz {
    public List A00;
    public boolean A01;
    public boolean A02;

    public BW3() {
        C17700kr c17700kr = C17700kr.A00;
        boolean zA1Y = AbstractC22357AkI.A1Y(c17700kr);
        this.A01 = true;
        this.A00 = c17700kr;
        this.A02 = zA1Y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BW3) {
                BW3 bw3 = (BW3) obj;
                if (this.A01 != bw3.A01 || !C24750yX.areEqual(this.A00, bw3.A00) || this.A02 != bw3.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A00, AbstractC93734aB.A06(this.A01)), this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SettingsViewState(isRoom=");
        sbA0k.append(this.A01);
        sbA0k.append(", models=");
        sbA0k.append(this.A00);
        sbA0k.append(", useNewCallSettings=");
        sbA0k.append(this.A02);
        return C18P.A0o(sbA0k);
    }
}
