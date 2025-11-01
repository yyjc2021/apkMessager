package p000X;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes9.dex */
public abstract class NC9 {
    public static final LMT A0L;
    public static final LMT A0M;
    public static final LMT A0N;
    public static final LMT A0O;
    public static final LMT A0P;
    public static final LMT A0Q;
    public static final LMT A0R;
    public static final LMT A0S;
    public static final LMT A0T;
    public static final LMT A0U;
    public static final LMT A0V;
    public static final LMT A0W;
    public static final LMT A0X;
    public static final LMT A0Y;
    public static final LMT A0Z;
    public static final LMT A0a;
    public static final LMT A0b;
    public static final LMT A0c;
    public static final LMT A0d;
    public static final LMT A0e;
    public static final LMT A0f;
    public static final LMT A0g;
    public static final LMT A0h;
    public static final LMT A0i;
    public static final LMT A0j;
    public static final LMT A0k;
    public static final LMT A0l;
    public static final LMT A0m;
    public static final LMT A0o;
    public static final LMX A13;
    public static final LMX A15;
    public static final LMZ A17;
    public static final LMZ A18;
    public static final C45048LMa A19;
    public static final LMY A1A;
    public static final LMR A05 = new LMR("VISUAL_STATE_CALLBACK", "VISUAL_STATE_CALLBACK");
    public static final LMR A01 = new LMR("OFF_SCREEN_PRERASTER", "OFF_SCREEN_PRERASTER");
    public static final LMU A0r = new LMU("SAFE_BROWSING_ENABLE", "SAFE_BROWSING_ENABLE");
    public static final LMS A0C = new LMS("DISABLED_ACTION_MODE_MENU_ITEMS", "DISABLED_ACTION_MODE_MENU_ITEMS");
    public static final LMV A11 = new LMV("START_SAFE_BROWSING", "START_SAFE_BROWSING");

    @Deprecated
    public static final LMV A0s = new LMV("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_WHITELIST");

    @Deprecated
    public static final LMV A0t = new LMV("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_ALLOWLIST");
    public static final LMV A0u = new LMV("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_WHITELIST");
    public static final LMV A0v = new LMV("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_ALLOWLIST");
    public static final LMV A0x = new LMV("SAFE_BROWSING_PRIVACY_POLICY_URL", "SAFE_BROWSING_PRIVACY_POLICY_URL");
    public static final LMS A0D = new LMS("SERVICE_WORKER_BASIC_USAGE", "SERVICE_WORKER_BASIC_USAGE");
    public static final LMS A0F = new LMS("SERVICE_WORKER_CACHE_MODE", "SERVICE_WORKER_CACHE_MODE");
    public static final LMS A0G = new LMS("SERVICE_WORKER_CONTENT_ACCESS", "SERVICE_WORKER_CONTENT_ACCESS");
    public static final LMS A0H = new LMS("SERVICE_WORKER_FILE_ACCESS", "SERVICE_WORKER_FILE_ACCESS");
    public static final LMS A0E = new LMS("SERVICE_WORKER_BLOCK_NETWORK_LOADS", "SERVICE_WORKER_BLOCK_NETWORK_LOADS");
    public static final LMS A0I = new LMS("SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST", "SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST");
    public static final LMR A04 = new LMR("RECEIVE_WEB_RESOURCE_ERROR", "RECEIVE_WEB_RESOURCE_ERROR");
    public static final LMR A03 = new LMR("RECEIVE_HTTP_ERROR", "RECEIVE_HTTP_ERROR");
    public static final LMS A0J = new LMS("SHOULD_OVERRIDE_WITH_REDIRECTS", "SHOULD_OVERRIDE_WITH_REDIRECTS");
    public static final LMV A0w = new LMV("SAFE_BROWSING_HIT", "SAFE_BROWSING_HIT");
    public static final LMS A0K = new LMS("WEB_RESOURCE_REQUEST_IS_REDIRECT", "WEB_RESOURCE_REQUEST_IS_REDIRECT");
    public static final LMR A0B = new LMR("WEB_RESOURCE_ERROR_GET_DESCRIPTION", "WEB_RESOURCE_ERROR_GET_DESCRIPTION");
    public static final LMR A0A = new LMR("WEB_RESOURCE_ERROR_GET_CODE", "WEB_RESOURCE_ERROR_GET_CODE");
    public static final LMV A0y = new LMV("SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY", "SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY");
    public static final LMV A0z = new LMV("SAFE_BROWSING_RESPONSE_PROCEED", "SAFE_BROWSING_RESPONSE_PROCEED");
    public static final LMV A10 = new LMV("SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL", "SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL");
    public static final LMR A08 = new LMR("WEB_MESSAGE_PORT_POST_MESSAGE", "WEB_MESSAGE_PORT_POST_MESSAGE");
    public static final LMR A07 = new LMR("WEB_MESSAGE_PORT_CLOSE", "WEB_MESSAGE_PORT_CLOSE");
    public static final LMT A0n = new LMT("WEB_MESSAGE_ARRAY_BUFFER", "WEB_MESSAGE_ARRAY_BUFFER");
    public static final LMR A09 = new LMR("WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK", "WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK");
    public static final LMR A00 = new LMR("CREATE_WEB_MESSAGE_CHANNEL", "CREATE_WEB_MESSAGE_CHANNEL");
    public static final LMR A02 = new LMR("POST_WEB_MESSAGE", "POST_WEB_MESSAGE");
    public static final LMR A06 = new LMR("WEB_MESSAGE_CALLBACK_ON_MESSAGE", "WEB_MESSAGE_CALLBACK_ON_MESSAGE");
    public static final LMU A0q = new LMU("GET_WEB_VIEW_CLIENT", "GET_WEB_VIEW_CLIENT");
    public static final LMU A0p = new LMU("GET_WEB_CHROME_CLIENT", "GET_WEB_CHROME_CLIENT");
    public static final LMX A14 = new LMX("GET_WEB_VIEW_RENDERER", "GET_WEB_VIEW_RENDERER");
    public static final LMX A16 = new LMX("WEB_VIEW_RENDERER_TERMINATE", "WEB_VIEW_RENDERER_TERMINATE");
    public static final LMW A12 = new LMW("TRACING_CONTROLLER_BASIC_USAGE", "TRACING_CONTROLLER_BASIC_USAGE");

