package p000X;

import com.facebook.messaging.montage.model.art.EffectItem;

/* renamed from: X.KYv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43125KYv implements Runnable {
    public static final String __redex_internal_original_name = "MontageEffectsAssetProxy$downloadEffectIfNeededAysnc$1";
    public final /* synthetic */ InterfaceC44080Kql A00;
    public final /* synthetic */ InterfaceC22103Afl A01;
    public final /* synthetic */ IYt A02;
    public final /* synthetic */ EffectItem A03;
    public final /* synthetic */ boolean A04;

    public RunnableC43125KYv(InterfaceC44080Kql interfaceC44080Kql, InterfaceC22103Afl interfaceC22103Afl, IYt iYt, EffectItem effectItem, boolean z) {
        this.A02 = iYt;
        this.A03 = effectItem;
        this.A01 = interfaceC22103Afl;
        this.A00 = interfaceC44080Kql;
        this.A04 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IYt iYt = this.A02;
        EffectItem effectItem = this.A03;
        iYt.A05(this.A00, this.A01, effectItem, this.A04);
    }
}
