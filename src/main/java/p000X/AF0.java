package p000X;

import com.facebook.messaging.translation.piiredaction.PiiRedaction;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;
import com.facebook.threadtheme.mca.MailboxThreadThemeJNI;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes5.dex */
public final class AF0 implements MailboxCallback {

    /* renamed from: $t */
    public final int f794$t;
    public final long A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public AF0(int i, long j, Object obj, Object obj2) {
        this.f794$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        String string;
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        Object objA0R;
        C187168rJ c187168rJ;
        String strA00;
        String str;
        int i;
        int i2;
        switch (this.f794$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                objA0R = false;
                c187168rJ = new C187168rJ(this, 3);
                strA00 = "MCAMailboxComposerMenu";
                str = "VerifyPersistentMenuExists";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, strA00, str, c187168rJ);
                break;
            case 1:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                c187168rJ = new C187168rJ(this, 4);
                strA00 = "MCAMailboxCopresence";
                str = "CopresentUsersInThread";
                i = 0;
                i2 = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, strA00, str, c187168rJ);
                break;
            case 2:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable, 0);
                ECS ecs = (ECS) mailboxNullable.value;
                if (ecs != null && (string = ecs.mResultSet.getString(0, 1)) != null) {
                    C203329kb c203329kb = PiiRedaction.Companion;
                    long j = this.A00;
                    String translatedMessageWithRedactedContent = PiiRedaction.getTranslatedMessageWithRedactedContent(string, String.valueOf(j));
                    MailboxFeature mailboxFeature = (MailboxFeature) C273418w.A0D(((AEH) this.A02).A01);
                    C187208rO c187208rO = new C187208rO(this.A01, 33);
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                    MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c187208rO);
                    if (!interfaceExecutorC879147rA0P.CtE(new C59013Tgk(mailboxFeature, mailboxFutureImplA06, translatedMessageWithRedactedContent, 6, j))) {
                        mailboxFutureImplA06.cancel(false);
                        break;
                    }
                } else {
                    ((Function1) this.A01).invoke(new BTN((Integer) null, (DefaultConstructorMarker) null, 2, 20, false));
                    break;
                }
                break;
            case 3:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                c187168rJ = new C187168rJ(this, 11);
                strA00 = C18M.A00(141);
                str = "RtcThreadOngoingCallsByThreadKey";
                i = 0;
                i2 = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, strA00, str, c187168rJ);
                break;
            case 4:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                c187168rJ = new C187168rJ(this, 17);
                strA00 = "MCAMailboxThreadBusiness";
                str = "ThreadNullstateCtaForThreadKey";
                i = 0;
                i2 = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, strA00, str, c187168rJ);
                break;
            case 5:
                Mailbox mailbox2 = (Mailbox) obj;
                String str2 = (String) C113045Rr.A00.A00(1);
                NotificationScope notificationScopeA01 = mailbox2.getSessionedNotificationCenterCallbackManager().A01(new C187408rj(this, 6), str2, 1);
                ((MailboxFutureImpl) this.A02).setNotification(str2, notificationScopeA01);
                MailboxThreadThemeJNI.dispatchVJOO(3, this.A00, mailbox2, notificationScopeA01);
                break;
            default:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                objA0R = false;
                c187168rJ = new C187168rJ(this, 22);
                strA00 = "MCAMailboxUserPrefsInt";
                str = "OptimisticDeleteThenInsertUserPrefInt";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, strA00, str, c187168rJ);
                break;
        }
    }
}
