package p000X;

import com.facebook.cameracore.ardelivery.xplat.modelmanager.versionfetcher.ARDRemoteModelVersionFetcher;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.zero.common.ZeroToken;
import com.facebook.zero.common.ZeroTrafficEnforcementConfig;
import com.facebook.zero.protocol.params.FetchZeroTokenRequestParams;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.collect.RegularImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.5H7 */
/* loaded from: classes4.dex */
public final class C5H7 extends C79M implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "FetchZeroTokenMethod";
    public final C0M4 A01 = new C271818c(16494);
    public final C0M4 A00 = new C271818c(65727);

    @NeverInline
    public C5H7() {
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Boolean A00(String str) {
        boolean z;
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310632780596167L)) {
            z = "debug_graphql_verification".equals(str);
        }
        return Boolean.valueOf(z);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        FetchZeroTokenRequestParams fetchZeroTokenRequestParams = (FetchZeroTokenRequestParams) obj;
        ArrayList arrayListA01 = C79M.A01(fetchZeroTokenRequestParams);
        arrayListA01.add(new BasicNameValuePair("dialtone_enabled", fetchZeroTokenRequestParams.A04 ? "true" : "false"));
        arrayListA01.add(new BasicNameValuePair("needs_backup_rules", fetchZeroTokenRequestParams.A03 ? "true" : "false"));
        arrayListA01.add(new BasicNameValuePair("token_hash", fetchZeroTokenRequestParams.A01));
        arrayListA01.add(new BasicNameValuePair("request_reason", fetchZeroTokenRequestParams.A02));
        arrayListA01.add(new BasicNameValuePair("eligibility_hash", fetchZeroTokenRequestParams.A00));
        arrayListA01.toString();
        C864640t c864640t = new C864640t();
        c864640t.A0D = "fetchZeroToken";
        c864640t.A0J = arrayListA01;
        c864640t.A0E = "POST";
        c864640t.A0F = "mobile_zero_campaign";
        Integer num = C0RG.A01;
        c864640t.A06 = num;
        c864640t.A06(num);
        return c864640t.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) throws Exception {
        ImmutableList immutableListM410of;
        String str;
        ImmutableMap immutableMapBuild;
        int iNextInt = new Random().nextInt();
        C0M4 c0m4 = this.A01;
        ((QuickPerformanceLogger) c0m4.get()).markerStart(682700194, iNextInt);
        AbstractC38141kx abstractC38141kxA01 = c867842a.A01();
        if (abstractC38141kxA01 == null) {
            C18N.A0V(c0m4).markerEnd(682700194, iNextInt, (short) 3);
            throw new Exception("Expected response to be a struct");
        }
        if (abstractC38141kxA01.A08() == 0) {
            C18N.A0V(c0m4).markerEnd(682700194, iNextInt, (short) 2);
            return ZeroToken.A0N;
        }
        String strA0J = C0FA.A0J(abstractC38141kxA01.A0G("id"), "");
        String strA0J2 = C0FA.A0J(abstractC38141kxA01.A0G("status"), XplatRemoteAsset.UNKNOWN);
        String strA0q = AbstractC93744aC.A0q(abstractC38141kxA01, "reg_status", XplatRemoteAsset.UNKNOWN);
        String strA0q2 = AbstractC93744aC.A0q(abstractC38141kxA01, "carrier_name", "");
        String strA0q3 = AbstractC93744aC.A0q(abstractC38141kxA01, "carrier_id", "");
        String strA0q4 = AbstractC93744aC.A0q(abstractC38141kxA01, C18M.A00(1069), "");
        int iA02 = C0FA.A02(abstractC38141kxA01.A0G("ttl"), ARDRemoteModelVersionFetcher.REQUEST_CACHE_TTL_SECONDS);
        String strA0J3 = C0FA.A0J(abstractC38141kxA01.A0G("unregistered_reason"), "unavailable");
        String strA00 = C18M.A00(1250);
        ImmutableSet immutableSetA00 = abstractC38141kxA01.A0G(strA00) != null ? AbstractC42381tc.A00(AbstractC42371tb.A00(abstractC38141kxA01.A0G(strA00).toString())) : RegularImmutableSet.A05;
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kxA01.A0G(C18M.A00(2081));
        if (abstractC38141kxA0G != null) {
            C18N.A0V(c0m4).markerStart(682701405, iNextInt);
            C85683yu c85683yuA00 = AbstractC85673ys.A00(abstractC38141kxA0G.toString());
            immutableListM410of = c85683yuA00.A00;
            str = c85683yuA00.A01;
            C18N.A0V(c0m4).markerEnd(682701405, iNextInt, (short) 2);
        } else {
            immutableListM410of = ImmutableList.m410of();
            str = null;
        }
        AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kxA01.A0G("backup_rules");
        ImmutableList immutableListM410of2 = abstractC38141kxA0G2 != null ? AbstractC85673ys.A00(abstractC38141kxA0G2.toString()).A00 : ImmutableList.m410of();
        AbstractC38141kx abstractC38141kxA0G3 = abstractC38141kxA01.A0G(C18M.A00(2012));
        if (abstractC38141kxA0G3 != null) {
            String string = abstractC38141kxA0G3.toString();
            ImmutableMap.Builder builderA0O = C18O.A0O();
            try {
                JSONObject jSONObjectA18 = C18N.A18(string);
                Iterator<String> itKeys = jSONObjectA18.keys();
                while (itKeys.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(itKeys);
                    builderA0O.put(strA0h, jSONObjectA18.getString(strA0h));
                }
                immutableMapBuild = builderA0O.build();
            } catch (JSONException e) {
                throw new IOException(e);
            }
        } else {
            immutableMapBuild = RegularImmutableMap.A03;
        }
        String strA0q5 = AbstractC93744aC.A0q(abstractC38141kxA01, "mqtt_host", "");
        String strA0q6 = AbstractC93744aC.A0q(abstractC38141kxA01, "fbns_host", "");
        String strA0q7 = AbstractC93744aC.A0q(abstractC38141kxA01, C18M.A00(544), "");
        String strA0q8 = AbstractC93744aC.A0q(abstractC38141kxA01, "token_hash", "");
        int iA022 = AbstractC93754aD.A02(abstractC38141kxA01, C18M.A00(237));
        String strA0q9 = AbstractC93744aC.A0q(abstractC38141kxA01, "fast_hash", "");
        String strA0q10 = AbstractC93744aC.A0q(abstractC38141kxA01, "eligibility_hash", "");
        ZeroTrafficEnforcementConfig zeroTrafficEnforcementConfig = ZeroTrafficEnforcementConfig.A00;
        AbstractC38141kx abstractC38141kxA0G4 = abstractC38141kxA01.A0G(C18M.A00(2258));
        if (abstractC38141kxA0G4 != null) {
            zeroTrafficEnforcementConfig = new ZeroTrafficEnforcementConfig();
            try {
                zeroTrafficEnforcementConfig = (ZeroTrafficEnforcementConfig) C37991kY.A00().A0Q(ZeroTrafficEnforcementConfig.class, abstractC38141kxA0G4);
            } catch (IllegalArgumentException e2) {
                C18960nH.A05(C69093Eh.class, C18M.A00(711), e2);
            }
        }
        AbstractC38141kx abstractC38141kxA0G5 = abstractC38141kxA01.A0G("status_update_content");
        ImmutableList immutableListM410of3 = ImmutableList.m410of();
        if (abstractC38141kxA0G5 != null) {
            C0M4 c0m42 = this.A00;
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            int iA08 = abstractC38141kxA0G5.A08();
            for (int i = 0; i < iA08; i++) {
                try {
                    AbstractC38141kx abstractC38141kxA0E = abstractC38141kxA0G5.A0E(i);
                    if (abstractC38141kxA0E != null) {
                        try {
                            builderA0x.add((Object) TG0.A00(C3LH.A01.A00(abstractC38141kxA0E.toString())));
                        } catch (IOException e3) {
                            C18N.A0I(c0m42).softReport("ZeroStatusUpdateContentRetriever", e3);
                        }
                    }
                } catch (IllegalArgumentException e4) {
                    C18960nH.A0H("ZeroStatusUpdateContentRetriever", "Error de-serializing status update content json node", e4);
                    C18N.A0I(c0m42).softReport("ZeroStatusUpdateContentRetriever", e4);
                }
            }
            immutableListM410of3 = builderA0x.build();
        }
        C41781sG c41781sG = new C41781sG();
        AbstractC38141kx abstractC38141kxA0G6 = abstractC38141kxA01.A0G("enabled_ui_features_with_experiments");
        if (abstractC38141kxA0G6 != null) {
            c41781sG = C42391td.A00(abstractC38141kxA0G6.toString());
        }
        ZeroToken zeroToken = new ZeroToken(c41781sG, zeroTrafficEnforcementConfig, immutableListM410of, immutableListM410of2, immutableListM410of3, immutableMapBuild, immutableSetA00, strA0J, strA0J2, strA0q, strA0q2, strA0q3, strA0q4, strA0J3, strA0q8, strA0q9, strA0q5, strA0q6, strA0q10, str, strA0q7, iA02, iA022);
        C18N.A0V(c0m4).markerEnd(682700194, (short) 2);
        return zeroToken;
    }
}
