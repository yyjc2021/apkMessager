package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;

/* renamed from: X.ThU, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59055ThU implements MailboxCallback {

    /* renamed from: $t */
    public final int f3396$t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    public C59055ThU(Object obj, Object obj2, Object obj3, String str, int i, int i2, long j) {
        this.f3396$t = i2;
        this.A02 = obj;
        this.A04 = obj2;
        this.A03 = obj3;
        this.A00 = i;
        this.A01 = j;
        this.A05 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        NotificationScope notificationScopeA0Z;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA00;
        PrivacyContext privacyContext;
        String str;
        String str2;
        int i2;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.f3396$t) {
            case 0:
                notificationScopeA0Z = AbstractC56224RyX.A0Z(C52742Wq.A00, mailbox, this.A04);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 72);
                privacyContext = null;
                str = "MCAMailboxCommunity";
                str2 = "PauseChannel";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScopeA0Z, privacyContext, str, str2, dbConnectionResolutionCallbackA00);
                break;
            case 1:
                AbstractC1070851f.A06(this.A00);
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
                TC3 tc3 = new TC3();
                C56229Ryd c56229RydA00 = C56229Ryd.A00(this, 158);
                L7B l7b = C37781kC.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, tc3, 0, 1, "MCAMailboxTam", "TamClientPollCreate", c56229RydA00);
                break;
            case 2:
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                privacyContext = (PrivacyContext) this.A04;
                i2 = 1;
                dbConnectionResolutionCallbackA00 = C56230Rye.A00(this, 1);
                notificationScopeA0Z = null;
                str = "MCAMailboxTam";
                str2 = "TamClientContactBlock";
                L7B l7b2 = C37781kC.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScopeA0Z, privacyContext, str, str2, dbConnectionResolutionCallbackA00);
                break;
            case 3:
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                privacyContext = (PrivacyContext) this.A04;
                dbConnectionResolutionCallbackA00 = C56230Rye.A00(this, 14);
                notificationScopeA0Z = null;
                str = "MCAMailboxTam";
                str2 = "TamClientContactFullBlock";
                i2 = 1;
                L7B l7b22 = C37781kC.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScopeA0Z, privacyContext, str, str2, dbConnectionResolutionCallbackA00);
                break;
            case 4:
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                privacyContext = (PrivacyContext) this.A04;
                dbConnectionResolutionCallbackA00 = C56230Rye.A00(this, 17);
                notificationScopeA0Z = null;
                str = "MCAMailboxTam";
                str2 = "TamClientContactRestrict";
                i2 = 1;
                L7B l7b222 = C37781kC.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScopeA0Z, privacyContext, str, str2, dbConnectionResolutionCallbackA00);
                break;
            default:
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                privacyContext = (PrivacyContext) this.A04;
                dbConnectionResolutionCallbackA00 = C56230Rye.A00(this, 25);
                notificationScopeA0Z = null;
                str = "MCAMailboxTam";
                str2 = "TamClientContactUnrestrict";
                i2 = 1;
                L7B l7b2222 = C37781kC.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScopeA0Z, privacyContext, str, str2, dbConnectionResolutionCallbackA00);
                break;
        }
    }
}
