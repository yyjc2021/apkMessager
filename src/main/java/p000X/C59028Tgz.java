package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.PrivacyContext;

/* renamed from: X.Tgz */
/* loaded from: classes11.dex */
public final class C59028Tgz implements MailboxCallback {

    /* renamed from: $t */
    public final int f3383$t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public C59028Tgz(Object obj, Object obj2, Object obj3, int i, int i2, int i3) {
        this.f3383$t = i3;
        this.A02 = obj3;
        this.A00 = i;
        this.A03 = obj;
        this.A04 = obj2;
        this.A01 = i2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        if (this.f3383$t != 0) {
            AbstractC1070851f.A06(this.A00);
            MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A03;
            PrivacyContext privacyContext = (PrivacyContext) this.A04;
            C56229Ryd c56229RydA00 = C56229Ryd.A00(this, 102);
            L7B l7b = C1070651d.A00;
            MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, false, 0, 1, null, privacyContext, "MCAMailboxSearch", "ClearMessageSearchTable", c56229RydA00);
            return;
        }
        AbstractC1070851f.A06(this.A01);
        MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
        MailboxNullable mailboxNullableA0R = AbstractC165617oR.A0R();
        C56229Ryd c56229RydA002 = C56229Ryd.A00(this, 45);
        L7B l7b2 = C37771kB.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, mailboxNullableA0R, 0, 0, "MCAMailboxOrca", "OrcaThreadListRemoteRange", c56229RydA002);
    }
}
