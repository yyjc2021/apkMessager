package com.facebook.ipc.composer.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.audience.model.interfaces.StoryDestinationConfiguration;
import com.facebook.composer.media.ComposerMedia;
import com.facebook.composer.mediaeffect.model.ComposerMediaTemplate;
import com.facebook.composer.minutiae.model.MinutiaeObject;
import com.facebook.graphql.model.GraphQLStory;
import com.facebook.graphql.model.GraphQLTextWithEntities;
import com.facebook.ipc.composer.model.AvatarFeatureData;
import com.facebook.ipc.composer.model.CollaborativePromptsModel;
import com.facebook.ipc.composer.model.CommunityGivingModel;
import com.facebook.ipc.composer.model.ComposerActionItemsData;
import com.facebook.ipc.composer.model.ComposerAffiliateLink;
import com.facebook.ipc.composer.model.ComposerBirthdayData;
import com.facebook.ipc.composer.model.ComposerBizData;
import com.facebook.ipc.composer.model.ComposerBrandedContentData;
import com.facebook.ipc.composer.model.ComposerCallToAction;
import com.facebook.ipc.composer.model.ComposerDifferentVoiceData;
import com.facebook.ipc.composer.model.ComposerFanHubModel;
import com.facebook.ipc.composer.model.ComposerFanRecognitionModel;
import com.facebook.ipc.composer.model.ComposerFanWallModel;
import com.facebook.ipc.composer.model.ComposerFileData;
import com.facebook.ipc.composer.model.ComposerFundraiserForStoryData;
import com.facebook.ipc.composer.model.ComposerGetGiftCardPurchasesModel;
import com.facebook.ipc.composer.model.ComposerGifFileModel;
import com.facebook.ipc.composer.model.ComposerGratitudePostModel;
import com.facebook.ipc.composer.model.ComposerGroupConfiguration;
import com.facebook.ipc.composer.model.ComposerGroupPostTopicModel;
import com.facebook.ipc.composer.model.ComposerGroupsAIConversationStartersData;
import com.facebook.ipc.composer.model.ComposerGroupsChatsPostData;
import com.facebook.ipc.composer.model.ComposerGroupsWelcomePostData;
import com.facebook.ipc.composer.model.ComposerInterceptionConfig;
import com.facebook.ipc.composer.model.ComposerLaunchLoggingParams;
import com.facebook.ipc.composer.model.ComposerLocalCommunityPostModel;
import com.facebook.ipc.composer.model.ComposerLocationInfo;
import com.facebook.ipc.composer.model.ComposerLookingForPlayersModel;
import com.facebook.ipc.composer.model.ComposerMajorLifeEventData;
import com.facebook.ipc.composer.model.ComposerMarketplaceJobModel;
import com.facebook.ipc.composer.model.ComposerMemeRemixData;
import com.facebook.ipc.composer.model.ComposerMemorialPostData;
import com.facebook.ipc.composer.model.ComposerMusicData;
import com.facebook.ipc.composer.model.ComposerOfferData;
import com.facebook.ipc.composer.model.ComposerPageRecommendationModel;
import com.facebook.ipc.composer.model.ComposerPageTargetData;
import com.facebook.ipc.composer.model.ComposerPollData;
import com.facebook.ipc.composer.model.ComposerProfileDirectoryPostData;
import com.facebook.ipc.composer.model.ComposerShareParams;
import com.facebook.ipc.composer.model.ComposerTaggedUser;
import com.facebook.ipc.composer.model.ComposerTargetData;
import com.facebook.ipc.composer.model.ComposerTextData;
import com.facebook.ipc.composer.model.ComposerThreedInfo;
import com.facebook.ipc.composer.model.ComposerVideoMeetupPostData;
import com.facebook.ipc.composer.model.EventsShareMetadataParam;
import com.facebook.ipc.composer.model.GoodwillProductSystem;
import com.facebook.ipc.composer.model.GoodwillVideo;
import com.facebook.ipc.composer.model.InlineSproutsSurfaceInfo;
import com.facebook.ipc.composer.model.MarketingMessagesTopic;
import com.facebook.ipc.composer.model.NewsFeedShareAnalyticsData;
import com.facebook.ipc.composer.model.PlatformConfiguration;
import com.facebook.ipc.composer.model.RMSRecommendationLoggingData;
import com.facebook.ipc.composer.model.ThrowbackCameraRollMediaInfo;
import com.facebook.ipc.composer.model.ThrowbackCard;
import com.facebook.ipc.composer.model.WorkDraftForData;
import com.facebook.ipc.composer.model.editprefilled.EditComposerPreFilledData;
import com.facebook.ipc.composer.model.richtext.ComposerRichTextStyle;
import com.facebook.ipc.inspiration.config.InspirationConfiguration;
import com.facebook.photos.simplepicker.controller.data.model.Folder;
import com.facebook.privacy.audience.uafprivacyoption.UAFPrivacyOption;
import com.facebook.share.model.ComposerAppAttribution;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC57470So1;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass000;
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
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.EnumC56732STp;
import p000X.EnumC56814SWw;
import p000X.InterfaceC56054Rv2;
import p000X.SDW;
import p000X.SVI;
import p000X.TN3;
import p000X.TVw;
import p000X.UBa;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerConfiguration implements Parcelable, UBa {
    public static volatile StoryDestinationConfiguration A2B;
    public static volatile GraphQLTextWithEntities A2C;
    public static volatile ComposerLaunchLoggingParams A2D;
    public static volatile ComposerTargetData A2E;
    public static volatile ComposerTextData A2F;

    @Deprecated
    public static volatile EnumC56814SWw A2G;
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(16);
    public int A00;
    public StoryDestinationConfiguration A01;
    public ComposerMediaTemplate A02;
    public MinutiaeObject A03;
    public GraphQLStory A04;
    public GraphQLTextWithEntities A05;
    public AvatarFeatureData A06;
    public CollaborativePromptsModel A07;
    public CommunityGivingModel A08;
    public ComposerActionItemsData A09;
    public ComposerAffiliateLink A0A;
    public ComposerBirthdayData A0B;
    public ComposerBizData A0C;
    public ComposerBrandedContentData A0D;
    public ComposerCallToAction A0E;
    public ComposerDifferentVoiceData A0F;
    public ComposerFanHubModel A0G;
    public ComposerFanRecognitionModel A0H;
    public ComposerFanWallModel A0I;
    public ComposerFileData A0J;
    public ComposerFundraiserForStoryData A0K;
    public ComposerGetGiftCardPurchasesModel A0L;
    public ComposerGifFileModel A0M;
    public ComposerGratitudePostModel A0N;
    public ComposerGroupConfiguration A0O;
    public ComposerGroupPostTopicModel A0P;
    public ComposerGroupsAIConversationStartersData A0Q;
    public ComposerGroupsChatsPostData A0R;
    public ComposerGroupsWelcomePostData A0S;
    public ComposerLaunchLoggingParams A0T;
    public ComposerLocalCommunityPostModel A0U;
    public ComposerLocationInfo A0V;
    public ComposerLookingForPlayersModel A0W;
    public ComposerMajorLifeEventData A0X;
    public ComposerMarketplaceJobModel A0Y;
    public ComposerMemeRemixData A0Z;
    public ComposerMemorialPostData A0a;
    public ComposerMusicData A0b;
    public ComposerOfferData A0c;
    public ComposerPageRecommendationModel A0d;
    public ComposerPageTargetData A0e;
    public ComposerPollData A0f;
    public ComposerProfileDirectoryPostData A0g;
    public ComposerShareParams A0h;
    public ComposerTargetData A0i;
    public ComposerTextData A0j;
    public ComposerThreedInfo A0k;

    @Deprecated
    public EnumC56814SWw A0l;
    public ComposerVideoMeetupPostData A0m;
    public EnumC56732STp A0n;
    public EventsShareMetadataParam A0o;
    public GoodwillProductSystem A0p;
    public GoodwillVideo A0q;
    public InlineSproutsSurfaceInfo A0r;
    public MarketingMessagesTopic A0s;
    public NewsFeedShareAnalyticsData A0t;
    public PlatformConfiguration A0u;
    public RMSRecommendationLoggingData A0v;
    public ThrowbackCameraRollMediaInfo A0w;
    public ThrowbackCard A0x;
    public WorkDraftForData A0y;
    public EditComposerPreFilledData A0z;
    public ComposerRichTextStyle A10;
    public InspirationConfiguration A11;
    public SDW A12;
    public Folder A13;
    public UAFPrivacyOption A14;
    public ComposerAppAttribution A15;
    public ImmutableList A16;
    public ImmutableList A17;
    public ImmutableList A18;
    public ImmutableList A19;
    public ImmutableList A1A;
    public ImmutableList A1B;
    public ImmutableList A1C;
    public Long A1D;
    public String A1E;
    public String A1F;
    public String A1G;
    public String A1H;
    public String A1I;
    public String A1J;
    public String A1K;
    public String A1L;
    public String A1M;
    public String A1N;
    public String A1O;
    public String A1P;
    public String A1Q;
    public String A1R;
    public String A1S;
    public String A1T;
    public String A1U;
    public String A1V;
    public String A1W;
    public Set A1X;
    public boolean A1Y;
    public boolean A1Z;
    public boolean A1a;
    public boolean A1b;
    public boolean A1c;
    public boolean A1d;
    public boolean A1e;
    public boolean A1f;
    public boolean A1g;
    public boolean A1h;
    public boolean A1i;
    public boolean A1j;
    public boolean A1k;
    public boolean A1l;
    public boolean A1m;
    public boolean A1n;
    public boolean A1o;
    public boolean A1p;
    public boolean A1q;
    public boolean A1r;
    public boolean A1s;
    public boolean A1t;
    public boolean A1u;
    public boolean A1v;
    public boolean A1w;
    public boolean A1x;
    public boolean A1y;
    public boolean A1z;
    public boolean A20;
    public boolean A21;
    public boolean A22;
    public boolean A23;
    public boolean A24;
    public boolean A25;
    public boolean A26;
    public boolean A27;
    public boolean A28;
    public boolean A29;
    public boolean A2A;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:430:0x0018 A[Catch: Exception -> 0x09da, TryCatch #0 {Exception -> 0x09da, blocks: (B:426:0x0005, B:428:0x000d, B:429:0x0015, B:430:0x0018, B:434:0x0025, B:436:0x002d, B:437:0x0038, B:439:0x0040, B:440:0x0047, B:442:0x004f, B:443:0x0056, B:445:0x0062, B:446:0x006e, B:448:0x0076, B:449:0x0081, B:451:0x0089, B:452:0x0094, B:454:0x009c, B:455:0x00a4, B:457:0x00ac, B:458:0x00b4, B:460:0x00bc, B:461:0x00c8, B:463:0x00d0, B:464:0x00d8, B:466:0x00e0, B:467:0x00ec, B:469:0x00f4, B:470:0x00fc, B:472:0x0104, B:473:0x010c, B:475:0x0114, B:476:0x0120, B:478:0x0128, B:479:0x0134, B:481:0x013c, B:482:0x0144, B:484:0x0150, B:485:0x0158, B:487:0x0160, B:488:0x016c, B:490:0x0174, B:491:0x017c, B:493:0x0184, B:494:0x0190, B:496:0x0198, B:497:0x01a4, B:499:0x01ac, B:500:0x01b4, B:502:0x01bc, B:503:0x01c4, B:505:0x01cc, B:506:0x01d4, B:508:0x01dc, B:509:0x01e8, B:511:0x01f0, B:512:0x01fc, B:514:0x0204, B:515:0x0210, B:517:0x021c, B:518:0x0224, B:520:0x022c, B:521:0x0238, B:523:0x0240, B:524:0x0248, B:526:0x0250, B:527:0x0258, B:529:0x0260, B:530:0x0268, B:532:0x0270, B:533:0x027c, B:535:0x0284, B:536:0x0290, B:538:0x0298, B:539:0x02a0, B:541:0x02a8, B:542:0x02b4, B:544:0x02bc, B:545:0x02c8, B:547:0x02d0, B:548:0x02d8, B:550:0x02e0, B:551:0x02ec, B:553:0x02f4, B:554:0x0300, B:556:0x0308, B:557:0x0310, B:559:0x0318, B:560:0x0320, B:562:0x0328, B:563:0x0330, B:565:0x0338, B:770:0x0836, B:566:0x0349, B:568:0x0351, B:569:0x0359, B:571:0x0361, B:572:0x0369, B:574:0x0371, B:575:0x037d, B:577:0x0385, B:578:0x0391, B:580:0x0399, B:581:0x03a1, B:583:0x03a9, B:584:0x03b5, B:586:0x03bd, B:587:0x03c5, B:589:0x03cd, B:590:0x03d9, B:592:0x03e1, B:593:0x03e9, B:595:0x03f1, B:596:0x03fd, B:598:0x0405, B:599:0x040d, B:601:0x0415, B:602:0x0421, B:604:0x0429, B:605:0x0438, B:607:0x0440, B:608:0x0448, B:610:0x0450, B:611:0x045c, B:613:0x0464, B:614:0x046c, B:616:0x0474, B:617:0x047c, B:619:0x0484, B:620:0x048f, B:622:0x0497, B:623:0x049f, B:625:0x04a7, B:626:0x04af, B:628:0x04b7, B:629:0x04bf, B:631:0x04c7, B:632:0x04d3, B:634:0x04db, B:635:0x04e3, B:637:0x04eb, B:638:0x04f7, B:640:0x04ff, B:641:0x0507, B:643:0x050f, B:644:0x0517, B:646:0x051f, B:647:0x0527, B:649:0x052f, B:650:0x053b, B:652:0x0543, B:653:0x054f, B:655:0x0557, B:656:0x0563, B:658:0x056b, B:659:0x0577, B:661:0x057f, B:662:0x0587, B:664:0x058f, B:665:0x059b, B:667:0x05a3, B:668:0x05af, B:670:0x05b7, B:671:0x05bf, B:673:0x05c7, B:674:0x05cf, B:676:0x05d7, B:677:0x05df, B:679:0x05e7, B:680:0x05ef, B:682:0x05f7, B:683:0x0608, B:685:0x0610, B:686:0x0618, B:688:0x0620, B:689:0x062c, B:691:0x0634, B:692:0x0640, B:694:0x0648, B:695:0x0657, B:697:0x065f, B:698:0x066b, B:700:0x0673, B:701:0x067f, B:703:0x0687, B:704:0x0693, B:706:0x069b, B:707:0x06a3, B:709:0x06ab, B:710:0x06b3, B:712:0x06bb, B:713:0x06c3, B:715:0x06cb, B:716:0x06d8, B:718:0x06e0, B:719:0x06ec, B:721:0x06f4, B:722:0x0700, B:724:0x0708, B:725:0x0710, B:727:0x071c, B:728:0x0724, B:730:0x072c, B:731:0x0738, B:733:0x0740, B:734:0x074c, B:736:0x0754, B:737:0x0760, B:739:0x0768, B:740:0x0774, B:742:0x077c, B:743:0x0788, B:745:0x0790, B:746:0x0798, B:748:0x07a0, B:749:0x07a8, B:751:0x07b0, B:752:0x07bf, B:754:0x07c7, B:755:0x07d3, B:757:0x07db, B:758:0x07e7, B:760:0x07ef, B:761:0x07fb, B:763:0x0803, B:764:0x080f, B:766:0x0817, B:767:0x081f, B:769:0x0827, B:771:0x083b, B:773:0x0843, B:774:0x084f, B:776:0x0857, B:777:0x0863, B:779:0x086b, B:780:0x0873, B:782:0x087b, B:783:0x0883, B:785:0x088b, B:786:0x0897, B:788:0x089f, B:789:0x08a9, B:791:0x08b1, B:792:0x08b9, B:794:0x08c1, B:795:0x08cd, B:797:0x08d5, B:798:0x08dd, B:800:0x08e5, B:801:0x08f2, B:803:0x08fa, B:804:0x0902, B:806:0x090a, B:807:0x0912, B:809:0x091a, B:810:0x0922, B:812:0x092a, B:813:0x0936, B:815:0x093e, B:816:0x094a, B:818:0x0952, B:819:0x095e, B:821:0x0966, B:822:0x0972, B:824:0x097a, B:825:0x0982, B:827:0x098a, B:828:0x0997, B:830:0x099f, B:831:0x09ab, B:833:0x09b3, B:834:0x09c0, B:836:0x09c8, B:431:0x001b), top: B:842:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            TVw tVw = new TVw();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -2053165245:
                                if (!strA1q.equals("events_share_metadata_param")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    tVw.A0o = (EventsShareMetadataParam) AbstractC39481nm.A03(abstractC78133k5, c4mv, EventsShareMetadataParam.class);
                                    break;
                                }
                            case -2048884622:
                                if (strA1q.equals("launch_logging_params")) {
                                    tVw.A0A((ComposerLaunchLoggingParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerLaunchLoggingParams.class));
                                    break;
                                }
                                break;
                            case -2014688872:
                                if (strA1q.equals("initial_page_recommendation_model")) {
                                    tVw.A0d = (ComposerPageRecommendationModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerPageRecommendationModel.class);
                                    break;
                                }
                                break;
                            case -1958119139:
                                if (strA1q.equals("initial_target_data")) {
                                    tVw.A0B((ComposerTargetData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerTargetData.class));
                                    break;
                                }
                                break;
                            case -1930589878:
                                if (strA1q.equals("is_edit_privacy_enabled")) {
                                    tVw.A1n = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1842344294:
                                if (strA1q.equals("attached_story")) {
                                    tVw.A04 = (GraphQLStory) AbstractC39481nm.A03(abstractC78133k5, c4mv, GraphQLStory.class);
                                    break;
                                }
                                break;
                            case -1828648547:
                                if (strA1q.equals("initial_throwback_card")) {
                                    tVw.A0x = (ThrowbackCard) AbstractC39481nm.A03(abstractC78133k5, c4mv, ThrowbackCard.class);
                                    break;
                                }
                                break;
                            case -1815098284:
                                if (strA1q.equals("composer_fan_hub_model")) {
                                    tVw.A0G = (ComposerFanHubModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerFanHubModel.class);
                                    break;
                                }
                                break;
                            case -1796192235:
                                if (strA1q.equals("initial_group_post_topic_model")) {
                                    tVw.A0P = (ComposerGroupPostTopicModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerGroupPostTopicModel.class);
                                    break;
                                }
                                break;
                            case -1729056337:
                                if (strA1q.equals("disable_gen_a_i_transparency_disclosure_label")) {
                                    tVw.A1d = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1662616500:
                                if (strA1q.equals("should_disable_mentions")) {
                                    tVw.A22 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1660216622:
                                if (strA1q.equals("nectar_module")) {
                                    tVw.A1S = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1562235024:
                                if (strA1q.equals("thread_id")) {
                                    String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    tVw.A1V = strA04;
                                    C2N6.A07(strA04, "threadId");
                                    break;
                                }
                                break;
                            case -1539855932:
                                if (strA1q.equals("should_disable_photos")) {
                                    tVw.A23 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1513036492:
                                if (strA1q.equals("local_community_post_model")) {
                                    tVw.A0U = (ComposerLocalCommunityPostModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerLocalCommunityPostModel.class);
                                    break;
                                }
                                break;
                            case -1499071586:
                                if (strA1q.equals("is_from_tagged_promotion_surface")) {
                                    tVw.A1r = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1474840340:
                                if (strA1q.equals("media_selected_on_edit_flow")) {
                                    tVw.A1C = AbstractC39481nm.A01(abstractC78133k5, c4mv, ComposerMedia.class);
                                    break;
                                }
                                break;
                            case -1474470340:
                                if (strA1q.equals("initial_groups_welcome_post_data")) {
                                    tVw.A0S = (ComposerGroupsWelcomePostData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerGroupsWelcomePostData.class);
                                    break;
                                }
                                break;
                            case -1441805828:
                                if (strA1q.equals("can_viewer_edit_post_media")) {
                                    tVw.A1a = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1309129239:
                                if (strA1q.equals("is_fire_and_forget")) {
                                    tVw.A1p = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1290496940:
                                if (strA1q.equals("initial_collaborative_prompts_model")) {
                                    tVw.A07 = (CollaborativePromptsModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, CollaborativePromptsModel.class);
                                    break;
                                }
                                break;
                            case -1269482972:
                                if (strA1q.equals("initial_composer_fan_wall_model")) {
                                    tVw.A0I = (ComposerFanWallModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerFanWallModel.class);
                                    break;
                                }
                                break;
                            case -1261310984:
                                if (strA1q.equals("initial_composer_text_data")) {
                                    ComposerTextData composerTextData = (ComposerTextData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerTextData.class);
                                    tVw.A0j = composerTextData;
                                    str = "initialComposerTextData";
                                    C2N6.A07(composerTextData, "initialComposerTextData");
                                    TVw.A07(tVw, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case -1238896538:
                                if (strA1q.equals("disable_post_to_wall")) {
                                    tVw.A1h = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1224466329:
                                if (strA1q.equals("initial_rich_text_style")) {
                                    tVw.A10 = (ComposerRichTextStyle) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerRichTextStyle.class);
                                    break;
                                }
                                break;
                            case -1166065490:
                                if (strA1q.equals("initial_gift_card_model")) {
                                    tVw.A0L = (ComposerGetGiftCardPurchasesModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerGetGiftCardPurchasesModel.class);
                                    break;
                                }
                                break;
                            case -1160447879:
                                if (strA1q.equals("avatar_feature_data")) {
                                    tVw.A06 = (AvatarFeatureData) AbstractC39481nm.A03(abstractC78133k5, c4mv, AvatarFeatureData.class);
                                    break;
                                }
                                break;
                            case -1138884311:
                                if (strA1q.equals("rms_recommendation_logging_data")) {
                                    tVw.A0v = (RMSRecommendationLoggingData) AbstractC39481nm.A03(abstractC78133k5, c4mv, RMSRecommendationLoggingData.class);
                                    break;
                                }
                                break;
                            case -1112763735:
                                if (strA1q.equals("edit_post_feature_capabilities")) {
                                    ImmutableList immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, SVI.class);
                                    tVw.A18 = immutableListA01;
                                    C2N6.A07(immutableListA01, "editPostFeatureCapabilities");
                                    break;
                                }
                                break;
                            case -1081001232:
                                if (strA1q.equals("initial_post_title_message_text")) {
                                    tVw.A1M = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1040684523:
                                if (strA1q.equals("feedback_source")) {
                                    tVw.A1J = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1011522811:
                                if (strA1q.equals("initial_composer_gif_file_model")) {
                                    tVw.A0M = (ComposerGifFileModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerGifFileModel.class);
                                    break;
                                }
                                break;
                            case -999272351:
                                if (strA1q.equals("inspiration_configuration")) {
                                    tVw.A11 = (InspirationConfiguration) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationConfiguration.class);
                                    break;
                                }
                                break;
                            case -934716346:
                                if (strA1q.equals("memorial_post_data")) {
                                    tVw.A0a = (ComposerMemorialPostData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerMemorialPostData.class);
                                    break;
                                }
                                break;
                            case -881872344:
                                if (strA1q.equals("initial_tagged_branded_content")) {
                                    tVw.A0D = (ComposerBrandedContentData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerBrandedContentData.class);
                                    break;
                                }
                                break;
                            case -879750251:
                                if (strA1q.equals("composer_biz_data")) {
                                    tVw.A0C = (ComposerBizData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerBizData.class);
                                    break;
                                }
                                break;
                            case -847701647:
                                if (strA1q.equals(AbstractC50862Ofx.A00(105))) {
                                    tVw.A1T = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -816638833:
                                if (strA1q.equals("ar_game_i_d")) {
                                    tVw.A1E = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -758735386:
                                if (strA1q.equals("initial_fundraiser_for_story")) {
                                    tVw.A0K = (ComposerFundraiserForStoryData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerFundraiserForStoryData.class);
                                    break;
                                }
                                break;
                            case -729686271:
                                if (strA1q.equals("initial_share_params")) {
                                    tVw.A0h = (ComposerShareParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerShareParams.class);
                                    break;
                                }
                                break;
                            case -700581793:
                                if (strA1q.equals("custom_rich_text_styles")) {
                                    ImmutableList immutableListA0X = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    tVw.A17 = immutableListA0X;
                                    C2N6.A07(immutableListA0X, "customRichTextStyles");
                                    break;
                                }
                                break;
                            case -656298685:
                                if (strA1q.equals("disable_ig_threads_cross_posting")) {
                                    tVw.A1f = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -631953273:
                                if (strA1q.equals("is_throwback_post")) {
                                    tVw.A20 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -628132470:
                                if (strA1q.equals("initial_publish_schedule_time")) {
                                    tVw.A1D = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -574610596:
                                if (strA1q.equals("initial_target_album")) {
                                    tVw.A12 = (SDW) AbstractC39481nm.A03(abstractC78133k5, c4mv, SDW.class);
                                    break;
                                }
                                break;
                            case -535674941:
                                if (strA1q.equals("throwback_camera_roll_media_info")) {
                                    tVw.A0w = (ThrowbackCameraRollMediaInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, ThrowbackCameraRollMediaInfo.class);
                                    break;
                                }
                                break;
                            case -502124244:
                                if (strA1q.equals("work_draft_for_data")) {
                                    tVw.A0y = (WorkDraftForData) AbstractC39481nm.A03(abstractC78133k5, c4mv, WorkDraftForData.class);
                                    break;
                                }
                                break;
                            case -484127176:
                                if (strA1q.equals("interception_configs")) {
                                    ImmutableList immutableListA012 = AbstractC39481nm.A01(abstractC78133k5, c4mv, ComposerInterceptionConfig.class);
                                    tVw.A1B = immutableListA012;
                                    C2N6.A07(immutableListA012, "interceptionConfigs");
                                    break;
                                }
                                break;
                            case -461526097:
                                if (strA1q.equals("goodwill_product_system")) {
                                    tVw.A0p = (GoodwillProductSystem) AbstractC39481nm.A03(abstractC78133k5, c4mv, GoodwillProductSystem.class);
                                    break;
                                }
                                break;
                            case -439120307:
                                if (strA1q.equals("initial_groups_a_i_conversation_starters_data")) {
                                    tVw.A0Q = (ComposerGroupsAIConversationStartersData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerGroupsAIConversationStartersData.class);
                                    break;
                                }
                                break;
                            case -433489160:
                                if (strA1q.equals("cache_id")) {
                                    tVw.A1G = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -409497272:
                                if (strA1q.equals("initial_text")) {
                                    GraphQLTextWithEntities graphQLTextWithEntities = (GraphQLTextWithEntities) AbstractC39481nm.A03(abstractC78133k5, c4mv, GraphQLTextWithEntities.class);
                                    tVw.A05 = graphQLTextWithEntities;
                                    str = "initialText";
                                    C2N6.A07(graphQLTextWithEntities, "initialText");
                                    TVw.A07(tVw, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case -381903775:
                                if (strA1q.equals("native_templates_client_id")) {
                                    tVw.A00 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -365322094:
                                if (strA1q.equals("should_show_tag_products_button")) {
                                    tVw.A28 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -341463121:
                                if (strA1q.equals("is_shared_from_stella_app")) {
                                    tVw.A1y = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -312420404:
                                if (strA1q.equals("initial_is_self_disclosed_as_a_i_generated")) {
                                    tVw.A1l = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -305798042:
                                if (strA1q.equals("initial_app_attribution")) {
                                    tVw.A15 = (ComposerAppAttribution) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerAppAttribution.class);
                                    break;
                                }
                                break;
                            case -296389834:
                                if (strA1q.equals("group_configuration")) {
                                    tVw.A0O = (ComposerGroupConfiguration) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerGroupConfiguration.class);
                                    break;
                                }
                                break;
                            case -291507744:
                                if (strA1q.equals("legacy_api_story_id")) {
                                    tVw.A1P = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -256874255:
                                if (strA1q.equals("initial_composer_fan_recognition_model")) {
                                    tVw.A0H = (ComposerFanRecognitionModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerFanRecognitionModel.class);
                                    break;
                                }
                                break;
                            case -238500939:
                                if (strA1q.equals("initial_groups_chats_post_data")) {
                                    tVw.A0R = (ComposerGroupsChatsPostData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerGroupsChatsPostData.class);
                                    break;
                                }
                                break;
                            case -237990832:
                                if (strA1q.equals("initial_marketing_messages_topic")) {
                                    tVw.A0s = (MarketingMessagesTopic) AbstractC39481nm.A03(abstractC78133k5, c4mv, MarketingMessagesTopic.class);
                                    break;
                                }
                                break;
                            case -175506869:
                                if (strA1q.equals("goodwill_video")) {
                                    tVw.A0q = (GoodwillVideo) AbstractC39481nm.A03(abstractC78133k5, c4mv, GoodwillVideo.class);
                                    break;
                                }
                                break;
                            case -163489278:
                                if (strA1q.equals("should_open_with_collapsed_sprouts")) {
                                    tVw.A25 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -104651114:
                                if (strA1q.equals("show_posting_message_on_composer_post")) {
                                    tVw.A2A = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -103666088:
                                if (strA1q.equals("tofu_tray_session_id")) {
                                    tVw.A1W = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -67622595:
                                if (strA1q.equals("initial_location_info")) {
                                    tVw.A0V = (ComposerLocationInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerLocationInfo.class);
                                    break;
                                }
                                break;
                            case -39253949:
                                if (strA1q.equals("disable_sticky_rich_text_style")) {
                                    tVw.A1j = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 2615171:
                                if (strA1q.equals("initial_page_target_data")) {
                                    tVw.A0e = (ComposerPageTargetData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerPageTargetData.class);
                                    break;
                                }
                                break;
                            case 105354816:
                                if (strA1q.equals("initial_selected_photo_layout")) {
                                    tVw.A1N = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 129734563:
                                if (strA1q.equals("disable_auto_open_photo_layouts_bottom_picker")) {
                                    tVw.A1c = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 180340653:
                                if (strA1q.equals("initial_frame_photo_layout_background_color")) {
                                    tVw.A1L = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 184002345:
                                if (strA1q.equals("initial_media")) {
                                    tVw.A0C(AbstractC39481nm.A01(abstractC78133k5, c4mv, ComposerMedia.class));
                                    break;
                                }
                                break;
                            case 210955212:
                                if (strA1q.equals("is_group_linking_post")) {
                                    tVw.A1u = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 211515028:
                                if (strA1q.equals("allow_target_selection")) {
                                    tVw.A1Y = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 256862897:
                                if (strA1q.equals("initial_different_voice")) {
                                    tVw.A0F = (ComposerDifferentVoiceData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerDifferentVoiceData.class);
                                    break;
                                }
                                break;
                            case 271735875:
                                if (strA1q.equals("can_viewer_edit_unpublished_media")) {
                                    tVw.A1b = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 290562704:
                                if (strA1q.equals("initial_tagged_users")) {
                                    ImmutableList immutableListA013 = AbstractC39481nm.A01(abstractC78133k5, c4mv, ComposerTaggedUser.class);
                                    tVw.A1A = immutableListA013;
                                    C2N6.A07(immutableListA013, "initialTaggedUsers");
                                    break;
                                }
                                break;
                            case 303838088:
                                if (strA1q.equals("initial_offer_data")) {
                                    tVw.A0c = (ComposerOfferData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerOfferData.class);
                                    break;
                                }
                                break;
                            case 311637547:
                                if (strA1q.equals("disable_plain_text_style")) {
                                    tVw.A1g = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 375250923:
                                if (strA1q.equals("initial_video_meetup_model")) {
                                    tVw.A0m = (ComposerVideoMeetupPostData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerVideoMeetupPostData.class);
                                    break;
                                }
                                break;
                            case 480065439:
                                if (strA1q.equals("disabled_privacy_selector_pill")) {
                                    tVw.A1k = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 488951122:
                                if (strA1q.equals("initial_file_data")) {
                                    tVw.A0J = (ComposerFileData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerFileData.class);
                                    break;
                                }
                                break;
                            case 496358236:
                                if (strA1q.equals("is_edit_tag_enabled")) {
                                    tVw.A1o = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 547181063:
                                if (strA1q.equals("initial_affiliate_link")) {
                                    tVw.A0A = (ComposerAffiliateLink) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerAffiliateLink.class);
                                    break;
                                }
                                break;
                            case 571085544:
                                if (strA1q.equals("global_hint_override")) {
                                    tVw.A1K = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 602192290:
                                if (strA1q.equals("initial_major_life_event_model")) {
                                    tVw.A0X = (ComposerMajorLifeEventData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerMajorLifeEventData.class);
                                    break;
                                }
                                break;
                            case 604458028:
                                if (strA1q.equals("birthday_data")) {
                                    tVw.A0B = (ComposerBirthdayData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerBirthdayData.class);
                                    break;
                                }
                                break;
                            case 662753205:
                                if (strA1q.equals("instant_game_entry_point_data")) {
                                    tVw.A1O = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 692648198:
                                if (strA1q.equals("default_hint_override")) {
                                    tVw.A1H = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 711174173:
                                if (strA1q.equals("story_destination_config")) {
                                    StoryDestinationConfiguration storyDestinationConfiguration = (StoryDestinationConfiguration) AbstractC39481nm.A03(abstractC78133k5, c4mv, StoryDestinationConfiguration.class);
                                    tVw.A01 = storyDestinationConfiguration;
                                    str = "storyDestinationConfig";
                                    C2N6.A07(storyDestinationConfiguration, "storyDestinationConfig");
                                    TVw.A07(tVw, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case 747422985:
                                if (strA1q.equals("disable_s_a_t_p_in_edit")) {
                                    tVw.A1i = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 749553972:
                                if (strA1q.equals("should_use_optimistic_posting")) {
                                    tVw.A29 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 811688869:
                                if (strA1q.equals("creator_content_sourcing_event_ids")) {
                                    tVw.A16 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 815036220:
                                if (strA1q.equals("gratitude_post_model")) {
                                    tVw.A0N = (ComposerGratitudePostModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerGratitudePostModel.class);
                                    break;
                                }
                                break;
                            case 840174264:
                                if (strA1q.equals("news_feed_share_analytics_data")) {
                                    tVw.A0t = (NewsFeedShareAnalyticsData) AbstractC39481nm.A03(abstractC78133k5, c4mv, NewsFeedShareAnalyticsData.class);
                                    break;
                                }
                                break;
                            case 849541501:
                                if (strA1q.equals("is_text_a_i_pregenerated")) {
                                    tVw.A1z = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 871951581:
                                if (strA1q.equals("initial_composer_call_to_action")) {
                                    tVw.A0E = (ComposerCallToAction) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerCallToAction.class);
                                    break;
                                }
                                break;
                            case 888407176:
                                if (strA1q.equals("initial_composer_music_data")) {
                                    tVw.A0b = (ComposerMusicData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerMusicData.class);
                                    break;
                                }
                                break;
                            case 913573807:
                                if (strA1q.equals("live_video_init_format")) {
                                    tVw.A1Q = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 916645501:
                                if (strA1q.equals("minutiae_object_tag")) {
                                    tVw.A03 = (MinutiaeObject) AbstractC39481nm.A03(abstractC78133k5, c4mv, MinutiaeObject.class);
                                    break;
                                }
                                break;
                            case 966548318:
                                if (strA1q.equals("sprouts_for_entity")) {
                                    tVw.A0r = (InlineSproutsSurfaceInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InlineSproutsSurfaceInfo.class);
                                    break;
                                }
                                break;
                            case 1000325291:
                                if (strA1q.equals("external_ref_name")) {
                                    tVw.A1I = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1002390540:
                                if (strA1q.equals("disable_ig_feed_cross_posting")) {
                                    tVw.A1e = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1021342137:
                                if (strA1q.equals("is_gif_link_supported")) {
                                    tVw.A1s = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1037887823:
                                if (strA1q.equals("meme_remix_data")) {
                                    tVw.A0Z = (ComposerMemeRemixData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerMemeRemixData.class);
                                    break;
                                }
                                break;
                            case 1125044929:
                                if (strA1q.equals(AbstractC50862Ofx.A00(96))) {
                                    tVw.A1R = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1185755847:
                                if (strA1q.equals("threed_info")) {
                                    tVw.A0k = (ComposerThreedInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerThreedInfo.class);
                                    break;
                                }
                                break;
                            case 1218170313:
                                if (strA1q.equals("initial_folder")) {
                                    tVw.A13 = (Folder) AbstractC39481nm.A03(abstractC78133k5, c4mv, Folder.class);
                                    break;
                                }
                                break;
                            case 1249568888:
                                if (strA1q.equals("initial_marketplace_job_model")) {
                                    tVw.A0Y = (ComposerMarketplaceJobModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerMarketplaceJobModel.class);
                                    break;
                                }
                                break;
                            case 1250052317:
                                if (strA1q.equals("is_live_composer_disabled")) {
                                    tVw.A1v = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1271744044:
                                if (strA1q.equals("is_from_stories_composer")) {
                                    tVw.A1q = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1285874485:
                                if (strA1q.equals("is_goodwill_composer__d_o__n_o_t__u_s_e")) {
                                    tVw.A1t = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1289730857:
                                if (strA1q.equals("initial_community_giving_model")) {
                                    tVw.A08 = (CommunityGivingModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, CommunityGivingModel.class);
                                    break;
                                }
                                break;
                            case 1308073534:
                                if (strA1q.equals("initial_privacy_override")) {
                                    tVw.A14 = (UAFPrivacyOption) AbstractC39481nm.A03(abstractC78133k5, c4mv, UAFPrivacyOption.class);
                                    break;
                                }
                                break;
                            case 1317878715:
                                if (strA1q.equals("should_exclude_from_track1_composer__d_o__n_o_t__u_s_e")) {
                                    tVw.A24 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1356297810:
                                if (strA1q.equals("default_privacy_setting_configuration")) {
                                    tVw.A0n = (EnumC56732STp) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC56732STp.class);
                                    break;
                                }
                                break;
                            case 1370960642:
                                if (strA1q.equals(AbstractC50862Ofx.A00(14))) {
                                    tVw.A1F = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1371549271:
                                if (strA1q.equals("should_disable_friend_tagging")) {
                                    tVw.A21 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1388457935:
                                if (strA1q.equals("initial_looking_for_players_model")) {
                                    tVw.A0W = (ComposerLookingForPlayersModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerLookingForPlayersModel.class);
                                    break;
                                }
                                break;
                            case 1448217143:
                                if (strA1q.equals("initial_action_items_data")) {
                                    tVw.A09 = (ComposerActionItemsData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerActionItemsData.class);
                                    break;
                                }
                                break;
                            case 1481218071:
                                if (strA1q.equals("should_open_with_keyboard")) {
                                    tVw.A26 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1535912084:
                                if (strA1q.equals("is_schedule_post_supported_for_undirected")) {
                                    tVw.A1x = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1661607151:
                                if (strA1q.equals("initial_poll_data")) {
                                    tVw.A0f = (ComposerPollData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerPollData.class);
                                    break;
                                }
                                break;
                            case 1676291441:
                                if (strA1q.equals("is_loaded_from_draft")) {
                                    tVw.A1w = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1715038762:
                                if (strA1q.equals("platform_configuration")) {
                                    tVw.A0u = (PlatformConfiguration) AbstractC39481nm.A03(abstractC78133k5, c4mv, PlatformConfiguration.class);
                                    break;
                                }
                                break;
                            case 1717754021:
                                if (strA1q.equals("story_id")) {
                                    tVw.A1U = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1875196529:
                                if (strA1q.equals("can_viewer_edit_link_attachment")) {
                                    tVw.A1Z = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1890416500:
                                if (strA1q.equals("composer_media_template")) {
                                    tVw.A02 = (ComposerMediaTemplate) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerMediaTemplate.class);
                                    break;
                                }
                                break;
                            case 1905989254:
                                if (strA1q.equals("initial_profile_directory_post_data")) {
                                    tVw.A0g = (ComposerProfileDirectoryPostData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerProfileDirectoryPostData.class);
                                    break;
                                }
                                break;
                            case 1926642425:
                                if (strA1q.equals(AbstractC93724aA.A00(35))) {
                                    tVw.A08((EnumC56814SWw) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC56814SWw.class));
                                    break;
                                }
                                break;
                            case 1948645291:
                                if (strA1q.equals("should_reorder_activity_to_front__d_o__n_o_t__u_s_e")) {
                                    tVw.A27 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 2081801215:
                                if (strA1q.equals("is_edit")) {
                                    tVw.A1m = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 2100574273:
                                if (strA1q.equals("edit_composer_pre_filled_data")) {
                                    tVw.A0z = (EditComposerPreFilledData) AbstractC39481nm.A03(abstractC78133k5, c4mv, EditComposerPreFilledData.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerConfiguration.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new ComposerConfiguration(tVw);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerConfiguration composerConfiguration = (ComposerConfiguration) obj;
            c4mk.A0m();
            boolean z = composerConfiguration.A1Y;
            c4mk.A16("allow_target_selection");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "ar_game_i_d", composerConfiguration.A1E);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A04, "attached_story");
            AbstractC39481nm.A0E(c4mk, AbstractC50862Ofx.A00(14), composerConfiguration.A1F);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A06, "avatar_feature_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0B, "birthday_data");
            AbstractC39481nm.A0E(c4mk, "cache_id", composerConfiguration.A1G);
            boolean z2 = composerConfiguration.A1Z;
            c4mk.A16("can_viewer_edit_link_attachment");
            c4mk.A1D(z2);
            boolean z3 = composerConfiguration.A1a;
            c4mk.A16("can_viewer_edit_post_media");
            c4mk.A1D(z3);
            boolean z4 = composerConfiguration.A1b;
            c4mk.A16("can_viewer_edit_unpublished_media");
            c4mk.A1D(z4);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0C, "composer_biz_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0G, "composer_fan_hub_model");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A02, "composer_media_template");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.Afa(), AbstractC93724aA.A00(35));
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "creator_content_sourcing_event_ids", composerConfiguration.A16);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "custom_rich_text_styles", composerConfiguration.A17);
            AbstractC39481nm.A0E(c4mk, "default_hint_override", composerConfiguration.A1H);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0n, "default_privacy_setting_configuration");
            boolean z5 = composerConfiguration.A1c;
            c4mk.A16("disable_auto_open_photo_layouts_bottom_picker");
            c4mk.A1D(z5);
            boolean z6 = composerConfiguration.A1d;
            c4mk.A16("disable_gen_a_i_transparency_disclosure_label");
            c4mk.A1D(z6);
            boolean z7 = composerConfiguration.A1e;
            c4mk.A16("disable_ig_feed_cross_posting");
            c4mk.A1D(z7);
            boolean z8 = composerConfiguration.A1f;
            c4mk.A16("disable_ig_threads_cross_posting");
            c4mk.A1D(z8);
            boolean z9 = composerConfiguration.A1g;
            c4mk.A16("disable_plain_text_style");
            c4mk.A1D(z9);
            boolean z10 = composerConfiguration.A1h;
            c4mk.A16("disable_post_to_wall");
            c4mk.A1D(z10);
            boolean z11 = composerConfiguration.A1i;
            c4mk.A16("disable_s_a_t_p_in_edit");
            c4mk.A1D(z11);
            boolean z12 = composerConfiguration.A1j;
            c4mk.A16("disable_sticky_rich_text_style");
            c4mk.A1D(z12);
            boolean z13 = composerConfiguration.A1k;
            c4mk.A16("disabled_privacy_selector_pill");
            c4mk.A1D(z13);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0z, "edit_composer_pre_filled_data");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "edit_post_feature_capabilities", composerConfiguration.A18);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0o, "events_share_metadata_param");
            AbstractC39481nm.A0E(c4mk, "external_ref_name", composerConfiguration.A1I);
            AbstractC39481nm.A0E(c4mk, "feedback_source", composerConfiguration.A1J);
            AbstractC39481nm.A0E(c4mk, "global_hint_override", composerConfiguration.A1K);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0p, "goodwill_product_system");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0q, "goodwill_video");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0N, "gratitude_post_model");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0O, "group_configuration");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A09, "initial_action_items_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0A, "initial_affiliate_link");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A15, "initial_app_attribution");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A07, "initial_collaborative_prompts_model");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A08, "initial_community_giving_model");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0E, "initial_composer_call_to_action");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0H, "initial_composer_fan_recognition_model");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0I, "initial_composer_fan_wall_model");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0M, "initial_composer_gif_file_model");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0b, "initial_composer_music_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.Asy(), "initial_composer_text_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0F, "initial_different_voice");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0J, "initial_file_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A13, "initial_folder");
            AbstractC39481nm.A0E(c4mk, "initial_frame_photo_layout_background_color", composerConfiguration.A1L);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0K, "initial_fundraiser_for_story");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0L, "initial_gift_card_model");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0P, "initial_group_post_topic_model");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0Q, "initial_groups_a_i_conversation_starters_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0R, "initial_groups_chats_post_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0S, "initial_groups_welcome_post_data");
            boolean z14 = composerConfiguration.A1l;
            c4mk.A16("initial_is_self_disclosed_as_a_i_generated");
            c4mk.A1D(z14);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0V, "initial_location_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0W, "initial_looking_for_players_model");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0X, "initial_major_life_event_model");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0s, "initial_marketing_messages_topic");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0Y, "initial_marketplace_job_model");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "initial_media", composerConfiguration.A19);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0c, "initial_offer_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0d, "initial_page_recommendation_model");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0e, "initial_page_target_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0f, "initial_poll_data");
            AbstractC39481nm.A0E(c4mk, "initial_post_title_message_text", composerConfiguration.A1M);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A14, "initial_privacy_override");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0g, "initial_profile_directory_post_data");
            AbstractC39481nm.A0D(c4mk, composerConfiguration.A1D, "initial_publish_schedule_time");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A10, "initial_rich_text_style");
            AbstractC39481nm.A0E(c4mk, "initial_selected_photo_layout", composerConfiguration.A1N);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0h, "initial_share_params");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0D, "initial_tagged_branded_content");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "initial_tagged_users", composerConfiguration.A1A);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A12, "initial_target_album");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.At5(), "initial_target_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.At6(), "initial_text");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0x, "initial_throwback_card");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0m, "initial_video_meetup_model");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A11, "inspiration_configuration");
            AbstractC39481nm.A0E(c4mk, "instant_game_entry_point_data", composerConfiguration.A1O);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "interception_configs", composerConfiguration.A1B);
            boolean z15 = composerConfiguration.A1m;
            c4mk.A16("is_edit");
            c4mk.A1D(z15);
            boolean z16 = composerConfiguration.A1n;
            c4mk.A16("is_edit_privacy_enabled");
            c4mk.A1D(z16);
            boolean z17 = composerConfiguration.A1o;
            c4mk.A16("is_edit_tag_enabled");
            c4mk.A1D(z17);
            boolean z18 = composerConfiguration.A1p;
            c4mk.A16("is_fire_and_forget");
            c4mk.A1D(z18);
            boolean z19 = composerConfiguration.A1q;
            c4mk.A16("is_from_stories_composer");
            c4mk.A1D(z19);
            boolean z20 = composerConfiguration.A1r;
            c4mk.A16("is_from_tagged_promotion_surface");
            c4mk.A1D(z20);
            boolean z21 = composerConfiguration.A1s;
            c4mk.A16("is_gif_link_supported");
            c4mk.A1D(z21);
            boolean z22 = composerConfiguration.A1t;
            c4mk.A16("is_goodwill_composer__d_o__n_o_t__u_s_e");
            c4mk.A1D(z22);
            boolean z23 = composerConfiguration.A1u;
            c4mk.A16("is_group_linking_post");
            c4mk.A1D(z23);
            boolean z24 = composerConfiguration.A1v;
            c4mk.A16("is_live_composer_disabled");
            c4mk.A1D(z24);
            boolean z25 = composerConfiguration.A1w;
            c4mk.A16("is_loaded_from_draft");
            c4mk.A1D(z25);
            boolean z26 = composerConfiguration.A1x;
            c4mk.A16("is_schedule_post_supported_for_undirected");
            c4mk.A1D(z26);
            boolean z27 = composerConfiguration.A1y;
            c4mk.A16("is_shared_from_stella_app");
            c4mk.A1D(z27);
            boolean z28 = composerConfiguration.A1z;
            c4mk.A16("is_text_a_i_pregenerated");
            c4mk.A1D(z28);
            boolean z29 = composerConfiguration.A20;
            c4mk.A16("is_throwback_post");
            c4mk.A1D(z29);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.Avl(), "launch_logging_params");
            AbstractC39481nm.A0E(c4mk, "legacy_api_story_id", composerConfiguration.A1P);
            AbstractC39481nm.A0E(c4mk, "live_video_init_format", composerConfiguration.A1Q);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0U, "local_community_post_model");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "media_selected_on_edit_flow", composerConfiguration.A1C);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0Z, "meme_remix_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0a, "memorial_post_data");
            AbstractC39481nm.A0E(c4mk, AbstractC50862Ofx.A00(96), composerConfiguration.A1R);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A03, "minutiae_object_tag");
            int i = composerConfiguration.A00;
            c4mk.A16("native_templates_client_id");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "nectar_module", composerConfiguration.A1S);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0t, "news_feed_share_analytics_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0u, "platform_configuration");
            AbstractC39481nm.A0E(c4mk, AbstractC50862Ofx.A00(105), composerConfiguration.A1T);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0v, "rms_recommendation_logging_data");
            boolean z30 = composerConfiguration.A21;
            c4mk.A16("should_disable_friend_tagging");
            c4mk.A1D(z30);
            boolean z31 = composerConfiguration.A22;
            c4mk.A16("should_disable_mentions");
            c4mk.A1D(z31);
            boolean z32 = composerConfiguration.A23;
            c4mk.A16("should_disable_photos");
            c4mk.A1D(z32);
            boolean z33 = composerConfiguration.A24;
            c4mk.A16("should_exclude_from_track1_composer__d_o__n_o_t__u_s_e");
            c4mk.A1D(z33);
            boolean z34 = composerConfiguration.A25;
            c4mk.A16("should_open_with_collapsed_sprouts");
            c4mk.A1D(z34);
            boolean z35 = composerConfiguration.A26;
            c4mk.A16("should_open_with_keyboard");
            c4mk.A1D(z35);
            boolean z36 = composerConfiguration.A27;
            c4mk.A16("should_reorder_activity_to_front__d_o__n_o_t__u_s_e");
            c4mk.A1D(z36);
            boolean z37 = composerConfiguration.A28;
            c4mk.A16("should_show_tag_products_button");
            c4mk.A1D(z37);
            boolean z38 = composerConfiguration.A29;
            c4mk.A16("should_use_optimistic_posting");
            c4mk.A1D(z38);
            boolean z39 = composerConfiguration.A2A;
            c4mk.A16("show_posting_message_on_composer_post");
            c4mk.A1D(z39);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0r, "sprouts_for_entity");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.BG1(), "story_destination_config");
            AbstractC39481nm.A0E(c4mk, "story_id", composerConfiguration.A1U);
            AbstractC39481nm.A0E(c4mk, "thread_id", composerConfiguration.A1V);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0k, "threed_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0w, "throwback_camera_roll_media_info");
            AbstractC39481nm.A0E(c4mk, "tofu_tray_session_id", composerConfiguration.A1W);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerConfiguration.A0y, "work_draft_for_data");
            c4mk.A0j();
        }
    }

    public ComposerConfiguration(TVw tVw) {
        String str;
        this.A1Y = tVw.A1Y;
        this.A1E = tVw.A1E;
        this.A04 = tVw.A04;
        this.A1F = tVw.A1F;
        this.A06 = tVw.A06;
        this.A0B = tVw.A0B;
        this.A1G = tVw.A1G;
        this.A1Z = tVw.A1Z;
        this.A1a = tVw.A1a;
        this.A1b = tVw.A1b;
        this.A0C = tVw.A0C;
        this.A0G = tVw.A0G;
        this.A02 = tVw.A02;
        this.A0l = tVw.A0l;
        this.A16 = tVw.A16;
        ImmutableList immutableList = tVw.A17;
        C2N6.A07(immutableList, "customRichTextStyles");
        this.A17 = immutableList;
        this.A1H = tVw.A1H;
        this.A0n = tVw.A0n;
        this.A1c = tVw.A1c;
        this.A1d = tVw.A1d;
        this.A1e = tVw.A1e;
        this.A1f = tVw.A1f;
        this.A1g = tVw.A1g;
        this.A1h = tVw.A1h;
        this.A1i = tVw.A1i;
        this.A1j = tVw.A1j;
        this.A1k = tVw.A1k;
        this.A0z = tVw.A0z;
        ImmutableList immutableList2 = tVw.A18;
        C2N6.A07(immutableList2, "editPostFeatureCapabilities");
        this.A18 = immutableList2;
        this.A0o = tVw.A0o;
        this.A1I = tVw.A1I;
        this.A1J = tVw.A1J;
        this.A1K = tVw.A1K;
        this.A0p = tVw.A0p;
        this.A0q = tVw.A0q;
        this.A0N = tVw.A0N;
        this.A0O = tVw.A0O;
        this.A09 = tVw.A09;
        this.A0A = tVw.A0A;
        this.A15 = tVw.A15;
        this.A07 = tVw.A07;
        this.A08 = tVw.A08;
        this.A0E = tVw.A0E;
        this.A0H = tVw.A0H;
        this.A0I = tVw.A0I;
        this.A0M = tVw.A0M;
        this.A0b = tVw.A0b;
        this.A0j = tVw.A0j;
        this.A0F = tVw.A0F;
        this.A0J = tVw.A0J;
        this.A13 = tVw.A13;
        this.A1L = tVw.A1L;
        this.A0K = tVw.A0K;
        this.A0L = tVw.A0L;
        this.A0P = tVw.A0P;
        this.A0Q = tVw.A0Q;
        this.A0R = tVw.A0R;
        this.A0S = tVw.A0S;
        this.A1l = tVw.A1l;
        this.A0V = tVw.A0V;
        this.A0W = tVw.A0W;
        this.A0X = tVw.A0X;
        this.A0s = tVw.A0s;
        this.A0Y = tVw.A0Y;
        ImmutableList immutableList3 = tVw.A19;
        C2N6.A07(immutableList3, "initialMedia");
        this.A19 = immutableList3;
        this.A0c = tVw.A0c;
        this.A0d = tVw.A0d;
        this.A0e = tVw.A0e;
        this.A0f = tVw.A0f;
        this.A1M = tVw.A1M;
        this.A14 = tVw.A14;
        this.A0g = tVw.A0g;
        this.A1D = tVw.A1D;
        this.A10 = tVw.A10;
        this.A1N = tVw.A1N;
        this.A0h = tVw.A0h;
        this.A0D = tVw.A0D;
        ImmutableList immutableList4 = tVw.A1A;
        C2N6.A07(immutableList4, "initialTaggedUsers");
        this.A1A = immutableList4;
        this.A12 = tVw.A12;
        this.A0i = tVw.A0i;
        this.A05 = tVw.A05;
        this.A0x = tVw.A0x;
        this.A0m = tVw.A0m;
        this.A11 = tVw.A11;
        this.A1O = tVw.A1O;
        ImmutableList immutableList5 = tVw.A1B;
        C2N6.A07(immutableList5, "interceptionConfigs");
        this.A1B = immutableList5;
        this.A1m = tVw.A1m;
        this.A1n = tVw.A1n;
        this.A1o = tVw.A1o;
        this.A1p = tVw.A1p;
        this.A1q = tVw.A1q;
        this.A1r = tVw.A1r;
        this.A1s = tVw.A1s;
        this.A1t = tVw.A1t;
        this.A1u = tVw.A1u;
        this.A1v = tVw.A1v;
        this.A1w = tVw.A1w;
        this.A1x = tVw.A1x;
        this.A1y = tVw.A1y;
        this.A1z = tVw.A1z;
        this.A20 = tVw.A20;
        this.A0T = tVw.A0T;
        this.A1P = tVw.A1P;
        this.A1Q = tVw.A1Q;
        this.A0U = tVw.A0U;
        this.A1C = tVw.A1C;
        this.A0Z = tVw.A0Z;
        this.A0a = tVw.A0a;
        this.A1R = tVw.A1R;
        this.A03 = tVw.A03;
        this.A00 = tVw.A00;
        this.A1S = tVw.A1S;
        this.A0t = tVw.A0t;
        this.A0u = tVw.A0u;
        this.A1T = tVw.A1T;
        this.A0v = tVw.A0v;
        this.A21 = tVw.A21;
        this.A22 = tVw.A22;
        this.A23 = tVw.A23;
        this.A24 = tVw.A24;
        this.A25 = tVw.A25;
        this.A26 = tVw.A26;
        this.A27 = tVw.A27;
        this.A28 = tVw.A28;
        this.A29 = tVw.A29;
        this.A2A = tVw.A2A;
        this.A0r = tVw.A0r;
        this.A01 = tVw.A01;
        this.A1U = tVw.A1U;
        String str2 = tVw.A1V;
        C2N6.A07(str2, "threadId");
        this.A1V = str2;
        this.A0k = tVw.A0k;
        this.A0w = tVw.A0w;
        this.A1W = tVw.A1W;
        this.A0y = tVw.A0y;
        this.A1X = Collections.unmodifiableSet(tVw.A1X);
        EnumC56814SWw enumC56814SWwAfa = Afa();
        EnumC56814SWw enumC56814SWw = EnumC56814SWw.A05;
        String strA00 = AnonymousClass000.A00(4);
        if (enumC56814SWwAfa == enumC56814SWw && this.A0h == null && this.A0u == null) {
            throw AnonymousClass001.A0L(strA00);
        }
        boolean zA1W = C18O.A1W(enumC56814SWwAfa, enumC56814SWw);
        ComposerShareParams composerShareParams = this.A0h;
        if (zA1W != (composerShareParams != null && composerShareParams.isReshare)) {
            throw AnonymousClass001.A0L(strA00);
        }
        ComposerDifferentVoiceData composerDifferentVoiceData = this.A0F;
        if (composerDifferentVoiceData != null && composerDifferentVoiceData.A00 != null) {
            if (composerDifferentVoiceData.A01 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (composerDifferentVoiceData.A02 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        }
        ComposerPageTargetData composerPageTargetData = this.A0e;
        if (composerDifferentVoiceData != null && composerDifferentVoiceData.A00 != null && composerPageTargetData != null && (str = composerPageTargetData.A0G) != null && str.length() > 0) {
            if (!C24750yX.areEqual(composerDifferentVoiceData.A01, str)) {
                throw AnonymousClass001.A0L(strA00);
            }
            if (!C24750yX.areEqual(composerDifferentVoiceData.A02, composerPageTargetData.A0I)) {
                throw AnonymousClass001.A0L(strA00);
            }
        }
        if (this.A0z != null && !this.A1m) {
            throw AnonymousClass001.A0L(strA00);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.UBa
    @Deprecated
    public EnumC56814SWw Afa() {
        if (this.A1X.contains("composerType")) {
            return this.A0l;
        }
        if (A2G == null) {
            synchronized (this) {
                if (A2G == null) {
                    A2G = EnumC56814SWw.A06;
                }
            }
        }
        return A2G;
    }

    @Override // p000X.UBa
    public ComposerTextData Asy() {
        if (this.A1X.contains("initialComposerTextData")) {
            return this.A0j;
        }
        if (A2F == null) {
            synchronized (this) {
                if (A2F == null) {
                    ImmutableList.m410of();
                    ImmutableList immutableListM410of = ImmutableList.m410of();
                    C2N6.A07(immutableListM410of, AbstractC50862Ofx.A00(211));
                    A2F = new ComposerTextData(immutableListM410of);
                }
            }
        }
        return A2F;
    }

    @Override // p000X.UBa
    public ComposerTargetData At5() {
        if (this.A1X.contains("initialTargetData")) {
            return this.A0i;
        }
        if (A2E == null) {
            synchronized (this) {
                if (A2E == null) {
                    A2E = InterfaceC56054Rv2.A00;
                }
            }
        }
        return A2E;
    }

    @Override // p000X.UBa
    public GraphQLTextWithEntities At6() {
        if (this.A1X.contains("initialText")) {
            return this.A05;
        }
        if (A2C == null) {
            synchronized (this) {
                if (A2C == null) {
                    GraphQLTextWithEntities graphQLTextWithEntitiesA00 = AbstractC57470So1.A00("");
                    C24750yX.A0C(graphQLTextWithEntitiesA00);
                    A2C = graphQLTextWithEntitiesA00;
                }
            }
        }
        return A2C;
    }

    @Override // p000X.UBa
    public ComposerLaunchLoggingParams Avl() {
        if (this.A1X.contains("launchLoggingParams")) {
            return this.A0T;
        }
        if (A2D == null) {
            synchronized (this) {
                if (A2D == null) {
                    A2D = new ComposerLaunchLoggingParams(new TN3());
                }
            }
        }
        return A2D;
    }

    @Override // p000X.UBa
    public StoryDestinationConfiguration BG1() {
        if (this.A1X.contains("storyDestinationConfig")) {
            return this.A01;
        }
        if (A2B == null) {
            synchronized (this) {
                if (A2B == null) {
                    A2B = new StoryDestinationConfiguration(null, null, null, null, false, false, false);
                }
            }
        }
        return A2B;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerConfiguration) {
                ComposerConfiguration composerConfiguration = (ComposerConfiguration) obj;
                if (this.A1Y != composerConfiguration.A1Y || !C24750yX.areEqual(this.A1E, composerConfiguration.A1E) || !C24750yX.areEqual(this.A04, composerConfiguration.A04) || !C24750yX.areEqual(this.A1F, composerConfiguration.A1F) || !C24750yX.areEqual(this.A06, composerConfiguration.A06) || !C24750yX.areEqual(this.A0B, composerConfiguration.A0B) || !C24750yX.areEqual(this.A1G, composerConfiguration.A1G) || this.A1Z != composerConfiguration.A1Z || this.A1a != composerConfiguration.A1a || this.A1b != composerConfiguration.A1b || !C24750yX.areEqual(this.A0C, composerConfiguration.A0C) || !C24750yX.areEqual(this.A0G, composerConfiguration.A0G) || !C24750yX.areEqual(this.A02, composerConfiguration.A02) || Afa() != composerConfiguration.Afa() || !C24750yX.areEqual(this.A16, composerConfiguration.A16) || !C24750yX.areEqual(this.A17, composerConfiguration.A17) || !C24750yX.areEqual(this.A1H, composerConfiguration.A1H) || this.A0n != composerConfiguration.A0n || this.A1c != composerConfiguration.A1c || this.A1d != composerConfiguration.A1d || this.A1e != composerConfiguration.A1e || this.A1f != composerConfiguration.A1f || this.A1g != composerConfiguration.A1g || this.A1h != composerConfiguration.A1h || this.A1i != composerConfiguration.A1i || this.A1j != composerConfiguration.A1j || this.A1k != composerConfiguration.A1k || !C24750yX.areEqual(this.A0z, composerConfiguration.A0z) || !C24750yX.areEqual(this.A18, composerConfiguration.A18) || !C24750yX.areEqual(this.A0o, composerConfiguration.A0o) || !C24750yX.areEqual(this.A1I, composerConfiguration.A1I) || !C24750yX.areEqual(this.A1J, composerConfiguration.A1J) || !C24750yX.areEqual(this.A1K, composerConfiguration.A1K) || !C24750yX.areEqual(this.A0p, composerConfiguration.A0p) || !C24750yX.areEqual(this.A0q, composerConfiguration.A0q) || !C24750yX.areEqual(this.A0N, composerConfiguration.A0N) || !C24750yX.areEqual(this.A0O, composerConfiguration.A0O) || !C24750yX.areEqual(this.A09, composerConfiguration.A09) || !C24750yX.areEqual(this.A0A, composerConfiguration.A0A) || !C24750yX.areEqual(this.A15, composerConfiguration.A15) || !C24750yX.areEqual(this.A07, composerConfiguration.A07) || !C24750yX.areEqual(this.A08, composerConfiguration.A08) || !C24750yX.areEqual(this.A0E, composerConfiguration.A0E) || !C24750yX.areEqual(this.A0H, composerConfiguration.A0H) || !C24750yX.areEqual(this.A0I, composerConfiguration.A0I) || !C24750yX.areEqual(this.A0M, composerConfiguration.A0M) || !C24750yX.areEqual(this.A0b, composerConfiguration.A0b) || !C24750yX.areEqual(Asy(), composerConfiguration.Asy()) || !C24750yX.areEqual(this.A0F, composerConfiguration.A0F) || !C24750yX.areEqual(this.A0J, composerConfiguration.A0J) || !C24750yX.areEqual(this.A13, composerConfiguration.A13) || !C24750yX.areEqual(this.A1L, composerConfiguration.A1L) || !C24750yX.areEqual(this.A0K, composerConfiguration.A0K) || !C24750yX.areEqual(this.A0L, composerConfiguration.A0L) || !C24750yX.areEqual(this.A0P, composerConfiguration.A0P) || !C24750yX.areEqual(this.A0Q, composerConfiguration.A0Q) || !C24750yX.areEqual(this.A0R, composerConfiguration.A0R) || !C24750yX.areEqual(this.A0S, composerConfiguration.A0S) || this.A1l != composerConfiguration.A1l || !C24750yX.areEqual(this.A0V, composerConfiguration.A0V) || !C24750yX.areEqual(this.A0W, composerConfiguration.A0W) || !C24750yX.areEqual(this.A0X, composerConfiguration.A0X) || !C24750yX.areEqual(this.A0s, composerConfiguration.A0s) || !C24750yX.areEqual(this.A0Y, composerConfiguration.A0Y) || !C24750yX.areEqual(this.A19, composerConfiguration.A19) || !C24750yX.areEqual(this.A0c, composerConfiguration.A0c) || !C24750yX.areEqual(this.A0d, composerConfiguration.A0d) || !C24750yX.areEqual(this.A0e, composerConfiguration.A0e) || !C24750yX.areEqual(this.A0f, composerConfiguration.A0f) || !C24750yX.areEqual(this.A1M, composerConfiguration.A1M) || !C24750yX.areEqual(this.A14, composerConfiguration.A14) || !C24750yX.areEqual(this.A0g, composerConfiguration.A0g) || !C24750yX.areEqual(this.A1D, composerConfiguration.A1D) || !C24750yX.areEqual(this.A10, composerConfiguration.A10) || !C24750yX.areEqual(this.A1N, composerConfiguration.A1N) || !C24750yX.areEqual(this.A0h, composerConfiguration.A0h) || !C24750yX.areEqual(this.A0D, composerConfiguration.A0D) || !C24750yX.areEqual(this.A1A, composerConfiguration.A1A) || !C24750yX.areEqual(this.A12, composerConfiguration.A12) || !C24750yX.areEqual(At5(), composerConfiguration.At5()) || !C24750yX.areEqual(At6(), composerConfiguration.At6()) || !C24750yX.areEqual(this.A0x, composerConfiguration.A0x) || !C24750yX.areEqual(this.A0m, composerConfiguration.A0m) || !C24750yX.areEqual(this.A11, composerConfiguration.A11) || !C24750yX.areEqual(this.A1O, composerConfiguration.A1O) || !C24750yX.areEqual(this.A1B, composerConfiguration.A1B) || this.A1m != composerConfiguration.A1m || this.A1n != composerConfiguration.A1n || this.A1o != composerConfiguration.A1o || this.A1p != composerConfiguration.A1p || this.A1q != composerConfiguration.A1q || this.A1r != composerConfiguration.A1r || this.A1s != composerConfiguration.A1s || this.A1t != composerConfiguration.A1t || this.A1u != composerConfiguration.A1u || this.A1v != composerConfiguration.A1v || this.A1w != composerConfiguration.A1w || this.A1x != composerConfiguration.A1x || this.A1y != composerConfiguration.A1y || this.A1z != composerConfiguration.A1z || this.A20 != composerConfiguration.A20 || !C24750yX.areEqual(Avl(), composerConfiguration.Avl()) || !C24750yX.areEqual(this.A1P, composerConfiguration.A1P) || !C24750yX.areEqual(this.A1Q, composerConfiguration.A1Q) || !C24750yX.areEqual(this.A0U, composerConfiguration.A0U) || !C24750yX.areEqual(this.A1C, composerConfiguration.A1C) || !C24750yX.areEqual(this.A0Z, composerConfiguration.A0Z) || !C24750yX.areEqual(this.A0a, composerConfiguration.A0a) || !C24750yX.areEqual(this.A1R, composerConfiguration.A1R) || !C24750yX.areEqual(this.A03, composerConfiguration.A03) || this.A00 != composerConfiguration.A00 || !C24750yX.areEqual(this.A1S, composerConfiguration.A1S) || !C24750yX.areEqual(this.A0t, composerConfiguration.A0t) || !C24750yX.areEqual(this.A0u, composerConfiguration.A0u) || !C24750yX.areEqual(this.A1T, composerConfiguration.A1T) || !C24750yX.areEqual(this.A0v, composerConfiguration.A0v) || this.A21 != composerConfiguration.A21 || this.A22 != composerConfiguration.A22 || this.A23 != composerConfiguration.A23 || this.A24 != composerConfiguration.A24 || this.A25 != composerConfiguration.A25 || this.A26 != composerConfiguration.A26 || this.A27 != composerConfiguration.A27 || this.A28 != composerConfiguration.A28 || this.A29 != composerConfiguration.A29 || this.A2A != composerConfiguration.A2A || !C24750yX.areEqual(this.A0r, composerConfiguration.A0r) || !C24750yX.areEqual(BG1(), composerConfiguration.BG1()) || !C24750yX.areEqual(this.A1U, composerConfiguration.A1U) || !C24750yX.areEqual(this.A1V, composerConfiguration.A1V) || !C24750yX.areEqual(this.A0k, composerConfiguration.A0k) || !C24750yX.areEqual(this.A0w, composerConfiguration.A0w) || !C24750yX.areEqual(this.A1W, composerConfiguration.A1W) || !C24750yX.areEqual(this.A0y, composerConfiguration.A0y)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A1H, C2N6.A04(this.A17, C2N6.A04(this.A16, (C2N6.A04(this.A02, C2N6.A04(this.A0G, C2N6.A04(this.A0C, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A1G, C2N6.A04(this.A0B, C2N6.A04(this.A06, C2N6.A04(this.A1F, C2N6.A04(this.A04, C2N6.A04(this.A1E, C2N6.A05(this.A1Y))))))), this.A1Z), this.A1a), this.A1b)))) * 31) + AbstractC165647oU.A08(Afa()))));
        EnumC56732STp enumC56732STp = this.A0n;
        return C2N6.A04(this.A0y, C2N6.A04(this.A1W, C2N6.A04(this.A0w, C2N6.A04(this.A0k, C2N6.A04(this.A1V, C2N6.A04(this.A1U, C2N6.A04(BG1(), C2N6.A04(this.A0r, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A0v, C2N6.A04(this.A1T, C2N6.A04(this.A0u, C2N6.A04(this.A0t, C2N6.A04(this.A1S, (C2N6.A04(this.A03, C2N6.A04(this.A1R, C2N6.A04(this.A0a, C2N6.A04(this.A0Z, C2N6.A04(this.A1C, C2N6.A04(this.A0U, C2N6.A04(this.A1Q, C2N6.A04(this.A1P, C2N6.A04(Avl(), C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A1B, C2N6.A04(this.A1O, C2N6.A04(this.A11, C2N6.A04(this.A0m, C2N6.A04(this.A0x, C2N6.A04(At6(), C2N6.A04(At5(), C2N6.A04(this.A12, C2N6.A04(this.A1A, C2N6.A04(this.A0D, C2N6.A04(this.A0h, C2N6.A04(this.A1N, C2N6.A04(this.A10, C2N6.A04(this.A1D, C2N6.A04(this.A0g, C2N6.A04(this.A14, C2N6.A04(this.A1M, C2N6.A04(this.A0f, C2N6.A04(this.A0e, C2N6.A04(this.A0d, C2N6.A04(this.A0c, C2N6.A04(this.A19, C2N6.A04(this.A0Y, C2N6.A04(this.A0s, C2N6.A04(this.A0X, C2N6.A04(this.A0W, C2N6.A04(this.A0V, C2N6.A02(C2N6.A04(this.A0S, C2N6.A04(this.A0R, C2N6.A04(this.A0Q, C2N6.A04(this.A0P, C2N6.A04(this.A0L, C2N6.A04(this.A0K, C2N6.A04(this.A1L, C2N6.A04(this.A13, C2N6.A04(this.A0J, C2N6.A04(this.A0F, C2N6.A04(Asy(), C2N6.A04(this.A0b, C2N6.A04(this.A0M, C2N6.A04(this.A0I, C2N6.A04(this.A0H, C2N6.A04(this.A0E, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A15, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A0O, C2N6.A04(this.A0N, C2N6.A04(this.A0q, C2N6.A04(this.A0p, C2N6.A04(this.A1K, C2N6.A04(this.A1J, C2N6.A04(this.A1I, C2N6.A04(this.A0o, C2N6.A04(this.A18, C2N6.A04(this.A0z, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02((iA04 * 31) + (enumC56732STp != null ? enumC56732STp.ordinal() : -1), this.A1c), this.A1d), this.A1e), this.A1f), this.A1g), this.A1h), this.A1i), this.A1j), this.A1k)))))))))))))))))))))))))))))))), this.A1l)))))))))))))))))))))))))))), this.A1m), this.A1n), this.A1o), this.A1p), this.A1q), this.A1r), this.A1s), this.A1t), this.A1u), this.A1v), this.A1w), this.A1x), this.A1y), this.A1z), this.A20)))))))))) * 31) + this.A00))))), this.A21), this.A22), this.A23), this.A24), this.A25), this.A26), this.A27), this.A28), this.A29), this.A2A)))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A1Y ? 1 : 0);
        C18P.A10(parcel, this.A1E);
        AbstractC44815L6u.A0x(parcel, this.A04);
        C18P.A10(parcel, this.A1F);
        AvatarFeatureData avatarFeatureData = this.A06;
        if (avatarFeatureData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            avatarFeatureData.writeToParcel(parcel, i);
        }
        ComposerBirthdayData composerBirthdayData = this.A0B;
        if (composerBirthdayData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerBirthdayData.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A1G);
        parcel.writeInt(this.A1Z ? 1 : 0);
        parcel.writeInt(this.A1a ? 1 : 0);
        parcel.writeInt(this.A1b ? 1 : 0);
        ComposerBizData composerBizData = this.A0C;
        if (composerBizData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerBizData.writeToParcel(parcel, i);
        }
        ComposerFanHubModel composerFanHubModel = this.A0G;
        if (composerFanHubModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerFanHubModel.writeToParcel(parcel, i);
        }
        ComposerMediaTemplate composerMediaTemplate = this.A02;
        if (composerMediaTemplate == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerMediaTemplate.writeToParcel(parcel, i);
        }
        C18P.A0x(parcel, this.A0l);
        ImmutableList immutableList = this.A16;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                C18O.A0z(parcel, c4ggA16);
            }
        }
        C4GG c4ggA0a = C18P.A0a(parcel, this.A17);
        while (c4ggA0a.hasNext()) {
            C18O.A0z(parcel, c4ggA0a);
        }
        C18P.A10(parcel, this.A1H);
        C18P.A0x(parcel, this.A0n);
        parcel.writeInt(this.A1c ? 1 : 0);
        parcel.writeInt(this.A1d ? 1 : 0);
        parcel.writeInt(this.A1e ? 1 : 0);
        parcel.writeInt(this.A1f ? 1 : 0);
        parcel.writeInt(this.A1g ? 1 : 0);
        parcel.writeInt(this.A1h ? 1 : 0);
        parcel.writeInt(this.A1i ? 1 : 0);
        parcel.writeInt(this.A1j ? 1 : 0);
        parcel.writeInt(this.A1k ? 1 : 0);
        EditComposerPreFilledData editComposerPreFilledData = this.A0z;
        if (editComposerPreFilledData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            editComposerPreFilledData.writeToParcel(parcel, i);
        }
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A18);
        while (c4ggA0a2.hasNext()) {
            AbstractC93734aB.A1J(parcel, (SVI) c4ggA0a2.next());
        }
        EventsShareMetadataParam eventsShareMetadataParam = this.A0o;
        if (eventsShareMetadataParam == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            eventsShareMetadataParam.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A1I);
        C18P.A10(parcel, this.A1J);
        C18P.A10(parcel, this.A1K);
        GoodwillProductSystem goodwillProductSystem = this.A0p;
        if (goodwillProductSystem == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            goodwillProductSystem.writeToParcel(parcel, i);
        }
        GoodwillVideo goodwillVideo = this.A0q;
        if (goodwillVideo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            goodwillVideo.writeToParcel(parcel, i);
        }
        ComposerGratitudePostModel composerGratitudePostModel = this.A0N;
        if (composerGratitudePostModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerGratitudePostModel.writeToParcel(parcel, i);
        }
        ComposerGroupConfiguration composerGroupConfiguration = this.A0O;
        if (composerGroupConfiguration == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerGroupConfiguration.writeToParcel(parcel, i);
        }
        ComposerActionItemsData composerActionItemsData = this.A09;
        if (composerActionItemsData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerActionItemsData.writeToParcel(parcel, i);
        }
        ComposerAffiliateLink composerAffiliateLink = this.A0A;
        if (composerAffiliateLink == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerAffiliateLink.writeToParcel(parcel, i);
        }
        ComposerAppAttribution composerAppAttribution = this.A15;
        if (composerAppAttribution == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerAppAttribution.writeToParcel(parcel, i);
        }
        CollaborativePromptsModel collaborativePromptsModel = this.A07;
        if (collaborativePromptsModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            collaborativePromptsModel.writeToParcel(parcel, i);
        }
        CommunityGivingModel communityGivingModel = this.A08;
        if (communityGivingModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            communityGivingModel.writeToParcel(parcel, i);
        }
        ComposerCallToAction composerCallToAction = this.A0E;
        if (composerCallToAction == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerCallToAction.writeToParcel(parcel, i);
        }
        ComposerFanRecognitionModel composerFanRecognitionModel = this.A0H;
        if (composerFanRecognitionModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerFanRecognitionModel.writeToParcel(parcel, i);
        }
        ComposerFanWallModel composerFanWallModel = this.A0I;
        if (composerFanWallModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerFanWallModel.writeToParcel(parcel, i);
        }
        ComposerGifFileModel composerGifFileModel = this.A0M;
        if (composerGifFileModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerGifFileModel.writeToParcel(parcel, i);
        }
        ComposerMusicData composerMusicData = this.A0b;
        if (composerMusicData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerMusicData.writeToParcel(parcel, i);
        }
        ComposerTextData composerTextData = this.A0j;
        if (composerTextData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerTextData.writeToParcel(parcel, i);
        }
        ComposerDifferentVoiceData composerDifferentVoiceData = this.A0F;
        if (composerDifferentVoiceData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerDifferentVoiceData.writeToParcel(parcel, i);
        }
        ComposerFileData composerFileData = this.A0J;
        if (composerFileData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerFileData.writeToParcel(parcel, i);
        }
        Folder folder = this.A13;
        if (folder == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            folder.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A1L);
        ComposerFundraiserForStoryData composerFundraiserForStoryData = this.A0K;
        if (composerFundraiserForStoryData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerFundraiserForStoryData.writeToParcel(parcel, i);
        }
        ComposerGetGiftCardPurchasesModel composerGetGiftCardPurchasesModel = this.A0L;
        if (composerGetGiftCardPurchasesModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerGetGiftCardPurchasesModel.writeToParcel(parcel, i);
        }
        ComposerGroupPostTopicModel composerGroupPostTopicModel = this.A0P;
        if (composerGroupPostTopicModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerGroupPostTopicModel.writeToParcel(parcel, i);
        }
        ComposerGroupsAIConversationStartersData composerGroupsAIConversationStartersData = this.A0Q;
        if (composerGroupsAIConversationStartersData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerGroupsAIConversationStartersData.writeToParcel(parcel, i);
        }
        ComposerGroupsChatsPostData composerGroupsChatsPostData = this.A0R;
        if (composerGroupsChatsPostData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerGroupsChatsPostData.writeToParcel(parcel, i);
        }
        ComposerGroupsWelcomePostData composerGroupsWelcomePostData = this.A0S;
        if (composerGroupsWelcomePostData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerGroupsWelcomePostData.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A1l ? 1 : 0);
        ComposerLocationInfo composerLocationInfo = this.A0V;
        if (composerLocationInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerLocationInfo.writeToParcel(parcel, i);
        }
        ComposerLookingForPlayersModel composerLookingForPlayersModel = this.A0W;
        if (composerLookingForPlayersModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerLookingForPlayersModel.writeToParcel(parcel, i);
        }
        ComposerMajorLifeEventData composerMajorLifeEventData = this.A0X;
        if (composerMajorLifeEventData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerMajorLifeEventData.writeToParcel(parcel, i);
        }
        MarketingMessagesTopic marketingMessagesTopic = this.A0s;
        if (marketingMessagesTopic == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            marketingMessagesTopic.writeToParcel(parcel, i);
        }
        ComposerMarketplaceJobModel composerMarketplaceJobModel = this.A0Y;
        if (composerMarketplaceJobModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerMarketplaceJobModel.writeToParcel(parcel, i);
        }
        C4GG c4ggA0a3 = C18P.A0a(parcel, this.A19);
        while (c4ggA0a3.hasNext()) {
            ((ComposerMedia) c4ggA0a3.next()).writeToParcel(parcel, i);
        }
        ComposerOfferData composerOfferData = this.A0c;
        if (composerOfferData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerOfferData.writeToParcel(parcel, i);
        }
        ComposerPageRecommendationModel composerPageRecommendationModel = this.A0d;
        if (composerPageRecommendationModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerPageRecommendationModel.writeToParcel(parcel, i);
        }
        ComposerPageTargetData composerPageTargetData = this.A0e;
        if (composerPageTargetData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerPageTargetData.writeToParcel(parcel, i);
        }
        ComposerPollData composerPollData = this.A0f;
        if (composerPollData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerPollData.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A1M);
        C18P.A0w(parcel, this.A14, i);
        ComposerProfileDirectoryPostData composerProfileDirectoryPostData = this.A0g;
        if (composerProfileDirectoryPostData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerProfileDirectoryPostData.writeToParcel(parcel, i);
        }
        C18P.A0z(parcel, this.A1D);
        ComposerRichTextStyle composerRichTextStyle = this.A10;
        if (composerRichTextStyle == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerRichTextStyle.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A1N);
        ComposerShareParams composerShareParams = this.A0h;
        if (composerShareParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerShareParams.writeToParcel(parcel, i);
        }
        ComposerBrandedContentData composerBrandedContentData = this.A0D;
        if (composerBrandedContentData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerBrandedContentData.writeToParcel(parcel, i);
        }
        C4GG c4ggA0a4 = C18P.A0a(parcel, this.A1A);
        while (c4ggA0a4.hasNext()) {
            ((ComposerTaggedUser) c4ggA0a4.next()).writeToParcel(parcel, i);
        }
        AbstractC44815L6u.A0x(parcel, this.A12);
        ComposerTargetData composerTargetData = this.A0i;
        if (composerTargetData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerTargetData.writeToParcel(parcel, i);
        }
        AbstractC44815L6u.A0x(parcel, this.A05);
        ThrowbackCard throwbackCard = this.A0x;
        if (throwbackCard == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            throwbackCard.writeToParcel(parcel, i);
        }
        ComposerVideoMeetupPostData composerVideoMeetupPostData = this.A0m;
        if (composerVideoMeetupPostData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerVideoMeetupPostData.writeToParcel(parcel, i);
        }
        InspirationConfiguration inspirationConfiguration = this.A11;
        if (inspirationConfiguration == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationConfiguration.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A1O);
        C4GG c4ggA0a5 = C18P.A0a(parcel, this.A1B);
        while (c4ggA0a5.hasNext()) {
            ((ComposerInterceptionConfig) c4ggA0a5.next()).writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A1m ? 1 : 0);
        parcel.writeInt(this.A1n ? 1 : 0);
        parcel.writeInt(this.A1o ? 1 : 0);
        parcel.writeInt(this.A1p ? 1 : 0);
        parcel.writeInt(this.A1q ? 1 : 0);
        parcel.writeInt(this.A1r ? 1 : 0);
        parcel.writeInt(this.A1s ? 1 : 0);
        parcel.writeInt(this.A1t ? 1 : 0);
        parcel.writeInt(this.A1u ? 1 : 0);
        parcel.writeInt(this.A1v ? 1 : 0);
        parcel.writeInt(this.A1w ? 1 : 0);
        parcel.writeInt(this.A1x ? 1 : 0);
        parcel.writeInt(this.A1y ? 1 : 0);
        parcel.writeInt(this.A1z ? 1 : 0);
        parcel.writeInt(this.A20 ? 1 : 0);
        ComposerLaunchLoggingParams composerLaunchLoggingParams = this.A0T;
        if (composerLaunchLoggingParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerLaunchLoggingParams.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A1P);
        C18P.A10(parcel, this.A1Q);
        ComposerLocalCommunityPostModel composerLocalCommunityPostModel = this.A0U;
        if (composerLocalCommunityPostModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerLocalCommunityPostModel.writeToParcel(parcel, i);
        }
        ImmutableList immutableList2 = this.A1C;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
            while (c4ggA162.hasNext()) {
                ((ComposerMedia) c4ggA162.next()).writeToParcel(parcel, i);
            }
        }
        ComposerMemeRemixData composerMemeRemixData = this.A0Z;
        if (composerMemeRemixData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerMemeRemixData.writeToParcel(parcel, i);
        }
        ComposerMemorialPostData composerMemorialPostData = this.A0a;
        if (composerMemorialPostData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerMemorialPostData.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A1R);
        MinutiaeObject minutiaeObject = this.A03;
        if (minutiaeObject == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            minutiaeObject.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A00);
        C18P.A10(parcel, this.A1S);
        NewsFeedShareAnalyticsData newsFeedShareAnalyticsData = this.A0t;
        if (newsFeedShareAnalyticsData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            newsFeedShareAnalyticsData.writeToParcel(parcel, i);
        }
        PlatformConfiguration platformConfiguration = this.A0u;
        if (platformConfiguration == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            platformConfiguration.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A1T);
        RMSRecommendationLoggingData rMSRecommendationLoggingData = this.A0v;
        if (rMSRecommendationLoggingData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            rMSRecommendationLoggingData.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A21 ? 1 : 0);
        parcel.writeInt(this.A22 ? 1 : 0);
        parcel.writeInt(this.A23 ? 1 : 0);
        parcel.writeInt(this.A24 ? 1 : 0);
        parcel.writeInt(this.A25 ? 1 : 0);
        parcel.writeInt(this.A26 ? 1 : 0);
        parcel.writeInt(this.A27 ? 1 : 0);
        parcel.writeInt(this.A28 ? 1 : 0);
        parcel.writeInt(this.A29 ? 1 : 0);
        parcel.writeInt(this.A2A ? 1 : 0);
        InlineSproutsSurfaceInfo inlineSproutsSurfaceInfo = this.A0r;
        if (inlineSproutsSurfaceInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inlineSproutsSurfaceInfo.writeToParcel(parcel, i);
        }
        StoryDestinationConfiguration storyDestinationConfiguration = this.A01;
        if (storyDestinationConfiguration == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            storyDestinationConfiguration.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A1U);
        parcel.writeString(this.A1V);
        ComposerThreedInfo composerThreedInfo = this.A0k;
        if (composerThreedInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerThreedInfo.writeToParcel(parcel, i);
        }
        ThrowbackCameraRollMediaInfo throwbackCameraRollMediaInfo = this.A0w;
        if (throwbackCameraRollMediaInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            throwbackCameraRollMediaInfo.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A1W);
        WorkDraftForData workDraftForData = this.A0y;
        if (workDraftForData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            workDraftForData.writeToParcel(parcel, i);
        }
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A1X);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
