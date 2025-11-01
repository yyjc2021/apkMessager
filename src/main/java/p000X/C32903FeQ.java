package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Executor;

/* renamed from: X.FeQ */
/* loaded from: classes7.dex */
public final class C32903FeQ {
    public Context A00;
    public InterfaceC76673fl A01;
    public C33132FkV A02;
    public Executor A03;

    public SettableFuture A00(FbUserSession fbUserSession, String str) {
        C30647EZh c30647EZh = new C30647EZh();
        GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "messenger_invite_token"), ((C84783ws) c30647EZh).A00, "input");
        ListenableFuture listenableFutureA0p = ECI.A0p(C1O9.A02(fbUserSession), new C99824lL(c30647EZh), 252356926025912L);
        SettableFuture settableFutureA0f = C18N.A0f();
        C1E6.A0E(ED8.A00(settableFutureA0f, this, 25), listenableFutureA0p, this.A03);
        return settableFutureA0f;
    }
}
