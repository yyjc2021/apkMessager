package p000X;

import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.messaging.montage.model.art.EffectItem;

/* loaded from: classes8.dex */
public final class KZR implements Runnable {
    public static final String __redex_internal_original_name = "MontageEffectController$applyEffectBasedOnDownloadState$fullyInitializedListener$1$onFullyInitialized$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C42558KCe A01;
    public final /* synthetic */ KD5 A02;
    public final /* synthetic */ CompositionInfo A03;
    public final /* synthetic */ EffectItem A04;
    public final /* synthetic */ boolean A05;

    public KZR(C42558KCe c42558KCe, KD5 kd5, CompositionInfo compositionInfo, EffectItem effectItem, int i, boolean z) {
        this.A01 = c42558KCe;
        this.A02 = kd5;
        this.A03 = compositionInfo;
        this.A04 = effectItem;
        this.A00 = i;
        this.A05 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C42558KCe c42558KCe = this.A01;
        KD5 kd5 = this.A02;
        if (c42558KCe == kd5.A0A || c42558KCe == kd5.A0B) {
            kd5.A95(this.A03, this.A04, this.A00, this.A05);
        }
    }
}
