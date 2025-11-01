package p000X;

import android.os.Handler;
import android.os.Message;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;

/* renamed from: X.Avd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class HandlerC23024Avd extends Handler {
    public WeakReference A00;

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        C24750yX.A0G(message, 0);
        super.handleMessage(message);
        C25716C6n c25716C6n = (C25716C6n) this.A00.get();
        if (c25716C6n != null) {
            Object obj = message.obj;
            if (obj instanceof String) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj;
                C25716C6n.A04(c25716C6n);
                C26159CUp c26159CUp = c25716C6n.A09;
                if (c26159CUp != null) {
                    c25716C6n.A0I = true;
                    FbUserSession fbUserSession = c25716C6n.A05;
                    if (fbUserSession == null) {
                        C18N.A1A();
                        throw C0RU.createAndThrow();
                    }
                    C27021CnX c27021CnX = new C27021CnX(c25716C6n);
                    C24750yX.A0G(str, 1);
                    ListenableFuture listenableFuture = c26159CUp.A04;
                    if (listenableFuture != null) {
                        listenableFuture.cancel(true);
                    }
                    C273418w.A0G(c26159CUp.A03);
                    C1OB c1obA02 = C1O9.A02(fbUserSession);
                    C99824lL c99824lLA00 = C58419TEl.A00(str, ((FbUserSessionImpl) fbUserSession).A00, false);
                    AbstractC93734aB.A1N(c99824lLA00, 612618412962237L);
                    ListenableFuture listenableFutureA05 = c1obA02.A05(c99824lLA00, C1081055s.A01);
                    c26159CUp.A04 = listenableFutureA05;
                    C273418w.A0J(c26159CUp.A01, new C28532DcM(c27021CnX, c26159CUp, str, 3), listenableFutureA05);
                }
            }
        }
    }
}
