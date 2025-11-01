package p000X;

import com.facebook.messaging.montage.model.art.EffectItem;

/* loaded from: classes5.dex */
public final class AS3 implements Runnable {
    public static final String __redex_internal_original_name = "AvatarInRtcController$downloadAndApply$1$1";
    public final /* synthetic */ EffectItem A00;
    public final /* synthetic */ C8IB A01;

    public AS3(EffectItem effectItem, C8IB c8ib) {
        this.A01 = c8ib;
        this.A00 = effectItem;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8IB.A02(this.A00, this.A01);
    }
}
