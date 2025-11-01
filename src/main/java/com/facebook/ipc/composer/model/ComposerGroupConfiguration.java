package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.graphql.model.GraphQLTextWithEntities;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC57470So1;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC32486FMe;
import p000X.EnumC39391nP;
import p000X.Lf3;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerGroupConfiguration implements Parcelable {
    public static volatile GraphQLTextWithEntities A0u;
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(59);
    public EnumC32486FMe A00;
    public Lf3 A01;
    public GraphQLTextWithEntities A02;
    public ComposerGroupAnonymousPostData A03;
    public ComposerGroupNicknameData A04;
    public ComposerGroupProfileSwitchToggleData A05;
    public ComposerGroupReshareData A06;
    public ImmutableList A07;
    public Integer A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public Set A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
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

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0080 A[Catch: Exception -> 0x048a, TryCatch #0 {Exception -> 0x048a, blocks: (B:3:0x0069, B:5:0x0073, B:6:0x007d, B:7:0x0080, B:11:0x008d, B:13:0x0095, B:14:0x009a, B:16:0x00a2, B:17:0x00a7, B:19:0x00af, B:20:0x00b4, B:22:0x00bc, B:23:0x00c5, B:25:0x00cd, B:26:0x00d2, B:28:0x00da, B:29:0x00df, B:31:0x00e7, B:32:0x00ec, B:34:0x00f4, B:35:0x00f9, B:37:0x0101, B:38:0x0107, B:40:0x010f, B:41:0x0115, B:43:0x011d, B:44:0x0123, B:46:0x012b, B:47:0x0131, B:49:0x0139, B:50:0x013f, B:52:0x0147, B:53:0x014d, B:55:0x0155, B:56:0x015b, B:58:0x0163, B:59:0x0169, B:61:0x0171, B:62:0x0177, B:64:0x017f, B:65:0x0185, B:67:0x018d, B:68:0x0193, B:70:0x019b, B:71:0x01a1, B:73:0x01a9, B:74:0x01af, B:76:0x01b7, B:77:0x01bd, B:79:0x01c5, B:80:0x01cb, B:82:0x01d3, B:83:0x01d9, B:85:0x01e1, B:86:0x01e7, B:88:0x01ef, B:89:0x01f5, B:91:0x01fd, B:92:0x0207, B:94:0x020f, B:95:0x0215, B:97:0x021d, B:98:0x0223, B:100:0x022b, B:101:0x0235, B:103:0x023d, B:104:0x0243, B:106:0x024b, B:107:0x0251, B:109:0x0259, B:110:0x026b, B:112:0x0273, B:113:0x0279, B:115:0x0281, B:116:0x0287, B:118:0x028f, B:119:0x0295, B:121:0x029d, B:122:0x02aa, B:124:0x02b2, B:125:0x02bc, B:127:0x02c4, B:128:0x02ca, B:130:0x02d2, B:131:0x02d8, B:133:0x02e0, B:134:0x02e6, B:136:0x02ee, B:137:0x02f4, B:139:0x02fc, B:140:0x0302, B:142:0x030a, B:143:0x0310, B:145:0x0318, B:146:0x0322, B:148:0x032a, B:149:0x0330, B:151:0x0338, B:152:0x033e, B:154:0x0346, B:155:0x034c, B:157:0x0354, B:158:0x035a, B:160:0x0362, B:161:0x0368, B:163:0x0370, B:164:0x0376, B:166:0x037e, B:167:0x0388, B:169:0x0390, B:170:0x0396, B:172:0x039e, B:173:0x03a4, B:175:0x03ac, B:8:0x0083), top: B:181:0x0069 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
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
            boolean zA1S19 = false;
            ComposerGroupAnonymousPostData composerGroupAnonymousPostData = null;
            ComposerGroupNicknameData composerGroupNicknameData = null;
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            ComposerGroupReshareData composerGroupReshareData = null;
            String strA044 = null;
            Integer numA0l = null;
            String strA045 = null;
            Lf3 lf3 = null;
            GraphQLTextWithEntities graphQLTextWithEntities = null;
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
            ComposerGroupProfileSwitchToggleData composerGroupProfileSwitchToggleData = null;
            boolean zA1S41 = false;
            EnumC32486FMe enumC32486FMe = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ImmutableList immutableListM410of = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -2140883584:
                                if (!strA1q.equals("is_eligible_for_r_m_s_bottomsheet")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    zA1S24 = abstractC78133k5.A1S();
                                    break;
                                }
                            case -2011608993:
                                if (strA1q.equals("group_reels_privacy_description")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1979851315:
                                if (strA1q.equals("allows_jobs_group_sprout")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1953894883:
                                if (strA1q.equals("groups_welcome_post_prefill_text")) {
                                    lf3 = (Lf3) AbstractC39481nm.A03(abstractC78133k5, c4mv, Lf3.class);
                                    break;
                                }
                                break;
                            case -1939790406:
                                if (strA1q.equals("is_looking_for_players_supported")) {
                                    zA1S32 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1822872755:
                                if (strA1q.equals("allows_branded_content_group_sprout")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1684726380:
                                if (strA1q.equals("is_attending_events_supported")) {
                                    zA1S21 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1613388033:
                                if (strA1q.equals("can_viewer_create_media_poll")) {
                                    zA1S9 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1559211287:
                                if (strA1q.equals("is_chat_creation_from_composer_enabled")) {
                                    zA1S22 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1544026004:
                                if (strA1q.equals("is_viewer_admin_of_initial_target_group")) {
                                    zA1S38 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1364890752:
                                if (strA1q.equals("profile_switch_toggle_data")) {
                                    composerGroupProfileSwitchToggleData = (ComposerGroupProfileSwitchToggleData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerGroupProfileSwitchToggleData.class);
                                    break;
                                }
                                break;
                            case -1318269058:
                                if (strA1q.equals("can_viewer_see_post_topic_pill")) {
                                    zA1S14 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1275647005:
                                if (strA1q.equals("is_poll_supported")) {
                                    zA1S34 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1058336183:
                                if (strA1q.equals("group_sfv_privacy_description")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -969021523:
                                if (strA1q.equals("can_viewer_see_topics_direct_onboarding_flow")) {
                                    zA1S18 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -935402115:
                                if (strA1q.equals("can_viewer_create_collaborative_prompts_without_exposure")) {
                                    zA1S7 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -881260642:
                                if (strA1q.equals("is_gif_supported")) {
                                    zA1S27 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -839270792:
                                if (strA1q.equals("composer_group_anonymous_post_data")) {
                                    composerGroupAnonymousPostData = (ComposerGroupAnonymousPostData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerGroupAnonymousPostData.class);
                                    break;
                                }
                                break;
                            case -814450628:
                                if (strA1q.equals("group_cross_posting_selected_groups")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, ComposerCrossPostingSelectedGroup.class);
                                    C2N6.A07(immutableListM410of, "groupCrossPostingSelectedGroups");
                                    break;
                                }
                                break;
                            case -803376944:
                                if (strA1q.equals("is_live_supported")) {
                                    zA1S31 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -657494413:
                                if (strA1q.equals("is_group_reels_supported")) {
                                    zA1S29 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -484435150:
                                if (strA1q.equals("is_welcome_to_group_post")) {
                                    zA1S40 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -409497272:
                                if (strA1q.equals("initial_text")) {
                                    graphQLTextWithEntities = (GraphQLTextWithEntities) AbstractC39481nm.A03(abstractC78133k5, c4mv, GraphQLTextWithEntities.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(graphQLTextWithEntities, "initialText", hashSetA0x);
                                    break;
                                }
                                break;
                            case -404516918:
                                if (strA1q.equals("is_video_meetup_supported")) {
                                    zA1S37 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -309255036:
                                if (strA1q.equals("group_reels_privacy_icon_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -293826180:
                                if (strA1q.equals("composer_group_nickname_data")) {
                                    composerGroupNicknameData = (ComposerGroupNicknameData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerGroupNicknameData.class);
                                    break;
                                }
                                break;
                            case -279698123:
                                if (strA1q.equals("can_viewer_see_post_title_sprout")) {
                                    zA1S13 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -200661091:
                                if (strA1q.equals("is_community_giving_creation_from_composer_enabled")) {
                                    zA1S23 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -163459011:
                                if (strA1q.equals("group_reshare_data")) {
                                    composerGroupReshareData = (ComposerGroupReshareData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerGroupReshareData.class);
                                    break;
                                }
                                break;
                            case -136086819:
                                if (strA1q.equals("can_viewer_cross_post")) {
                                    zA1S10 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 30430288:
                                if (strA1q.equals("is_music_group")) {
                                    zA1S33 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 74305733:
                                if (strA1q.equals("can_viewer_be_redirect_to_reels_composer")) {
                                    zA1S5 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 204595807:
                                if (strA1q.equals("can_viewer_see_profile_switch_toggle")) {
                                    zA1S15 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 267122605:
                                if (strA1q.equals("can_viewer_see_interruptive_rules_in_post_composer")) {
                                    zA1S12 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 276699759:
                                if (strA1q.equals("is_fundraiser_supported")) {
                                    zA1S26 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 478510365:
                                if (strA1q.equals("can_viewer_administer_topics")) {
                                    zA1S4 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 486175669:
                                if (strA1q.equals("can_viewer_create_event")) {
                                    zA1S8 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 804905093:
                                if (strA1q.equals("should_disable_file_upload_for_work")) {
                                    zA1S41 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 851848935:
                                if (strA1q.equals("groups_welcome_post_creation_entrypoint")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1039499581:
                                if (strA1q.equals("is_group_reels_remix_supported")) {
                                    zA1S28 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1096857057:
                                if (strA1q.equals("can_viewer_see_sell_something_sprout")) {
                                    zA1S17 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1107057581:
                                if (strA1q.equals("group_theme_color")) {
                                    numA0l = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1193377351:
                                if (strA1q.equals("allow_groups_scheduled_post")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1261415675:
                                if (strA1q.equals("group_reels_privacy_title")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1342886085:
                                if (strA1q.equals("is_a_i_rewrite_enabled")) {
                                    zA1S20 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1355021184:
                                if (strA1q.equals("can_viewer_create_collaborative_prompts")) {
                                    zA1S6 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1402423745:
                                if (strA1q.equals("is_thanks_group_post")) {
                                    zA1S36 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1447854994:
                                if (strA1q.equals("is_empty_casual_group")) {
                                    zA1S25 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1603966951:
                                if (strA1q.equals("can_viewer_share_music")) {
                                    zA1S19 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1643883349:
                                if (strA1q.equals("is_viewer_in_creation_unification_experiment")) {
                                    zA1S39 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1698580483:
                                if (strA1q.equals("is_group_reshare_pill_enabled")) {
                                    zA1S30 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1941332754:
                                if (strA1q.equals("visibility")) {
                                    enumC32486FMe = (EnumC32486FMe) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC32486FMe.class);
                                    break;
                                }
                                break;
                            case 2068408986:
                                if (strA1q.equals("can_viewer_see_group_post_suggestions")) {
                                    zA1S11 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 2072862529:
                                if (strA1q.equals("can_viewer_see_profile_switcher")) {
                                    zA1S16 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 2125131777:
                                if (strA1q.equals("is_product_tagging_in_groups_enabled")) {
                                    zA1S35 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerGroupConfiguration.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerGroupConfiguration composerGroupConfiguration = new ComposerGroupConfiguration();
            composerGroupConfiguration.A0F = zA1S;
            composerGroupConfiguration.A0G = zA1S2;
            composerGroupConfiguration.A0H = zA1S3;
            composerGroupConfiguration.A0I = zA1S4;
            composerGroupConfiguration.A0J = zA1S5;
            composerGroupConfiguration.A0K = zA1S6;
            composerGroupConfiguration.A0L = zA1S7;
            composerGroupConfiguration.A0M = zA1S8;
            composerGroupConfiguration.A0N = zA1S9;
            composerGroupConfiguration.A0O = zA1S10;
            composerGroupConfiguration.A0P = zA1S11;
            composerGroupConfiguration.A0Q = zA1S12;
            composerGroupConfiguration.A0R = zA1S13;
            composerGroupConfiguration.A0S = zA1S14;
            composerGroupConfiguration.A0T = zA1S15;
            composerGroupConfiguration.A0U = zA1S16;
            composerGroupConfiguration.A0V = zA1S17;
            composerGroupConfiguration.A0W = zA1S18;
            composerGroupConfiguration.A0X = zA1S19;
            composerGroupConfiguration.A03 = composerGroupAnonymousPostData;
            composerGroupConfiguration.A04 = composerGroupNicknameData;
            C2N6.A07(immutableListM410of, "groupCrossPostingSelectedGroups");
            composerGroupConfiguration.A07 = immutableListM410of;
            composerGroupConfiguration.A09 = strA04;
            composerGroupConfiguration.A0A = strA042;
            composerGroupConfiguration.A0B = strA043;
            composerGroupConfiguration.A06 = composerGroupReshareData;
            composerGroupConfiguration.A0C = strA044;
            composerGroupConfiguration.A08 = numA0l;
            composerGroupConfiguration.A0D = strA045;
            composerGroupConfiguration.A01 = lf3;
            composerGroupConfiguration.A02 = graphQLTextWithEntities;
            composerGroupConfiguration.A0Y = zA1S20;
            composerGroupConfiguration.A0Z = zA1S21;
            composerGroupConfiguration.A0a = zA1S22;
            composerGroupConfiguration.A0b = zA1S23;
            composerGroupConfiguration.A0c = zA1S24;
            composerGroupConfiguration.A0d = zA1S25;
            composerGroupConfiguration.A0e = zA1S26;
            composerGroupConfiguration.A0f = zA1S27;
            composerGroupConfiguration.A0g = zA1S28;
            composerGroupConfiguration.A0h = zA1S29;
            composerGroupConfiguration.A0i = zA1S30;
            composerGroupConfiguration.A0j = zA1S31;
            composerGroupConfiguration.A0k = zA1S32;
            composerGroupConfiguration.A0l = zA1S33;
            composerGroupConfiguration.A0m = zA1S34;
            composerGroupConfiguration.A0n = zA1S35;
            composerGroupConfiguration.A0o = zA1S36;
            composerGroupConfiguration.A0p = zA1S37;
            composerGroupConfiguration.A0q = zA1S38;
            composerGroupConfiguration.A0r = zA1S39;
            composerGroupConfiguration.A0s = zA1S40;
            composerGroupConfiguration.A05 = composerGroupProfileSwitchToggleData;
            composerGroupConfiguration.A0t = zA1S41;
            composerGroupConfiguration.A00 = enumC32486FMe;
            composerGroupConfiguration.A0E = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerGroupConfiguration;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerGroupConfiguration composerGroupConfiguration = (ComposerGroupConfiguration) obj;
            c4mk.A0m();
            boolean z = composerGroupConfiguration.A0F;
            c4mk.A16("allow_groups_scheduled_post");
            c4mk.A1D(z);
            boolean z2 = composerGroupConfiguration.A0G;
            c4mk.A16("allows_branded_content_group_sprout");
            c4mk.A1D(z2);
            boolean z3 = composerGroupConfiguration.A0H;
            c4mk.A16("allows_jobs_group_sprout");
            c4mk.A1D(z3);
            boolean z4 = composerGroupConfiguration.A0I;
            c4mk.A16("can_viewer_administer_topics");
            c4mk.A1D(z4);
            boolean z5 = composerGroupConfiguration.A0J;
            c4mk.A16("can_viewer_be_redirect_to_reels_composer");
            c4mk.A1D(z5);
            boolean z6 = composerGroupConfiguration.A0K;
            c4mk.A16("can_viewer_create_collaborative_prompts");
            c4mk.A1D(z6);
            boolean z7 = composerGroupConfiguration.A0L;
            c4mk.A16("can_viewer_create_collaborative_prompts_without_exposure");
            c4mk.A1D(z7);
            boolean z8 = composerGroupConfiguration.A0M;
            c4mk.A16("can_viewer_create_event");
            c4mk.A1D(z8);
            boolean z9 = composerGroupConfiguration.A0N;
            c4mk.A16("can_viewer_create_media_poll");
            c4mk.A1D(z9);
            boolean z10 = composerGroupConfiguration.A0O;
            c4mk.A16("can_viewer_cross_post");
            c4mk.A1D(z10);
            boolean z11 = composerGroupConfiguration.A0P;
            c4mk.A16("can_viewer_see_group_post_suggestions");
            c4mk.A1D(z11);
            boolean z12 = composerGroupConfiguration.A0Q;
            c4mk.A16("can_viewer_see_interruptive_rules_in_post_composer");
            c4mk.A1D(z12);
            boolean z13 = composerGroupConfiguration.A0R;
            c4mk.A16("can_viewer_see_post_title_sprout");
            c4mk.A1D(z13);
            boolean z14 = composerGroupConfiguration.A0S;
            c4mk.A16("can_viewer_see_post_topic_pill");
            c4mk.A1D(z14);
            boolean z15 = composerGroupConfiguration.A0T;
            c4mk.A16("can_viewer_see_profile_switch_toggle");
            c4mk.A1D(z15);
            boolean z16 = composerGroupConfiguration.A0U;
            c4mk.A16("can_viewer_see_profile_switcher");
            c4mk.A1D(z16);
            boolean z17 = composerGroupConfiguration.A0V;
            c4mk.A16("can_viewer_see_sell_something_sprout");
            c4mk.A1D(z17);
            boolean z18 = composerGroupConfiguration.A0W;
            c4mk.A16("can_viewer_see_topics_direct_onboarding_flow");
            c4mk.A1D(z18);
            boolean z19 = composerGroupConfiguration.A0X;
            c4mk.A16("can_viewer_share_music");
            c4mk.A1D(z19);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerGroupConfiguration.A03, "composer_group_anonymous_post_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerGroupConfiguration.A04, "composer_group_nickname_data");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "group_cross_posting_selected_groups", composerGroupConfiguration.A07);
            AbstractC39481nm.A0E(c4mk, "group_reels_privacy_description", composerGroupConfiguration.A09);
            AbstractC39481nm.A0E(c4mk, "group_reels_privacy_icon_id", composerGroupConfiguration.A0A);
            AbstractC39481nm.A0E(c4mk, "group_reels_privacy_title", composerGroupConfiguration.A0B);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerGroupConfiguration.A06, "group_reshare_data");
            AbstractC39481nm.A0E(c4mk, "group_sfv_privacy_description", composerGroupConfiguration.A0C);
            AbstractC39481nm.A0C(c4mk, composerGroupConfiguration.A08, "group_theme_color");
            AbstractC39481nm.A0E(c4mk, "groups_welcome_post_creation_entrypoint", composerGroupConfiguration.A0D);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerGroupConfiguration.A01, "groups_welcome_post_prefill_text");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerGroupConfiguration.A00(), "initial_text");
            boolean z20 = composerGroupConfiguration.A0Y;
            c4mk.A16("is_a_i_rewrite_enabled");
            c4mk.A1D(z20);
            boolean z21 = composerGroupConfiguration.A0Z;
            c4mk.A16("is_attending_events_supported");
            c4mk.A1D(z21);
            boolean z22 = composerGroupConfiguration.A0a;
            c4mk.A16("is_chat_creation_from_composer_enabled");
            c4mk.A1D(z22);
            boolean z23 = composerGroupConfiguration.A0b;
            c4mk.A16("is_community_giving_creation_from_composer_enabled");
            c4mk.A1D(z23);
            boolean z24 = composerGroupConfiguration.A0c;
            c4mk.A16("is_eligible_for_r_m_s_bottomsheet");
            c4mk.A1D(z24);
            boolean z25 = composerGroupConfiguration.A0d;
            c4mk.A16("is_empty_casual_group");
            c4mk.A1D(z25);
            boolean z26 = composerGroupConfiguration.A0e;
            c4mk.A16("is_fundraiser_supported");
            c4mk.A1D(z26);
            boolean z27 = composerGroupConfiguration.A0f;
            c4mk.A16("is_gif_supported");
            c4mk.A1D(z27);
            boolean z28 = composerGroupConfiguration.A0g;
            c4mk.A16("is_group_reels_remix_supported");
            c4mk.A1D(z28);
            boolean z29 = composerGroupConfiguration.A0h;
            c4mk.A16("is_group_reels_supported");
            c4mk.A1D(z29);
            boolean z30 = composerGroupConfiguration.A0i;
            c4mk.A16("is_group_reshare_pill_enabled");
            c4mk.A1D(z30);
            boolean z31 = composerGroupConfiguration.A0j;
            c4mk.A16("is_live_supported");
            c4mk.A1D(z31);
            boolean z32 = composerGroupConfiguration.A0k;
            c4mk.A16("is_looking_for_players_supported");
            c4mk.A1D(z32);
            boolean z33 = composerGroupConfiguration.A0l;
            c4mk.A16("is_music_group");
            c4mk.A1D(z33);
            boolean z34 = composerGroupConfiguration.A0m;
            c4mk.A16("is_poll_supported");
            c4mk.A1D(z34);
            boolean z35 = composerGroupConfiguration.A0n;
            c4mk.A16("is_product_tagging_in_groups_enabled");
            c4mk.A1D(z35);
            boolean z36 = composerGroupConfiguration.A0o;
            c4mk.A16("is_thanks_group_post");
            c4mk.A1D(z36);
            boolean z37 = composerGroupConfiguration.A0p;
            c4mk.A16("is_video_meetup_supported");
            c4mk.A1D(z37);
            boolean z38 = composerGroupConfiguration.A0q;
            c4mk.A16("is_viewer_admin_of_initial_target_group");
            c4mk.A1D(z38);
            boolean z39 = composerGroupConfiguration.A0r;
            c4mk.A16("is_viewer_in_creation_unification_experiment");
            c4mk.A1D(z39);
            boolean z40 = composerGroupConfiguration.A0s;
            c4mk.A16("is_welcome_to_group_post");
            c4mk.A1D(z40);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerGroupConfiguration.A05, "profile_switch_toggle_data");
            boolean z41 = composerGroupConfiguration.A0t;
            c4mk.A16("should_disable_file_upload_for_work");
            c4mk.A1D(z41);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerGroupConfiguration.A00, "visibility");
            c4mk.A0j();
        }
    }

    public GraphQLTextWithEntities A00() {
        if (this.A0E.contains("initialText")) {
            return this.A02;
        }
        if (A0u == null) {
            synchronized (this) {
                if (A0u == null) {
                    GraphQLTextWithEntities graphQLTextWithEntitiesA00 = AbstractC57470So1.A00("");
                    C24750yX.A0C(graphQLTextWithEntitiesA00);
                    A0u = graphQLTextWithEntitiesA00;
                }
            }
        }
        return A0u;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerGroupConfiguration) {
                ComposerGroupConfiguration composerGroupConfiguration = (ComposerGroupConfiguration) obj;
                if (this.A0F != composerGroupConfiguration.A0F || this.A0G != composerGroupConfiguration.A0G || this.A0H != composerGroupConfiguration.A0H || this.A0I != composerGroupConfiguration.A0I || this.A0J != composerGroupConfiguration.A0J || this.A0K != composerGroupConfiguration.A0K || this.A0L != composerGroupConfiguration.A0L || this.A0M != composerGroupConfiguration.A0M || this.A0N != composerGroupConfiguration.A0N || this.A0O != composerGroupConfiguration.A0O || this.A0P != composerGroupConfiguration.A0P || this.A0Q != composerGroupConfiguration.A0Q || this.A0R != composerGroupConfiguration.A0R || this.A0S != composerGroupConfiguration.A0S || this.A0T != composerGroupConfiguration.A0T || this.A0U != composerGroupConfiguration.A0U || this.A0V != composerGroupConfiguration.A0V || this.A0W != composerGroupConfiguration.A0W || this.A0X != composerGroupConfiguration.A0X || !C24750yX.areEqual(this.A03, composerGroupConfiguration.A03) || !C24750yX.areEqual(this.A04, composerGroupConfiguration.A04) || !C24750yX.areEqual(this.A07, composerGroupConfiguration.A07) || !C24750yX.areEqual(this.A09, composerGroupConfiguration.A09) || !C24750yX.areEqual(this.A0A, composerGroupConfiguration.A0A) || !C24750yX.areEqual(this.A0B, composerGroupConfiguration.A0B) || !C24750yX.areEqual(this.A06, composerGroupConfiguration.A06) || !C24750yX.areEqual(this.A0C, composerGroupConfiguration.A0C) || !C24750yX.areEqual(this.A08, composerGroupConfiguration.A08) || !C24750yX.areEqual(this.A0D, composerGroupConfiguration.A0D) || !C24750yX.areEqual(this.A01, composerGroupConfiguration.A01) || !C24750yX.areEqual(A00(), composerGroupConfiguration.A00()) || this.A0Y != composerGroupConfiguration.A0Y || this.A0Z != composerGroupConfiguration.A0Z || this.A0a != composerGroupConfiguration.A0a || this.A0b != composerGroupConfiguration.A0b || this.A0c != composerGroupConfiguration.A0c || this.A0d != composerGroupConfiguration.A0d || this.A0e != composerGroupConfiguration.A0e || this.A0f != composerGroupConfiguration.A0f || this.A0g != composerGroupConfiguration.A0g || this.A0h != composerGroupConfiguration.A0h || this.A0i != composerGroupConfiguration.A0i || this.A0j != composerGroupConfiguration.A0j || this.A0k != composerGroupConfiguration.A0k || this.A0l != composerGroupConfiguration.A0l || this.A0m != composerGroupConfiguration.A0m || this.A0n != composerGroupConfiguration.A0n || this.A0o != composerGroupConfiguration.A0o || this.A0p != composerGroupConfiguration.A0p || this.A0q != composerGroupConfiguration.A0q || this.A0r != composerGroupConfiguration.A0r || this.A0s != composerGroupConfiguration.A0s || !C24750yX.areEqual(this.A05, composerGroupConfiguration.A05) || this.A0t != composerGroupConfiguration.A0t || this.A00 != composerGroupConfiguration.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA02 = C2N6.A02(C2N6.A04(this.A05, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(A00(), C2N6.A04(this.A01, C2N6.A04(this.A0D, C2N6.A04(this.A08, C2N6.A04(this.A0C, C2N6.A04(this.A06, C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A07, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A05(this.A0F), this.A0G), this.A0H), this.A0I), this.A0J), this.A0K), this.A0L), this.A0M), this.A0N), this.A0O), this.A0P), this.A0Q), this.A0R), this.A0S), this.A0T), this.A0U), this.A0V), this.A0W), this.A0X))))))))))))), this.A0Y), this.A0Z), this.A0a), this.A0b), this.A0c), this.A0d), this.A0e), this.A0f), this.A0g), this.A0h), this.A0i), this.A0j), this.A0k), this.A0l), this.A0m), this.A0n), this.A0o), this.A0p), this.A0q), this.A0r), this.A0s)), this.A0t);
        return (iA02 * 31) + AbstractC165647oU.A08(this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeInt(this.A0G ? 1 : 0);
        parcel.writeInt(this.A0H ? 1 : 0);
        parcel.writeInt(this.A0I ? 1 : 0);
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeInt(this.A0M ? 1 : 0);
        parcel.writeInt(this.A0N ? 1 : 0);
        parcel.writeInt(this.A0O ? 1 : 0);
        parcel.writeInt(this.A0P ? 1 : 0);
        parcel.writeInt(this.A0Q ? 1 : 0);
        parcel.writeInt(this.A0R ? 1 : 0);
        parcel.writeInt(this.A0S ? 1 : 0);
        parcel.writeInt(this.A0T ? 1 : 0);
        parcel.writeInt(this.A0U ? 1 : 0);
        parcel.writeInt(this.A0V ? 1 : 0);
        parcel.writeInt(this.A0W ? 1 : 0);
        parcel.writeInt(this.A0X ? 1 : 0);
        C18P.A0w(parcel, this.A03, i);
        C18P.A0w(parcel, this.A04, i);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A07);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((ComposerCrossPostingSelectedGroup) c4ggA0a.next(), i);
        }
        C18P.A10(parcel, this.A09);
        C18P.A10(parcel, this.A0A);
        C18P.A10(parcel, this.A0B);
        C18P.A0w(parcel, this.A06, i);
        C18P.A10(parcel, this.A0C);
        C18P.A0y(parcel, this.A08);
        C18P.A10(parcel, this.A0D);
        AbstractC44815L6u.A0x(parcel, this.A01);
        AbstractC44815L6u.A0x(parcel, this.A02);
        parcel.writeInt(this.A0Y ? 1 : 0);
        parcel.writeInt(this.A0Z ? 1 : 0);
        parcel.writeInt(this.A0a ? 1 : 0);
        parcel.writeInt(this.A0b ? 1 : 0);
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
        C18P.A0w(parcel, this.A05, i);
        parcel.writeInt(this.A0t ? 1 : 0);
        C18P.A0x(parcel, this.A00);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0E);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
