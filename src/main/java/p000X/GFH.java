package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GFH {
    @NeverInline
    public static FGF A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C18P.A1J(context, fbUserSession);
        FGF fgf = new FGF();
        fgf.A00 = context;
        fgf.A02 = threadKey;
        fgf.A01 = fbUserSession;
        fgf.A03 = new AtomicReference();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return fgf;
    }
}
