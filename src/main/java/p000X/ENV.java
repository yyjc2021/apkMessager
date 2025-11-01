package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.core.mca.MailboxCoreJNI;
import com.facebook.messaging.messengerprefs.notif.NotifSettingsUpdateHandler;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;

/* loaded from: classes7.dex */
public final class ENV implements MailboxCallback {

    /* renamed from: $t */
    public final int f1698$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public ENV(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f1698$t = i;
        this.A04 = obj3;
        this.A01 = obj;
        this.A02 = obj4;
        this.A03 = obj5;
        this.A00 = obj2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        switch (this.f1698$t) {
            case 0:
                AccountSession accountSession = (AccountSession) obj;
                String strA1G = ECF.A1G(C2S9.A00, 29);
                NotificationScope notificationScopeA00 = ECO.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G, 0);
                ECF.A1U(notificationScopeA00, this.A02, strA1G);
                MailboxCoreJNI.dispatchVOOOOO(25, accountSession, this.A04, this.A03, this.A01, notificationScopeA00);
                break;
            case 1:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable, 0);
                NotifSettingsUpdateHandler notifSettingsUpdateHandler = (NotifSettingsUpdateHandler) this.A04;
                C273418w.A0E(notifSettingsUpdateHandler.A04).execute(new HFA((FbUserSession) this.A01, (C32904FeR) this.A00, notifSettingsUpdateHandler, (C32888Fe2) this.A02, (FXE) this.A03, mailboxNullable));
                break;
            default:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A03, false, 0, 1, "MCAMailboxRtcCallEvents", "RtcCallEventBatchedWriteWithPseudoThreadCreation", C30184ECb.A00(this, 0));
                break;
        }
    }
}
