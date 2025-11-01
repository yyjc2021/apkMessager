package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Gyf, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35682Gyf implements MailboxCallback {

    /* renamed from: $t */
    public final int f1992$t;
    public final long A00;
    public final long A01;
    public final Object A02;
    public final Object A03;

    public C35682Gyf(C52742Wq c52742Wq, MailboxFutureImpl mailboxFutureImpl, int i, long j, long j2) {
        this.f1992$t = i;
        this.A02 = c52742Wq;
        this.A03 = mailboxFutureImpl;
        if (1 - i != 0) {
            this.A00 = j;
            this.A01 = j2;
        } else {
            this.A01 = j;
            this.A00 = j2;
        }
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i;
        boolean z;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA02;
        String str;
        String str2;
        int i2;
        Object g32;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA022;
        String strA00;
        String str3;
        int i3 = this.f1992$t;
        Mailbox mailbox = (Mailbox) obj;
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A03;
        switch (i3) {
            case 0:
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 11);
                str = "MCAMailboxBusinessThreadManagement";
                str2 = "OptimisticUpdateBusinessFolder";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, str, str2, dbConnectionResolutionCallbackA02);
                break;
            case 1:
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 35);
                str = "MCAMailboxCommunity";
                str2 = "LocalOptimisticDeleteCommunityChannelCategory";
                i2 = 1;
                L7B l7b = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, str, str2, dbConnectionResolutionCallbackA02);
                break;
            case 2:
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 53);
                str = "MCAMailboxCommunity";
                str2 = "UpdateCommunityMuteSetting";
                i2 = 1;
                L7B l7b2 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, str, str2, dbConnectionResolutionCallbackA02);
                break;
            case 3:
                g32 = new G32();
                dbConnectionResolutionCallbackA022 = ECV.A02(this, 79);
                strA00 = "MCAMailboxContentReplyReminder";
                str3 = "ReplyReminderContentForXMAs";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, g32, 0, 1, strA00, str3, dbConnectionResolutionCallbackA022);
                break;
            case 4:
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA02 = C30184ECb.A00(this, 48);
                str = "MCAMailboxStories";
                str2 = "StoryOptimisticMarkRead";
                i2 = 1;
                L7B l7b3 = C2TU.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, str, str2, dbConnectionResolutionCallbackA02);
                break;
            default:
                g32 = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA022 = C30184ECb.A00(this, 65);
                strA00 = AbstractC22351AkC.A00(338);
                str3 = "MsgrThreadSubsDispatchOptimisticAdd";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, g32, 0, 1, strA00, str3, dbConnectionResolutionCallbackA022);
                break;
        }
    }

    public C35682Gyf(int i, long j, long j2, Object obj, Object obj2) {
        this.f1992$t = i;
        this.A02 = obj;
        this.A03 = obj2;
        this.A01 = j;
        this.A00 = j2;
    }
}
