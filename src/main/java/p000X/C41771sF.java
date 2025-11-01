package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.encryptedmessaging.core.MetaEncryptedMessagingMCFBridgejniDispatcher;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.modelmanager.versionfetcher.ARDRemoteModelVersionFetcher;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.zero.common.ZeroToken;
import com.facebook.zero.common.ZeroTrafficEnforcementConfig;
import com.facebook.zero.common.ZeroUrlRewriteRule;
import com.facebook.zero.common.util.CarrierAndSimMccMnc;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1sF */
/* loaded from: classes2.dex */
public final class C41771sF implements InterfaceC879347t, C4LV, CallerContextable {
    public static C1O2 A0N = null;
    public static final AtomicInteger A0O = new AtomicInteger(0);
    public static final String __redex_internal_original_name = "FbZeroTokenManager";
    public Context A00;
    public C41781sG A01;
    public boolean A02;
    public final C0M4 A03;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C0M4 A0B;
    public final C0M4 A0C;
    public final C0M4 A0D;
    public final C0M4 A0E;
    public final C0M4 A0F;
    public final C0M4 A0G;
    public final C0M4 A0H;
    public final Set A0I;
    public volatile ImmutableList A0J;
    public volatile ImmutableList A0K;
    public volatile ImmutableSet A0L;
    public volatile boolean A0M;
    public final C0M4 A07 = new C271818c(66262);
    public final C0M4 A04 = new C271818c(131160);
    public final C0M4 A0A = new C271918d(FbInjector.A00(), 16826);

    public C41771sF() {
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        this.A06 = new C27801Bb(contextA00, 65619);
        this.A0C = new C271918d(65997);
        C271818c c271818c = new C271818c(16703);
        this.A0B = c271818c;
        this.A05 = new C271818c(65663);
        this.A0I = C272118f.A02(50);
        this.A0H = new C271818c(67098);
        this.A0G = new C271818c(66223);
        this.A01 = new C41781sG();
        this.A02 = true;
        this.A0E = new C271818c(65727);
        this.A0F = new C271818c(65811);
        this.A0D = new C271818c(65816);
        this.A09 = new C271818c(16860);
        this.A08 = new C271818c(16494);
        this.A03 = new C271918d(16425);
        this.A0M = false;
        ((C41791sH) c271818c.get()).A05(this);
    }

    public static C28051Cd A00(C48c c48c, C28051Cd c28051Cd, C1O2 c1o2, String str) {
        c48c.CkF(c28051Cd, str);
        return C36881iW.A01(c1o2);
    }

    public static C1O2 A01() {
        return (((MobileConfigUnsafeContext) C1CO.A08()).Ac5(36314244840497329L, true) && ((C41801sJ) ((AbstractC90794Lp) C272118f.A01(98397))).A06.A02()) ? C1O2.DIALTONE : C1O2.NORMAL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String A02(ImmutableList immutableList) throws JSONException, IOException {
        JSONArray jSONArray = new JSONArray();
        try {
            int size = immutableList.size();
            for (int i = 0; i < size; i++) {
                ZeroUrlRewriteRule zeroUrlRewriteRule = (ZeroUrlRewriteRule) immutableList.get(i);
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                jSONObjectA15.put("matcher", zeroUrlRewriteRule.A02);
                jSONObjectA15.put("replacer", zeroUrlRewriteRule.A03);
                if (!zeroUrlRewriteRule.A00.isEmpty()) {
                    jSONObjectA15.put("name", zeroUrlRewriteRule.A00);
                }
                jSONArray.put(jSONObjectA15);
            }
            return jSONArray.toString();
        } catch (JSONException e) {
            throw new IOException(e);
        }
    }

    private synchronized void A03() {
        C1O2 c1o2A01 = A01();
        C0M4 c0m4 = this.A0C;
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) ((C36881iW) c0m4.get()).A01.get();
        C28051Cd c28051Cd = (C28051Cd) C36881iW.A01(c1o2A01).A06("enabled_ui_features");
        C24750yX.A0G(c28051Cd, 1);
        ImmutableSet immutableSetA00 = AbstractC42361ta.A00(((C19F) fbSharedPreferences).A3Y(c28051Cd, ""));
        C36881iW c36881iW = (C36881iW) c0m4.get();
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        FbSharedPreferences fbSharedPreferences2 = (FbSharedPreferences) c36881iW.A01.get();
        C28051Cd c28051Cd2 = (C28051Cd) C36881iW.A01(c1o2A01).A06("enabled_features_with_experiments");
        C24750yX.A0G(c28051Cd2, 1);
        C41781sG c41781sGA00 = C42391td.A00(((C19F) fbSharedPreferences2).A3Y(c28051Cd2, ""));
        this.A0L = immutableSetA00;
        this.A01 = c41781sGA00;
        A0N = c1o2A01;
        this.A0L.size();
    }

    private synchronized void A04() {
        try {
            this.A0J = null;
            C0M4 c0m4 = this.A0C;
            if (((C36881iW) c0m4.get()).A0M(C36881iW.A02())) {
                try {
                    C36881iW c36881iW = (C36881iW) c0m4.get();
                    C1O2 c1o2A02 = C36881iW.A02();
                    FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c36881iW.A01.get();
                    C28051Cd c28051Cd = (C28051Cd) C36881iW.A01(c1o2A02).A06("backup_rewrite_rules");
                    C24750yX.A0G(c28051Cd, 1);
                    String strA3Y = ((C19F) fbSharedPreferences).A3Y(c28051Cd, "");
                    if (!AbstractC29281Ij.A0A(strA3Y)) {
                        this.A0J = ImmutableList.copyOf((Collection) AbstractC85673ys.A00(strA3Y).A00);
                    }
                } catch (IOException e) {
                    C18960nH.A08(C41771sF.class, "Error deserializing backup rewrite rules: %s", e, e.getMessage());
                }
            }
        } finally {
        }
    }

