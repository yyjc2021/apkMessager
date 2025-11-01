package p000X;

import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.CBq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25752CBq extends AbstractC89134Dp implements InterfaceC90664Ky {
    public final /* synthetic */ C56583SIx A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25752CBq(InterfaceExecutorC879147r interfaceExecutorC879147r, C56583SIx c56583SIx) {
        super(interfaceExecutorC879147r);
        this.A00 = c56583SIx;
    }

    @Override // p000X.AbstractC89134Dp
    public C4AO A00() {
        C56583SIx c56583SIx = this.A00;
        L7B l7b = C56583SIx.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c56583SIx.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (!C22570Anp.A01(interfaceExecutorC879147rARm, c56583SIx, this, mailboxFutureImplA04, 54)) {
            mailboxFutureImplA04.cancel(false);
        }
        return mailboxFutureImplA04;
    }
}
