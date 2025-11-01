package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerPageTargetData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(88);
    public int A00;
    public int A01;
    public AdsAnimatorConfiguration A02;
    public ComposerCallToAction A03;
    public ComposerGetBookingsThirdPartyData A04;
    public ComposerLocalAlertData A05;
    public ComposerLocation A06;
    public ComposerPostToInstagramData A07;
    public MusicStickerEligibility A08;
    public PagesComposerMigrationConfig A09;
    public ImmutableList A0A;
    public ImmutableList A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public boolean A0k;
    public boolean A0l;
    public boolean A0m;
    public boolean A0n;
    public boolean A0o;
    public boolean A0p;
    public boolean A0q;
    public boolean A0r;
    public boolean A0s;
    public boolean A0t;
    public boolean A0u;
    public boolean A0v;
    public boolean A0w;
    public boolean A0x;
    public boolean A0y;
    public boolean A0z;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x008b A[Catch: Exception -> 0x0451, TryCatch #0 {Exception -> 0x0451, blocks: (B:3:0x0074, B:5:0x007e, B:6:0x0088, B:7:0x008b, B:11:0x0098, B:13:0x00a0, B:14:0x00a5, B:16:0x00ad, B:17:0x00b2, B:19:0x00ba, B:20:0x00bf, B:22:0x00c7, B:23:0x00cc, B:25:0x00d4, B:26:0x00d9, B:28:0x00e1, B:29:0x00e6, B:31:0x00ee, B:32:0x00fa, B:34:0x0102, B:35:0x0107, B:37:0x010f, B:38:0x0115, B:40:0x011d, B:41:0x0128, B:43:0x0130, B:44:0x0136, B:46:0x013e, B:47:0x0144, B:49:0x014c, B:50:0x0152, B:52:0x015a, B:53:0x0164, B:55:0x016c, B:56:0x0176, B:58:0x017e, B:59:0x0189, B:61:0x0191, B:62:0x0197, B:64:0x019f, B:65:0x01a9, B:67:0x01b1, B:68:0x01bb, B:70:0x01c3, B:71:0x01c9, B:73:0x01d1, B:74:0x01d7, B:76:0x01df, B:77:0x01e9, B:79:0x01f1, B:80:0x01f7, B:82:0x01ff, B:83:0x0205, B:85:0x020d, B:86:0x0213, B:88:0x021b, B:89:0x0221, B:91:0x0229, B:92:0x022f, B:94:0x0237, B:95:0x023d, B:97:0x0245, B:98:0x024b, B:100:0x0253, B:101:0x0259, B:103:0x0261, B:104:0x026b, B:106:0x0273, B:107:0x0279, B:109:0x0281, B:110:0x0287, B:112:0x028f, B:113:0x0295, B:115:0x029d, B:116:0x02a3, B:118:0x02ab, B:119:0x02b1, B:121:0x02b9, B:122:0x02bf, B:124:0x02c7, B:125:0x02cd, B:127:0x02d5, B:128:0x02db, B:130:0x02e3, B:131:0x02e9, B:133:0x02f1, B:134:0x02f7, B:136:0x02ff, B:137:0x0305, B:139:0x030d, B:140:0x0313, B:142:0x031b, B:143:0x0321, B:145:0x0329, B:146:0x0333, B:148:0x033b, B:149:0x0348, B:151:0x0350, B:152:0x035b, B:154:0x0363, B:155:0x0369, B:157:0x0371, B:158:0x0377, B:160:0x037f, B:161:0x0385, B:163:0x038d, B:164:0x0393, B:166:0x039b, B:167:0x03a1, B:169:0x03a9, B:170:0x03af, B:172:0x03b7, B:173:0x03bd, B:175:0x03c5, B:176:0x03cb, B:178:0x03d3, B:179:0x03d9, B:181:0x03e1, B:182:0x03e7, B:184:0x03ef, B:185:0x03f5, B:187:0x03fd, B:188:0x0403, B:190:0x040b, B:191:0x0411, B:193:0x0419, B:194:0x0423, B:196:0x042b, B:8:0x008e), top: B:202:0x0074 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            AdsAnimatorConfiguration adsAnimatorConfiguration = null;
            boolean zA1S = false;
            int iA1y = 0;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            ImmutableList immutableListA0X = null;
            ComposerGetBookingsThirdPartyData composerGetBookingsThirdPartyData = null;
            String strA04 = null;
            String strA042 = null;
            boolean zA1S4 = false;
            boolean zA1S5 = false;
            boolean zA1S6 = false;
            boolean zA1S7 = false;
            boolean zA1S8 = false;
            boolean zA1S9 = false;
            boolean zA1S10 = false;
            boolean zA1S11 = false;
            boolean zA1S12 = false;
            boolean zA1S13 = false;
            boolean zA1S14 = false;
            boolean zA1S15 = false;
            boolean zA1S16 = false;
            boolean zA1S17 = false;
            boolean zA1S18 = false;
            ComposerLocalAlertData composerLocalAlertData = null;
            MusicStickerEligibility musicStickerEligibility = null;
            String strA043 = null;
            ComposerCallToAction composerCallToAction = null;
            ComposerLocation composerLocation = null;
            PagesComposerMigrationConfig pagesComposerMigrationConfig = null;
            ComposerPostToInstagramData composerPostToInstagramData = null;
            int iA1y2 = 0;
            boolean zA1S19 = false;
            boolean zA1S20 = false;
            boolean zA1S21 = false;
            boolean zA1S22 = false;
            boolean zA1S23 = false;
            boolean zA1S24 = false;
            boolean zA1S25 = false;
            boolean zA1S26 = false;
            boolean zA1S27 = false;
            boolean zA1S28 = false;
            boolean zA1S29 = false;
            boolean zA1S30 = false;
            boolean zA1S31 = false;
            boolean zA1S32 = false;
            boolean zA1S33 = false;
            boolean zA1S34 = false;
            boolean zA1S35 = false;
            boolean zA1S36 = false;
            boolean zA1S37 = false;
            boolean zA1S38 = false;
            boolean zA1S39 = false;
            boolean zA1S40 = false;
            boolean zA1S41 = false;
            boolean zA1S42 = false;
            String strA044 = null;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            String strA045 = "";
            String strA046 = "";
            String strA047 = "";
            String strA048 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -2103680966:
                                if (!strA1q.equals("is_page_unpublished")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    zA1S16 = abstractC78133k5.A1S();
                                    break;
                                }
                            case -2038532996:
                                if (strA1q.equals("post_to_instagram_data")) {
                                    composerPostToInstagramData = (ComposerPostToInstagramData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerPostToInstagramData.class);
                                    break;
                                }
                                break;
                            case -1881716272:
                                if (strA1q.equals("cover_photo_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1852758697:
                                if (strA1q.equals("has_taggable_products")) {
                                    zA1S7 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1852738870:
                                if (strA1q.equals("should_show_add_yours_sticker")) {
                                    zA1S20 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1794049029:
                                if (strA1q.equals("has_connected_whatsapp_number")) {
                                    zA1S6 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1776002775:
                                if (strA1q.equals("is_fan_funding_creator")) {
                                    zA1S10 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1733491888:
                                if (strA1q.equals("show_c_t_a_in_u_e_g")) {
                                    zA1S32 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1637619332:
                                if (strA1q.equals("show_boost_new_content")) {
                                    zA1S30 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1220288242:
                                if (strA1q.equals("show_groups_for_page")) {
                                    zA1S36 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1204043356:
                                if (strA1q.equals("is_boost_below_g4p")) {
                                    zA1S9 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1121567575:
                                if (strA1q.equals("should_show_video_title_input")) {
                                    zA1S29 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1047261372:
                                if (strA1q.equals("show_get_bookings_third_party_sprout")) {
                                    zA1S34 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -970685605:
                                if (strA1q.equals("show_create_offer")) {
                                    zA1S33 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -970545602:
                                if (strA1q.equals("show_boost_post")) {
                                    zA1S31 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -967716448:
                                if (strA1q.equals("entry_point_session_id")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA045, "entryPointSessionId");
                                    break;
                                }
                                break;
                            case -916000064:
                                if (strA1q.equals("composer_page_share_sheet_configs")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, ComposerPageShareSheetConfig.class);
                                    C2N6.A07(immutableListM410of, "composerPageShareSheetConfigs");
                                    break;
                                }
                                break;
                            case -900542975:
                                if (strA1q.equals("local_alert_data")) {
                                    composerLocalAlertData = (ComposerLocalAlertData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerLocalAlertData.class);
                                    break;
                                }
                                break;
                            case -824710109:
                                if (strA1q.equals("is_page_verified")) {
                                    zA1S17 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -817047139:
                                if (strA1q.equals("can_viewer_add_fundraiser_for_story_from_composer")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -787890733:
                                if (strA1q.equals("is_opted_in_sponsored_living_room")) {
                                    zA1S15 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -731748008:
                                if (strA1q.equals("can_viewer_post_collectibles")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -730358380:
                                if (strA1q.equals("sticky_cta_already_added")) {
                                    zA1S42 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -653023676:
                                if (strA1q.equals("page_address")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -627995241:
                                if (strA1q.equals("enable_draft_save")) {
                                    zA1S4 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -605515273:
                                if (strA1q.equals("has_upcoming_events")) {
                                    zA1S8 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -452875325:
                                if (strA1q.equals("is_get_gift_card_purchases_supported")) {
                                    zA1S11 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -300511828:
                                if (strA1q.equals("should_show_get_subscribers_sprout")) {
                                    zA1S25 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -282067502:
                                if (strA1q.equals("share_sheet_revamp_ui_style_param")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -169446781:
                                if (strA1q.equals("should_show_jobs_feature")) {
                                    zA1S26 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -59235033:
                                if (strA1q.equals("enable_stories_for_link_post")) {
                                    zA1S5 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 55893861:
                                if (strA1q.equals("page_location")) {
                                    composerLocation = (ComposerLocation) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerLocation.class);
                                    break;
                                }
                                break;
                            case 118243697:
                                if (strA1q.equals("call_to_action_experiment_param")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 127754791:
                                if (strA1q.equals("is_in_messenger_core_country")) {
                                    zA1S12 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 178636434:
                                if (strA1q.equals("show_local_alert_sprout")) {
                                    zA1S38 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 202150413:
                                if (strA1q.equals("should_show_non_story_share_sheet")) {
                                    zA1S27 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 296618279:
                                if (strA1q.equals("should_show_comment_sticker")) {
                                    zA1S21 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 310495558:
                                if (strA1q.equals("autozoom_cta_photo")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 364564992:
                                if (strA1q.equals("show_share_to_story_with_large_page")) {
                                    zA1S41 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 369612648:
                                if (strA1q.equals("should_show_support_now_sprout")) {
                                    zA1S28 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 374787697:
                                if (strA1q.equals("music_sticker_eligibility")) {
                                    musicStickerEligibility = (MusicStickerEligibility) AbstractC39481nm.A03(abstractC78133k5, c4mv, MusicStickerEligibility.class);
                                    break;
                                }
                                break;
                            case 434887853:
                                if (strA1q.equals("should_show_custom_brand_sticker")) {
                                    zA1S23 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 454345456:
                                if (strA1q.equals("show_instagram_cross_posting_for_page")) {
                                    zA1S37 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 658285336:
                                if (strA1q.equals("composer_get_bookings_third_party_data")) {
                                    composerGetBookingsThirdPartyData = (ComposerGetBookingsThirdPartyData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerGetBookingsThirdPartyData.class);
                                    break;
                                }
                                break;
                            case 660107789:
                                if (strA1q.equals("ads_animator_configuration")) {
                                    adsAnimatorConfiguration = (AdsAnimatorConfiguration) AbstractC39481nm.A03(abstractC78133k5, c4mv, AdsAnimatorConfiguration.class);
                                    break;
                                }
                                break;
                            case 749243403:
                                if (strA1q.equals("should_disable_slideshow")) {
                                    zA1S19 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 883692091:
                                if (strA1q.equals("page_name")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA046, "pageName");
                                    break;
                                }
                                break;
                            case 914329481:
                                if (strA1q.equals("page_call_to_action")) {
                                    composerCallToAction = (ComposerCallToAction) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerCallToAction.class);
                                    break;
                                }
                                break;
                            case 990308695:
                                if (strA1q.equals("pages_composer_migration_config")) {
                                    pagesComposerMigrationConfig = (PagesComposerMigrationConfig) AbstractC39481nm.A03(abstractC78133k5, c4mv, PagesComposerMigrationConfig.class);
                                    break;
                                }
                                break;
                            case 995477283:
                                if (strA1q.equals("should_show_get_messages_inline_sprout_in_collapsed_state")) {
                                    zA1S24 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1128074215:
                                if (strA1q.equals("show_get_quote_sprout")) {
                                    zA1S35 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1224335515:
                                if (strA1q.equals("website")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1299055348:
                                if (strA1q.equals("page_profile_pic_url")) {
                                    strA048 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA048, "pageProfilePicUrl");
                                    break;
                                }
                                break;
                            case 1414351853:
                                if (strA1q.equals("is_volunteering_sprout_enabled")) {
                                    zA1S18 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1447613408:
                                if (strA1q.equals("show_page_party_sprout")) {
                                    zA1S40 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1685990122:
                                if (strA1q.equals("page_phone_number")) {
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA047, "pagePhoneNumber");
                                    break;
                                }
                                break;
                            case 1726257654:
                                if (strA1q.equals("is_opted_in_sponsor_tags")) {
                                    zA1S14 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1796349783:
                                if (strA1q.equals("cover_photo_uri")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1870735991:
                                if (strA1q.equals("show_page_awesome_text")) {
                                    zA1S39 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1909244103:
                                if (strA1q.equals("category_names")) {
                                    immutableListA0X = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1993609111:
                                if (strA1q.equals("is_marketplace_vehicle_sprout_enabled")) {
                                    zA1S13 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 2100140164:
                                if (strA1q.equals("should_show_contribution_sticker")) {
                                    zA1S22 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerPageTargetData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new ComposerPageTargetData(adsAnimatorConfiguration, composerCallToAction, composerGetBookingsThirdPartyData, composerLocalAlertData, composerLocation, composerPostToInstagramData, musicStickerEligibility, pagesComposerMigrationConfig, immutableListA0X, immutableListM410of, strA04, strA042, strA045, strA043, strA046, strA047, strA048, strA044, iA1y, iA1y2, zA1S, zA1S2, zA1S3, zA1S4, zA1S5, zA1S6, zA1S7, zA1S8, zA1S9, zA1S10, zA1S11, zA1S12, zA1S13, zA1S14, zA1S15, zA1S16, zA1S17, zA1S18, zA1S19, zA1S20, zA1S21, zA1S22, zA1S23, zA1S24, zA1S25, zA1S26, zA1S27, zA1S28, zA1S29, zA1S30, zA1S31, zA1S32, zA1S33, zA1S34, zA1S35, zA1S36, zA1S37, zA1S38, zA1S39, zA1S40, zA1S41, zA1S42);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerPageTargetData composerPageTargetData = (ComposerPageTargetData) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerPageTargetData.A02, "ads_animator_configuration");
            boolean z = composerPageTargetData.A0K;
            c4mk.A16("autozoom_cta_photo");
            c4mk.A1D(z);
            int i = composerPageTargetData.A00;
            c4mk.A16("call_to_action_experiment_param");
            c4mk.A0q(i);
            boolean z2 = composerPageTargetData.A0L;
            c4mk.A16("can_viewer_add_fundraiser_for_story_from_composer");
            c4mk.A1D(z2);
            boolean z3 = composerPageTargetData.A0M;
            c4mk.A16("can_viewer_post_collectibles");
            c4mk.A1D(z3);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "category_names", composerPageTargetData.A0A);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerPageTargetData.A04, "composer_get_bookings_third_party_data");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "composer_page_share_sheet_configs", composerPageTargetData.A0B);
            AbstractC39481nm.A0E(c4mk, "cover_photo_id", composerPageTargetData.A0C);
            AbstractC39481nm.A0E(c4mk, "cover_photo_uri", composerPageTargetData.A0D);
            boolean z4 = composerPageTargetData.A0N;
            c4mk.A16("enable_draft_save");
            c4mk.A1D(z4);
            boolean z5 = composerPageTargetData.A0O;
            c4mk.A16("enable_stories_for_link_post");
            c4mk.A1D(z5);
            AbstractC39481nm.A0E(c4mk, "entry_point_session_id", composerPageTargetData.A0E);
            boolean z6 = composerPageTargetData.A0P;
            c4mk.A16("has_connected_whatsapp_number");
            c4mk.A1D(z6);
            boolean z7 = composerPageTargetData.A0Q;
            c4mk.A16("has_taggable_products");
            c4mk.A1D(z7);
            boolean z8 = composerPageTargetData.A0R;
            c4mk.A16("has_upcoming_events");
            c4mk.A1D(z8);
            boolean z9 = composerPageTargetData.A0S;
            c4mk.A16("is_boost_below_g4p");
            c4mk.A1D(z9);
            boolean z10 = composerPageTargetData.A0T;
            c4mk.A16("is_fan_funding_creator");
            c4mk.A1D(z10);
            boolean z11 = composerPageTargetData.A0U;
            c4mk.A16("is_get_gift_card_purchases_supported");
            c4mk.A1D(z11);
            boolean z12 = composerPageTargetData.A0V;
            c4mk.A16("is_in_messenger_core_country");
            c4mk.A1D(z12);
            boolean z13 = composerPageTargetData.A0W;
            c4mk.A16("is_marketplace_vehicle_sprout_enabled");
            c4mk.A1D(z13);
            boolean z14 = composerPageTargetData.A0X;
            c4mk.A16("is_opted_in_sponsor_tags");
            c4mk.A1D(z14);
            boolean z15 = composerPageTargetData.A0Y;
            c4mk.A16("is_opted_in_sponsored_living_room");
            c4mk.A1D(z15);
            boolean z16 = composerPageTargetData.A0Z;
            c4mk.A16("is_page_unpublished");
            c4mk.A1D(z16);
            boolean z17 = composerPageTargetData.A0a;
            c4mk.A16("is_page_verified");
            c4mk.A1D(z17);
            boolean z18 = composerPageTargetData.A0b;
            c4mk.A16("is_volunteering_sprout_enabled");
            c4mk.A1D(z18);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerPageTargetData.A05, "local_alert_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerPageTargetData.A08, "music_sticker_eligibility");
            AbstractC39481nm.A0E(c4mk, "page_address", composerPageTargetData.A0F);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerPageTargetData.A03, "page_call_to_action");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerPageTargetData.A06, "page_location");
            AbstractC39481nm.A0E(c4mk, "page_name", composerPageTargetData.A0G);
            AbstractC39481nm.A0E(c4mk, "page_phone_number", composerPageTargetData.A0H);
            AbstractC39481nm.A0E(c4mk, "page_profile_pic_url", composerPageTargetData.A0I);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerPageTargetData.A09, "pages_composer_migration_config");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerPageTargetData.A07, "post_to_instagram_data");
            int i2 = composerPageTargetData.A01;
            c4mk.A16("share_sheet_revamp_ui_style_param");
            c4mk.A0q(i2);
            boolean z19 = composerPageTargetData.A0c;
            c4mk.A16("should_disable_slideshow");
            c4mk.A1D(z19);
            boolean z20 = composerPageTargetData.A0d;
            c4mk.A16("should_show_add_yours_sticker");
            c4mk.A1D(z20);
            boolean z21 = composerPageTargetData.A0e;
            c4mk.A16("should_show_comment_sticker");
            c4mk.A1D(z21);
            boolean z22 = composerPageTargetData.A0f;
            c4mk.A16("should_show_contribution_sticker");
            c4mk.A1D(z22);
            boolean z23 = composerPageTargetData.A0g;
            c4mk.A16("should_show_custom_brand_sticker");
            c4mk.A1D(z23);
            boolean z24 = composerPageTargetData.A0h;
            c4mk.A16("should_show_get_messages_inline_sprout_in_collapsed_state");
            c4mk.A1D(z24);
            boolean z25 = composerPageTargetData.A0i;
            c4mk.A16("should_show_get_subscribers_sprout");
            c4mk.A1D(z25);
            boolean z26 = composerPageTargetData.A0j;
            c4mk.A16("should_show_jobs_feature");
            c4mk.A1D(z26);
            boolean z27 = composerPageTargetData.A0k;
            c4mk.A16("should_show_non_story_share_sheet");
            c4mk.A1D(z27);
            boolean z28 = composerPageTargetData.A0l;
            c4mk.A16("should_show_support_now_sprout");
            c4mk.A1D(z28);
            boolean z29 = composerPageTargetData.A0m;
            c4mk.A16("should_show_video_title_input");
            c4mk.A1D(z29);
            boolean z30 = composerPageTargetData.A0n;
            c4mk.A16("show_boost_new_content");
            c4mk.A1D(z30);
            boolean z31 = composerPageTargetData.A0o;
            c4mk.A16("show_boost_post");
            c4mk.A1D(z31);
            boolean z32 = composerPageTargetData.A0p;
            c4mk.A16("show_c_t_a_in_u_e_g");
            c4mk.A1D(z32);
            boolean z33 = composerPageTargetData.A0q;
            c4mk.A16("show_create_offer");
            c4mk.A1D(z33);
            boolean z34 = composerPageTargetData.A0r;
            c4mk.A16("show_get_bookings_third_party_sprout");
            c4mk.A1D(z34);
            boolean z35 = composerPageTargetData.A0s;
            c4mk.A16("show_get_quote_sprout");
            c4mk.A1D(z35);
            boolean z36 = composerPageTargetData.A0t;
            c4mk.A16("show_groups_for_page");
            c4mk.A1D(z36);
            boolean z37 = composerPageTargetData.A0u;
            c4mk.A16("show_instagram_cross_posting_for_page");
            c4mk.A1D(z37);
            boolean z38 = composerPageTargetData.A0v;
            c4mk.A16("show_local_alert_sprout");
            c4mk.A1D(z38);
            boolean z39 = composerPageTargetData.A0w;
            c4mk.A16("show_page_awesome_text");
            c4mk.A1D(z39);
            boolean z40 = composerPageTargetData.A0x;
            c4mk.A16("show_page_party_sprout");
            c4mk.A1D(z40);
            boolean z41 = composerPageTargetData.A0y;
            c4mk.A16("show_share_to_story_with_large_page");
            c4mk.A1D(z41);
            boolean z42 = composerPageTargetData.A0z;
            c4mk.A16("sticky_cta_already_added");
            c4mk.A1D(z42);
            AbstractC39481nm.A0E(c4mk, "website", composerPageTargetData.A0J);
            c4mk.A0j();
        }
    }

    public ComposerPageTargetData(AdsAnimatorConfiguration adsAnimatorConfiguration, ComposerCallToAction composerCallToAction, ComposerGetBookingsThirdPartyData composerGetBookingsThirdPartyData, ComposerLocalAlertData composerLocalAlertData, ComposerLocation composerLocation, ComposerPostToInstagramData composerPostToInstagramData, MusicStickerEligibility musicStickerEligibility, PagesComposerMigrationConfig pagesComposerMigrationConfig, ImmutableList immutableList, ImmutableList immutableList2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, boolean z23, boolean z24, boolean z25, boolean z26, boolean z27, boolean z28, boolean z29, boolean z30, boolean z31, boolean z32, boolean z33, boolean z34, boolean z35, boolean z36, boolean z37, boolean z38, boolean z39, boolean z40, boolean z41, boolean z42) {
        this.A02 = adsAnimatorConfiguration;
        this.A0K = z;
        this.A00 = i;
        this.A0L = z2;
        this.A0M = z3;
        this.A0A = immutableList;
        this.A04 = composerGetBookingsThirdPartyData;
        C2N6.A07(immutableList2, "composerPageShareSheetConfigs");
        this.A0B = immutableList2;
        this.A0C = str;
        this.A0D = str2;
        this.A0N = z4;
        this.A0O = z5;
        C2N6.A07(str3, "entryPointSessionId");
        this.A0E = str3;
        this.A0P = z6;
        this.A0Q = z7;
        this.A0R = z8;
        this.A0S = z9;
        this.A0T = z10;
        this.A0U = z11;
        this.A0V = z12;
        this.A0W = z13;
        this.A0X = z14;
        this.A0Y = z15;
        this.A0Z = z16;
        this.A0a = z17;
        this.A0b = z18;
        this.A05 = composerLocalAlertData;
        this.A08 = musicStickerEligibility;
        this.A0F = str4;
        this.A03 = composerCallToAction;
        this.A06 = composerLocation;
        C2N6.A07(str5, "pageName");
        this.A0G = str5;
        C2N6.A07(str6, "pagePhoneNumber");
        this.A0H = str6;
        C2N6.A07(str7, "pageProfilePicUrl");
        this.A0I = str7;
        this.A09 = pagesComposerMigrationConfig;
        this.A07 = composerPostToInstagramData;
        this.A01 = i2;
        this.A0c = z19;
        this.A0d = z20;
        this.A0e = z21;
        this.A0f = z22;
        this.A0g = z23;
        this.A0h = z24;
        this.A0i = z25;
        this.A0j = z26;
        this.A0k = z27;
        this.A0l = z28;
        this.A0m = z29;
        this.A0n = z30;
        this.A0o = z31;
        this.A0p = z32;
        this.A0q = z33;
        this.A0r = z34;
        this.A0s = z35;
        this.A0t = z36;
        this.A0u = z37;
        this.A0v = z38;
        this.A0w = z39;
        this.A0x = z40;
        this.A0y = z41;
        this.A0z = z42;
        this.A0J = str8;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerPageTargetData) {
                ComposerPageTargetData composerPageTargetData = (ComposerPageTargetData) obj;
                if (!C24750yX.areEqual(this.A02, composerPageTargetData.A02) || this.A0K != composerPageTargetData.A0K || this.A00 != composerPageTargetData.A00 || this.A0L != composerPageTargetData.A0L || this.A0M != composerPageTargetData.A0M || !C24750yX.areEqual(this.A0A, composerPageTargetData.A0A) || !C24750yX.areEqual(this.A04, composerPageTargetData.A04) || !C24750yX.areEqual(this.A0B, composerPageTargetData.A0B) || !C24750yX.areEqual(this.A0C, composerPageTargetData.A0C) || !C24750yX.areEqual(this.A0D, composerPageTargetData.A0D) || this.A0N != composerPageTargetData.A0N || this.A0O != composerPageTargetData.A0O || !C24750yX.areEqual(this.A0E, composerPageTargetData.A0E) || this.A0P != composerPageTargetData.A0P || this.A0Q != composerPageTargetData.A0Q || this.A0R != composerPageTargetData.A0R || this.A0S != composerPageTargetData.A0S || this.A0T != composerPageTargetData.A0T || this.A0U != composerPageTargetData.A0U || this.A0V != composerPageTargetData.A0V || this.A0W != composerPageTargetData.A0W || this.A0X != composerPageTargetData.A0X || this.A0Y != composerPageTargetData.A0Y || this.A0Z != composerPageTargetData.A0Z || this.A0a != composerPageTargetData.A0a || this.A0b != composerPageTargetData.A0b || !C24750yX.areEqual(this.A05, composerPageTargetData.A05) || !C24750yX.areEqual(this.A08, composerPageTargetData.A08) || !C24750yX.areEqual(this.A0F, composerPageTargetData.A0F) || !C24750yX.areEqual(this.A03, composerPageTargetData.A03) || !C24750yX.areEqual(this.A06, composerPageTargetData.A06) || !C24750yX.areEqual(this.A0G, composerPageTargetData.A0G) || !C24750yX.areEqual(this.A0H, composerPageTargetData.A0H) || !C24750yX.areEqual(this.A0I, composerPageTargetData.A0I) || !C24750yX.areEqual(this.A09, composerPageTargetData.A09) || !C24750yX.areEqual(this.A07, composerPageTargetData.A07) || this.A01 != composerPageTargetData.A01 || this.A0c != composerPageTargetData.A0c || this.A0d != composerPageTargetData.A0d || this.A0e != composerPageTargetData.A0e || this.A0f != composerPageTargetData.A0f || this.A0g != composerPageTargetData.A0g || this.A0h != composerPageTargetData.A0h || this.A0i != composerPageTargetData.A0i || this.A0j != composerPageTargetData.A0j || this.A0k != composerPageTargetData.A0k || this.A0l != composerPageTargetData.A0l || this.A0m != composerPageTargetData.A0m || this.A0n != composerPageTargetData.A0n || this.A0o != composerPageTargetData.A0o || this.A0p != composerPageTargetData.A0p || this.A0q != composerPageTargetData.A0q || this.A0r != composerPageTargetData.A0r || this.A0s != composerPageTargetData.A0s || this.A0t != composerPageTargetData.A0t || this.A0u != composerPageTargetData.A0u || this.A0v != composerPageTargetData.A0v || this.A0w != composerPageTargetData.A0w || this.A0x != composerPageTargetData.A0x || this.A0y != composerPageTargetData.A0y || this.A0z != composerPageTargetData.A0z || !C24750yX.areEqual(this.A0J, composerPageTargetData.A0J)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0J, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02((C2N6.A04(this.A07, C2N6.A04(this.A09, C2N6.A04(this.A0I, C2N6.A04(this.A0H, C2N6.A04(this.A0G, C2N6.A04(this.A06, C2N6.A04(this.A03, C2N6.A04(this.A0F, C2N6.A04(this.A08, C2N6.A04(this.A05, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A0E, C2N6.A02(C2N6.A02(C2N6.A04(this.A0D, C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A04(this.A04, C2N6.A04(this.A0A, C2N6.A02(C2N6.A02((C2N6.A02(C2N6.A03(this.A02), this.A0K) * 31) + this.A00, this.A0L), this.A0M)))))), this.A0N), this.A0O)), this.A0P), this.A0Q), this.A0R), this.A0S), this.A0T), this.A0U), this.A0V), this.A0W), this.A0X), this.A0Y), this.A0Z), this.A0a), this.A0b))))))))))) * 31) + this.A01, this.A0c), this.A0d), this.A0e), this.A0f), this.A0g), this.A0h), this.A0i), this.A0j), this.A0k), this.A0l), this.A0m), this.A0n), this.A0o), this.A0p), this.A0q), this.A0r), this.A0s), this.A0t), this.A0u), this.A0v), this.A0w), this.A0x), this.A0y), this.A0z));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0w(parcel, this.A02, i);
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeInt(this.A0M ? 1 : 0);
        ImmutableList immutableList = this.A0A;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                C18O.A0z(parcel, c4ggA16);
            }
        }
        C18P.A0w(parcel, this.A04, i);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A0B);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((ComposerPageShareSheetConfig) c4ggA0a.next(), i);
        }
        C18P.A10(parcel, this.A0C);
        C18P.A10(parcel, this.A0D);
        parcel.writeInt(this.A0N ? 1 : 0);
        parcel.writeInt(this.A0O ? 1 : 0);
        parcel.writeString(this.A0E);
        parcel.writeInt(this.A0P ? 1 : 0);
        parcel.writeInt(this.A0Q ? 1 : 0);
        parcel.writeInt(this.A0R ? 1 : 0);
        parcel.writeInt(this.A0S ? 1 : 0);
        parcel.writeInt(this.A0T ? 1 : 0);
        parcel.writeInt(this.A0U ? 1 : 0);
        parcel.writeInt(this.A0V ? 1 : 0);
        parcel.writeInt(this.A0W ? 1 : 0);
        parcel.writeInt(this.A0X ? 1 : 0);
        parcel.writeInt(this.A0Y ? 1 : 0);
        parcel.writeInt(this.A0Z ? 1 : 0);
        parcel.writeInt(this.A0a ? 1 : 0);
        parcel.writeInt(this.A0b ? 1 : 0);
        C18P.A0w(parcel, this.A05, i);
        C18P.A0w(parcel, this.A08, i);
        C18P.A10(parcel, this.A0F);
        C18P.A0w(parcel, this.A03, i);
        C18P.A0w(parcel, this.A06, i);
        parcel.writeString(this.A0G);
        parcel.writeString(this.A0H);
        parcel.writeString(this.A0I);
        C18P.A0w(parcel, this.A09, i);
        C18P.A0w(parcel, this.A07, i);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A0c ? 1 : 0);
        parcel.writeInt(this.A0d ? 1 : 0);
        parcel.writeInt(this.A0e ? 1 : 0);
        parcel.writeInt(this.A0f ? 1 : 0);
        parcel.writeInt(this.A0g ? 1 : 0);
        parcel.writeInt(this.A0h ? 1 : 0);
        parcel.writeInt(this.A0i ? 1 : 0);
        parcel.writeInt(this.A0j ? 1 : 0);
        parcel.writeInt(this.A0k ? 1 : 0);
        parcel.writeInt(this.A0l ? 1 : 0);
        parcel.writeInt(this.A0m ? 1 : 0);
        parcel.writeInt(this.A0n ? 1 : 0);
        parcel.writeInt(this.A0o ? 1 : 0);
        parcel.writeInt(this.A0p ? 1 : 0);
        parcel.writeInt(this.A0q ? 1 : 0);
        parcel.writeInt(this.A0r ? 1 : 0);
        parcel.writeInt(this.A0s ? 1 : 0);
        parcel.writeInt(this.A0t ? 1 : 0);
        parcel.writeInt(this.A0u ? 1 : 0);
        parcel.writeInt(this.A0v ? 1 : 0);
        parcel.writeInt(this.A0w ? 1 : 0);
        parcel.writeInt(this.A0x ? 1 : 0);
        parcel.writeInt(this.A0y ? 1 : 0);
        parcel.writeInt(this.A0z ? 1 : 0);
        String str = this.A0J;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
