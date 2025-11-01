package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.orca.R;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.Locale;

/* renamed from: X.Orh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class HandlerC51361Orh extends Handler {
    public final InterfaceC55810Rq4 A00;
    public final InterfaceC55810Rq4 A01;
    public final FbUserSession A02;
    public final /* synthetic */ C46893MVa A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC51361Orh(Looper looper, FbUserSession fbUserSession, C46893MVa c46893MVa) {
        super(looper);
        C24750yX.A0G(fbUserSession, 2);
        this.A03 = c46893MVa;
        this.A02 = fbUserSession;
        this.A00 = new C49804Nzh(c46893MVa);
        this.A01 = new C54503R8l();
    }

    public static String A00() {
        String str = "native_web_view";
        EnumC52246Phw enumC52246Phw = EnumC52246Phw.A01;
        if (EnumHelper.A00("native_web_view", enumC52246Phw) == enumC52246Phw) {
            String lowerCase = "native_web_view".toLowerCase(Locale.US);
            char c = '\uffff';
            switch (lowerCase.hashCode()) {
                case -2079245663:
                    if (lowerCase.equals("mobile_nonself_og_section")) {
                        c = 0;
                        break;
                    }
                    break;
                case -2072548584:
                    if (lowerCase.equals("mobile_story")) {
                        c = 1;
                        break;
                    }
                    break;
                case -2059555148:
                    if (lowerCase.equals("native_saved_dashboard")) {
                        c = 2;
                        break;
                    }
                    break;
                case -2031678015:
                    if (lowerCase.equals("mobile_nonself_collection")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1993363886:
                    if (lowerCase.equals("save_dashboard")) {
                        c = 4;
                        break;
                    }
                    break;
                case -1951947780:
                    if (lowerCase.equals("native_marketplace_browse_tab")) {
                        c = 5;
                        break;
                    }
                    break;
                case -1945394605:
                    if (lowerCase.equals("saved_heavy_reminder_notif")) {
                        c = 6;
                        break;
                    }
                    break;
                case -1906124042:
                    if (lowerCase.equals("save_list_collaborators_view")) {
                        c = 7;
                        break;
                    }
                    break;
                case -1778283818:
                    if (lowerCase.equals("job_opening")) {
                        c = '\b';
                        break;
                    }
                    break;
                case -1743058289:
                    if (lowerCase.equals("native_social_video_player")) {
                        c = '\t';
                        break;
                    }
                    break;
                case -1634497907:
                    if (lowerCase.equals("dashboard_all_saves")) {
                        c = '\n';
                        break;
                    }
                    break;
                case -1617411120:
                    if (lowerCase.equals("saved_list_toast_nux")) {
                        c = 11;
                        break;
                    }
                    break;
                case -1613336876:
                    if (lowerCase.equals("save_dashboard_recommendations_feed_view")) {
                        c = '\f';
                        break;
                    }
                    break;
                case -1609836314:
                    if (lowerCase.equals("native_feed_chaining_box")) {
                        c = '\r';
                        break;
                    }
                    break;
                case -1577761726:
                    if (lowerCase.equals("friend_about_page")) {
                        c = 14;
                        break;
                    }
                    break;
                case -1562871694:
                    if (lowerCase.equals("native_event")) {
                        c = 15;
                        break;
                    }
                    break;
                case -1549992243:
                    if (lowerCase.equals("native_story")) {
                        c = 16;
                        break;
                    }
                    break;
                case -1529311937:
                    if (lowerCase.equals("video_channel")) {
                        c = 17;
                        break;
                    }
                    break;
                case -1480190251:
                    if (lowerCase.equals("qp_story")) {
                        c = 18;
                        break;
                    }
                    break;
                case -1469324822:
                    if (lowerCase.equals("apple_tv_player_view_controls")) {
                        c = 19;
                        break;
                    }
                    break;
                case -1458073531:
                    if (lowerCase.equals(AbstractC44809L6o.A00(552))) {
                        c = 20;
                        break;
                    }
                    break;
                case -1384530439:
                    if (lowerCase.equals("story_fundraiser_page")) {
                        c = 21;
                        break;
                    }
                    break;
                case -1377472301:
                    if (lowerCase.equals("instant_game_arcade_menu_bar")) {
                        c = 22;
                        break;
                    }
                    break;
                case -1310090308:
                    if (lowerCase.equals("product_details_page")) {
                        c = 23;
                        break;
                    }
                    break;
                case -1299292813:
                    if (lowerCase.equals("native_story_timeline")) {
                        c = 24;
                        break;
                    }
                    break;
                case -1271818872:
                    if (lowerCase.equals("mobile_story_timeline")) {
                        c = 25;
                        break;
                    }
                    break;
                case -1263235618:
                    if (lowerCase.equals("page_review_tab")) {
                        c = 26;
                        break;
                    }
                    break;
                case -1248058621:
                    if (lowerCase.equals("mbasic_profile_page")) {
                        c = 27;
                        break;
                    }
                    break;
                case -1212850081:
                    if (lowerCase.equals("note_compose_view")) {
                        c = 28;
                        break;
                    }
                    break;
                case -1207862977:
                    if (lowerCase.equals("mobile_saved_dashboard")) {
                        c = 29;
                        break;
                    }
                    break;
                case -1193638956:
                    if (lowerCase.equals("save_dashboard_recommendations_list_view")) {
                        c = 30;
                        break;
                    }
                    break;
                case -1121157087:
                    if (lowerCase.equals("story_permalink")) {
                        c = 31;
                        break;
                    }
                    break;
                case -1120366462:
                    if (lowerCase.equals("native_marketplace_rentals_category_feed_megaphone_nux")) {
                        c = ' ';
                        break;
                    }
                    break;
                case -1116098217:
                    if (lowerCase.equals("samsung_player_view_controls")) {
                        c = '!';
                        break;
                    }
                    break;
                case -1048928944:
                    if (lowerCase.equals("netego")) {
                        c = '\"';
                        break;
                    }
                    break;
                case -1047860588:
                    if (lowerCase.equals("dashboard")) {
                        c = '#';
                        break;
                    }
                    break;
                case -1003284487:
                    if (lowerCase.equals("native_story_permalink")) {
                        c = '$';
                        break;
                    }
                    break;
                case -997533735:
                    if (lowerCase.equals("local_surface")) {
                        c = '%';
                        break;
                    }
                    break;
                case -983366538:
                    if (lowerCase.equals("mobile_page_profile")) {
                        c = '&';
                        break;
                    }
                    break;
                case -961981832:
                    if (lowerCase.equals("native_netego")) {
                        c = '\'';
                        break;
                    }
                    break;
                case -960943465:
                    if (lowerCase.equals("native_saved_notification_items_unit")) {
                        c = '(';
                        break;
                    }
                    break;
                case -947791335:
                    if (lowerCase.equals(C18M.A00(100))) {
                        c = ')';
                        break;
                    }
                    break;
                case -928349488:
                    if (lowerCase.equals("story_event")) {
                        c = '*';
                        break;
                    }
                    break;
                case -926611787:
                    if (lowerCase.equals("story_group")) {
                        c = '+';
                        break;
                    }
                    break;
                case -919958188:
                    if (lowerCase.equals("spotlight")) {
                        c = ',';
                        break;
                    }
                    break;
                case -906336856:
                    if (lowerCase.equals("search")) {
                        c = '-';
                        break;
                    }
                    break;
                case -897320210:
                    if (lowerCase.equals("events_dashboard")) {
                        c = '.';
                        break;
                    }
                    break;
                case -873476022:
                    if (lowerCase.equals("vertex_page")) {
                        c = '/';
                        break;
                    }
                    break;
                case -819389744:
                    if (lowerCase.equals("native_search")) {
                        c = '0';
                        break;
                    }
                    break;
                case -747557731:
                    if (lowerCase.equals("place_visit_updater")) {
                        c = '1';
                        break;
                    }
                    break;
                case -731692386:
                    if (lowerCase.equals("dummy_story")) {
                        c = '2';
                        break;
                    }
                    break;
                case -706485848:
                    if (lowerCase.equals("share_dialog")) {
                        c = '3';
                        break;
                    }
                    break;
                case -673510620:
                    if (lowerCase.equals("events_unknown")) {
                        c = '4';
                        break;
                    }
                    break;
                case -615773759:
                    if (lowerCase.equals("led_story")) {
                        c = '5';
                        break;
                    }
                    break;
                case -611012567:
                    if (lowerCase.equals("save_collection_recommendations_view")) {
                        c = '6';
                        break;
                    }
                    break;
                case -584957196:
                    if (lowerCase.equals("native_saved_dashboard_video_channel")) {
                        c = '7';
                        break;
                    }
                    break;
                case -553026365:
                    if (lowerCase.equals("native_article_note")) {
                        c = '8';
                        break;
                    }
                    break;
                case -544921267:
                    if (lowerCase.equals("saved_products_notif")) {
                        c = '9';
                        break;
                    }
                    break;
                case -541224715:
                    if (lowerCase.equals("notification_hub_story_header")) {
                        c = ':';
                        break;
                    }
                    break;
                case -498953852:
                    if (lowerCase.equals("native_messenger_web_view")) {
                        c = ';';
                        break;
                    }
                    break;
                case -472287635:
                    if (lowerCase.equals("unit_test")) {
                        c = '<';
                        break;
                    }
                    break;
                case -411857229:
                    if (lowerCase.equals("mobile_story_event")) {
                        c = '=';
                        break;
                    }
                    break;
                case -410119528:
                    if (lowerCase.equals("mobile_story_group")) {
                        c = '>';
                        break;
                    }
                    break;
                case -365150407:
                    if (lowerCase.equals("mobile_product_details_page")) {
                        c = '?';
                        break;
                    }
                    break;
                case -337792930:
                    if (lowerCase.equals("native_bookmark")) {
                        c = '@';
                        break;
                    }
                    break;
                case -298813330:
                    if (lowerCase.equals("single_save_recommendations_grid_view")) {
                        c = 'A';
                        break;
                    }
                    break;
                case -250966030:
                    if (lowerCase.equals("native_marketplace_saved_feed")) {
                        c = 'B';
                        break;
                    }
                    break;
                case -240728408:
                    if (lowerCase.equals("native_story_event")) {
                        c = 'C';
                        break;
                    }
                    break;
                case -238990707:
                    if (lowerCase.equals("native_story_group")) {
                        c = 'D';
                        break;
                    }
                    break;
                case -229876170:
                    if (lowerCase.equals("save_collection_recommendations_embedded_view")) {
                        c = 'E';
                        break;
                    }
                    break;
                case -215200127:
                    if (lowerCase.equals("mobile_dummy_story")) {
                        c = 'F';
                        break;
                    }
                    break;
                case -205462101:
                    if (lowerCase.equals("save_no_fallback_recommendations_view")) {
                        c = 'G';
                        break;
                    }
                    break;
                case -151592316:
                    if (lowerCase.equals("mobile_story_permalink")) {
                        c = 'H';
                        break;
                    }
                    break;
                case -128806471:
                    if (lowerCase.equals("native_marketplace_search_feed")) {
                        c = 'I';
                        break;
                    }
                    break;
                case -118692032:
                    if (lowerCase.equals("mbasic_dummy_story")) {
                        c = 'J';
                        break;
                    }
                    break;
                case -112872187:
                    if (lowerCase.equals("save_content_discovery_results_view")) {
                        c = 'K';
                        break;
                    }
                    break;
                case -87441064:
                    if (lowerCase.equals("saved_reminder_modal")) {
                        c = 'L';
                        break;
                    }
                    break;
                case -44071306:
                    if (lowerCase.equals("native_dummy_story")) {
                        c = 'M';
                        break;
                    }
                    break;
                case 111309:
                    if (lowerCase.equals("psp")) {
                        c = 'N';
                        break;
                    }
                    break;
                case 8651398:
                    if (lowerCase.equals("embedded_video")) {
                        c = 'O';
                        break;
                    }
                    break;
                case 18640781:
                    if (lowerCase.equals("mobile_netego")) {
                        c = 'P';
                        break;
                    }
                    break;
                case 26659617:
                    if (lowerCase.equals("native_page_profile")) {
                        c = 'Q';
                        break;
                    }
                    break;
                case 27588387:
                    if (lowerCase.equals("native_marketplace_category_feed")) {
                        c = 'R';
                        break;
                    }
                    break;
                case 28657178:
                    if (lowerCase.equals("native_friend_about_page")) {
                        c = 'S';
                        break;
                    }
                    break;
                case 51615742:
                    if (lowerCase.equals("saved_list_toast")) {
                        c = 'T';
                        break;
                    }
                    break;
                case 52351382:
                    if (lowerCase.equals("native_notifications_tab")) {
                        c = 'U';
                        break;
                    }
                    break;
                case 109770997:
                    if (lowerCase.equals("story")) {
                        c = 'V';
                        break;
                    }
                    break;
                case 113108474:
                    if (lowerCase.equals("save_count_dialog")) {
                        c = 'W';
                        break;
                    }
                    break;
                case 130719923:
                    if (lowerCase.equals(ECE.A00(621))) {
                        c = 'X';
                        break;
                    }
                    break;
                case 138043553:
                    if (lowerCase.equals("native_video_home_tab")) {
                        c = 'Y';
                        break;
                    }
                    break;
                case 156370921:
                    if (lowerCase.equals("owned_page")) {
                        c = 'Z';
                        break;
                    }
                    break;
                case 161232869:
                    if (lowerCase.equals("mobile_search")) {
                        c = '[';
                        break;
                    }
                    break;
                case 170444628:
                    if (lowerCase.equals("save_list_collaborators_add_view")) {
                        c = '\\';
                        break;
                    }
                    break;
                case 189743157:
                    if (lowerCase.equals("single_save_recommendations_view")) {
                        c = ']';
                        break;
                    }
                    break;
                case 385501777:
                    if (lowerCase.equals("led_feed_unit")) {
                        c = '^';
                        break;
                    }
                    break;
                case 467501216:
                    if (lowerCase.equals("reminder_modal")) {
                        c = '_';
                        break;
                    }
                    break;
                case 533423616:
                    if (lowerCase.equals("saved_item_followup")) {
                        c = '`';
                        break;
                    }
                    break;
                case 566144707:
                    if (lowerCase.equals("after_party")) {
                        c = 'a';
                        break;
                    }
                    break;
                case 586186606:
                    if (lowerCase.equals("galahad_minimall")) {
                        c = 'b';
                        break;
                    }
                    break;
                case 596508182:
                    if (lowerCase.equals("saved_list_landing_view")) {
                        c = 'c';
                        break;
                    }
                    break;
                case 636444177:
                    if (lowerCase.equals("saved_lists_see_all_view")) {
                        c = 'd';
                        break;
                    }
                    break;
                case 646304737:
                    if (lowerCase.equals("page_see_all_reviews")) {
                        c = 'e';
                        break;
                    }
                    break;
                case 665295498:
                    if (lowerCase.equals("mobile_nonself_about")) {
                        c = 'f';
                        break;
                    }
                    break;
                case 688554815:
                    if (lowerCase.equals("save_search_dashboard")) {
                        c = 'g';
                        break;
                    }
                    break;
                case 691939086:
                    if (lowerCase.equals("snowlift")) {
                        c = 'h';
                        break;
                    }
                    break;
                case 701316887:
                    if (lowerCase.equals("mbasic_story")) {
                        c = 'i';
                        break;
                    }
                    break;
                case 730093092:
                    if (lowerCase.equals("saved_light_reminder_notif")) {
                        c = 'j';
                        break;
                    }
                    break;
                case 739475635:
                    if (lowerCase.equals("save_content_discovery_saved_items_view")) {
                        c = 'k';
                        break;
                    }
                    break;
                case 775114827:
                    if (lowerCase.equals("story_timeline")) {
                        c = 'l';
                        break;
                    }
                    break;
                case 879424439:
                    if (lowerCase.equals("native_share_extension")) {
                        c = 'm';
                        break;
                    }
                    break;
                case 883765328:
                    if (lowerCase.equals("page_post")) {
                        c = 'n';
                        break;
                    }
                    break;
                case 989866724:
                    if (lowerCase.equals("native_product_details_page")) {
                        c = 'o';
                        break;
                    }
                    break;
                case 1049358214:
                    if (lowerCase.equals("event_permalink")) {
                        c = 'p';
                        break;
                    }
                    break;
                case 1071895830:
                    if (lowerCase.equals("single_save_recommendations_feed_view")) {
                        c = 'q';
                        break;
                    }
                    break;
                case 1078712078:
                    if (lowerCase.equals("feed_chaining_box")) {
                        c = 'r';
                        break;
                    }
                    break;
                case 1084286289:
                    if (lowerCase.equals("native_reaction")) {
                        c = 's';
                        break;
                    }
                    break;
                case 1130356775:
                    if (lowerCase.equals("messenger_dot_com_message")) {
                        c = 't';
                        break;
                    }
                    break;
                case 1178180222:
                    if (lowerCase.equals("mbasic_saved_dashboard")) {
                        c = 'u';
                        break;
                    }
                    break;
                case 1233397720:
                    if (lowerCase.equals("native_web_view")) {
                        c = 'v';
                        break;
                    }
                    break;
                case 1303680100:
                    if (lowerCase.equals("local_serp")) {
                        c = 'w';
                        break;
                    }
                    break;
                case 1310921260:
                    if (lowerCase.equals("save_dashboard_recommendations_grid_view")) {
                        c = 'x';
                        break;
                    }
                    break;
                case 1360307486:
                    if (lowerCase.equals("pages_videos_tab_search")) {
                        c = 'y';
                        break;
                    }
                    break;
                case 1381726113:
                    if (lowerCase.equals("offers_wallet")) {
                        c = 'z';
                        break;
                    }
                    break;
                case 1388007839:
                    if (lowerCase.equals("friend_list")) {
                        c = '{';
                        break;
                    }
                    break;
                case 1400432779:
                    if (lowerCase.equals("crisis_page")) {
                        c = '|';
                        break;
                    }
                    break;
                case 1442700339:
                    if (lowerCase.equals("mobile_bookmark")) {
                        c = '}';
                        break;
                    }
                    break;
                case 1466933342:
                    if (lowerCase.equals("timeline_map")) {
                        c = '~';
                        break;
                    }
                    break;
                case 1476166005:
                    if (lowerCase.equals("saved_off_fb_notif")) {
                        c = '\u007f';
                        break;
                    }
                    break;
                case 1487280333:
                    if (lowerCase.equals("browser_saved_list")) {
                        c = '\u0080';
                        break;
                    }
                    break;
                case 1532839500:
                    if (lowerCase.equals("hovercard")) {
                        c = '\u0081';
                        break;
                    }
                    break;
                case 1533717242:
                    if (lowerCase.equals("campfire_note")) {
                        c = '\u0082';
                        break;
                    }
                    break;
                case 1584902834:
                    if (lowerCase.equals("save_for_chrome")) {
                        c = '\u0083';
                        break;
                    }
                    break;
                case 1614316758:
                    if (lowerCase.equals("native_marketplace_product_details")) {
                        c = '\u0084';
                        break;
                    }
                    break;
                case 1629136404:
                    if (lowerCase.equals(ECE.A00(415))) {
                        c = '\u0085';
                        break;
                    }
                    break;
                case 1651720130:
                    if (lowerCase.equals("watch_save_dashboard")) {
                        c = '\u0086';
                        break;
                    }
                    break;
                case 1655638846:
                    if (lowerCase.equals("mobile_timeline")) {
                        c = '\u0087';
                        break;
                    }
                    break;
                case 1658889082:
                    if (lowerCase.equals("save_settings_dashboard")) {
                        c = '\u0088';
                        break;
                    }
                    break;
                case 1725311563:
                    if (lowerCase.equals("city_guides")) {
                        c = '\u0089';
                        break;
                    }
                    break;
                case 1840787392:
                    if (lowerCase.equals("m_info_request_suggestions")) {
                        c = '\u008a';
                        break;
                    }
                    break;
                case 1842769356:
                    if (lowerCase.equals("airport_saved_place_notif")) {
                        c = '\u008b';
                        break;
                    }
                    break;
                case 1867940325:
                    if (lowerCase.equals("save_fallback_recommendations_view")) {
                        c = '\u008c';
                        break;
                    }
                    break;
                case 1962982606:
                    if (lowerCase.equals("native_article")) {
                        c = '\u008d';
                        break;
                    }
                    break;
                case 2005378358:
                    if (lowerCase.equals(AbstractC93724aA.A00(306))) {
                        c = '\u008e';
                        break;
                    }
                    break;
                case 2020835417:
                    if (lowerCase.equals("saved_products_price_drop_notif")) {
                        c = '\u008f';
                        break;
                    }
                    break;
                case 2047414187:
                    if (lowerCase.equals("ad_activity")) {
                        c = '\u0090';
                        break;
                    }
                    break;
                case 2060138093:
                    if (lowerCase.equals("saved_email_reminder")) {
                        c = '\u0091';
                        break;
                    }
                    break;
                case 2071115919:
                    if (lowerCase.equals("saved_link_item_in_app_browser")) {
                        c = '\u0092';
                        break;
                    }
                    break;
                case 2144549655:
                    if (lowerCase.equals("native_video_channel")) {
                        c = '\u0093';
                        break;
                    }
                    break;
            }
            str = "STORY";
            switch (c) {
                case 0:
                    return "NONSELF_OG_SECTION";
                case 1:
                case 16:
                case 'V':
                case 'i':
                    break;
                case 2:
                case 4:
                case 29:
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                case 'u':
                    return "DASHBOARD";
                case 3:
                    return "NONSELF_COLLECTION";
                case 5:
                    return "MARKETPLACE_BROWSE_TAB";
                case 6:
                    return "HEAVY_REMINDER_NOTIF";
                case 7:
                    return "SAVE_LIST_COLLABORATORS_VIEW";
                case '\b':
                    return "JOB_OPENING";
                case '\t':
                    return "SOCIAL_VIDEO_PLAYER";
                case '\n':
                    return "DASHBOARD_ALL_SAVES";
                case 11:
                    return "SAVED_LIST_TOAST_NUX";
                case '\f':
                    return "SAVE_DASHBOARD_RECOMMENDATIONS_FEED_VIEW";
                case '\r':
                case 'r':
                    return "FEED_CHAINING_BOX";
                case 14:
                case 'S':
                    return "FRIEND_ABOUT_PAGE";
                case 15:
                    return "EVENT";
                case 17:
                case '\u0093':
                    return "VIDEO_CHANNEL";
                case 18:
                    return "QP_STORY";
                case 19:
                    return "APPLE_TV_PLAYER_VIEW_CONTROLS";
                case 20:
                    return "SOCIAL_PLUGIN";
                case 21:
                    return "STORY_FUNDRAISER_PAGE";
                case 22:
                    return "INSTANT_GAME_ARCADE_MENU_BAR";
                case 23:
                case StringTreeSet.PAYLOAD_MASK /* 63 */:
                case 'o':
                    return "PRODUCT_DETAILS_PAGE";
                case 24:
                case 25:
                case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                    return "STORY_TIMELINE";
                case 26:
                    return "PAGE_REVIEW_TAB";
                case 27:
                    return "PROFILE_PAGE";
                case 28:
                    return "NOTE_COMPOSE_VIEW";
                case 30:
                    return "SAVE_DASHBOARD_RECOMMENDATIONS_LIST_VIEW";
                case 31:
                case '$':
                case 'H':
                    return "STORY_PERMALINK";
                case ' ':
                    return "MARKETPLACE_RENTALS_CATEGORY_FEED_MEGAPHONE_NUX";
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    return "SAMSUNG_PLAYER_VIEW_CONTROLS";
                case '\"':
                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                case 'P':
                    return "NETEGO";
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    return "LOCAL_SURFACE";
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                case 'Q':
                    return "PAGE_PROFILE";
                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                    return "NOTIFICATION_ITEMS_UNIT";
                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                    return "NEWSFEED";
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                case '=':
                case 'C':
                    return "STORY_EVENT";
                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                case '>':
                case 'D':
                    return "STORY_GROUP";
                case ',':
                    return "SPOTLIGHT";
                case '-':
                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                case '[':
                    return "SEARCH";
                case '.':
                    return "EVENTS_DASHBOARD";
                case '/':
                    return "VERTEX_PAGE";
                case '1':
                    return "PLACE_VISIT_UPDATER";
                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                case 'F':
                case 'J':
                case 'M':
                    return "DUMMY_STORY";
                case '3':
                    return "SHARE_DIALOG";
                case '4':
                    return "EVENTS_UNKNOWN";
                case '5':
                    return "LED_STORY";
                case '6':
                    return "SAVE_COLLECTION_RECOMMENDATIONS_VIEW";
                case '7':
                    return "DASHBOARD_VIDEO_CHANNEL";
                case C0251MC.android_payment.__CONFIG__ /* 56 */:
                    return "ARTICLE_NOTE";
                case '9':
                    return "PRODUCTS_NOTIF";
                case ':':
                    return "NOTIFICATION_HUB_STORY_HEADER";
                case ';':
                    return "MESSENGER_WEB_VIEW";
                case '<':
                    return "UNIT_TEST";
                case '@':
                case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                case '\u008e':
                    return "BOOKMARK";
                case 'A':
                    return "SINGLE_SAVE_RECOMMENDATIONS_GRID_VIEW";
                case 'B':
                    return "MARKETPLACE_SAVED_FEED";
                case 'E':
                    return "SAVE_COLLECTION_RECOMMENDATIONS_EMBEDDED_VIEW";
                case 'G':
                    return "SAVE_NO_FALLBACK_RECOMMENDATIONS_VIEW";
                case 'I':
                    return "MARKETPLACE_SEARCH_FEED";
                case 'K':
                    return "SAVE_CONTENT_DISCOVERY_RESULTS_VIEW";
                case 'L':
                    return "SAVED_REMINDER_MODAL";
                case 'N':
                    return "PSP";
                case 'O':
                    return "EMBEDDED_VIDEO";
                case 'R':
                    return "MARKETPLACE_CATEGORY_FEED";
                case 'T':
                    return "SAVED_LIST_TOAST";
                case 'U':
                    return "NOTIFICATIONS_TAB";
                case 'W':
                    return "SAVE_COUNT_DIALOG";
                case 'X':
                    return "MESSENGER_MESSAGE";
                case 'Y':
                    return "VIDEO_HOME_TAB";
                case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                    return "OWNED_PAGE";
                case '\\':
                    return "SAVE_LIST_COLLABORATORS_ADD_VIEW";
                case ']':
                    return "SINGLE_SAVE_RECOMMENDATIONS_VIEW";
                case '^':
                    return "LED_FEED_UNIT";
                case '_':
                    return "REMINDER_MODAL";
                case '`':
                    return "SAVED_ITEM_FOLLOWUP";
                case 'a':
                    return "AFTER_PARTY";
                case 'b':
                    return "GALAHAD_MINIMALL";
                case 'c':
                    return "SAVED_LIST_LANDING_VIEW";
                case 'd':
                    return "SAVED_LISTS_SEE_ALL_VIEW";
                case 'e':
                    return "PAGE_SEE_ALL_REVIEWS";
                case 'f':
                    return "NONSELF_ABOUT";
                case 'g':
                    return "SEARCH_DASHBOARD";
                case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                    return "SNOWLIFT";
                case 'j':
                    return "LIGHT_REMINDER_NOTIF";
                case 'k':
                    return "SAVE_CONTENT_DISCOVERY_SAVED_ITEMS_VIEW";
                case 'm':
                    return "SHARE_EXTENSION";
                case 'n':
                    return "PAGE_POST";
                case 'p':
                    return "EVENT_PERMALINK";
                case 'q':
                    return "SINGLE_SAVE_RECOMMENDATIONS_FEED_VIEW";
                case 's':
                    return "REACTION";
                case 't':
                    return "MESSENGER_DOT_COM_MESSAGE";
                case 'v':
                    return "WEB_VIEW";
                case 'w':
                    return "LOCAL_SERP";
                case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                    return "SAVE_DASHBOARD_RECOMMENDATIONS_GRID_VIEW";
                case 'y':
                    return "PAGES_VIDEOS_TAB_SEARCH";
                case 'z':
                    return "OFFERS_WALLET";
                case '{':
                    return "FRIEND_LIST";
                case '|':
                    return "CRISIS_PAGE";
                case '~':
                    return "TIMELINE_MAP";
                case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                    return "OFF_FB_NOTIF";
                case '\u0080':
                    return "BROWSER_SAVED_LIST";
                case '\u0081':
                    return "HOVERCARD";
                case '\u0082':
                    return "CAMPFIRE_NOTE";
                case '\u0083':
                    return "SAVE_FOR_CHROME";
                case '\u0084':
                    return "MARKETPLACE_PRODUCT_DETAILS";
                case '\u0085':
                    return "ACTIVITY_LOG";
                case '\u0086':
                    return "WATCH_SAVE_DASHBOARD";
                case '\u0087':
                    return "TIMELINE";
                case '\u0088':
                    return "SETTINGS_DASHBOARD";
                case '\u0089':
                    return "CITY_GUIDES";
                case '\u008a':
                    return "M_INFO_REQUEST_SUGGESTIONS";
                case '\u008b':
                    return "AIRPORT_SAVED_PLACE_NOTIF";
                case '\u008c':
                    return "SAVE_FALLBACK_RECOMMENDATIONS_VIEW";
                case '\u008d':
                    return "ARTICLE";
                case '\u008f':
                    return "PRODUCTS_PRICE_DROP_NOTIF";
                case '\u0090':
                    return "AD_ACTIVITY";
                case '\u0091':
                    return "SAVED_EMAIL_REMINDER";
                case '\u0092':
                    return "SAVED_LINK_ITEM_IN_APP_BROWSER";
                default:
                    return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
            }
        }
        return str;
    }

    public static String A01() {
        String str = "saved_add";
        EnumC52245Phv enumC52245Phv = EnumC52245Phv.A01;
        if (EnumHelper.A00("saved_add", enumC52245Phv) == enumC52245Phv) {
            String lowerCase = "saved_add".toLowerCase(Locale.US);
            char c = '\uffff';
            switch (lowerCase.hashCode()) {
                case -2119111477:
                    if (lowerCase.equals("collection_discovery_xout_button")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1993145735:
                    if (lowerCase.equals("save_option_menu_nux")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1977950068:
                    if (lowerCase.equals("add_link_snackbar")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1941673414:
                    if (lowerCase.equals("note_edit_button")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1874056664:
                    if (lowerCase.equals("section_filter_selected")) {
                        c = 4;
                        break;
                    }
                    break;
                case -1866230156:
                    if (lowerCase.equals("edit_menu")) {
                        c = 5;
                        break;
                    }
                    break;
                case -1831853925:
                    if (lowerCase.equals("caret_menu")) {
                        c = 6;
                        break;
                    }
                    break;
                case -1826194144:
                    if (lowerCase.equals("send_as_message_button")) {
                        c = 7;
                        break;
                    }
                    break;
                case -1788002851:
                    if (lowerCase.equals("share_save")) {
                        c = '\b';
                        break;
                    }
                    break;
                case -1769535620:
                    if (lowerCase.equals("omni_m_suggestion")) {
                        c = '\t';
                        break;
                    }
                    break;
                case -1768614751:
                    if (lowerCase.equals("unlike_button")) {
                        c = '\n';
                        break;
                    }
                    break;
                case -1734930134:
                    if (lowerCase.equals("section_filter_cancel_button")) {
                        c = 11;
                        break;
                    }
                    break;
                case -1664623085:
                    if (lowerCase.equals("screenshot_save_sales_promo")) {
                        c = '\f';
                        break;
                    }
                    break;
                case -1640165252:
                    if (lowerCase.equals("add_to_saved_list")) {
                        c = '\r';
                        break;
                    }
                    break;
                case -1612738147:
                    if (lowerCase.equals("save_ads_banner")) {
                        c = 14;
                        break;
                    }
                    break;
                case -1573128710:
                    if (lowerCase.equals("view_post")) {
                        c = 15;
                        break;
                    }
                    break;
                case -1569855387:
                    if (lowerCase.equals("no_content_search_button")) {
                        c = 16;
                        break;
                    }
                    break;
                case -1562742948:
                    if (lowerCase.equals(AbstractC76793hO.A00(38))) {
                        c = 17;
                        break;
                    }
                    break;
                case -1457026176:
                    if (lowerCase.equals("remind_later_today_option")) {
                        c = 18;
                        break;
                    }
                    break;
                case -1455934658:
                    if (lowerCase.equals("edit_list_button")) {
                        c = 19;
                        break;
                    }
                    break;
                case -1427317885:
                    if (lowerCase.equals("chrome_extension_install_link")) {
                        c = 20;
                        break;
                    }
                    break;
                case -1343543052:
                    if (lowerCase.equals("manage_collaborator_option")) {
                        c = 21;
                        break;
                    }
                    break;
                case -1314619180:
                    if (lowerCase.equals("create_list_menu_button")) {
                        c = 22;
                        break;
                    }
                    break;
                case -1270019378:
                    if (lowerCase.equals("settings_button")) {
                        c = 23;
                        break;
                    }
                    break;
                case -1263765533:
                    if (lowerCase.equals("saved_see_all_lists_view_list_card")) {
                        c = 24;
                        break;
                    }
                    break;
                case -1223155757:
                    if (lowerCase.equals("remind_custom_time_option")) {
                        c = 25;
                        break;
                    }
                    break;
                case -1173164622:
                    if (lowerCase.equals("share_menu_button")) {
                        c = 26;
                        break;
                    }
                    break;
                case -1142228155:
                    if (lowerCase.equals("add_contributor_typeahead")) {
                        c = 27;
                        break;
                    }
                    break;
                case -1033109031:
                    if (lowerCase.equals("filter_button")) {
                        c = 28;
                        break;
                    }
                    break;
                case -986286028:
                    if (lowerCase.equals("chrome_extension_toast_nux")) {
                        c = 29;
                        break;
                    }
                    break;
                case -973503623:
                    if (lowerCase.equals("only_me_sharer_nux")) {
                        c = 30;
                        break;
                    }
                    break;
                case -893168600:
                    if (lowerCase.equals("unarchive_button")) {
                        c = 31;
                        break;
                    }
                    break;
                case -873476022:
                    if (lowerCase.equals("vertex_page")) {
                        c = ' ';
                        break;
                    }
                    break;
                case -861818284:
                    if (lowerCase.equals("page_events_list")) {
                        c = '!';
                        break;
                    }
                    break;
                case -752088174:
                    if (lowerCase.equals("share_button")) {
                        c = '\"';
                        break;
                    }
                    break;
                case -710148868:
                    if (lowerCase.equals(C18M.A00(569))) {
                        c = '#';
                        break;
                    }
                    break;
                case -698852506:
                    if (lowerCase.equals("dashboard_nux")) {
                        c = '$';
                        break;
                    }
                    break;
                case -670183221:
                    if (lowerCase.equals("offline_toast")) {
                        c = '%';
                        break;
                    }
                    break;
                case -667370732:
                    if (lowerCase.equals("save_recommendations_xout_button")) {
                        c = '&';
                        break;
                    }
                    break;
                case -636162885:
                    if (lowerCase.equals("search_bar_submit")) {
                        c = '\'';
                        break;
                    }
                    break;
                case -609416261:
                    if (lowerCase.equals("xout_button")) {
                        c = '(';
                        break;
                    }
                    break;
                case -565278019:
                    if (lowerCase.equals("marketplace_with_autocategorization")) {
                        c = ')';
                        break;
                    }
                    break;
                case -546619799:
                    if (lowerCase.equals("learn_more_link")) {
                        c = '*';
                        break;
                    }
                    break;
                case -541224715:
                    if (lowerCase.equals("notification_hub_story_header")) {
                        c = '+';
                        break;
                    }
                    break;
                case -538642362:
                    if (lowerCase.equals("delete_button")) {
                        c = ',';
                        break;
                    }
                    break;
                case -495572837:
                    if (lowerCase.equals("mark_as_seen_button")) {
                        c = '-';
                        break;
                    }
                    break;
                case -472287635:
                    if (lowerCase.equals("unit_test")) {
                        c = '.';
                        break;
                    }
                    break;
                case -380035839:
                    if (lowerCase.equals("remove_from_saved_list_button")) {
                        c = '/';
                        break;
                    }
                    break;
                case -375125103:
                    if (lowerCase.equals("remind_in_one_day_option")) {
                        c = '0';
                        break;
                    }
                    break;
                case -326696768:
                    if (lowerCase.equals(C18M.A00(472))) {
                        c = '1';
                        break;
                    }
                    break;
                case -272531540:
                    if (lowerCase.equals("move_to_saved_list")) {
                        c = '2';
                        break;
                    }
                    break;
                case -247351432:
                    if (lowerCase.equals("clickable_content_image")) {
                        c = '3';
                        break;
                    }
                    break;
                case -237293451:
                    if (lowerCase.equals("clickable_content_title")) {
                        c = '4';
                        break;
                    }
                    break;
                case -139919088:
                    if (lowerCase.equals("campaign")) {
                        c = '5';
                        break;
                    }
                    break;
                case -129290348:
                    if (lowerCase.equals("actionbar_button")) {
                        c = '6';
                        break;
                    }
                    break;
                case -82909787:
                    if (lowerCase.equals("right_click")) {
                        c = '7';
                        break;
                    }
                    break;
                case -75077247:
                    if (lowerCase.equals("list_upsell_card")) {
                        c = '8';
                        break;
                    }
                    break;
                case -65258017:
                    if (lowerCase.equals("marketplace_autocreate")) {
                        c = '9';
                        break;
                    }
                    break;
                case -33217196:
                    if (lowerCase.equals("view_save_recommendations_save_menu")) {
                        c = ':';
                        break;
                    }
                    break;
                case -21446044:
                    if (lowerCase.equals("create_list_upsell_card")) {
                        c = ';';
                        break;
                    }
                    break;
                case 6606180:
                    if (lowerCase.equals("share_button_nux")) {
                        c = '<';
                        break;
                    }
                    break;
                case 59501328:
                    if (lowerCase.equals("navigation_chevron")) {
                        c = '=';
                        break;
                    }
                    break;
                case 94431107:
                    if (lowerCase.equals("caret")) {
                        c = '>';
                        break;
                    }
                    break;
                case 106221653:
                    if (lowerCase.equals("add_to_saved_list_button")) {
                        c = '?';
                        break;
                    }
                    break;
                case 125433554:
                    if (lowerCase.equals("rename_list_menu_button")) {
                        c = '@';
                        break;
                    }
                    break;
                case 132958913:
                    if (lowerCase.equals("mobile_remove")) {
                        c = 'A';
                        break;
                    }
                    break;
                case 156370921:
                    if (lowerCase.equals("owned_page")) {
                        c = 'B';
                        break;
                    }
                    break;
                case 188119785:
                    if (lowerCase.equals("saved_add")) {
                        c = 'C';
                        break;
                    }
                    break;
                case 188139072:
                    if (lowerCase.equals("saved_ufi")) {
                        c = 'D';
                        break;
                    }
                    break;
                case 199290189:
                    if (lowerCase.equals(AbstractC22351AkC.A00(506))) {
                        c = 'E';
                        break;
                    }
                    break;
                case 261718798:
                    if (lowerCase.equals("dashboard_opt_in_nux")) {
                        c = 'F';
                        break;
                    }
                    break;
                case 267858317:
                    if (lowerCase.equals("add_to_list_button")) {
                        c = 'G';
                        break;
                    }
                    break;
                case 272623877:
                    if (lowerCase.equals("snackbar")) {
                        c = 'H';
                        break;
                    }
                    break;
                case 281564412:
                    if (lowerCase.equals("fixing_data")) {
                        c = 'I';
                        break;
                    }
                    break;
                case 300911179:
                    if (lowerCase.equals("marketplace")) {
                        c = 'J';
                        break;
                    }
                    break;
                case 348607190:
                    if (lowerCase.equals("observer")) {
                        c = 'K';
                        break;
                    }
                    break;
                case 356789300:
                    if (lowerCase.equals("save_button")) {
                        c = 'L';
                        break;
                    }
                    break;
                case 358881540:
                    if (lowerCase.equals("button_nux")) {
                        c = 'M';
                        break;
                    }
                    break;
                case 359997331:
                    if (lowerCase.equals("swiper_like_button")) {
                        c = 'N';
                        break;
                    }
                    break;
                case 362277341:
                    if (lowerCase.equals("bulk_add_button")) {
                        c = 'O';
                        break;
                    }
                    break;
                case 382813519:
                    if (lowerCase.equals("archive_button")) {
                        c = 'P';
                        break;
                    }
                    break;
                case 421636309:
                    if (lowerCase.equals(AbstractC76793hO.A00(130))) {
                        c = 'Q';
                        break;
                    }
                    break;
                case 424377084:
                    if (lowerCase.equals(AbstractC76793hO.A00(90))) {
                        c = 'R';
                        break;
                    }
                    break;
                case 459035210:
                    if (lowerCase.equals("remind_in_two_days_option")) {
                        c = 'S';
                        break;
                    }
                    break;
                case 473202408:
                    if (lowerCase.equals("reminder_story")) {
                        c = 'T';
                        break;
                    }
                    break;
                case 481446556:
                    if (lowerCase.equals("ufi_action_link")) {
                        c = 'U';
                        break;
                    }
                    break;
                case 497541391:
                    if (lowerCase.equals("facepile")) {
                        c = 'V';
                        break;
                    }
                    break;
                case 568712487:
                    if (lowerCase.equals("remind_in_one_week_option")) {
                        c = 'W';
                        break;
                    }
                    break;
                case 576592629:
                    if (lowerCase.equals("friend_search_box")) {
                        c = 'X';
                        break;
                    }
                    break;
                case 605070360:
                    if (lowerCase.equals("save_travel_xout_button")) {
                        c = 'Y';
                        break;
                    }
                    break;
                case 621415630:
                    if (lowerCase.equals("overlay_toggle_button")) {
                        c = 'Z';
                        break;
                    }
                    break;
                case 642075402:
                    if (lowerCase.equals("note_cancel_button")) {
                        c = '[';
                        break;
                    }
                    break;
                case 701493401:
                    if (lowerCase.equals("offer_claim")) {
                        c = '\\';
                        break;
                    }
                    break;
                case 720812537:
                    if (lowerCase.equals("review_button")) {
                        c = ']';
                        break;
                    }
                    break;
                case 782984581:
                    if (lowerCase.equals("mobile_bookmark_nux")) {
                        c = '^';
                        break;
                    }
                    break;
                case 789187096:
                    if (lowerCase.equals("add_friend_option")) {
                        c = '_';
                        break;
                    }
                    break;
                case 800336314:
                    if (lowerCase.equals(AbstractC76793hO.A00(179))) {
                        c = '`';
                        break;
                    }
                    break;
                case 801363569:
                    if (lowerCase.equals("section_filter_clear_button")) {
                        c = 'a';
                        break;
                    }
                    break;
                case 808603157:
                    if (lowerCase.equals("save_recommendations_hscroll_unit")) {
                        c = 'b';
                        break;
                    }
                    break;
                case 866513200:
                    if (lowerCase.equals("suggested_collection_bottom_sheet")) {
                        c = 'c';
                        break;
                    }
                    break;
                case 912396545:
                    if (lowerCase.equals("mobile_video_channel_button_nux")) {
                        c = 'd';
                        break;
                    }
                    break;
                case 931143338:
                    if (lowerCase.equals("message_page_button")) {
                        c = 'e';
                        break;
                    }
                    break;
                case 980413160:
                    if (lowerCase.equals("remove_from_saved_list_x_button")) {
                        c = 'f';
                        break;
                    }
                    break;
                case 982618537:
                    if (lowerCase.equals("search_button")) {
                        c = 'g';
                        break;
                    }
                    break;
                case 995971316:
                    if (lowerCase.equals("travel_discover_destination_button")) {
                        c = 'h';
                        break;
                    }
                    break;
                case 998451336:
                    if (lowerCase.equals("mobile_video_home_tab_nux")) {
                        c = 'i';
                        break;
                    }
                    break;
                case 1016749348:
                    if (lowerCase.equals("caret_nux_link")) {
                        c = 'j';
                        break;
                    }
                    break;
                case 1016874442:
                    if (lowerCase.equals("caret_nux_post")) {
                        c = 'k';
                        break;
                    }
                    break;
                case 1070394847:
                    if (lowerCase.equals("reminder_snackbar_button")) {
                        c = 'l';
                        break;
                    }
                    break;
                case 1116615587:
                    if (lowerCase.equals(AbstractC165597oP.A00(178))) {
                        c = 'm';
                        break;
                    }
                    break;
                case 1160896359:
                    if (lowerCase.equals("note_save_button")) {
                        c = 'n';
                        break;
                    }
                    break;
                case 1161178199:
                    if (lowerCase.equals("section_filter_open")) {
                        c = 'o';
                        break;
                    }
                    break;
                case 1166518969:
                    if (lowerCase.equals("remove_highlight")) {
                        c = 'p';
                        break;
                    }
                    break;
                case 1179225698:
                    if (lowerCase.equals("clickable_notification_content")) {
                        c = 'q';
                        break;
                    }
                    break;
                case 1180568794:
                    if (lowerCase.equals("like_button")) {
                        c = 'r';
                        break;
                    }
                    break;
                case 1184661245:
                    if (lowerCase.equals("note_add_button")) {
                        c = 's';
                        break;
                    }
                    break;
                case 1196239265:
                    if (lowerCase.equals("watch_queue")) {
                        c = 't';
                        break;
                    }
                    break;
                case 1199365855:
                    if (lowerCase.equals("story_bumped")) {
                        c = 'u';
                        break;
                    }
                    break;
                case 1220821741:
                    if (lowerCase.equals(AbstractC76793hO.A00(229))) {
                        c = 'v';
                        break;
                    }
                    break;
                case 1223387236:
                    if (lowerCase.equals("video_pause_resume_download_button")) {
                        c = 'w';
                        break;
                    }
                    break;
                case 1229172880:
                    if (lowerCase.equals("remove_option")) {
                        c = 'x';
                        break;
                    }
                    break;
                case 1265350457:
                    if (lowerCase.equals("saved_dashboard_bookmark")) {
                        c = 'y';
                        break;
                    }
                    break;
                case 1282109512:
                    if (lowerCase.equals("dashboard_opt_in_nux_content")) {
                        c = 'z';
                        break;
                    }
                    break;
                case 1344861678:
                    if (lowerCase.equals("add_contributors_cancel_button")) {
                        c = '{';
                        break;
                    }
                    break;
                case 1360307486:
                    if (lowerCase.equals("pages_videos_tab_search")) {
                        c = '|';
                        break;
                    }
                    break;
                case 1362909876:
                    if (lowerCase.equals("feed_save_overlay_button_nux")) {
                        c = '}';
                        break;
                    }
                    break;
                case 1388753931:
                    if (lowerCase.equals("video_watch")) {
                        c = '~';
                        break;
                    }
                    break;
                case 1392374336:
                    if (lowerCase.equals("screenshot_ad_save")) {
                        c = '\u007f';
                        break;
                    }
                    break;
                case 1393373249:
                    if (lowerCase.equals("cta_button")) {
                        c = '\u0080';
                        break;
                    }
                    break;
                case 1397728205:
                    if (lowerCase.equals("save_count")) {
                        c = '\u0081';
                        break;
                    }
                    break;
                case 1414109265:
                    if (lowerCase.equals("launchpad_button")) {
                        c = '\u0082';
                        break;
                    }
                    break;
                case 1425879700:
                    if (lowerCase.equals(AbstractC93724aA.A00(200))) {
                        c = '\u0083';
                        break;
                    }
                    break;
                case 1436054113:
                    if (lowerCase.equals("nav_bar_search_button")) {
                        c = '\u0084';
                        break;
                    }
                    break;
                case 1458124360:
                    if (lowerCase.equals("caret_nux_photo")) {
                        c = '\u0085';
                        break;
                    }
                    break;
                case 1463684241:
                    if (lowerCase.equals("caret_nux_video")) {
                        c = '\u0086';
                        break;
                    }
                    break;
                case 1479770785:
                    if (lowerCase.equals("caret_menu_save")) {
                        c = '\u0087';
                        break;
                    }
                    break;
                case 1480881903:
                    if (lowerCase.equals("remind_default_time_option")) {
                        c = '\u0088';
                        break;
                    }
                    break;
                case 1484250845:
                    if (lowerCase.equals("save_for_vr_button")) {
                        c = '\u0089';
                        break;
                    }
                    break;
                case 1517426977:
                    if (lowerCase.equals("offline_toggle_button")) {
                        c = '\u008a';
                        break;
                    }
                    break;
                case 1549186823:
                    if (lowerCase.equals(AbstractC76793hO.A00(29))) {
                        c = '\u008b';
                        break;
                    }
                    break;
                case 1574364304:
                    if (lowerCase.equals("add_button")) {
                        c = '\u008c';
                        break;
                    }
                    break;
                case 1583391116:
                    if (lowerCase.equals("action_hook")) {
                        c = '\u008d';
                        break;
                    }
                    break;
                case 1599571345:
                    if (lowerCase.equals("save_travel_hscroll_unit")) {
                        c = '\u008e';
                        break;
                    }
                    break;
                case 1625594251:
                    if (lowerCase.equals("section_filter_close")) {
                        c = '\u008f';
                        break;
                    }
                    break;
                case 1650980227:
                    if (lowerCase.equals("contextual_recommendation_action_button")) {
                        c = '\u0090';
                        break;
                    }
                    break;
                case 1688295446:
                    if (lowerCase.equals("page_actionbar_button_nux")) {
                        c = '\u0091';
                        break;
                    }
                    break;
                case 1718437637:
                    if (lowerCase.equals("video_download_button")) {
                        c = '\u0092';
                        break;
                    }
                    break;
                case 1723296120:
                    if (lowerCase.equals("social_context_row")) {
                        c = '\u0093';
                        break;
                    }
                    break;
                case 1731099676:
                    if (lowerCase.equals("sales_promo")) {
                        c = '\u0094';
                        break;
                    }
                    break;
                case 1766189612:
                    if (lowerCase.equals("saved_notification_card")) {
                        c = '\u0095';
                        break;
                    }
                    break;
                case 1786965921:
                    if (lowerCase.equals("reminder_switch")) {
                        c = '\u0096';
                        break;
                    }
                    break;
                case 1825520351:
                    if (lowerCase.equals("end_of_content_search_button")) {
                        c = '\u0097';
                        break;
                    }
                    break;
                case 1840787392:
                    if (lowerCase.equals("m_info_request_suggestions")) {
                        c = '\u0098';
                        break;
                    }
                    break;
                case 1923743171:
                    if (lowerCase.equals("news_feed_ufi")) {
                        c = '\u0099';
                        break;
                    }
                    break;
                case 1929233021:
                    if (lowerCase.equals("toggle_button")) {
                        c = '\u009a';
                        break;
                    }
                    break;
                case 1951593736:
                    if (lowerCase.equals("bookmark_nux")) {
                        c = '\u009b';
                        break;
                    }
                    break;
                case 1966791596:
                    if (lowerCase.equals("filter_list_button")) {
                        c = '\u009c';
                        break;
                    }
                    break;
                case 2006667341:
                    if (lowerCase.equals("mobile_add_button")) {
                        c = '\u009d';
                        break;
                    }
                    break;
                case 2037968906:
                    if (lowerCase.equals("view_save_recommendations_post_consume")) {
                        c = '\u009e';
                        break;
                    }
                    break;
                case 2071526178:
                    if (lowerCase.equals("mark_as_unseen_button")) {
                        c = '\u009f';
                        break;
                    }
                    break;
                case 2086924501:
                    if (lowerCase.equals("dashboard_filter_nux")) {
                        c = '\u00a0';
                        break;
                    }
                    break;
                case 2095067164:
                    if (lowerCase.equals("clickable_content")) {
                        c = '\u00a1';
                        break;
                    }
                    break;
            }
            str = "RENAME_LIST_MENU_BUTTON";
            switch (c) {
                case 0:
                    return "COLLECTION_DISCOVERY_XOUT_BUTTON";
                case 1:
                    return "SAVE_OPTION_MENU_NUX";
                case 2:
                    return "ADD_LINK_SNACKBAR";
                case 3:
                    return "NOTE_EDIT_BUTTON";
                case 4:
                    return "SECTION_FILTER_SELECTED";
                case 5:
                    return "EDIT_MENU";
                case 6:
                    return "CARET_MENU";
                case 7:
                    return "SEND_AS_MESSAGE_BUTTON";
                case '\b':
                    return "SHARE_SAVE";
                case '\t':
                    return "OMNI_M_SUGGESTION";
                case '\n':
                    return "UNLIKE_BUTTON";
                case 11:
                    return "SECTION_FILTER_CANCEL_BUTTON";
                case '\f':
                    return "SCREENSHOT_SAVE_SALES_PROMO";
                case '\r':
                    return "ADD_TO_SAVED_LIST";
                case 14:
                    return "SAVE_ADS_BANNER";
                case 15:
                    return "VIEW_POST";
                case 16:
                    return "NO_CONTENT_SEARCH_BUTTON";
                case 17:
                    return "MORE_BUTTON";
                case 18:
                    return "REMIND_LATER_TODAY_OPTION";
                case 19:
                case '@':
                    break;
                case 20:
                    return "CHROME_EXTENSION_INSTALL_LINK";
                case 21:
                    return "MANAGE_COLLABORATOR_OPTION";
                case 22:
                    return "CREATE_LIST_MENU_BUTTON";
                case 23:
                    return "SETTINGS_BUTTON";
                case 24:
                    return "SAVED_SEE_ALL_LISTS_VIEW_LIST_CARD";
                case 25:
                    return "REMIND_CUSTOM_TIME_OPTION";
                case 26:
                    return "SHARE_MENU_BUTTON";
                case 27:
                    return "ADD_CONTRIBUTOR_TYPEAHEAD";
                case 28:
                    return "FILTER_BUTTON";
                case 29:
                    return "CHROME_EXTENSION_TOAST_NUX";
                case 30:
                    return "ONLY_ME_SHARER_NUX";
                case 31:
                    return "UNARCHIVE_BUTTON";
                case ' ':
                    return "VERTEX_PAGE";
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    return "PAGE_EVENTS_LIST";
                case '\"':
                    return "SHARE_BUTTON";
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                    return "SEARCH_BAR";
                case '$':
                    return "DASHBOARD_NUX";
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    return "OFFLINE_TOAST";
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    return "SAVE_RECOMMENDATIONS_XOUT_BUTTON";
                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                    return "SEARCH_BAR_SUBMIT";
                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                    return "XOUT_BUTTON";
                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                    return "MARKETPLACE_WITH_AUTOCATEGORIZATION";
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                    return "LEARN_MORE_LINK";
                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                    return "NOTIFICATION_HUB_STORY_HEADER";
                case ',':
                    return "DELETE_BUTTON";
                case '-':
                    return "MARK_AS_SEEN_BUTTON";
                case '.':
                    return "UNIT_TEST";
                case '/':
                    return "REMOVE_FROM_SAVED_LIST_BUTTON";
                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                    return "REMIND_ONE_DAY_OPTION";
                case '1':
                    return "LONG_PRESS";
                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                    return "MOVE_TO_SAVED_LIST";
                case '3':
                    return "CLICKABLE_CONTENT_IMAGE";
                case '4':
                    return "CLICKABLE_CONTENT_TITLE";
                case '5':
                    return "CAMPAIGN";
                case '6':
                    return "ACTIONBAR_BUTTON";
                case '7':
                    return "RIGHT_CLICK";
                case C0251MC.android_payment.__CONFIG__ /* 56 */:
                    return "LIST_UPSELL_CARD";
                case '9':
                    return "MARKETPLACE_AUTOCREATE";
                case ':':
                    return "VIEW_SAVE_RECOMMENDATIONS_SAVE_MENU";
                case ';':
                    return "CREATE_LIST_UPSELL_CARD";
                case '<':
                    return "SHARE_BUTTON_NUX";
                case '=':
                    return "NAVIGATION_CHEVRON";
                case '>':
                    return "CARET";
                case StringTreeSet.PAYLOAD_MASK /* 63 */:
                    return "ADD_TO_SAVED_LIST_BUTTON";
                case 'A':
                    return "REMOVE";
                case 'B':
                    return "OWNED_PAGE";
                case 'C':
                    return "SAVED_ADD";
                case 'D':
                    return "SAVED_UFI";
                case 'E':
                    return "COPY_LINK_BUTTON";
                case 'F':
                    return "DASHBOARD_OPT_IN_NUX";
                case 'G':
                    return "ADD_TO_LIST_BUTTON";
                case 'H':
                    return "SNACKBAR";
                case 'I':
                    return "FIXING_DATA";
                case 'J':
                    return "MARKETPLACE";
                case 'K':
                    return "OBSERVER";
                case 'L':
                    return "SAVE_BUTTON";
                case 'M':
                    return "BUTTON_NUX";
                case 'N':
                    return "SWIPER_LIKE_BUTTON";
                case 'O':
                    return "BULK_ADD_BUTTON";
                case 'P':
                    return "ARCHIVE_BUTTON";
                case 'Q':
                    return "ADD_FRIEND_BUTTON";
                case 'R':
                    return "SEE_ALL_BUTTON";
                case 'S':
                    return "REMIND_TWO_DAYS_OPTION";
                case 'T':
                    return "REMINDER_STORY";
                case 'U':
                    return "UFI_ACTION_LINK";
                case 'V':
                    return "FACEPILE";
                case 'W':
                    return "REMIND_ONE_WEEK_OPTION";
                case 'X':
                    return "FRIEND_SEARCH_BOX";
                case 'Y':
                    return "SAVE_TRAVEL_XOUT_BUTTON";
                case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                    return "OVERLAY_TOGGLE_BUTTON";
                case '[':
                    return "NOTE_CANCEL_BUTTON";
                case '\\':
                    return "OFFER_CLAIM";
                case ']':
                    return "REVIEW_BUTTON";
                case '^':
                case '\u009b':
                    return "BOOKMARK_NUX";
                case '_':
                    return "ADD_FRIEND_OPTION";
                case '`':
                    return "LEAVE_BUTTON";
                case 'a':
                    return "SECTION_FILTER_CLEAR_BUTTON";
                case 'b':
                    return "SAVE_RECOMMENDATIONS_HSCROLL_UNIT";
                case 'c':
                    return "SUGGESTED_COLLECTION_BOTTOM_SHEET";
                case 'd':
                    return "VIDEO_CHANNEL_BUTTON_NUX";
                case 'e':
                    return "MESSAGE_PAGE_BUTTON";
                case 'f':
                    return "REMOVE_FROM_SAVED_LIST_X_BUTTON";
                case 'g':
                    return "SEARCH_BUTTON";
                case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                    return "TRAVEL_DISCOVER_DESTINATION_BUTTON";
                case 'i':
                    return "VIDEO_HOME_TAB_NUX";
                case 'j':
                    return "CARET_NUX_LINK";
                case 'k':
                    return "CARET_NUX_POST";
                case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                    return "REMINDER_SNACKBAR_BUTTON";
                case 'm':
                    return "CONTEXT_ITEM";
                case 'n':
                    return "NOTE_SAVE_BUTTON";
                case 'o':
                    return "SECTION_FILTER_OPEN";
                case 'p':
                    return "REMOVE_HIGHLIGHT";
                case 'q':
                    return "CLICKABLE_NOTIFICATION_CONTENT";
                case 'r':
                    return "LIKE_BUTTON";
                case 's':
                    return "NOTE_ADD_BUTTON";
                case 't':
                    return "WATCH_QUEUE";
                case 'u':
                    return "STORY_BUMPED";
                case 'v':
                    return "UNDO_BUTTON";
                case 'w':
                    return "VIDEO_PAUSE_RESUME_DOWNLOAD_BUTTON";
                case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                    return "REMOVE_OPTION";
                case 'y':
                    return "SAVED_DASHBOARD_BOOKMARK";
                case 'z':
                    return "DASHBOARD_OPT_IN_NUX_CONTENT";
                case '{':
                    return "ADD_CONTRIBUTORS_CANCEL_BUTTON";
                case '|':
                    return "PAGES_VIDEOS_TAB_SEARCH";
                case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                    return "FEED_SAVE_OVERLAY_BUTTON_NUX";
                case '~':
                    return "VIDEO_WATCH";
                case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                    return "SCREENSHOT_AD_SAVE";
                case '\u0080':
                    return "CTA_BUTTON";
                case '\u0081':
                    return "SAVE_COUNT";
                case '\u0082':
                    return "LAUNCHPAD_BUTTON";
                case '\u0083':
                    return "SEARCH_RESULT";
                case '\u0084':
                    return "NAV_BAR_SEARCH_BUTTON";
                case '\u0085':
                    return "CARET_NUX_PHOTO";
                case '\u0086':
                    return "CARET_NUX_VIDEO";
                case '\u0087':
                    return "CARET_MENU_SAVE";
                case '\u0088':
                    return "REMIND_DEFAULT_TIME_OPTION";
                case '\u0089':
                    return "SAVE_FOR_VR_BUTTON";
                case '\u008a':
                    return "OFFLINE_TOGGLE_BUTTON";
                case '\u008b':
                    return "EDIT_BUTTON";
                case '\u008c':
                case '\u009d':
                    return "ADD_BUTTON";
                case '\u008d':
                    return "ACTION_HOOK";
                case '\u008e':
                    return "SAVE_TRAVEL_HSCROLL_UNIT";
                case '\u008f':
                    return "SECTION_FILTER_CLOSE";
                case '\u0090':
                    return "CONTEXTUAL_RECOMMENDATION_ACTION_BUTTON";
                case '\u0091':
                    return "PAGE_ACTIONBAR_BUTTON_NUX";
                case '\u0092':
                    return "VIDEO_DOWNLOAD_BUTTON";
                case '\u0093':
                    return "SOCIAL_CONTEXT_ROW";
                case '\u0094':
                    return "SALES_PROMO";
                case '\u0095':
                    return "SAVED_NOTIFICATION_CARD";
                case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                    return "REMINDER_SWITCH";
                case '\u0097':
                    return "END_OF_CONTENT_SEARCH_BUTTON";
                case '\u0098':
                    return "M_INFO_REQUEST_SUGGESTIONS";
                case '\u0099':
                    return "NEWS_FEED_UFI";
                case '\u009a':
                    return "TOGGLE_BUTTON";
                case '\u009c':
                    return "FILTER_LIST_BUTTON";
                case '\u009e':
                    return "VIEW_SAVE_RECOMMENDATIONS_POST_CONSUME";
                case '\u009f':
                    return "MARK_AS_UNSEEN_BUTTON";
                case '\u00a0':
                    return "DASHBOARD_FILTER_NUX";
                case '\u00a1':
                    return "CLICKABLE_CONTENT";
                default:
                    return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
            }
        }
        return str;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        C34325GIg c34325GIg;
        InterfaceC55810Rq4 interfaceC55810Rq4;
        ListenableFuture listenableFutureA04;
        int i;
        C24750yX.A0G(message, 0);
        Object obj = message.obj;
        AbstractC44810L6p.A1J(obj);
        String str = (String) obj;
        FbUserSession fbUserSession = C19p.A07;
        C46893MVa c46893MVa = this.A03;
        FbUserSession fbUserSessionA04 = C273418w.A04(c46893MVa.A07);
        int i2 = message.what;
        if (i2 == 0) {
            C273418w.A0G(c46893MVa.A04);
            c34325GIg = (C34325GIg) C273418w.A0D(c46893MVa.A06);
            interfaceC55810Rq4 = this.A00;
            C06T c06tA02 = GraphQlCallInput.A02.A02();
            C06T.A00(c06tA02, str, "savable_url");
            C06T.A00(c06tA02, A00(), "surface");
            C06T.A00(c06tA02, A01(), "mechanism");
            GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
            AbstractC22354AkF.A1B(c06tA02, graphQlQueryParamSet.A00, "input");
            C99824lL c99824lLA0C = ECJ.A0C(graphQlQueryParamSet, new C84803wu(C31550Eob.class, "SaveAddLinkMutation", null, "input", "fbandroid", -1522162612, 384, 500026248L, 500026248L, false, true));
            C1OB c1obA02 = C1O9.A02(fbUserSessionA04);
            AbstractC93734aB.A1N(c99824lLA0C, 733750427456535L);
            listenableFutureA04 = c1obA02.A04(c99824lLA0C);
            i = 3;
        } else {
            if (i2 == 1) {
                AbstractC18000lS.A02((Context) C273418w.A0D(c46893MVa.A04), str, null);
                ((C133746Pz) C273418w.A0D(c46893MVa.A05)).A02(new C152387Av(R.string._name_removed__res_0x7f1400b3));
                return;
            }
            if (i2 != 2) {
                throw AnonymousClass001.A0P("Illegal action specified.");
            }
            c34325GIg = (C34325GIg) C273418w.A0D(c46893MVa.A06);
            interfaceC55810Rq4 = this.A01;
            FbInjector.A00();
            C06T c06tA022 = GraphQlCallInput.A02.A02();
            C06T.A00(c06tA022, str, "savable_url");
            C06T.A00(c06tA022, A00(), "surface");
            C06T.A00(c06tA022, A01(), "mechanism");
            GraphQlQueryParamSet graphQlQueryParamSet2 = new GraphQlQueryParamSet();
            AbstractC22354AkF.A1B(c06tA022, graphQlQueryParamSet2.A00, "input");
            C99824lL c99824lLA0C2 = ECJ.A0C(graphQlQueryParamSet2, new C84803wu(C31551Eoc.class, "UserUnsaveURLMutation", null, "input", "fbandroid", -1901701370, 384, 1877610981L, 1877610981L, false, true));
            C1OB c1obA022 = C1O9.A02(fbUserSessionA04);
            AbstractC93734aB.A1N(c99824lLA0C2, 733750427456535L);
            listenableFutureA04 = c1obA022.A04(c99824lLA0C2);
            i = 4;
        }
        C1E6.A0E(new REE(interfaceC55810Rq4, c34325GIg, i), listenableFutureA04, C18N.A14(c34325GIg.A01));
    }
}
