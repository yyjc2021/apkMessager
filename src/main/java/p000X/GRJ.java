package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public abstract class GRJ {
    public static final C273418w A00 = C273518x.A00(16445);
    public static final ConcurrentHashMap A01 = new ConcurrentHashMap();

    public static final G00 A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        G00 g00;
        int i;
        C18P.A1I(fbUserSession, context);
        C02M.A05("ThreadFBIDLoggingUtil.getThreadFBIDMetadataForThreadKey", 543658353);
        try {
            if (C18N.A1X(C1CO.A08(), 36323990121567325L)) {
                if (threadKey.A15()) {
                    Long l = (Long) A01(fbUserSession, threadKey).get();
                    g00 = new G00(threadKey, l != null ? l.longValue() : 0L);
                } else {
                    g00 = new G00(threadKey, threadKey.A0w());
                }
                i = -1570548345;
            } else {
                g00 = new G00(threadKey, threadKey.A04);
                i = -1303603519;
            }
            C02M.A00(i);
            return g00;
        } catch (Throwable th) {
            C02M.A00(1117506404);
            throw th;
        }
    }

    public static final SettableFuture A01(FbUserSession fbUserSession, ThreadKey threadKey) {
        C02M.A05("ThreadFBIDLoggingUtil.fetchThreadFbid", 357415222);
        try {
            SettableFuture settableFutureA0f = C18N.A0f();
            ConcurrentHashMap concurrentHashMap = A01;
            if (concurrentHashMap.containsKey(threadKey)) {
                settableFutureA0f.set(concurrentHashMap.get(threadKey));
            } else {
                long j = threadKey.A04;
                if (j != -1) {
                    Long lValueOf = Long.valueOf(j);
                    settableFutureA0f.set(lValueOf);
                    concurrentHashMap.put(threadKey, lValueOf);
                } else {
                    C24750yX.A0F(AbstractC22359AkK.A0r(fbUserSession).A01(EDK.A01(settableFutureA0f, threadKey, 9), threadKey.A01));
                }
            }
            C02M.A00(1593594305);
            return settableFutureA0f;
        } catch (Throwable th) {
            C02M.A00(734515076);
            throw th;
        }
    }

    public static final void A02(Context context, FbUserSession fbUserSession, ThreadKey threadKey, Function1 function1) {
        int i;
        C24750yX.A0G(context, 0);
        C02M.A05("ThreadFBIDLoggingUtil.getThreadFbid", 498791013);
        try {
            if (threadKey == null) {
                function1.invoke(null);
                i = -1069843254;
            } else {
                EDM.A02(A01(fbUserSession, threadKey), function1, ECI.A19(), 8);
                i = 1748928860;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-714139461);
            throw th;
        }
    }
}