    static {
        C45048LMa c45048LMa = new C45048LMa();
        Set set = AbstractC47467Mic.A00;
        set.add(c45048LMa);
        A19 = c45048LMa;
        LMZ lmz = new LMZ();
        set.add(lmz);
        A18 = lmz;
        LMZ lmz2 = new LMZ();
        set.add(lmz2);
        A17 = lmz2;
        A15 = new LMX("WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE", "WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE");
        A1A = new LMY();
        A0d = new LMT("PROXY_OVERRIDE", "PROXY_OVERRIDE:3");
        A0W = new LMT("MULTI_PROCESS", "MULTI_PROCESS_QUERY");
        A13 = new LMX("FORCE_DARK", "FORCE_DARK");
        A0T = new LMT("FORCE_DARK_STRATEGY", "FORCE_DARK_BEHAVIOR");
        A0o = new LMT("WEB_MESSAGE_LISTENER", "WEB_MESSAGE_LISTENER");
        A0R = new LMT("DOCUMENT_START_SCRIPT", "DOCUMENT_START_SCRIPT:1");
        A0e = new LMT("PROXY_OVERRIDE_REVERSE_BYPASS", "PROXY_OVERRIDE_REVERSE_BYPASS");
        A0V = new LMT("GET_VARIATIONS_HEADER", "GET_VARIATIONS_HEADER");
        A0S = new LMT("ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY", "ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY");
        A0U = new LMT("GET_COOKIE_INFO", "GET_COOKIE_INFO");
        A0f = new LMT("REQUESTED_WITH_HEADER_ALLOW_LIST", "REQUESTED_WITH_HEADER_ALLOW_LIST");
        A0j = new LMT("USER_AGENT_METADATA", "USER_AGENT_METADATA");
        A0X = new LMP();
        A0M = new LMT("ATTRIBUTION_REGISTRATION_BEHAVIOR", "ATTRIBUTION_BEHAVIOR");
        A0l = new LMT("WEBVIEW_MEDIA_INTEGRITY_API_STATUS", "WEBVIEW_INTEGRITY_API_STATUS");
        A0Y = new LMT("MUTE_AUDIO", "MUTE_AUDIO");
        A0m = new LMT("WEB_AUTHENTICATION", "WEB_AUTHENTICATION");
        A0h = new LMT("SPECULATIVE_LOADING_STATUS", "SPECULATIVE_LOADING");
        A0N = new LMT("BACK_FORWARD_CACHE", "BACK_FORWARD_CACHE");
        A0Q = new LMT("DELETE_BROWSING_DATA", "WEB_STORAGE_DELETE_BROWSING_DATA");
        A0c = new LMQ();
        A0L = new LMT("IMPLEMENTATION_ONLY_FEATURE", "ASYNC_WEBVIEW_STARTUP");
        A0P = new LMT("DEFAULT_TRAFFICSTATS_TAGGING", "DEFAULT_TRAFFICSTATS_TAGGING");
        A0b = new LMT("PRERENDER_URL_V2", "PRERENDER_URL_V2");
        A0i = new LMT("SPECULATIVE_LOADING_CONFIG_V2", "SPECULATIVE_LOADING_CONFIG_V2");
        A0g = new LMT("SAVE_STATE", "SAVE_STATE");
        A0Z = new LMT("WEB_VIEW_NAVIGATION_CLIENT_BASIC_USAGE", "WEB_VIEW_NAVIGATION_CLIENT_BASIC_USAGE");
        A0O = new LMT("CACHE_PROVIDER", "PROVIDER_WEAKLY_REF_WEBVIEW");
        A0a = new LMT("PAYMENT_REQUEST", "PAYMENT_REQUEST");
        A0k = new LMT("WEBVIEW_BUILDER", "WEBVIEW_BUILDER");
    }

    public static boolean A00(String str) {
        Set<ORC> setUnmodifiableSet = Collections.unmodifiableSet(AbstractC48915NdH.A02);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        for (ORC orc : setUnmodifiableSet) {
            if (((AbstractC48915NdH) orc).A00.equals(str)) {
                hashSetA0x.add(orc);
            }
        }
        if (hashSetA0x.isEmpty()) {
            throw AbstractC10760Rg.A06("Unknown feature ", str);
        }
        Iterator it = hashSetA0x.iterator();
        while (it.hasNext()) {
            AbstractC48915NdH abstractC48915NdH = (AbstractC48915NdH) ((ORC) it.next());
            if (abstractC48915NdH.A00() || abstractC48915NdH.A01()) {
                return true;
            }
        }
        return false;
    }
}
