package p000X;

import com.facebook.messaging.livelocation.bindings.msys.MsysLiveLocationSendingRepository$startSession$1$1;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;

/* loaded from: classes6.dex */
public final class DTE implements MailboxCallback {

    /* renamed from: $t */
    public final int f1339$t;
    public final long A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public DTE(Object obj, Object obj2, String str, int i, long j, long j2) {
        this.f1339$t = i;
        this.A02 = obj;
        this.A01 = j;
        this.A04 = str;
        this.A00 = j2;
        this.A03 = obj2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        C22420AlK c22420AlKA01;
        String strA00;
        String str;
        int i2;
        switch (this.f1339$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                c22420AlKA01 = C22420AlK.A01(this, 19);
                strA00 = "MCAMailboxCommunity";
                str = "UpdateCommunityChannelCategoryName";
                i2 = 1;
                L7B l7b = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, strA00, str, c22420AlKA01);
                break;
            case 1:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                c22420AlKA01 = C22420AlK.A01(this, 47);
                strA00 = "MCAMailboxFamilyCenterSupervision";
                str = "InsertScreenTimeRecordAndUploadToServer";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, strA00, str, c22420AlKA01);
                break;
            case 2:
                AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                C43081up c43081upA02 = AbstractC42831uN.A02(AbstractC42631u1.A00);
                InterfaceC36417HRx interfaceC36417HRx = (InterfaceC36417HRx) this.A02;
                long j = this.A01;
                String str2 = this.A04;
                long j2 = this.A00;
                AbstractC42681u7.A02(null, null, new MsysLiveLocationSendingRepository$startSession$1$1(interfaceC36417HRx, (C28038DJj) this.A03, (MailboxNullable) obj, str2, null, j, j2), c43081upA02, 3);
                break;
            case 3:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                c22420AlKA01 = C22420AlK.A01(this, 78);
                strA00 = "MCAMailboxPublicChats";
                str = "ReplyToPromptResponse";
                i2 = 1;
                L7B l7b2 = SJ0.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, strA00, str, c22420AlKA01);
                break;
            case 4:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                c22420AlKA01 = C22420AlK.A01(this, 88);
                strA00 = AbstractC56223RyW.A00(78);
                str = "IssueRenameSharedAlbum";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, strA00, str, c22420AlKA01);
                break;
        }
    }
}
