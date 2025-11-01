package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.type.MessageReactionNotification;
import com.facebook.messaging.reactions.plugins.reactions.notificationhandler.MessageReactionNotificationHandlerImplementation;
import com.facebook.tigon.tigonhuc.HucClient;
import java.io.IOException;

/* loaded from: classes7.dex */
public final class GoD implements InterfaceC162437ij {
    public final /* synthetic */ C1518078k A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ ThreadSummary A02;
    public final /* synthetic */ MessageReactionNotification A03;
    public final /* synthetic */ MessageReactionNotificationHandlerImplementation A04;
    public final /* synthetic */ String A05;

    public GoD(C1518078k c1518078k, ThreadKey threadKey, ThreadSummary threadSummary, MessageReactionNotification messageReactionNotification, MessageReactionNotificationHandlerImplementation messageReactionNotificationHandlerImplementation, String str) {
        this.A04 = messageReactionNotificationHandlerImplementation;
        this.A00 = c1518078k;
        this.A02 = threadSummary;
        this.A03 = messageReactionNotification;
        this.A01 = threadKey;
        this.A05 = str;
    }

    @Override // p000X.InterfaceC162437ij
    public void Blb(Bitmap bitmap, C126575xd c126575xd) throws IOException {
        MessageReactionNotificationHandlerImplementation messageReactionNotificationHandlerImplementation = this.A04;
        C1518078k c1518078k = this.A00;
        ThreadSummary threadSummary = this.A02;
        if (threadSummary != null) {
            C1285363s c1285363s = (C1285363s) C273318u.A05(messageReactionNotificationHandlerImplementation.A00, 98383);
            FbUserSession fbUserSession = messageReactionNotificationHandlerImplementation.A01;
            if (c1285363s.A02(fbUserSession, threadSummary) && ((G6O) AbstractC272018e.A05(82441)).A00(fbUserSession, threadSummary)) {
                ((C63u) AbstractC272018e.A05(100495)).A00(bitmap, c1518078k, fbUserSession, threadSummary);
            }
        }
        MessageReactionNotification messageReactionNotification = this.A03;
        ThreadKey threadKey = this.A01;
        C1284963o c1284963o = (C1284963o) C273418w.A0D(messageReactionNotificationHandlerImplementation.A08);
        Context context = messageReactionNotificationHandlerImplementation.A00;
        FbUserSession fbUserSession2 = messageReactionNotificationHandlerImplementation.A01;
        c1518078k.A0G(c1284963o.A00(context, fbUserSession2, threadKey, messageReactionNotification));
        c1518078k.A0G(((C1284963o) C273418w.A0D(messageReactionNotificationHandlerImplementation.A08)).A01(context, fbUserSession2, threadKey, messageReactionNotification, false));
        if (((C126465xR) C273418w.A0D(messageReactionNotificationHandlerImplementation.A0F)).A04(fbUserSession2, threadKey, messageReactionNotification)) {
            c1518078k.A0G(((C1284963o) C273418w.A0D(messageReactionNotificationHandlerImplementation.A08)).A02(context, threadKey, messageReactionNotification));
        }
        MessageReactionNotificationHandlerImplementation.A01(c1518078k, threadKey, messageReactionNotification, messageReactionNotificationHandlerImplementation, this.A05, HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
    }
}
