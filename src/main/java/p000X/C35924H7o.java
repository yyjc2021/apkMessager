package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.Publicity;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import kotlin.jvm.functions.Function1;

/* renamed from: X.H7o */
/* loaded from: classes7.dex */
public final class C35924H7o implements InterfaceC878647k {

    /* renamed from: $t */
    public final int f2026$t;
    public final Object A00;

    public C35924H7o(Object obj, int i) {
        this.f2026$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC878647k
    public final /* synthetic */ ListenableFuture A8o(Object obj) {
        Object objInvoke;
        switch (this.f2026$t) {
            case 0:
                objInvoke = ((Function1) this.A00).invoke(obj);
                break;
            case 1:
                C5QQ c5qq = (C5QQ) this.A00;
                Message message = (Message) obj;
                Preconditions.checkNotNull(message);
                FbUserSession fbUserSession = c5qq.A01;
                C5QF c5qfA0k = ECF.A0k(message);
                c5qfA0k.A06(Publicity.A02);
                c5qfA0k.A2C = true;
                Message messageA0g = AbstractC93734aB.A0g(c5qfA0k);
                C0M4 c0m4 = c5qq.A0f;
                SettableFuture settableFutureA03 = ((C70573Ma) c0m4.get()).A03(messageA0g);
                C70573Ma c70573Ma = (C70573Ma) c0m4.get();
                String str = messageA0g.A1q;
                Preconditions.checkNotNull(str);
                c70573Ma.A04(str, 100);
                ((GS1) c5qq.A0M.get()).A04(messageA0g.A0V, C0RG.A01, str, null);
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("outgoingMessage", messageA0g);
                C1EZ c1ezA00 = C1ER.A00(C1EO.A00(bundleA0G, fbUserSession, CallerContext.A06(C5QQ.class), (BlueServiceOperationFactory) c5qq.A07.get(), C18M.A00(203), 1611298174), true);
                C1E6.A0C(c5qq.A0e, new C30636EYv(message, messageA0g, c5qq), c1ezA00);
                return settableFutureA03;
            default:
                objInvoke = ((ECX) ((Function1) this.A00)).invoke(obj);
                break;
        }
        return (ListenableFuture) objInvoke;
    }
}
