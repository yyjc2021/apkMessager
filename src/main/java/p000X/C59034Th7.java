package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Th7, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59034Th7 implements MailboxCallback {

    /* renamed from: $t */
    public final int f3391$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final boolean A04;

    public C59034Th7(Object obj, Object obj2, String str, int i, long j, boolean z) {
        this.f3391$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = j;
        this.A03 = str;
        this.A04 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        C56231Ryf c56231RyfA00;
        String str;
        String str2;
        int i;
        int i2 = this.f3391$t;
        Mailbox mailbox = (Mailbox) obj;
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
        if (i2 != 0) {
            c56231RyfA00 = C56231Ryf.A00(this, 119);
            str = "MCAMailboxCutover";
            str2 = "CutoverCascadeOpenMessageDeletionToArmadillo";
            i = 1;
        } else {
            c56231RyfA00 = C56231Ryf.A00(this, 64);
            str = "MCAMailboxCommunity";
            str2 = "JoinCommunityChannel";
            i = 1;
            L7B l7b = C52742Wq.A00;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, false, 0, i, str, str2, c56231RyfA00);
    }
}
