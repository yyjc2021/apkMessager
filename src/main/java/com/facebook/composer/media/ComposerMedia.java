package com.facebook.composer.media;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.composer.camera.logging.InspirationLoggingInfo;
import com.facebook.composer.focuspoint.model.ComposerFocusPoint;
import com.facebook.composer.mediaeffect.model.CreativeFactoryEditingData;
import com.facebook.graphql.model.GraphQLTextWithEntities;
import com.facebook.inspiration.analytics.mediaaccuracy.model.MediaAccuracyMediaTranscodeParams;
import com.facebook.inspiration.contextualmetadata.model.InspirationContextualFeatureInfo;
import com.facebook.inspiration.model.InspirationGenAIMediaUploadInfo;
import com.facebook.inspiration.model.InspirationMultiCaptureState;
import com.facebook.ipc.composer.model.ComposerAffiliateLinksData;
import com.facebook.ipc.composer.model.ComposerCreatorStorefrontData;
import com.facebook.ipc.composer.model.ComposerExternalAudioUsageData;
import com.facebook.ipc.composer.model.ComposerTaggedUser;
import com.facebook.ipc.composer.model.ComposerVideoPollData;
import com.facebook.ipc.inspiration.model.InspirationEditingData;
import com.facebook.ipc.inspiration.model.InspirationMediaState;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.photos.creativeediting.model.CreativeEditingData;
import com.facebook.video.creativeediting.model.VideoCreativeEditingData;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Collections;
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
import p000X.AbstractC57470So1;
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
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C53931QjA;
import p000X.ECJ;
import p000X.ECL;
import p000X.EnumC39391nP;
import p000X.Pg8;
import p000X.SDY;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerMedia implements Parcelable {
    public static volatile GraphQLTextWithEntities A0p;
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(13);
    public int A00;
    public InspirationLoggingInfo A01;
    public ComposerFocusPoint A02;
    public AiComposerMediaAttachmentData A03;
    public ComposerMediaLinkedReelMetaData A04;
    public ComposerMediaMetaAiImagineMetaData A05;
    public ComposerMediaOverlayData A06;
    public CreativeFactoryEditingData A07;
    public GraphQLTextWithEntities A08;
    public MediaAccuracyMediaTranscodeParams A09;
    public Pg8 A0A;
    public InspirationGenAIMediaUploadInfo A0B;
    public InspirationMultiCaptureState A0C;
    public ComposerAffiliateLinksData A0D;
    public ComposerCreatorStorefrontData A0E;
    public ComposerExternalAudioUsageData A0F;
    public ComposerVideoPollData A0G;
    public InspirationEditingData A0H;
    public InspirationMediaState A0I;
    public MediaData A0J;
    public CreativeEditingData A0K;
    public SDY A0L;
    public VideoCreativeEditingData A0M;
    public ImmutableList A0N;
    public ImmutableList A0O;
    public ImmutableList A0P;
    public ImmutableList A0Q;
    public ImmutableList A0R;
    public ImmutableList A0S;
    public ImmutableList A0T;
    public ImmutableMap A0U;
    public Boolean A0V;
    public Boolean A0W;
    public String A0X;
    public String A0Y;
    public String A0Z;
    public String A0a;
    public String A0b;
    public String A0c;
    public String A0d;
    public String A0e;
    public String A0f;
    public String A0g;
    public String A0h;
    public String A0i;
    public Set A0j;
    public boolean A0k;
    public boolean A0l;
    public boolean A0m;
    public boolean A0n;
    public boolean A0o;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:177:0x0018 A[Catch: Exception -> 0x03d9, TryCatch #0 {Exception -> 0x03d9, blocks: (B:173:0x0005, B:175:0x000d, B:176:0x0015, B:177:0x0018, B:181:0x0025, B:183:0x002d, B:184:0x0038, B:186:0x0040, B:187:0x004c, B:189:0x0054, B:190:0x005f, B:192:0x0067, B:193:0x006e, B:195:0x0076, B:196:0x0080, B:198:0x0088, B:199:0x0090, B:201:0x0098, B:202:0x00a0, B:204:0x00a9, B:205:0x00b7, B:207:0x00c0, B:208:0x00cc, B:210:0x00d4, B:211:0x00e0, B:213:0x00e8, B:214:0x00f4, B:216:0x00fc, B:217:0x0108, B:219:0x0110, B:220:0x0118, B:222:0x0120, B:223:0x0128, B:225:0x0130, B:226:0x0138, B:228:0x0140, B:229:0x014c, B:231:0x0154, B:232:0x015c, B:234:0x0164, B:235:0x016c, B:237:0x0175, B:238:0x0185, B:240:0x018e, B:241:0x019a, B:243:0x01a2, B:244:0x01af, B:246:0x01b7, B:247:0x01bf, B:249:0x01c7, B:250:0x01cf, B:252:0x01d7, B:253:0x01e3, B:255:0x01eb, B:256:0x01f7, B:258:0x01ff, B:259:0x0207, B:261:0x020f, B:262:0x021b, B:264:0x0224, B:265:0x022c, B:267:0x0234, B:268:0x0240, B:270:0x0246, B:271:0x024e, B:273:0x0256, B:274:0x0262, B:276:0x026a, B:277:0x0279, B:279:0x0281, B:280:0x0289, B:282:0x0291, B:283:0x029d, B:285:0x02a6, B:286:0x02b4, B:288:0x02bc, B:289:0x02c4, B:291:0x02cd, B:292:0x02db, B:294:0x02e3, B:295:0x02eb, B:297:0x02f4, B:298:0x0300, B:300:0x0308, B:301:0x0314, B:303:0x031c, B:304:0x0324, B:306:0x032c, B:307:0x0338, B:309:0x0340, B:310:0x034c, B:312:0x0354, B:313:0x035c, B:315:0x0364, B:316:0x0370, B:318:0x0378, B:319:0x038b, B:321:0x0393, B:322:0x039b, B:324:0x03a3, B:325:0x03af, B:327:0x03b7, B:328:0x03bf, B:330:0x03c8, B:178:0x001b), top: B:336:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C53931QjA c53931QjA = new C53931QjA();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2023177363:
                                if (!strA0q.equals("undo_stack")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    c53931QjA.A04(AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationEditingData.class));
                                    break;
                                }
                            case -2005255391:
                                if (strA0q.equals("ad_client_token")) {
                                    c53931QjA.A0X = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1959841760:
                                if (strA0q.equals("imagine_media_meta_data")) {
                                    c53931QjA.A05 = (ComposerMediaMetaAiImagineMetaData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerMediaMetaAiImagineMetaData.class);
                                    break;
                                }
                                break;
                            case -1893603892:
                                if (strA0q.equals("background_id")) {
                                    c53931QjA.A0Z = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1808737821:
                                if (strA0q.equals("dubbing_lang_code_to_audio_handle_map")) {
                                    ImmutableMap immutableMapA0Z = AbstractC50866Og1.A0Z(abstractC78133k5, c4mv, C38151ky.A03(String.class), String.class);
                                    c53931QjA.A0U = immutableMapA0Z;
                                    C2N6.A07(immutableMapA0Z, "dubbingLangCodeToAudioHandleMap");
                                    break;
                                }
                                break;
                            case -1686090354:
                                if (strA0q.equals("creator_storefront_data")) {
                                    c53931QjA.A0E = (ComposerCreatorStorefrontData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerCreatorStorefrontData.class);
                                    break;
                                }
                                break;
                            case -1605373729:
                                if (strA0q.equals("auto_captions_enabled")) {
                                    c53931QjA.A0V = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1543692093:
                                if (strA0q.equals("inspiration_logging_info")) {
                                    c53931QjA.A01 = (InspirationLoggingInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationLoggingInfo.class);
                                    break;
                                }
                                break;
                            case -1438168556:
                                if (strA0q.equals("ai_media_attachment_data")) {
                                    c53931QjA.A03 = (AiComposerMediaAttachmentData) AbstractC39481nm.A03(abstractC78133k5, c4mv, AiComposerMediaAttachmentData.class);
                                    break;
                                }
                                break;
                            case -1405347055:
                                if (strA0q.equals("custom_alt_text")) {
                                    c53931QjA.A0b = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1398256251:
                                if (strA0q.equals("external_audio_usage_data")) {
                                    c53931QjA.A0F = (ComposerExternalAudioUsageData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerExternalAudioUsageData.class);
                                    break;
                                }
                                break;
                            case -1276602435:
                                if (strA0q.equals("video_creative_editing_data")) {
                                    c53931QjA.A0M = (VideoCreativeEditingData) AbstractC39481nm.A03(abstractC78133k5, c4mv, VideoCreativeEditingData.class);
                                    break;
                                }
                                break;
                            case -930630555:
                                if (strA0q.equals("is_shared_from_story")) {
                                    c53931QjA.A0o = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -789904279:
                                if (strA0q.equals("video_collaborators")) {
                                    ImmutableList immutableListA0X = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    c53931QjA.A0S = immutableListA0X;
                                    C2N6.A07(immutableListA0X, "videoCollaborators");
                                    break;
                                }
                                break;
                            case -677358073:
                                if (strA0q.equals("optimistic_photo_upload_handle")) {
                                    c53931QjA.A0e = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -250679589:
                                if (strA0q.equals("video_list_ids")) {
                                    ImmutableList immutableListA0X2 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    c53931QjA.A0T = immutableListA0X2;
                                    C2N6.A07(immutableListA0X2, "videoListIds");
                                    break;
                                }
                                break;
                            case -184192746:
                                if (strA0q.equals("media_accuracy_media_transcode_params")) {
                                    c53931QjA.A09 = (MediaAccuracyMediaTranscodeParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, MediaAccuracyMediaTranscodeParams.class);
                                    break;
                                }
                                break;
                            case -78141654:
                                if (strA0q.equals("enable_require_review_for_dubbing")) {
                                    c53931QjA.A0l = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -66632341:
                                if (strA0q.equals("contextual_features")) {
                                    ImmutableList immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationContextualFeatureInfo.class);
                                    c53931QjA.A0N = immutableListA01;
                                    C2N6.A07(immutableListA01, "contextualFeatures");
                                    break;
                                }
                                break;
                            case -6698642:
                                if (strA0q.equals("gen_a_i_media_upload_info")) {
                                    c53931QjA.A0B = (InspirationGenAIMediaUploadInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationGenAIMediaUploadInfo.class);
                                    break;
                                }
                                break;
                            case 3355:
                                if (AbstractC44810L6p.A1V(strA0q)) {
                                    c53931QjA.A00 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 97604824:
                                if (strA0q.equals("focus")) {
                                    c53931QjA.A02 = (ComposerFocusPoint) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerFocusPoint.class);
                                    break;
                                }
                                break;
                            case 110371416:
                                if (strA0q.equals("title")) {
                                    c53931QjA.A0h = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 123131553:
                                if (strA0q.equals("inspiration_media_state")) {
                                    c53931QjA.A0I = (InspirationMediaState) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationMediaState.class);
                                    break;
                                }
                                break;
                            case 172932703:
                                if (strA0q.equals("campaign_i_d")) {
                                    c53931QjA.A0a = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 285447737:
                                if (strA0q.equals("overlay_data")) {
                                    c53931QjA.A06 = (ComposerMediaOverlayData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerMediaOverlayData.class);
                                    break;
                                }
                                break;
                            case 302529701:
                                if (strA0q.equals("linked_reel_meta_data")) {
                                    c53931QjA.A04 = (ComposerMediaLinkedReelMetaData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerMediaLinkedReelMetaData.class);
                                    break;
                                }
                                break;
                            case 385219630:
                                if (strA0q.equals("is_shared_from_feed")) {
                                    c53931QjA.A0m = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 468080310:
                                if (strA0q.equals("goodwill_video_campaign_id")) {
                                    c53931QjA.A0c = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 552573414:
                                if (strA0q.equals("caption")) {
                                    c53931QjA.A01((GraphQLTextWithEntities) AbstractC39481nm.A03(abstractC78133k5, c4mv, GraphQLTextWithEntities.class));
                                    break;
                                }
                                break;
                            case 645590132:
                                if (strA0q.equals("tagged_place")) {
                                    c53931QjA.A0L = (SDY) AbstractC39481nm.A03(abstractC78133k5, c4mv, SDY.class);
                                    break;
                                }
                                break;
                            case 650420597:
                                if (strA0q.equals("tagged_users")) {
                                    ImmutableList immutableListA012 = AbstractC39481nm.A01(abstractC78133k5, c4mv, ComposerTaggedUser.class);
                                    c53931QjA.A0Q = immutableListA012;
                                    C2N6.A07(immutableListA012, "taggedUsers");
                                    break;
                                }
                                break;
                            case 711124916:
                                if (strA0q.equals("captions_review_required")) {
                                    c53931QjA.A0W = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 822808161:
                                if (strA0q.equals("is_shared_from_non_public_story")) {
                                    c53931QjA.A0n = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 990955926:
                                if (strA0q.equals("creative_factory_editing_data")) {
                                    c53931QjA.A07 = (CreativeFactoryEditingData) AbstractC39481nm.A03(abstractC78133k5, c4mv, CreativeFactoryEditingData.class);
                                    break;
                                }
                                break;
                            case 1242505643:
                                if (strA0q.equals("ar_ads_encoded_token")) {
                                    c53931QjA.A0Y = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1361461465:
                                if (strA0q.equals("preferred_thumbnail_handle")) {
                                    c53931QjA.A0f = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1398498307:
                                if (strA0q.equals("enable_lip_sync")) {
                                    c53931QjA.A0k = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1607114881:
                                if (strA0q.equals("creative_editing_data")) {
                                    c53931QjA.A0K = (CreativeEditingData) AbstractC39481nm.A03(abstractC78133k5, c4mv, CreativeEditingData.class);
                                    break;
                                }
                                break;
                            case 1623707901:
                                if (strA0q.equals("inspiration_multi_capture_state")) {
                                    c53931QjA.A0C = (InspirationMultiCaptureState) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationMultiCaptureState.class);
                                    break;
                                }
                                break;
                            case 1637424149:
                                if (strA0q.equals("layout_mode_used_for_capture")) {
                                    c53931QjA.A0A = (Pg8) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pg8.class);
                                    break;
                                }
                                break;
                            case 1899168102:
                                if (strA0q.equals("video_poll_data")) {
                                    c53931QjA.A0G = (ComposerVideoPollData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerVideoPollData.class);
                                    break;
                                }
                                break;
                            case 1910659333:
                                if (strA0q.equals("video_upload_quality")) {
                                    String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    c53931QjA.A0i = strA04;
                                    C2N6.A07(strA04, "videoUploadQuality");
                                    break;
                                }
                                break;
                            case 1926017912:
                                if (strA0q.equals("source_language_for_dubbing")) {
                                    c53931QjA.A0g = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1939375909:
                                if (strA0q.equals("media_data")) {
                                    c53931QjA.A02(AbstractC50866Og1.A0U(abstractC78133k5, c4mv));
                                    break;
                                }
                                break;
                            case 1948551431:
                                if (strA0q.equals("redo_stack")) {
                                    c53931QjA.A03(AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationEditingData.class));
                                    break;
                                }
                                break;
                            case 1998579103:
                                if (strA0q.equals("linked_video_target_id")) {
                                    c53931QjA.A0d = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 2019032358:
                                if (strA0q.equals("inspiration_editing_data")) {
                                    c53931QjA.A0H = (InspirationEditingData) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationEditingData.class);
                                    break;
                                }
                                break;
                            case 2070942917:
                                if (strA0q.equals("dubbing_selected_languages")) {
                                    ImmutableList immutableListA0X3 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    c53931QjA.A0O = immutableListA0X3;
                                    C2N6.A07(immutableListA0X3, "dubbingSelectedLanguages");
                                    break;
                                }
                                break;
                            case 2090250914:
                                if (strA0q.equals("affiliate_links_data")) {
                                    c53931QjA.A0D = (ComposerAffiliateLinksData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerAffiliateLinksData.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerMedia.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new ComposerMedia(c53931QjA);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerMedia composerMedia = (ComposerMedia) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "ad_client_token", composerMedia.A0X);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMedia.A0D, "affiliate_links_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMedia.A03, "ai_media_attachment_data");
            AbstractC39481nm.A0E(c4mk, "ar_ads_encoded_token", composerMedia.A0Y);
            AbstractC39481nm.A09(c4mk, composerMedia.A0V, "auto_captions_enabled");
            AbstractC39481nm.A0E(c4mk, "background_id", composerMedia.A0Z);
            AbstractC39481nm.A0E(c4mk, "campaign_i_d", composerMedia.A0a);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMedia.A00(), "caption");
            AbstractC39481nm.A09(c4mk, composerMedia.A0W, "captions_review_required");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "contextual_features", composerMedia.A0N);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMedia.A0K, "creative_editing_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMedia.A07, "creative_factory_editing_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMedia.A0E, "creator_storefront_data");
            AbstractC39481nm.A0E(c4mk, "custom_alt_text", composerMedia.A0b);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMedia.A0U, "dubbing_lang_code_to_audio_handle_map");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "dubbing_selected_languages", composerMedia.A0O);
            boolean z = composerMedia.A0k;
            c4mk.A16("enable_lip_sync");
            c4mk.A1D(z);
            boolean z2 = composerMedia.A0l;
            c4mk.A16("enable_require_review_for_dubbing");
            c4mk.A1D(z2);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMedia.A0F, "external_audio_usage_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMedia.A02, "focus");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMedia.A0B, "gen_a_i_media_upload_info");
            AbstractC39481nm.A0E(c4mk, "goodwill_video_campaign_id", composerMedia.A0c);
            int i = composerMedia.A00;
            c4mk.A16("id");
            c4mk.A0q(i);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMedia.A05, "imagine_media_meta_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMedia.A0H, "inspiration_editing_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMedia.A01, "inspiration_logging_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMedia.A0I, "inspiration_media_state");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMedia.A0C, "inspiration_multi_capture_state");
            boolean z3 = composerMedia.A0m;
            c4mk.A16("is_shared_from_feed");
            c4mk.A1D(z3);
            boolean z4 = composerMedia.A0n;
            c4mk.A16("is_shared_from_non_public_story");
            c4mk.A1D(z4);
            boolean z5 = composerMedia.A0o;
            c4mk.A16("is_shared_from_story");
            c4mk.A1D(z5);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMedia.A0A, "layout_mode_used_for_capture");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMedia.A04, "linked_reel_meta_data");
            AbstractC39481nm.A0E(c4mk, "linked_video_target_id", composerMedia.A0d);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMedia.A09, "media_accuracy_media_transcode_params");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMedia.A01(), "media_data");
            AbstractC39481nm.A0E(c4mk, "optimistic_photo_upload_handle", composerMedia.A0e);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMedia.A06, "overlay_data");
            AbstractC39481nm.A0E(c4mk, "preferred_thumbnail_handle", composerMedia.A0f);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "redo_stack", composerMedia.A0P);
            AbstractC39481nm.A0E(c4mk, "source_language_for_dubbing", composerMedia.A0g);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMedia.A0L, "tagged_place");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "tagged_users", composerMedia.A0Q);
            AbstractC39481nm.A0E(c4mk, "title", composerMedia.A0h);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "undo_stack", composerMedia.A0R);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "video_collaborators", composerMedia.A0S);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMedia.A0M, "video_creative_editing_data");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "video_list_ids", composerMedia.A0T);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMedia.A0G, "video_poll_data");
            AbstractC39481nm.A0E(c4mk, "video_upload_quality", composerMedia.A0i);
            c4mk.A0j();
        }
    }

    public ComposerMedia(C53931QjA c53931QjA) {
        this.A0X = c53931QjA.A0X;
        this.A0D = c53931QjA.A0D;
        this.A03 = c53931QjA.A03;
        this.A0Y = c53931QjA.A0Y;
        this.A0V = c53931QjA.A0V;
        this.A0Z = c53931QjA.A0Z;
        this.A0a = c53931QjA.A0a;
        this.A08 = c53931QjA.A08;
        this.A0W = c53931QjA.A0W;
        ImmutableList immutableList = c53931QjA.A0N;
        C2N6.A07(immutableList, "contextualFeatures");
        this.A0N = immutableList;
        this.A0K = c53931QjA.A0K;
        this.A07 = c53931QjA.A07;
        this.A0E = c53931QjA.A0E;
        this.A0b = c53931QjA.A0b;
        ImmutableMap immutableMap = c53931QjA.A0U;
        C2N6.A07(immutableMap, "dubbingLangCodeToAudioHandleMap");
        this.A0U = immutableMap;
        ImmutableList immutableList2 = c53931QjA.A0O;
        C2N6.A07(immutableList2, "dubbingSelectedLanguages");
        this.A0O = immutableList2;
        this.A0k = c53931QjA.A0k;
        this.A0l = c53931QjA.A0l;
        this.A0F = c53931QjA.A0F;
        this.A02 = c53931QjA.A02;
        this.A0B = c53931QjA.A0B;
        this.A0c = c53931QjA.A0c;
        this.A00 = c53931QjA.A00;
        this.A05 = c53931QjA.A05;
        this.A0H = c53931QjA.A0H;
        this.A01 = c53931QjA.A01;
        this.A0I = c53931QjA.A0I;
        this.A0C = c53931QjA.A0C;
        this.A0m = c53931QjA.A0m;
        this.A0n = c53931QjA.A0n;
        this.A0o = c53931QjA.A0o;
        this.A0A = c53931QjA.A0A;
        this.A04 = c53931QjA.A04;
        this.A0d = c53931QjA.A0d;
        this.A09 = c53931QjA.A09;
        this.A0J = c53931QjA.A0J;
        this.A0e = c53931QjA.A0e;
        this.A06 = c53931QjA.A06;
        this.A0f = c53931QjA.A0f;
        ImmutableList immutableList3 = c53931QjA.A0P;
        C2N6.A07(immutableList3, "redoStack");
        this.A0P = immutableList3;
        this.A0g = c53931QjA.A0g;
        this.A0L = c53931QjA.A0L;
        ImmutableList immutableList4 = c53931QjA.A0Q;
        C2N6.A07(immutableList4, "taggedUsers");
        this.A0Q = immutableList4;
        this.A0h = c53931QjA.A0h;
        ImmutableList immutableList5 = c53931QjA.A0R;
        C2N6.A07(immutableList5, "undoStack");
        this.A0R = immutableList5;
        ImmutableList immutableList6 = c53931QjA.A0S;
        C2N6.A07(immutableList6, "videoCollaborators");
        this.A0S = immutableList6;
        this.A0M = c53931QjA.A0M;
        ImmutableList immutableList7 = c53931QjA.A0T;
        C2N6.A07(immutableList7, "videoListIds");
        this.A0T = immutableList7;
        this.A0G = c53931QjA.A0G;
        String str = c53931QjA.A0i;
        C2N6.A07(str, "videoUploadQuality");
        this.A0i = str;
        this.A0j = Collections.unmodifiableSet(c53931QjA.A0j);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public GraphQLTextWithEntities A00() {
        if (this.A0j.contains("caption")) {
            return this.A08;
        }
        if (A0p == null) {
            synchronized (this) {
                if (A0p == null) {
                    GraphQLTextWithEntities graphQLTextWithEntitiesA00 = AbstractC57470So1.A00("");
                    C24750yX.A0C(graphQLTextWithEntitiesA00);
                    A0p = graphQLTextWithEntitiesA00;
                }
            }
        }
        return A0p;
    }

    public MediaData A01() {
        if (this.A0j.contains("mediaData")) {
            return this.A0J;
        }
        synchronized (this) {
            throw AnonymousClass001.A0R("Media data should not be null");
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerMedia) {
                ComposerMedia composerMedia = (ComposerMedia) obj;
                if (!C24750yX.areEqual(this.A0X, composerMedia.A0X) || !C24750yX.areEqual(this.A0D, composerMedia.A0D) || !C24750yX.areEqual(this.A03, composerMedia.A03) || !C24750yX.areEqual(this.A0Y, composerMedia.A0Y) || !C24750yX.areEqual(this.A0V, composerMedia.A0V) || !C24750yX.areEqual(this.A0Z, composerMedia.A0Z) || !C24750yX.areEqual(this.A0a, composerMedia.A0a) || !C24750yX.areEqual(A00(), composerMedia.A00()) || !C24750yX.areEqual(this.A0W, composerMedia.A0W) || !C24750yX.areEqual(this.A0N, composerMedia.A0N) || !C24750yX.areEqual(this.A0K, composerMedia.A0K) || !C24750yX.areEqual(this.A07, composerMedia.A07) || !C24750yX.areEqual(this.A0E, composerMedia.A0E) || !C24750yX.areEqual(this.A0b, composerMedia.A0b) || !C24750yX.areEqual(this.A0U, composerMedia.A0U) || !C24750yX.areEqual(this.A0O, composerMedia.A0O) || this.A0k != composerMedia.A0k || this.A0l != composerMedia.A0l || !C24750yX.areEqual(this.A0F, composerMedia.A0F) || !C24750yX.areEqual(this.A02, composerMedia.A02) || !C24750yX.areEqual(this.A0B, composerMedia.A0B) || !C24750yX.areEqual(this.A0c, composerMedia.A0c) || this.A00 != composerMedia.A00 || !C24750yX.areEqual(this.A05, composerMedia.A05) || !C24750yX.areEqual(this.A0H, composerMedia.A0H) || !C24750yX.areEqual(this.A01, composerMedia.A01) || !C24750yX.areEqual(this.A0I, composerMedia.A0I) || !C24750yX.areEqual(this.A0C, composerMedia.A0C) || this.A0m != composerMedia.A0m || this.A0n != composerMedia.A0n || this.A0o != composerMedia.A0o || this.A0A != composerMedia.A0A || !C24750yX.areEqual(this.A04, composerMedia.A04) || !C24750yX.areEqual(this.A0d, composerMedia.A0d) || !C24750yX.areEqual(this.A09, composerMedia.A09) || !C24750yX.areEqual(A01(), composerMedia.A01()) || !C24750yX.areEqual(this.A0e, composerMedia.A0e) || !C24750yX.areEqual(this.A06, composerMedia.A06) || !C24750yX.areEqual(this.A0f, composerMedia.A0f) || !C24750yX.areEqual(this.A0P, composerMedia.A0P) || !C24750yX.areEqual(this.A0g, composerMedia.A0g) || !C24750yX.areEqual(this.A0L, composerMedia.A0L) || !C24750yX.areEqual(this.A0Q, composerMedia.A0Q) || !C24750yX.areEqual(this.A0h, composerMedia.A0h) || !C24750yX.areEqual(this.A0R, composerMedia.A0R) || !C24750yX.areEqual(this.A0S, composerMedia.A0S) || !C24750yX.areEqual(this.A0M, composerMedia.A0M) || !C24750yX.areEqual(this.A0T, composerMedia.A0T) || !C24750yX.areEqual(this.A0G, composerMedia.A0G) || !C24750yX.areEqual(this.A0i, composerMedia.A0i)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0i, C2N6.A04(this.A0G, C2N6.A04(this.A0T, C2N6.A04(this.A0M, C2N6.A04(this.A0S, C2N6.A04(this.A0R, C2N6.A04(this.A0h, C2N6.A04(this.A0Q, C2N6.A04(this.A0L, C2N6.A04(this.A0g, C2N6.A04(this.A0P, C2N6.A04(this.A0f, C2N6.A04(this.A06, C2N6.A04(this.A0e, C2N6.A04(A01(), C2N6.A04(this.A09, C2N6.A04(this.A0d, C2N6.A04(this.A04, (C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A0C, C2N6.A04(this.A0I, C2N6.A04(this.A01, C2N6.A04(this.A0H, C2N6.A04(this.A05, (C2N6.A04(this.A0c, C2N6.A04(this.A0B, C2N6.A04(this.A02, C2N6.A04(this.A0F, C2N6.A02(C2N6.A02(C2N6.A04(this.A0O, C2N6.A04(this.A0U, C2N6.A04(this.A0b, C2N6.A04(this.A0E, C2N6.A04(this.A07, C2N6.A04(this.A0K, C2N6.A04(this.A0N, C2N6.A04(this.A0W, C2N6.A04(A00(), C2N6.A04(this.A0a, C2N6.A04(this.A0Z, C2N6.A04(this.A0V, C2N6.A04(this.A0Y, C2N6.A04(this.A03, C2N6.A04(this.A0D, C2N6.A03(this.A0X)))))))))))))))), this.A0k), this.A0l))))) * 31) + this.A00))))), this.A0m), this.A0n), this.A0o) * 31) + AbstractC165647oU.A08(this.A0A)))))))))))))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A0X);
        ComposerAffiliateLinksData composerAffiliateLinksData = this.A0D;
        if (composerAffiliateLinksData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerAffiliateLinksData.writeToParcel(parcel, i);
        }
        C18P.A0w(parcel, this.A03, i);
        C18P.A10(parcel, this.A0Y);
        AbstractC93764aE.A0o(parcel, this.A0V);
        C18P.A10(parcel, this.A0Z);
        C18P.A10(parcel, this.A0a);
        AbstractC44815L6u.A0x(parcel, this.A08);
        AbstractC93764aE.A0o(parcel, this.A0W);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A0N);
        while (c4ggA0a.hasNext()) {
            ((InspirationContextualFeatureInfo) c4ggA0a.next()).writeToParcel(parcel, i);
        }
        CreativeEditingData creativeEditingData = this.A0K;
        if (creativeEditingData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            creativeEditingData.writeToParcel(parcel, i);
        }
        CreativeFactoryEditingData creativeFactoryEditingData = this.A07;
        if (creativeFactoryEditingData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            creativeFactoryEditingData.writeToParcel(parcel, i);
        }
        ComposerCreatorStorefrontData composerCreatorStorefrontData = this.A0E;
        if (composerCreatorStorefrontData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerCreatorStorefrontData.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A0b);
        C4GG c4ggA0Y = ECJ.A0Y(parcel, this.A0U);
        while (c4ggA0Y.hasNext()) {
            parcel.writeString((String) ECL.A0B(parcel, c4ggA0Y));
        }
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A0O);
        while (c4ggA0a2.hasNext()) {
            C18O.A0z(parcel, c4ggA0a2);
        }
        parcel.writeInt(this.A0k ? 1 : 0);
        parcel.writeInt(this.A0l ? 1 : 0);
        ComposerExternalAudioUsageData composerExternalAudioUsageData = this.A0F;
        if (composerExternalAudioUsageData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerExternalAudioUsageData.writeToParcel(parcel, i);
        }
        ComposerFocusPoint composerFocusPoint = this.A02;
        if (composerFocusPoint == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerFocusPoint.writeToParcel(parcel, i);
        }
        InspirationGenAIMediaUploadInfo inspirationGenAIMediaUploadInfo = this.A0B;
        if (inspirationGenAIMediaUploadInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationGenAIMediaUploadInfo.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A0c);
        parcel.writeInt(this.A00);
        C18P.A0w(parcel, this.A05, i);
        InspirationEditingData inspirationEditingData = this.A0H;
        if (inspirationEditingData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationEditingData.writeToParcel(parcel, i);
        }
        InspirationLoggingInfo inspirationLoggingInfo = this.A01;
        if (inspirationLoggingInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationLoggingInfo.writeToParcel(parcel, i);
        }
        InspirationMediaState inspirationMediaState = this.A0I;
        if (inspirationMediaState == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationMediaState.writeToParcel(parcel, i);
        }
        InspirationMultiCaptureState inspirationMultiCaptureState = this.A0C;
        if (inspirationMultiCaptureState == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationMultiCaptureState.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A0m ? 1 : 0);
        parcel.writeInt(this.A0n ? 1 : 0);
        parcel.writeInt(this.A0o ? 1 : 0);
        C18P.A0x(parcel, this.A0A);
        C18P.A0w(parcel, this.A04, i);
        C18P.A10(parcel, this.A0d);
        MediaAccuracyMediaTranscodeParams mediaAccuracyMediaTranscodeParams = this.A09;
        if (mediaAccuracyMediaTranscodeParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mediaAccuracyMediaTranscodeParams.writeToParcel(parcel, i);
        }
        AbstractC50866Og1.A0z(parcel, this.A0J, i);
        C18P.A10(parcel, this.A0e);
        C18P.A0w(parcel, this.A06, i);
        C18P.A10(parcel, this.A0f);
        C4GG c4ggA0a3 = C18P.A0a(parcel, this.A0P);
        while (c4ggA0a3.hasNext()) {
            ((InspirationEditingData) c4ggA0a3.next()).writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A0g);
        AbstractC44815L6u.A0x(parcel, this.A0L);
        C4GG c4ggA0a4 = C18P.A0a(parcel, this.A0Q);
        while (c4ggA0a4.hasNext()) {
            ((ComposerTaggedUser) c4ggA0a4.next()).writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A0h);
        C4GG c4ggA0a5 = C18P.A0a(parcel, this.A0R);
        while (c4ggA0a5.hasNext()) {
            ((InspirationEditingData) c4ggA0a5.next()).writeToParcel(parcel, i);
        }
        C4GG c4ggA0a6 = C18P.A0a(parcel, this.A0S);
        while (c4ggA0a6.hasNext()) {
            C18O.A0z(parcel, c4ggA0a6);
        }
        VideoCreativeEditingData videoCreativeEditingData = this.A0M;
        if (videoCreativeEditingData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            videoCreativeEditingData.writeToParcel(parcel, i);
        }
        C4GG c4ggA0a7 = C18P.A0a(parcel, this.A0T);
        while (c4ggA0a7.hasNext()) {
            C18O.A0z(parcel, c4ggA0a7);
        }
        ComposerVideoPollData composerVideoPollData = this.A0G;
        if (composerVideoPollData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerVideoPollData.writeToParcel(parcel, i);
        }
        parcel.writeString(this.A0i);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0j);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
