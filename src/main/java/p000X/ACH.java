package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes5.dex */
public final class ACH implements InterfaceC21953AdC {
    public final /* synthetic */ C1738389u A00;
    public final /* synthetic */ ThreadKey A01;

    public ACH(C1738389u c1738389u, ThreadKey threadKey) {
        this.A00 = c1738389u;
        this.A01 = threadKey;
    }

    @Override // p000X.InterfaceC21953AdC
    public final void CEI() {
        C1738389u c1738389u = this.A00;
        C1738789y c1738789y = c1738389u.A04;
        long jA0x = this.A01.A0x();
        C5Q4 c5q4 = (C5Q4) C273418w.A0D(c1738789y.A01);
        SettableFuture settableFutureA0f = C18N.A0f();
        C9T0 c9t0 = (C9T0) C273418w.A0D(c5q4.A04);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c9t0, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C59025Tgw(c9t0, mailboxFutureImplA04, 0, 0, jA0x, jA0x), false);
        mailboxFutureImplA04.addResultCallback(new C187208rO(settableFutureA0f, 9));
        c1738389u.A0B = settableFutureA0f;
        C1738389u.A00(c1738389u, settableFutureA0f);
    }
}
