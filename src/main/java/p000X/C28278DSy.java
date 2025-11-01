package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.DSy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28278DSy implements MailboxCallback {
    public final /* synthetic */ C25730CAu A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public C28278DSy(C25730CAu c25730CAu, MailboxFutureImpl mailboxFutureImpl, String str, String str2, String str3) {
        this.A00 = c25730CAu;
        this.A01 = mailboxFutureImpl;
        this.A03 = str;
        this.A02 = str2;
        this.A04 = str3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A01, AbstractC165617oR.A0R(), 0, 1, "MCAMailboxEncryptedBackupsMinos", "IssuePointQueryRestoreTask", C22420AlK.A01(this, 44));
    }
}
