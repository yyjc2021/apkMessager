package p000X;

import com.facebook.audience.model.interfaces.StoryDestinationConfiguration;
import com.facebook.composer.mediaeffect.model.ComposerMediaTemplate;
import com.facebook.composer.minutiae.model.MinutiaeObject;
import com.facebook.graphql.model.GraphQLStory;
import com.facebook.graphql.model.GraphQLTextWithEntities;
import com.facebook.ipc.composer.config.ComposerConfiguration;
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
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes11.dex */
public final class TVw {
    public static volatile TAP A2B;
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

    public TVw(UBa uBa) {
        this.A1X = AnonymousClass001.A0x();
        C2N6.A06(uBa);
        if (uBa instanceof ComposerConfiguration) {
            ComposerConfiguration composerConfiguration = (ComposerConfiguration) uBa;
            A01(this, composerConfiguration);
            this.A0l = composerConfiguration.A0l;
            this.A16 = composerConfiguration.A16;
            this.A17 = composerConfiguration.A17;
            A04(this, composerConfiguration);
            this.A18 = composerConfiguration.A18;
            A03(this, composerConfiguration);
            this.A0j = composerConfiguration.A0j;
            A02(this, composerConfiguration);
            this.A19 = composerConfiguration.A19;
            A00(this, composerConfiguration);
            this.A1A = composerConfiguration.A1A;
            this.A12 = composerConfiguration.A12;
            this.A0i = composerConfiguration.A0i;
            this.A05 = composerConfiguration.A05;
            this.A0x = composerConfiguration.A0x;
            this.A0m = composerConfiguration.A0m;
            this.A11 = composerConfiguration.A11;
            this.A1O = composerConfiguration.A1O;
            this.A1B = composerConfiguration.A1B;
            A05(this, composerConfiguration);
            this.A0T = composerConfiguration.A0T;
            A06(this, composerConfiguration);
            this.A01 = composerConfiguration.A01;
            this.A1U = composerConfiguration.A1U;
            this.A1V = composerConfiguration.A1V;
            this.A0k = composerConfiguration.A0k;
            this.A0w = composerConfiguration.A0w;
            this.A1W = composerConfiguration.A1W;
            this.A0y = composerConfiguration.A0y;
            this.A1X = new HashSet(composerConfiguration.A1X);
            return;
        }
        ComposerConfiguration composerConfiguration2 = (ComposerConfiguration) uBa;
        A01(this, composerConfiguration2);
        A08(uBa.Afa());
        this.A16 = composerConfiguration2.A16;
        ImmutableList immutableList = composerConfiguration2.A17;
        this.A17 = immutableList;
        C2N6.A07(immutableList, "customRichTextStyles");
        A04(this, composerConfiguration2);
        ImmutableList immutableList2 = composerConfiguration2.A18;
        this.A18 = immutableList2;
        C2N6.A07(immutableList2, "editPostFeatureCapabilities");
        A03(this, composerConfiguration2);
        ComposerTextData composerTextDataAsy = uBa.Asy();
        this.A0j = composerTextDataAsy;
        C2N6.A07(composerTextDataAsy, "initialComposerTextData");
        A07(this, "initialComposerTextData");
        A02(this, composerConfiguration2);
        A0C(composerConfiguration2.A19);
        A00(this, composerConfiguration2);
        ImmutableList immutableList3 = composerConfiguration2.A1A;
        this.A1A = immutableList3;
        C2N6.A07(immutableList3, "initialTaggedUsers");
        this.A12 = composerConfiguration2.A12;
        A0B(uBa.At5());
        GraphQLTextWithEntities graphQLTextWithEntitiesAt6 = uBa.At6();
        this.A05 = graphQLTextWithEntitiesAt6;
        C2N6.A07(graphQLTextWithEntitiesAt6, "initialText");
        A07(this, "initialText");
        this.A0x = composerConfiguration2.A0x;
        this.A0m = composerConfiguration2.A0m;
        this.A11 = composerConfiguration2.A11;
        this.A1O = composerConfiguration2.A1O;
        ImmutableList immutableList4 = composerConfiguration2.A1B;
        this.A1B = immutableList4;
        C2N6.A07(immutableList4, "interceptionConfigs");
        A05(this, composerConfiguration2);
        A0A(uBa.Avl());
        A06(this, composerConfiguration2);
        StoryDestinationConfiguration storyDestinationConfigurationBG1 = uBa.BG1();
        this.A01 = storyDestinationConfigurationBG1;
        C2N6.A07(storyDestinationConfigurationBG1, "storyDestinationConfig");
        A07(this, "storyDestinationConfig");
        this.A1U = composerConfiguration2.A1U;
        String str = composerConfiguration2.A1V;
        this.A1V = str;
        C2N6.A07(str, "threadId");
        this.A0k = composerConfiguration2.A0k;
        this.A0w = composerConfiguration2.A0w;
        this.A1W = composerConfiguration2.A1W;
        this.A0y = composerConfiguration2.A0y;
    }

