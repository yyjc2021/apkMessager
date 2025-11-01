package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;
import com.facebook.tam.mca.MailboxTamJNI;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.RzJ */
/* loaded from: classes11.dex */
public final class C56267RzJ implements MailboxCallback {

    /* renamed from: $t */
    public final int f3279$t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public C56267RzJ(C1070751e c1070751e, PrivacyContext privacyContext, C37781kC c37781kC, int i, int i2, long j) {
        this.f3279$t = i2;
        this.A02 = c37781kC;
        this.A00 = i;
        this.A03 = c1070751e;
        if (3 - i2 != 0) {
            this.A04 = privacyContext;
            this.A01 = j;
        } else {
            this.A01 = j;
            this.A04 = privacyContext;
        }
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl;
        Object c58357TBj;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA00;
        String str;
        String str2;
        int i;
        int i2;
        MailboxFutureImpl mailboxFutureImpl2;
        int i3;
        boolean z;
        PrivacyContext privacyContext;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA002;
        NotificationScope notificationScope;
        String str3;
        String str4;
        int i4;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.f3279$t) {
            case 0:
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
                i3 = 0;
                z = false;
                privacyContext = (PrivacyContext) this.A04;
                dbConnectionResolutionCallbackA002 = C56231Ryf.A00(this, 92);
                notificationScope = null;
                str3 = "MCAMailboxCommunity";
                str4 = "AcceptOrDeclineAdminInvite";
                i4 = 1;
                L7B l7b = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, z, i3, i4, notificationScope, privacyContext, str3, str4, dbConnectionResolutionCallbackA002);
                return;
            case 1:
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                c58357TBj = new C58357TBj();
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 106);
                str = "MCAMailboxCore";
                str2 = "VerifyThreadView";
                i = 0;
                i2 = 1;
                L7B l7b2 = C2S9.A00;
                break;
            case 2:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                c58357TBj = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 34);
                str = "MCAMailboxMessengerSafeBrowsing";
                str2 = "UpdateUrlProcessingRules";
                i2 = 1;
                break;
            case 3:
                AbstractC1070851f.A06(this.A00);
                String strA1G = ECF.A1G(C37781kC.A00, 22);
                NotificationScope notificationScopeA00 = C56233Ryh.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 29);
                ECF.A1U(notificationScopeA00, this.A03, strA1G);
                MailboxTamJNI.dispatchVJOOO(0, this.A01, mailbox, this.A04, notificationScopeA00);
                return;
            case 4:
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                i = 0;
                c58357TBj = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 168);
                str = "MCAMailboxTam";
                str2 = "TamClientThreadUpdateEphemeralMediaStatus";
                i2 = 1;
                L7B l7b3 = C37781kC.A00;
                break;
            default:
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
                i3 = 0;
                z = false;
                privacyContext = (PrivacyContext) this.A04;
                dbConnectionResolutionCallbackA002 = C56230Rye.A00(this, 7);
                notificationScope = null;
                str3 = "MCAMailboxTam";
                str4 = "TamThreadBannerEnsureRestrictBottomBannerForCanonicalThread";
                i4 = 1;
                L7B l7b4 = C37781kC.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, z, i3, i4, notificationScope, privacyContext, str3, str4, dbConnectionResolutionCallbackA002);
                return;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, c58357TBj, i, i2, str, str2, dbConnectionResolutionCallbackA00);
    }

    @NeverInline
    public C56267RzJ(int i, int i2, long j, Object obj, Object obj2, Object obj3) {
        this.f3279$t = i2;
        this.A02 = obj;
        this.A03 = obj2;
        this.A04 = obj3;
        this.A00 = i;
        this.A01 = j;
    }
}
