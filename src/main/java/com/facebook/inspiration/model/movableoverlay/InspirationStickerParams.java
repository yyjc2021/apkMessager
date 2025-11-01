package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.model.movableoverlay.caption.InspirationCaptionStickerInfo;
import com.facebook.inspiration.model.movableoverlay.music.InspirationMusicStickerInfo;
import com.facebook.inspiration.model.movableoverlay.timedelements.InspirationTimedElementParams;
import com.facebook.ipc.composer.model.DateStickerOverlay;
import com.facebook.ipc.inspiration.config.rms.MediaStickerPlaceholderModel;
import com.facebook.ipc.media.data.metaverse.MetaGalleryMetadata;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165597oP;
import p000X.AbstractC165647oU;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44814L6t;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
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
import p000X.C53943QjU;
import p000X.C54145QqH;
import p000X.ECJ;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.InterfaceC56026RuX;
import p000X.PhX;
import p000X.Pj6;
import p000X.PxU;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationStickerParams implements InterfaceC56026RuX, Parcelable {
    public static volatile Pj6 A1Q;
    public static volatile PhX A1R;
    public static volatile SnapbackStrategy A1S;
    public static volatile PersistableRect A1T;
    public static volatile String A1U;
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(77);
    public double A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public long A0B;
    public Pj6 A0C;
    public Pj6 A0D;
    public PhX A0E;
    public AddYoursParticipationInfo A0F;
    public AddYoursTemplateParticipationInfo A0G;
    public CreateStickerInfo A0H;
    public InspirationAIStylesInfo A0I;
    public InspirationBloksStickerInfo A0J;
    public InspirationEventInfo A0K;
    public InspirationFeelingsInfo A0L;
    public InspirationFundraiserInfo A0M;
    public InspirationGiphyInfo A0N;
    public InspirationHashtagStickerOverlayInfo A0O;
    public InspirationLazyStickerStyleInfo A0P;
    public InspirationLinkInfo A0Q;
    public InspirationOverlayFeedRemixStickerInfo A0R;
    public InspirationPollInfo A0S;
    public InspirationProductInfo A0T;
    public InspirationReshareInfo A0U;
    public InspirationStaticStickerInfo A0V;
    public InspirationStickerLocationInfo A0W;
    public InspirationStickerNameInfo A0X;
    public InspirationVoterRegistrationInfo A0Y;
    public InspirationWeatherInfo A0Z;
    public InspirationWhatsappInfo A0a;
    public SnapbackStrategy A0b;
    public InspirationCaptionStickerInfo A0c;
    public InspirationMusicStickerInfo A0d;
    public InspirationTimedElementParams A0e;
    public DateStickerOverlay A0f;
    public MediaStickerPlaceholderModel A0g;
    public MetaGalleryMetadata A0h;
    public PersistableRect A0i;
    public ImmutableList A0j;
    public ImmutableList A0k;
    public ImmutableList A0l;
    public ImmutableList A0m;
    public Float A0n;
    public Float A0o;
    public Long A0p;
    public String A0q;
    public String A0r;
    public String A0s;
    public String A0t;
    public String A0u;
    public String A0v;
    public String A0w;
    public String A0x;
    public String A0y;
    public String A0z;
    public String A10;
    public String A11;
    public String A12;
    public String A13;
    public String A14;
    public Set A15;
    public boolean A16;
    public boolean A17;
    public boolean A18;
    public boolean A19;
    public boolean A1A;
    public boolean A1B;
    public boolean A1C;
    public boolean A1D;
    public boolean A1E;
    public boolean A1F;
    public boolean A1G;
    public boolean A1H;
    public boolean A1I;
    public boolean A1J;
    public boolean A1K;
    public boolean A1L;
    public boolean A1M;
    public boolean A1N;
    public boolean A1O;
    public boolean A1P;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:288:0x0018 A[Catch: Exception -> 0x0645, TryCatch #0 {Exception -> 0x0645, blocks: (B:284:0x0005, B:286:0x000d, B:287:0x0015, B:288:0x0018, B:292:0x0025, B:294:0x002d, B:295:0x0038, B:297:0x0040, B:298:0x0047, B:300:0x004f, B:301:0x005a, B:303:0x0062, B:304:0x0069, B:306:0x0071, B:307:0x0078, B:309:0x0080, B:310:0x008b, B:312:0x0093, B:313:0x009a, B:315:0x00a2, B:316:0x00ab, B:318:0x00b3, B:319:0x00c0, B:321:0x00c9, B:322:0x00d1, B:324:0x00d9, B:325:0x00e5, B:327:0x00ed, B:328:0x00f5, B:330:0x00fd, B:331:0x0109, B:333:0x0112, B:334:0x0122, B:336:0x012a, B:337:0x0132, B:339:0x013a, B:340:0x0142, B:342:0x014a, B:343:0x0156, B:345:0x015e, B:346:0x0166, B:348:0x016e, B:349:0x017b, B:351:0x0183, B:352:0x0190, B:354:0x0198, B:355:0x01a0, B:357:0x01a8, B:358:0x01b0, B:360:0x01b8, B:361:0x01c0, B:363:0x01c8, B:364:0x01d0, B:366:0x01d8, B:367:0x01e0, B:369:0x01e8, B:370:0x01f0, B:372:0x01f8, B:373:0x0204, B:375:0x020c, B:376:0x0218, B:378:0x0220, B:379:0x022c, B:381:0x0234, B:382:0x023c, B:384:0x0244, B:385:0x0250, B:387:0x0259, B:388:0x0261, B:390:0x026a, B:391:0x0272, B:393:0x027a, B:394:0x0282, B:396:0x028a, B:397:0x0292, B:399:0x029a, B:400:0x02a6, B:402:0x02ae, B:403:0x02ba, B:405:0x02c2, B:406:0x02ce, B:408:0x02d6, B:409:0x02de, B:411:0x02e7, B:412:0x02ef, B:414:0x02f7, B:415:0x02ff, B:417:0x0308, B:418:0x0314, B:420:0x031d, B:421:0x0326, B:423:0x032e, B:424:0x033a, B:426:0x0342, B:427:0x034a, B:429:0x0352, B:430:0x035a, B:432:0x0362, B:433:0x036e, B:435:0x0377, B:436:0x037f, B:438:0x0387, B:439:0x038f, B:441:0x0397, B:442:0x039f, B:444:0x03a7, B:445:0x03af, B:447:0x03b7, B:448:0x03c3, B:450:0x03cb, B:451:0x03d3, B:453:0x03dc, B:454:0x03e5, B:456:0x03ed, B:457:0x03f5, B:459:0x03fd, B:460:0x0409, B:462:0x0411, B:463:0x0419, B:465:0x0421, B:466:0x042d, B:468:0x0435, B:469:0x0444, B:471:0x044c, B:472:0x0454, B:474:0x045c, B:475:0x0468, B:477:0x0470, B:478:0x047c, B:480:0x0484, B:481:0x0490, B:483:0x0498, B:484:0x04a4, B:486:0x04ac, B:487:0x04b4, B:489:0x04bc, B:490:0x04c4, B:492:0x04cc, B:493:0x04d4, B:495:0x04dc, B:496:0x04e8, B:498:0x04f0, B:499:0x04f8, B:501:0x0504, B:502:0x050c, B:504:0x0514, B:505:0x051c, B:507:0x0524, B:508:0x052c, B:510:0x0534, B:511:0x0540, B:513:0x0548, B:514:0x0550, B:516:0x0558, B:517:0x0564, B:519:0x056c, B:520:0x0578, B:522:0x0580, B:523:0x058c, B:525:0x0594, B:526:0x059c, B:528:0x05a4, B:529:0x05b0, B:531:0x05b8, B:532:0x05c0, B:534:0x05c8, B:535:0x05d0, B:537:0x05d8, B:538:0x05e7, B:540:0x05ef, B:541:0x05fc, B:543:0x0604, B:544:0x060d, B:546:0x0615, B:547:0x061e, B:549:0x0627, B:550:0x062f, B:552:0x0637, B:289:0x001b), top: B:558:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C53943QjU c53943QjU = new C53943QjU();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2100961746:
                                if (!strA0q.equals("selected_index")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    c53943QjU.A08 = abstractC78133k5.A1y();
                                    break;
                                }
                            case -2067408082:
                                if (strA0q.equals("time_created_ns")) {
                                    c53943QjU.A0B = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case -2037673351:
                                if (strA0q.equals("sticker_creation_source")) {
                                    c53943QjU.A06(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                                break;
                            case -2031196083:
                                if (strA0q.equals("sticker_name")) {
                                    c53943QjU.A07(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                                break;
                            case -2030994180:
                                if (strA0q.equals("sticker_type")) {
                                    c53943QjU.A02((PhX) AbstractC39481nm.A03(abstractC78133k5, c4mv, PhX.class));
                                    break;
                                }
                                break;
                            case -1910090346:
                                if (strA0q.equals("drawable_params_list")) {
                                    ImmutableList immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationStickerDrawableParams.class);
                                    c53943QjU.A0k = immutableListA01;
                                    C2N6.A07(immutableListA01, "drawableParamsList");
                                    break;
                                }
                                break;
                            case -1904594471:
                                if (strA0q.equals("should_burn_sticker")) {
                                    c53943QjU.A1M = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1817104942:
                                if (strA0q.equals("left_percentage")) {
                                    c53943QjU.A02 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -1813503001:
                                if (strA0q.equals("feed_remix_sticker_info")) {
                                    c53943QjU.A0R = (InspirationOverlayFeedRemixStickerInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationOverlayFeedRemixStickerInfo.class);
                                    break;
                                }
                                break;
                            case -1608476747:
                                if (strA0q.equals("is_instruction_text_enabled")) {
                                    c53943QjU.A1G = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1581235777:
                                if (strA0q.equals("inspiration_music_sticker_info")) {
                                    c53943QjU.A0d = (InspirationMusicStickerInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationMusicStickerInfo.class);
                                    break;
                                }
                                break;
                            case -1529957545:
                                if (strA0q.equals("inspiration_bloks_sticker_info")) {
                                    c53943QjU.A0J = (InspirationBloksStickerInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationBloksStickerInfo.class);
                                    break;
                                }
                                break;
                            case -1519874974:
                                if (strA0q.equals("inspiration_a_i_styles_info")) {
                                    c53943QjU.A0I = (InspirationAIStylesInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationAIStylesInfo.class);
                                    break;
                                }
                                break;
                            case -1439996518:
                                if (strA0q.equals("min_scale_factor_override")) {
                                    c53943QjU.A0o = AbstractC50866Og1.A0k(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1383373720:
                                if (strA0q.equals("inspiration_voter_registration_info")) {
                                    c53943QjU.A0Y = (InspirationVoterRegistrationInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationVoterRegistrationInfo.class);
                                    break;
                                }
                                break;
                            case -1341199572:
                                if (strA0q.equals("max_scale_factor_override")) {
                                    c53943QjU.A0n = AbstractC50866Og1.A0k(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1337586391:
                                if (strA0q.equals("raas_request_id")) {
                                    c53943QjU.A0v = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1302586347:
                                if (strA0q.equals(AbstractC165597oP.A00(22))) {
                                    c53943QjU.A0s = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1261118192:
                                if (strA0q.equals("should_allow_moving")) {
                                    c53943QjU.A1I = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1260649503:
                                if (strA0q.equals("inspiration_feelings_info")) {
                                    c53943QjU.A0L = (InspirationFeelingsInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationFeelingsInfo.class);
                                    break;
                                }
                                break;
                            case -1221029593:
                                if (strA0q.equals(Property.ICON_TEXT_FIT_HEIGHT)) {
                                    c53943QjU.A07 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1166667645:
                                if (strA0q.equals("should_allow_removing")) {
                                    c53943QjU.A1J = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1124141595:
                                if (strA0q.equals("should_download_images_in_u_e_g")) {
                                    c53943QjU.A1N = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1081840034:
                                if (strA0q.equals("inspiration_caption_sticker_info")) {
                                    c53943QjU.A0c = (InspirationCaptionStickerInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationCaptionStickerInfo.class);
                                    break;
                                }
                                break;
                            case -1074310264:
                                if (strA0q.equals("secondary_sticker_source")) {
                                    c53943QjU.A0C = (Pj6) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pj6.class);
                                    break;
                                }
                                break;
                            case -1061221503:
                                if (strA0q.equals("reshare_info")) {
                                    c53943QjU.A0U = (InspirationReshareInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationReshareInfo.class);
                                    break;
                                }
                                break;
                            case -1002616498:
                                if (strA0q.equals("inspiration_weather_info")) {
                                    c53943QjU.A0Z = (InspirationWeatherInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationWeatherInfo.class);
                                    break;
                                }
                                break;
                            case -995375538:
                                if (strA0q.equals("is_suggested")) {
                                    c53943QjU.A1H = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -916437662:
                                if (strA0q.equals("animated_sticker_indexes")) {
                                    ImmutableList immutableListA012 = AbstractC39481nm.A01(abstractC78133k5, c4mv, Integer.class);
                                    c53943QjU.A0j = immutableListA012;
                                    C2N6.A07(immutableListA012, "animatedStickerIndexes");
                                    break;
                                }
                                break;
                            case -712502269:
                                if (strA0q.equals("inspiration_giphy_info")) {
                                    c53943QjU.A0N = (InspirationGiphyInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationGiphyInfo.class);
                                    break;
                                }
                                break;
                            case -694150208:
                                if (strA0q.equals("should_allow_rotation")) {
                                    c53943QjU.A1K = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -663393549:
                                if (strA0q.equals("sticker_meta_gallery_info")) {
                                    c53943QjU.A0h = (MetaGalleryMetadata) AbstractC39481nm.A03(abstractC78133k5, c4mv, MetaGalleryMetadata.class);
                                    break;
                                }
                                break;
                            case -617304825:
                                if (strA0q.equals("should_show_sticker")) {
                                    c53943QjU.A1P = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -538310583:
                                if (strA0q.equals("unique_id")) {
                                    c53943QjU.A08(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                                break;
                            case -511362388:
                                if (strA0q.equals("inspiration_time_sticker_time")) {
                                    c53943QjU.A0t = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -447180908:
                                if (strA0q.equals("add_yours_template_participation_info")) {
                                    c53943QjU.A0G = (AddYoursTemplateParticipationInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, AddYoursTemplateParticipationInfo.class);
                                    break;
                                }
                                break;
                            case -361805646:
                                if (strA0q.equals("height_percentage")) {
                                    c53943QjU.A01 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -360161294:
                                if (strA0q.equals("disable_entrance_animation")) {
                                    c53943QjU.A16 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -217127895:
                                if (strA0q.equals("is_ghost_suggestion")) {
                                    c53943QjU.A1E = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -151588877:
                                if (strA0q.equals("tag_f_b_i_d")) {
                                    c53943QjU.A12 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -143948498:
                                if (strA0q.equals("poll_info")) {
                                    c53943QjU.A0S = (InspirationPollInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationPollInfo.class);
                                    break;
                                }
                                break;
                            case -50944205:
                                if (strA0q.equals("disable_tap_to_change_style")) {
                                    c53943QjU.A17 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -40300674:
                                if (strA0q.equals("rotation")) {
                                    c53943QjU.A03 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -24072244:
                                if (strA0q.equals("inspiration_static_sticker_info")) {
                                    c53943QjU.A0V = (InspirationStaticStickerInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationStaticStickerInfo.class);
                                    break;
                                }
                                break;
                            case 3598471:
                                if (strA0q.equals("uris")) {
                                    c53943QjU.A05(AbstractC50865Og0.A0X(abstractC78133k5, c4mv));
                                    break;
                                }
                                break;
                            case 58881585:
                                if (strA0q.equals("timed_element_params")) {
                                    c53943QjU.A0e = (InspirationTimedElementParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationTimedElementParams.class);
                                    break;
                                }
                                break;
                            case 112918854:
                                if (strA0q.equals("is_always_in_back")) {
                                    c53943QjU.A1A = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 113126854:
                                if (strA0q.equals(Property.ICON_TEXT_FIT_WIDTH)) {
                                    c53943QjU.A0A = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 227237637:
                                if (strA0q.equals("should_allow_scaling")) {
                                    c53943QjU.A1L = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 365467955:
                                if (strA0q.equals("inspiration_product_info")) {
                                    c53943QjU.A0T = (InspirationProductInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationProductInfo.class);
                                    break;
                                }
                                break;
                            case 459030217:
                                if (strA0q.equals("add_yours_participation_info")) {
                                    c53943QjU.A0F = (AddYoursParticipationInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, AddYoursParticipationInfo.class);
                                    break;
                                }
                                break;
                            case 483160950:
                                if (strA0q.equals("sticker_location_info")) {
                                    c53943QjU.A0W = (InspirationStickerLocationInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationStickerLocationInfo.class);
                                    break;
                                }
                                break;
                            case 548526931:
                                if (strA0q.equals("is_auto_inserted")) {
                                    c53943QjU.A1C = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 675683838:
                                if (strA0q.equals("is_ig_mention")) {
                                    c53943QjU.A1F = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 720621508:
                                if (strA0q.equals("top_percentage")) {
                                    c53943QjU.A05 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 770040499:
                                if (strA0q.equals("width_percentage")) {
                                    c53943QjU.A06 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 849285032:
                                if (strA0q.equals("inspiration_event_info")) {
                                    c53943QjU.A0K = (InspirationEventInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationEventInfo.class);
                                    break;
                                }
                                break;
                            case 899150587:
                                if (strA0q.equals("comment_id")) {
                                    c53943QjU.A0q = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 983340243:
                                if (strA0q.equals("create_sticker_info")) {
                                    c53943QjU.A0H = (CreateStickerInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, CreateStickerInfo.class);
                                    break;
                                }
                                break;
                            case 1233551842:
                                if (strA0q.equals("name_info")) {
                                    c53943QjU.A0X = (InspirationStickerNameInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationStickerNameInfo.class);
                                    break;
                                }
                                break;
                            case 1284749990:
                                if (strA0q.equals("inspiration_whatsapp_info")) {
                                    c53943QjU.A0a = (InspirationWhatsappInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationWhatsappInfo.class);
                                    break;
                                }
                                break;
                            case 1311356236:
                                if (strA0q.equals("should_hide_sticker_in_camera")) {
                                    c53943QjU.A1O = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1338609288:
                                if (strA0q.equals("local_media_store_id")) {
                                    c53943QjU.A0p = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1339464930:
                                if (strA0q.equals("reaction_sticker_asset_id")) {
                                    c53943QjU.A0w = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1404607910:
                                if (strA0q.equals("has_animated_sticker")) {
                                    c53943QjU.A19 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1517265888:
                                if (strA0q.equals("sticker_instruction_text_size")) {
                                    c53943QjU.A04 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 1571987955:
                                if (strA0q.equals("is_auto_added_from_tool")) {
                                    c53943QjU.A1B = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1572334657:
                                if (strA0q.equals("snapback_strategy")) {
                                    c53943QjU.A03((SnapbackStrategy) AbstractC39481nm.A03(abstractC78133k5, c4mv, SnapbackStrategy.class));
                                    break;
                                }
                                break;
                            case 1661853540:
                                if (strA0q.equals("session_id")) {
                                    String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    c53943QjU.A0x = strA04;
                                    C2N6.A07(strA04, "sessionId");
                                    break;
                                }
                                break;
                            case 1686508800:
                                if (strA0q.equals("sticker_instruction_text")) {
                                    c53943QjU.A10 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1705054776:
                                if (strA0q.equals("inspiration_hashtag_sticker_info")) {
                                    c53943QjU.A0O = (InspirationHashtagStickerOverlayInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationHashtagStickerOverlayInfo.class);
                                    break;
                                }
                                break;
                            case 1708078753:
                                if (strA0q.equals("local_media_data_id")) {
                                    c53943QjU.A0u = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1715732911:
                                if (strA0q.equals("sticker_index_in_the_tray")) {
                                    c53943QjU.A09 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1773916923:
                                if (strA0q.equals("uris_content_description_res_id")) {
                                    ImmutableList immutableListA013 = AbstractC39481nm.A01(abstractC78133k5, c4mv, Integer.class);
                                    c53943QjU.A0m = immutableListA013;
                                    C2N6.A07(immutableListA013, "urisContentDescriptionResId");
                                    break;
                                }
                                break;
                            case 1796796777:
                                if (strA0q.equals("lazy_sticker_style_info")) {
                                    c53943QjU.A0P = (InspirationLazyStickerStyleInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationLazyStickerStyleInfo.class);
                                    break;
                                }
                                break;
                            case 1797686785:
                                if (strA0q.equals("is_from_ay_template")) {
                                    c53943QjU.A1D = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1834721982:
                                if (strA0q.equals("inspiration_link_info")) {
                                    c53943QjU.A0Q = (InspirationLinkInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationLinkInfo.class);
                                    break;
                                }
                                break;
                            case 1840282654:
                                if (strA0q.equals("try_meta_ai_imagine_prompt_text")) {
                                    c53943QjU.A13 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1933949168:
                                if (strA0q.equals("sticker_selection_source")) {
                                    c53943QjU.A01((Pj6) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pj6.class));
                                    break;
                                }
                                break;
                            case 1939796319:
                                if (strA0q.equals("media_rect")) {
                                    c53943QjU.A04(AbstractC50866Og1.A0X(abstractC78133k5, c4mv));
                                    break;
                                }
                                break;
                            case 1955500326:
                                if (strA0q.equals("skip_burning_text_uri")) {
                                    c53943QjU.A0y = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1964347581:
                                if (strA0q.equals("date_sticker_overlay")) {
                                    c53943QjU.A0f = (DateStickerOverlay) AbstractC39481nm.A03(abstractC78133k5, c4mv, DateStickerOverlay.class);
                                    break;
                                }
                                break;
                            case 1993065956:
                                if (strA0q.equals("scale_factor")) {
                                    c53943QjU.A00 = abstractC78133k5.A12();
                                    break;
                                }
                                break;
                            case 2009526700:
                                if (strA0q.equals("force_static_burn")) {
                                    c53943QjU.A18 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 2040309773:
                                if (strA0q.equals("inspiration_fundraiser_info")) {
                                    c53943QjU.A0M = (InspirationFundraiserInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationFundraiserInfo.class);
                                    break;
                                }
                                break;
                            case 2103876495:
                                if (strA0q.equals("comment_url")) {
                                    c53943QjU.A0r = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 2130326080:
                                if (strA0q.equals("media_sticker_placeholder_model")) {
                                    c53943QjU.A0g = (MediaStickerPlaceholderModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, MediaStickerPlaceholderModel.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationStickerParams.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationStickerParams(c53943QjU);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationStickerParams inspirationStickerParams = (InspirationStickerParams) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A0F, "add_yours_participation_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A0G, "add_yours_template_participation_info");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "animated_sticker_indexes", inspirationStickerParams.A0j);
            AbstractC39481nm.A0E(c4mk, "comment_id", inspirationStickerParams.A0q);
            AbstractC39481nm.A0E(c4mk, "comment_url", inspirationStickerParams.A0r);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A0H, "create_sticker_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A0f, "date_sticker_overlay");
            boolean z = inspirationStickerParams.A16;
            c4mk.A16("disable_entrance_animation");
            c4mk.A1D(z);
            boolean z2 = inspirationStickerParams.A17;
            c4mk.A16("disable_tap_to_change_style");
            c4mk.A1D(z2);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "drawable_params_list", inspirationStickerParams.A0k);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A0R, "feed_remix_sticker_info");
            AbstractC39481nm.A0E(c4mk, AbstractC165597oP.A00(22), inspirationStickerParams.A0s);
            boolean z3 = inspirationStickerParams.A18;
            c4mk.A16("force_static_burn");
            c4mk.A1D(z3);
            boolean z4 = inspirationStickerParams.A19;
            c4mk.A16("has_animated_sticker");
            c4mk.A1D(z4);
            int i = inspirationStickerParams.A07;
            c4mk.A16(Property.ICON_TEXT_FIT_HEIGHT);
            c4mk.A0q(i);
            float f = inspirationStickerParams.A01;
            c4mk.A16("height_percentage");
            c4mk.A0p(f);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A0I, "inspiration_a_i_styles_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A0J, "inspiration_bloks_sticker_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A0c, "inspiration_caption_sticker_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A0K, "inspiration_event_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A0L, "inspiration_feelings_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A0M, "inspiration_fundraiser_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A0N, "inspiration_giphy_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A0O, "inspiration_hashtag_sticker_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A0Q, "inspiration_link_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A0d, "inspiration_music_sticker_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A0T, "inspiration_product_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A0V, "inspiration_static_sticker_info");
            AbstractC39481nm.A0E(c4mk, "inspiration_time_sticker_time", inspirationStickerParams.A0t);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A0Y, "inspiration_voter_registration_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A0Z, "inspiration_weather_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A0a, "inspiration_whatsapp_info");
            boolean z5 = inspirationStickerParams.A1A;
            c4mk.A16("is_always_in_back");
            c4mk.A1D(z5);
            boolean z6 = inspirationStickerParams.A1B;
            c4mk.A16("is_auto_added_from_tool");
            c4mk.A1D(z6);
            boolean z7 = inspirationStickerParams.A1C;
            c4mk.A16("is_auto_inserted");
            c4mk.A1D(z7);
            boolean z8 = inspirationStickerParams.A1D;
            c4mk.A16("is_from_ay_template");
            c4mk.A1D(z8);
            boolean z9 = inspirationStickerParams.A1E;
            c4mk.A16("is_ghost_suggestion");
            c4mk.A1D(z9);
            boolean z10 = inspirationStickerParams.A1F;
            c4mk.A16("is_ig_mention");
            c4mk.A1D(z10);
            boolean z11 = inspirationStickerParams.A1G;
            c4mk.A16("is_instruction_text_enabled");
            c4mk.A1D(z11);
            boolean z12 = inspirationStickerParams.A1H;
            c4mk.A16("is_suggested");
            c4mk.A1D(z12);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A0P, "lazy_sticker_style_info");
            float f2 = inspirationStickerParams.A02;
            c4mk.A16("left_percentage");
            c4mk.A0p(f2);
            AbstractC39481nm.A0E(c4mk, "local_media_data_id", inspirationStickerParams.A0u);
            AbstractC39481nm.A0D(c4mk, inspirationStickerParams.A0p, "local_media_store_id");
            AbstractC39481nm.A0B(c4mk, inspirationStickerParams.A0n, "max_scale_factor_override");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.Ayc(), "media_rect");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A0g, "media_sticker_placeholder_model");
            AbstractC39481nm.A0B(c4mk, inspirationStickerParams.A0o, "min_scale_factor_override");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A0X, "name_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A0S, "poll_info");
            AbstractC39481nm.A0E(c4mk, "raas_request_id", inspirationStickerParams.A0v);
            AbstractC39481nm.A0E(c4mk, "reaction_sticker_asset_id", inspirationStickerParams.A0w);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A0U, "reshare_info");
            float f3 = inspirationStickerParams.A03;
            c4mk.A16("rotation");
            c4mk.A0p(f3);
            double d = inspirationStickerParams.A00;
            c4mk.A16("scale_factor");
            c4mk.A0o(d);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A0C, "secondary_sticker_source");
            int i2 = inspirationStickerParams.A08;
            c4mk.A16("selected_index");
            c4mk.A0q(i2);
            AbstractC39481nm.A0E(c4mk, "session_id", inspirationStickerParams.A0x);
            boolean z13 = inspirationStickerParams.A1I;
            c4mk.A16("should_allow_moving");
            c4mk.A1D(z13);
            boolean z14 = inspirationStickerParams.A1J;
            c4mk.A16("should_allow_removing");
            c4mk.A1D(z14);
            boolean z15 = inspirationStickerParams.A1K;
            c4mk.A16("should_allow_rotation");
            c4mk.A1D(z15);
            boolean z16 = inspirationStickerParams.A1L;
            c4mk.A16("should_allow_scaling");
            c4mk.A1D(z16);
            boolean z17 = inspirationStickerParams.A1M;
            c4mk.A16("should_burn_sticker");
            c4mk.A1D(z17);
            boolean z18 = inspirationStickerParams.A1N;
            c4mk.A16("should_download_images_in_u_e_g");
            c4mk.A1D(z18);
            boolean z19 = inspirationStickerParams.A1O;
            c4mk.A16("should_hide_sticker_in_camera");
            c4mk.A1D(z19);
            boolean z20 = inspirationStickerParams.A1P;
            c4mk.A16("should_show_sticker");
            c4mk.A1D(z20);
            AbstractC39481nm.A0E(c4mk, "skip_burning_text_uri", inspirationStickerParams.A0y);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.BEU(), "snapback_strategy");
            AbstractC39481nm.A0E(c4mk, "sticker_creation_source", inspirationStickerParams.A02());
            int i3 = inspirationStickerParams.A09;
            c4mk.A16("sticker_index_in_the_tray");
            c4mk.A0q(i3);
            AbstractC39481nm.A0E(c4mk, "sticker_instruction_text", inspirationStickerParams.A10);
            float f4 = inspirationStickerParams.A04;
            c4mk.A16("sticker_instruction_text_size");
            c4mk.A0p(f4);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A0W, "sticker_location_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A0h, "sticker_meta_gallery_info");
            AbstractC39481nm.A0E(c4mk, "sticker_name", inspirationStickerParams.A11);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A00(), "sticker_selection_source");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A01(), "sticker_type");
            AbstractC39481nm.A0E(c4mk, "tag_f_b_i_d", inspirationStickerParams.A12);
            long j = inspirationStickerParams.A0B;
            c4mk.A16("time_created_ns");
            c4mk.A0u(j);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationStickerParams.A0e, "timed_element_params");
            float f5 = inspirationStickerParams.A05;
            c4mk.A16("top_percentage");
            c4mk.A0p(f5);
            AbstractC39481nm.A0E(c4mk, "try_meta_ai_imagine_prompt_text", inspirationStickerParams.A13);
            AbstractC39481nm.A0E(c4mk, "unique_id", inspirationStickerParams.A14);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "uris", inspirationStickerParams.A0l);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "uris_content_description_res_id", inspirationStickerParams.A0m);
            int i4 = inspirationStickerParams.A0A;
            c4mk.A16(Property.ICON_TEXT_FIT_WIDTH);
            c4mk.A0q(i4);
            AbstractC44814L6t.A1M(c4mk, "width_percentage", inspirationStickerParams.A06);
        }
    }

    public InspirationStickerParams(C53943QjU c53943QjU) {
        this.A0F = c53943QjU.A0F;
        this.A0G = c53943QjU.A0G;
        ImmutableList immutableList = c53943QjU.A0j;
        C2N6.A07(immutableList, "animatedStickerIndexes");
        this.A0j = immutableList;
        this.A0q = c53943QjU.A0q;
        this.A0r = c53943QjU.A0r;
        this.A0H = c53943QjU.A0H;
        this.A0f = c53943QjU.A0f;
        this.A16 = c53943QjU.A16;
        this.A17 = c53943QjU.A17;
        ImmutableList immutableList2 = c53943QjU.A0k;
        C2N6.A07(immutableList2, "drawableParamsList");
        this.A0k = immutableList2;
        this.A0R = c53943QjU.A0R;
        this.A0s = c53943QjU.A0s;
        this.A18 = c53943QjU.A18;
        this.A19 = c53943QjU.A19;
        this.A07 = c53943QjU.A07;
        this.A01 = c53943QjU.A01;
        this.A0I = c53943QjU.A0I;
        this.A0J = c53943QjU.A0J;
        this.A0c = c53943QjU.A0c;
        this.A0K = c53943QjU.A0K;
        this.A0L = c53943QjU.A0L;
        this.A0M = c53943QjU.A0M;
        this.A0N = c53943QjU.A0N;
        this.A0O = c53943QjU.A0O;
        this.A0Q = c53943QjU.A0Q;
        this.A0d = c53943QjU.A0d;
        this.A0T = c53943QjU.A0T;
        this.A0V = c53943QjU.A0V;
        this.A0t = c53943QjU.A0t;
        this.A0Y = c53943QjU.A0Y;
        this.A0Z = c53943QjU.A0Z;
        this.A0a = c53943QjU.A0a;
        this.A1A = c53943QjU.A1A;
        this.A1B = c53943QjU.A1B;
        this.A1C = c53943QjU.A1C;
        this.A1D = c53943QjU.A1D;
        this.A1E = c53943QjU.A1E;
        this.A1F = c53943QjU.A1F;
        this.A1G = c53943QjU.A1G;
        this.A1H = c53943QjU.A1H;
        this.A0P = c53943QjU.A0P;
        this.A02 = c53943QjU.A02;
        this.A0u = c53943QjU.A0u;
        this.A0p = c53943QjU.A0p;
        this.A0n = c53943QjU.A0n;
        this.A0i = c53943QjU.A0i;
        this.A0g = c53943QjU.A0g;
        this.A0o = c53943QjU.A0o;
        this.A0X = c53943QjU.A0X;
        this.A0S = c53943QjU.A0S;
        this.A0v = c53943QjU.A0v;
        this.A0w = c53943QjU.A0w;
        this.A0U = c53943QjU.A0U;
        this.A03 = c53943QjU.A03;
        this.A00 = c53943QjU.A00;
        this.A0C = c53943QjU.A0C;
        this.A08 = c53943QjU.A08;
        String str = c53943QjU.A0x;
        C2N6.A07(str, "sessionId");
        this.A0x = str;
        this.A1I = c53943QjU.A1I;
        this.A1J = c53943QjU.A1J;
        this.A1K = c53943QjU.A1K;
        this.A1L = c53943QjU.A1L;
        this.A1M = c53943QjU.A1M;
        this.A1N = c53943QjU.A1N;
        this.A1O = c53943QjU.A1O;
        this.A1P = c53943QjU.A1P;
        this.A0y = c53943QjU.A0y;
        this.A0b = c53943QjU.A0b;
        this.A0z = c53943QjU.A0z;
        this.A09 = c53943QjU.A09;
        this.A10 = c53943QjU.A10;
        this.A04 = c53943QjU.A04;
        this.A0W = c53943QjU.A0W;
        this.A0h = c53943QjU.A0h;
        String str2 = c53943QjU.A11;
        C2N6.A07(str2, "stickerName");
        this.A11 = str2;
        this.A0D = c53943QjU.A0D;
        this.A0E = c53943QjU.A0E;
        this.A12 = c53943QjU.A12;
        this.A0B = c53943QjU.A0B;
        this.A0e = c53943QjU.A0e;
        this.A05 = c53943QjU.A05;
        this.A13 = c53943QjU.A13;
        String str3 = c53943QjU.A14;
        C2N6.A07(str3, "uniqueId");
        this.A14 = str3;
        ImmutableList immutableList3 = c53943QjU.A0l;
        C2N6.A07(immutableList3, "uris");
        this.A0l = immutableList3;
        ImmutableList immutableList4 = c53943QjU.A0m;
        C2N6.A07(immutableList4, "urisContentDescriptionResId");
        this.A0m = immutableList4;
        this.A0A = c53943QjU.A0A;
        this.A06 = c53943QjU.A06;
        this.A15 = Collections.unmodifiableSet(c53943QjU.A15);
        PhX phXA01 = A01();
        if (phXA01 == PhX.A0u && this.A0U == null) {
            throw AnonymousClass001.A0P("A reshare sticker must have reshare info set");
        }
        if (phXA01 == PhX.A0Z && this.A0N == null) {
            throw AnonymousClass001.A0P("A giphy sticker must have giphy info set");
        }
        C24750yX.A0C(phXA01);
        boolean zA00 = PxU.A00(phXA01);
        if (zA00 && this.A0S == null) {
            throw AnonymousClass001.A0Q(" sticker must have poll info set", AbstractC44811L6q.A0o(phXA01));
        }
        if (!zA00 && this.A0S != null) {
            throw C18P.A0d(phXA01, "Poll info should not be specified for sticker type of ", AnonymousClass001.A0k());
        }
        if (phXA01 == PhX.A04 && this.A0F == null) {
            throw AnonymousClass001.A0P("An add yours participation must have add yours participation info set");
        }
        if (phXA01 == PhX.A06 && this.A0G == null) {
            throw AnonymousClass001.A0P("An add yours template participation must have add yours template participation info set");
        }
        if (phXA01 == PhX.A0V && this.A0R == null) {
            throw AnonymousClass001.A0P("A feed remix sticker must have feed remix info set");
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public Pj6 A00() {
        if (this.A15.contains("stickerSelectionSource")) {
            return this.A0D;
        }
        if (A1Q == null) {
            synchronized (this) {
                if (A1Q == null) {
                    A1Q = Pj6.A0B;
                }
            }
        }
        return A1Q;
    }

    public PhX A01() {
        if (this.A15.contains("stickerType")) {
            return this.A0E;
        }
        if (A1R == null) {
            synchronized (this) {
                if (A1R == null) {
                    A1R = PhX.A17;
                }
            }
        }
        return A1R;
    }

    public String A02() {
        if (this.A15.contains("stickerCreationSource")) {
            return this.A0z;
        }
        if (A1U == null) {
            synchronized (this) {
                if (A1U == null) {
                    A1U = "STICKER_TAG";
                }
            }
        }
        return A1U;
    }

    @Override // p000X.InterfaceC56026RuX
    public float ArR() {
        return this.A01;
    }

    @Override // p000X.InterfaceC56026RuX
    public float Avy() {
        return this.A02;
    }

    @Override // p000X.InterfaceC56026RuX
    public PersistableRect Ayc() {
        if (this.A15.contains("mediaRect")) {
            return this.A0i;
        }
        if (A1T == null) {
            synchronized (this) {
                if (A1T == null) {
                    A1T = AbstractC50866Og1.A0W();
                }
            }
        }
        return A1T;
    }

    @Override // p000X.InterfaceC56026RuX
    public float BBG() {
        return this.A03;
    }

    @Override // p000X.InterfaceC56026RuX
    public double BBk() {
        return this.A00;
    }

    @Override // p000X.InterfaceC56026RuX
    public int BCo() {
        return this.A08;
    }

    @Override // p000X.InterfaceC56026RuX
    public String BDO() {
        return this.A0x;
    }

    @Override // p000X.InterfaceC56026RuX
    public boolean BDj() {
        return this.A1I;
    }

    @Override // p000X.InterfaceC56026RuX
    public boolean BDk() {
        return this.A1J;
    }

    @Override // p000X.InterfaceC56026RuX
    public boolean BDl() {
        return this.A1K;
    }

    @Override // p000X.InterfaceC56026RuX
    public boolean BDm() {
        return this.A1L;
    }

    @Override // p000X.InterfaceC56026RuX
    public SnapbackStrategy BEU() {
        if (this.A15.contains("snapbackStrategy")) {
            return this.A0b;
        }
        if (A1S == null) {
            synchronized (this) {
                if (A1S == null) {
                    A1S = new SnapbackStrategy(null, null, null, null, null, AnonymousClass001.A0x());
                }
            }
        }
        return A1S;
    }

    @Override // p000X.InterfaceC56026RuX
    public InspirationTimedElementParams BJl() {
        return this.A0e;
    }

    @Override // p000X.InterfaceC56026RuX
    public float BKK() {
        return this.A05;
    }

    @Override // p000X.InterfaceC56026RuX
    public String BLr() {
        return this.A14;
    }

    @Override // p000X.InterfaceC56026RuX
    public /* bridge */ /* synthetic */ ImmutableList BMG() {
        return this.A0l;
    }

    @Override // p000X.InterfaceC56026RuX
    public float BOj() {
        return this.A06;
    }

    @Override // p000X.InterfaceC56026RuX
    public boolean BXr() {
        return this.A1D;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationStickerParams) {
                InspirationStickerParams inspirationStickerParams = (InspirationStickerParams) obj;
                if (!C24750yX.areEqual(this.A0F, inspirationStickerParams.A0F) || !C24750yX.areEqual(this.A0G, inspirationStickerParams.A0G) || !C24750yX.areEqual(this.A0j, inspirationStickerParams.A0j) || !C24750yX.areEqual(this.A0q, inspirationStickerParams.A0q) || !C24750yX.areEqual(this.A0r, inspirationStickerParams.A0r) || !C24750yX.areEqual(this.A0H, inspirationStickerParams.A0H) || !C24750yX.areEqual(this.A0f, inspirationStickerParams.A0f) || this.A16 != inspirationStickerParams.A16 || this.A17 != inspirationStickerParams.A17 || !C24750yX.areEqual(this.A0k, inspirationStickerParams.A0k) || !C24750yX.areEqual(this.A0R, inspirationStickerParams.A0R) || !C24750yX.areEqual(this.A0s, inspirationStickerParams.A0s) || this.A18 != inspirationStickerParams.A18 || this.A19 != inspirationStickerParams.A19 || this.A07 != inspirationStickerParams.A07 || this.A01 != inspirationStickerParams.A01 || !C24750yX.areEqual(this.A0I, inspirationStickerParams.A0I) || !C24750yX.areEqual(this.A0J, inspirationStickerParams.A0J) || !C24750yX.areEqual(this.A0c, inspirationStickerParams.A0c) || !C24750yX.areEqual(this.A0K, inspirationStickerParams.A0K) || !C24750yX.areEqual(this.A0L, inspirationStickerParams.A0L) || !C24750yX.areEqual(this.A0M, inspirationStickerParams.A0M) || !C24750yX.areEqual(this.A0N, inspirationStickerParams.A0N) || !C24750yX.areEqual(this.A0O, inspirationStickerParams.A0O) || !C24750yX.areEqual(this.A0Q, inspirationStickerParams.A0Q) || !C24750yX.areEqual(this.A0d, inspirationStickerParams.A0d) || !C24750yX.areEqual(this.A0T, inspirationStickerParams.A0T) || !C24750yX.areEqual(this.A0V, inspirationStickerParams.A0V) || !C24750yX.areEqual(this.A0t, inspirationStickerParams.A0t) || !C24750yX.areEqual(this.A0Y, inspirationStickerParams.A0Y) || !C24750yX.areEqual(this.A0Z, inspirationStickerParams.A0Z) || !C24750yX.areEqual(this.A0a, inspirationStickerParams.A0a) || this.A1A != inspirationStickerParams.A1A || this.A1B != inspirationStickerParams.A1B || this.A1C != inspirationStickerParams.A1C || this.A1D != inspirationStickerParams.A1D || this.A1E != inspirationStickerParams.A1E || this.A1F != inspirationStickerParams.A1F || this.A1G != inspirationStickerParams.A1G || this.A1H != inspirationStickerParams.A1H || !C24750yX.areEqual(this.A0P, inspirationStickerParams.A0P) || this.A02 != inspirationStickerParams.A02 || !C24750yX.areEqual(this.A0u, inspirationStickerParams.A0u) || !C24750yX.areEqual(this.A0p, inspirationStickerParams.A0p) || !C24750yX.areEqual(this.A0n, inspirationStickerParams.A0n) || !C24750yX.areEqual(Ayc(), inspirationStickerParams.Ayc()) || !C24750yX.areEqual(this.A0g, inspirationStickerParams.A0g) || !C24750yX.areEqual(this.A0o, inspirationStickerParams.A0o) || !C24750yX.areEqual(this.A0X, inspirationStickerParams.A0X) || !C24750yX.areEqual(this.A0S, inspirationStickerParams.A0S) || !C24750yX.areEqual(this.A0v, inspirationStickerParams.A0v) || !C24750yX.areEqual(this.A0w, inspirationStickerParams.A0w) || !C24750yX.areEqual(this.A0U, inspirationStickerParams.A0U) || this.A03 != inspirationStickerParams.A03 || this.A00 != inspirationStickerParams.A00 || this.A0C != inspirationStickerParams.A0C || this.A08 != inspirationStickerParams.A08 || !C24750yX.areEqual(this.A0x, inspirationStickerParams.A0x) || this.A1I != inspirationStickerParams.A1I || this.A1J != inspirationStickerParams.A1J || this.A1K != inspirationStickerParams.A1K || this.A1L != inspirationStickerParams.A1L || this.A1M != inspirationStickerParams.A1M || this.A1N != inspirationStickerParams.A1N || this.A1O != inspirationStickerParams.A1O || this.A1P != inspirationStickerParams.A1P || !C24750yX.areEqual(this.A0y, inspirationStickerParams.A0y) || !C24750yX.areEqual(BEU(), inspirationStickerParams.BEU()) || !C24750yX.areEqual(A02(), inspirationStickerParams.A02()) || this.A09 != inspirationStickerParams.A09 || !C24750yX.areEqual(this.A10, inspirationStickerParams.A10) || this.A04 != inspirationStickerParams.A04 || !C24750yX.areEqual(this.A0W, inspirationStickerParams.A0W) || !C24750yX.areEqual(this.A0h, inspirationStickerParams.A0h) || !C24750yX.areEqual(this.A11, inspirationStickerParams.A11) || A00() != inspirationStickerParams.A00() || A01() != inspirationStickerParams.A01() || !C24750yX.areEqual(this.A12, inspirationStickerParams.A12) || this.A0B != inspirationStickerParams.A0B || !C24750yX.areEqual(this.A0e, inspirationStickerParams.A0e) || this.A05 != inspirationStickerParams.A05 || !C24750yX.areEqual(this.A13, inspirationStickerParams.A13) || !C24750yX.areEqual(this.A14, inspirationStickerParams.A14) || !C24750yX.areEqual(this.A0l, inspirationStickerParams.A0l) || !C24750yX.areEqual(this.A0m, inspirationStickerParams.A0m) || this.A0A != inspirationStickerParams.A0A || this.A06 != inspirationStickerParams.A06) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.InterfaceC56026RuX
    public int getHeight() {
        return this.A07;
    }

    @Override // p000X.InterfaceC56026RuX
    public int getWidth() {
        return this.A0A;
    }

    public int hashCode() {
        return AbstractC36440HSv.A05((C2N6.A04(this.A0m, C2N6.A04(this.A0l, C2N6.A04(this.A14, C2N6.A04(this.A13, AbstractC36440HSv.A05(C2N6.A04(this.A0e, C2N6.A01(C2N6.A04(this.A12, (((C2N6.A04(this.A11, C2N6.A04(this.A0h, C2N6.A04(this.A0W, AbstractC36440HSv.A05(C2N6.A04(this.A10, (C2N6.A04(A02(), C2N6.A04(BEU(), C2N6.A04(this.A0y, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A0x, (((C2N6.A00(this.A00, AbstractC36440HSv.A05(C2N6.A04(this.A0U, C2N6.A04(this.A0w, C2N6.A04(this.A0v, C2N6.A04(this.A0S, C2N6.A04(this.A0X, C2N6.A04(this.A0o, C2N6.A04(this.A0g, C2N6.A04(Ayc(), C2N6.A04(this.A0n, C2N6.A04(this.A0p, C2N6.A04(this.A0u, AbstractC36440HSv.A05(C2N6.A04(this.A0P, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A0a, C2N6.A04(this.A0Z, C2N6.A04(this.A0Y, C2N6.A04(this.A0t, C2N6.A04(this.A0V, C2N6.A04(this.A0T, C2N6.A04(this.A0d, C2N6.A04(this.A0Q, C2N6.A04(this.A0O, C2N6.A04(this.A0N, C2N6.A04(this.A0M, C2N6.A04(this.A0L, C2N6.A04(this.A0K, C2N6.A04(this.A0c, C2N6.A04(this.A0J, C2N6.A04(this.A0I, AbstractC36440HSv.A05((C2N6.A02(C2N6.A02(C2N6.A04(this.A0s, C2N6.A04(this.A0R, C2N6.A04(this.A0k, C2N6.A02(C2N6.A02(C2N6.A04(this.A0f, C2N6.A04(this.A0H, C2N6.A04(this.A0r, C2N6.A04(this.A0q, C2N6.A04(this.A0j, C2N6.A04(this.A0G, C2N6.A03(this.A0F))))))), this.A16), this.A17)))), this.A18), this.A19) * 31) + this.A07, this.A01))))))))))))))))), this.A1A), this.A1B), this.A1C), this.A1D), this.A1E), this.A1F), this.A1G), this.A1H)), this.A02)))))))))))), this.A03)) * 31) + AbstractC165647oU.A08(this.A0C)) * 31) + this.A08), this.A1I), this.A1J), this.A1K), this.A1L), this.A1M), this.A1N), this.A1O), this.A1P)))) * 31) + this.A09), this.A04)))) * 31) + AbstractC165647oU.A08(A00())) * 31) + ECJ.A01(A01())), this.A0B)), this.A05))))) * 31) + this.A0A, this.A06);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0w(parcel, this.A0F, i);
        C18P.A0w(parcel, this.A0G, i);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A0j);
        while (c4ggA0a.hasNext()) {
            parcel.writeInt(C18P.A08(c4ggA0a));
        }
        C18P.A10(parcel, this.A0q);
        C18P.A10(parcel, this.A0r);
        C18P.A0w(parcel, this.A0H, i);
        DateStickerOverlay dateStickerOverlay = this.A0f;
        if (dateStickerOverlay == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            dateStickerOverlay.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A16 ? 1 : 0);
        parcel.writeInt(this.A17 ? 1 : 0);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A0k);
        while (c4ggA0a2.hasNext()) {
            parcel.writeParcelable((InspirationStickerDrawableParams) c4ggA0a2.next(), i);
        }
        C18P.A0w(parcel, this.A0R, i);
        C18P.A10(parcel, this.A0s);
        parcel.writeInt(this.A18 ? 1 : 0);
        parcel.writeInt(this.A19 ? 1 : 0);
        parcel.writeInt(this.A07);
        parcel.writeFloat(this.A01);
        C18P.A0w(parcel, this.A0I, i);
        C18P.A0w(parcel, this.A0J, i);
        InspirationCaptionStickerInfo inspirationCaptionStickerInfo = this.A0c;
        if (inspirationCaptionStickerInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationCaptionStickerInfo.writeToParcel(parcel, i);
        }
        C18P.A0w(parcel, this.A0K, i);
        C18P.A0w(parcel, this.A0L, i);
        C18P.A0w(parcel, this.A0M, i);
        C18P.A0w(parcel, this.A0N, i);
        C18P.A0w(parcel, this.A0O, i);
        C18P.A0w(parcel, this.A0Q, i);
        InspirationMusicStickerInfo inspirationMusicStickerInfo = this.A0d;
        if (inspirationMusicStickerInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationMusicStickerInfo.writeToParcel(parcel, i);
        }
        C18P.A0w(parcel, this.A0T, i);
        C18P.A0w(parcel, this.A0V, i);
        C18P.A10(parcel, this.A0t);
        C18P.A0w(parcel, this.A0Y, i);
        C18P.A0w(parcel, this.A0Z, i);
        C18P.A0w(parcel, this.A0a, i);
        parcel.writeInt(this.A1A ? 1 : 0);
        parcel.writeInt(this.A1B ? 1 : 0);
        parcel.writeInt(this.A1C ? 1 : 0);
        parcel.writeInt(this.A1D ? 1 : 0);
        parcel.writeInt(this.A1E ? 1 : 0);
        parcel.writeInt(this.A1F ? 1 : 0);
        parcel.writeInt(this.A1G ? 1 : 0);
        parcel.writeInt(this.A1H ? 1 : 0);
        C18P.A0w(parcel, this.A0P, i);
        parcel.writeFloat(this.A02);
        C18P.A10(parcel, this.A0u);
        C18P.A0z(parcel, this.A0p);
        AbstractC50866Og1.A13(parcel, this.A0n);
        AbstractC50866Og1.A12(parcel, this.A0i, i);
        MediaStickerPlaceholderModel mediaStickerPlaceholderModel = this.A0g;
        if (mediaStickerPlaceholderModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mediaStickerPlaceholderModel.writeToParcel(parcel, i);
        }
        AbstractC50866Og1.A13(parcel, this.A0o);
        C18P.A0w(parcel, this.A0X, i);
        C18P.A0w(parcel, this.A0S, i);
        C18P.A10(parcel, this.A0v);
        C18P.A10(parcel, this.A0w);
        C18P.A0w(parcel, this.A0U, i);
        parcel.writeFloat(this.A03);
        parcel.writeDouble(this.A00);
        C18P.A0x(parcel, this.A0C);
        parcel.writeInt(this.A08);
        parcel.writeString(this.A0x);
        parcel.writeInt(this.A1I ? 1 : 0);
        parcel.writeInt(this.A1J ? 1 : 0);
        parcel.writeInt(this.A1K ? 1 : 0);
        parcel.writeInt(this.A1L ? 1 : 0);
        parcel.writeInt(this.A1M ? 1 : 0);
        parcel.writeInt(this.A1N ? 1 : 0);
        parcel.writeInt(this.A1O ? 1 : 0);
        parcel.writeInt(this.A1P ? 1 : 0);
        C18P.A10(parcel, this.A0y);
        C18P.A0w(parcel, this.A0b, i);
        C18P.A10(parcel, this.A0z);
        parcel.writeInt(this.A09);
        C18P.A10(parcel, this.A10);
        parcel.writeFloat(this.A04);
        C18P.A0w(parcel, this.A0W, i);
        MetaGalleryMetadata metaGalleryMetadata = this.A0h;
        if (metaGalleryMetadata == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            metaGalleryMetadata.writeToParcel(parcel, i);
        }
        parcel.writeString(this.A11);
        C18P.A0x(parcel, this.A0D);
        C18P.A0x(parcel, this.A0E);
        C18P.A10(parcel, this.A12);
        parcel.writeLong(this.A0B);
        InspirationTimedElementParams inspirationTimedElementParams = this.A0e;
        if (inspirationTimedElementParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationTimedElementParams.writeToParcel(parcel, i);
        }
        parcel.writeFloat(this.A05);
        C18P.A10(parcel, this.A13);
        parcel.writeString(this.A14);
        C4GG c4ggA0a3 = C18P.A0a(parcel, this.A0l);
        while (c4ggA0a3.hasNext()) {
            C18O.A0z(parcel, c4ggA0a3);
        }
        C4GG c4ggA0a4 = C18P.A0a(parcel, this.A0m);
        while (c4ggA0a4.hasNext()) {
            parcel.writeInt(C18P.A08(c4ggA0a4));
        }
        parcel.writeInt(this.A0A);
        parcel.writeFloat(this.A06);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A15);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
