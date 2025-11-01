package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.notificationmessages.model.NotificationMessageManageParam;
import com.facebook.messaging.business.notificationmessages.plugins.implementations.optin.MsysNotificationMessagesOptinCtaHandler;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.Map;

/* loaded from: classes5.dex */
public final class AF2 implements MailboxCallback {

    /* renamed from: $t */
    public final int f796$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final boolean A03;

    public AF2(Object obj, Object obj2, String str, int i, boolean z) {
        this.f796$t = i;
        this.A03 = z;
        this.A00 = obj2;
        this.A02 = str;
        this.A01 = obj;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws NumberFormatException {
        if (this.f796$t != 0) {
            MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, false, 0, 1, "MCAMailboxUserPrefsBool", "OptimisticDeleteThenInsertUserPrefBool", new C187168rJ(this, 20));
            return;
        }
        ECS ecs = (ECS) obj;
        if (C18N.A04(ecs) <= 0 || ecs.mResultSet.getNullableLong(0, 11) == null) {
            return;
        }
        HVy hVy = NotificationMessageManageParam.CREATOR;
        NotificationMessageManageParam notificationMessageManageParam = new NotificationMessageManageParam(String.valueOf(ecs.mResultSet.getNullableLong(0, 11)), FiL.A00(C0RG.A00));
        if (this.A03) {
            boolean zA1Y = C18O.A1Y(((Map) this.A00).get(this.A02), true);
            CHG chg = MigBottomSheetDialogFragment.A00;
            MsysNotificationMessagesOptinCtaHandler msysNotificationMessagesOptinCtaHandler = (MsysNotificationMessagesOptinCtaHandler) this.A01;
            AbstractC26297Cb6.A00(msysNotificationMessagesOptinCtaHandler.A01, new ABX(), msysNotificationMessagesOptinCtaHandler.A05, msysNotificationMessagesOptinCtaHandler.A06, zA1Y);
            return;
        }
        MsysNotificationMessagesOptinCtaHandler msysNotificationMessagesOptinCtaHandler2 = (MsysNotificationMessagesOptinCtaHandler) this.A01;
        C6UH c6uh = (C6UH) C273418w.A0D(msysNotificationMessagesOptinCtaHandler2.A03);
        FbUserSession fbUserSession = msysNotificationMessagesOptinCtaHandler2.A02;
        ThreadKey threadKey = msysNotificationMessagesOptinCtaHandler2.A05;
        ThreadSummary threadSummary = msysNotificationMessagesOptinCtaHandler2.A06;
        c6uh.A00(msysNotificationMessagesOptinCtaHandler2.A00, msysNotificationMessagesOptinCtaHandler2.A01, fbUserSession, notificationMessageManageParam, threadKey, threadSummary, false, null);
    }
}
