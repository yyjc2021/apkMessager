package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.CBd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25739CBd extends AbstractC89134Dp implements InterfaceC90664Ky {
    public final /* synthetic */ C25730CAu A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25739CBd(C25730CAu c25730CAu, InterfaceExecutorC879147r interfaceExecutorC879147r) {
        super(interfaceExecutorC879147r);
        this.A00 = c25730CAu;
    }

    @Override // p000X.AbstractC89134Dp
    public C4AO A00() {
        C25730CAu c25730CAu = this.A00;
        MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c25730CAu.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (!C22570Anp.A01(interfaceExecutorC879147rARm, c25730CAu, this, mailboxFutureImplA04, 17)) {
            mailboxFutureImplA04.cancel(false);
        }
        return mailboxFutureImplA04;
    }
}
