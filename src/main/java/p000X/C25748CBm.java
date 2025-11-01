package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.CBm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25748CBm extends AbstractC89134Dp implements InterfaceC90664Ky {
    public final /* synthetic */ CB8 A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25748CBm(InterfaceExecutorC879147r interfaceExecutorC879147r, CB8 cb8) {
        super(interfaceExecutorC879147r);
        this.A00 = cb8;
    }

    @Override // p000X.AbstractC89134Dp
    public C4AO A00() {
        CB8 cb8 = this.A00;
        MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = cb8.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (!C22570Anp.A01(interfaceExecutorC879147rARm, cb8, this, mailboxFutureImplA04, 51)) {
            mailboxFutureImplA04.cancel(false);
        }
        return mailboxFutureImplA04;
    }
}
