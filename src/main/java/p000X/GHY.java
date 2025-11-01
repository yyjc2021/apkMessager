package p000X;

import android.content.Context;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes7.dex */
public final class GHY {
    public final C273418w A00 = C273318u.A00(101050);

    public static final void A00(Context context, ViewGroup viewGroup, FbUserSession fbUserSession, GHY ghy, ThreadKey threadKey, MigColorScheme migColorScheme, int i) {
        SettableFuture settableFutureA00 = ((G8C) C273418w.A0D(ghy.A00)).A00(fbUserSession, threadKey, i);
        C1E6.A05(settableFutureA00).A00(new HF5(context, viewGroup, ghy, migColorScheme, settableFutureA00, i), ECI.A18());
    }
}
