package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes6.dex */
public final class DTC implements MailboxCallback {

    /* renamed from: $t */
    public final int f1337$t;
    public final long A00;
    public final long A01;
    public final long A02;
    public final Object A03;
    public final Object A04;

    public DTC(int i, long j, long j2, long j3, Object obj, Object obj2) {
        this.f1337$t = i;
        this.A03 = obj;
        this.A04 = obj2;
        this.A00 = j;
        this.A02 = j2;
        this.A01 = j3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        C22420AlK c22420AlKA01;
        String str;
        String str2;
        int i;
        int i2 = this.f1337$t;
        Mailbox mailbox = (Mailbox) obj;
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A04;
        if (i2 != 0) {
            c22420AlKA01 = C22420AlK.A01(this, 76);
            str = "MCAMailboxProfileSheet";
            str2 = "IssueCommunityProfileSheetInformationFetch";
            i = 1;
        } else {
            c22420AlKA01 = C22420AlK.A01(this, 17);
            str = "MCAMailboxCommunity";
            str2 = "MarkInThreadBannerAsSeen";
            i = 1;
            L7B l7b = C52742Wq.A00;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, false, 0, i, str, str2, c22420AlKA01);
    }
}
