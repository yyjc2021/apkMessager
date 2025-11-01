package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D5Y {
    public final C27623Cyo A00;
    public final List A01;
    public final List A02;
    public final List A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;

    public /* synthetic */ D5Y(C27623Cyo c27623Cyo, List list, int i, boolean z, boolean z2, boolean z3) {
        z = (i & 1) != 0 ? false : z;
        z2 = (i & 2) != 0 ? false : z2;
        List listA0D = AbstractC061004r.A0D(CKO.values());
        List listA0D2 = AbstractC061004r.A0D(CKO.values());
        z3 = (i & 32) != 0 ? false : z3;
        if ((i & 64) != 0) {
            c27623Cyo = new C27623Cyo();
            c27623Cyo.A00 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        List list2 = (i & 128) == 0 ? list : null;
        C24750yX.A0G(c27623Cyo, 7);
        this.A05 = z;
        this.A04 = z2;
        this.A06 = z2;
        this.A02 = listA0D;
        this.A03 = listA0D2;
        this.A07 = z3;
        this.A00 = c27623Cyo;
        this.A01 = list2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof D5Y) {
                D5Y d5y = (D5Y) obj;
                if (this.A05 != d5y.A05 || this.A04 != d5y.A04 || this.A06 != d5y.A06 || !C24750yX.areEqual(this.A02, d5y.A02) || !C24750yX.areEqual(this.A03, d5y.A03) || this.A07 != d5y.A07 || !C24750yX.areEqual(this.A00, d5y.A00) || !C24750yX.areEqual(this.A01, d5y.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A00, AbstractC56782gY.A01(AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A02, AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A05), this.A04), this.A06))), this.A07)) + AnonymousClass001.A00(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ThreadEmbodimentConfig(isEmbodimentEnabled=");
        sbA0k.append(this.A05);
        sbA0k.append(", doesVideoHaveAlphaMask=");
        sbA0k.append(this.A04);
        sbA0k.append(", isEmbodimentSegmentationEnabled=");
        sbA0k.append(this.A06);
        sbA0k.append(", enabledBackgroundAnimationTypes=");
        sbA0k.append(this.A02);
        sbA0k.append(", enabledBotAnimationTypes=");
        sbA0k.append(this.A03);
        sbA0k.append(", isGroupEmbodimentEnabled=");
        sbA0k.append(this.A07);
        sbA0k.append(", sergeantBuckleyDemoPrototypeConfig=");
        sbA0k.append(this.A00);
        sbA0k.append(", botParticipantProfiles=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public D5Y() {
        boolean z = false;
        this(null, 0 == true ? 1 : 0, 255, z, z, z);
    }
}
