package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.TgR, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58994TgR implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C4FY A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ String A03;

    public C58994TgR(C4FY c4fy, MailboxFutureImpl mailboxFutureImpl, String str, long j) {
        this.A01 = c4fy;
        this.A02 = mailboxFutureImpl;
        this.A00 = j;
        this.A03 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A02, AbstractC165617oR.A0R(), 0, 0, "MCAMailboxClientNotifications", "GetGroupInviteNotification", C56231Ryf.A00(this, 39));
    }
}
