package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.privacy.e2ee.EncryptedBlob;

/* loaded from: classes11.dex */
public final class S1U implements MailboxCallback {

    /* renamed from: $t */
    public final int f3307$t;
    public final int A00;
    public final int A01;
    public final long A02;
    public final Object A03;
    public final Object A04;

    public S1U(int i, int i2, int i3, long j, Object obj, Object obj2) {
        this.f3307$t = i3;
        this.A03 = obj;
        this.A04 = obj2;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA00;
        String str;
        String str2;
        int i2;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.f3307$t) {
            case 0:
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
                str = "MCAMailboxCopresence";
                str2 = "ReportCoPresence";
                i2 = 1;
                break;
            case 1:
                AbstractC1070851f.A06(this.A01);
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 100);
                str = "MCAMailboxSearch";
                str2 = "UpdatePymkFriendStatus";
                i2 = 1;
                L7B l7b = C1070651d.A00;
                break;
            default:
                AbstractC1070851f.A06(this.A01);
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56230Rye.A00(this, 23);
                str = "MCAMailboxTam";
                str2 = "TamClientXmaDataclassUpdateRFXmaDataclassWithDefaultFirstPartyFallback";
                i2 = 1;
                L7B l7b2 = C37781kC.A00;
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, str, str2, dbConnectionResolutionCallbackA00);
    }
}
