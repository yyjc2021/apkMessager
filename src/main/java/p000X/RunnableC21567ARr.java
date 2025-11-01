package p000X;

import com.facebook.messaging.montage.model.art.EffectItem;

/* renamed from: X.ARr, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21567ARr implements Runnable {
    public static final String __redex_internal_original_name = "EffectsAssetManager$downloadEffectIfNeeded$2";
    public final /* synthetic */ InterfaceC22103Afl A00;
    public final /* synthetic */ EffectItem A01;

    public RunnableC21567ARr(InterfaceC22103Afl interfaceC22103Afl, EffectItem effectItem) {
        this.A00 = interfaceC22103Afl;
        this.A01 = effectItem;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC22103Afl interfaceC22103Afl = this.A00;
        EffectItem effectItem = this.A01;
        if (effectItem == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC22103Afl.C1X(effectItem);
    }
}
