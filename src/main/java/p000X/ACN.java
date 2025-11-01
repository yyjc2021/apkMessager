package p000X;

import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;

/* loaded from: classes5.dex */
public final class ACN implements InterfaceC22103Afl {
    public final /* synthetic */ InterfaceC22260Aig A00;
    public final /* synthetic */ C175678Hw A01;

    public ACN(InterfaceC22260Aig interfaceC22260Aig, C175678Hw c175678Hw) {
        this.A01 = c175678Hw;
        this.A00 = interfaceC22260Aig;
    }

    @Override // p000X.InterfaceC22103Afl
    public void C1X(EffectItem effectItem) {
        C24750yX.A0G(effectItem, 0);
        C175678Hw c175678Hw = this.A01;
        C8I3 c8i3 = ((BaseItem) effectItem).A04;
        C24750yX.A0C(c8i3);
        if (!C175678Hw.A02(c8i3, c175678Hw)) {
            c175678Hw.A08 = false;
            return;
        }
        InterfaceC22260Aig interfaceC22260Aig = this.A00;
        C186998qy c186998qy = new C186998qy();
        c186998qy.A00 = effectItem;
        Integer num = C0RG.A06;
        c186998qy.A01 = num;
        C2N6.A07(num, "effectTrigger");
        interfaceC22260Aig.Cyc(new A26(c186998qy));
    }

    @Override // p000X.InterfaceC22103Afl
    public void C1d(EffectItem effectItem, Throwable th) {
    }
}
