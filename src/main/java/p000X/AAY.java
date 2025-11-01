package p000X;

import com.facebook.messaging.montage.model.art.EffectItem;

/* loaded from: classes5.dex */
public final class AAY implements InterfaceC44421KwP {
    public final /* synthetic */ C176158Ke A00;

    public AAY(C176158Ke c176158Ke) {
        this.A00 = c176158Ke;
    }

    @Override // p000X.InterfaceC44421KwP
    public void CCN(String str, Throwable th) {
        AbstractC165617oR.A0W(str).A06("EffectBarPresenter", AbstractC10760Rg.A0Z("Failed to load Blur Background effect with effect ID ", str), th);
    }

    @Override // p000X.InterfaceC44421KwP
    public void CCq(EffectItem effectItem) {
        C24750yX.A0G(effectItem, 0);
        C78343kV.A03.A05("EffectBarPresenter", "Successfully loaded Blur Background effect", new Object[0]);
        C176158Ke c176158Ke = this.A00;
        ((C175608Hp) AbstractC29061Hl.A06(c176158Ke.A05, 67694)).A01 = effectItem;
        C176158Ke.A02(c176158Ke);
    }
}
