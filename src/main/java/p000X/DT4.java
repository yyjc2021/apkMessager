package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.advancedcryptotransportdiskmanager.mca.MailboxAdvancedCryptoTransportDiskManagerJNI;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.messaging.communitymessaging.notify.analytics.CommunityMessagingNotificationsLoggerModel;
import com.facebook.messaging.model.messages.Message;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import com.facebook.simplejni.NativeHolder;
import com.facebook.threadbans.mca.MailboxThreadBansJNI;

/* loaded from: classes6.dex */
public final class DT4 implements MailboxCallback {

    /* renamed from: $t */
    public final int f1334$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public DT4(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1334$t = i;
        this.A03 = obj4;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = obj3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Object objDispatchOOOO;
        switch (this.f1334$t) {
            case 0:
                AccountSession accountSession = (AccountSession) obj;
                String str = (String) C99364kY.A00.A00(13);
                NotificationScope notificationScopeA00 = accountSession.getSessionedNotificationCenterCallbackManager().A00(new C28291DTl(str, this, 2), str);
                ((MailboxFutureImpl) this.A01).setNotification(str, notificationScopeA00);
                MailboxAdvancedCryptoTransportDiskManagerJNI.dispatchVOOOO(16, accountSession, this.A02, this.A03, notificationScopeA00);
                return;
            case 1:
                objDispatchOOOO = MailboxCommunityJNI.dispatchOOOO(24, obj, this.A01, C22388Ako.A00(this, 23));
                break;
            case 2:
                boolean zA1U = AnonymousClass001.A1U(obj);
                Context context = (Context) this.A01;
                AbstractC165627oS.A0N().A06(new RunnableC28797Dgw(context, C27791Ba.A00(context, 49494), zA1U));
                Bundle bundle = (Bundle) this.A02;
                C5JW c5jw = (C5JW) this.A00;
                CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModel = (CommunityMessagingNotificationsLoggerModel) bundle.getParcelable("notificationCtaLogger");
                if (communityMessagingNotificationsLoggerModel != null) {
                    C5JW.A00(c5jw, communityMessagingNotificationsLoggerModel);
                    return;
                }
                return;
            case 3:
                if (AnonymousClass001.A1U(obj)) {
                    DWs dWs = (DWs) this.A03;
                    DWs.A03(dWs);
                    DWs.A02((FbUserSession) this.A01, dWs, (Message) this.A00, (InterfaceC164647mX) this.A02);
                    return;
                }
                C18960nH.A0E("HighlightsTabComposerMessageSender", "Failed to share memory");
                InterfaceC30145EAf interfaceC30145EAf = ((DWs) this.A03).A0B;
                if (interfaceC30145EAf != null) {
                    interfaceC30145EAf.CFJ();
                    return;
                }
                return;
            default:
                objDispatchOOOO = MailboxThreadBansJNI.dispatchOOOO(0, obj, this.A01, C22388Ako.A00(this, 152));
                break;
        }
        MailboxObservableImpl mailboxObservableImpl = (MailboxObservableImpl) this.A02;
        AbstractC89134Dp abstractC89134Dp = (AbstractC89134Dp) this.A03;
        abstractC89134Dp.A01((NativeHolder) objDispatchOOOO);
        mailboxObservableImpl.setResult(abstractC89134Dp);
    }
}
