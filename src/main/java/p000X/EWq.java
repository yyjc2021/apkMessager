package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.chatheads.service.ChatHeadsServiceBroadcastReceiver;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes7.dex */
public final class EWq extends AbstractC68673Co {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ChatHeadsServiceBroadcastReceiver A01;

    public EWq(FbUserSession fbUserSession, ChatHeadsServiceBroadcastReceiver chatHeadsServiceBroadcastReceiver) {
        this.A01 = chatHeadsServiceBroadcastReceiver;
        this.A00 = fbUserSession;
    }

    @Override // p000X.AbstractC68673Co
    public Executor A00() {
        return C4aJ.A00;
    }

    @Override // p000X.AbstractC68673Co
    public void A01() {
        ChatHeadsServiceBroadcastReceiver chatHeadsServiceBroadcastReceiver = this.A01;
        List<FWg> list = chatHeadsServiceBroadcastReceiver.A02;
        for (FWg fWg : list) {
            ChatHeadsServiceBroadcastReceiver.A01(fWg.A00, fWg.A01, this.A00, chatHeadsServiceBroadcastReceiver, fWg.A02);
        }
        list.clear();
        chatHeadsServiceBroadcastReceiver.A00 = null;
    }
}
