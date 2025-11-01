package com.facebook.papaya.p085fb.client.executor.analytics.mldw;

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
import p000X.AbstractC10760Rg;
import p000X.AbstractC16250gj;
import p000X.AbstractC272018e;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C118245hL;
import p000X.C118645iN;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18P;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.EnumC118635iH;

/* loaded from: classes4.dex */
public final class AnalyticsMldwExecutorFactory extends IExecutorFactory {
    public static final C118245hL Companion = new C118245hL();

    public AnalyticsMldwExecutorFactory(Context context, Bundle bundle) {
        String strA0V;
        C18P.A1I(context, bundle);
        C20050pB.loadLibrary("papaya-fb-fa-mldw-executor");
        int i = bundle.getInt("mldw_product", -1);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (bundle.containsKey("enforce_secure_aggregation")) {
            AbstractC93744aC.A1P("enforce_secure_aggregation", bundle.getBoolean("enforce_secure_aggregation"), linkedHashMapA10);
        }
        if (bundle.containsKey("validate_enclave_binary_identifiers")) {
            AbstractC93744aC.A1P("validate_enclave_binary_identifiers", bundle.getBoolean("validate_enclave_binary_identifiers"), linkedHashMapA10);
        }
        if (bundle.containsKey("min_kanon_threshold")) {
            linkedHashMapA10.put("min_kanon_threshold", String.valueOf(bundle.getInt("min_kanon_threshold")));
        }
        Iterator it = AbstractC16250gj.A1H("max_epsilon", "max_delta", "min_sensitivity").iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            if (bundle.containsKey(strA0h)) {
                linkedHashMapA10.put(strA0h, String.valueOf(bundle.getFloat(strA0h)));
            }
        }
        int i2 = bundle.getInt("mldw_product", -1);
        String string = bundle.getString("mldw_store_path");
        if (string == null || string.length() == 0) {
            strA0V = "Empty mldw store file path.";
        } else {
            String string2 = bundle.getString("mldw_feature_group_id");
            if (string2 == null || string2.length() == 0) {
                strA0V = "Empty mldw feature group id.";
            } else {
                int i3 = bundle.getInt("mldw_feature_version");
                if (i3 > 0) {
                    ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16431);
                    TigonServiceHolder tigonServiceHolder = (TigonServiceHolder) C272118f.A01(49160);
                    ViewerContext viewerContext = (ViewerContext) C273318u.A05(context, 66264);
                    Manager.nativeAddLogSink("mldw_falco_log_sink", EnumC118635iH.VERBOSE.value, (LogSink) AbstractC272018e.A05(131938));
                    C118645iN c118645iN = Transport.Companion;
                    String str = viewerContext.mAuthToken;
                    C24750yX.A0C(str);
                    Manager.registerHost(i2, scheduledExecutorService, string, new Transport(tigonServiceHolder, str, null), null).registerFeatures(string2, i3);
                    initHybrid(i, linkedHashMapA10);
                }
                strA0V = AbstractC10760Rg.A0V("Invalid feature version ", i3);
            }
        }
        C18960nH.A0E("AnalyticsMldwExecutorFactory", strA0V);
        initHybrid(i, linkedHashMapA10);
    }

    private final native void initHybrid(int i, Map map);
}