    public static void A00(TVw tVw, ComposerConfiguration composerConfiguration) {
        tVw.A0c = composerConfiguration.A0c;
        tVw.A0d = composerConfiguration.A0d;
        tVw.A0e = composerConfiguration.A0e;
        tVw.A0f = composerConfiguration.A0f;
        tVw.A1M = composerConfiguration.A1M;
        tVw.A14 = composerConfiguration.A14;
        tVw.A0g = composerConfiguration.A0g;
        tVw.A1D = composerConfiguration.A1D;
        tVw.A10 = composerConfiguration.A10;
        tVw.A1N = composerConfiguration.A1N;
        tVw.A0h = composerConfiguration.A0h;
        tVw.A0D = composerConfiguration.A0D;
    }

    public static void A01(TVw tVw, ComposerConfiguration composerConfiguration) {
        tVw.A1Y = composerConfiguration.A1Y;
        tVw.A1E = composerConfiguration.A1E;
        tVw.A04 = composerConfiguration.A04;
        tVw.A1F = composerConfiguration.A1F;
        tVw.A06 = composerConfiguration.A06;
        tVw.A0B = composerConfiguration.A0B;
        tVw.A1G = composerConfiguration.A1G;
        tVw.A1Z = composerConfiguration.A1Z;
        tVw.A1a = composerConfiguration.A1a;
        tVw.A1b = composerConfiguration.A1b;
        tVw.A0C = composerConfiguration.A0C;
        tVw.A0G = composerConfiguration.A0G;
        tVw.A02 = composerConfiguration.A02;
    }

    public static void A02(TVw tVw, ComposerConfiguration composerConfiguration) {
        tVw.A0F = composerConfiguration.A0F;
        tVw.A0J = composerConfiguration.A0J;
        tVw.A13 = composerConfiguration.A13;
        tVw.A1L = composerConfiguration.A1L;
        tVw.A0K = composerConfiguration.A0K;
        tVw.A0L = composerConfiguration.A0L;
        tVw.A0P = composerConfiguration.A0P;
        tVw.A0Q = composerConfiguration.A0Q;
        tVw.A0R = composerConfiguration.A0R;
        tVw.A0S = composerConfiguration.A0S;
        tVw.A1l = composerConfiguration.A1l;
        tVw.A0V = composerConfiguration.A0V;
        tVw.A0W = composerConfiguration.A0W;
        tVw.A0X = composerConfiguration.A0X;
        tVw.A0s = composerConfiguration.A0s;
        tVw.A0Y = composerConfiguration.A0Y;
    }

    public static void A03(TVw tVw, ComposerConfiguration composerConfiguration) {
        tVw.A0o = composerConfiguration.A0o;
        tVw.A1I = composerConfiguration.A1I;
        tVw.A1J = composerConfiguration.A1J;
        tVw.A1K = composerConfiguration.A1K;
        tVw.A0p = composerConfiguration.A0p;
        tVw.A0q = composerConfiguration.A0q;
        tVw.A0N = composerConfiguration.A0N;
        tVw.A0O = composerConfiguration.A0O;
        tVw.A09 = composerConfiguration.A09;
        tVw.A0A = composerConfiguration.A0A;
        tVw.A15 = composerConfiguration.A15;
        tVw.A07 = composerConfiguration.A07;
        tVw.A08 = composerConfiguration.A08;
        tVw.A0E = composerConfiguration.A0E;
        tVw.A0H = composerConfiguration.A0H;
        tVw.A0I = composerConfiguration.A0I;
        tVw.A0M = composerConfiguration.A0M;
        tVw.A0b = composerConfiguration.A0b;
    }

    public static void A04(TVw tVw, ComposerConfiguration composerConfiguration) {
        tVw.A1H = composerConfiguration.A1H;
        tVw.A0n = composerConfiguration.A0n;
        tVw.A1c = composerConfiguration.A1c;
        tVw.A1d = composerConfiguration.A1d;
        tVw.A1e = composerConfiguration.A1e;
        tVw.A1f = composerConfiguration.A1f;
        tVw.A1g = composerConfiguration.A1g;
        tVw.A1h = composerConfiguration.A1h;
        tVw.A1i = composerConfiguration.A1i;
        tVw.A1j = composerConfiguration.A1j;
        tVw.A1k = composerConfiguration.A1k;
        tVw.A0z = composerConfiguration.A0z;
    }

