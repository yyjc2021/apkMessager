package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.EFt, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30266EFt extends AbstractC89134Dp implements InterfaceC90664Ky {
    public final /* synthetic */ F7r A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C30266EFt(InterfaceExecutorC879147r interfaceExecutorC879147r, F7r f7r) {
        super(interfaceExecutorC879147r);
        this.A00 = f7r;
    }

    @Override // p000X.AbstractC89134Dp
    public C4AO A00() {
        F7r f7r = this.A00;
        MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = f7r.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (!EDN.A00(interfaceExecutorC879147rARm, mailboxFutureImplA04, f7r, this, 57)) {
            mailboxFutureImplA04.cancel(false);
        }
        return mailboxFutureImplA04;
    }
}
