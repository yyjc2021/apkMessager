package p000X;

import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes7.dex */
public final class F8G extends AbstractC89134Dp implements InterfaceC90664Ky {
    public final /* synthetic */ F88 A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F8G(F88 f88, InterfaceExecutorC879147r interfaceExecutorC879147r) {
        super(interfaceExecutorC879147r);
        this.A00 = f88;
    }

    @Override // p000X.AbstractC89134Dp
    public C4AO A00() {
        F88 f88 = this.A00;
        L7B l7b = F88.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = f88.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (!EDN.A00(interfaceExecutorC879147rARm, mailboxFutureImplA04, f88, this, 44)) {
            mailboxFutureImplA04.cancel(false);
        }
        return mailboxFutureImplA04;
    }
}
