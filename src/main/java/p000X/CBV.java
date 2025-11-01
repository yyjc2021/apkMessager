package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes6.dex */
public final class CBV extends AbstractC89134Dp implements InterfaceC90664Ky {
    public final /* synthetic */ CAn A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CBV(CAn cAn, InterfaceExecutorC879147r interfaceExecutorC879147r) {
        super(interfaceExecutorC879147r);
        this.A00 = cAn;
    }

    @Override // p000X.AbstractC89134Dp
    public C4AO A00() {
        CAn cAn = this.A00;
        MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = cAn.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (!C22570Anp.A01(interfaceExecutorC879147rARm, cAn, this, mailboxFutureImplA04, 8)) {
            mailboxFutureImplA04.cancel(false);
        }
        return mailboxFutureImplA04;
    }
}
