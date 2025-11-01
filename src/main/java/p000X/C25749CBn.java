package p000X;

import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.CBn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25749CBn extends AbstractC89134Dp implements InterfaceC90664Ky {
    public final /* synthetic */ C46268LvK A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25749CBn(InterfaceExecutorC879147r interfaceExecutorC879147r, C46268LvK c46268LvK) {
        super(interfaceExecutorC879147r);
        this.A00 = c46268LvK;
    }

    @Override // p000X.AbstractC89134Dp
    public C4AO A00() {
        C46268LvK c46268LvK = this.A00;
        L7B l7b = C46268LvK.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c46268LvK.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new C49639Nrz(12, mailboxFutureImplA04, c46268LvK, this))) {
            mailboxFutureImplA04.cancel(false);
        }
        return mailboxFutureImplA04;
    }
}
