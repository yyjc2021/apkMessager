package p000X;

import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.1Uz, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1Uz extends AbstractC89134Dp implements InterfaceC90664Ky {
    public final /* synthetic */ C1TG A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1Uz(InterfaceExecutorC879147r interfaceExecutorC879147r, C1TG c1tg) {
        super(interfaceExecutorC879147r);
        this.A00 = c1tg;
    }

    @Override // p000X.AbstractC89134Dp
    public C4AO A00() {
        C1TG c1tg = this.A00;
        L7B l7b = C1TG.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c1tg.mMailboxApiHandleMetaProvider.ARm(1);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new C187178rK(3, mailboxFutureImplA04, this, c1tg))) {
            mailboxFutureImplA04.A08();
        }
        return mailboxFutureImplA04;
    }

    public void A02() {
        C1TG c1tg = this.A00;
        L7B l7b = C1TG.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c1tg.mMailboxApiHandleMetaProvider.ARm(1);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(new C187178rK(4, mailboxFutureImpl, this, c1tg))) {
            return;
        }
        mailboxFutureImpl.A08();
    }

    public void A03() {
        C1TG c1tg = this.A00;
        L7B l7b = C1TG.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c1tg.mMailboxApiHandleMetaProvider.ARm(1);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(new C187178rK(2, mailboxFutureImpl, this, c1tg))) {
            return;
        }
        mailboxFutureImpl.A08();
    }

    public void A04(int i) {
        C1TG c1tg = this.A00;
        L7B l7b = C1TG.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c1tg.mMailboxApiHandleMetaProvider.ARm(1);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(new C56315S0j(i, 1, mailboxFutureImpl, this, c1tg))) {
            return;
        }
        mailboxFutureImpl.A08();
    }
}
