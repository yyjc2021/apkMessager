package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.model.movableoverlay.music.InspirationMusicStickerInfo;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.EnumC39391nP;
import p000X.QLE;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationOverlayParamInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(55);
    public AddYoursParticipationInfo A00;
    public AddYoursTemplateParticipationInfo A01;
    public InspirationAIStylesInfo A02;
    public InspirationBloksStickerInfo A03;
    public InspirationC50PostLinkStickerInfo A04;
    public InspirationCommentReshareOverlayInfo A05;
    public InspirationHashtagStickerOverlayInfo A06;
    public InspirationOverlayAvatarStickerInfo A07;
    public InspirationOverlayChannelInfo A08;
    public InspirationOverlayChannelMessageInfo A09;
    public InspirationOverlayCommunityInfo A0A;
    public InspirationOverlayEmojiStickerInfo A0B;
    public InspirationOverlayEventInfo A0C;
    public InspirationOverlayFeedRemixStickerInfo A0D;
    public InspirationOverlayFeelingsInfo A0E;
    public InspirationOverlayFundraiserInfo A0F;
    public InspirationOverlayGenericInteractiveStickerInfo A0G;
    public InspirationOverlayGroupEntityInfo A0H;
    public InspirationOverlayGroupInfo A0I;
    public InspirationOverlayLinkInfo A0J;
    public InspirationOverlayPhotoStickerInfo A0K;
    public InspirationOverlayProductInfo A0L;
    public InspirationOverlayStaticStickerInfo A0M;
    public InspirationOverlaySubscribeStickerInfo A0N;
    public InspirationOverlayTryMetaAiImagineInfo A0O;
    public InspirationOverlayWhatsappInfo A0P;
    public InspirationPollInfo A0Q;
    public InspirationReactionInfo A0R;
    public InspirationReshareInfo A0S;
    public InspirationTagStickerOverlayInfo A0T;
    public InspirationVoterRegistrationInfo A0U;
    public InspirationMusicStickerInfo A0V;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x02a5, TryCatch #0 {Exception -> 0x02a5, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0025, B:13:0x002d, B:14:0x0038, B:16:0x0040, B:17:0x004b, B:19:0x0053, B:20:0x005e, B:22:0x0066, B:23:0x0071, B:25:0x0079, B:26:0x0084, B:28:0x008c, B:29:0x0097, B:31:0x009f, B:32:0x00ab, B:34:0x00b3, B:35:0x00bf, B:37:0x00c7, B:38:0x00d3, B:40:0x00db, B:41:0x00e7, B:43:0x00ef, B:44:0x00fb, B:46:0x0103, B:47:0x010f, B:49:0x0117, B:50:0x0123, B:52:0x012b, B:53:0x0137, B:55:0x013f, B:56:0x014b, B:58:0x0153, B:59:0x015f, B:61:0x0167, B:62:0x0173, B:64:0x017b, B:65:0x0187, B:67:0x018f, B:68:0x019b, B:70:0x01a3, B:71:0x01af, B:73:0x01b7, B:74:0x01c3, B:76:0x01cb, B:77:0x01d7, B:79:0x01df, B:80:0x01eb, B:82:0x01f3, B:83:0x01ff, B:85:0x0207, B:86:0x0213, B:88:0x021b, B:89:0x0227, B:91:0x022f, B:92:0x023b, B:94:0x0243, B:95:0x024f, B:97:0x0257, B:98:0x0263, B:100:0x026b, B:101:0x0277, B:103:0x027f, B:104:0x028b, B:106:0x0293, B:8:0x001b), top: B:112:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            QLE qle = new QLE();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2086493978:
                                if (!strA0q.equals("inspiration_bloks_sticker_overlay_info")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    qle.A03 = (InspirationBloksStickerInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationBloksStickerInfo.class);
                                    break;
                                }
                            case -1958659134:
                                if (strA0q.equals("inspiration_overlay_product_info")) {
                                    qle.A0L = (InspirationOverlayProductInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationOverlayProductInfo.class);
                                    break;
                                }
                                break;
                            case -1813503001:
                                if (strA0q.equals("feed_remix_sticker_info")) {
                                    qle.A0D = (InspirationOverlayFeedRemixStickerInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationOverlayFeedRemixStickerInfo.class);
                                    break;
                                }
                                break;
                            case -1709992266:
                                if (strA0q.equals("inspiration_reshare_info")) {
                                    qle.A0S = (InspirationReshareInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationReshareInfo.class);
                                    break;
                                }
                                break;
                            case -1706456442:
                                if (strA0q.equals("inspiration_overlay_group_entity_info")) {
                                    qle.A0H = (InspirationOverlayGroupEntityInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationOverlayGroupEntityInfo.class);
                                    break;
                                }
                                break;
                            case -1581235777:
                                if (strA0q.equals("inspiration_music_sticker_info")) {
                                    qle.A0V = (InspirationMusicStickerInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationMusicStickerInfo.class);
                                    break;
                                }
                                break;
                            case -1519874974:
                                if (strA0q.equals("inspiration_a_i_styles_info")) {
                                    qle.A02 = (InspirationAIStylesInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationAIStylesInfo.class);
                                    break;
                                }
                                break;
                            case -1391266228:
                                if (strA0q.equals("inspiration_c50_post_link_sticker_info")) {
                                    qle.A04 = (InspirationC50PostLinkStickerInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationC50PostLinkStickerInfo.class);
                                    break;
                                }
                                break;
                            case -1383373720:
                                if (strA0q.equals("inspiration_voter_registration_info")) {
                                    qle.A0U = (InspirationVoterRegistrationInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationVoterRegistrationInfo.class);
                                    break;
                                }
                                break;
                            case -1280505353:
                                if (strA0q.equals("inspiration_overlay_event_info")) {
                                    qle.A0C = (InspirationOverlayEventInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationOverlayEventInfo.class);
                                    break;
                                }
                                break;
                            case -1156987106:
                                if (strA0q.equals("inspiration_overlay_fundraiser_info")) {
                                    qle.A0F = (InspirationOverlayFundraiserInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationOverlayFundraiserInfo.class);
                                    break;
                                }
                                break;
                            case -1079903172:
                                if (strA0q.equals("inspiration_overlay_try_meta_ai_imagine_info")) {
                                    qle.A0O = (InspirationOverlayTryMetaAiImagineInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationOverlayTryMetaAiImagineInfo.class);
                                    break;
                                }
                                break;
                            case -1017344313:
                                if (strA0q.equals("inspiration_hashtag_sticker_overlay_info")) {
                                    qle.A06 = (InspirationHashtagStickerOverlayInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationHashtagStickerOverlayInfo.class);
                                    break;
                                }
                                break;
                            case -982373070:
                                if (strA0q.equals("inspiration_overlay_group_info")) {
                                    qle.A0I = (InspirationOverlayGroupInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationOverlayGroupInfo.class);
                                    break;
                                }
                                break;
                            case -979579367:
                                if (strA0q.equals("inspiration_poll_info")) {
                                    qle.A0Q = (InspirationPollInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationPollInfo.class);
                                    break;
                                }
                                break;
                            case -801429363:
                                if (strA0q.equals("inspiration_overlay_emoji_sticker_info")) {
                                    qle.A0B = (InspirationOverlayEmojiStickerInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationOverlayEmojiStickerInfo.class);
                                    break;
                                }
                                break;
                            case -494363290:
                                if (strA0q.equals("inspiration_overlay_channel_message_info")) {
                                    qle.A09 = (InspirationOverlayChannelMessageInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationOverlayChannelMessageInfo.class);
                                    break;
                                }
                                break;
                            case -447180908:
                                if (strA0q.equals("add_yours_template_participation_info")) {
                                    qle.A01 = (AddYoursTemplateParticipationInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, AddYoursTemplateParticipationInfo.class);
                                    break;
                                }
                                break;
                            case -294145230:
                                if (strA0q.equals("inspiration_overlay_feelings_info")) {
                                    qle.A0E = (InspirationOverlayFeelingsInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationOverlayFeelingsInfo.class);
                                    break;
                                }
                                break;
                            case -284356497:
                                if (strA0q.equals("inspiration_reaction_info")) {
                                    qle.A0R = (InspirationReactionInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationReactionInfo.class);
                                    break;
                                }
                                break;
                            case -165379571:
                                if (strA0q.equals("inspiration_overlay_sticker_link_info")) {
                                    qle.A0J = (InspirationOverlayLinkInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationOverlayLinkInfo.class);
                                    break;
                                }
                                break;
                            case -141409966:
                                if (strA0q.equals("inspiration_overlay_avatar_sticker_info")) {
                                    qle.A07 = (InspirationOverlayAvatarStickerInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationOverlayAvatarStickerInfo.class);
                                    break;
                                }
                                break;
                            case 39732232:
                                if (strA0q.equals("inspiration_overlay_community_info")) {
                                    qle.A0A = (InspirationOverlayCommunityInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationOverlayCommunityInfo.class);
                                    break;
                                }
                                break;
                            case 204482069:
                                if (strA0q.equals("generic_interactive_sticker_info")) {
                                    qle.A0G = (InspirationOverlayGenericInteractiveStickerInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationOverlayGenericInteractiveStickerInfo.class);
                                    break;
                                }
                                break;
                            case 258832953:
                                if (strA0q.equals("inspiration_tag_sticker_overlay_info")) {
                                    qle.A0T = (InspirationTagStickerOverlayInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationTagStickerOverlayInfo.class);
                                    break;
                                }
                                break;
                            case 459030217:
                                if (strA0q.equals("add_yours_participation_info")) {
                                    qle.A00 = (AddYoursParticipationInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, AddYoursParticipationInfo.class);
                                    break;
                                }
                                break;
                            case 626843173:
                                if (strA0q.equals("inspiration_comment_reshare_overlay_info")) {
                                    qle.A05 = (InspirationCommentReshareOverlayInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationCommentReshareOverlayInfo.class);
                                    break;
                                }
                                break;
                            case 1240627246:
                                if (strA0q.equals("inspiration_overlay_channel_info")) {
                                    qle.A08 = (InspirationOverlayChannelInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationOverlayChannelInfo.class);
                                    break;
                                }
                                break;
                            case 1702432777:
                                if (strA0q.equals("inspiration_overlay_subscribe_sticker_info")) {
                                    qle.A0N = (InspirationOverlaySubscribeStickerInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationOverlaySubscribeStickerInfo.class);
                                    break;
                                }
                                break;
                            case 2001067613:
                                if (strA0q.equals("inspiration_overlay_static_sticker_info")) {
                                    qle.A0M = (InspirationOverlayStaticStickerInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationOverlayStaticStickerInfo.class);
                                    break;
                                }
                                break;
                            case 2083412597:
                                if (strA0q.equals("inspiration_overlay_sticker_whatsapp_info")) {
                                    qle.A0P = (InspirationOverlayWhatsappInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationOverlayWhatsappInfo.class);
                                    break;
                                }
                                break;
                            case 2096327201:
                                if (strA0q.equals("inspiration_overlay_photo_sticker_info")) {
                                    qle.A0K = (InspirationOverlayPhotoStickerInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationOverlayPhotoStickerInfo.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationOverlayParamInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationOverlayParamInfo(qle);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationOverlayParamInfo inspirationOverlayParamInfo = (InspirationOverlayParamInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A00, "add_yours_participation_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A01, "add_yours_template_participation_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A0D, "feed_remix_sticker_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A0G, "generic_interactive_sticker_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A02, "inspiration_a_i_styles_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A03, "inspiration_bloks_sticker_overlay_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A04, "inspiration_c50_post_link_sticker_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A05, "inspiration_comment_reshare_overlay_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A06, "inspiration_hashtag_sticker_overlay_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A0V, "inspiration_music_sticker_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A07, "inspiration_overlay_avatar_sticker_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A08, "inspiration_overlay_channel_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A09, "inspiration_overlay_channel_message_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A0A, "inspiration_overlay_community_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A0B, "inspiration_overlay_emoji_sticker_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A0C, "inspiration_overlay_event_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A0E, "inspiration_overlay_feelings_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A0F, "inspiration_overlay_fundraiser_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A0H, "inspiration_overlay_group_entity_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A0I, "inspiration_overlay_group_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A0K, "inspiration_overlay_photo_sticker_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A0L, "inspiration_overlay_product_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A0M, "inspiration_overlay_static_sticker_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A0J, "inspiration_overlay_sticker_link_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A0P, "inspiration_overlay_sticker_whatsapp_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A0N, "inspiration_overlay_subscribe_sticker_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A0O, "inspiration_overlay_try_meta_ai_imagine_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A0Q, "inspiration_poll_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A0R, "inspiration_reaction_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A0S, "inspiration_reshare_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A0T, "inspiration_tag_sticker_overlay_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayParamInfo.A0U, "inspiration_voter_registration_info");
            c4mk.A0j();
        }
    }

    public InspirationOverlayParamInfo(QLE qle) {
        this.A00 = qle.A00;
        this.A01 = qle.A01;
        this.A0D = qle.A0D;
        this.A0G = qle.A0G;
        this.A02 = qle.A02;
        this.A03 = qle.A03;
        this.A04 = qle.A04;
        this.A05 = qle.A05;
        this.A06 = qle.A06;
        this.A0V = qle.A0V;
        this.A07 = qle.A07;
        this.A08 = qle.A08;
        this.A09 = qle.A09;
        this.A0A = qle.A0A;
        this.A0B = qle.A0B;
        this.A0C = qle.A0C;
        this.A0E = qle.A0E;
        this.A0F = qle.A0F;
        this.A0H = qle.A0H;
        this.A0I = qle.A0I;
        this.A0K = qle.A0K;
        this.A0L = qle.A0L;
        this.A0M = qle.A0M;
        this.A0J = qle.A0J;
        this.A0P = qle.A0P;
        this.A0N = qle.A0N;
        this.A0O = qle.A0O;
        this.A0Q = qle.A0Q;
        this.A0R = qle.A0R;
        this.A0S = qle.A0S;
        this.A0T = qle.A0T;
        this.A0U = qle.A0U;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationOverlayParamInfo) {
                InspirationOverlayParamInfo inspirationOverlayParamInfo = (InspirationOverlayParamInfo) obj;
                if (!C24750yX.areEqual(this.A00, inspirationOverlayParamInfo.A00) || !C24750yX.areEqual(this.A01, inspirationOverlayParamInfo.A01) || !C24750yX.areEqual(this.A0D, inspirationOverlayParamInfo.A0D) || !C24750yX.areEqual(this.A0G, inspirationOverlayParamInfo.A0G) || !C24750yX.areEqual(this.A02, inspirationOverlayParamInfo.A02) || !C24750yX.areEqual(this.A03, inspirationOverlayParamInfo.A03) || !C24750yX.areEqual(this.A04, inspirationOverlayParamInfo.A04) || !C24750yX.areEqual(this.A05, inspirationOverlayParamInfo.A05) || !C24750yX.areEqual(this.A06, inspirationOverlayParamInfo.A06) || !C24750yX.areEqual(this.A0V, inspirationOverlayParamInfo.A0V) || !C24750yX.areEqual(this.A07, inspirationOverlayParamInfo.A07) || !C24750yX.areEqual(this.A08, inspirationOverlayParamInfo.A08) || !C24750yX.areEqual(this.A09, inspirationOverlayParamInfo.A09) || !C24750yX.areEqual(this.A0A, inspirationOverlayParamInfo.A0A) || !C24750yX.areEqual(this.A0B, inspirationOverlayParamInfo.A0B) || !C24750yX.areEqual(this.A0C, inspirationOverlayParamInfo.A0C) || !C24750yX.areEqual(this.A0E, inspirationOverlayParamInfo.A0E) || !C24750yX.areEqual(this.A0F, inspirationOverlayParamInfo.A0F) || !C24750yX.areEqual(this.A0H, inspirationOverlayParamInfo.A0H) || !C24750yX.areEqual(this.A0I, inspirationOverlayParamInfo.A0I) || !C24750yX.areEqual(this.A0K, inspirationOverlayParamInfo.A0K) || !C24750yX.areEqual(this.A0L, inspirationOverlayParamInfo.A0L) || !C24750yX.areEqual(this.A0M, inspirationOverlayParamInfo.A0M) || !C24750yX.areEqual(this.A0J, inspirationOverlayParamInfo.A0J) || !C24750yX.areEqual(this.A0P, inspirationOverlayParamInfo.A0P) || !C24750yX.areEqual(this.A0N, inspirationOverlayParamInfo.A0N) || !C24750yX.areEqual(this.A0O, inspirationOverlayParamInfo.A0O) || !C24750yX.areEqual(this.A0Q, inspirationOverlayParamInfo.A0Q) || !C24750yX.areEqual(this.A0R, inspirationOverlayParamInfo.A0R) || !C24750yX.areEqual(this.A0S, inspirationOverlayParamInfo.A0S) || !C24750yX.areEqual(this.A0T, inspirationOverlayParamInfo.A0T) || !C24750yX.areEqual(this.A0U, inspirationOverlayParamInfo.A0U)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0U, C2N6.A04(this.A0T, C2N6.A04(this.A0S, C2N6.A04(this.A0R, C2N6.A04(this.A0Q, C2N6.A04(this.A0O, C2N6.A04(this.A0N, C2N6.A04(this.A0P, C2N6.A04(this.A0J, C2N6.A04(this.A0M, C2N6.A04(this.A0L, C2N6.A04(this.A0K, C2N6.A04(this.A0I, C2N6.A04(this.A0H, C2N6.A04(this.A0F, C2N6.A04(this.A0E, C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A0V, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A0G, C2N6.A04(this.A0D, C2N6.A04(this.A01, C2N6.A03(this.A00))))))))))))))))))))))))))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0w(parcel, this.A00, i);
        C18P.A0w(parcel, this.A01, i);
        C18P.A0w(parcel, this.A0D, i);
        C18P.A0w(parcel, this.A0G, i);
        C18P.A0w(parcel, this.A02, i);
        C18P.A0w(parcel, this.A03, i);
        C18P.A0w(parcel, this.A04, i);
        C18P.A0w(parcel, this.A05, i);
        C18P.A0w(parcel, this.A06, i);
        InspirationMusicStickerInfo inspirationMusicStickerInfo = this.A0V;
        if (inspirationMusicStickerInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationMusicStickerInfo.writeToParcel(parcel, i);
        }
        C18P.A0w(parcel, this.A07, i);
        C18P.A0w(parcel, this.A08, i);
        C18P.A0w(parcel, this.A09, i);
        C18P.A0w(parcel, this.A0A, i);
        C18P.A0w(parcel, this.A0B, i);
        C18P.A0w(parcel, this.A0C, i);
        C18P.A0w(parcel, this.A0E, i);
        C18P.A0w(parcel, this.A0F, i);
        C18P.A0w(parcel, this.A0H, i);
        C18P.A0w(parcel, this.A0I, i);
        C18P.A0w(parcel, this.A0K, i);
        C18P.A0w(parcel, this.A0L, i);
        C18P.A0w(parcel, this.A0M, i);
        C18P.A0w(parcel, this.A0J, i);
        C18P.A0w(parcel, this.A0P, i);
        C18P.A0w(parcel, this.A0N, i);
        C18P.A0w(parcel, this.A0O, i);
        C18P.A0w(parcel, this.A0Q, i);
        C18P.A0w(parcel, this.A0R, i);
        C18P.A0w(parcel, this.A0S, i);
        C18P.A0w(parcel, this.A0T, i);
        InspirationVoterRegistrationInfo inspirationVoterRegistrationInfo = this.A0U;
        if (inspirationVoterRegistrationInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeParcelable(inspirationVoterRegistrationInfo, i);
        }
    }
}
