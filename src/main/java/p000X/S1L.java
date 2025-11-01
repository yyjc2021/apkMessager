package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;

/* loaded from: classes11.dex */
public final class S1L implements MailboxCallback {

    /* renamed from: $t */
    public final int f3302$t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;

    public S1L(int i, int i2, long j, Object obj, Object obj2) {
        this.f3302$t = i2;
        this.A02 = obj;
        this.A03 = obj2;
        this.A00 = i;
        this.A01 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl;
        MailboxNullable mailboxNullableA0R;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA00;
        String str;
        String strA00;
        int i;
        int i2;
        MailboxFutureImpl mailboxFutureImpl2;
        int i3;
        boolean z;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA002;
        String str2;
        String str3;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.f3302$t) {
            case 0:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 3);
                str = "MCAMailboxAdvancedCryptoTransport";
                strA00 = C18M.A00(304);
                i = 0;
                i2 = 1;
                L7B l7b = C1XD.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i, i2, str, strA00, dbConnectionResolutionCallbackA00);
                break;
            case 1:
                MailboxFutureImpl mailboxFutureImpl3 = (MailboxFutureImpl) this.A03;
                C56231Ryf c56231RyfA00 = C56231Ryf.A00(this, 56);
                L7B l7b2 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl3, false, 0, 1, "MCAMailboxCommunity", "GroupChatUpgradeSetPauseState", c56231RyfA00);
                break;
            case 2:
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
                i3 = 0;
                z = false;
                dbConnectionResolutionCallbackA002 = C56229Ryd.A00(this, 143);
                str2 = "MCAMailboxTam";
                str3 = "TamClientMessageUnsend";
                L7B l7b3 = C37781kC.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, z, i3, 1, str2, str3, dbConnectionResolutionCallbackA002);
                break;
            case 3:
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 144);
                str = "MCAMailboxTam";
                strA00 = "TamClientMessageDelete";
                i = 0;
                i2 = 1;
                L7B l7b4 = C37781kC.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i, i2, str, strA00, dbConnectionResolutionCallbackA00);
                break;
            case 4:
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
                i3 = 0;
                z = false;
                dbConnectionResolutionCallbackA002 = C56229Ryd.A00(this, 145);
                str2 = "MCAMailboxTam";
                str3 = "TamClientMarkImmediateAfterSeenMessagesExpired";
                L7B l7b32 = C37781kC.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, z, i3, 1, str2, str3, dbConnectionResolutionCallbackA002);
                break;
            case 5:
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
                i3 = 0;
                z = false;
                dbConnectionResolutionCallbackA002 = C56229Ryd.A00(this, 159);
                str2 = "MCAMailboxTam";
                str3 = "TamClientAttachmentMarkIsOpened";
                L7B l7b322 = C37781kC.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, z, i3, 1, str2, str3, dbConnectionResolutionCallbackA002);
                break;
            case 6:
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
                i3 = 0;
                z = false;
                dbConnectionResolutionCallbackA002 = C56230Rye.A00(this, 3);
                str2 = "MCAMailboxTam";
                str3 = "TamClientThreadUnmute";
                L7B l7b3222 = C37781kC.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, z, i3, 1, str2, str3, dbConnectionResolutionCallbackA002);
                break;
            case 7:
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
                i3 = 0;
                z = false;
                dbConnectionResolutionCallbackA002 = C56230Rye.A00(this, 5);
                str2 = "MCAMailboxTam";
                str3 = "TamClientThreadBannerDismiss";
                L7B l7b32222 = C37781kC.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, z, i3, 1, str2, str3, dbConnectionResolutionCallbackA002);
                break;
            default:
                AbstractC1070851f.A06(this.A00);
                MailboxFutureImpl mailboxFutureImpl4 = (MailboxFutureImpl) this.A03;
                MailboxNullable mailboxNullableA0R2 = AbstractC165617oR.A0R();
                C56230Rye c56230RyeA00 = C56230Rye.A00(this, 27);
                String strA002 = AbstractC22351AkC.A00(413);
                L7B l7b5 = C37781kC.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl4, mailboxNullableA0R2, 0, 0, "MCAMailboxTam", strA002, c56230RyeA00);
                break;
        }
    }

    public S1L(C1070751e c1070751e, C37781kC c37781kC, int i, int i2, long j) {
        this.f3302$t = i2;
        this.A02 = c37781kC;
        this.A00 = i;
        this.A03 = c1070751e;
        this.A01 = j;
    }
}