    private void A05(FbUserSession fbUserSession) {
        String strA3Y;
        synchronized (this) {
            this.A0K = ImmutableList.m410of();
            try {
                C36881iW c36881iW = (C36881iW) this.A0C.get();
                C1O2 c1o2A02 = C36881iW.A02();
                FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c36881iW.A01.get();
                C28051Cd c28051Cd = (C28051Cd) C36881iW.A01(c1o2A02).A06("rewrite_rules");
                C24750yX.A0G(c28051Cd, 1);
                strA3Y = ((C19F) fbSharedPreferences).A3Y(c28051Cd, "");
            } catch (IOException e) {
                C18960nH.A08(C41771sF.class, "Error deserializing rewrite rules: %s", e, e.getMessage());
            }
            if (!AbstractC29281Ij.A0A(strA3Y)) {
                C85683yu c85683yuA00 = AbstractC85673ys.A00(strA3Y);
                ImmutableList immutableList = c85683yuA00.A00;
                A08(fbUserSession, this, ImmutableList.copyOf((Collection) immutableList));
                C1079855d c1079855d = (C1079855d) this.A0G.get();
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) immutableList);
                String str = c85683yuA00.A01;
                c1079855d.A03(immutableListCopyOf, str);
                A0C(str);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A06(FbUserSession fbUserSession, ZeroToken zeroToken, C1O2 c1o2, C41771sF c41771sF) throws JSONException, IOException {
        String strA01;
        String strA012;
        String strA02;
        String string;
        String strA0T;
        String strA00;
        String strA013;
        ImmutableList immutableList;
        C36881iW c36881iWA0b = C18N.A0b(c41771sF.A0C);
        String strA022 = "";
        try {
            strA01 = AbstractC42371tb.A01(ImmutableList.copyOf((Iterable) zeroToken.A08));
        } catch (IOException e) {
            e = e;
            strA01 = "";
        }
        try {
            strA012 = C42391td.A01(zeroToken.A02);
        } catch (IOException e2) {
            e = e2;
            strA012 = "";
            strA02 = "";
            string = "";
            strA0T = "";
            strA00 = "";
            C18960nH.A05(C36881iW.class, "Error serializing enabled ui features, rewrite rules, and pool pricing map, and zero traffic enforcement config.", e);
            strA013 = "";
            if (C18N.A1X(C1CO.A08(), 36323461840982238L)) {
            }
            C48c c48cA0V = C18P.A0V(c36881iWA0b.A01);
            c48cA0V.Ck8(C18N.A0S(A00(c48cA0V, C18N.A0S(A00(c48cA0V, C18N.A0S(A00(c48cA0V, C18N.A0S(A00(c48cA0V, C18N.A0S(A00(c48cA0V, C18N.A0S(A00(c48cA0V, C18N.A0S(C36881iW.A01(c1o2), "campaign"), c1o2, zeroToken.A09), "current_zero_rating_status"), c1o2, zeroToken.A0K), "reg_status"), c1o2, zeroToken.A0J), AbstractC93724aA.A00(131)), c1o2, zeroToken.A0C), "carrier_id"), c1o2, zeroToken.A0A), "carrier_logo_url"), c1o2, zeroToken.A0B), "ttl"), zeroToken.A01);
            C18O.A11(C36881iW.A01(c1o2), c48cA0V, "enabled_ui_features", strA01);
            C18O.A11(C36881iW.A01(c1o2), c48cA0V, "enabled_features_with_experiments", strA012);
            C18O.A11(C36881iW.A01(c1o2), c48cA0V, "rewrite_rules", strA02);
            C18O.A11(C36881iW.A01(c1o2), c48cA0V, "rewrite_rules_hash", strA00);
            c48cA0V.Ck8(C18N.A0S(A00(c48cA0V, C18N.A0S(A00(c48cA0V, C18N.A0S(C36881iW.A01(c1o2), "unregistered_reason"), c1o2, zeroToken.A0M), "token_hash"), c1o2, zeroToken.A0L), "request_time"), zeroToken.A00);
            C18O.A11(A00(c48cA0V, C18N.A0S(C36881iW.A00(fbUserSession, c1o2), "fast_hash"), c1o2, zeroToken.A0F), c48cA0V, "pool_pricing_map", string);
            C18O.A11(A00(c48cA0V, C18N.A0S(A00(c48cA0V, C18N.A0S(A00(c48cA0V, C18N.A0S(A00(c48cA0V, C18N.A0S(C36881iW.A01(c1o2), "mqtt_host"), c1o2, zeroToken.A0H), "fbns_host"), c1o2, zeroToken.A0G), "product_alias"), c1o2, zeroToken.A0I), "eligibility_hash"), c1o2, zeroToken.A0E), c48cA0V, "zero_traffic_enforcement_config", strA0T);
            C18O.A11(C36881iW.A01(c1o2), c48cA0V, "zero_status_update_content", strA013);
            immutableList = zeroToken.A04;
            if (!immutableList.isEmpty()) {
            }
            c48cA0V.commitImmediately();
        }
        try {
            strA02 = A02(zeroToken.A05);
            try {
                ImmutableMap immutableMap = zeroToken.A07;
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                try {
                    C4GG it = immutableMap.keySet().iterator();
                    while (it.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it);
                        jSONObjectA15.put(strA0h, immutableMap.get(strA0h));
                    }
                    string = jSONObjectA15.toString();
                    try {
                        ZeroTrafficEnforcementConfig zeroTrafficEnforcementConfig = zeroToken.A03;
                        if (zeroTrafficEnforcementConfig != null) {
                            try {
                                strA0T = C37991kY.A00().A0T(zeroTrafficEnforcementConfig);
                            } catch (IOException e3) {
                                C18960nH.A05(C69093Eh.class, "Error serializing zero traffic enforcement config", e3);
                            }
                            try {
                                strA00 = C0DI.A00(strA02);
                                try {
                                    strA013 = TIL.A01(zeroToken.A06);
                                } catch (IOException e4) {
                                    e = e4;
                                    C18960nH.A05(C36881iW.class, "Error serializing enabled ui features, rewrite rules, and pool pricing map, and zero traffic enforcement config.", e);
                                    strA013 = "";
                                    if (C18N.A1X(C1CO.A08(), 36323461840982238L)) {
                                    }
                                    C48c c48cA0V2 = C18P.A0V(c36881iWA0b.A01);
                                    c48cA0V2.Ck8(C18N.A0S(A00(c48cA0V2, C18N.A0S(A00(c48cA0V2, C18N.A0S(A00(c48cA0V2, C18N.A0S(A00(c48cA0V2, C18N.A0S(A00(c48cA0V2, C18N.A0S(A00(c48cA0V2, C18N.A0S(C36881iW.A01(c1o2), "campaign"), c1o2, zeroToken.A09), "current_zero_rating_status"), c1o2, zeroToken.A0K), "reg_status"), c1o2, zeroToken.A0J), AbstractC93724aA.A00(131)), c1o2, zeroToken.A0C), "carrier_id"), c1o2, zeroToken.A0A), "carrier_logo_url"), c1o2, zeroToken.A0B), "ttl"), zeroToken.A01);
                                    C18O.A11(C36881iW.A01(c1o2), c48cA0V2, "enabled_ui_features", strA01);
                                    C18O.A11(C36881iW.A01(c1o2), c48cA0V2, "enabled_features_with_experiments", strA012);
                                    C18O.A11(C36881iW.A01(c1o2), c48cA0V2, "rewrite_rules", strA02);
                                    C18O.A11(C36881iW.A01(c1o2), c48cA0V2, "rewrite_rules_hash", strA00);
                                    c48cA0V2.Ck8(C18N.A0S(A00(c48cA0V2, C18N.A0S(A00(c48cA0V2, C18N.A0S(C36881iW.A01(c1o2), "unregistered_reason"), c1o2, zeroToken.A0M), "token_hash"), c1o2, zeroToken.A0L), "request_time"), zeroToken.A00);
                                    C18O.A11(A00(c48cA0V2, C18N.A0S(C36881iW.A00(fbUserSession, c1o2), "fast_hash"), c1o2, zeroToken.A0F), c48cA0V2, "pool_pricing_map", string);
                                    C18O.A11(A00(c48cA0V2, C18N.A0S(A00(c48cA0V2, C18N.A0S(A00(c48cA0V2, C18N.A0S(A00(c48cA0V2, C18N.A0S(C36881iW.A01(c1o2), "mqtt_host"), c1o2, zeroToken.A0H), "fbns_host"), c1o2, zeroToken.A0G), "product_alias"), c1o2, zeroToken.A0I), "eligibility_hash"), c1o2, zeroToken.A0E), c48cA0V2, "zero_traffic_enforcement_config", strA0T);
                                    C18O.A11(C36881iW.A01(c1o2), c48cA0V2, "zero_status_update_content", strA013);
                                    immutableList = zeroToken.A04;
                                    if (!immutableList.isEmpty()) {
                                    }
                                    c48cA0V2.commitImmediately();
                                }
                            } catch (IOException e5) {
                                e = e5;
                                strA00 = "";
                            }
                        } else {
                            strA0T = "";
                            strA00 = C0DI.A00(strA02);
                            strA013 = TIL.A01(zeroToken.A06);
                        }
                    } catch (IOException e6) {
                        e = e6;
                        strA0T = "";
                        strA00 = "";
                        C18960nH.A05(C36881iW.class, "Error serializing enabled ui features, rewrite rules, and pool pricing map, and zero traffic enforcement config.", e);
                        strA013 = "";
                        if (C18N.A1X(C1CO.A08(), 36323461840982238L)) {
                        }
                        C48c c48cA0V22 = C18P.A0V(c36881iWA0b.A01);
                        c48cA0V22.Ck8(C18N.A0S(A00(c48cA0V22, C18N.A0S(A00(c48cA0V22, C18N.A0S(A00(c48cA0V22, C18N.A0S(A00(c48cA0V22, C18N.A0S(A00(c48cA0V22, C18N.A0S(A00(c48cA0V22, C18N.A0S(C36881iW.A01(c1o2), "campaign"), c1o2, zeroToken.A09), "current_zero_rating_status"), c1o2, zeroToken.A0K), "reg_status"), c1o2, zeroToken.A0J), AbstractC93724aA.A00(131)), c1o2, zeroToken.A0C), "carrier_id"), c1o2, zeroToken.A0A), "carrier_logo_url"), c1o2, zeroToken.A0B), "ttl"), zeroToken.A01);
                        C18O.A11(C36881iW.A01(c1o2), c48cA0V22, "enabled_ui_features", strA01);
                        C18O.A11(C36881iW.A01(c1o2), c48cA0V22, "enabled_features_with_experiments", strA012);
                        C18O.A11(C36881iW.A01(c1o2), c48cA0V22, "rewrite_rules", strA02);
                        C18O.A11(C36881iW.A01(c1o2), c48cA0V22, "rewrite_rules_hash", strA00);
                        c48cA0V22.Ck8(C18N.A0S(A00(c48cA0V22, C18N.A0S(A00(c48cA0V22, C18N.A0S(C36881iW.A01(c1o2), "unregistered_reason"), c1o2, zeroToken.A0M), "token_hash"), c1o2, zeroToken.A0L), "request_time"), zeroToken.A00);
                        C18O.A11(A00(c48cA0V22, C18N.A0S(C36881iW.A00(fbUserSession, c1o2), "fast_hash"), c1o2, zeroToken.A0F), c48cA0V22, "pool_pricing_map", string);
                        C18O.A11(A00(c48cA0V22, C18N.A0S(A00(c48cA0V22, C18N.A0S(A00(c48cA0V22, C18N.A0S(A00(c48cA0V22, C18N.A0S(C36881iW.A01(c1o2), "mqtt_host"), c1o2, zeroToken.A0H), "fbns_host"), c1o2, zeroToken.A0G), "product_alias"), c1o2, zeroToken.A0I), "eligibility_hash"), c1o2, zeroToken.A0E), c48cA0V22, "zero_traffic_enforcement_config", strA0T);
                        C18O.A11(C36881iW.A01(c1o2), c48cA0V22, "zero_status_update_content", strA013);
                        immutableList = zeroToken.A04;
                        if (!immutableList.isEmpty()) {
                        }
                        c48cA0V22.commitImmediately();
                    }
                } catch (JSONException e7) {
                    throw new IOException(e7);
                }
            } catch (IOException e8) {
                e = e8;
                string = "";
                strA0T = "";
                strA00 = "";
                C18960nH.A05(C36881iW.class, "Error serializing enabled ui features, rewrite rules, and pool pricing map, and zero traffic enforcement config.", e);
                strA013 = "";
                if (C18N.A1X(C1CO.A08(), 36323461840982238L)) {
                }
                C48c c48cA0V222 = C18P.A0V(c36881iWA0b.A01);
                c48cA0V222.Ck8(C18N.A0S(A00(c48cA0V222, C18N.A0S(A00(c48cA0V222, C18N.A0S(A00(c48cA0V222, C18N.A0S(A00(c48cA0V222, C18N.A0S(A00(c48cA0V222, C18N.A0S(A00(c48cA0V222, C18N.A0S(C36881iW.A01(c1o2), "campaign"), c1o2, zeroToken.A09), "current_zero_rating_status"), c1o2, zeroToken.A0K), "reg_status"), c1o2, zeroToken.A0J), AbstractC93724aA.A00(131)), c1o2, zeroToken.A0C), "carrier_id"), c1o2, zeroToken.A0A), "carrier_logo_url"), c1o2, zeroToken.A0B), "ttl"), zeroToken.A01);
                C18O.A11(C36881iW.A01(c1o2), c48cA0V222, "enabled_ui_features", strA01);
                C18O.A11(C36881iW.A01(c1o2), c48cA0V222, "enabled_features_with_experiments", strA012);
                C18O.A11(C36881iW.A01(c1o2), c48cA0V222, "rewrite_rules", strA02);
                C18O.A11(C36881iW.A01(c1o2), c48cA0V222, "rewrite_rules_hash", strA00);
                c48cA0V222.Ck8(C18N.A0S(A00(c48cA0V222, C18N.A0S(A00(c48cA0V222, C18N.A0S(C36881iW.A01(c1o2), "unregistered_reason"), c1o2, zeroToken.A0M), "token_hash"), c1o2, zeroToken.A0L), "request_time"), zeroToken.A00);
                C18O.A11(A00(c48cA0V222, C18N.A0S(C36881iW.A00(fbUserSession, c1o2), "fast_hash"), c1o2, zeroToken.A0F), c48cA0V222, "pool_pricing_map", string);
                C18O.A11(A00(c48cA0V222, C18N.A0S(A00(c48cA0V222, C18N.A0S(A00(c48cA0V222, C18N.A0S(A00(c48cA0V222, C18N.A0S(C36881iW.A01(c1o2), "mqtt_host"), c1o2, zeroToken.A0H), "fbns_host"), c1o2, zeroToken.A0G), "product_alias"), c1o2, zeroToken.A0I), "eligibility_hash"), c1o2, zeroToken.A0E), c48cA0V222, "zero_traffic_enforcement_config", strA0T);
                C18O.A11(C36881iW.A01(c1o2), c48cA0V222, "zero_status_update_content", strA013);
                immutableList = zeroToken.A04;
                if (!immutableList.isEmpty()) {
                }
                c48cA0V222.commitImmediately();
            }
        } catch (IOException e9) {
            e = e9;
            strA02 = "";
            string = "";
            strA0T = "";
            strA00 = "";
            C18960nH.A05(C36881iW.class, "Error serializing enabled ui features, rewrite rules, and pool pricing map, and zero traffic enforcement config.", e);
            strA013 = "";
            if (C18N.A1X(C1CO.A08(), 36323461840982238L)) {
            }
            C48c c48cA0V2222 = C18P.A0V(c36881iWA0b.A01);
            c48cA0V2222.Ck8(C18N.A0S(A00(c48cA0V2222, C18N.A0S(A00(c48cA0V2222, C18N.A0S(A00(c48cA0V2222, C18N.A0S(A00(c48cA0V2222, C18N.A0S(A00(c48cA0V2222, C18N.A0S(A00(c48cA0V2222, C18N.A0S(C36881iW.A01(c1o2), "campaign"), c1o2, zeroToken.A09), "current_zero_rating_status"), c1o2, zeroToken.A0K), "reg_status"), c1o2, zeroToken.A0J), AbstractC93724aA.A00(131)), c1o2, zeroToken.A0C), "carrier_id"), c1o2, zeroToken.A0A), "carrier_logo_url"), c1o2, zeroToken.A0B), "ttl"), zeroToken.A01);
            C18O.A11(C36881iW.A01(c1o2), c48cA0V2222, "enabled_ui_features", strA01);
            C18O.A11(C36881iW.A01(c1o2), c48cA0V2222, "enabled_features_with_experiments", strA012);
            C18O.A11(C36881iW.A01(c1o2), c48cA0V2222, "rewrite_rules", strA02);
            C18O.A11(C36881iW.A01(c1o2), c48cA0V2222, "rewrite_rules_hash", strA00);
            c48cA0V2222.Ck8(C18N.A0S(A00(c48cA0V2222, C18N.A0S(A00(c48cA0V2222, C18N.A0S(C36881iW.A01(c1o2), "unregistered_reason"), c1o2, zeroToken.A0M), "token_hash"), c1o2, zeroToken.A0L), "request_time"), zeroToken.A00);
            C18O.A11(A00(c48cA0V2222, C18N.A0S(C36881iW.A00(fbUserSession, c1o2), "fast_hash"), c1o2, zeroToken.A0F), c48cA0V2222, "pool_pricing_map", string);
            C18O.A11(A00(c48cA0V2222, C18N.A0S(A00(c48cA0V2222, C18N.A0S(A00(c48cA0V2222, C18N.A0S(A00(c48cA0V2222, C18N.A0S(C36881iW.A01(c1o2), "mqtt_host"), c1o2, zeroToken.A0H), "fbns_host"), c1o2, zeroToken.A0G), "product_alias"), c1o2, zeroToken.A0I), "eligibility_hash"), c1o2, zeroToken.A0E), c48cA0V2222, "zero_traffic_enforcement_config", strA0T);
            C18O.A11(C36881iW.A01(c1o2), c48cA0V2222, "zero_status_update_content", strA013);
            immutableList = zeroToken.A04;
            if (!immutableList.isEmpty()) {
            }
            c48cA0V2222.commitImmediately();
        }
        if (C18N.A1X(C1CO.A08(), 36323461840982238L)) {
            C36891iX c36891iX = c36881iWA0b.A02;
            String str = zeroToken.A0L;
            synchronized (c36891iX) {
                HashMap map = c36891iX.A00;
                LinkedList linkedListA11 = (LinkedList) map.get(c1o2);
                if (linkedListA11 == null) {
                    linkedListA11 = C18N.A11();
                    map.put(c1o2, linkedListA11);
                }
                if (linkedListA11.size() == 5) {
                    linkedListA11.removeFirst();
                }
                linkedListA11.addLast(str);
            }
        }
        C48c c48cA0V22222 = C18P.A0V(c36881iWA0b.A01);
        c48cA0V22222.Ck8(C18N.A0S(A00(c48cA0V22222, C18N.A0S(A00(c48cA0V22222, C18N.A0S(A00(c48cA0V22222, C18N.A0S(A00(c48cA0V22222, C18N.A0S(A00(c48cA0V22222, C18N.A0S(A00(c48cA0V22222, C18N.A0S(C36881iW.A01(c1o2), "campaign"), c1o2, zeroToken.A09), "current_zero_rating_status"), c1o2, zeroToken.A0K), "reg_status"), c1o2, zeroToken.A0J), AbstractC93724aA.A00(131)), c1o2, zeroToken.A0C), "carrier_id"), c1o2, zeroToken.A0A), "carrier_logo_url"), c1o2, zeroToken.A0B), "ttl"), zeroToken.A01);
        C18O.A11(C36881iW.A01(c1o2), c48cA0V22222, "enabled_ui_features", strA01);
        C18O.A11(C36881iW.A01(c1o2), c48cA0V22222, "enabled_features_with_experiments", strA012);
        C18O.A11(C36881iW.A01(c1o2), c48cA0V22222, "rewrite_rules", strA02);
        C18O.A11(C36881iW.A01(c1o2), c48cA0V22222, "rewrite_rules_hash", strA00);
        c48cA0V22222.Ck8(C18N.A0S(A00(c48cA0V22222, C18N.A0S(A00(c48cA0V22222, C18N.A0S(C36881iW.A01(c1o2), "unregistered_reason"), c1o2, zeroToken.A0M), "token_hash"), c1o2, zeroToken.A0L), "request_time"), zeroToken.A00);
        C18O.A11(A00(c48cA0V22222, C18N.A0S(C36881iW.A00(fbUserSession, c1o2), "fast_hash"), c1o2, zeroToken.A0F), c48cA0V22222, "pool_pricing_map", string);
        C18O.A11(A00(c48cA0V22222, C18N.A0S(A00(c48cA0V22222, C18N.A0S(A00(c48cA0V22222, C18N.A0S(A00(c48cA0V22222, C18N.A0S(C36881iW.A01(c1o2), "mqtt_host"), c1o2, zeroToken.A0H), "fbns_host"), c1o2, zeroToken.A0G), "product_alias"), c1o2, zeroToken.A0I), "eligibility_hash"), c1o2, zeroToken.A0E), c48cA0V22222, "zero_traffic_enforcement_config", strA0T);
        C18O.A11(C36881iW.A01(c1o2), c48cA0V22222, "zero_status_update_content", strA013);
        immutableList = zeroToken.A04;
        if (!immutableList.isEmpty()) {
            try {
                strA022 = A02(immutableList);
            } catch (IOException e10) {
                C18960nH.A05(C36881iW.class, "Error serializing backup rewrite rules.", e10);
            }
            C18O.A11(C36881iW.A01(c1o2), c48cA0V22222, "backup_rewrite_rules", strA022);
        }
        c48cA0V22222.commitImmediately();
    }

