package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.CBh */
/* loaded from: classes6.dex */
public final class C25743CBh extends AbstractC89134Dp implements InterfaceC90664Ky {
    public final /* synthetic */ C119675ka A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25743CBh(C119675ka c119675ka, InterfaceExecutorC879147r interfaceExecutorC879147r) {
        super(interfaceExecutorC879147r);
        this.A00 = c119675ka;
    }

    @Override // p000X.AbstractC89134Dp
    public C4AO A00() {
        C119675ka c119675ka = this.A00;
        MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c119675ka.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new C22570Anp(this, c119675ka, mailboxFutureImplA04, 22))) {
            mailboxFutureImplA04.cancel(false);
        }
        return mailboxFutureImplA04;
    }
}
