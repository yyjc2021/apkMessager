package p000X;

import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.messaging.montage.model.art.EffectItem;

/* loaded from: classes8.dex */
public final class KJO implements C4LW {
    public final /* synthetic */ int A00;
    public final /* synthetic */ KD5 A01;
    public final /* synthetic */ CompositionInfo A02;
    public final /* synthetic */ EffectItem A03;
    public final /* synthetic */ boolean A04;

    public KJO(KD5 kd5, CompositionInfo compositionInfo, EffectItem effectItem, int i, boolean z) {
        this.A01 = kd5;
        this.A02 = compositionInfo;
        this.A03 = effectItem;
        this.A00 = i;
        this.A04 = z;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        KD5 kd5 = this.A01;
        KD5.A01(kd5.A03, EnumC39817IvO.A06, kd5, this.A02, this.A03, this.A00, this.A04);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        KD5 kd5 = this.A01;
        KD5.A01(kd5.A03, (EnumC39817IvO) obj, kd5, this.A02, this.A03, this.A00, this.A04);
    }
}
