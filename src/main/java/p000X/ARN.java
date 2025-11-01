package p000X;

import com.facebook.expression.activities.effect.EffectActivity;
import com.facebook.expression.effect.interactive.metadata.InteractiveEffectMetadata;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.effect.EffectImplementation;

/* loaded from: classes5.dex */
public final class ARN implements Runnable {
    public static final String __redex_internal_original_name = "EffectActivity$4";
    public final /* synthetic */ EffectActivity A00;
    public final /* synthetic */ C1917391q A01;

    public ARN(EffectActivity effectActivity, C1917391q c1917391q) {
        this.A00 = effectActivity;
        this.A01 = c1917391q;
    }

    @Override // java.lang.Runnable
    public void run() {
        C1917391q c1917391q = this.A01;
        EffectItem effectItem = this.A00.A06;
        AnonymousClass066.A00(effectItem);
        InteractiveEffectMetadata interactiveEffectMetadata = effectItem.A0F;
        AnonymousClass066.A00(interactiveEffectMetadata);
        String str = interactiveEffectMetadata.A00;
        C24750yX.A0G(str, 0);
        for (AbstractC200779fq abstractC200779fq : c1917391q.A01) {
            if (abstractC200779fq instanceof AnonymousClass932) {
                AnonymousClass932 anonymousClass932 = (AnonymousClass932) abstractC200779fq;
                if (1 - anonymousClass932.f634$t == 0) {
                    EffectImplementation effectImplementation = (EffectImplementation) anonymousClass932.A00;
                    String strA14 = AbstractC165627oS.A14(effectImplementation.A01, str, 2132032104);
                    C8KB c8kb = ((AbstractC199529br) effectImplementation).A00;
                    if (c8kb != null) {
                        C8KB.A00(c8kb, C9Z8.A1A, strA14);
                    }
                }
            }
        }
    }
}
