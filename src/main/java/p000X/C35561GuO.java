package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.base.Function;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.GuO */
/* loaded from: classes7.dex */
public final class C35561GuO implements EAK {
    public static final Function A00 = H7W.A00;
    public static final Function A01 = H7X.A00;

    public static final C2AH A00(C1XT c1xt, long j) {
        SettableFuture settableFutureA0f = C18N.A0f();
        C32781af c32781af = c1xt.A00;
        SettableFuture settableFutureA0f2 = C18N.A0f();
        C1XD c1xd = c32781af.A06;
        EDK edkA01 = EDK.A01(c32781af, settableFutureA0f2, 1);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c1xd.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, edkA01);
        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, C35681Gye.A00(c1xd, mailboxFutureImplA06, 1, j), false);
        settableFutureA0f.setFuture(settableFutureA0f2);
        return C2AA.A01(A01, settableFutureA0f);
    }

    @Override // p000X.EAK
    public C2AH Ajp(FbUserSession fbUserSession, ThreadKey threadKey, String str) throws NumberFormatException {
        int iA04 = AbstractC93754aD.A04(fbUserSession, str, 0);
        SettableFuture settableFutureA0f = C18N.A0f();
        C1XT c1xt = (C1XT) C1C7.A05(fbUserSession, 65548);
        long j = Long.parseLong(str);
        C32781af c32781af = c1xt.A00;
        SettableFuture settableFutureA0f2 = C18N.A0f();
        C1XD c1xd = c32781af.A06;
        EDK edkA01 = EDK.A01(c32781af, settableFutureA0f2, 0);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c1xd, iA04);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, edkA01);
        if (!interfaceExecutorC879147rA0P.CtE(C35681Gye.A00(c1xd, mailboxFutureImplA06, iA04, j))) {
            mailboxFutureImplA06.A08();
        }
        settableFutureA0f.setFuture(settableFutureA0f2);
        return C2AA.A01(A00, settableFutureA0f);
    }

    @Override // p000X.EAK
    public Integer AsB() {
        return C0RG.A00;
    }

    @Override // p000X.EAK
    public ListenableFuture B0c(FbUserSession fbUserSession, String str, boolean z) throws NumberFormatException {
        int iA04 = AbstractC93754aD.A04(fbUserSession, str, 0);
        C1XT c1xt = (C1XT) C1C7.A05(fbUserSession, 65548);
        if (!z) {
            return A00(c1xt, Long.parseLong(str));
        }
        long j = Long.parseLong(str);
        SettableFuture settableFutureA0f = C18N.A0f();
        C4GJ c4gjA0l = AbstractC22359AkK.A0l(fbUserSession);
        Object objA01 = C272118f.A01(16494);
        FbInjector.A00();
        c4gjA0l.A09(new DTD(iA04, j, AbstractC22353AkE.A0M(fbUserSession), objA01, settableFutureA0f, c4gjA0l));
        return C2AA.A00(new EL1(new HK8(c1xt, this, str, 11), 7), settableFutureA0f, C1E5.A01);
    }
}
