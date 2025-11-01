package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Map;

/* loaded from: classes7.dex */
public final class GIF {
    public final Context A00 = C18N.A0D();
    public final C273418w A01 = ECF.A0a();

    public static final SettableFuture A00(FbUserSession fbUserSession, GIF gif) {
        C31733ErY c31733ErY;
        boolean z;
        SettableFuture settableFutureA0f = C18N.A0f();
        if (C18N.A1X(C1CO.A08(), 36318243456693896L)) {
            String str = ((FbUserSessionImpl) fbUserSession).A00;
            Map map = (Map) AbstractC33528Fr7.A00.get(str);
            if (map == null || (c31733ErY = (C31733ErY) map.get("FACEBOOK_ANDROID_NATIVE_RELEASE")) == null) {
                C273418w.A0E(gif.A01).execute(new HE8(gif, settableFutureA0f, str));
                return settableFutureA0f;
            }
            z = c31733ErY.A05;
        } else {
            z = false;
        }
        ECG.A1S(settableFutureA0f, z);
        return settableFutureA0f;
    }
}
