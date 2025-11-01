package p000X;

import com.facebook.messaging.montage.model.art.EffectItem;

/* loaded from: classes8.dex */
public final class KCY implements InterfaceC22103Afl {

    /* renamed from: $t */
    public final int f2391$t;
    public final Object A00;

    public KCY(Object obj, int i) {
        this.f2391$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC22103Afl
    public void C1X(EffectItem effectItem) {
        if (this.f2391$t != 0) {
            C1928898c.A01((C1928898c) ((C37828HyN) this.A00).A01.get(), C1928898c.A0A);
            return;
        }
        C24750yX.A0G(effectItem, 0);
        C42579KCz c42579KCz = (C42579KCz) this.A00;
        C42579KCz.A00(c42579KCz).setVisibility(8);
        C42579KCz.A01(c42579KCz, effectItem);
    }

    @Override // p000X.InterfaceC22103Afl
    public void C1d(EffectItem effectItem, Throwable th) {
        if (this.f2391$t == 0) {
            C42579KCz.A00((C42579KCz) this.A00).setVisibility(8);
            C18960nH.A0G("SelfieCameraModeController", "Unable to apply selfie effect");
        }
    }
}
