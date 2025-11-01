package p000X;

import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class CWL {
    public C99364kY A00;

    public final SettableFuture A00(List list) {
        C24750yX.A0G(list, 0);
        SettableFuture settableFutureA0f = C18N.A0f();
        C22463Am3 c22463Am3A00 = C22463Am3.A00(settableFutureA0f, this, 71);
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(String.valueOf(((C22N) it.next()).value));
        }
        C99364kY c99364kY = this.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c99364kY);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0I, new C22570Anp(5, c99364kY, mailboxFutureImplA04, arrayListA1R), false);
        mailboxFutureImplA04.addResultCallback(c22463Am3A00);
        return settableFutureA0f;
    }
}
