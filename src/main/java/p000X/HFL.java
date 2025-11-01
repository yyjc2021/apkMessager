package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.nativepagereply.notification.directreply.PageMessageNotificationDirectReplyIntentHandler;
import com.facebook.messaging.service.model.SendMessageMethodParams;
import com.google.common.util.concurrent.ListenableFuture;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class HFL implements Runnable {
    public static final String __redex_internal_original_name = "PageMessageNotificationDirectReplyIntentHandler$sendMessageAsync$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ Message A01;
    public final /* synthetic */ PageMessageNotificationDirectReplyIntentHandler A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ boolean A06;

    public HFL(FbUserSession fbUserSession, Message message, PageMessageNotificationDirectReplyIntentHandler pageMessageNotificationDirectReplyIntentHandler, String str, String str2, String str3, boolean z) {
        this.A02 = pageMessageNotificationDirectReplyIntentHandler;
        this.A00 = fbUserSession;
        this.A01 = message;
        this.A04 = str;
        this.A05 = str2;
        this.A03 = str3;
        this.A06 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PageMessageNotificationDirectReplyIntentHandler pageMessageNotificationDirectReplyIntentHandler = this.A02;
        FbUserSession fbUserSession = this.A00;
        Message message = this.A01;
        String str = this.A04;
        String str2 = this.A05;
        String str3 = this.A03;
        boolean z = this.A06;
        C24750yX.A0G(message, 1);
        C863740i c863740i = new C863740i();
        try {
            SendMessageMethodParams sendMessageMethodParams = new SendMessageMethodParams();
            sendMessageMethodParams.A00 = message;
            sendMessageMethodParams.A01 = null;
            sendMessageMethodParams.A02 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            MessengerAccountInfo messengerAccountInfoAX5 = ((InterfaceC36412HRm) C273418w.A0D(pageMessageNotificationDirectReplyIntentHandler.A07)).AX5(str);
            if (messengerAccountInfoAX5 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            String str4 = messengerAccountInfoAX5.A04;
            if (str4 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c863740i.A07 = str4;
            ((C1UK) C273418w.A0D(pageMessageNotificationDirectReplyIntentHandler.A0B)).A07((C34930Ghj) C273418w.A0D(pageMessageNotificationDirectReplyIntentHandler.A0A), c863740i, sendMessageMethodParams);
            Intent intentA08 = AnonymousClass001.A08(AbstractC76793hO.A00(62));
            intentA08.putExtra("action", str3);
            intentA08.putExtra(AbstractC76793hO.A00(183), true);
            ((C49Y) C273418w.A0D(pageMessageNotificationDirectReplyIntentHandler.A06)).Cur(intentA08);
        } catch (Exception unused) {
            if (z) {
                ListenableFuture listenableFutureA05 = ((C85413yO) C273418w.A0D(pageMessageNotificationDirectReplyIntentHandler.A03)).A05(fbUserSession, "FORCED_SERVER_FETCH");
                C24750yX.A0C(listenableFutureA05);
                C273418w.A0J(pageMessageNotificationDirectReplyIntentHandler.A05, new C49935O4u(fbUserSession, pageMessageNotificationDirectReplyIntentHandler, str3, str2, str, 1), listenableFutureA05);
            }
        }
    }
}
