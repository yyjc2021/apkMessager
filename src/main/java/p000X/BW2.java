package p000X;

import java.util.List;

/* loaded from: classes6.dex */
public final class BW2 extends C0JW implements InterfaceC21880Abz {
    public C194979Hm A00;
    public BTS A01;
    public CLN A02;
    public CLN A03;
    public C27610CyY A04;
    public Boolean A05;
    public List A06;
    public List A07;
    public boolean A08;
    public boolean A09;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BW2) {
                BW2 bw2 = (BW2) obj;
                if (!C24750yX.areEqual(this.A06, bw2.A06) || this.A08 != bw2.A08 || this.A03 != bw2.A03 || this.A02 != bw2.A02 || !C24750yX.areEqual(this.A04, bw2.A04) || !C24750yX.areEqual(this.A00, bw2.A00) || !C24750yX.areEqual(this.A01, bw2.A01) || !C24750yX.areEqual(this.A07, bw2.A07) || !C24750yX.areEqual(this.A05, bw2.A05) || this.A09 != bw2.A09) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((AnonymousClass002.A03(this.A07, (AnonymousClass002.A03(this.A00, (((AnonymousClass002.A03(this.A03, AbstractC56782gY.A01(C18N.A06(this.A06), this.A08)) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A05)) * 31, this.A09);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("HaloDetailsViewState(models=");
        sbA0k.append(this.A06);
        sbA0k.append(", showE2eeLabel=");
        sbA0k.append(this.A08);
        sbA0k.append(", screenToShow=");
        sbA0k.append(this.A03);
        sbA0k.append(", prevScreen=");
        sbA0k.append(this.A02);
        sbA0k.append(", cryptoKeysViewController=");
        sbA0k.append(this.A04);
        sbA0k.append(", reactionTrayModel=");
        sbA0k.append(this.A00);
        sbA0k.append(", selfParticipant=");
        sbA0k.append(this.A01);
        sbA0k.append(", remoteParticipants=");
        sbA0k.append(this.A07);
        sbA0k.append(", goingBack=");
        sbA0k.append(this.A05);
        sbA0k.append(", useNewCallSettings=");
        sbA0k.append(this.A09);
        return C18P.A0o(sbA0k);
    }
}
