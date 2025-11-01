package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.CBo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25750CBo extends AbstractC89134Dp implements InterfaceC90664Ky {
    public final /* synthetic */ CBE A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25750CBo(InterfaceExecutorC879147r interfaceExecutorC879147r, CBE cbe) {
        super(interfaceExecutorC879147r);
        this.A00 = cbe;
    }

    @Override // p000X.AbstractC89134Dp
    public C4AO A00() {
        CBE cbe = this.A00;
        MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = cbe.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (!C22570Anp.A01(interfaceExecutorC879147rARm, cbe, this, mailboxFutureImplA04, 53)) {
            mailboxFutureImplA04.cancel(false);
        }
        return mailboxFutureImplA04;
    }
}
