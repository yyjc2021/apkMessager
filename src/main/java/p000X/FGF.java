package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes7.dex */
public final class FGF extends AnonymousClass794 {
    public Context A00;
    public FbUserSession A01;
    public ThreadKey A02;
    public AtomicReference A03;

    @Override // p000X.AnonymousClass794
    public void A0A() {
        F7k f7k = (F7k) AbstractC29061Hl.A04(this.A00, this.A01, 99118);
        long jA0w = this.A02.A0w();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = f7k.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C35646Gwv(25, jA0w, new F8H(interfaceExecutorC879147rARm, f7k), f7k, mailboxFutureImplA04), false);
        ECr.A01(mailboxFutureImplA04, this, 75);
    }

    @Override // p000X.AnonymousClass794
    public void A0B() {
        AbstractC89134Dp abstractC89134Dp = (AbstractC89134Dp) this.A03.getAndSet(null);
        if (abstractC89134Dp != null) {
            abstractC89134Dp.DGk();
        }
    }
}
