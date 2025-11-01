package p000X;

import com.facebook.messaging.montage.model.art.EffectItem;

/* loaded from: classes5.dex */
public final class ACQ implements InterfaceC44283Ku4 {
    public final /* synthetic */ InterfaceC44080Kql A00;
    public final /* synthetic */ InterfaceC22103Afl A01;
    public final /* synthetic */ C175698Hy A02;
    public final /* synthetic */ EffectItem A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;

    public ACQ(InterfaceC44080Kql interfaceC44080Kql, InterfaceC22103Afl interfaceC22103Afl, C175698Hy c175698Hy, EffectItem effectItem, String str, boolean z) {
        this.A02 = c175698Hy;
        this.A03 = effectItem;
        this.A01 = interfaceC22103Afl;
        this.A00 = interfaceC44080Kql;
        this.A04 = str;
        this.A05 = z;
    }

    @Override // p000X.InterfaceC44283Ku4
    public final void C7D() {
        C175698Hy c175698Hy = this.A02;
        EffectItem effectItem = this.A03;
        c175698Hy.A05(this.A00, this.A01, effectItem, this.A04, this.A05);
    }
}
