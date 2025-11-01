package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes6.dex */
public final class CBW extends AbstractC89134Dp implements InterfaceC90664Ky {
    public final /* synthetic */ CAq A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CBW(CAq cAq, InterfaceExecutorC879147r interfaceExecutorC879147r) {
        super(interfaceExecutorC879147r);
        this.A00 = cAq;
    }

    @Override // p000X.AbstractC89134Dp
    public C4AO A00() {
        CAq cAq = this.A00;
        MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = cAq.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (!C22570Anp.A01(interfaceExecutorC879147rARm, cAq, this, mailboxFutureImplA04, 9)) {
            mailboxFutureImplA04.cancel(false);
        }
        return mailboxFutureImplA04;
    }
}
