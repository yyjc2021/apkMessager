package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;

/* loaded from: classes9.dex */
public final class O4Q implements C4AA {

    /* renamed from: $t */
    public final int f2991$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public O4Q(int i, Object obj, Object obj2, Object obj3) {
        this.f2991$t = i;
        this.A02 = obj3;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.C4AA
    public final ListenableFuture ADF() throws ExecutionException, InterruptedException {
        if (this.f2991$t == 0) {
            C48696NKy c48696NKy = (C48696NKy) this.A02;
            C85863zD c85863zD = (C85863zD) C273418w.A0D(c48696NKy.A04);
            FbUserSession fbUserSession = (FbUserSession) this.A00;
            int iA03 = ((C44955LEa) C273418w.A0D(c85863zD.A01)).A03(MJG.A0J, true);
            if (iA03 == 1 || iA03 == 3) {
                C48374N0r c48374N0r = (C48374N0r) C273418w.A0D(c48696NKy.A0F);
                CallerContext callerContextA0B = CallerContext.A0B("MSGBloksCaaHandleLoginResponseImplementation");
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator it = c48696NKy.A0J.iterator();
                while (it.hasNext()) {
                    C49525Npy.A00(arrayListA0t, it);
                }
                c48374N0r.A01(fbUserSession, callerContextA0B, "handleLogin", arrayListA0t);
            } else {
                ((NjF) AbstractC165617oR.A0o(this.A01)).A00(fbUserSession);
            }
            return C1E6.A09(C0Es.A00);
        }
        FXs fXs = (FXs) this.A02;
        AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A00;
        Object obj = this.A01;
        SettableFuture settableFutureA0f = C18N.A0f();
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC165617oR.A0m(fXs.A00, anonymousClass473, 82438);
        L8H l8h = new L8H(settableFutureA0f, 20);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, l8h);
        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new EDN(49, mailboxFutureImplA06, mailboxFeature, obj), false);
        SettableFuture settableFutureA0f2 = C18N.A0f();
        MailboxFeature mailboxFeature2 = (MailboxFeature) AbstractC165617oR.A0m(fXs.A00, anonymousClass473, 82438);
        L8H l8h2 = new L8H(settableFutureA0f2, 21);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature2, 0);
        MailboxFutureImpl mailboxFutureImplA062 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, l8h2);
        C18P.A1A(mailboxFutureImplA062, interfaceExecutorC879147rA0P, new EDN(50, mailboxFutureImplA062, mailboxFeature2, obj), false);
        C1RC c1rcA01 = C1E6.A05(settableFutureA0f, settableFutureA0f2).A01(new HGI(8, settableFutureA0f2, settableFutureA0f, fXs), C273418w.A0E(fXs.A02));
        C24750yX.A0F(c1rcA01);
        return c1rcA01;
    }
}
