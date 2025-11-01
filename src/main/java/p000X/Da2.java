package p000X;

import com.facebook.messaging.aibot.handlers.initparams.OnWelcomeMessageReceivedSendMessageParamsMetadata;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.xapp.messaging.composer.aibot.event.UgcImmersiveThreadViewAttachedEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnMessageListDataRendered;

/* loaded from: classes6.dex */
public final class Da2 implements InterfaceC30531Og {
    public ThreadKey A00;
    public C4H5 A01;
    public HeterogeneousMap A02;

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C4H5 c4h5;
        ComposerEvent ugcImmersiveThreadViewAttachedEvent;
        boolean zA0Q = C24750yX.A0Q(0, interfaceC872644c, str);
        if (!str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnMessageListDataRendered")) {
            throw C18P.A0c(str);
        }
        OnMessageListDataRendered onMessageListDataRendered = (OnMessageListDataRendered) interfaceC872644c;
        C24750yX.A0G(onMessageListDataRendered, 0);
        HeterogeneousMap heterogeneousMap = this.A02;
        OnWelcomeMessageReceivedSendMessageParamsMetadata onWelcomeMessageReceivedSendMessageParamsMetadata = (OnWelcomeMessageReceivedSendMessageParamsMetadata) heterogeneousMap.A00(OnWelcomeMessageReceivedSendMessageParamsMetadata.A01);
        String str2 = onWelcomeMessageReceivedSendMessageParamsMetadata != null ? onWelcomeMessageReceivedSendMessageParamsMetadata.A00 : null;
        Integer num = onMessageListDataRendered.A00;
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 2) {
                if (this.A00.A13() && str2 != null && str2.length() != 0) {
                    c4h5 = this.A01;
                    C113905Vz c113905Vz = new C113905Vz();
                    c113905Vz.A02 = str2;
                    ugcImmersiveThreadViewAttachedEvent = AbstractC1519979g.A00(c113905Vz, AbstractC147366u7.A00(C0RG.A00), null);
                }
                c4h5.ARf(ugcImmersiveThreadViewAttachedEvent);
            }
            if (iIntValue < 2) {
                return;
            }
            ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(ThreadViewAiBotParamsMetadata.A10);
            if (threadViewAiBotParamsMetadata == null || threadViewAiBotParamsMetadata.A0P != zA0Q) {
                return;
            }
            c4h5 = this.A01;
            ugcImmersiveThreadViewAttachedEvent = new UgcImmersiveThreadViewAttachedEvent();
            c4h5.ARf(ugcImmersiveThreadViewAttachedEvent);
        }
    }
}
