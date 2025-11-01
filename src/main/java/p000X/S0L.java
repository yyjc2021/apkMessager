package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes11.dex */
public final class S0L implements MailboxCallback {

    /* renamed from: $t */
    public final int f3289$t;
    public final int A00;
    public final long A01;
    public final long A02;
    public final Object A03;
    public final Object A04;

    public S0L(C1070751e c1070751e, C37781kC c37781kC, int i, int i2, long j, long j2) {
        this.f3289$t = i2;
        this.A03 = c37781kC;
        this.A00 = i;
        this.A04 = c1070751e;
        switch (i2) {
            case 0:
            case 1:
                this.A01 = j;
                this.A02 = j2;
                break;
            default:
                this.A02 = j;
                this.A01 = j2;
                break;
        }
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        Object c168637uY;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA00;
        String str;
        String str2;
        int i2;
        switch (this.f3289$t) {
            case 0:
                mailbox = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                i = 0;
                c168637uY = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 146);
                str = "MCAMailboxTam";
                str2 = "TamClientMessageRangeLoadMoreBefore";
                i2 = 1;
                L7B l7b = C37781kC.A00;
                break;
            case 1:
                mailbox = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                i = 0;
                c168637uY = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 147);
                str = "MCAMailboxTam";
                str2 = "TamClientMessageRangeLoadMoreAfter";
                i2 = 1;
                L7B l7b2 = C37781kC.A00;
                break;
            default:
                mailbox = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                c168637uY = new C168637uY(null, null);
                dbConnectionResolutionCallbackA00 = C56230Rye.A00(this, 10);
                str = "MCAMailboxTam";
                str2 = "TamClientShouldShowLocationWarningBottomSheet";
                i = 0;
                L7B l7b3 = C37781kC.A00;
                i2 = 0;
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, c168637uY, i, i2, str, str2, dbConnectionResolutionCallbackA00);
    }
}
