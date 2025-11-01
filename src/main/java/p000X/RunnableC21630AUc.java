package p000X;

import com.facebook.expression.activities.effect.EffectActivity;
import com.facebook.expression.effect.interactive.metadata.InteractiveEffectMetadata;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.effect.EffectImplementation;

/* renamed from: X.AUc, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21630AUc implements Runnable {
    public static final String __redex_internal_original_name = "EffectActivity$3";
    public final /* synthetic */ EffectActivity A00;
    public final /* synthetic */ C1917391q A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public RunnableC21630AUc(EffectActivity effectActivity, C1917391q c1917391q, String str, String str2) {
        this.A00 = effectActivity;
        this.A01 = c1917391q;
        this.A02 = str;
        this.A03 = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strA0f;
        EffectActivity effectActivity = this.A00;
        if (effectActivity.mInitiatorUserId.equals(effectActivity.A08)) {
            C1917391q c1917391q = this.A01;
            String str = this.A02;
            EffectItem effectItem = effectActivity.A06;
            AnonymousClass066.A00(effectItem);
            InteractiveEffectMetadata interactiveEffectMetadata = effectItem.A0F;
            AnonymousClass066.A00(interactiveEffectMetadata);
            String str2 = interactiveEffectMetadata.A00;
            String str3 = this.A03;
            AbstractC93764aE.A13(str, str2, str3);
            for (AbstractC200779fq abstractC200779fq : c1917391q.A01) {
                if (abstractC200779fq instanceof AnonymousClass932) {
                    AnonymousClass932 anonymousClass932 = (AnonymousClass932) abstractC200779fq;
                    switch (anonymousClass932.f634$t) {
                        case 0:
                            ((C1919092h) anonymousClass932.A00).A08.add(str2);
                            break;
                        case 1:
                            if (!str3.equals(AbstractC201999iE.A00(C0RG.A0C)) && !str3.equals(AbstractC201999iE.A00(C0RG.A0N))) {
                                EffectImplementation effectImplementation = (EffectImplementation) anonymousClass932.A00;
                                if (EffectImplementation.A00(effectImplementation, str) != null) {
                                    strA0f = AbstractC93744aC.A0l(((C205389om) C273418w.A0D(effectImplementation.A07)).A00.getResources(), str2, 2132032101);
                                    if (strA0f == null) {
                                        ((C209659yG) C273418w.A0D(effectImplementation.A0E)).A05("INTERACTIVE_EFFECT_PEER_DOWNLOAD_START", "MISSING_NOTIFICATION_TEXT");
                                        break;
                                    }
                                } else {
                                    strA0f = C18O.A0f(effectImplementation.A01, str2, 2132032106);
                                }
                                ((C209659yG) C273418w.A0D(effectImplementation.A0E)).A04(effectImplementation.A02, "INTERACTIVE_EFFECT_PEER_DOWNLOAD_START", str2);
                                C8KB c8kb = ((AbstractC199529br) effectImplementation).A00;
                                if (c8kb != null) {
                                    C8KB.A00(c8kb, C9Z8.A0o, strA0f);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                    }
                }
            }
        }
    }
}
