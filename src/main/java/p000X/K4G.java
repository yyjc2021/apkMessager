package p000X;

import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;

/* loaded from: classes8.dex */
public final class K4G implements OW8 {
    public final /* synthetic */ InterfaceC44282Ku3 A00;
    public final /* synthetic */ C175698Hy A01;
    public final /* synthetic */ EffectItem A02;

    public K4G(InterfaceC44282Ku3 interfaceC44282Ku3, C175698Hy c175698Hy, EffectItem effectItem) {
        this.A01 = c175698Hy;
        this.A02 = effectItem;
        this.A00 = interfaceC44282Ku3;
    }

    @Override // p000X.OW8
    public void BwZ() {
        ((MZV) C273418w.A0D(this.A01.A01)).A02(((BaseItem) this.A02).A09, true);
        this.A00.C1W();
    }

    @Override // p000X.OW8
    public void C4G() {
        ((MZV) C273418w.A0D(this.A01.A01)).A02(((BaseItem) this.A02).A09, false);
        this.A00.C1W();
    }
}
