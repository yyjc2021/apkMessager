package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pj1 implements AnonymousClass088 {
    public static final /* synthetic */ Pj1[] A00;
    public static final Pj1 A01;
    public final String mValue;

    static {
        Pj1[] pj1Arr = new Pj1[128];
        System.arraycopy(new Pj1[]{A00("ACCESS_YOUR_INFORMATION", "access_your_information", 0), A00("ACTIONABLE_INSIGHTS", "actionable_insights", 1), A00("ADS", "ads", 2), A00("AR_GROUND_CONTROL", "ar_ground_control", 3), A00("AR_HUB", "ar_hub", 4), A00("AWARENESS_HUB", "awareness_hub", 5), A00("BE_ON_LOOK_OUT", "be_on_look_out", 6), A00("BFF", "bff", 7), A00("BLOOD_DONATIONS_LOCATION", "blood_donations_location", 8), A00("CAFEPRO", "cafe_pro", 9), A00("CARBON_FOOTPRINT", "carbon_footprint", 10), A00("CAREERS_LOCATIONS", "careers_locations", 11), A00("CAREERS_PROFILE", "careers_profile", 12), A00("CATALOG", "catalog", 13), A00("CENTRA", "centra", 14), A00("CITY_GUIDES", "city_guides", 15), A00("COMMERCE", "commerce", 16), A00("CORONAVIRUS_HUB", "coronavirus_hub", 17), A00("COVID_VACCINE_FINDER", "covid_vaccine_finder", 18), A00("CRISIS", "crisis", 19), A00("CROWDSOURCING", "crowdsourcing", 20), A00("CUBITOR", "cubitor", 21), A00("DATA_CENTER_PRODUCTS", "data_center_products", 22), A00("DATA_FOR_GOOD_PARTNER_PORTAL", "data_for_good_partner_portal", 23), A00("DEVELOPER_CIRCLES", "developer_circles", 24), A00("DISTANCE_PICKER", "distance_picker", 25), A00("EDGE_REPORTING", "edge_reporting", 26)}, 0, pj1Arr, 0, 27);
        System.arraycopy(new Pj1[]{A00("ENTERPRISE_NETWORK", "enterprise_network", 27), A00("EVENT_CREATION_LOCATION_PICKER", "event_creation_location_picker", 28), A00("EVENT_LOCATION_DIALOG", "event_location_dialog", 29), A00("EVENT_VENUE_MAP", "event_venue_map", 30), A00("EXTERNAL_LIVE_LOCATION_SHARING_DESKTOP", "external_live_location_sharing_desktop", 31), A00("EXTERNAL_LIVE_LOCATION_SHARING_MOBILE", "external_live_location_sharing_mobile", 32), A00("EXTERNAL_STATIC_LOCATION_SHARING_DESKTOP", "external_static_location_sharing_desktop", 33), A00("EXTERNAL_STATIC_LOCATION_SHARING_MOBILE", "external_static_location_sharing_mobile", 34), A00("FACEBOOK_DISCOVER", "facebook_discover", 35), A00("FACEBOOK_MAP_EXPLORER", "facebook_map_explorer", 36), A00("FACILITIES", "facilities", 37), A00("FB_JOURNALISM_PROJECT", "fb_journalism_project", 38), A00("FEED_INTEGRITY", "feed_integrity", 39), A00("FIND_WIFI", "find_wifi", 40), A00("FX_DEBUGGER", "fx_debugger", 41), A00("GEO_API", "geo_api", 42), A00("GEO_API_VISIT", "geo_api_visit", 43), A00("GEO_INSIGHTS", "geo_insights", 44), A00("GEO_NEWS", "geo_news", 45), A00("GEOCODER", "geocoder", 46), A00("GROUP_SOCIAL_REX", "group_social_rex", 47), A00("GROUPS_ROOT_SURFACE", "groups_root_surface", 48), A00("IG_DISCOVERY_MAP", "ig_discovery_map", 49), A00("INTERN_LOCATIONS", "intern_locations", 50), A00("KNOWLEDGE_GRAPH", "knowledge_graph", 51), A00("LEAD_GEN", "lead_gen", 52), A00("LIVE_LOCATION_SHARING_DEBUGGER", "live_location_sharing_debugger", 53)}, 0, pj1Arr, 27, 27);
        System.arraycopy(new Pj1[]{A00("LIVEMAPS_STUDIO", "livemaps_studio", 54), A00("LOCAL_ALERTS", "local_alerts", 55), A00("LOCAL_COMMUNITIES", "local_communities", 56), A00("LOCAL_SEARCH", "local_search", 57), A00("LOCAL_SURFACE", "local_surface", 58), A00("LOCATION_HISTORY", "location_history", 59), A00("LOCATION_SHARING", "location_sharing", 60), A00("LOCATION_UNDERSTANDING", "location_understanding", 61), A00("LOCATION_UPDATE_DASHBOARD", "location_update_dashboard", 62), A00("LOCATION_VIEWING", "location_viewing", 63), A00("MAP_SERVICES", "map_services", 64), A00("MAPILLARY", "mapillary", 65), A00("MAPS_META", "maps_meta", 66), A00("MAPS_PRODUCT_INFRA_QA", "maps_product_infra_qa", 67), A00("MARKETPLACE_PRODUCT_DETAIL_PAGE", "marketplace_product_detail_page", 68), A00("MARKETPLACE_REAL_ESTATE_HOME", "marketplace_real_estate_home", 69), A00("MARKETPLACE_REAL_ESTATE_LISTING_FULL", "marketplace_real_estate_listing_full", 70), A00("MARKETPLACE_REAL_ESTATE_LISTING_MODAL", "marketplace_real_estate_listing_modal", 71), A00("MEASUREMENT_MARKETING_ANALYTICS", "measurement_marketing_analytics", 72), A00("MESSENGER", "messenger", 73), A00("MESSENGER_LIVE_LOCATION_SHARING_DESKTOP", "messenger_live_location_sharing_desktop", 74), A00("MESSENGER_LIVE_LOCATION_SHARING_MOBILE", "messenger_live_location_sharing_mobile", 75), A00("MESSENGER_SHIPPING", "messenger_shipping", 76), A00("MESSENGER_STATIC_LOCATION_SHARING_DESKTOP", "messenger_static_location_sharing_desktop", 77), A00("MESSENGER_STATIC_LOCATION_SHARING_MOBILE", "messenger_static_location_sharing_mobile", 78), A00("MOVIE_THEATERS", "movie_theaters", 79), A00("NAVIGATION_QA", "navigation_qa", 80)}, 0, pj1Arr, 54, 27);
        System.arraycopy(new Pj1[]{A00("NEARBY_FRIENDS", "nearby_friends", 81), A00("NETWORK_UI", "network_ui", 82), A00("NEWSFEED_CHECKIN", "newsfeed_check_in", 83), A00("NORTH_STAR_QA", "north_star_qa", 84), A00("ONE_MAP", "one_map", 85), A00("OPP", "omni_planner_portal", 86), A00("PAGES", "pages", 87), A00("PAGES_ABOUT", "page_about_card_map_item", 88), A00("PAGES_MANAGER", "pages_manager", 89), A00("PARTNER_PORTAL", "partner_portal", 90), A00("PDR", "pdr", 91), A00("PLACE_LIST", "place_list", 92), A00("PLACES_DATA", "places_data", 93), A00("POPOVER_MAP", "popover_map", 94), A00("PRIVACY_CENTER", "privacy_center", 95), A00("PROVIDENCE", "providence", 96), A00("PURCHASE_EXPERIENCE", "purchase_experience", 97), A00("PVD", "pvd", 98), A00("REPORT_DIALOG", "report_dialog", 99), A00("RIDE", "ride", 100), A00("SALES_PROMO", "sales_promo", 101), A00("SEARCH_PRODUCT", "search_product", 102), A00("SEPIA", "sepia", 103), A00("SHUTTLE", "shuttle", EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1), A00("SIDE_BY_SIDE", "side_by_side_tool", 105), A00("SOCIAL_GOOD", "social_good", 106), A00("SOCIAL_REX", "social_rex", 107)}, 0, pj1Arr, 81, 27);
        Pj1 pj1A00 = A00("SRT_LIVE", "srt_live", MinidumpReader.MODULE_FULL_SIZE);
        Pj1 pj1A002 = A00("STORE_LOCATOR", "store_locator", 109);
        Pj1 pj1A003 = A00("STORE_VISITS", "store_visits", 110);
        Pj1 pj1A004 = A00("STORY_LOCATION", "story_location_bloks_sticker", 111);
        Pj1 pj1A005 = A00("SUPERCELL_DRONE", "supercell_drone", 112);
        Pj1 pj1A006 = A00("TINCAN", "tincan", 113);
        Pj1 pj1A007 = A00("UI_EXAMPLE", "ui_example", 114);
        Pj1 pj1A008 = A00("UNICORN_HUB", "unicorn_hub", 115);
        Pj1 pj1A009 = A00("UNIDASH", "unidash", 116);
        Pj1 pj1A0010 = A00(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, XplatRemoteAsset.UNKNOWN, 117);
        Pj1 pj1A0011 = A00("URSA", "ursa", 118);
        Pj1 pj1A0012 = A00("WATCH", "watch", 119);
        Pj1 pj1A0013 = A00("WEBMARK", "webmark", HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
        Pj1 pj1A0014 = A00("WHATS_APP", "whats_app", 121);
        Pj1 pj1A0015 = A00("WORK", "work", 122);
        Pj1 pj1A0016 = A00("WORKPLACE", "workplace", 123);
        Pj1 pj1A0017 = A00("XPP", "express_wifi_partner_portal", 124);
        Pj1 pj1A0018 = A00("XR_MAP_TOOLS", "xr_map_tools", AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS);
        Pj1 pj1A0019 = A00("ZIPPYDB_REGIONS", "zippydb_regions", 126);
        Pj1 pj1A0020 = A00("UNKNOWN_SURFACE", "unknown_surface", StringTreeSet.OFFSET_BASE_ENCODING);
        System.arraycopy(new Pj1[]{pj1A00, pj1A002, pj1A003, pj1A004, pj1A005, pj1A006, pj1A007, pj1A008, pj1A009, pj1A0010, pj1A0011, pj1A0012, pj1A0013, pj1A0014, pj1A0015, pj1A0016, pj1A0017, pj1A0018, pj1A0019, pj1A0020}, 0, pj1Arr, MinidumpReader.MODULE_FULL_SIZE, 20);
        A01 = pj1A0020;
        A00 = pj1Arr;
    }

    public Pj1(String str, int i, String str2) {
        this.mValue = str2;
    }

    public static Pj1 A00(String str, String str2, int i) {
        return new Pj1(str, i, str2);
    }

    public static Pj1 valueOf(String str) {
        return (Pj1) Enum.valueOf(Pj1.class, str);
    }

    public static Pj1[] values() {
        return (Pj1[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
