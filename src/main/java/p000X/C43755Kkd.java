package p000X;

import com.facebook.msys.mca.MailboxFutureImpl;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Kkd */
/* loaded from: classes8.dex */
public final class C43755Kkd extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2571$t;
    public final long A00;
    public final long A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43755Kkd(KGN kgn, long j, long j2) {
        super(0);
        this.f2571$t = 0;
        this.A02 = kgn;
        this.A00 = j;
        this.A01 = j2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.f2571$t) {
            case 0:
                KGN kgn = (KGN) this.A02;
                JXF jxf = kgn.A0A;
                AnonymousClass476 anonymousClass476 = kgn.A05;
                C24750yX.A0G(anonymousClass476, 0);
                jxf.A05 = anonymousClass476;
                IEx iEx = kgn.A07;
                C24750yX.A0G(iEx, 0);
                jxf.A06 = iEx;
                jxf.A03 = this.A00;
                jxf.A04 = this.A01;
                return AbstractC165627oS.A0S(3);
            case 1:
                C52742Wq c52742Wq = (C52742Wq) C273418w.A0D(((CT1) this.A02).A01);
                Long lValueOf = Long.valueOf(this.A01);
                Long lValueOf2 = Long.valueOf(this.A00);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = c52742Wq.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                C18P.A1A(mailboxFutureImpl, interfaceExecutorC879147rARm, new C59033Th6(0, c52742Wq, new F8C(c52742Wq, interfaceExecutorC879147rARm), lValueOf2, lValueOf, mailboxFutureImpl), false);
                return mailboxFutureImpl;
            default:
                C52742Wq c52742Wq2 = (C52742Wq) C273418w.A0D(((CT1) this.A02).A01);
                Long lValueOf3 = Long.valueOf(this.A00);
                Long lValueOf4 = Long.valueOf(this.A01);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c52742Wq2.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImpl2 = new MailboxFutureImpl(interfaceExecutorC879147rARm2);
                if (!interfaceExecutorC879147rARm2.CtE(new C59033Th6(1, c52742Wq2, lValueOf4, lValueOf3, mailboxFutureImpl2, new F8D(c52742Wq2, interfaceExecutorC879147rARm2)))) {
                    mailboxFutureImpl2.cancel(false);
                }
                return mailboxFutureImpl2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43755Kkd(CT1 ct1, int i, long j, long j2) {
        super(0);
        this.f2571$t = i;
        this.A02 = ct1;
        if (1 - i != 0) {
            this.A00 = j;
            this.A01 = j2;
        } else {
            this.A01 = j;
            this.A00 = j2;
        }
    }
}