    public static void A05(TVw tVw, ComposerConfiguration composerConfiguration) {
        tVw.A1m = composerConfiguration.A1m;
        tVw.A1n = composerConfiguration.A1n;
        tVw.A1o = composerConfiguration.A1o;
        tVw.A1p = composerConfiguration.A1p;
        tVw.A1q = composerConfiguration.A1q;
        tVw.A1r = composerConfiguration.A1r;
        tVw.A1s = composerConfiguration.A1s;
        tVw.A1t = composerConfiguration.A1t;
        tVw.A1u = composerConfiguration.A1u;
        tVw.A1v = composerConfiguration.A1v;
        tVw.A1w = composerConfiguration.A1w;
        tVw.A1x = composerConfiguration.A1x;
        tVw.A1y = composerConfiguration.A1y;
        tVw.A1z = composerConfiguration.A1z;
        tVw.A20 = composerConfiguration.A20;
    }

    public static void A06(TVw tVw, ComposerConfiguration composerConfiguration) {
        tVw.A1P = composerConfiguration.A1P;
        tVw.A1Q = composerConfiguration.A1Q;
        tVw.A0U = composerConfiguration.A0U;
        tVw.A1C = composerConfiguration.A1C;
        tVw.A0Z = composerConfiguration.A0Z;
        tVw.A0a = composerConfiguration.A0a;
        tVw.A1R = composerConfiguration.A1R;
        tVw.A03 = composerConfiguration.A03;
        tVw.A00 = composerConfiguration.A00;
        tVw.A1S = composerConfiguration.A1S;
        tVw.A0t = composerConfiguration.A0t;
        tVw.A0u = composerConfiguration.A0u;
        tVw.A1T = composerConfiguration.A1T;
        tVw.A0v = composerConfiguration.A0v;
        tVw.A21 = composerConfiguration.A21;
        tVw.A22 = composerConfiguration.A22;
        tVw.A23 = composerConfiguration.A23;
        tVw.A24 = composerConfiguration.A24;
        tVw.A25 = composerConfiguration.A25;
        tVw.A26 = composerConfiguration.A26;
        tVw.A27 = composerConfiguration.A27;
        tVw.A28 = composerConfiguration.A28;
        tVw.A29 = composerConfiguration.A29;
        tVw.A2A = composerConfiguration.A2A;
        tVw.A0r = composerConfiguration.A0r;
    }

    public static void A07(TVw tVw, String str) {
        if (tVw.A1X.contains(str)) {
            return;
        }
        HashSet hashSet = new HashSet(tVw.A1X);
        tVw.A1X = hashSet;
        hashSet.add(str);
    }

    public TVw A08(@Deprecated EnumC56814SWw enumC56814SWw) {
        this.A0l = enumC56814SWw;
        C2N6.A07(enumC56814SWw, "composerType");
        A07(this, "composerType");
        return this;
    }

    public void A09(GraphQLTextWithEntities graphQLTextWithEntities) {
        if (A2B == null) {
            synchronized (this) {
                if (A2B == null) {
                    A2B = new TAP();
                }
            }
        }
        TAP tap = A2B;
        if (graphQLTextWithEntities == null || graphQLTextWithEntities.A0T(3556653) == null) {
            graphQLTextWithEntities = tap.A00;
        }
        this.A05 = graphQLTextWithEntities;
        C2N6.A07(graphQLTextWithEntities, "initialText");
        A07(this, "initialText");
    }

    public void A0A(ComposerLaunchLoggingParams composerLaunchLoggingParams) {
        this.A0T = composerLaunchLoggingParams;
        C2N6.A07(composerLaunchLoggingParams, "launchLoggingParams");
        A07(this, "launchLoggingParams");
    }

    public void A0B(ComposerTargetData composerTargetData) {
        this.A0i = composerTargetData;
        C2N6.A07(composerTargetData, "initialTargetData");
        A07(this, "initialTargetData");
    }

    public void A0C(ImmutableList immutableList) {
        this.A19 = immutableList;
        C2N6.A07(immutableList, "initialMedia");
    }

    public TVw() {
        this.A1X = AnonymousClass001.A0x();
        this.A1b = true;
        this.A17 = ImmutableList.m410of();
        this.A18 = ImmutableList.m410of();
        this.A19 = ImmutableList.m410of();
        this.A1A = ImmutableList.m410of();
        this.A1B = ImmutableList.m410of();
        this.A1s = true;
        this.A1V = "";
    }
}
