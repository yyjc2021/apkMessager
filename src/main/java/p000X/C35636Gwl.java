package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Gwl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35636Gwl implements MailboxCallback {

    /* renamed from: $t */
    public final int f1955$t;
    public final long A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public C35636Gwl(int i, long j, Object obj, Object obj2) {
        this.f1955$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        C1OF c1of;
        EnumC28011By enumC28011By;
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        Object objA0R;
        int i2;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA02;
        String str;
        String str2;
        switch (this.f1955$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                objA0R = false;
                i2 = 1;
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 1);
                str = "MCAMailboxAccountInformation";
                str2 = "ComputeAccountCapabilities";
                break;
            case 1:
                long j = this.A00;
                if (j == -12) {
                    c1of = (C1OF) AbstractC165617oR.A0o(this.A02);
                    enumC28011By = EnumC28011By.A0O;
                } else if (j == -1) {
                    c1of = (C1OF) AbstractC165617oR.A0o(this.A02);
                    enumC28011By = EnumC28011By.A0V;
                } else if (j == -10) {
                    c1of = (C1OF) AbstractC165617oR.A0o(this.A02);
                    enumC28011By = EnumC28011By.A09;
                } else if (j == -18) {
                    c1of = (C1OF) AbstractC165617oR.A0o(this.A02);
                    enumC28011By = EnumC28011By.A0d;
                } else if (j == -19) {
                    c1of = (C1OF) AbstractC165617oR.A0o(this.A02);
                    enumC28011By = EnumC28011By.A0N;
                } else {
                    if (j != -14) {
                        return;
                    }
                    c1of = (C1OF) AbstractC165617oR.A0o(this.A02);
                    enumC28011By = EnumC28011By.A0F;
                }
                c1of.A0E(enumC28011By);
                return;
            case 2:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                objA0R = false;
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 116);
                str = "MCAMailboxMessengerFolderMetadata";
                str2 = "OptimisticallyUpdateMsgrFolderLastSeenTimestamp";
                i2 = 1;
                break;
            default:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA02 = C30184ECb.A00(this, 60);
                str = "MCAMailboxThread";
                str2 = "GroupCreationLoggingContextForOptimisticThreadKey";
                i = 0;
                L7B l7b = F86.A00;
                i2 = 0;
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, dbConnectionResolutionCallbackA02);
    }
}
