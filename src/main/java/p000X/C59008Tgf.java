package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;

/* renamed from: X.Tgf */
/* loaded from: classes11.dex */
public final class C59008Tgf implements MailboxCallback {

    /* renamed from: $t */
    public final int f3375$t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;

    public C59008Tgf(int i, int i2, long j, Object obj, Object obj2) {
        this.f3375$t = i2;
        this.A02 = obj2;
        this.A00 = i;
        this.A03 = obj;
        this.A01 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA00;
        String str;
        String str2;
        switch (this.f3375$t) {
            case 0:
                AbstractC1070851f.A06(this.A00);
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
                C56229Ryd c56229RydA00 = C56229Ryd.A00(this, 91);
                L7B l7b = C1070651d.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl2, false, 0, 1, "MCAMailboxSearch", "DeleteUserFromPymk", c56229RydA00);
                return;
            case 1:
                mailbox = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 149);
                str = "MCAMailboxTam";
                str2 = "TamClientMessageRangeForAttachmentLoadMoreBefore";
                break;
            case 2:
                mailbox = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56230Rye.A00(this, 8);
                str = "MCAMailboxTam";
                str2 = "TamClientThreadBannerDismissProactiveWarnings";
                break;
            case 3:
                mailbox = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56230Rye.A00(this, 9);
                str = "MCAMailboxTam";
                str2 = "TamClientBottomSheetDismissLocationWarnings";
                break;
            case 4:
                mailbox = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56230Rye.A00(this, 22);
                str = "MCAMailboxTam";
                str2 = "TamClientXmaDataclassUpdateRFXmaDataclassWithFallback";
                break;
            default:
                AbstractC1070851f.A06(this.A00);
                MailboxFutureImpl mailboxFutureImpl3 = (MailboxFutureImpl) this.A03;
                MailboxNullable mailboxNullableA0R = AbstractC165617oR.A0R();
                C56230Rye c56230RyeA00 = C56230Rye.A00(this, 29);
                String strA00 = AbstractC22351AkC.A00(414);
                L7B l7b2 = C37781kC.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl3, mailboxNullableA0R, 0, 0, "MCAMailboxTam", strA00, c56230RyeA00);
                return;
        }
        L7B l7b3 = C37781kC.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, 1, str, str2, dbConnectionResolutionCallbackA00);
    }
}
