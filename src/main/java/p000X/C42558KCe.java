package p000X;

import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.messaging.montage.model.art.EffectItem;

/* renamed from: X.KCe, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42558KCe implements InterfaceC44283Ku4 {
    public final /* synthetic */ int A00;
    public final /* synthetic */ KD5 A01;
    public final /* synthetic */ CompositionInfo A02;
    public final /* synthetic */ EffectItem A03;
    public final /* synthetic */ boolean A04;

    public C42558KCe(KD5 kd5, CompositionInfo compositionInfo, EffectItem effectItem, int i, boolean z) {
        this.A01 = kd5;
        this.A02 = compositionInfo;
        this.A03 = effectItem;
        this.A00 = i;
        this.A04 = z;
    }

    @Override // p000X.InterfaceC44283Ku4
    public void C7D() {
        KD5 kd5 = this.A01;
        AbstractC93754aD.A0I(kd5.A07).post(new KZR(this, kd5, this.A02, this.A03, this.A00, this.A04));
    }
}
