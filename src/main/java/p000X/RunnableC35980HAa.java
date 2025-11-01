package p000X;

import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.HAa, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC35980HAa implements Runnable {
    public static final String __redex_internal_original_name = "AIBotEmbodimentGraphDataSource$requestFetch$1";
    public final /* synthetic */ FGG A00;

    public RunnableC35980HAa(FGG fgg) {
        this.A00 = fgg;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FGG fgg = this.A00;
        C32246F7x c32246F7x = (C32246F7x) AbstractC29061Hl.A04(fgg.A01, fgg.A03, 66655);
        long j = fgg.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c32246F7x.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, C35681Gye.A00(c32246F7x, mailboxFutureImplA04, 4, j), false);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c32246F7x, 0);
        MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rA0P, new C35646Gwv(0, j, new F8B(c32246F7x, interfaceExecutorC879147rA0P), c32246F7x, mailboxFutureImplA042), false);
        ECr.A01(mailboxFutureImplA042, fgg, 74);
    }
}
