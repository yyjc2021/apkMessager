package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.CBs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25754CBs extends AbstractC89134Dp implements InterfaceC90664Ky {
    public final /* synthetic */ CBK A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25754CBs(InterfaceExecutorC879147r interfaceExecutorC879147r, CBK cbk) {
        super(interfaceExecutorC879147r);
        this.A00 = cbk;
    }

    @Override // p000X.AbstractC89134Dp
    public C4AO A00() {
        CBK cbk = this.A00;
        MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = cbk.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (!C22570Anp.A01(interfaceExecutorC879147rARm, cbk, this, mailboxFutureImplA04, 56)) {
            mailboxFutureImplA04.cancel(false);
        }
        return mailboxFutureImplA04;
    }
}
