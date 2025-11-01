package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.tigon.tigonhuc.HucClient;
import java.util.List;
import kotlin.enums.EnumEntries;

/* loaded from: classes9.dex */
public final class MJh extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MJh[] A01;
    public static final MJh A02 = new MJh("ANNA_NATIVE_MODULE", "ANNA_NATIVE_MODULE", "viewpoints", C24750yX.A07(1), 0, false);
    public static final MJh A03 = A00("AR_CAMERA", "ar_engine", C24750yX.A07(1), 1);
    public static final MJh A04 = A00("FB_ACCOUNT_LOCATION_SETTING", "pdp_signals_location", C24750yX.A07(0), 2);
    public static final MJh A05 = A00("FB_ADS_TARGETING", "targeting_foundations", C24750yX.A07(1), 3);
    public static final MJh A06 = A00("FB_AI_BOTS", "fb_meta_ai_foundation", C24750yX.A07(1), 4);
    public static final MJh A07 = A00("FB_AI_DEMOS", "ai_demos", C24750yX.A07(1), 5);
    public static final MJh A08 = A00("FB_ANDROID_PLATFORM_LOCATION_MANAGER_INTERNAL", "pdp_signals_location", C24750yX.A07(1), 6);
    public static final MJh A09 = A00("FB_AUTH", "login_caa_android", C24750yX.A07(1), 7);
    public static final MJh A0A = A00("FB_BUGREPORTER", "facebook_app_bugreporter", C24750yX.A07(1), 8);
    public static final MJh A0B = A00("FB_BUSINESS", "business_sharing", C24750yX.A07(1), 9);
    public static final MJh A0C = A00("FB_CHECKIN_SEARCH", "fb_creation_sharing_experience", C24750yX.A07(1), 10);
    public static final MJh A0D = A00("FB_COMPOSER_ACTIVITY_SHARING", "ios_friend_sharing", C24750yX.A07(1), 11);
    public static final MJh A0E = A00("FB_COMPOSER_CHECKIN", "location_components", C24750yX.A07(0), 12);
    public static final MJh A0F = A00("FB_COMPOSER_TAG_ACTIVITY", "ios_friend_sharing", C24750yX.A07(1), 13);
    public static final MJh A0G = A00("FB_COMPOSER_TAG_EVENT", "events_mobile", C24750yX.A07(1), 14);
    public static final MJh A0H = A00("FB_DEVICE_LOCATION_SETTING", "pdp_signals_location", C24750yX.A07(0), 15);
    public static final MJh A0I = A00("FB_DEVICE_PERMISSION", "consent_product", C24750yX.A07(0), 16);
    public static final MJh A0J = A00("FB_DISTANCE_PICKER", "pdp_signals_location", C24750yX.A07(1), 17);
    public static final MJh A0K = A00("FB_DPK", "consent_product", C24750yX.A07(0), 18);
    public static final MJh A0L = A00("FB_EVENTS", "events_mobile", AbstractC44814L6t.A0t(0, 1), 19);
    public static final MJh A0M = A00("FB_FDS_LOCATION_PICKER", "fds_engineering_android", C24750yX.A07(1), 20);
    public static final MJh A0N = A00("FB_FEED", "fds_engineering_android", C24750yX.A07(0), 21);
    public static final MJh A0O = A00("FB_FEED_ADS_DELIVERY", "fam_delivery_economics", C24750yX.A07(1), 22);
    public static final MJh A0P = A00("FB_FINGERPRINT", "pdp_signals_location", C24750yX.A07(1), 23);
    public static final MJh A0Q = A00("FB_FOREGROUND_LOCATION_UPLOAD", "pdp_signals_location", C24750yX.A07(1), 24);
    public static final MJh A0R = A00("FB_GEMSTONE", "dating_react_native_sop", C24750yX.A07(1), 25);
    public static final MJh A0S = A00("FB_GPS_ACCESS_LOW_NO_TRAFFIC_LEGACY_CALLER", "pdp_signals_location", C24750yX.A07(1), 26);
    public static final MJh A0T = A00("FB_INSPIRATION", "inspirational_sharing_and_growth_privacy_and_controls", C24750yX.A07(1), 27);
    public static final MJh A0U = A00("FB_INTERNAL_SETTING", "pdp_signals_location", C24750yX.A07(0), 28);
    public static final MJh A0V = A00("FB_INTERNAL_SETTING_DPK_DEMO", "pdp_signals_location", C24750yX.A07(0), 29);
    public static final MJh A0W = A00("FB_LITE_LOCATION_ACCESS", "pdp_signals_location", C24750yX.A07(1), 30);
    public static final MJh A0X = A00("FB_LOCAL_ENDPOINT", "search_product", C24750yX.A07(1), 31);
    public static final MJh A0Y = A00("FB_LOCATION_COMPONENT", "location_components", C24750yX.A07(0), 32);
    public static final MJh A0Z = A00("FB_LOCATION_FRAME_PICKER", "messenger_stories_android", C24750yX.A07(0), 33);
    public static final MJh A0a = A00("FB_LOCATION_KIT_DEBUG", "pdp_signals_location", C24750yX.A07(0), 34);
    public static final MJh A0b = A00("FB_LOCATION_KIT_TEST", "lh_products", C24750yX.A07(0), 35);
    public static final MJh A0c = A00("FB_LOCATION_OPTIN_MANAGER", "lh_products", C24750yX.A07(0), 36);
    public static final MJh A0d = A00("FB_LOCATION_PICKER", "pdp_signals_location", C24750yX.A07(1), 37);
    public static final MJh A0e = A00("FB_LOCATION_REACT_NATIVE", "react_native", C24750yX.A07(1), 38);
    public static final MJh A0f = A00("FB_LOCATION_SETTING", "pdp_signals_location", C24750yX.A07(0), 39);
    public static final MJh A0g = A00("FB_LOCATION_SETTING_OPT_IN_BASE", "pdp_signals_location", C24750yX.A07(0), 40);
    public static final MJh A0h = A00("FB_LOCATION_SETTING_REVIEW", "pdp_signals_location", C24750yX.A07(0), 41);
    public static final MJh A0i = A00("FB_MAPBOX", "maps_client", C24750yX.A07(1), 42);
    public static final MJh A0j = A00("FB_MAPS", "maps_client", AbstractC44814L6t.A0t(0, 1), 43);
    public static final MJh A0k = A00("FB_MARKETPLACE_TAB", "mp_feed_systems", C24750yX.A07(0), 44);
    public static final MJh A0l = A00("FB_MESSENGER_LIVE_LOCATION", "msgr_sharing_android", C24750yX.A07(1), 45);
    public static final MJh A0m = A00("FB_MN", "messenger_classic_code_ownership", AbstractC44814L6t.A0t(0, 1), 46);
    public static final MJh A0n = A00("FB_MR_LOCATION", "maps_infra", C24750yX.A07(0), 47);
    public static final MJh A0o = A00("FB_MSGR_LIVE_LOCATION_FOREGROUND_LOCATION_MANAGER", "msgr_sharing_android", C24750yX.A07(1), 48);
    public static final MJh A0p = A00("FB_NEARBY_PLACES", "msgr_sharing_android", C24750yX.A07(1), 49);
    public static final MJh A0q = A00("FB_NETWORK_INSIGHT", "mobile_networking_services", C24750yX.A07(1), 50);
    public static final MJh A0r = A00("FB_NT", "lh_products", C24750yX.A07(0), 51);
    public static final MJh A0s = A00("FB_PAGE_ADMIN_VERIFICATION", "paidex_engagement", C24750yX.A07(0), 52);
    public static final MJh A0t = A00("FB_PAGE_RN", "paidex_engagement", C24750yX.A07(0), 53);
    public static final MJh A0u = A00("FB_PAY", "meta_pay_wallet", C24750yX.A07(0), 54);
    public static final MJh A0v = A00("FB_PHOTO", "ios_news_feed_ui", C24750yX.A07(0), 55);
    public static final MJh A0w = A00("FB_PHOTO_LOCATION_TAGGING", "fb_creation_sharing_experience", C24750yX.A07(0), 56);
    public static final MJh A0x = A00("FB_PLACES_CHECKIN", "fb_creation_sharing_experience", C24750yX.A07(1), 57);
    public static final MJh A0y = A00("FB_PROFILE_GEMSTONE", "dating_react_native_sop", C24750yX.A07(0), 58);
    public static final MJh A0z = A00("FB_REACT_KIT", "react_native", C24750yX.A07(0), 59);
    public static final MJh A10 = A00("FB_RECOGNIZER", "camera_platform_xr", C24750yX.A07(0), 60);
    public static final MJh A11 = A00("FB_SEARCH", "search_product", C24750yX.A07(1), 61);
    public static final MJh A12 = A00("FB_SEARCH_FILTER", "search_product", C24750yX.A07(0), 62);
    public static final MJh A13 = A00("FB_SETTINGS_XPLAT", "pdp_signals_location", C24750yX.A07(0), 63);
    public static final MJh A14 = A00("FB_SHARE_EXTENSION", "creation_growth", C24750yX.A07(0), 64);
    public static final MJh A15 = A00("FB_SOCIAL", "local_cpg", C24750yX.A07(0), 65);
    public static final MJh A16 = A00("FB_SPARK", "camera_platform_xr", C24750yX.A07(0), 66);
    public static final MJh A17 = A00("FB_STICKER_EVENT_PICKER", "inspiration_sharing_inventory", C24750yX.A07(1), 67);
    public static final MJh A18 = A00("FB_STORY", "location_components", C24750yX.A07(0), 68);
    public static final MJh A19 = A00("FB_TEST", "privacy_experiences_settings", C24750yX.A07(0), 69);
    public static final MJh A1A = A00("FB_THREAD_INTENT", "genai_msgr_android", C24750yX.A07(1), 70);
    public static final MJh A1B = A00("FB_VIDEO_LOGGING", "android_playback_triage", C24750yX.A07(1), 71);
    public static final MJh A1C = A00("FB_WEATHER", "kg", C24750yX.A07(1), 72);
    public static final MJh A1D = A00("IG_BOOST", "ig_boost_client", C24750yX.A07(1), 73);
    public static final MJh A1E = A00("IG_BOOST_AUDIENCE", "ig_boost_client", AbstractC44814L6t.A0t(0, 1), 74);
    public static final MJh A1F = A00("IG_BUSINESS", "ig_boost_client", AbstractC44814L6t.A0t(0, 1), 75);
    public static final MJh A1G = A00("IG_CREATION", "ig_stories_android", AbstractC44814L6t.A0t(0, 1), 76);
    public static final MJh A1H = A00("IG_DIRECT_LIVE_LOCATION", "igd_groups_messaging_android", C24750yX.A07(1), 77);
    public static final MJh A1I = A00("IG_DIRECT_LIVE_LOCATION_MAP", "igd_groups_messaging_android", C24750yX.A07(1), 78);
    public static final MJh A1J = A00("IG_DIRECT_LOCATION_MANAGER", "pdp_signals_location", C24750yX.A07(1), 79);
    public static final MJh A1K = A00("IG_DIRECT_META_AI", "ig_meta_ai_ios", C24750yX.A07(1), 80);
    public static final MJh A1L = A00("IG_DIRECT_NOTES", "ig_direct_notes_ios", C24750yX.A07(1), 81);
    public static final MJh A1M = A00("IG_DISCOVERY", "ig_home_japan", C24750yX.A07(0), 82);
    public static final MJh A1N = A00("IG_DISCOVERY_MAP", "ig_home_japan_ios", AbstractC44814L6t.A0t(0, 1), 83);
    public static final MJh A1O = A00("IG_DPK", "consent_product", C24750yX.A07(0), 84);
    public static final MJh A1P = A00("IG_EXPLORE", "ig_reels_product_ios", C24750yX.A07(1), 85);
    public static final MJh A1Q = A00("IG_FOREGROUND_LOCATION_UPLOAD", "pdp_signals_location", C24750yX.A07(1), 86);
    public static final MJh A1R = A00("IG_FRIEND_MAP", "ig_nsx_android", AbstractC44814L6t.A0t(0, 1), 87);
    public static final MJh A1S = A00("IG_GALLERY_PICKER", "ig_stories_android", AbstractC44814L6t.A0t(0, 1), 88);
    public static final MJh A1T = A00("IG_GUIDE_MEDIA", "ig_labs_apollo", C24750yX.A07(0), 89);
    public static final MJh A1U = A00("IG_LIVE", "instagram_live", C24750yX.A07(1), 90);
    public static final MJh A1V = A00("IG_LOCATION_MANAGER_INTERNAL", "pdp_signals_location", C24750yX.A07(1), 91);
    public static final MJh A1W = A00("IG_LOCATION_PICKER", "ig_stories_product_ios", C24750yX.A07(0), 92);
    public static final MJh A1X = A00("IG_LOCATION_PLACE_SIGNATURE", "ig_maps_and_locations", C24750yX.A07(1), 93);
    public static final MJh A1Y = A00("IG_LOCATION_SUGGESTION", "ig_feed_product_ios", AbstractC44814L6t.A0t(0, 1), 94);
    public static final MJh A1Z = A00("IG_LOCATION_TAG", "ig_home_japan_android", C24750yX.A07(0), 95);
    public static final MJh A1a = A00("IG_MAIN_FEED", "ig_feed_product_android", AbstractC44814L6t.A0t(0, 1), 96);
    public static final MJh A1b = A00("IG_MAPS", "ig_maps_and_locations", AbstractC44814L6t.A0t(0, 1), 97);
    public static final MJh A1c = A00("IG_MAP_INTERNAL", "map_services", C24750yX.A07(0), 98);
    public static final MJh A1d = A00("IG_MEDIA_MAP", "ig_home_japan", AbstractC44814L6t.A0t(0, 1), 99);
    public static final MJh A1e = A00("IG_MEDIA_METADATA", "ig_ios_mobile_core", C24750yX.A07(1), 100);
    public static final MJh A1f = A00("IG_NEARBY_LOCATION_NETWORKER", "ig_stories_platform_ios", C24750yX.A07(1), 101);
    public static final MJh A1g = A00("IG_NEARBY_VENUE", "ig_stories_android", C24750yX.A07(1), 102);
    public static final MJh A1h = A00("IG_NETWORK_INSIGHT", "partner_analytics_data_foundation", C24750yX.A07(1), 103);
    public static final MJh A1i = A00("IG_PAY", "mft_checkout_products_client", C24750yX.A07(1), EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
    public static final MJh A1j = A00("IG_PROMOTE_AUDIENCE", "ig_boost_client", C24750yX.A07(0), 105);
    public static final MJh A1k = A00("IG_QUICK_PROMOTION", "quick_promotion", C24750yX.A07(1), 106);
    public static final MJh A1l = A00("IG_REELS_ARCHIVE", "ig_stories_android", C24750yX.A07(1), 107);
    public static final MJh A1m = A00("IG_SEARCH", "igx_search_client", AbstractC44814L6t.A0t(0, 1), MinidumpReader.MODULE_FULL_SIZE);
    public static final MJh A1n = A00("IG_STICKER", "ig_stories_product_ios", AbstractC44814L6t.A0t(0, 1), 109);
    public static final MJh A1o = A00("IG_STORY_ARCHIVE", "ig_stories_product_ios", C24750yX.A07(0), 110);
    public static final MJh A1p = A00("IG_STORY_IOS", "ig_stories_product_ios", C24750yX.A07(0), 111);
    public static final MJh A1q = A00("IG_THREAD_LOCATION_TAG_PICKER", "ig_home_japan_android", C24750yX.A07(1), 112);
    public static final MJh A1r = A00("IG_TV", "igtv", C24750yX.A07(0), 113);
    public static final MJh A1s = A00("IG_VENUE_DISTANCE", "ig_maps_and_locations", C24750yX.A07(1), 114);
    public static final MJh A1t = A00("INDOOR_SCANNER", "pdp_signals_location", C24750yX.A07(1), 115);
    public static final MJh A1u = A00("META_GENAI", "meta_ai_experiences", C24750yX.A07(1), 116);
    public static final MJh A1v = A00("NUX_LOCATION_SERVICES", "ig_ios_growth", AbstractC44814L6t.A0t(0, 1), 117);
    public static final MJh A1w = A00("SOCAL", "events", C24750yX.A07(1), 118);
    public static final MJh A1x = new MJh("TEST_CALLER_TASNIM", "test_caller_tasnim", "uig_service", C24750yX.A07(0), 119, true);
    public final String callerName;
    public final List capability;
    public final boolean holdout;
    public final String oncall;

    static {
        MJh mJhA00 = A00("THREADS_LOCATION_PICKER", "p92_ios", C24750yX.A07(1), HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
        MJh[] mJhArr = new MJh[121];
        System.arraycopy(new MJh[]{A02, A03, A04, A05, A06, A07, A08, A09, A0A, A0B, A0C, A0D, A0E, A0F, A0G, A0H, A0I, A0J, A0K, A0L, A0M, A0N, A0O, A0P, A0Q, A0R, A0S}, 0, mJhArr, 0, 27);
        System.arraycopy(new MJh[]{A0T, A0U, A0V, A0W, A0X, A0Y, A0Z, A0a, A0b, A0c, A0d, A0e, A0f, A0g, A0h, A0i, A0j, A0k, A0l, A0m, A0n, A0o, A0p, A0q, A0r, A0s, A0t}, 0, mJhArr, 27, 27);
        System.arraycopy(new MJh[]{A0u, A0v, A0w, A0x, A0y, A0z, A10, A11, A12, A13, A14, A15, A16, A17, A18, A19, A1A, A1B, A1C, A1D, A1E, A1F, A1G, A1H, A1I, A1J, A1K}, 0, mJhArr, 54, 27);
        System.arraycopy(new MJh[]{A1L, A1M, A1N, A1O, A1P, A1Q, A1R, A1S, A1T, A1U, A1V, A1W, A1X, A1Y, A1Z, A1a, A1b, A1c, A1d, A1e, A1f, A1g, A1h, A1i, A1j, A1k, A1l}, 0, mJhArr, 81, 27);
        System.arraycopy(new MJh[]{A1m, A1n, A1o, A1p, A1q, A1r, A1s, A1t, A1u, A1v, A1w, A1x, mJhA00}, 0, mJhArr, MinidumpReader.MODULE_FULL_SIZE, 13);
        A01 = mJhArr;
        A00 = AbstractC269016z.A00(mJhArr);
    }

    public MJh(String str, String str2, String str3, List list, int i, boolean z) {
        super(str, i);
        this.callerName = str2;
        this.oncall = str3;
        this.capability = list;
        this.holdout = z;
    }

    public static MJh A00(String str, String str2, List list, int i) {
        return new MJh(str, str, str2, list, i, false);
    }

    public static MJh valueOf(String str) {
        return (MJh) Enum.valueOf(MJh.class, str);
    }

    public static MJh[] values() {
        return (MJh[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("GPSClientCallers(callerName='");
        sbA0k.append(this.callerName);
        sbA0k.append("', oncall='");
        sbA0k.append(this.oncall);
        sbA0k.append("', capability=");
        sbA0k.append(this.capability);
        sbA0k.append(", holdout=");
        return AbstractC36440HSv.A0i(sbA0k, this.holdout);
    }
}
