package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.google.common.util.concurrent.SettableFuture;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public final class NDl {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public HashMap A05;

    public static final C64352vo A00(String str, Map map) {
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(8);
        c58472jeA0H.A0A("app_id", str);
        c58472jeA0H.A0A("bloks_versioning_id", "dadbbd68d34735f7a39b791542ad0ecd1b257eddf3e70ab790d47b3cedd8b093");
        c58472jeA0H.A0A("params", LF6.A00(C3K5.A01(map)));
        C64352vo c64352voA00 = C64352vo.A00(4);
        c64352voA00.A02(c58472jeA0H, "params");
        return c64352voA00;
    }

    public static final SettableFuture A01(Context context, C64352vo c64352vo, NDl nDl, String str) {
        C84793wt c84793wtA0e = AbstractC36438HSt.A0e(c64352vo);
        c84793wtA0e.A0F(false);
        c84793wtA0e.A0A = AbstractC10760Rg.A0b(c84793wtA0e.A0A, str, '-');
        SettableFuture settableFutureA0f = C18N.A0f();
        C49376Nn0 c49376Nn0 = new C49376Nn0(nDl, settableFutureA0f, 5);
        C49374Nmy c49374Nmy = new C49374Nmy(settableFutureA0f, 17);
        FbUserSession fbUserSession = nDl.A01;
        if (((FbUserSessionImpl) fbUserSession).A04) {
            C65602y5.A01(C1O9.A01(context), c49374Nmy, c49376Nn0, c84793wtA0e, C273418w.A0E(nDl.A02));
            return settableFutureA0f;
        }
        C1O9.A02(fbUserSession).ASc(c49374Nmy, c49376Nn0, c84793wtA0e, C273418w.A0E(nDl.A02));
        return settableFutureA0f;
    }
}
