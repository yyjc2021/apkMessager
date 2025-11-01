package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import org.json.JSONObject;

/* renamed from: X.F4s */
/* loaded from: classes7.dex */
public final class C32193F4s extends GSH implements CallerContextable {
    public static final CallerContext A01 = CallerContext.A0A(C32193F4s.class, XplatRemoteAsset.UNKNOWN, "hn_load_threads_request");
    public static final String __redex_internal_original_name = "LoadThreadsRequestHandler";
    public final C0M4 A00 = C271918d.A00(98420);

    @Override // p000X.GSH
    public synchronized ListenableFuture handleRequest(Context context, C32759Fb1 c32759Fb1, JSONObject jSONObject, FbUserSession fbUserSession) {
        SettableFuture settableFutureA0f;
        C271918d c271918dA00 = C271918d.A00(16932);
        settableFutureA0f = C18N.A0f();
        C37061is c37061isA03 = ((C61612qq) c271918dA00.get()).A03(context, fbUserSession);
        c37061isA03.A03 = new C34694Gdm(context, fbUserSession, this, settableFutureA0f);
        c37061isA03.A09(EnumC28011By.A0M);
        c37061isA03.A0A(C28L.A00(A01, EnumC28201Db.A02, 10, true, true, false));
        return settableFutureA0f;
    }
}
