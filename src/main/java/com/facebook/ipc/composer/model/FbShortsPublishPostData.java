package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.fbshorts.sharesheet.coverphotoselector.model.CoverPhotoSelectionResultDataModel;
import com.facebook.fbshorts.sharesheet.tagtopics.model.FbShareSheetSubTopicModel;
import com.facebook.graphql.model.GraphQLTextWithEntities;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C38151ky;
import p000X.C45584LgO;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.ECJ;
import p000X.ECK;
import p000X.ECL;
import p000X.EnumC39391nP;
import p000X.EnumC52161Pdo;
import p000X.NQ3;
import p000X.Pe5;
import p000X.Pe6;
import p000X.PfC;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class FbShortsPublishPostData implements Parcelable {
    public static volatile Pe5 A0f;
    public static volatile EnumC52161Pdo A0g;
    public static volatile PfC A0h;
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(24);
    public CoverPhotoSelectionResultDataModel A00;
    public C45584LgO A01;
    public Pe5 A02;
    public MetaGalleryMediaPublishingData A03;
    public Pe6 A04;
    public EnumC52161Pdo A05;
    public PfC A06;
    public ImmutableList A07;
    public ImmutableList A08;
    public ImmutableList A09;
    public ImmutableList A0A;
    public ImmutableList A0B;
    public ImmutableList A0C;
    public ImmutableList A0D;
    public ImmutableList A0E;
    public ImmutableMap A0F;
    public Boolean A0G;
    public Boolean A0H;
    public Boolean A0I;
    public Long A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public String A0P;
    public String A0Q;
    public String A0R;
    public String A0S;
    public String A0T;
    public Set A0U;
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

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x006c A[Catch: Exception -> 0x031c, TryCatch #0 {Exception -> 0x031c, blocks: (B:3:0x0055, B:5:0x005f, B:6:0x0069, B:7:0x006c, B:11:0x0079, B:13:0x0081, B:14:0x0086, B:16:0x008e, B:17:0x0093, B:19:0x009b, B:20:0x00a7, B:22:0x00af, B:23:0x00b4, B:25:0x00bc, B:26:0x00c1, B:28:0x00c9, B:29:0x00ce, B:31:0x00d6, B:32:0x00db, B:34:0x00e3, B:35:0x00e8, B:37:0x00f1, B:38:0x00f7, B:40:0x00ff, B:41:0x0109, B:43:0x0111, B:44:0x0117, B:46:0x011f, B:47:0x0125, B:49:0x012d, B:50:0x013d, B:52:0x0145, B:53:0x014f, B:55:0x0157, B:56:0x015d, B:58:0x0166, B:59:0x016e, B:61:0x0176, B:62:0x0183, B:64:0x018b, B:65:0x0191, B:67:0x0199, B:68:0x01a9, B:70:0x01b2, B:71:0x01b8, B:73:0x01c0, B:74:0x01ca, B:76:0x01d2, B:77:0x01dd, B:79:0x01e5, B:80:0x01eb, B:82:0x01f3, B:83:0x01fe, B:85:0x0206, B:86:0x0212, B:88:0x021a, B:89:0x0220, B:91:0x0228, B:92:0x022e, B:94:0x0237, B:95:0x023d, B:97:0x0245, B:98:0x024b, B:100:0x0253, B:101:0x0259, B:103:0x0261, B:104:0x0267, B:106:0x026f, B:107:0x0275, B:109:0x027d, B:110:0x0283, B:112:0x028b, B:113:0x0291, B:115:0x029a, B:116:0x02a0, B:118:0x02a8, B:119:0x02b5, B:121:0x02bd, B:122:0x02c7, B:124:0x02cf, B:125:0x02df, B:127:0x02e7, B:128:0x02ed, B:130:0x02f6, B:8:0x006f), top: B:136:0x0055 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            CoverPhotoSelectionResultDataModel coverPhotoSelectionResultDataModel = null;
            String strA04 = null;
            ImmutableMap immutableMapA0Z = null;
            ImmutableList immutableListA0X = null;
            Boolean boolA0h = null;
            String strA042 = null;
            String strA043 = null;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            Boolean boolA0h2 = null;
            boolean zA1S4 = false;
            boolean zA1S5 = false;
            Boolean boolA0h3 = null;
            boolean zA1S6 = false;
            boolean zA1S7 = false;
            boolean zA1S8 = false;
            boolean zA1S9 = false;
            MetaGalleryMediaPublishingData metaGalleryMediaPublishingData = null;
            String strA044 = null;
            Pe6 pe6 = null;
            EnumC52161Pdo enumC52161Pdo = null;
            String strA045 = null;
            PfC pfC = null;
            Pe5 pe5 = null;
            Long lA19 = null;
            C45584LgO c45584LgO = null;
            String strA046 = null;
            boolean zA1S10 = false;
            String strA047 = null;
            ImmutableList immutableListA01 = null;
            ImmutableList immutableListA0X2 = null;
            ImmutableList immutableListA0X3 = null;
            String strA048 = null;
            String strA049 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ImmutableList immutableListM410of = ImmutableList.m410of();
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            String strA0410 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
            ImmutableList immutableListM410of3 = ImmutableList.m410of();
            ImmutableList immutableListM410of4 = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2086296424:
                                if (!strA0q.equals("video_list_id")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA048 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -2046370802:
                                if (strA0q.equals("boost_status")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1863833901:
                                if (strA0q.equals("publish_mode")) {
                                    pfC = (PfC) AbstractC39481nm.A03(abstractC78133k5, c4mv, PfC.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(pfC, "publishMode", hashSetA0x);
                                    break;
                                }
                                break;
                            case -1802232444:
                                if (strA0q.equals("cover_photo_selection_result_data")) {
                                    coverPhotoSelectionResultDataModel = (CoverPhotoSelectionResultDataModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, CoverPhotoSelectionResultDataModel.class);
                                    break;
                                }
                                break;
                            case -1787667769:
                                if (strA0q.equals("caption_variants")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, GraphQLTextWithEntities.class);
                                    C2N6.A07(immutableListM410of, "captionVariants");
                                    break;
                                }
                                break;
                            case -1668654509:
                                if (strA0q.equals("tagged_event_id")) {
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1528451439:
                                if (strA0q.equals("share_to_story")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1499035055:
                                if (strA0q.equals("is_auto_short_form_playlist_enabled")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1482660616:
                                if (strA0q.equals("group_ids")) {
                                    immutableListA0X = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1460704618:
                                if (strA0q.equals("is_cross_posting_first_time_nux_session")) {
                                    zA1S5 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1199093718:
                                if (strA0q.equals("is_auto_a_b_test_enabled")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1161074259:
                                if (strA0q.equals("is_multi_collabs_enabled")) {
                                    zA1S7 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -950066934:
                                if (strA0q.equals("unified_tagged_user_ids")) {
                                    immutableListA0X3 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -782949059:
                                if (strA0q.equals("is_reels_posted_to_feed")) {
                                    zA1S8 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -726622126:
                                if (strA0q.equals("privacy_write_id")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -698508861:
                                if (strA0q.equals("group_caption_map")) {
                                    immutableMapA0Z = AbstractC50866Og1.A0Z(abstractC78133k5, c4mv, C38151ky.A03(String.class), String.class);
                                    break;
                                }
                                break;
                            case -692991276:
                                if (strA0q.equals("story_media_ids_for_auto_created_reels")) {
                                    immutableListM410of4 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    C2N6.A07(immutableListM410of4, "storyMediaIdsForAutoCreatedReels");
                                    break;
                                }
                                break;
                            case -679959943:
                                if (strA0q.equals("is_follow_setting_enabled")) {
                                    zA1S6 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -398107136:
                                if (strA0q.equals("preferred_thumbnail_variant_handles")) {
                                    immutableListM410of3 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    C2N6.A07(immutableListM410of3, "preferredThumbnailVariantHandles");
                                    break;
                                }
                                break;
                            case -382400588:
                                if (strA0q.equals("meta_gallery_media_publishing_data")) {
                                    metaGalleryMediaPublishingData = (MetaGalleryMediaPublishingData) AbstractC39481nm.A03(abstractC78133k5, c4mv, MetaGalleryMediaPublishingData.class);
                                    break;
                                }
                                break;
                            case -374604357:
                                if (strA0q.equals("video_list_title")) {
                                    strA049 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -337851199:
                                if (strA0q.equals("post_publishing_destination")) {
                                    enumC52161Pdo = (EnumC52161Pdo) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52161Pdo.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(enumC52161Pdo, "postPublishingDestination", hashSetA0x);
                                    break;
                                }
                                break;
                            case 162743461:
                                if (strA0q.equals("schedule_publish_time")) {
                                    lA19 = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 166857942:
                                if (strA0q.equals("media_source")) {
                                    strA0410 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA0410, "mediaSource");
                                    break;
                                }
                                break;
                            case 168294549:
                                if (strA0q.equals("tagged_topic_ids")) {
                                    immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, FbShareSheetSubTopicModel.class);
                                    break;
                                }
                                break;
                            case 194899813:
                                if (strA0q.equals("input_description_text")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 248375839:
                                if (strA0q.equals("selected_deal_fragment")) {
                                    c45584LgO = (C45584LgO) AbstractC39481nm.A03(abstractC78133k5, c4mv, C45584LgO.class);
                                    break;
                                }
                                break;
                            case 477606312:
                                if (strA0q.equals("remix_status")) {
                                    pe5 = (Pe5) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pe5.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(pe5, "remixStatus", hashSetA0x);
                                    break;
                                }
                                break;
                            case 511221459:
                                if (strA0q.equals("deals_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 623535417:
                                if (strA0q.equals("group_is_crossposting_enabled")) {
                                    boolA0h = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 624489660:
                                if (strA0q.equals("optimistic_media_upload_surface")) {
                                    pe6 = (Pe6) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pe6.class);
                                    break;
                                }
                                break;
                            case 746846732:
                                if (strA0q.equals("unified_collaborator_ids")) {
                                    immutableListA0X2 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 985194621:
                                if (strA0q.equals("is_copyright_check_enabled")) {
                                    zA1S4 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1048945925:
                                if (strA0q.equals("should_show_follow_upsell")) {
                                    zA1S10 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1102602392:
                                if (strA0q.equals("group_title")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1173351913:
                                if (strA0q.equals("is_enhanced_video_quality_enabled")) {
                                    boolA0h3 = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1207432694:
                                if (strA0q.equals("is_content_protect_enabled")) {
                                    boolA0h2 = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1399477917:
                                if (strA0q.equals("cover_photo_variants_selection_result_data")) {
                                    immutableListM410of2 = AbstractC39481nm.A01(abstractC78133k5, c4mv, CoverPhotoSelectionResultDataModel.class);
                                    C2N6.A07(immutableListM410of2, "coverPhotoVariantsSelectionResultData");
                                    break;
                                }
                                break;
                            case 1422949584:
                                if (strA0q.equals("mv_link")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1464872015:
                                if (strA0q.equals("is_stars_disabled")) {
                                    zA1S9 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, FbShortsPublishPostData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new FbShortsPublishPostData(coverPhotoSelectionResultDataModel, c45584LgO, pe5, metaGalleryMediaPublishingData, pe6, enumC52161Pdo, pfC, immutableListM410of, immutableListM410of2, immutableListA0X, immutableListM410of3, immutableListM410of4, immutableListA01, immutableListA0X2, immutableListA0X3, immutableMapA0Z, boolA0h, boolA0h2, boolA0h3, lA19, strA04, strA042, strA043, strA0410, strA044, strA045, strA046, strA047, strA048, strA049, hashSetA0x, zA1S, zA1S2, zA1S3, zA1S4, zA1S5, zA1S6, zA1S7, zA1S8, zA1S9, zA1S10);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            FbShortsPublishPostData fbShortsPublishPostData = (FbShortsPublishPostData) obj;
            c4mk.A0m();
            boolean z = fbShortsPublishPostData.A0V;
            c4mk.A16("boost_status");
            c4mk.A1D(z);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "caption_variants", fbShortsPublishPostData.A07);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, fbShortsPublishPostData.A00, "cover_photo_selection_result_data");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "cover_photo_variants_selection_result_data", fbShortsPublishPostData.A08);
            AbstractC39481nm.A0E(c4mk, "deals_id", fbShortsPublishPostData.A0K);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, fbShortsPublishPostData.A0F, "group_caption_map");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "group_ids", fbShortsPublishPostData.A09);
            AbstractC39481nm.A09(c4mk, fbShortsPublishPostData.A0G, "group_is_crossposting_enabled");
            AbstractC39481nm.A0E(c4mk, "group_title", fbShortsPublishPostData.A0L);
            AbstractC39481nm.A0E(c4mk, "input_description_text", fbShortsPublishPostData.A0M);
            boolean z2 = fbShortsPublishPostData.A0W;
            c4mk.A16("is_auto_a_b_test_enabled");
            c4mk.A1D(z2);
            boolean z3 = fbShortsPublishPostData.A0X;
            c4mk.A16("is_auto_short_form_playlist_enabled");
            c4mk.A1D(z3);
            AbstractC39481nm.A09(c4mk, fbShortsPublishPostData.A0H, "is_content_protect_enabled");
            boolean z4 = fbShortsPublishPostData.A0Y;
            c4mk.A16("is_copyright_check_enabled");
            c4mk.A1D(z4);
            boolean z5 = fbShortsPublishPostData.A0Z;
            c4mk.A16("is_cross_posting_first_time_nux_session");
            c4mk.A1D(z5);
            AbstractC39481nm.A09(c4mk, fbShortsPublishPostData.A0I, "is_enhanced_video_quality_enabled");
            boolean z6 = fbShortsPublishPostData.A0a;
            c4mk.A16("is_follow_setting_enabled");
            c4mk.A1D(z6);
            boolean z7 = fbShortsPublishPostData.A0b;
            c4mk.A16("is_multi_collabs_enabled");
            c4mk.A1D(z7);
            boolean z8 = fbShortsPublishPostData.A0c;
            c4mk.A16("is_reels_posted_to_feed");
            c4mk.A1D(z8);
            boolean z9 = fbShortsPublishPostData.A0d;
            c4mk.A16("is_stars_disabled");
            c4mk.A1D(z9);
            AbstractC39481nm.A0E(c4mk, "media_source", fbShortsPublishPostData.A0N);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, fbShortsPublishPostData.A03, "meta_gallery_media_publishing_data");
            AbstractC39481nm.A0E(c4mk, "mv_link", fbShortsPublishPostData.A0O);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, fbShortsPublishPostData.A04, "optimistic_media_upload_surface");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, fbShortsPublishPostData.A01(), "post_publishing_destination");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "preferred_thumbnail_variant_handles", fbShortsPublishPostData.A0A);
            AbstractC39481nm.A0E(c4mk, "privacy_write_id", fbShortsPublishPostData.A0P);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, fbShortsPublishPostData.A02(), "publish_mode");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, fbShortsPublishPostData.A00(), "remix_status");
            AbstractC39481nm.A0D(c4mk, fbShortsPublishPostData.A0J, "schedule_publish_time");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, fbShortsPublishPostData.A01, "selected_deal_fragment");
            AbstractC39481nm.A0E(c4mk, "share_to_story", fbShortsPublishPostData.A0Q);
            boolean z10 = fbShortsPublishPostData.A0e;
            c4mk.A16("should_show_follow_upsell");
            c4mk.A1D(z10);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "story_media_ids_for_auto_created_reels", fbShortsPublishPostData.A0B);
            AbstractC39481nm.A0E(c4mk, "tagged_event_id", fbShortsPublishPostData.A0R);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "tagged_topic_ids", fbShortsPublishPostData.A0C);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "unified_collaborator_ids", fbShortsPublishPostData.A0D);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "unified_tagged_user_ids", fbShortsPublishPostData.A0E);
            AbstractC39481nm.A0E(c4mk, "video_list_id", fbShortsPublishPostData.A0S);
            AbstractC39481nm.A0E(c4mk, "video_list_title", fbShortsPublishPostData.A0T);
            c4mk.A0j();
        }
    }

    public FbShortsPublishPostData(CoverPhotoSelectionResultDataModel coverPhotoSelectionResultDataModel, C45584LgO c45584LgO, Pe5 pe5, MetaGalleryMediaPublishingData metaGalleryMediaPublishingData, Pe6 pe6, EnumC52161Pdo enumC52161Pdo, PfC pfC, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, ImmutableList immutableList4, ImmutableList immutableList5, ImmutableList immutableList6, ImmutableList immutableList7, ImmutableList immutableList8, ImmutableMap immutableMap, Boolean bool, Boolean bool2, Boolean bool3, Long l, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Set set, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        this.A0V = z;
        C2N6.A07(immutableList, "captionVariants");
        this.A07 = immutableList;
        this.A00 = coverPhotoSelectionResultDataModel;
        C2N6.A07(immutableList2, "coverPhotoVariantsSelectionResultData");
        this.A08 = immutableList2;
        this.A0K = str;
        this.A0F = immutableMap;
        this.A09 = immutableList3;
        this.A0G = bool;
        this.A0L = str2;
        this.A0M = str3;
        this.A0W = z2;
        this.A0X = z3;
        this.A0H = bool2;
        this.A0Y = z4;
        this.A0Z = z5;
        this.A0I = bool3;
        this.A0a = z6;
        this.A0b = z7;
        this.A0c = z8;
        this.A0d = z9;
        C2N6.A07(str4, "mediaSource");
        this.A0N = str4;
        this.A03 = metaGalleryMediaPublishingData;
        this.A0O = str5;
        this.A04 = pe6;
        this.A05 = enumC52161Pdo;
        C2N6.A07(immutableList4, "preferredThumbnailVariantHandles");
        this.A0A = immutableList4;
        this.A0P = str6;
        this.A06 = pfC;
        this.A02 = pe5;
        this.A0J = l;
        this.A01 = c45584LgO;
        this.A0Q = str7;
        this.A0e = z10;
        C2N6.A07(immutableList5, "storyMediaIdsForAutoCreatedReels");
        this.A0B = immutableList5;
        this.A0R = str8;
        this.A0C = immutableList6;
        this.A0D = immutableList7;
        this.A0E = immutableList8;
        this.A0S = str9;
        this.A0T = str10;
        this.A0U = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public Pe5 A00() {
        if (this.A0U.contains("remixStatus")) {
            return this.A02;
        }
        if (A0f == null) {
            synchronized (this) {
                if (A0f == null) {
                    A0f = Pe5.A04;
                }
            }
        }
        return A0f;
    }

    public EnumC52161Pdo A01() {
        if (this.A0U.contains("postPublishingDestination")) {
            return this.A05;
        }
        if (A0g == null) {
            synchronized (this) {
                if (A0g == null) {
                    A0g = EnumC52161Pdo.A02;
                }
            }
        }
        return A0g;
    }

    public PfC A02() {
        if (this.A0U.contains("publishMode")) {
            return this.A06;
        }
        if (A0h == null) {
            synchronized (this) {
                if (A0h == null) {
                    A0h = PfC.A02;
                }
            }
        }
        return A0h;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FbShortsPublishPostData) {
                FbShortsPublishPostData fbShortsPublishPostData = (FbShortsPublishPostData) obj;
                if (this.A0V != fbShortsPublishPostData.A0V || !C24750yX.areEqual(this.A07, fbShortsPublishPostData.A07) || !C24750yX.areEqual(this.A00, fbShortsPublishPostData.A00) || !C24750yX.areEqual(this.A08, fbShortsPublishPostData.A08) || !C24750yX.areEqual(this.A0K, fbShortsPublishPostData.A0K) || !C24750yX.areEqual(this.A0F, fbShortsPublishPostData.A0F) || !C24750yX.areEqual(this.A09, fbShortsPublishPostData.A09) || !C24750yX.areEqual(this.A0G, fbShortsPublishPostData.A0G) || !C24750yX.areEqual(this.A0L, fbShortsPublishPostData.A0L) || !C24750yX.areEqual(this.A0M, fbShortsPublishPostData.A0M) || this.A0W != fbShortsPublishPostData.A0W || this.A0X != fbShortsPublishPostData.A0X || !C24750yX.areEqual(this.A0H, fbShortsPublishPostData.A0H) || this.A0Y != fbShortsPublishPostData.A0Y || this.A0Z != fbShortsPublishPostData.A0Z || !C24750yX.areEqual(this.A0I, fbShortsPublishPostData.A0I) || this.A0a != fbShortsPublishPostData.A0a || this.A0b != fbShortsPublishPostData.A0b || this.A0c != fbShortsPublishPostData.A0c || this.A0d != fbShortsPublishPostData.A0d || !C24750yX.areEqual(this.A0N, fbShortsPublishPostData.A0N) || !C24750yX.areEqual(this.A03, fbShortsPublishPostData.A03) || !C24750yX.areEqual(this.A0O, fbShortsPublishPostData.A0O) || this.A04 != fbShortsPublishPostData.A04 || A01() != fbShortsPublishPostData.A01() || !C24750yX.areEqual(this.A0A, fbShortsPublishPostData.A0A) || !C24750yX.areEqual(this.A0P, fbShortsPublishPostData.A0P) || A02() != fbShortsPublishPostData.A02() || A00() != fbShortsPublishPostData.A00() || !C24750yX.areEqual(this.A0J, fbShortsPublishPostData.A0J) || !C24750yX.areEqual(this.A01, fbShortsPublishPostData.A01) || !C24750yX.areEqual(this.A0Q, fbShortsPublishPostData.A0Q) || this.A0e != fbShortsPublishPostData.A0e || !C24750yX.areEqual(this.A0B, fbShortsPublishPostData.A0B) || !C24750yX.areEqual(this.A0R, fbShortsPublishPostData.A0R) || !C24750yX.areEqual(this.A0C, fbShortsPublishPostData.A0C) || !C24750yX.areEqual(this.A0D, fbShortsPublishPostData.A0D) || !C24750yX.areEqual(this.A0E, fbShortsPublishPostData.A0E) || !C24750yX.areEqual(this.A0S, fbShortsPublishPostData.A0S) || !C24750yX.areEqual(this.A0T, fbShortsPublishPostData.A0T)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0T, C2N6.A04(this.A0S, C2N6.A04(this.A0E, C2N6.A04(this.A0D, C2N6.A04(this.A0C, C2N6.A04(this.A0R, C2N6.A04(this.A0B, C2N6.A02(C2N6.A04(this.A0Q, C2N6.A04(this.A01, C2N6.A04(this.A0J, (((C2N6.A04(this.A0P, C2N6.A04(this.A0A, (((C2N6.A04(this.A0O, C2N6.A04(this.A03, C2N6.A04(this.A0N, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A0I, C2N6.A02(C2N6.A02(C2N6.A04(this.A0H, C2N6.A02(C2N6.A02(C2N6.A04(this.A0M, C2N6.A04(this.A0L, C2N6.A04(this.A0G, C2N6.A04(this.A09, C2N6.A04(this.A0F, C2N6.A04(this.A0K, C2N6.A04(this.A08, C2N6.A04(this.A00, C2N6.A04(this.A07, C2N6.A05(this.A0V)))))))))), this.A0W), this.A0X)), this.A0Y), this.A0Z)), this.A0a), this.A0b), this.A0c), this.A0d)))) * 31) + AbstractC165647oU.A08(this.A04)) * 31) + AbstractC165647oU.A08(A01()))) * 31) + AbstractC165647oU.A08(A02())) * 31) + ECJ.A01(A00())))), this.A0e))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A0V ? 1 : 0);
        NQ3.A0A(parcel, this.A07);
        CoverPhotoSelectionResultDataModel coverPhotoSelectionResultDataModel = this.A00;
        if (coverPhotoSelectionResultDataModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            coverPhotoSelectionResultDataModel.writeToParcel(parcel, i);
        }
        C4GG c4ggA0a = C18P.A0a(parcel, this.A08);
        while (c4ggA0a.hasNext()) {
            ((CoverPhotoSelectionResultDataModel) c4ggA0a.next()).writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A0K);
        ImmutableMap immutableMap = this.A0F;
        if (immutableMap == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0Y = ECJ.A0Y(parcel, immutableMap);
            while (c4ggA0Y.hasNext()) {
                parcel.writeString((String) ECL.A0B(parcel, c4ggA0Y));
            }
        }
        ImmutableList immutableList = this.A09;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                C18O.A0z(parcel, c4ggA16);
            }
        }
        AbstractC93764aE.A0o(parcel, this.A0G);
        C18P.A10(parcel, this.A0L);
        C18P.A10(parcel, this.A0M);
        parcel.writeInt(this.A0W ? 1 : 0);
        parcel.writeInt(this.A0X ? 1 : 0);
        AbstractC93764aE.A0o(parcel, this.A0H);
        parcel.writeInt(this.A0Y ? 1 : 0);
        parcel.writeInt(this.A0Z ? 1 : 0);
        AbstractC93764aE.A0o(parcel, this.A0I);
        parcel.writeInt(this.A0a ? 1 : 0);
        parcel.writeInt(this.A0b ? 1 : 0);
        parcel.writeInt(this.A0c ? 1 : 0);
        parcel.writeInt(this.A0d ? 1 : 0);
        parcel.writeString(this.A0N);
        C18P.A0w(parcel, this.A03, i);
        C18P.A10(parcel, this.A0O);
        C18P.A0x(parcel, this.A04);
        C18P.A0x(parcel, this.A05);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A0A);
        while (c4ggA0a2.hasNext()) {
            C18O.A0z(parcel, c4ggA0a2);
        }
        C18P.A10(parcel, this.A0P);
        C18P.A0x(parcel, this.A06);
        C18P.A0x(parcel, this.A02);
        C18P.A0z(parcel, this.A0J);
        AbstractC44815L6u.A0x(parcel, this.A01);
        C18P.A10(parcel, this.A0Q);
        parcel.writeInt(this.A0e ? 1 : 0);
        C4GG c4ggA0a3 = C18P.A0a(parcel, this.A0B);
        while (c4ggA0a3.hasNext()) {
            C18O.A0z(parcel, c4ggA0a3);
        }
        C18P.A10(parcel, this.A0R);
        ImmutableList immutableList2 = this.A0C;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
            while (c4ggA162.hasNext()) {
                ((FbShareSheetSubTopicModel) c4ggA162.next()).writeToParcel(parcel, i);
            }
        }
        ImmutableList immutableList3 = this.A0D;
        if (immutableList3 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA163 = ECK.A16(parcel, immutableList3);
            while (c4ggA163.hasNext()) {
                C18O.A0z(parcel, c4ggA163);
            }
        }
        ImmutableList immutableList4 = this.A0E;
        if (immutableList4 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA164 = ECK.A16(parcel, immutableList4);
            while (c4ggA164.hasNext()) {
                C18O.A0z(parcel, c4ggA164);
            }
        }
        C18P.A10(parcel, this.A0S);
        C18P.A10(parcel, this.A0T);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0U);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
