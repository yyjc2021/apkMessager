package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fos.headersv2.fb4aorca.HeadersV2ConfigurationRequestParams;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Hh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C110745Hh {
    public final C0M4 A04 = new C271818c(132408);
    public final C0M4 A03 = new C271818c(16397);
    public final C0M4 A00 = new C271918d(132407);
    public final C0M4 A02 = new C271918d(132409);
    public final C0M4 A01 = new C271818c(163956);

    public static void A00(FbUserSession fbUserSession, OWG owg, C110745Hh c110745Hh, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, boolean z2, boolean z3) {
        ListenableFuture listenableFutureA00;
        int i;
        AbstractC62992t9 abstractC62992t9A02;
        C49194Nj7 c49194Nj7 = (C49194Nj7) c110745Hh.A04.get();
        String strA02 = AbstractC93754aD.A0P(c110745Hh.A01, fbUserSession).A02();
        C0M4 c0m4 = c110745Hh.A03;
        Executor executor = (Executor) c0m4.get();
        if (z) {
            C0M4 c0m42 = c49194Nj7.A03;
            c0m42.get();
            c0m42.get();
            i = 1;
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s|%s", "256002347743983", AnonymousClass000.A00(8));
            C0M4 c0m43 = c49194Nj7.A04;
            FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m43);
            C28051Cd c28051Cd = C1E9.A0e;
            c49194Nj7.A02.get();
            String strA0x = AbstractC10760Rg.A0x("https://b-graph.", fbSharedPreferencesA0Q.BGI(c28051Cd, "facebook.com"), "/zero_headers_ping_params_v2?fields=", str4);
            try {
                String strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe("logged_out_id=%s&c=%s&interface=mobile&reason=%s&method=GET&fb_api_req_friendly_name=%s&fb_api_caller_class=%s&access_token=%s&default_network_interface=%s&infra_flow_id=%s", URLEncoder.encode(str, "UTF-8"), str2 != null ? URLEncoder.encode(str2, "UTF-8") : "", URLEncoder.encode(str5, "UTF-8"), C18M.A00(453), C49194Nj7.__redex_internal_original_name, URLEncoder.encode(strLocaleSafe, "UTF-8"), str3, str7);
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("User-Agent", c49194Nj7.A05.get());
                mapA0w.put("zero-http-cellular-network-override", ConstantsKt.CAMERA_ID_BACK);
                String strBGH = C18N.A0Q(c0m43).BGH(C18N.A0T(C28991He.A13));
                if (strBGH != null) {
                    mapA0w.put("zero-dogfood-device-id", strBGH);
                }
                ViewerContext viewerContextA00 = C1CL.A00(fbUserSession);
                if (viewerContextA00 != ViewerContext.A01) {
                    mapA0w.put("Authorization", AbstractC10760Rg.A0Z("OAuth ", viewerContextA00.mAuthToken));
                }
                listenableFutureA00 = ((Nj9) c49194Nj7.A01.get()).A00(C0RG.A00, strA0x, strLocaleSafe2, str7, mapA0w);
            } catch (UnsupportedEncodingException e) {
                abstractC62992t9A02 = new FJ2();
                abstractC62992t9A02.setException(e);
            }
        } else {
            HeadersV2ConfigurationRequestParams headersV2ConfigurationRequestParams = new HeadersV2ConfigurationRequestParams();
            headersV2ConfigurationRequestParams.A03 = str;
            headersV2ConfigurationRequestParams.A02 = str2;
            headersV2ConfigurationRequestParams.A07 = str3;
            headersV2ConfigurationRequestParams.A04 = str4;
            headersV2ConfigurationRequestParams.A08 = str5;
            headersV2ConfigurationRequestParams.A00 = 4;
            headersV2ConfigurationRequestParams.A05 = strA02;
            headersV2ConfigurationRequestParams.A09 = z2;
            headersV2ConfigurationRequestParams.A0A = z3;
            headersV2ConfigurationRequestParams.A01 = str6;
            headersV2ConfigurationRequestParams.A06 = str7;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("headersConfigurationRequestParams", headersV2ConfigurationRequestParams);
            listenableFutureA00 = C1ER.A00(C1EO.A00(bundleA0G, fbUserSession, CallerContext.A06(C49194Nj7.class), (BlueServiceOperationFactory) c49194Nj7.A00.get(), C18M.A00(454), -390227253), true);
            i = 0;
        }
        abstractC62992t9A02 = C2AA.A02(new O45(c49194Nj7, i), listenableFutureA00, executor);
        C1E6.A0C(c0m4, new O53(c110745Hh, owg, 1), abstractC62992t9A02);
    }

    public void A01(OWG owg, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, boolean z2, boolean z3, boolean z4) {
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(FbInjector.A00());
        if (z2) {
            ((Executor) this.A03.get()).execute(new RunnableC59738TwZ(fbUserSessionA0N, owg, this, str, str2, str3, str4, str5, str6, str7, z, z3, z4));
        } else {
            A00(fbUserSessionA0N, owg, this, str, str2, str3, str4, str5, str6, str7, z, z3, z4);
        }
    }
}
