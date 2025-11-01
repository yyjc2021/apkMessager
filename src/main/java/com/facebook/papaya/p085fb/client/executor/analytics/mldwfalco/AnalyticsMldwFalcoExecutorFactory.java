package com.facebook.papaya.p085fb.client.executor.analytics.mldwfalco;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.papaya.client.executor.IExecutorFactory;
import com.facebook.papaya.log.LogSink;
import com.facebook.papaya.mldw.Manager;
import com.facebook.papaya.mldw.network_transport.Transport;
import com.facebook.tigon.iface.TigonServiceHolder;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import p000X.AbstractC16250gj;
import p000X.AbstractC272018e;
import p000X.AbstractC44810L6p;
import p000X.AbstractC93724aA;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C118645iN;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18P;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C47291Mfe;
import p000X.ECG;
import p000X.EnumC118635iH;

/* loaded from: classes9.dex */
public final class AnalyticsMldwFalcoExecutorFactory extends IExecutorFactory {
    public static final C47291Mfe Companion = new C47291Mfe();

    public AnalyticsMldwFalcoExecutorFactory(Context context, Bundle bundle) {
        C18P.A1I(context, bundle);
        C20050pB.loadLibrary("papaya-fb-fa-mldw-falco-executor");
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (bundle.containsKey("enforce_secure_aggregation")) {
            AbstractC93744aC.A1P("enforce_secure_aggregation", bundle.getBoolean("enforce_secure_aggregation"), linkedHashMapA10);
        }
        String strA00 = AbstractC93724aA.A00(1687);
        if (bundle.containsKey(strA00)) {
            AbstractC93744aC.A1P(strA00, bundle.getBoolean(strA00), linkedHashMapA10);
        }
        String strA002 = AbstractC93724aA.A00(1389);
        if (bundle.containsKey(strA002)) {
            ECG.A1T(strA002, linkedHashMapA10, bundle.getInt(strA002));
        }
        Iterator it = AbstractC16250gj.A1H("max_epsilon", "max_delta", AbstractC93724aA.A00(1390)).iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            if (bundle.containsKey(strA0h)) {
                linkedHashMapA10.put(strA0h, String.valueOf(bundle.getFloat(strA0h)));
            }
        }
        String string = bundle.getString("mldw_store_path");
        if (string == null || string.length() == 0) {
            C18960nH.A0E("AnalyticsMldwFalcoExecutorFactory", AbstractC93724aA.A00(651));
        } else {
            ScheduledExecutorService scheduledExecutorServiceA10 = AbstractC44810L6p.A10(16431);
            TigonServiceHolder tigonServiceHolder = (TigonServiceHolder) C272118f.A01(49160);
            ViewerContext viewerContext = (ViewerContext) C273318u.A05(context, 66264);
            Manager.nativeAddLogSink("mldw_falco_log_sink", EnumC118635iH.VERBOSE.value, (LogSink) AbstractC272018e.A05(131938));
            C118645iN c118645iN = Transport.Companion;
            String str = viewerContext.mAuthToken;
            C24750yX.A0C(str);
            Manager.registerHost(10, scheduledExecutorServiceA10, string, new Transport(tigonServiceHolder, str, null), null);
        }
        initHybrid(linkedHashMapA10);
    }

    private final native void initHybrid(Map map);
}
