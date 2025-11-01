package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes7.dex */
public final class F8B extends AbstractC89134Dp implements InterfaceC90664Ky {
    public final /* synthetic */ C32246F7x A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F8B(C32246F7x c32246F7x, InterfaceExecutorC879147r interfaceExecutorC879147r) {
        super(interfaceExecutorC879147r);
        this.A00 = c32246F7x;
    }

    @Override // p000X.AbstractC89134Dp
    public C4AO A00() {
        C32246F7x c32246F7x = this.A00;
        MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c32246F7x.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (!EDN.A00(interfaceExecutorC879147rARm, mailboxFutureImplA04, c32246F7x, this, 1)) {
            mailboxFutureImplA04.cancel(false);
        }
        return mailboxFutureImplA04;
    }
}
