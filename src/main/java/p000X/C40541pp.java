package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import redex.C$StoreFenceHelper;

/* renamed from: X.1pp */
/* loaded from: classes2.dex */
public final class C40541pp {
    public static C8LM A00(Context context, FbUserSession fbUserSession, C8LD c8ld) {
        C24750yX.A0G(context, 1);
        C8LM c8lm = new C8LM();
        c8lm.A00 = context;
        c8lm.A01 = fbUserSession;
        c8lm.A02 = C273518x.A00(66729);
        c8lm.A06 = new ConcurrentHashMap();
        c8lm.A05 = AnonymousClass001.A0w();
        c8lm.A03 = c8ld;
        c8lm.A04 = MoreExecutors.listeningDecorator(Executors.newSingleThreadExecutor(new ThreadFactoryC125195ut(C18N.A08(C1CO.A08(), 36596587400924616L), "Conference_Call")));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c8lm;
    }
}
