package p000X;

import java.util.Collection;

/* renamed from: X.NhB */
/* loaded from: classes9.dex */
public final class C49128NhB implements OXX {
    public final /* synthetic */ LV2 A00;

    public C49128NhB(LV2 lv2) {
        this.A00 = lv2;
    }

    @Override // p000X.OXX
    public void AAg() {
        C48213Mw2 c48213Mw2 = this.A00.A00.A07;
        MGB mgb = MGB.A02;
        C24750yX.A0G(c48213Mw2, 1);
        BTQ btq = c48213Mw2.A0J;
        btq.A02 = AbstractC12100Xa.A0e(C24750yX.A07(mgb), (Collection) btq.A02);
    }

    @Override // p000X.OXX
    public void BqZ(int i) {
        MGB mgb;
        C48213Mw2 c48213Mw2 = this.A00.A00.A07;
        if (i == 1) {
            mgb = MGB.A04;
        } else if (i == 2) {
            mgb = MGB.A03;
        } else {
            if (i != 3) {
                throw AbstractC10760Rg.A03("SystemAutofillEventType - Unknown type: ", i);
            }
            mgb = MGB.A05;
        }
        C24750yX.A0G(c48213Mw2, 1);
        BTQ btq = c48213Mw2.A0J;
        btq.A02 = AbstractC12100Xa.A0e(C24750yX.A07(mgb), (Collection) btq.A02);
    }

    @Override // p000X.OXX
    public void CjX() {
        NG9 ng9 = this.A00.A00;
        C24750yX.A0G(ng9.A0D, 0);
        NJ8.A01(EnumC46581MGk.A0A, ng9, 1);
    }
}
