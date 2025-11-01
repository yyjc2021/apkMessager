package p000X;

import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.PrivacyContext;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes11.dex */
public final class Rz0 implements MailboxCallback {

    /* renamed from: $t */
    public final int f3267$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public Rz0(int i, Object obj, Object obj2, Object obj3) {
        this.f3267$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = obj3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i;
        Object mailboxNullable;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA00;
        String str;
        String str2;
        int i2;
        int i3 = this.f3267$t;
        Mailbox mailbox = (Mailbox) obj;
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A01;
        switch (i3) {
            case 0:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, new MailboxNullable(null), 0, 0, null, (PrivacyContext) this.A02, "MCAMailboxFeatureLimits", "ActiveFeatureLimits", new C56231Ryf(this, AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS));
                return;
            case 1:
                i = 0;
                mailboxNullable = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 32);
                str = "MCAMailboxMessengerSafeBrowsing";
                str2 = "DeleteUrlProcessingDecisionList";
                break;
            case 2:
                i = 0;
                mailboxNullable = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 36);
                str = "MCAMailboxMessengerSafeBrowsing";
                str2 = "UpdateUrlProcessingDecisionList";
                break;
            default:
                mailboxNullable = new MailboxNullable(null);
                dbConnectionResolutionCallbackA00 = new C56230Rye(this, 44);
                str = "MCAMailboxTypingIndicator";
                str2 = "TypingIndicatorListByClientThread";
                i = 0;
                i2 = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullable, i, i2, str, str2, dbConnectionResolutionCallbackA00);
        }
        i2 = 1;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullable, i, i2, str, str2, dbConnectionResolutionCallbackA00);
    }
}
