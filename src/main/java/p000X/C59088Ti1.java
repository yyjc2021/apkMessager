package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;

/* renamed from: X.Ti1, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59088Ti1 implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ C52742Wq A04;
    public final /* synthetic */ MailboxFutureImpl A05;
    public final /* synthetic */ PrivacyContext A06;
    public final /* synthetic */ boolean A07;
    public final /* synthetic */ boolean A08;
    public final /* synthetic */ boolean A09;
    public final /* synthetic */ boolean A0A;

    public C59088Ti1(C52742Wq c52742Wq, MailboxFutureImpl mailboxFutureImpl, PrivacyContext privacyContext, int i, long j, long j2, long j3, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A04 = c52742Wq;
        this.A05 = mailboxFutureImpl;
        this.A06 = privacyContext;
        this.A00 = i;
        this.A03 = j;
        this.A02 = j2;
        this.A01 = j3;
        this.A0A = z;
        this.A07 = z2;
        this.A09 = z3;
        this.A08 = z4;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A05;
        PrivacyContext privacyContext = this.A06;
        C56231Ryf c56231RyfA00 = C56231Ryf.A00(this, 95);
        L7B l7b = C52742Wq.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, false, 0, 1, null, privacyContext, "MCAMailboxCommunity", "BlockOrUnblockFromCommunity", c56231RyfA00);
    }
}