    public static final void A07(final FbUserSession fbUserSession, C1O2 c1o2, C41771sF c41771sF, final String str, final String str2, final boolean z) {
        C41791sH c41791sH;
        FbUserSession fbUserSession2;
        C1O2 c1o22;
        String str3;
        String str4;
        C0M4 c0m4;
        C85613ym c85613ym;
        C85613ym c85613ym2;
        String strA02 = ((C57422hk) c41771sF.A0A.get()).A02();
        boolean zBooleanValue = ((Boolean) AbstractC272018e.A05(114735)).booleanValue();
        if (strA02.equals("none")) {
            C5H6 c5h6 = new C5H6(C18N.A0W(c41771sF.A08), (Boolean) AbstractC272018e.A05(114732), str, C36881iW.A04(c41771sF.A0C), "", "", c1o2.toString(), c41771sF.A0H(), str2, zBooleanValue, z);
            if (c5h6.A02.A01(2)) {
                c5h6.A01.markerPoint(238960560, c5h6.A00, "fetch_zero_token_no_network");
            }
            c5h6.A01.markerEnd(238960560, c5h6.A00, (short) 4);
            if (!z || (c85613ym2 = ((C59282m8) c41771sF.A09.get()).A0B) == null) {
                return;
            }
            c85613ym2.A01();
            return;
        }
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac5(2342168734501722858L, false)) {
            QuickPerformanceLogger quickPerformanceLoggerA0W = C18N.A0W(c41771sF.A08);
            C0M4 c0m42 = c41771sF.A0C;
            new C5H6(quickPerformanceLoggerA0W, (Boolean) AbstractC272018e.A05(114732), str, C36881iW.A04(c0m42), "", "", c1o2.toString(), C18N.A0b(c0m42).A0D(c1o2), str2, zBooleanValue, z).A02();
            if (z && (c85613ym = ((C59282m8) c41771sF.A09.get()).A0B) != null) {
                c85613ym.A00();
            }
            c41771sF.A0P("disabled", null);
            return;
        }
        C41791sH c41791sH2 = (C41791sH) c41771sF.A0B.get();
        if (zBooleanValue) {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
            if (!mobileConfigUnsafeContext.Ac5(2342168734501722858L, false)) {
                new C5H6(C18N.A0W(c41791sH2.A02), (Boolean) AbstractC272018e.A05(114732), str, C36881iW.A04(c41791sH2.A06), "", "", "dual", "", str2, true, z).A02();
                if (!z) {
                    return;
                } else {
                    c0m4 = c41791sH2.A03;
                }
            } else if (mobileConfigUnsafeContext.Ac4(36310632780661704L) || "debug_graphql_dual_token_verification".equals(str)) {
                final C69963Ij c69963Ij = (C69963Ij) c41791sH2.A04.get();
                QuickPerformanceLogger quickPerformanceLoggerA0W2 = C18N.A0W(c69963Ij.A03);
                C0M4 c0m43 = c69963Ij.A07;
                String strA04 = C36881iW.A04(c0m43);
                C36881iW c36881iWA0b = C18N.A0b(c0m43);
                C1O2 c1o23 = C1O2.DIALTONE;
                final C5H6 c5h62 = new C5H6(quickPerformanceLoggerA0W2, (Boolean) AbstractC272018e.A05(114732), str, strA04, AbstractC41861sQ.A03(c36881iWA0b.A0C(c1o23)), "", Property.ICON_TEXT_FIT_BOTH, "", str2, true, z);
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac5(2342168734501722858L, false)) {
                    C0M4 c0m44 = c69963Ij.A02;
                    if (((C41791sH) c0m44.get()).A07.containsKey(c1o23)) {
                        if (((C41791sH) c0m44.get()).A07.containsKey(C1O2.NORMAL)) {
                            c5h62.A01();
                            return;
                        }
                    }
                    C41791sH c41791sH3 = (C41791sH) c0m44.get();
                    C1O2 c1o24 = C1O2.NORMAL;
                    c41791sH3.A06(c1o24, "fetch_attempt", str);
                    ((C41791sH) c0m44.get()).A06(c1o23, "fetch_attempt", str);
                    long jA0D = C18P.A0D(c69963Ij.A00) - C18N.A0b(c0m43).A05(C36881iW.A02());
                    C18N.A0b(c0m43).A0K(c1o24);
                    C18N.A0b(c0m43).A0K(c1o23);
                    final String strA0H = ((C41771sF) c69963Ij.A04.get()).A0H();
                    C4LW c4lw = new C4LW() { // from class: X.3VK
                        @Override // p000X.C4LW
                        public void onFailure(Throwable th) {
                            C69963Ij c69963Ij2 = c69963Ij;
                            FbUserSession fbUserSession3 = fbUserSession;
                            String str5 = str;
                            boolean z2 = z;
                            C5H6 c5h63 = c5h62;
                            String str6 = strA0H;
                            C0M4 c0m45 = c69963Ij2.A02;
                            ((C41791sH) c0m45.get()).A03(fbUserSession3, C1O2.DIALTONE, c5h63, str5, str6, th, z2);
                            ((C41791sH) c0m45.get()).A03(fbUserSession3, C1O2.NORMAL, c5h63, str5, str6, th, z2);
                        }

                        @Override // p000X.C4LW
                        public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                            C69753He c69753He = (C69753He) obj;
                            C69963Ij c69963Ij2 = c69963Ij;
                            FbUserSession fbUserSession3 = fbUserSession;
                            String str5 = str;
                            boolean z2 = z;
                            C5H6 c5h63 = c5h62;
                            String str6 = str2;
                            C0M4 c0m45 = c69963Ij2.A02;
                            ((C41791sH) c0m45.get()).A02(fbUserSession3, c69753He.A00, C1O2.DIALTONE, c5h63, str5, str6, z2);
                            ((C41791sH) c0m45.get()).A02(fbUserSession3, c69753He.A01, C1O2.NORMAL, c5h63, str5, str6, z2);
                        }
                    };
                    C5H9 c5h9 = (C5H9) c69963Ij.A01.get();
                    C0M4 c0m45 = c69963Ij.A06;
                    ((C57422hk) c0m45.get()).A00();
                    ((C57422hk) c0m45.get()).A02();
                    boolean z2 = !C18N.A0b(c0m43).A0M(c1o23);
                    boolean z3 = !C18N.A0b(c0m43).A0M(c1o24);
                    String strA0F = C18N.A0b(c0m43).A0F(c1o23);
                    String strA0F2 = C18N.A0b(c0m43).A0F(c1o24);
                    SettableFuture settableFutureA0f = C18N.A0f();
                    GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
                    graphQlQueryParamSet.A06("hash_dialtone_token", strA0F);
                    graphQlQueryParamSet.A06("hash_normal_token", strA0F2);
                    graphQlQueryParamSet.A04("needs_backup_rules_for_dialtone_token", Boolean.valueOf(z2));
                    graphQlQueryParamSet.A04("needs_backup_rules_for_normal_token", Boolean.valueOf(z3));
                    graphQlQueryParamSet.A06(AbstractC93724aA.A00(1549), str);
                    C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSet, new C84783ws(C32E.class, null, "FetchZeroDualTokenQuery", null, "fbandroid", null, 1382815674, 0, 2450917017L, 2450917017L, false, true));
                    c84793wtA0F.A08 = EnumC84823wx.A05;
                    c84793wtA0F.A04 = 0L;
                    ((C95214d3) c5h9.A06.get()).A08(fbUserSession, new C49366Nmq(settableFutureA0f, c5h9, 1), new EG3(settableFutureA0f, fbUserSession, 4), c84793wtA0F);
                    C1E6.A0C(c5h9.A05, c4lw, settableFutureA0f);
                    c5h62.A03(true, jA0D);
                    C85613ym c85613ym3 = ((C59282m8) c69963Ij.A05.get()).A0B;
                    if (c85613ym3 != null) {
                        c85613ym3.A02(z, str);
                    }
                    ((C41791sH) c0m44.get()).A07.put(c1o23, settableFutureA0f);
                    ((C41791sH) c0m44.get()).A07.put(c1o24, settableFutureA0f);
                    return;
                }
                c5h62.A02();
                if (!z) {
                    return;
                } else {
                    c0m4 = c69963Ij.A05;
                }
            } else {
                c41791sH2.A04(fbUserSession, C1O2.DIALTONE, str, str2, z);
                c1o22 = C1O2.NORMAL;
                c41791sH = c41791sH2;
                fbUserSession2 = fbUserSession;
                str3 = str;
                str4 = str2;
            }
            C85613ym c85613ym4 = ((C59282m8) c0m4.get()).A0B;
            if (c85613ym4 != null) {
                c85613ym4.A00();
                return;
            }
            return;
        }
        c41791sH = c41791sH2;
        fbUserSession2 = fbUserSession;
        c1o22 = c1o2;
        str3 = str;
        str4 = str2;
        c41791sH.A04(fbUserSession2, c1o22, str3, str4, z);
    }

    public static void A08(FbUserSession fbUserSession, C41771sF c41771sF, ImmutableList immutableList) {
        c41771sF.A0K = immutableList;
        CallerContext.A09(C41771sF.class, "set_rules");
        c41771sF.A0J(fbUserSession);
    }

    public static void A09(C41771sF c41771sF, RuntimeException runtimeException, String str, int i) {
        C0M4 c0m4 = c41771sF.A08;
        C18N.A0V(c0m4).markerPoint(238955085, i, str);
        C18N.A0V(c0m4).markerAnnotate(238955085, i, "exception", runtimeException.getMessage());
        C18N.A0V(c0m4).markerAnnotate(238955085, i, AbstractC93724aA.A00(78), Arrays.toString(runtimeException.getStackTrace()));
        C18N.A0V(c0m4).markerEnd(238955085, i, (short) 3);
    }

    public static void A0A(C41771sF c41771sF, String str, String str2) {
        if (str == null && str2 == null) {
            ((C49Y) c41771sF.A06.get()).Cus("com.facebook.zero.ZERO_RATING_STATE_CHANGED");
        } else {
            ((C49Y) c41771sF.A06.get()).Cur(new Intent("com.facebook.zero.ZERO_RATING_STATE_CHANGED").putExtra("switch_mode_join_id", str).putExtra("fetch_token_join_id", str2));
        }
    }

    public static void A0B(C41771sF c41771sF, String str, boolean z) {
        ImmutableMap immutableMap = c41771sF.A01.A00;
        C42421tg c42421tg = immutableMap.containsKey(str) ? (C42421tg) immutableMap.get(str) : new C42421tg();
        C42431th.A00(AbstractC187008qz.A00(), c42421tg.A00, c42421tg.A01, str, "FEATURE", z, ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325660863519405L));
    }

    private void A0C(String str) {
        C56362fT c56362fT = (C56362fT) this.A0F.get();
        synchronized (c56362fT) {
            if (str != null) {
                if (!str.equals(c56362fT.A00) && !str.isEmpty()) {
                    c56362fT.A00 = str;
                    List list = c56362fT.A02;
                    if (!list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            C56352fS c56352fS = ((C56342fP) it.next()).A00;
                            if (c56352fS != null) {
                                MetaEncryptedMessagingMCFBridgejniDispatcher.MEMContextZeroRatingStateChangedNative(c56352fS, str, null, null);
                            }
                        }
                    }
                }
            }
        }
    }

    private void A0D(String str, String str2) {
        Intent intentA08;
        C51022Nn c51022Nn = (C51022Nn) this.A0H.get();
        if (!C18P.A1Q(16675)) {
            C1BN.A0B();
            C51112Ny c51112Ny = c51022Nn.A00;
            if (c51112Ny == null) {
                return;
            }
            C51002Nl c51002Nl = c51112Ny.A00;
            JSONObject jSONObjectA00 = C51002Nl.A00(c51002Nl, C51042Np.A03);
            String packageName = c51002Nl.A00.getPackageName();
            if (!packageName.contains("com.instagram.lite")) {
                packageName.contains("com.instagram.android");
            }
            jSONObjectA00.optString("host_name_v6", "mqtt-mini.facebook.com");
            intentA08 = AnonymousClass001.A08("com.facebook.rti.mqtt.ACTION_ZR_SWITCH");
        } else {
            if (c51022Nn.A00 == null) {
                return;
            }
            intentA08 = AnonymousClass001.A08("com.facebook.rti.mqtt.ACTION_ZR_SWITCH");
            if (!AbstractC29281Ij.A0A(str)) {
                intentA08.putExtra("extra_mqtt_endpoint", str);
            }
            if (!AbstractC29281Ij.A0A(str2)) {
                intentA08.putExtra("extra_fbns_endpoint", str2);
            }
        }
        C18O.A0M().A0F("MQTT_CONFIG_CHANGE_DOMAIN").A0L(c51022Nn.A01, intentA08, "com.facebook.permission.prod.FB_APP_COMMUNICATION");
    }

    public ImmutableList A0E(FbUserSession fbUserSession) {
        ImmutableList.Builder builder;
        InterfaceC88924Cq interfaceC88924CqA0N;
        long j;
        ImmutableList immutableList;
        if (((Boolean) C1C7.A04(fbUserSession, 98318)).booleanValue() || ((Boolean) AbstractC272018e.A05(98824)).booleanValue()) {
            if (this.A02) {
                this.A02 = false;
                ((C59282m8) this.A09.get()).A01(fbUserSession, "force_backup_rules");
            }
            if (AbstractC85663yr.A00()) {
                ImmutableList immutableList2 = !((Boolean) AbstractC272018e.A05(147537)).booleanValue() ? InterfaceC89504Fm.A01 : InterfaceC89504Fm.A00;
                if (!C3MS.A02()) {
                    ImmutableList.Builder builder2 = ImmutableList.builder();
                    builder2.addAll(immutableList2);
                    return C1C4.A02(builder2, C3MS.A01(C18N.A0v(C18N.A0N(AbstractC85663yr.A00), 18874422761031481L)));
                }
                if (((C44955LEa) C271918d.A00(131282).get()).A01(MJG.A0H) != 2) {
                    C0M4 c0m4 = C3MS.A00;
                    if (C18N.A1X(C18N.A0N(c0m4), 18311472807500593L)) {
                        builder = ImmutableList.builder();
                        builder.addAll(immutableList2);
                        interfaceC88924CqA0N = C18N.A0N(c0m4);
                        j = 18874422760834872L;
                    } else {
                        if (!C18N.A1X(C18N.A0N(c0m4), 18311472807762740L)) {
                            return immutableList2;
                        }
                        builder = ImmutableList.builder();
                        builder.addAll(immutableList2);
                        interfaceC88924CqA0N = C18N.A0N(C3MS.A00);
                        j = 18874422761228090L;
                    }
                } else {
                    builder = ImmutableList.builder();
                    builder.addAll(immutableList2);
                    interfaceC88924CqA0N = C18N.A0N(C3MS.A00);
                    j = 18874422761228090L;
                }
                return C1C4.A02(builder, C3MS.A01(C18N.A0v(interfaceC88924CqA0N, j)));
            }
            if (((C59282m8) this.A09.get()).A03()) {
                if (this.A0J == null) {
                    A04();
                }
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                return (mobileConfigUnsafeContext.Ac5(2342168734501722858L, false) != mobileConfigUnsafeContext.Ac5(2342168734501722858L, true) || this.A0J == null) ? !((Boolean) AbstractC272018e.A05(147537)).booleanValue() ? InterfaceC89504Fm.A01 : InterfaceC89504Fm.A00 : this.A0J;
            }
        }
        synchronized (this) {
            if (this.A0K == null) {
                A05(fbUserSession);
            }
            immutableList = this.A0K;
        }
        return immutableList;
    }

    public ImmutableSet A0F() {
        if (this.A0L == null || A0N != A01()) {
            A03();
        }
        return this.A0L;
    }

    public String A0G() {
        return ((C36881iW) this.A0C.get()).A0C(AbstractC41861sQ.A01((String) AbstractC272018e.A05(98317)));
    }

    public String A0H() {
        return ((C36881iW) this.A0C.get()).A0D(AbstractC41861sQ.A01((String) AbstractC272018e.A05(98317)));
    }

    public void A0I() {
        String str;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        String str2 = "disabled";
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac5(2342168734501722858L, false)) {
            C0M4 c0m4 = this.A0A;
            if (((C57422hk) c0m4.get()).A02().equals("none")) {
                return;
            }
            if (A0Q()) {
                A0P("disabled", null);
                ((C49Y) this.A06.get()).Cus("com.facebook.zero.ZERO_RATING_DISABLED_ON_WIFI");
                return;
            }
            if (((InterfaceC17960lN) this.A04.get()).now() - ((C36881iW) this.A0C.get()).A05(C36881iW.A02()) >= ((FbSharedPreferences) ((C36881iW) r2.get()).A01.get()).Atr((C28051Cd) C36881iW.A01(C36881iW.A02()).A06("ttl"), ARDRemoteModelVersionFetcher.REQUEST_CACHE_TTL_SECONDS) * 1000) {
                str = "ttl_expired";
            } else {
                if (((Boolean) C1C7.A04(fbUserSessionA06, 98318)).booleanValue() && ((C59282m8) this.A09.get()).A03()) {
                    return;
                }
                String strReplaceAll = String.valueOf((int) ((Math.random() * 9000.0d) + 1000.0d)).replaceAll(".(?!$)", "$0:");
                C28991He c28991He = (C28991He) AbstractC272018e.A05(69206);
                C0M4 c0m42 = this.A05;
                CarrierAndSimMccMnc carrierAndSimMccMnc = new CarrierAndSimMccMnc(C18N.A0Q(c0m42).BGI(C18N.A0T(c28991He.A09), strReplaceAll));
                CarrierAndSimMccMnc carrierAndSimMccMncA00 = ((C57422hk) c0m4.get()).A00();
                FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m42);
                C28051Cd c28051CdA0T = C18N.A0T(c28991He.A0R);
                C24750yX.A0G(c28051CdA0T, 1);
                String strA3Y = ((C19F) fbSharedPreferencesA0Q).A3Y(c28051CdA0T, "none");
                if (carrierAndSimMccMncA00.equals(carrierAndSimMccMnc) && ((C57422hk) c0m4.get()).A02().equals(strA3Y)) {
                    str2 = "enabled";
                } else {
                    C28991He c28991He2 = (C28991He) AbstractC272018e.A05(69206);
                    C48c c48cA0V = C18P.A0V(c0m42);
                    c48cA0V.CkF(C18N.A0T(c28991He2.A09), ((C57422hk) c0m4.get()).A00().toString());
                    c48cA0V.CkF(C18N.A0T(c28991He2.A0R), ((C57422hk) c0m4.get()).A02());
                    c48cA0V.commit();
                    str = "mccmnc_changed";
                }
            }
            A0K(fbUserSessionA06, str);
            return;
        }
        A0P(str2, null);
    }

    public void A0J(FbUserSession fbUserSession) {
        ImmutableList immutableListA0E = A0E(fbUserSession);
        Iterator it = this.A0I.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC89504Fm) it.next()).CQz(fbUserSession, immutableListA0E);
            } catch (Exception e) {
                C18N.A0I(this.A0E).softReport("FbZeroTokenManagerApplyRewriteRules", e);
            }
        }
    }

    @NeverInline
    public void A0K(FbUserSession fbUserSession, String str) {
        A07(fbUserSession, AbstractC41861sQ.A01((String) AbstractC272018e.A05(98317)), this, str, "", false);
    }

    public void A0L(ZeroToken zeroToken, C1O2 c1o2) {
        FbUserSession fbUserSessionA01 = C1BN.A01();
        C41791sH c41791sH = (C41791sH) this.A0B.get();
        zeroToken.toString();
        c41791sH.A02(fbUserSessionA01, zeroToken, c1o2, null, "login", null, false);
    }

    @NeverInline
    public void A0M(InterfaceC879347t interfaceC879347t) {
        ((C41791sH) this.A0B.get()).A05(interfaceC879347t);
    }

    public void A0N(InterfaceC879347t interfaceC879347t) {
        C41791sH c41791sH = (C41791sH) this.A0B.get();
        synchronized (c41791sH) {
            c41791sH.A08.remove(interfaceC879347t);
        }
    }

    public void A0O(C1O2 c1o2, String str) {
        ((C41791sH) this.A0B.get()).A04(C1BN.A01(), c1o2, str, null, false);
    }

    public void A0P(String str, String str2) {
        C0M4 c0m4 = this.A0C;
        ((C36881iW) c0m4.get()).A0L(AbstractC41861sQ.A01((String) AbstractC272018e.A05(98317)), str);
        A0A(this, null, str2);
        C1O2 c1o2A01 = AbstractC41861sQ.A01((String) AbstractC272018e.A05(98317));
        ((C36881iW) c0m4.get()).A0H(c1o2A01, XplatRemoteAsset.UNKNOWN);
        String strA0I = ((C36881iW) c0m4.get()).A0I(c1o2A01, XplatRemoteAsset.UNKNOWN);
        String strA0J = ((C36881iW) c0m4.get()).A0J(c1o2A01, "unavailable");
        if (!((C4BJ) this.A07.get()).BYw() || A0Q()) {
            return;
        }
        if ((((MobileConfigUnsafeContext) C1CO.A08()).Ac5(2342168734501722858L, false) && strA0I.equals(XplatRemoteAsset.UNKNOWN)) || strA0J.equals("unavailable")) {
            return;
        }
        A0Q();
        Intent intent = new Intent("com.facebook.zero.ZERO_RATING_STATE_UNREGISTERED_REASON");
        intent.putExtra("unregistered_reason", strA0J);
        ((C49Y) this.A06.get()).Cur(intent);
    }

    public boolean A0Q() {
        String strA02 = ((C57422hk) this.A0A.get()).A02();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        return strA02.equals("wifi") && !(mobileConfigUnsafeContext.Ac4(36310632785576958L) ? mobileConfigUnsafeContext.Ac4(36314240545530032L) : ((FbSharedPreferences) this.A05.get()).Ac7((C28051Cd) ((C28991He) AbstractC272018e.A05(69206)).A02.getValue(), false));
    }

    public boolean A0R(FbUserSession fbUserSession, String str) {
        boolean zContains = A0F().contains(str);
        ((C28521Fb) this.A0D.get()).A00("isUiFeatureEnabled", new Runnable() { // from class: X.1te
            public static final String __redex_internal_original_name = "FbZeroTokenManager$$ExternalSyntheticLambda0";
            public final /* synthetic */ FbUserSession A00;
            public final /* synthetic */ C41771sF A01;
            public final /* synthetic */ String A02;
            public final /* synthetic */ boolean A03;

            public /* synthetic */ RunnableC42401te(FbUserSession fbUserSession2, C41771sF this, String str2, boolean zContains2) {
                c41771sF = this;
                fbUserSession = fbUserSession2;
                str = str2;
                z = zContains2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean zAcD;
                final C41771sF c41771sF = c41771sF;
                final FbUserSession fbUserSession2 = fbUserSession;
                final String str2 = str;
                final boolean z = z;
                C42411tf c42411tf = (C42411tf) C272118f.A01(147522);
                if (c42411tf.A04) {
                    zAcD = c42411tf.A03;
                } else {
                    zAcD = ((MobileConfigUnsafeContext) c42411tf.A08).AcD(C1DO.A09, 72339885078744553L);
                    c42411tf.A03 = zAcD;
                    c42411tf.A04 = true;
                }
                if (zAcD) {
                    ((C4C8) c41771sF.A03.get()).Chn(new Runnable() { // from class: X.3Zt
                        public static final String __redex_internal_original_name = "FbZeroTokenManager$$ExternalSyntheticLambda1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C41771sF.A0B(c41771sF, str2, z);
                        }
                    });
                } else {
                    C41771sF.A0B(c41771sF, str2, z);
                }
            }
        });
        return zContains2;
    }

    @Override // p000X.C4LV
    public void BoW(Context context, C3I6 c3i6, boolean z) {
        ((C41791sH) this.A0B.get()).A01();
        FbUserSession fbUserSessionA05 = C1BN.A05(context);
        String str = c3i6.A02;
        A05(fbUserSessionA05);
        A03();
        A04();
        C1O2 c1o2A00 = AbstractC41861sQ.A00();
        C0M4 c0m4 = this.A0C;
        A0D(C19F.A03(C18N.A0S(C36881iW.A01(c1o2A00), "mqtt_host"), C18N.A0Q(C18N.A0b(c0m4).A01)), C19F.A03(C18N.A0S(C36881iW.A01(c1o2A00), "fbns_host"), C18N.A0Q(C18N.A0b(c0m4).A01)));
        A0A(this, str, null);
        A0I();
        if (z) {
            C1O2 c1o2 = C1O2.NORMAL;
            String strA03 = C19F.A03(C18N.A0S(C36881iW.A01(c1o2), "campaign"), C18N.A0Q(C18N.A0b(c0m4).A01));
            Parcelable.Creator creator = ZeroToken.CREATOR;
            if (AbstractC29281Ij.A0A(strA03) || strA03.equals(ConstantsKt.CAMERA_ID_FRONT) || strA03.equals("-1")) {
                A07(fbUserSessionA05, c1o2, this, "prefetch", null, false);
            }
        }
    }

    @Override // p000X.InterfaceC879347t
    public void C5X(FbUserSession fbUserSession, C1O2 c1o2, String str, Throwable th) {
        th.getMessage();
        if (c1o2 == AbstractC41861sQ.A00()) {
            A0P(XplatRemoteAsset.UNKNOWN, null);
        } else {
            C18N.A0b(this.A0C).A0L(c1o2, XplatRemoteAsset.UNKNOWN);
        }
    }

    @Override // p000X.InterfaceC879347t
    public void C5Y(FbUserSession fbUserSession, ZeroToken zeroToken, C1O2 c1o2, String str, String str2) throws JSONException, IOException {
        C59282m8 c59282m8;
        String str3;
        if (c1o2 == C1O2.NORMAL && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342153642002940969L)) {
            synchronized (this) {
                this.A0M = true;
            }
        }
        zeroToken.toString();
        if (zeroToken.equals(ZeroToken.A0N)) {
            c59282m8 = (C59282m8) this.A09.get();
            str3 = "null_token_received";
        } else {
            A06(fbUserSession, zeroToken, c1o2, this);
            if (c1o2 != AbstractC41861sQ.A00()) {
                return;
            }
            ImmutableSet immutableSet = zeroToken.A08;
            C41781sG c41781sG = zeroToken.A02;
            this.A0L = immutableSet;
            this.A01 = c41781sG;
            A0N = c1o2;
            this.A0L.size();
            ImmutableList immutableList = zeroToken.A05;
            A08(fbUserSession, this, immutableList);
            C1079855d c1079855d = (C1079855d) this.A0G.get();
            String str4 = zeroToken.A0D;
            c1079855d.A03(immutableList, str4);
            A0D(zeroToken.A0H, zeroToken.A0G);
            A0C(str4);
            ImmutableList immutableList2 = zeroToken.A04;
            if (!immutableList2.isEmpty()) {
                this.A0J = immutableList2;
                CallerContext.A09(C41771sF.class, "set_backup_rules");
                A0J(fbUserSession);
                synchronized (this) {
                    if (this.A0J == null) {
                        A04();
                    }
                }
            }
            c59282m8 = (C59282m8) this.A09.get();
            str3 = "new_token_received";
        }
        C59282m8.A00(fbUserSession, c59282m8, str3, false);
        A0P("enabled", str2);
    }

    @Override // p000X.InterfaceC76143eZ
    public void onAfterDialtoneStateChanged(boolean z, Context context) {
        BoW(context, new C3I6(), z);
    }

    @Override // p000X.InterfaceC76143eZ
    public void onBeforeDialtoneStateChanged(boolean z) {
    }
}
