package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.notify.type.MessagingNotification;

/* loaded from: classes7.dex */
public final class HFM implements Runnable {
    public static final String __redex_internal_original_name = "MediaPreviewUpdater$maybeAddMediaPreview$1$onSuccess$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ BTP A02;
    public final /* synthetic */ Message A03;
    public final /* synthetic */ C63Q A04;
    public final /* synthetic */ MessagingNotification A05;
    public final /* synthetic */ String A06;

    public HFM(FbUserSession fbUserSession, BTP btp, Message message, C63Q c63q, MessagingNotification messagingNotification, String str, int i) {
        this.A04 = c63q;
        this.A01 = fbUserSession;
        this.A03 = message;
        this.A05 = messagingNotification;
        this.A02 = btp;
        this.A00 = i;
        this.A06 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C63Q c63q = this.A04;
        Message message = this.A03;
        MessagingNotification messagingNotification = this.A05;
        C63Q.A00(this.A02, message, c63q, messagingNotification, this.A06, this.A00);
    }
}
