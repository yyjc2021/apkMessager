package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.threadview.plugins.quickpromotion.triggers.mediasend.ThreadViewMediaSendTrigger;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class LC7 implements InterfaceC164597mS {
    public final /* synthetic */ ThreadViewMediaSendTrigger A00;

    public LC7(ThreadViewMediaSendTrigger threadViewMediaSendTrigger) {
        this.A00 = threadViewMediaSendTrigger;
    }

    @Override // p000X.InterfaceC164597mS
    public void Bq3() {
    }

    @Override // p000X.InterfaceC164597mS
    public void Bwq() {
    }

    @Override // p000X.InterfaceC164597mS
    public void Bwu() {
    }

    @Override // p000X.InterfaceC164597mS
    public void CFF(Message message) {
        ThreadViewMediaSendTrigger threadViewMediaSendTrigger = this.A00;
        ImmutableList immutableList = message.A18;
        C24750yX.A0C(immutableList);
        if ((immutableList instanceof Collection) && immutableList.isEmpty()) {
            return;
        }
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            C5VO c5vo = ((MediaResource) it.next()).A0R;
            if (c5vo == C5VO.A0G || c5vo == C5VO.A0I) {
                OTw oTw = threadViewMediaSendTrigger.A00;
                if (oTw != null) {
                    oTw.DFw(AbstractC464322m.A02, C0RG.A1O, null);
                    return;
                }
                return;
            }
        }
    }

    @Override // p000X.InterfaceC164597mS
    public void onResume() {
    }
}
