package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.type.MessageReactionNotification;
import com.facebook.messaging.reactions.plugins.reactions.notificationhandler.MessageReactionNotificationHandlerImplementation;
import java.io.IOException;

/* loaded from: classes7.dex */
public final class GoJ implements InterfaceC44449Kwr {
    public final /* synthetic */ C1518078k A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ ThreadSummary A02;
    public final /* synthetic */ MessageReactionNotification A03;
    public final /* synthetic */ MessageReactionNotificationHandlerImplementation A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public GoJ(C1518078k c1518078k, ThreadKey threadKey, ThreadSummary threadSummary, MessageReactionNotification messageReactionNotification, MessageReactionNotificationHandlerImplementation messageReactionNotificationHandlerImplementation, String str, String str2) {
        this.A04 = messageReactionNotificationHandlerImplementation;
        this.A00 = c1518078k;
        this.A02 = threadSummary;
        this.A01 = threadKey;
        this.A05 = str;
        this.A06 = str2;
        this.A03 = messageReactionNotification;
    }

    @Override // p000X.InterfaceC44449Kwr
    public void Bru() throws IOException {
        MessageReactionNotificationHandlerImplementation messageReactionNotificationHandlerImplementation = this.A04;
        C1518078k c1518078k = this.A00;
        ThreadSummary threadSummary = this.A02;
        ThreadKey threadKey = this.A01;
        MessageReactionNotificationHandlerImplementation.A00(null, c1518078k, threadSummary, messageReactionNotificationHandlerImplementation, this.A05);
        MessageReactionNotificationHandlerImplementation.A01(c1518078k, threadKey, this.A03, messageReactionNotificationHandlerImplementation, this.A06, 10042);
    }

    @Override // p000X.InterfaceC44449Kwr
    public void Bw2(C2D2 c2d2) {
        C24750yX.A0G(c2d2, 0);
        MessageReactionNotificationHandlerImplementation messageReactionNotificationHandlerImplementation = this.A04;
        C1518078k c1518078k = this.A00;
        ThreadSummary threadSummary = this.A02;
        ThreadKey threadKey = this.A01;
        String str = this.A05;
        String str2 = this.A06;
        MessageReactionNotification messageReactionNotification = this.A03;
        try {
            MessageReactionNotificationHandlerImplementation.A00(c2d2.A09() instanceof C2D5 ? ECJ.A05(c2d2) : null, c1518078k, threadSummary, messageReactionNotificationHandlerImplementation, str);
            MessageReactionNotificationHandlerImplementation.A01(c1518078k, threadKey, messageReactionNotification, messageReactionNotificationHandlerImplementation, str2, 10042);
            c2d2.close();
        } finally {
        }
    }
}
