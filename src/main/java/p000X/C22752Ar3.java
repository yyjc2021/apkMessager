package p000X;

import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Ar3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22752Ar3 extends AbstractC89134Dp implements InterfaceC90664Ky {
    public final /* synthetic */ C52742Wq A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22752Ar3(C52742Wq c52742Wq, InterfaceExecutorC879147r interfaceExecutorC879147r) {
        super(interfaceExecutorC879147r);
        this.A00 = c52742Wq;
    }

    @Override // p000X.AbstractC89134Dp
    public C4AO A00() {
        C52742Wq c52742Wq = this.A00;
        L7B l7b = C52742Wq.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c52742Wq.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (!C22570Anp.A01(interfaceExecutorC879147rARm, c52742Wq, this, mailboxFutureImplA04, 11)) {
            mailboxFutureImplA04.cancel(false);
        }
        return mailboxFutureImplA04;
    }
}
