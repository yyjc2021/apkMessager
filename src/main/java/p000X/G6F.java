package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes7.dex */
public final class G6F {
    public Long A00(FbUserSession fbUserSession, long j) {
        C112715Pz c112715PzA0r = AbstractC22359AkK.A0r(fbUserSession);
        C24750yX.A0G(c112715PzA0r, 1);
        SettableFuture settableFutureA0f = C18N.A0f();
        c112715PzA0r.A04(new ECr(settableFutureA0f, 5), j);
        Long l = (Long) settableFutureA0f.get();
        if (l == null) {
            return l;
        }
        long jLongValue = l.longValue();
        SettableFuture settableFutureA0f2 = C18N.A0f();
        ECr eCr = new ECr(settableFutureA0f2, 2);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c112715PzA0r, 0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, eCr);
        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, C35681Gye.A00(c112715PzA0r, mailboxFutureImplA06, 31, jLongValue), false);
        Long l2 = (Long) settableFutureA0f2.get();
        if (l2 != null) {
            return l2;
        }
        SettableFuture settableFutureA0f3 = C18N.A0f();
        c112715PzA0r.A01(new ECr(settableFutureA0f3, 3), j);
        return (Long) settableFutureA0f3.get();
    }
}
