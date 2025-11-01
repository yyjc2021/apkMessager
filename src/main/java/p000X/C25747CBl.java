package p000X;

import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.CBl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25747CBl extends AbstractC89134Dp implements InterfaceC90664Ky {
    public final /* synthetic */ C56582SIw A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25747CBl(InterfaceExecutorC879147r interfaceExecutorC879147r, C56582SIw c56582SIw) {
        super(interfaceExecutorC879147r);
        this.A00 = c56582SIw;
    }

    @Override // p000X.AbstractC89134Dp
    public C4AO A00() {
        C56582SIw c56582SIw = this.A00;
        L7B l7b = C56582SIw.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c56582SIw.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new C56253Rz5(13, c56582SIw, mailboxFutureImplA04, this))) {
            mailboxFutureImplA04.cancel(false);
        }
        return mailboxFutureImplA04;
    }
}
