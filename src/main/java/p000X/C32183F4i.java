package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.call.gen.CallModel;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import org.json.JSONObject;

/* renamed from: X.F4i */
/* loaded from: classes7.dex */
public final class C32183F4i extends GSH {
    public final C273418w A01 = C273518x.A00(16399);
    public final C273418w A00 = C273318u.A00(99888);

    @Override // p000X.GSH
    public ListenableFuture handleRequest(Context context, C32759Fb1 c32759Fb1, JSONObject jSONObject, FbUserSession fbUserSession) {
        FN3 fn3;
        String strError;
        AbstractC93754aD.A1L(context, fbUserSession);
        CallModel callModelA01 = AbstractC186988qx.A01(((C40561pr) C1C7.A02(null, fbUserSession, 68177)).A01());
        if (callModelA01 == null || callModelA01.inCallState != 2) {
            fn3 = FN3.A0B;
        } else {
            boolean z = callModelA01.inviteRequestedVideo;
            C273418w.A0G(this.A00);
            if (((C8BY) C1C7.A02(null, fbUserSession, 66419)).A0w(z)) {
                Future futureSubmit = ECH.A18(this.A01).submit(new HGI(13, context, fbUserSession, this));
                Preconditions.checkNotNull(futureSubmit);
                try {
                    if (AnonymousClass001.A1U(C1FZ.A00(futureSubmit))) {
                        strError = GSH.success(null);
                        return ECF.A18(strError);
                    }
                    fn3 = FN3.A0X;
                } catch (ExecutionException e) {
                    boolean z2 = e.getCause() instanceof Error;
                    Throwable cause = e.getCause();
                    if (z2) {
                        throw new C39T(cause);
                    }
                    throw new C3bL(cause);
                }
            } else {
                fn3 = FN3.A0Q;
            }
        }
        strError = GSH.error(fn3);
        return ECF.A18(strError);
    }
}
