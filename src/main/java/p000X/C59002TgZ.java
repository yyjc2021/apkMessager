package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.TgZ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59002TgZ implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C79463md A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ String A04;

    public C59002TgZ(C79463md c79463md, MailboxFutureImpl mailboxFutureImpl, String str, int i, long j) {
        this.A02 = c79463md;
        this.A03 = mailboxFutureImpl;
        this.A00 = i;
        this.A01 = j;
        this.A04 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A03, AbstractC165617oR.A0R(), 0, 1, "MCAMailboxFTS", "MessengerFTSACTQueryMessagesOfAllThreads", C56231Ryf.A00(this, 131));
    }
}
