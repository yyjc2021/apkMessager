package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes7.dex */
public final class F8H extends AbstractC89134Dp implements InterfaceC90664Ky {
    public final /* synthetic */ F7k A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F8H(InterfaceExecutorC879147r interfaceExecutorC879147r, F7k f7k) {
        super(interfaceExecutorC879147r);
        this.A00 = f7k;
    }

    @Override // p000X.AbstractC89134Dp
    public C4AO A00() {
        F7k f7k = this.A00;
        MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = f7k.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (!EDN.A00(interfaceExecutorC879147rARm, mailboxFutureImplA04, f7k, this, 47)) {
            mailboxFutureImplA04.cancel(false);
        }
        return mailboxFutureImplA04;
    }
}
