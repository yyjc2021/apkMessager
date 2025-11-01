package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.ELk, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30401ELk implements MailboxCallback {

    /* renamed from: $t */
    public final int f1684$t;
    public final long A00;
    public final Object A01;
    public final Object A02;

    public C30401ELk(int i, long j, Object obj, Object obj2) {
        this.f1684$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Object objA0R;
        ECV ecvA02;
        String str;
        String str2;
        int i = this.f1684$t;
        Mailbox mailbox = (Mailbox) obj;
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
        if (i != 0) {
            objA0R = new G31();
            ecvA02 = ECV.A02(this, 81);
            str = "MCAMailboxContentReplyReminder";
            str2 = "FetchContentReminderParamsForMessagePK";
        } else {
            objA0R = AbstractC165617oR.A0R();
            ecvA02 = ECV.A02(this, 5);
            str = "MCAMailboxAIBots";
            str2 = "AIBot3PCustomCommands";
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, 0, 0, str, str2, ecvA02);
    }
}
