package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Ar7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22756Ar7 extends AbstractC89134Dp implements InterfaceC90664Ky {
    public final /* synthetic */ CB2 A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22756Ar7(CB2 cb2, InterfaceExecutorC879147r interfaceExecutorC879147r) {
        super(interfaceExecutorC879147r);
        this.A00 = cb2;
    }

    @Override // p000X.AbstractC89134Dp
    public C4AO A00() {
        CB2 cb2 = this.A00;
        MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = cb2.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (!C22570Anp.A01(interfaceExecutorC879147rARm, cb2, this, mailboxFutureImplA04, 50)) {
            mailboxFutureImplA04.cancel(false);
        }
        return mailboxFutureImplA04;
    }
}
