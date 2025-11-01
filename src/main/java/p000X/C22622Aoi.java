package p000X;

import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Aoi */
/* loaded from: classes6.dex */
public final class C22622Aoi extends AbstractC89134Dp implements InterfaceC90664Ky {
    public final /* synthetic */ LAD A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22622Aoi(LAD lad, InterfaceExecutorC879147r interfaceExecutorC879147r) {
        super(interfaceExecutorC879147r);
        this.A00 = lad;
    }

    @Override // p000X.AbstractC89134Dp
    public C4AO A00() {
        LAD lad = this.A00;
        L7B l7b = LAD.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = lad.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (!C22570Anp.A01(interfaceExecutorC879147rARm, lad, this, mailboxFutureImplA04, 6)) {
            mailboxFutureImplA04.cancel(false);
        }
        return mailboxFutureImplA04;
    }
}
