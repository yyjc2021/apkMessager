package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes7.dex */
public final class GxH implements MailboxCallback {

    /* renamed from: $t */
    public final int f1978$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final String A04;

    public GxH(Object obj, Object obj2, String str, String str2, int i, long j) {
        this.f1978$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = j;
        this.A03 = str;
        this.A04 = str2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i;
        Object objA0R;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA02;
        String str;
        String str2;
        int i2;
        int i3 = this.f1978$t;
        Mailbox mailbox = (Mailbox) obj;
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
        if (i3 != 0) {
            objA0R = AbstractC165617oR.A0R();
            dbConnectionResolutionCallbackA02 = C30184ECb.A00(this, 31);
            str = "MCAMailboxShim";
            str2 = "SHIMInsertOptimisticContact";
            i = 0;
            i2 = 1;
            L7B l7b = C112715Pz.A00;
        } else {
            i = 0;
            objA0R = false;
            dbConnectionResolutionCallbackA02 = ECV.A02(this, 48);
            str = "MCAMailboxCommunity";
            str2 = "TranslateMessage";
            i2 = 1;
            L7B l7b2 = C52742Wq.A00;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, dbConnectionResolutionCallbackA02);
    }
}
