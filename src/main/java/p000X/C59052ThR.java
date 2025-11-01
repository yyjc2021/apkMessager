package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;

/* renamed from: X.ThR, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59052ThR implements MailboxCallback {

    /* renamed from: $t */
    public final int f3393$t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    public C59052ThR(Object obj, Object obj2, Object obj3, String str, int i, int i2, long j) {
        this.f3393$t = i2;
        this.A02 = obj3;
        this.A00 = i;
        this.A03 = obj;
        this.A04 = obj2;
        this.A01 = j;
        this.A05 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (this.f3393$t == 0) {
            AbstractC1070851f.A06(this.A00);
            MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A03;
            C56229Ryd c56229RydA00 = C56229Ryd.A00(this, 162);
            L7B l7b = C37781kC.A00;
            MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, false, 0, 1, "MCAMailboxTam", "TamClientReactionSetOptimistic", c56229RydA00);
            return;
        }
        AbstractC1070851f.A06(this.A00);
        MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
        PrivacyContext privacyContext = (PrivacyContext) this.A04;
        C56230Rye c56230RyeA00 = C56230Rye.A00(this, 6);
        L7B l7b2 = C37781kC.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl2, false, 0, 1, null, privacyContext, "MCAMailboxTam", "TamClientContactUnblock", c56230RyeA00);
    }
}
