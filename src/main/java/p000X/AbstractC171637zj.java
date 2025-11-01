package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* renamed from: X.7zj */
/* loaded from: classes5.dex */
public abstract class AbstractC171637zj {
    public static final void A00(FbUserSession fbUserSession, ThreadKey threadKey, final int i) {
        ListenableFuture listenableFutureA0E;
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(threadKey, 2);
        Integer numA08 = AbstractC33121bL.A08(threadKey);
        if (numA08 != null) {
            int iIntValue = numA08.intValue();
            Executor executor = (Executor) C272118f.A01(16437);
            Object objA02 = C1C7.A02(null, fbUserSession, 115545);
            Integer numA00 = AbstractC479329b.A00(C23Z.A00(C23Z.A0A(i)));
            if (numA00 != null) {
                C61832rD c61832rD = new C61832rD(objA02, numA00.intValue(), iIntValue, 1);
                C479529d c479529d = new C479529d();
                c61832rD.invoke(c479529d.A00(C171647zk.A00, false, false));
                listenableFutureA0E = c479529d.A00;
            } else {
                listenableFutureA0E = AbstractC76803hP.A0E(false);
            }
            C1E6.A0E(new C4LW() { // from class: X.822
                @Override // p000X.C4LW
                public void onFailure(Throwable th) {
                    C24750yX.A0G(th, 0);
                    C18960nH.A0N("StaxThreadViewQpTriggerHandler", th.getMessage(), AbstractC10760Rg.A0V("Failed to remove QP trigger event ", i));
                }

                @Override // p000X.C4LW
                public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                }
            }, listenableFutureA0E, executor);
        }
    }

    public static final void A01(FbUserSession fbUserSession, ThreadKey threadKey, final Function1 function1, final int i) {
        ListenableFuture listenableFutureA0E;
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(threadKey, 2);
        Integer numA08 = AbstractC33121bL.A08(threadKey);
        if (numA08 != null) {
            int iIntValue = numA08.intValue();
            Executor executor = (Executor) C272118f.A01(16437);
            C23Q c23q = (C23Q) C1C7.A02(null, fbUserSession, 115545);
            String strValueOf = String.valueOf(threadKey.A0x());
            Integer numA00 = AbstractC479329b.A00(C23Z.A00(C23Z.A0A(i)));
            if (numA00 != null) {
                int iIntValue2 = numA00.intValue();
                C479529d c479529d = new C479529d();
                Function1 function1A00 = c479529d.A00(C171647zk.A00, false, false);
                C24750yX.A0G(function1A00, 0);
                C479629e c479629eA00 = C23Q.A00(c23q);
                C187358rd c187358rd = new C187358rd(function1A00, 16);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = c479629eA00.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                mailboxFutureImpl.D4A(c187358rd);
                if (!interfaceExecutorC879147rARm.CtE(new C171657zl(mailboxFutureImpl, c479629eA00, strValueOf, iIntValue, iIntValue2))) {
                    mailboxFutureImpl.cancel(false);
                }
                listenableFutureA0E = c479529d.A00;
            } else {
                listenableFutureA0E = AbstractC76803hP.A0E(false);
            }
            C1E6.A0E(new C4LW() { // from class: X.7zm
                @Override // p000X.C4LW
                public void onFailure(Throwable th) {
                    C24750yX.A0G(th, 0);
                    C18960nH.A0N("StaxThreadViewQpTriggerHandler", th.getMessage(), AbstractC10760Rg.A0V("Failed to upsert QP trigger event ", i));
                    Function1 function12 = function1;
                    if (function12 != null) {
                        AbstractC165617oR.A1Z(function12, false);
                    }
                }

                @Override // p000X.C4LW
                public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                    Function1 function12;
                    boolean zA0K = false;
                    if (obj == null || obj.equals(false)) {
                        function12 = function1;
                        if (function12 == null) {
                            return;
                        }
                    } else {
                        function12 = function1;
                        if (function12 == null) {
                            return;
                        } else {
                            zA0K = AnonymousClass001.A0K();
                        }
                    }
                    function12.invoke(zA0K);
                }
            }, listenableFutureA0E, executor);
        }
    }
}
