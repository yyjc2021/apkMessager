package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes7.dex */
public final class GxB implements MailboxCallback {

    /* renamed from: $t */
    public final int f1972$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final String A04;

    public GxB(Object obj, Object obj2, String str, String str2, int i, int i2) {
        this.f1972$t = i2;
        this.A02 = obj2;
        this.A03 = str;
        this.A04 = str2;
        this.A01 = obj;
        this.A00 = i;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        C56229Ryd c56229Ryd;
        String strA00;
        String str;
        int i2;
        switch (this.f1972$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                c56229Ryd = new C56229Ryd(this, 14);
                strA00 = AbstractC56223RyW.A00(24);
                str = "MediaReceiverFetchTransportInsertStatus";
                i2 = 1;
                L7B l7b = C56308S0a.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, strA00, str, c56229Ryd);
                break;
            case 1:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                c56229Ryd = new C56229Ryd(this, 15);
                strA00 = AbstractC56223RyW.A00(24);
                str = "MediaReceiverFetchTransportUpdateStatus";
                i2 = 1;
                L7B l7b2 = C56308S0a.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, strA00, str, c56229Ryd);
                break;
            case 2:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                c56229Ryd = new C56229Ryd(this, 82);
                strA00 = "MCAMailboxRanking";
                str = "IssueBCFRealTimeRankingRequest";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, strA00, str, c56229Ryd);
                break;
            default:
                if (!AnonymousClass001.A1U(obj)) {
                    ((C7s6) C273418w.A0D(((C7rN) this.A02).A02)).A03((C186298pl) this.A01, "Failed to mark safety intervention as dismissed", this.A03, this.A04, this.A00);
                    break;
                }
                break;
        }
    }
}
