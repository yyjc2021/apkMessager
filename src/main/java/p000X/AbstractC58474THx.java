package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.THx, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58474THx {
    public static int A00(String str) {
        if (str == null) {
            return 0;
        }
        int upperCase = Character.toUpperCase(str.charAt(0)) * '\u03c1';
        int length = str.length();
        int upperCase2 = (upperCase + (Character.toUpperCase(str.charAt(length - 1)) * 31) + length) & 511;
        switch (upperCase2) {
            case 0:
                if (str.equals("BloksRootComponent")) {
                    return 651067420;
                }
                return str.equals("StoryCardSeenState") ? -67860326 : 0;
            case 1:
                return str.equals("StoryPromotionsEdge") ? 164539009 : 0;
            case 2:
            case 11:
            case 12:
            case 29:
            case 32:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case 45:
            case 46:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            case 53:
            case 58:
            case 59:
            case 64:
            case 67:
            case 72:
            case 74:
            case 98:
            case 100:
            case 111:
            case 122:
            case 134:
            case 138:
            case 145:
            case 146:
            case 151:
            case 155:
            case 161:
            case 163:
            case 168:
            case 172:
            case 177:
            case 182:
            case 186:
            case 192:
            case 194:
            case 195:
            case 205:
            case 221:
            case 234:
            case 235:
            case 237:
            case 240:
            case 252:
            default:
                return A01(str, upperCase2);
            case 3:
                if (str.equals(C18M.A00(306))) {
                    return -533637650;
                }
                return str.equals("XFBAIGeneratedDetectedInfo") ? 1893375257 : 0;
            case 4:
                return str.equals("ThreadingFeedbackConfig") ? 1105579591 : 0;
            case 5:
                return str.equals("LeadGenPostSubmissionCheckConfig") ? 827089475 : 0;
            case 6:
                if (str.equals("StoriesTrayToBucketsEdge")) {
                    return -9123614;
                }
                if (str.equals("XFBGenAITransparencyLabelInfo")) {
                    return 1993299026;
                }
                return str.equals("XFBPromotionalAdSaveOfferInfo") ? 988266878 : 0;
            case 7:
                return str.equals("SuggestedCompositionsEdge") ? -1025309292 : 0;
            case 8:
                if (str.equals("BusinessPageReviewFeedUnit")) {
                    return -1477122043;
                }
                return str.equals("XFBCommunityNotesEntryPointInfo") ? 270058180 : 0;
            case 9:
                if (str.equals("BoostedComponentInsightsSet")) {
                    return -120491853;
                }
                if (str.equals("GoodwillCampaign")) {
                    return -464380433;
                }
                if (str.equals("StatelessLargeImagePLAsEdge")) {
                    return 1388660375;
                }
                return str.equals("XFBAIGeneratedSelfDisclosureInfo") ? -1844194482 : 0;
            case 10:
                if (str.equals("GroupMemberAction")) {
                    return -820853592;
                }
                return str.equals("ReactionUnit") ? 484145467 : 0;
            case 13:
                if (str.equals("StoriesFeedUnitInvalidationRule")) {
                    return -1320806828;
                }
                return str.equals("XFBRecommendationInterestClusterInfo") ? 463546237 : 0;
            case 14:
                if (str.equals("IntegrityContextTrigger")) {
                    return 1995123894;
                }
                return str.equals("StoriesBaseFeedUnitToBucketsEdge") ? -1550514497 : 0;
            case 15:
                return str.equals("LeadGenLegalContentCheckbox") ? -878166325 : 0;
            case 16:
                if (str.equals("BrandEquityPollPricePremiumProduct")) {
                    return 497702757;
                }
                return str.equals("GroupSnippetsConnection") ? 398225996 : 0;
            case 17:
                if (str.equals("OverlayAnimation")) {
                    return 787496674;
                }
                return str.equals("PollItemVideoClip") ? 1100996767 : 0;
            case 18:
                if (str.equals("PromotionUnitAtTop")) {
                    return 54511150;
                }
                if (str.equals("QPTemplateParameter")) {
                    return -443379859;
                }
                if (str.equals("RapidReportingPrompt")) {
                    return 1090048553;
                }
                return str.equals("ResearchPollFeedUnit") ? -1992827544 : 0;
            case 19:
                if (str.equals("ReactionUnitComponent")) {
                    return 1879697507;
                }
                return str.equals("ResponsivenessContext") ? 60910712 : 0;
            case 20:
                if (str.equals("GraphSearchResultDecoration")) {
                    return 2145211222;
                }
                if (str.equals("QuickPromotionCounter")) {
                    return 853577864;
                }
                return str.equals("RediscoveryAdsFeedUnit") ? 772975574 : 0;
            case 21:
                if (str.equals("GreetingCardSlidesConnection")) {
                    return -1266680934;
                }
                return str.equals("PAYEntProfileWithShop") ? 1747442187 : 0;
            case 22:
                if (str.equals("GoodwillFriendversaryCampaign")) {
                    return -382692908;
                }
                if (str.equals("GroupMemberProfilesConnection")) {
                    return 1294502747;
                }
                return str.equals("VideoChannel") ? 1096155403 : 0;
            case 23:
                return str.equals("OnFeedMessageCtaButton") ? 2067610892 : 0;
            case 24:
                if (str.equals("PostInsightsMetricsGroup")) {
                    return 1864669438;
                }
                return str.equals("VideoThumbnail") ? 961506242 : 0;
            case 25:
                if (str.equals("GroupNewMemberProfilesConnection")) {
                    return -1939154015;
                }
                if (str.equals("ShowcaseFeedUnitShowcaseItemsConnectionEdge")) {
                    return -608293267;
                }
                return str.equals("XFBDubbedTrackMap") ? 351798145 : 0;
            case 26:
                if (str.equals("GreetingCardSlidePhotosConnection")) {
                    return -979475551;
                }
                return str.equals("IntegrityContextImageContextTrigger") ? 853965893 : 0;
            case 27:
                if (str.equals("AdEgoGapHints")) {
                    return -1127571216;
                }
                if (str.equals("WithTagsConnection")) {
                    return 78437685;
                }
                return str.equals("WorkMajorEventIcon") ? 2122006329 : 0;
            case 28:
                if (str.equals("RapidReportingEntryPointPrompt")) {
                    return 936438780;
                }
                return str.equals("WarningScreenAction") ? 310183622 : 0;
            case 30:
                return str.equals("PlaceListInvitableFriendsGroup") ? 1704119722 : 0;
            case 31:
                return str.equals("GraphSearchQueryFilterValuesConnection") ? 834741072 : 0;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return str.equals(AbstractC36434HSp.A00(218)) ? -165974025 : 0;
            case 36:
                if (str.equals("EntGKCheck")) {
                    return 330632207;
                }
                return str.equals("InstreamTapAds") ? 342223236 : 0;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return str.equals("WelcomedNewMembersConnection") ? -1613607996 : 0;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return str.equals("InstagramUserV2") ? 264703363 : 0;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                if (str.equals("BloksBundle")) {
                    return 2070882041;
                }
                return str.equals("GroupCommentInfo") ? 884436645 : 0;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return str.equals("CrisisListing") ? -1192965181 : 0;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                if (str.equals("BackdatedTime")) {
                    return -1760022620;
                }
                return str.equals("GroupCommerceProductItemPotentialBuyersConnection") ? 422913742 : 0;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                if (str.equals("GroupNavigationInfo")) {
                    return -1822061582;
                }
                return str.equals("TaggableActivity") ? 1852726808 : 0;
            case 44:
                return str.equals("TailFetchStrategy") ? -1523966206 : 0;
            case 47:
                return str.equals("LiveVideoLiveWithEligibility") ? 1577384830 : 0;
            case 49:
                if (str.equals("GamesInstantPlayStyleInfo")) {
                    return 678248343;
                }
                if (str.equals("GroupMallAdsEducationInfo")) {
                    return -1039603140;
                }
                if (str.equals("HuddleData")) {
                    return 1054682295;
                }
                return str.equals("WAISTInfo") ? 471252091 : 0;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                if (str.equals("CollectionDesignConfig")) {
                    return 316518410;
                }
                if (str.equals("EventDiscoveryActionLink")) {
                    return -1678497408;
                }
                return str.equals("TopicCustomizationStory") ? 1850961236 : 0;
            case 51:
                if (str.equals("AndroidConversationGuideUFIParameters")) {
                    return 2029588231;
                }
                if (str.equals("EntityCardContextItemLink")) {
                    return 1029419877;
                }
                if (str.equals("FriendLocationFeedUnitItem")) {
                    return -761776504;
                }
                return str.equals("FriendRequestsFeedUnitItem") ? 2113224124 : 0;
            case 52:
                if (str.equals("BoostedComponentMessage")) {
                    return -504588144;
                }
                if (str.equals("EventAdminGoLiveActionLink")) {
                    return -691795052;
                }
                if (str.equals("InstreamAdsNativeTemplateViews")) {
                    return 2057041437;
                }
                return str.equals("WorkUserInfo") ? 1481419358 : 0;
            case 54:
                return str.equals("Rectangle") ? -829255280 : 0;
            case 55:
                if (str.equals("AudioAsset")) {
                    return 468792574;
                }
                return str.equals("HasSwipableMedia") ? -316893303 : 0;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return str.equals("ObjectionableContentInfo") ? 1366158715 : 0;
            case 57:
                if (str.equals("AdPDCurveSet")) {
                    return -34638537;
                }
                if (str.equals("MessengerCallInviteLink")) {
                    return -947441193;
                }
                return str.equals("VideoCaptionItem") ? -509695867 : 0;
            case 60:
                if (str.equals("ComposerConfirmationDialogConfig")) {
                    return -485102655;
                }
                if (str.equals("Group")) {
                    return 59994420;
                }
                if (str.equals("SoundbiteHashtag")) {
                    return -697884890;
                }
                return str.equals("WoodhengeCreatorInfo") ? -1029681246 : 0;
            case 61:
                return str.equals("WorkForeignEntityInfo") ? -574342171 : 0;
            case 62:
                if (str.equals("EventsNotifCampaignLandingActionLink")) {
                    return 963666273;
                }
                return str.equals("EventsPermalinkPostStoriesActionLink") ? 8548185 : 0;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                if (str.equals("Ad")) {
                    return -1089971936;
                }
                if (str.equals("AdPositionDiscount")) {
                    return -383319730;
                }
                if (str.equals("IVideoList")) {
                    return 1529717015;
                }
                return str.equals("ProductMatchData") ? -2131171469 : 0;
            case 65:
                if (str.equals("EligibilityContextForBackgroundPlayback")) {
                    return 1520334619;
                }
                return str.equals("RelevantReactorsEdge") ? -655944324 : 0;
            case 66:
                if (str.equals("PhotosphereMetadata")) {
                    return 222019595;
                }
                return str.equals("ReactorsOfContentEdge") ? -1877557294 : 0;
            case 68:
                if (str.equals("ArticleChainingFeedUnit")) {
                    return -282073885;
                }
                if (str.equals("ExternalUrl")) {
                    return -1535420939;
                }
                return str.equals("Neon") ? 2053021757 : 0;
            case 69:
                return str.equals("StoryCardStoryInfoLogging") ? 1542176623 : 0;
            case 70:
                return str.equals("GroupMembership") ? -1763916367 : 0;
            case 71:
                return str.equals("EventsPermalinkWithOnlineExperienceActionLink") ? -902880571 : 0;
            case 73:
                if (str.equals("FriendsConnection")) {
                    return -1753472911;
                }
                if (str.equals("PhoneNumber")) {
                    return 1736175551;
                }
                if (str.equals("PollSticker")) {
                    return -888441607;
                }
                return str.equals("WorkMajorEventAttachmentStyleInfo") ? -929069718 : 0;
            case 75:
                if (str.equals("InspirationsCustomFont")) {
                    return 516467355;
                }
                return str.equals("XFBInlineControlData") ? -1698577941 : 0;
            case 76:
                return str.equals("Notification") ? -1764751141 : 0;
            case 77:
                if (str.equals("FeedbackMessageAction")) {
                    return 604211332;
                }
                if (str.equals("PAYClaimedOffer")) {
                    return 925268484;
                }
                return str.equals("ReminderRelativeDayAndStaticTime") ? -1672172819 : 0;
            case 78:
                return str.equals("XFBSponsoredBumpersData") ? -613304270 : 0;
            case 79:
                if (str.equals("OnlineEventSetup")) {
                    return 852718513;
                }
                if (str.equals("ReminderAdReminderSetableTimeRange")) {
                    return 1445187695;
                }
                return str.equals("ResearchPollMultipleChoiceResponse") ? 1894900202 : 0;
            case 80:
                if (str.equals("FrameTextAssetConnection")) {
                    return 1657254542;
                }
                if (str.equals("FriendsWhoLikeConnection")) {
                    return -815306333;
                }
                return str.equals("XFBChevronMenuControlData") ? 765115426 : 0;
            case 81:
                if (str.equals("Charity")) {
                    return -569523757;
                }
                if (str.equals("FrameImageAssetConnection")) {
                    return -247538251;
                }
                return str.equals("XFBMusicAttachmentMetadata") ? 469526138 : 0;
            case 82:
                if (str.equals("GraphSearchQueryFilterGroup")) {
                    return 2141483742;
                }
                if (str.equals("NewsFeedConnection")) {
                    return -1629372295;
                }
                return str.equals("XFBLongPressMenuControlData") ? 1345457267 : 0;
            case 83:
                if (str.equals("FollowUpFeedUnitsConnection")) {
                    return -1967147955;
                }
                if (str.equals("PrivacyAudienceMember")) {
                    return -779669276;
                }
                if (str.equals("QuickPromotionFeedUnit")) {
                    return 1706645137;
                }
                if (str.equals("UserSignal")) {
                    return -1156523689;
                }
                return str.equals("XFBGroupFlair") ? 1358768342 : 0;
            case 84:
                return str.equals("VideoCaption") ? -2090526190 : 0;
            case 85:
                if (str.equals("NewsFeedUserEducation")) {
                    return 166574835;
                }
                if (str.equals("XCXPContentDestinationMetadata")) {
                    return -1389043135;
                }
                return str.equals("XCXPDownstreamUseXPostMetadata") ? -1241260876 : 0;
            case 86:
                return str.equals("NegativeFeedbackAction") ? -1409337219 : 0;
            case 87:
                if (str.equals("FeedbackFriendActionsConnection")) {
                    return -1407940443;
                }
                if (str.equals("FriendsWhoRecommendedConnection")) {
                    return -1898946680;
                }
                if (str.equals("VideoAnnotation")) {
                    return 1590128903;
                }
                return str.equals("XFBStoryBumperNativeRendererData") ? 808345251 : 0;
            case 88:
                if (str.equals("NativeTemplateRootAction")) {
                    return 1206575380;
                }
                return str.equals("VideoHomeSection") ? -1613781022 : 0;
            case 89:
                if (str.equals("CustomizedStory")) {
                    return -1416637176;
                }
                return str.equals("FeedbackUnifiedReactorsConnection") ? -1806029636 : 0;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                if (str.equals("CurrencyQuantity")) {
                    return -1259693044;
                }
                return str.equals("ResearchPollQuestionActiveResponseOptionsEdge") ? -1696339931 : 0;
            case 91:
                if (str.equals("ClientCachePolicy")) {
                    return -444128572;
                }
                return str.equals("PreferenceSignalInlineTrigger") ? -976795097 : 0;
            case 92:
                return str.equals("XFBPreferenceSignalsControlButtonData") ? -1640964695 : 0;
            case 93:
                if (str.equals("P2BMessagingInBlueConfigWrapper")) {
                    return 67591834;
                }
                return str.equals("XFBStoryBumperNativeRendererButtonData") ? 589518240 : 0;
            case 94:
                return str.equals("ViewerVisitsConnection") ? 1602435321 : 0;
            case 95:
                return str.equals("Story") ? -541423194 : 0;
            case 96:
                if (str.equals("FanHubReelsUnitFeedObjectReelsConnection")) {
                    return -136083;
                }
                return str.equals("VideoWatchTimePrediction") ? -2056063518 : 0;
            case 97:
                if (str.equals("NegativeFeedbackActionsConnection")) {
                    return -104850569;
                }
                if (str.equals("QuickPromotionNativeTemplateFeedUnit")) {
                    return 1732082568;
                }
                if (str.equals("VideoFriendPresenceAction")) {
                    return -708902885;
                }
                return str.equals("VideoThumbnailsConnection") ? 30724132 : 0;
            case 99:
                if (str.equals("AdImage")) {
                    return -1451961341;
                }
                return str.equals("FocusedPhoto") ? -747150394 : 0;
            case 101:
                return str.equals("VoiceSwitcherActorsConnection") ? -610489898 : 0;
            case 102:
                if (str.equals("AdCreative")) {
                    return -2018334241;
                }
                if (str.equals("NarrativeThreadThreadStoriesConnection")) {
                    return 1921006636;
                }
                return str.equals("StoryOverlay") ? -2092537090 : 0;
            case 103:
                if (str.equals("FBStoryColorInfo")) {
                    return -1315010290;
                }
                return str.equals("VideoToFriendPresenceConnection") ? -1303528 : 0;
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                return str.equals("FBStoryPortalInfo") ? 1925564361 : 0;
            case 105:
                if (str.equals("AdChannelEdge")) {
                    return 1971442180;
                }
                return str.equals("Image") ? -1101815724 : 0;
            case 106:
                if (str.equals("FBStoryCTAColorInfo")) {
                    return -1076423635;
                }
                if (str.equals("FanFundingStarsInfo")) {
                    return -1611796650;
                }
                if (str.equals("StructuredSurvey")) {
                    return -125949750;
                }
                return str.equals("VideoSocialContextActorsConnection") ? -1076275445 : 0;
            case 107:
                if (str.equals("FeedbackReactionInfo")) {
                    return 1717475186;
                }
                return str.equals("VideoFriendPresenceFeedbackReaction") ? -1615293506 : 0;
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                return str.equals("Video") ? 887280024 : 0;
            case 109:
                if (str.equals("EntityCardContextItem")) {
                    return 1223482374;
                }
                if (str.equals("FBStoryAdsShowreelInfo")) {
                    return -996994743;
                }
                if (str.equals("FullIndexEducationInfo")) {
                    return 439964565;
                }
                return str.equals("JobOpening") ? 329501638 : 0;
            case 110:
                return str.equals("FundingSubscriptionInfo") ? -821643023 : 0;
            case 112:
                return str.equals("ImageAtRange") ? -26176325 : 0;
            case 113:
                if (str.equals("IdentityBadge")) {
                    return -1552901595;
                }
                if (str.equals("MessengerCallRoom")) {
                    return -1214038909;
                }
                return str.equals("Rating") ? -576077713 : 0;
            case 114:
                if (str.equals("AssociatedAdgroupsEdge")) {
                    return -266244264;
                }
                if (str.equals("FBHuddleAttachmentStyleInfo")) {
                    return -1124813193;
                }
                if (str.equals("InstantArticle")) {
                    return -1151910554;
                }
                return str.equals("LeadGenActionLink") ? -380339784 : 0;
            case 115:
                if (str.equals("LikePageActionLink")) {
                    return -186937948;
                }
                return str.equals("LinkOpenActionLink") ? 578088555 : 0;
            case 116:
                if (str.equals("NewsFeedOodaDebugInfo")) {
                    return -1268992878;
                }
                return str.equals("VideoClipInfo") ? -1122124701 : 0;
            case 117:
                if (str.equals("AggregatedEntitiesAtRange")) {
                    return -1610614711;
                }
                return str.equals("IceBreakerMessage") ? 1894372869 : 0;
            case 118:
                if (str.equals("InlineStyleAtRange")) {
                    return -1165848237;
                }
                if (str.equals("NeonAttachmentStyleInfo")) {
                    return -54167734;
                }
                return str.equals("XFBBloksBannerAds") ? -708819145 : 0;
            case 119:
                return str.equals("NTComposerAttachmentInfo") ? 1758572535 : 0;
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                if (str.equals("InspirationsResponse")) {
                    return 697665424;
                }
                return str.equals("LivePageAdminActionLink") ? 1812823612 : 0;
            case 121:
                return str.equals("XFBPreferenceSignals") ? -1867945479 : 0;
            case 123:
                if (str.equals("InspirationsPromptsEdge")) {
                    return -823803793;
                }
                return str.equals("PrivacyRowInputTargetingFields") ? -137939828 : 0;
            case 124:
                return str.equals("ProductMatchAdminToggleSettings") ? 1831335448 : 0;
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                return str.equals("VideoSocialContextInfo") ? -101595825 : 0;
            case 126:
                return str.equals("InspirationsCategoriesEdge") ? 1738082906 : 0;
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                if (str.equals("ArticleContextActionLinkVisualState")) {
                    return 334278582;
                }
                if (str.equals("GemstoneCommunityLockData")) {
                    return 1510458471;
                }
                if (str.equals("GroupsPendingPostMetadata")) {
                    return 2018676732;
                }
                if (str.equals("IntegrityContextVisualState")) {
                    return -1282051051;
                }
                return str.equals("PredictedFeedTopic") ? 1131104437 : 0;
            case 128:
                if (str.equals("ReactionDisplayConfig")) {
                    return -1204330715;
                }
                if (str.equals("VideoHomePivotTriggerInfo")) {
                    return -958840806;
                }
                return str.equals("XFBSponsoredEventTypeValues") ? 332567860 : 0;
            case 129:
                if (str.equals("GemstoneUser")) {
                    return -1415897080;
                }
                if (str.equals("GiphySticker")) {
                    return -1216642518;
                }
                if (str.equals("HotspotEffect")) {
                    return 876287505;
                }
                return str.equals("InspirationsQueryResponseEdge") ? 2131299223 : 0;
            case 130:
                if (str.equals("Offer")) {
                    return 1806845032;
                }
                if (str.equals("QuickPromotionCreative")) {
                    return -1236096559;
                }
                return str.equals("QuickPromotionTemplate") ? -1525384403 : 0;
            case 131:
                if (str.equals("LocalCommunityDemotePostActionLink")) {
                    return 65099396;
                }
                return str.equals("RenderableGroupMemberTag") ? -1221470517 : 0;
            case 132:
                if (str.equals("GroupThemeColor")) {
                    return -695041887;
                }
                return str.equals("GroupsYouShouldJoinContextData") ? -506342132 : 0;
            case 133:
                if (str.equals("HoldoutAdFeedUnit")) {
                    return 409955583;
                }
                if (str.equals("PlaceList")) {
                    return -68384857;
                }
                return str.equals("VideoFriendPresenceCommentInfo") ? -1154096039 : 0;
            case 135:
                return str.equals("QuickPromotionsToExposeEdge") ? -681845083 : 0;
            case 136:
                return str.equals("LocalCommunityReportPostToModActionLink") ? 1133748994 : 0;
            case 137:
                if (str.equals("PymgfFeedUnit")) {
                    return 1921136071;
                }
                return str.equals("WorkMajorEventMedia") ? 916565684 : 0;
            case 139:
                if (str.equals("EventHostsConnection")) {
                    return 1841460787;
                }
                if (str.equals("GraphSearchQueryFilter")) {
                    return 713414504;
                }
                return str.equals("PrivacyRowInput") ? -757940661 : 0;
            case 140:
                if (str.equals("EditHistoryConnection")) {
                    return -218251728;
                }
                if (str.equals("MessageButton")) {
                    return 488373989;
                }
                if (str.equals("PendingPlaceSlot")) {
                    return -1195629873;
                }
                return str.equals("ProductionPrompt") ? -1714693900 : 0;
            case 141:
                return str.equals("GroupFeedSortingSwitcher") ? -1198592389 : 0;
            case 142:
                return str.equals("MegaphoneAction") ? -70835169 : 0;
            case 143:
                return str.equals("PrivateReplyContext") ? -165949966 : 0;
            case 144:
                return str.equals("EntityCardContextItemIcon") ? 524402304 : 0;
            case 147:
                if (str.equals("EventToChildEventsConnection")) {
                    return -10147892;
                }
                return str.equals("PagesYouMayLikeFeedUnit") ? -1328880735 : 0;
            case 148:
                if (str.equals("EventConnectedUsersConnection")) {
                    return -1516556106;
                }
                if (str.equals("GroupsGYSJStoryContextContainer")) {
                    return -115590905;
                }
                return str.equals(ECE.A00(347)) ? -322765143 : 0;
            case 149:
                if (str.equals("EventToSiblingEventsConnection")) {
                    return -1483096376;
                }
                if (str.equals("MediaEffectInstruction")) {
                    return 33244662;
                }
                return str.equals("PagesYouMayFollowFeedUnit") ? 768029075 : 0;
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                if (str.equals("MediaSetMediaConnection")) {
                    return 954409887;
                }
                if (str.equals("MutualFriendsConnection")) {
                    return 1986721140;
                }
                if (str.equals("PYMLWithLargeImageFeedUnit")) {
                    return 1782136482;
                }
                return str.equals("ProductTagSuggestedProduct") ? -576413219 : 0;
            case 152:
                return str.equals("PagesYouMayAdvertiseFeedUnit") ? 1051489752 : 0;
            case 153:
                return str.equals("EligiblePagesToJoinGroupConnection") ? -135014883 : 0;
            case 154:
                if (str.equals("MultilingualPostTranslation")) {
                    return 1314353429;
                }
                return str.equals("XFBCollaborativePrompt") ? 1065879590 : 0;
            case 156:
                return str.equals("PaginatedPagesYouMayLikeFeedUnit") ? -152378092 : 0;
            case 157:
                return str.equals("PaginatedPeopleYouMayKnowFeedUnit") ? -349827108 : 0;
            case 158:
                return str.equals("UnseenStoriesConnection") ? 1223593523 : 0;
            case 159:
                return str.equals("XFBFBImplicitMetaAIFeedUnit") ? 911881029 : 0;
            case 160:
                if (str.equals("MessengerKidsSharingConfiguration")) {
                    return 2141968187;
                }
                return str.equals("PublicConversationsExperimentContext") ? 1662322892 : 0;
            case 162:
                return str.equals("XFBTombstoneUpsellConfigObject") ? 1870161736 : 0;
            case 164:
                if (str.equals("PrivacyScopeExtraPayload")) {
                    return -707340485;
                }
                return str.equals("XFBActiveNowStatusTrayFeedObject") ? 1631614649 : 0;
            case 165:
                if (str.equals("EventThemePhoto")) {
                    return -1112834273;
                }
                if (str.equals("GroupPostInsights")) {
                    return 830230794;
                }
                return str.equals("PaginatedGroupsPeopleYouMayInviteFeedUnit") ? 1269874625 : 0;
            case 166:
                return str.equals("MediaEffectCustomFontResourceConnection") ? 1823386666 : 0;
            case 167:
                return str.equals("AudioEncoding") ? 1830452165 : 0;
            case 169:
                if (str.equals("Asset3DEncoding")) {
                    return 71081503;
                }
                return str.equals("LivingRoom") ? -252728436 : 0;
            case 170:
                if (str.equals("AndroidAppConfig")) {
                    return 75052922;
                }
                if (str.equals("ChatroomActionLink")) {
                    return 64731078;
                }
                return str.equals("PYMLGeographicSubscriptionCard") ? -275448671 : 0;
            case 171:
                return str.equals("ResearchPollSurvey") ? -790753125 : 0;
            case 173:
                if (str.equals("OfferItemInsights")) {
                    return -1833507305;
                }
                return str.equals("RankedProfileOverlay") ? 802348477 : 0;
            case 174:
                if (str.equals("AmountSelectorConfig")) {
                    return -433406177;
                }
                if (str.equals("MarketplacePhoto")) {
                    return 366865400;
                }
                return str.equals("XFBProfileTimelineFeaturedHighlightsObject") ? 196143866 : 0;
            case 175:
                if (str.equals("GroupNativeTemplatesActions")) {
                    return -1489492388;
                }
                if (str.equals("Page")) {
                    return 423427227;
                }
                return str.equals("WatchTopics") ? -840078747 : 0;
            case 176:
                if (str.equals("Phone")) {
                    return -1128115019;
                }
                return str.equals("Place") ? 2073882631 : 0;
            case 178:
                if (str.equals("GroupNativeTemplatesScreenURIs")) {
                    return -2033163337;
                }
                return str.equals(AbstractC165597oP.A00(136)) ? -857105319 : 0;
            case 179:
                if (str.equals("CommerceCrossPostActionLink")) {
                    return 2025033014;
                }
                if (str.equals("ComposerLinkShareActionLink")) {
                    return -785077472;
                }
                if (str.equals("StickerPack")) {
                    return -170600647;
                }
                return str.equals("UnifiedStoryBucketToUnifiedStoriesConnection") ? 1543825282 : 0;
            case 180:
                if (str.equals("FeedBackendData")) {
                    return 115014596;
                }
                if (str.equals("FeedProductData")) {
                    return -2022935311;
                }
                if (str.equals("LivingRoomContentItem")) {
                    return -1113733231;
                }
                return str.equals("PhotoTile") ? -766656949 : 0;
            case 181:
                if (str.equals("InstreamExtraConfig")) {
                    return -1034094619;
                }
                return str.equals("StoryFeedback") ? 586307261 : 0;
            case 183:
                if (str.equals("PrivacyScope")) {
                    return -1006491080;
                }
                if (str.equals("ProductImage")) {
                    return 1331752677;
                }
                return str.equals("StoryActionLink") ? 196141461 : 0;
            case 184:
                return str.equals("PhotoTagsEdge") ? -1035969863 : 0;
            case 185:
                return str.equals("SuggestedFeedback") ? -1886568056 : 0;
            case 187:
                if (str.equals("GroupPostInsightsMetric")) {
                    return 1502088776;
                }
                return str.equals("InstantExperiencesSetting") ? -423973313 : 0;
            case 188:
                return str.equals("SearchUnitActionLink") ? 913539227 : 0;
            case 189:
                if (str.equals("PayToAccessPackage")) {
                    return 1164947880;
                }
                return str.equals("UserSignalTagRenderInfo") ? 1094705788 : 0;
            case 190:
                return str.equals("Fundraiser") ? 153242639 : 0;
            case 191:
                if (str.equals("GroupSnippet")) {
                    return -624790591;
                }
                return str.equals("XFBSMSLState") ? -677119113 : 0;
            case 193:
                return str.equals("PhotoEncodingImmersive") ? 1216200218 : 0;
            case 196:
                if (str.equals("GYSJSocialContext")) {
                    return 1132285236;
                }
                if (str.equals("NarrativeThreadMetadata")) {
                    return 2108753897;
                }
                if (str.equals("PrivacyOptionsContentEdge")) {
                    return 1498019351;
                }
                return str.equals("ShowcaseNavigationActionLink") ? -1764932939 : 0;
            case 197:
                if (str.equals("GraphSearchSnippet")) {
                    return 1436655048;
                }
                return str.equals("PrivacyOptionsComposerEdge") ? 156621542 : 0;
            case 198:
                if (str.equals("Location")) {
                    return -832834223;
                }
                return str.equals("PercepticonsPhotoBoothScene") ? 510972711 : 0;
            case 199:
                if (str.equals("DelightsAnimation")) {
                    return 2111995455;
                }
                if (str.equals("DesiredUIPosition")) {
                    return -1178617923;
                }
                if (str.equals("GroupsSuggestionUnit")) {
                    return -2053936379;
                }
                return str.equals("PaginatedPagesYouMayLikeEdge") ? 1103581503 : 0;
            case 200:
                if (str.equals("GroupsProfileLinkUnit")) {
                    return -984578388;
                }
                if (str.equals("GroupsTabBadgeContent")) {
                    return -1918072183;
                }
                return str.equals("NTJSProvider") ? -940290954 : 0;
            case 201:
                return str.equals("DebugFeedConnection") ? -1956087821 : 0;
            case 202:
                if (str.equals("CuratedVideoChannel")) {
                    return 1901651324;
                }
                if (str.equals("GroupAttributionContext")) {
                    return -340998193;
                }
                if (str.equals("GroupsSectionHeaderUnit")) {
                    return -387365185;
                }
                if (str.equals("GroupsTabCategoriesUnit")) {
                    return 383255773;
                }
                if (str.equals("GroupsTabHoistStoryUnit")) {
                    return -984916452;
                }
                if (str.equals("PYMLWithLargeImageFeedUnitsEdge")) {
                    return 2076649733;
                }
                return str.equals("Viewer") ? -82459329 : 0;
            case 203:
                if (str.equals("FriendsLocationsCluster")) {
                    return -749505976;
                }
                if (str.equals("GroupsMultiGYSJStoryUnit")) {
                    return 551320549;
                }
                if (str.equals("GroupsUserInvitationUnit")) {
                    return -1298696133;
                }
                return str.equals("NeoApprovedUser") ? 1915373690 : 0;
            case 204:
                return str.equals("GoodwillThrowbackFeedUnit") ? 1793350943 : 0;
            case 206:
                return str.equals("GroupsYouShouldJoinFeedUnit") ? 909880288 : 0;
            case 207:
                return str.equals("GreetingCard") ? -1488153314 : 0;
            case 208:
                if (str.equals("GraphSearchQueryFilterTypeSet")) {
                    return 1731315673;
                }
                if (str.equals("GreetingCardPromotionFeedUnit")) {
                    return 1942792564;
                }
                if (str.equals("LeadGenFieldOption")) {
                    return 2039720305;
                }
                if (str.equals("WatchInterest")) {
                    return 1798702935;
                }
                return str.equals("WorkChecklist") ? -830071473 : 0;
            case 209:
                if (str.equals("LeadGenAllEndScreen")) {
                    return -273380876;
                }
                return str.equals("Translation") ? 1842382964 : 0;
            case 210:
                return str.equals("DisplayTimeBlockAppealButton") ? 1622331472 : 0;
            case 211:
                return str.equals("VideoGuidedTour") ? -1065104500 : 0;
            case 212:
                return str.equals("GroupsContentModerationMemberStat") ? -1118489746 : 0;
            case 213:
                if (str.equals("PaginatedPeopleYouMayKnowFeedUnitUsersEdge")) {
                    return -1904141351;
                }
                return str.equals("TimelineSection") ? -1977421935 : 0;
            case 214:
                return str.equals("GroupEnforcementViolationStatsComet") ? -2105737026 : 0;
            case 215:
                if (str.equals("LikersOfContentConnection")) {
                    return 329257907;
                }
                return str.equals("OnFeedMessageImageAttachment") ? -891497324 : 0;
            case 216:
                if (str.equals("AttributionEntry")) {
                    return 53664896;
                }
                if (str.equals("DiscoverUnitFeedObjectFooterButton")) {
                    return -2004506498;
                }
                if (str.equals("LeadGenDisqualifyEndScreen")) {
                    return -564245669;
                }
                return str.equals("TimelineAppSection") ? -758797663 : 0;
            case 217:
                if (str.equals("TextDelightCampaign")) {
                    return 1671156443;
                }
                if (str.equals("TrueTopicFeedOption")) {
                    return 704450614;
                }
                if (str.equals("XCXPContentDestinationMetadataResponse")) {
                    return 724608069;
                }
                return str.equals("XCXPDownstreamUseXPostMetadataResponse") ? 1915339160 : 0;
            case 218:
                if (str.equals("AttachmentProperty")) {
                    return 419573620;
                }
                if (str.equals("DirectInboxBroadcastBucketConnection")) {
                    return -729579838;
                }
                return str.equals("TaggableActivityIcon") ? 2033336771 : 0;
            case 219:
                return str.equals("TimelineAppCollection") ? 50471657 : 0;
            case 220:
                if (str.equals("ImageOverlay")) {
                    return 1647723330;
                }
                if (str.equals("ObjectWithAsset3D")) {
                    return 1514536544;
                }
                if (str.equals("OnFeedMessageExtensibleAttachment")) {
                    return -1694923488;
                }
                return str.equals("TopReactionsConnection") ? 1104822693 : 0;
            case 222:
                if (str.equals("Chatroom")) {
                    return 1857242185;
                }
                if (str.equals("InlineActivity")) {
                    return 826394684;
                }
                if (str.equals("LeadGenPostSubmissionCheckScreen")) {
                    return -865065118;
                }
                return str.equals("SphericalPhotoThumbnail") ? 792139988 : 0;
            case 223:
                return str.equals("VideoHomeFeedUnitEdgeHeader") ? 536894221 : 0;
            case 224:
                if (str.equals("ObjectionableContentWarningScreenText")) {
                    return 89956704;
                }
                if (str.equals("TimelineSectionsConnection")) {
                    return 1539745773;
                }
                return str.equals("TopLevelCommentsConnection") ? -1193035112 : 0;
            case 225:
                if (str.equals("DocumentLogo")) {
                    return 40487094;
                }
                return str.equals("TimelineFeedUnitsConnection") ? 692929938 : 0;
            case 226:
                if (str.equals("DirectMessageThreadBucketToThreadsConnection")) {
                    return 625736892;
                }
                if (str.equals("GroupPostSetTagsResponsePayload")) {
                    return 1347276993;
                }
                if (str.equals("LivingRoomToQueuedContentsConnection")) {
                    return 1539710298;
                }
                return str.equals("VideoFriendPresenceGroupMember") ? -593260181 : 0;
            case 227:
                return str.equals("LeadGenPhoneNumberValidationExemption") ? -1376756022 : 0;
            case 228:
                if (str.equals("LeadGenNativeFormAllRoutingDestination")) {
                    return -1009859364;
                }
                if (str.equals("LeadGenPostSubmissionCheckConfigScreen")) {
                    return -439078972;
                }
                if (str.equals("TimelineSectionUnitsConnection")) {
                    return -274084550;
                }
                return str.equals("TrueTopicFeedOptionsConnection") ? -966571581 : 0;
            case 229:
                if (str.equals("IAWExtensionInfoEntry")) {
                    return -1321534887;
                }
                return str.equals("IInspirationsCategory") ? -818160449 : 0;
            case 230:
                return str.equals("Game") ? 1675042897 : 0;
            case 231:
                return str.equals("LivingRoomRecapToWatchedContentConnection") ? 1073434954 : 0;
            case 232:
                if (str.equals(AbstractC36434HSp.A00(74))) {
                    return 1792779701;
                }
                return str.equals("TaggableActivityAllIconsConnection") ? -1430831630 : 0;
            case 233:
                return str.equals("Vect2") ? -827838883 : 0;
            case 236:
                return str.equals("AggregatedRexSocialContextTextEntity") ? -1384512463 : 0;
            case 238:
                if (str.equals("GeoRectangle")) {
                    return -1088509825;
                }
                return str.equals("GroupPurpose") ? -1046842963 : 0;
            case 239:
                return str.equals("DisplayTimeBlockAppealInfo") ? -1341787646 : 0;
            case 241:
                if (str.equals("BoostedComponentActionLink")) {
                    return -349775677;
                }
                if (str.equals("DynamicCarouselCardStyleInfo")) {
                    return -730256053;
                }
                if (str.equals("LiveVirtualEventInfo")) {
                    return -2046399982;
                }
                if (str.equals("Media")) {
                    return 995505444;
                }
                return str.equals("PhotoTag") ? -1962837888 : 0;
            case 242:
                if (str.equals("LeadGenCallBackAdInfo")) {
                    return -763314349;
                }
                return str.equals("ShowcaseItem") ? -1599119376 : 0;
            case 243:
                if (str.equals("GiphyStickerImage")) {
                    return 1355694094;
                }
                if (str.equals("GreetingCardSlide")) {
                    return 531065145;
                }
                if (str.equals("LiveVideoRehearsalInfo")) {
                    return -324105364;
                }
                return str.equals("ProductTag") ? 169851952 : 0;
            case 244:
                return str.equals("CarouselInfiniteScrollDataItem") ? 611142147 : 0;
            case 245:
                return str.equals("VideoProtocolProps") ? 91846172 : 0;
            case 246:
                if (str.equals("GreetingCardTemplate")) {
                    return -313964848;
                }
                if (str.equals("GroupRecommendedPage")) {
                    return 1602725001;
                }
                return str.equals("PhotoEncoding") ? 1649974076 : 0;
            case 247:
                if (str.equals("GraphSearchQueryTitle")) {
                    return 1684000686;
                }
                if (str.equals("LookingForPlayersStyleInfo")) {
                    return -923860431;
                }
                if (str.equals("OnFeedMessage")) {
                    return 666209519;
                }
                return str.equals("ProductCatalog") ? -1804372271 : 0;
            case 248:
                return str.equals("Error") ? -1876226731 : 0;
            case 249:
                if (str.equals("CreativePagesYouMayLikeFeedUnitItem")) {
                    return 1173851888;
                }
                if (str.equals("LeadGenNativeFormRoutingInfo")) {
                    return -758502372;
                }
                return str.equals("OfferCouponCode") ? -1380536451 : 0;
            case 250:
                return str.equals("GroupBlockedProfilesEdge") ? -303157943 : 0;
            case 251:
                if (str.equals("GreetingCardTemplateTheme")) {
                    return -1224020008;
                }
                if (str.equals("PlanarCameraConfig")) {
                    return -1565356875;
                }
                return str.equals("ReminderAdActionLink") ? 1548104452 : 0;
            case 253:
                return str.equals("GraphSearchQueryFilterValue") ? 1479432181 : 0;
            case 254:
                if (str.equals("MusicVideoMetadata")) {
                    return 2026062967;
                }
                if (str.equals("PersonalizedUFIConfig")) {
                    return -1484255579;
                }
                return str.equals("TagExpansionEducationInfo") ? -778283036 : 0;
            case 255:
                if (str.equals("FunFactPrompt")) {
                    return -727357811;
                }
                if (str.equals("LeadGenDependentQuestionStaticInfo")) {
                    return -1414323348;
                }
                return str.equals("PageRecommendationsTag") ? 302031534 : 0;
            case 256:
                if (str.equals("FrameTextAsset")) {
                    return -59215711;
                }
                return str.equals("LeadGenDependentQuestionDynamicInfo") ? 2102261621 : 0;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0004 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A01(String str, int i) {
        switch (i) {
            case 257:
                if (str.equals("FeedbackContext")) {
                    return 1250120425;
                }
                return str.equals("FrameImageAsset") ? 1721555588 : 0;
            case 258:
                if (str.equals(C18M.A00(132))) {
                    return 625959973;
                }
                if (str.equals("FeedTopicContent")) {
                    return -956272513;
                }
                if (str.equals("GraphSearchQueryFilterValuesEdge")) {
                    return 579444152;
                }
                if (str.equals("NamePart")) {
                    return -203125838;
                }
                if (str.equals("ThirdPartyMediaAttachmentInfo")) {
                    return 2124865009;
                }
                break;
            case 259:
                if (str.equals("EventDiscoverCategoryFormatData")) {
                    return -1964582365;
                }
                if (str.equals("FindPagesFeedUnit")) {
                    return 1453245160;
                }
                break;
            case 260:
                if (str.equals("FBMultiAdsFeedUnit")) {
                    return 332618276;
                }
                if (str.equals("VideoEndScreenNativeTemplateViews")) {
                    return 181876749;
                }
                break;
            case 261:
                if (str.equals("BrandEquityPoll")) {
                    return -541165159;
                }
                break;
            case 262:
                if (str.equals("FBBloksRootComponent")) {
                    return 57527406;
                }
                if (str.equals("FanSubmissionRequest")) {
                    return 715037798;
                }
                break;
            case 263:
                if (str.equals("User")) {
                    return -1885602147;
                }
                break;
            case 264:
                if (str.equals("FriendRequestsFeedUnit")) {
                    return 2104160593;
                }
                break;
            case 265:
                if (str.equals("CommentersConnection")) {
                    return -1943361029;
                }
                if (str.equals("XFBFactsInCommentsConfig")) {
                    return -1817217133;
                }
                break;
            case 266:
                if (str.equals("FBMultiAdsFeedUnitFormat")) {
                    return -1226977973;
                }
                if (str.equals("FriendsLocationsFeedUnit")) {
                    return -1921509048;
                }
                if (str.equals("FundraiserForStoryPrompt")) {
                    return 980183169;
                }
                break;
            case 267:
                if (str.equals("FanHubReelsUnitFeedObject")) {
                    return -377322329;
                }
                if (str.equals("LivingRoomRecap")) {
                    return 833588318;
                }
                if (str.equals("NoContentFeedUnit")) {
                    return -1465080216;
                }
                break;
            case 268:
                if (str.equals("MessengerPlatformWebviewMetadata")) {
                    return -950645897;
                }
                if (str.equals("ProductTagProductBox")) {
                    return 1466452815;
                }
                break;
            case 269:
                if (str.equals("FrameDynamicClientTextAsset")) {
                    return -722171725;
                }
                break;
            case 271:
                if (str.equals("CameraPostBucketOwnerUnion")) {
                    return -1936805586;
                }
                break;
            case 272:
                if (str.equals("ConversationGuideSuggestion")) {
                    return 1621018943;
                }
                if (str.equals("VideoBroadcast")) {
                    return 1951398102;
                }
                break;
            case 275:
                if (str.equals("VideoMutedSegment")) {
                    return 857529263;
                }
                break;
            case 276:
                if (str.equals("NativeTemplateScreenIntent")) {
                    return -1813737181;
                }
                break;
            case 277:
                if (str.equals("CarouselInfiniteScrollConnection")) {
                    return -1262150165;
                }
                if (str.equals("ComposerConfirmationDialogButton")) {
                    return 423589512;
                }
                if (str.equals("SeenByConnection")) {
                    return 134427629;
                }
                break;
            case 278:
                if (str.equals("MarketplaceListingIntegrityStatusNoticeCTA")) {
                    return 488413358;
                }
                if (str.equals("NoContentGoodFriendsFeedUnit")) {
                    return -1416356933;
                }
                if (str.equals("VerifiedVoiceContext")) {
                    return -355912864;
                }
                if (str.equals("VideoChainingContext")) {
                    return -699892568;
                }
                break;
            case 279:
                if (str.equals("GroupsMultiGYSJStoryUnitTopGroupsPostsWithContextEdge")) {
                    return -74871936;
                }
                if (str.equals("VideoChainingFeedUnit")) {
                    return -1863276104;
                }
                break;
            case 280:
                if (str.equals("MessengerAdsPrivacyNuxWrapper")) {
                    return -1297021759;
                }
                break;
            case 281:
                if (str.equals("NarrativeThread")) {
                    return 1723500528;
                }
                if (str.equals("SubstoriesConnection")) {
                    return 1760303708;
                }
                if (str.equals("SuggestedComposition")) {
                    return 301430475;
                }
                break;
            case 283:
                if (str.equals("NativeComponentFlowBookingRequest")) {
                    return -238482993;
                }
                if (str.equals("SponsoredMessageButton")) {
                    return 352224196;
                }
                break;
            case 284:
                if (str.equals("MessengerAdsOnFeedMessagesWrapper")) {
                    return 1929650300;
                }
                if (str.equals("SuggestedRecommendation")) {
                    return 745984253;
                }
                if (str.equals("SurfaceBlueprintVersion")) {
                    return -1807587570;
                }
                break;
            case 285:
                if (str.equals("StructuredSurveyQuestion")) {
                    return 1402467004;
                }
                if (str.equals("SubattachmentsConnection")) {
                    return -1573648529;
                }
                if (str.equals("SuggestedVideoConnection")) {
                    return 1669144161;
                }
                break;
            case 286:
                if (str.equals("StoryPromotionsConnection")) {
                    return 1660066567;
                }
                if (str.equals("StorySetStoriesConnection")) {
                    return -1720816587;
                }
                break;
            case 287:
                if (str.equals("CommentPlaceInfoToPlaceListItemsConnection")) {
                    return -1904160431;
                }
                if (str.equals("SuggestedContentConnection")) {
                    return -713697733;
                }
                break;
            case 289:
                if (str.equals("SuggestedLiveVideoConnection")) {
                    return 515580482;
                }
                if (str.equals("SuggestedShowItemsConnection")) {
                    return 1023156191;
                }
                break;
            case 291:
                if (str.equals("ClickToCallInfo")) {
                    return 1144390673;
                }
                if (str.equals("PartialStory")) {
                    return 207243103;
                }
                if (str.equals("StoriesTrayToBucketsConnection")) {
                    return 434430183;
                }
                if (str.equals("StructuredSurveyResponseOption")) {
                    return -283724343;
                }
                break;
            case 292:
                if (str.equals("SuggestedCompositionsConnection")) {
                    return 1158250671;
                }
                break;
            case 293:
                if (str.equals("ConversationStarterOwnerBucketEdgeViewConnection")) {
                    return 1187412608;
                }
                if (str.equals("ProfileOverlay")) {
                    return 1235328050;
                }
                break;
            case 294:
                if (str.equals("CommentMessageInfo")) {
                    return 555481197;
                }
                if (str.equals("CopyrightBlockInfo")) {
                    return -1567452104;
                }
                if (str.equals("StatelessLargeImagePLAsConnection")) {
                    return -1500821413;
                }
                break;
            case 295:
                if (str.equals("CopyrightBannerInfo")) {
                    return 2018285585;
                }
                if (str.equals("StorySaveInfoToSaveListsConnection")) {
                    return -1026000584;
                }
                break;
            case 296:
                if (str.equals("StructuredSurveyQuestionsConnection")) {
                    return -858369082;
                }
                break;
            case 297:
                if (str.equals("ContextualCommentRelevantContextualRepliesConnection")) {
                    return 440488121;
                }
                break;
            case 298:
                if (str.equals("PostTranslatability")) {
                    return 7090198;
                }
                break;
            case 299:
                if (str.equals("StoriesBaseFeedUnitToBucketsConnection")) {
                    return -1920263237;
                }
                break;
            case MapboxConstants.ANIMATION_DURATION /* 300 */:
                if (str.equals("ClickToMessageOnFeedInfo")) {
                    return -1405413791;
                }
                if (str.equals("FriendsEdge")) {
                    return 978981179;
                }
                if (str.equals("GroupHashtag")) {
                    return 1478880094;
                }
                if (str.equals("GroupPostTag")) {
                    return 1261774110;
                }
                break;
            case 301:
                if (str.equals("FeedUnitEdge")) {
                    return -1618873356;
                }
                if (str.equals("FocusedImage")) {
                    return -1272250096;
                }
                if (str.equals("Name")) {
                    return 1240346759;
                }
                if (str.equals("Node")) {
                    return 1815767364;
                }
                if (str.equals("QECheck")) {
                    return -1741459076;
                }
                break;
            case 302:
                if (str.equals(ECE.A00(253))) {
                    return -1915579241;
                }
                if (str.equals("SalesPromo")) {
                    return -1505165233;
                }
                break;
            case 304:
                if (str.equals("ComposerPrivacyGuardrailInfo")) {
                    return 1421827619;
                }
                break;
            case 305:
                if (str.equals("AvatarNewStickersActionLink")) {
                    return 786460463;
                }
                if (str.equals("PreclickInfoExtensionEntry")) {
                    return 429620754;
                }
                if (str.equals("StorySaveInfo")) {
                    return -538392495;
                }
                break;
            case 306:
                if (str.equals("InstreamVideoAdBreak")) {
                    return 162951166;
                }
                break;
            case 307:
                if (str.equals("BusinessPageReviewFeedUnitItem")) {
                    return -363188220;
                }
                if (str.equals("ContentWithUserSignalsQueryInfo")) {
                    return -1213383187;
                }
                if (str.equals("DynamicItemsData")) {
                    return -996923315;
                }
                if (str.equals("FrameTextAssetSize")) {
                    return 831507219;
                }
                if (str.equals("FriendsWhoLikeEdge")) {
                    return 2082840380;
                }
                if (str.equals("MiniShopProductItemFields")) {
                    return -1397926522;
                }
                break;
            case 308:
                if (str.equals("CameraFrameQPFeedObjectStyleInfo")) {
                    return 874064851;
                }
                if (str.equals("ConsiderationAggregatedScoreInfo")) {
                    return -1109976308;
                }
                if (str.equals("FrameImageAssetSize")) {
                    return 1246292818;
                }
                break;
            case 309:
                if (str.equals("AvatarStoryTextFormatActionLink")) {
                    return 1064120467;
                }
                if (str.equals("NewsFeedEdge")) {
                    return 175795765;
                }
                if (str.equals("SubscribableContentToSubscriberFriendsConnection")) {
                    return 1669864853;
                }
                break;
            case 310:
                if (str.equals("Event")) {
                    return -1527972752;
                }
                if (str.equals("FollowUpFeedUnitsEdge")) {
                    return -1223419698;
                }
                if (str.equals("LeadGenData")) {
                    return 1625591094;
                }
                if (str.equals("RankingSignalItem")) {
                    return -1481586832;
                }
                if (str.equals("ShowcaseFeedUnitShowcaseItemsConnectionConnection")) {
                    return -638452063;
                }
                if (str.equals("StoryCardStoryInfo")) {
                    return -378194740;
                }
                break;
            case 311:
                if (str.equals("MarketplaceBrowseTabURIParams")) {
                    return -595970350;
                }
                if (str.equals("StoryPromotionsInfo")) {
                    return -1969328107;
                }
                break;
            case 312:
                if (str.equals("FBShopsMallProductBadge")) {
                    return -1588530988;
                }
                if (str.equals("StoryHeaderStyleInfo")) {
                    return -1432450596;
                }
                break;
            case 313:
                if (str.equals("InlineSurveyStoryActionLink")) {
                    return -677607499;
                }
                break;
            case 314:
                if (str.equals("FaceBoxTagSuggestionsEdge")) {
                    return -1164108826;
                }
                if (str.equals("FeedbackFriendActionsEdge")) {
                    return 1555395239;
                }
                if (str.equals("FriendsWhoRecommendedEdge")) {
                    return 98888896;
                }
                if (str.equals("NTBundleAttribute")) {
                    return -747443972;
                }
                if (str.equals("SubscriptionStatusInfo")) {
                    return 1045005758;
                }
                break;
            case 316:
                if (str.equals("SingleMediaARTSStyleInfo")) {
                    return -426201970;
                }
                if (str.equals("StoryAttachmentStyleInfo")) {
                    return -1028775367;
                }
                break;
            case 317:
                if (str.equals("GroupHashtagWithDisplayString")) {
                    return 219492346;
                }
                if (str.equals("NativeTemplateBundle")) {
                    return -510191519;
                }
                break;
            case 318:
                if (str.equals("LinkTargetStoreData")) {
                    return 44209832;
                }
                break;
            case 319:
                if (str.equals("BloksAction")) {
                    return -1364356904;
                }
                if (str.equals("ClickToMessageOnFeedDestinationSpecificInfo")) {
                    return 1876003472;
                }
                if (str.equals("LeadGenCreativesData")) {
                    return 268374637;
                }
                if (str.equals("LeadGenInfoFieldData")) {
                    return 1064171795;
                }
                break;
            case 320:
                if (str.equals("AYMTChannel")) {
                    return 503361237;
                }
                if (str.equals("InterestsDeepDiveSeeMoreActionLink")) {
                    return -1664033998;
                }
                break;
            case 321:
                if (str.equals("NegativeFeedbackResponse")) {
                    return 1629861357;
                }
                break;
            case 322:
                if (str.equals("NTGQLConsistencyAttribute")) {
                    return -437163357;
                }
                break;
            case 323:
                if (str.equals("BloksRootAction")) {
                    return 593159411;
                }
                if (str.equals("FanHubReelsUnitFeedObjectReelsEdge")) {
                    return -1331289827;
                }
                if (str.equals("MaskEffect")) {
                    return -513085292;
                }
                if (str.equals("NeoApprovedUserConnectable")) {
                    return -2120312191;
                }
                if (str.equals("VideoCaptionLocale")) {
                    return -1087353613;
                }
                break;
            case 324:
                if (str.equals("LeadGenQuotePriceTextData")) {
                    return -106843511;
                }
                if (str.equals("Mask3DAsset")) {
                    return -1683307369;
                }
                if (str.equals("MediaEffect")) {
                    return -1174895752;
                }
                if (str.equals("MusicArtist")) {
                    return -1895838732;
                }
                if (str.equals("NegativeFeedbackActionsEdge")) {
                    return 1138394383;
                }
                if (str.equals("VideoFriendPresence")) {
                    return -787600294;
                }
                break;
            case 325:
                if (str.equals("LeadGenCreativesHeaderData")) {
                    return 24072759;
                }
                if (str.equals("TextFormatMetadata")) {
                    return 1670815897;
                }
                break;
            case 326:
                if (str.equals("DirectlyCallableUser")) {
                    return -685391969;
                }
                if (str.equals("GroupAskAdminToPostAcceptPendingDialog")) {
                    return -1869465652;
                }
                break;
            case 327:
                if (str.equals("LeadGenCreativesCarouselData")) {
                    return 2070615403;
                }
                if (str.equals("LeadGenCreativesOverviewData")) {
                    return 1738194010;
                }
                if (str.equals("VideoBroadcastSchedule")) {
                    return -1621840002;
                }
                break;
            case 328:
                if (str.equals("ExploreFeedUpsellNTUnit")) {
                    return 1280997755;
                }
                if (str.equals("LeadGenCreativesIncentiveData")) {
                    return 1110386995;
                }
                if (str.equals("VideoGuidedTourKeyframe")) {
                    return 584386647;
                }
                if (str.equals("VoiceSwitcherActorsEdge")) {
                    return 1085529500;
                }
                break;
            case 329:
                if (str.equals("LeadGenCreativesHowItWorksData")) {
                    return -547327426;
                }
                break;
            case 330:
                if (str.equals("MobileStoreObject")) {
                    return -1484383722;
                }
                if (str.equals("VideoToFriendPresenceEdge")) {
                    return 1719333220;
                }
                break;
            case 331:
                if (str.equals("LeadGenCreativesCarouselItemData")) {
                    return 1869315499;
                }
                if (str.equals("LeadGenCreativesOverviewListData")) {
                    return -855139251;
                }
                break;
            case 332:
                if (str.equals("ExploreFeed")) {
                    return 1591574522;
                }
                if (str.equals("LeadGenCreativesTitleSubTitleData")) {
                    return 1466414929;
                }
                if (str.equals("LeadGenXoutConfirmationDialogData")) {
                    return 653342566;
                }
                if (str.equals("VideoFriendPresencePageLike")) {
                    return 113512348;
                }
                break;
            case 333:
                if (str.equals("MessengerFBGroupChat")) {
                    return -1504523866;
                }
                if (str.equals("VideoSocialContextActorsEdge")) {
                    return 1204684674;
                }
                break;
            case 334:
                if (str.equals("DiscoverUnitFeedObjectFooter")) {
                    return 950348704;
                }
                if (str.equals("DiscoverUnitFeedObjectHeader")) {
                    return 1944430315;
                }
                break;
            case 336:
                if (str.equals("EndOfFeedUpsellCustomNTFeedUnit")) {
                    return -1207716926;
                }
                if (str.equals("UnknownFeedUnit")) {
                    return 883530781;
                }
                break;
            case 337:
                if (str.equals("BrandEquityPollQuestionScreen")) {
                    return -1515133774;
                }
                break;
            case 341:
                if (str.equals("BrandEquityPollPricePremiumScreen")) {
                    return -1606670377;
                }
                if (str.equals("InformTreatmentViewModel")) {
                    return -589997300;
                }
                break;
            case 342:
                if (str.equals(AbstractC93724aA.A00(60))) {
                    return -1227942610;
                }
                if (str.equals("TextDelightStylePair")) {
                    return -2120005313;
                }
                break;
            case 343:
                if (str.equals("ReactionStoryAction")) {
                    return 2057576834;
                }
                break;
            case 344:
                if (str.equals("BrandEquityPollConnectionSlideScreen")) {
                    return -1672416892;
                }
                break;
            case 345:
                if (str.equals("Album")) {
                    return -990365378;
                }
                break;
            case 348:
                if (str.equals("BrandEquityPollConnectionAttributeScreen")) {
                    return 1644114559;
                }
                if (str.equals("BroadcastScheduleFacepileUsersConnection")) {
                    return 798010489;
                }
                break;
            case 350:
                if (str.equals("GraphSearchQuery")) {
                    return 89207850;
                }
                if (str.equals("InformTreatmentLearnMoreViewModel")) {
                    return 184927522;
                }
                if (str.equals("MessengerViewerThread")) {
                    return 1483968374;
                }
                if (str.equals("RelevantReactorsConnection")) {
                    return 1655934439;
                }
                break;
            case 351:
                if (str.equals("ReactorsOfContentConnection")) {
                    return -888318119;
                }
                if (str.equals("ReminderAdSetReminderOption")) {
                    return 790161448;
                }
                if (str.equals("ResharesOfContentConnection")) {
                    return -1641518295;
                }
                break;
            case 355:
                if (str.equals("MessengerGlobalGroupThread")) {
                    return -1572549985;
                }
                if (str.equals("MessengerKidsSharingSendDirectThreadTarget")) {
                    return -689948252;
                }
                if (str.equals("MessengerKidsSharingSendPeoplePickerTarget")) {
                    return 1131030825;
                }
                if (str.equals("MessengerViewerGroupThread")) {
                    return 1412596211;
                }
                if (str.equals("RankedProfileOverlaysConnection")) {
                    return -219497604;
                }
                break;
            case 356:
                if (str.equals("AboutContextItem")) {
                    return 143832812;
                }
                if (str.equals(AbstractC36434HSp.A00(211))) {
                    return 1365348852;
                }
                break;
            case 358:
                if (str.equals("ResearchPollMultipleChoiceQuestion")) {
                    return 33994554;
                }
                break;
            case 359:
                if (str.equals("LeadGenNTViews")) {
                    return 1014771250;
                }
                break;
            case 361:
                if (str.equals("NativeTemplateView")) {
                    return -1954025168;
                }
                break;
            case 363:
                if (str.equals("ResearchPollQuestionResponsesConnection")) {
                    return 1097703720;
                }
                break;
            case 364:
                if (str.equals("VideoListShow")) {
                    return 939722485;
                }
                break;
            case 365:
                if (str.equals("EntityAtRange")) {
                    return 1048000913;
                }
                if (str.equals("OnFeedMessageQuickReply")) {
                    return -1145057054;
                }
                break;
            case 366:
                if (str.equals("EventHostsEdge")) {
                    return -425141331;
                }
                if (str.equals("IBaseShareMenuItem")) {
                    return -1928343575;
                }
                if (str.equals("WatchProbability")) {
                    return 1351617980;
                }
                break;
            case 367:
                if (str.equals("EntityWithImage")) {
                    return 1413379967;
                }
                if (str.equals("ResearchPollSurveyQuestionHistoryConnection")) {
                    return 350030910;
                }
                break;
            case 368:
                if (str.equals("ItemListFeedUnitItem")) {
                    return 1515597918;
                }
                break;
            case 369:
                if (str.equals("GoodwillTemplateNativeTemplateStory")) {
                    return -2083514995;
                }
                if (str.equals("Megaphone")) {
                    return 102367137;
                }
                if (str.equals("ReminderAdInfo")) {
                    return -1479722979;
                }
                if (str.equals("TextWithEntities")) {
                    return -618821372;
                }
                if (str.equals("WatchFeedbackEntity")) {
                    return 901883999;
                }
                break;
            case 370:
                if (str.equals("FrameAssetAnchoring")) {
                    return 842021112;
                }
                if (str.equals("LeadGenDeepLinkUserStatus")) {
                    return 1258378332;
                }
                if (str.equals("RedirectionInfo")) {
                    return -1244020082;
                }
                break;
            case 371:
                if (str.equals("RnRStoryMoreInfo")) {
                    return -481333057;
                }
                break;
            case 372:
                if (str.equals("CSRStoriesTrayMeta")) {
                    return -2084535607;
                }
                break;
            case 373:
                if (str.equals("FaceBox")) {
                    return -290780365;
                }
                break;
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DELAY_MS /* 375 */:
                if (str.equals("BoostedComponentBoostUnavailableInfo")) {
                    return 1537265041;
                }
                if (str.equals("ResearchPollQuestionActiveResponseOptionsConnection")) {
                    return -820865294;
                }
                if (str.equals("ReshareEducationInfo")) {
                    return 579096331;
                }
                break;
            case 377:
                if (str.equals("AdSeen")) {
                    return -732219794;
                }
                if (str.equals("CSRVideoHomeSectionMeta")) {
                    return 1681545864;
                }
                if (str.equals("LiveVideoAutoSqueezeBackStatuses")) {
                    return 614921260;
                }
                break;
            case 378:
                if (str.equals("NegativeFeedbackTag")) {
                    return 1953415981;
                }
                break;
            case 380:
                if (str.equals("VideoFriendPresencePageFollow")) {
                    return -1552560682;
                }
                break;
            case 381:
                if (str.equals("PageAdminEventActionLink")) {
                    return -352891429;
                }
                break;
            case 382:
                if (str.equals("Application")) {
                    return -459770721;
                }
                if (str.equals("QuickPromotionFeedUnitItem")) {
                    return 974647793;
                }
                break;
            case 383:
                if (str.equals("DocumentElement")) {
                    return -177132365;
                }
                if (str.equals("Icon")) {
                    return -2123090903;
                }
                if (str.equals("PhotoReviewNotifActionLink")) {
                    return 825376993;
                }
                if (str.equals("SponsoredData")) {
                    return 341202575;
                }
                break;
            case 384:
                if (str.equals("DiscoverFeedUnit")) {
                    return -152311274;
                }
                break;
            case 385:
                if (str.equals("StoryBumperData")) {
                    return -275034195;
                }
                if (str.equals("SwipableNTMedia")) {
                    return 20485947;
                }
                break;
            case 386:
                if (str.equals("DigitalStoreObject")) {
                    return -1973568040;
                }
                if (str.equals("LocalPivot")) {
                    return 464552352;
                }
                break;
            case 387:
                if (str.equals("AlbumsConnection")) {
                    return 146748266;
                }
                break;
            case 388:
                if (str.equals("ArtistsConnection")) {
                    return -461244768;
                }
                if (str.equals("PublisherTaggedAuthorActionLink")) {
                    return -1869331020;
                }
                if (str.equals("TopicFollowingTopic")) {
                    return 1806072512;
                }
                break;
            case 389:
                if (str.equals("MediaEffectCustomFontResource")) {
                    return 254331998;
                }
                if (str.equals("PageAdminGuidanceNotifActionLink")) {
                    return 1586630370;
                }
                if (str.equals("PageAdminOpenPagesFeedActionLink")) {
                    return 864121584;
                }
                break;
            case 390:
                if (str.equals("AdChannelConnection")) {
                    return -364427364;
                }
                if (str.equals("AppStoreApplication")) {
                    return 300819792;
                }
                if (str.equals("SponsoredMessageData")) {
                    return -1452942822;
                }
                break;
            case 391:
                if (str.equals("ConfigurationParameter")) {
                    return 343759518;
                }
                if (str.equals("LEDListFeedUnit")) {
                    return -509526993;
                }
                if (str.equals("LanguageDialect")) {
                    return 1554779868;
                }
                if (str.equals("UnifiedProductInterface")) {
                    return -1114084497;
                }
                break;
            case 392:
                if (str.equals("Sticker")) {
                    return 192385373;
                }
                break;
            case 393:
                if (str.equals("AYMTNativeMobileAction")) {
                    return 1596057184;
                }
                if (str.equals("DirectMessageThreadBucket")) {
                    return 1306304894;
                }
                if (str.equals("LeadGenExperiment")) {
                    return 1946877533;
                }
                if (str.equals("MediaEffectCustomFontResourceEdge")) {
                    return 559498676;
                }
                break;
            case 394:
                if (str.equals("AdsReportingInformation")) {
                    return 771815633;
                }
                if (str.equals("UnifiedProductTagInterface")) {
                    return -2019581255;
                }
                break;
            case 395:
                if (str.equals("LeadGenLegalContent")) {
                    return 1272630876;
                }
                if (str.equals("Question")) {
                    return -1451317909;
                }
                break;
            case 396:
                if (str.equals("LeadGenQualityAdUnit")) {
                    return 153492059;
                }
                if (str.equals("StoryBumper")) {
                    return 1798033594;
                }
                if (str.equals("StoryHeader")) {
                    return -1078336666;
                }
                break;
            case 397:
                if (str.equals("CompassIABExperiencesWrapper")) {
                    return 280533261;
                }
                if (str.equals("CrisisListingCategoryWrapper")) {
                    return -1360229832;
                }
                break;
            case 399:
                if (str.equals("AssociatedAdgroupsConnection")) {
                    return 595577145;
                }
                if (str.equals("LiveDestinationInterest")) {
                    return -1999494651;
                }
                if (str.equals("LiveVideoComposerFormat")) {
                    return -612266693;
                }
                if (str.equals("MarketplaceListingIntegrityStatusNotice")) {
                    return -1085288113;
                }
                break;
            case 400:
                if (str.equals("AvatarNewStickersNotification")) {
                    return -494121474;
                }
                if (str.equals("InstantArticleVersion")) {
                    return 2106356367;
                }
                break;
            case 401:
                if (str.equals("DisplayTimeBlockAppealActionSheet")) {
                    return 1982956501;
                }
                if (str.equals("LiveVideoChainingFeedUnit")) {
                    return 968010205;
                }
                if (str.equals("QuestionOption")) {
                    return 92782599;
                }
                if (str.equals("QuickPromotion")) {
                    return -1985266588;
                }
                break;
            case 403:
                if (str.equals("DirectMessageThread")) {
                    return 1460083361;
                }
                if (str.equals("IAWLoadingStateExtension")) {
                    return 1941938020;
                }
                if (str.equals("InstreamTransitionScreen")) {
                    return 1312234256;
                }
                break;
            case 404:
                if (str.equals("AvatarStoryTextFormatNotification")) {
                    return -810537851;
                }
                break;
            case 405:
                if (str.equals("InlineActivitiesConnection")) {
                    return 1292144731;
                }
                if (str.equals("LEDRecommendedPlaceFeedObject")) {
                    return -474555223;
                }
                break;
            case 406:
                if (str.equals("Crisis")) {
                    return -1647873320;
                }
                if (str.equals("ImportantReactorsConnection")) {
                    return -1723273906;
                }
                if (str.equals("UnifiedStoryBucketToUnifiedStoriesEdge")) {
                    return -21230641;
                }
                break;
            case 407:
                if (str.equals("Audio")) {
                    return -1305541608;
                }
                if (str.equals("LeadGenFormExperienceExperiment")) {
                    return 1127008570;
                }
                if (str.equals("QuickPromotionAction")) {
                    return -1110087411;
                }
                if (str.equals("SnaxExperiencesWrapper")) {
                    return 1292335403;
                }
                break;
            case 408:
                if (str.equals("InspirationsPromptsConnection")) {
                    return 1813135343;
                }
                if (str.equals("LeadGenPostThankYouCustomContent")) {
                    return 319803632;
                }
                if (str.equals("StoryHighlightContainer")) {
                    return -1042608412;
                }
                if (str.equals("XFBAdIdToTTL")) {
                    return 61464398;
                }
                break;
            case 409:
                if (str.equals("InstantApplicationContextToken")) {
                    return 1356613800;
                }
                break;
            case 410:
                if (str.equals("ThrowbackPromotionFeedUnit")) {
                    return 1702133291;
                }
                break;
            case 411:
                if (str.equals("InspirationsCategoriesConnection")) {
                    return 727017810;
                }
                if (str.equals("StoryBumperExposureHandler")) {
                    return -2141088794;
                }
                if (str.equals("ThrowbackCameraRollFeedUnit")) {
                    return -1342147612;
                }
                if (str.equals("ThrowbackYearMarkerFeedUnit")) {
                    return 825953281;
                }
                break;
            case 412:
                if (str.equals("CopyrightAttributionIntegrityContextTrigger")) {
                    return -2092494384;
                }
                if (str.equals("QuestionOptionsConnection")) {
                    return 214162179;
                }
                break;
            case 414:
                if (str.equals("AudienceInfo")) {
                    return 410764340;
                }
                if (str.equals("FundraiserCharity")) {
                    return -2010766979;
                }
                if (str.equals("InspirationsQueryResponseConnection")) {
                    return 399984657;
                }
                if (str.equals("StoryLevelCallToActionTrigger")) {
                    return 1934088971;
                }
                if (str.equals("ThrowbackSectionHeaderFeedUnit")) {
                    return -1827490769;
                }
                break;
            case 415:
                if (str.equals("FundraiserForStory")) {
                    return 1915405928;
                }
                if (str.equals("ThrowbackPermalinkStoryFeedUnit")) {
                    return 611862900;
                }
                break;
            case 417:
                if (str.equals("QuestionOptionVotersConnection")) {
                    return -1635754406;
                }
                break;
            case 419:
                if (str.equals("Date")) {
                    return 1148491538;
                }
                if (str.equals("ThrowbackPermalinkMegaphoneFeedUnit")) {
                    return -1017147920;
                }
                break;
            case 420:
                if (str.equals("QuickPromotionsToExposeConnection")) {
                    return -1772487316;
                }
                break;
            case 423:
                if (str.equals("SubscribedLabelIntegrityContextTrigger")) {
                    return 1635361038;
                }
                break;
            case 425:
                if (str.equals("ComposedBlockWithEntities")) {
                    return -1759677061;
                }
                if (str.equals("GroupFeedback")) {
                    return -648329743;
                }
                if (str.equals("StarsBatchLikeStarCommentsModuleRenderer")) {
                    return 1808630497;
                }
                break;
            case 427:
                if (str.equals("PollItem")) {
                    return 704322008;
                }
                break;
            case 428:
                if (str.equals("DebugFeedEdge")) {
                    return 983501788;
                }
                break;
            case 429:
                if (str.equals("DelightAtRange")) {
                    return -269321458;
                }
                if (str.equals("StoryInsights")) {
                    return -1410772274;
                }
                if (str.equals("StreetAddress")) {
                    return 2108058885;
                }
                if (str.equals("ThrowbackPermalinkNativeTemplateStoryFeedUnit")) {
                    return 290127504;
                }
                break;
            case 430:
                if (str.equals("ConversationGuideUFIParameters")) {
                    return -1350144367;
                }
                if (str.equals("MediaTag")) {
                    return -855108847;
                }
                if (str.equals(ECE.A00(355))) {
                    return -2084158944;
                }
                if (str.equals("ProductItem")) {
                    return -1491698010;
                }
                break;
            case 431:
                if (str.equals("GroupJoinActionLink")) {
                    return 1484111194;
                }
                if (str.equals("MusicSong")) {
                    return -1361509912;
                }
                break;
            case 432:
                if (str.equals("GenericURLActionLink")) {
                    return -1153861350;
                }
                if (str.equals("PlaceListItem")) {
                    return -1510224035;
                }
                break;
            case 433:
                if (str.equals("LocalPlace")) {
                    return 237979395;
                }
                break;
            case 434:
                if (str.equals("ConversationGuideSuggestionDetails")) {
                    return -790181227;
                }
                if (str.equals("GroupPostStoryFeedback")) {
                    return 1604382561;
                }
                break;
            case 435:
                if (str.equals("GoToVideoHomeActionLink")) {
                    return -616752666;
                }
                break;
            case 437:
                if (str.equals("GroupReportPostActionLink")) {
                    return 1996482288;
                }
                if (str.equals("GroupReportRoleActionLink")) {
                    return -903898370;
                }
                if (str.equals("LiveAboutShare")) {
                    return 1274732312;
                }
                break;
            case 438:
                if (str.equals("Comment")) {
                    return 199770217;
                }
                if (str.equals("SearchClientIntOptions")) {
                    return 15935215;
                }
                break;
            case 439:
                if (str.equals("LeadGenErrorNode")) {
                    return 1313093494;
                }
                if (str.equals("SearchClientDateOptions")) {
                    return -913899394;
                }
                if (str.equals("SearchClientFormOptions")) {
                    return 811173932;
                }
                break;
            case 440:
                if (str.equals("AYMTTip")) {
                    return 1275358346;
                }
                if (str.equals("Adgroup")) {
                    return 423830687;
                }
                break;
            case 441:
                if (str.equals("BudgetRecommendationData")) {
                    return 1463653441;
                }
                if (str.equals("LeadGenContextPage")) {
                    return -1712381816;
                }
                break;
            case 442:
                if (str.equals("LeadGenThankYouPage")) {
                    return -2091554890;
                }
                if (str.equals("StoryTopic")) {
                    return 1013796714;
                }
                break;
            case 443:
                if (str.equals("ContactPoint")) {
                    return 445507849;
                }
                if (str.equals("LivingRoomVideoState")) {
                    return 84604304;
                }
                break;
            case 444:
                if (str.equals("GroupPostLevelInsightsActionLink")) {
                    return 1591322770;
                }
                if (str.equals("MiniShopProductTileTag")) {
                    return 900317668;
                }
                break;
            case 445:
                if (str.equals("CurrencyAmount")) {
                    return 998639053;
                }
                if (str.equals("RankingExtra")) {
                    return 1118888087;
                }
                if (str.equals("VideoChainingPrefetchEligibility")) {
                    return -1540195305;
                }
                break;
            case 446:
                if (str.equals("PagesYouMayLikeFeedUnitItem")) {
                    return 936094025;
                }
                break;
            case 447:
                if (str.equals("PeopleYouMayKnowFeedUnitItem")) {
                    return -952029307;
                }
                if (str.equals("TopReactionsEdge")) {
                    return -1691888679;
                }
                break;
            case 448:
                if (str.equals("ContextualComment")) {
                    return 1575959993;
                }
                if (str.equals("PagesYouMayFollowFeedUnitItem")) {
                    return -488618419;
                }
                break;
            case 449:
                if (str.equals("PYMLWithLargeImageFeedUnitItem")) {
                    return -394378475;
                }
                break;
            case 451:
                if (str.equals("PagesYouMayAdvertiseFeedUnitItem")) {
                    return -183733456;
                }
                break;
            case 452:
                if (str.equals("TimelineFeedUnitsEdge")) {
                    return 1567371697;
                }
                break;
            case 454:
                if (str.equals("CommunityChatFeedObject")) {
                    return -1969533600;
                }
                if (str.equals("CustomStickerNuxContent")) {
                    return 244213951;
                }
                if (str.equals("ReshareFilterMetadata")) {
                    return 1170165677;
                }
                break;
            case 455:
                if (str.equals("BoostedComponentWrapper")) {
                    return -944034738;
                }
                if (str.equals("LeadGenNativeFormAllRoutingValue")) {
                    return -2021705568;
                }
                if (str.equals("StorySet")) {
                    return 1879098223;
                }
                if (str.equals("TimelineSectionUnitsEdge")) {
                    return 816034361;
                }
                if (str.equals("TrueTopicFeedOptionsEdge")) {
                    return -1517259231;
                }
                break;
            case 456:
                if (str.equals("ClientTriggeredQPFeedUnit")) {
                    return -1405560024;
                }
                if (str.equals("ConfigurationParameterSet")) {
                    return -1791841232;
                }
                break;
            case 457:
                if (str.equals("CommerceThreadReplyContext")) {
                    return -1148238145;
                }
                if (str.equals("CustomFeedBackTargetFormat")) {
                    return 1355704389;
                }
                break;
            case 458:
                if (str.equals("GroupCanToggleCommentDisablingOnPostActionLink")) {
                    return 589360209;
                }
                if (str.equals("ShopProduct")) {
                    return 720057677;
                }
                if (str.equals("StoryBucket")) {
                    return -1094639382;
                }
                break;
            case 460:
                if (str.equals("WoodhengeConsiderationActionLink")) {
                    return -767414343;
                }
                break;
            case 461:
                if (str.equals("ReshareFilter")) {
                    return 1607974555;
                }
                if (str.equals("SurveyFeedUnit")) {
                    return 617725437;
                }
                break;
            case 462:
                if (str.equals("BoostUnavailableActionRenderer")) {
                    return -902203767;
                }
                if (str.equals("CommunityTabTrendingPOGFeedUnit")) {
                    return 388166238;
                }
                if (str.equals("CreativePagesYouMayLikeFeedUnit")) {
                    return -691407029;
                }
                if (str.equals("StoryAttachment")) {
                    return 23431254;
                }
                if (str.equals("TaggableActivityPreviewTemplate")) {
                    return 633153136;
                }
                if (str.equals("TaggableActivitySuggestionsEdge")) {
                    return 242237013;
                }
                break;
            case 463:
                if (str.equals("ClientBumpingPlaceHolderFeedUnit")) {
                    return -581317084;
                }
                if (str.equals("PrivacyOption")) {
                    return -1672777488;
                }
                if (str.equals("ShowcaseFeedUnit")) {
                    return 145692945;
                }
                if (str.equals("SurfaceBlueprint")) {
                    return -1731855673;
                }
                break;
            case 464:
                if (str.equals("SottoVideoContent")) {
                    return -658347018;
                }
                break;
            case 465:
                if (str.equals("StoryTopicsContext")) {
                    return 302255598;
                }
                break;
            case 466:
                if (str.equals("Entity")) {
                    return 440617967;
                }
                if (str.equals("StoriesTrayFeedUnit")) {
                    return -1372503253;
                }
                break;
            case 467:
                if (str.equals("PageOutcomeButton")) {
                    return -1837833931;
                }
                break;
            case 468:
                if (str.equals("PromotionAnimation")) {
                    return 39590551;
                }
                if (str.equals("ScheduledVideoContent")) {
                    return 82614447;
                }
                if (str.equals("ShortFormVideoContext")) {
                    return -671355649;
                }
                break;
            case 469:
                if (str.equals("BrandedContentIntegrityContextTrigger")) {
                    return 880474975;
                }
                if (str.equals("PageStoryConnection")) {
                    return 137471471;
                }
                if (str.equals("PhotoTagsConnection")) {
                    return 529487884;
                }
                if (str.equals("ShowcaseItemAttachment")) {
                    return -1324377494;
                }
                if (str.equals("SuggestedShowsFeedUnit")) {
                    return 1968326786;
                }
                break;
            case 470:
                if (str.equals("PageLikersConnection")) {
                    return -1016182429;
                }
                if (str.equals("PageVisitsConnection")) {
                    return -403443732;
                }
                if (str.equals("XFBUFIButton")) {
                    return 995350766;
                }
                break;
            case 471:
                if (str.equals("PreclickInfoExtension")) {
                    return -1167568264;
                }
                if (str.equals("SocialListPromptFeedUnit")) {
                    return -1704881968;
                }
                break;
            case 472:
                if (str.equals("PlaceListAggregatedPin")) {
                    return -1938908365;
                }
                break;
            case 473:
                if (str.equals("CreateLivingRoomCTAPayload")) {
                    return 240094361;
                }
                if (str.equals("StoryGallerySurveyFeedUnit")) {
                    return -1137665017;
                }
                if (str.equals("StoryRecommendationContext")) {
                    return -868521919;
                }
                if (str.equals("StoryYouMayPublishFeedUnit")) {
                    return -672941583;
                }
                break;
            case 474:
                if (str.equals("CommunityQABottomSheetAward")) {
                    return 1443798793;
                }
                if (str.equals("PhotoFaceBoxesConnection")) {
                    return 711195461;
                }
                if (str.equals("StoriesYouMayHaveMissedUnit")) {
                    return 361615077;
                }
                break;
            case 475:
                if (str.equals("CommentCreateResponsePayload")) {
                    return 1528991135;
                }
                break;
            case 476:
                if (str.equals("WatchTopicChannel")) {
                    return -1896513889;
                }
                break;
            case 477:
                if (str.equals("SottoViewerSubscriptionContext")) {
                    return 1798259433;
                }
                break;
            case 480:
                if (str.equals("OverlayWarningScreenViewModel")) {
                    return 519168028;
                }
                if (str.equals("StoryContentClassificationContext")) {
                    return -1935814600;
                }
                break;
            case 481:
                if (str.equals("PrivacyOptionsContentConnection")) {
                    return -549616824;
                }
                if (str.equals("ReminderAdViewerScheduledReminder")) {
                    return -1585519984;
                }
                break;
            case 482:
                if (str.equals("PrivacyOptionsComposerConnection")) {
                    return 906464120;
                }
                break;
            case 483:
                if (str.equals("Feedback")) {
                    return -1096498488;
                }
                if (str.equals("PageRecommendationsTagsConnection")) {
                    return 1532841382;
                }
                break;
            case 484:
                if (str.equals("MessageThreadKey")) {
                    return -1050663975;
                }
                if (str.equals("PaginatedPagesYouMayLikeConnection")) {
                    return 396018086;
                }
                break;
            case 485:
                if (str.equals("PlaceListInvitableFriendsConnection")) {
                    return -964252434;
                }
                if (str.equals("PlaceListItemRecommendersConnection")) {
                    return -1823047293;
                }
                if (str.equals("StoriesTopOfFeedTrayEquivalentFeedUnit")) {
                    return 125379980;
                }
                break;
            case 486:
                if (str.equals("Photo")) {
                    return -1069722697;
                }
                if (str.equals("StoriesOneColumnOneRowLargeTileFeedUnit")) {
                    return 1498491609;
                }
                if (str.equals("StoriesSingleBucketInlineViewerFeedUnit")) {
                    return 721454061;
                }
                break;
            case 487:
                if (str.equals("PYMLWithLargeImageFeedUnitsConnection")) {
                    return 574682441;
                }
                if (str.equals("PlaceListItemsFromPlaceListConnection")) {
                    return -1072986958;
                }
                break;
            case 489:
                if (str.equals("PageInfo")) {
                    return -1245223050;
                }
                break;
            case 490:
                if (str.equals("ColorAtRange")) {
                    return 889166844;
                }
                break;
            case 491:
                if (str.equals("OfferItem")) {
                    return -1994105266;
                }
                break;
            case 492:
                if (str.equals("CommentersEdge")) {
                    return 753691569;
                }
                break;
            case 493:
                if (str.equals("NativeMask")) {
                    return -493292361;
                }
                if (str.equals("ProfileVideo")) {
                    return -233812974;
                }
                break;
            case 494:
                if (str.equals("PageAdminInfo")) {
                    return 1750903187;
                }
                if (str.equals("PagesYouMayLikeFeedUnitItemContentConnection")) {
                    return 389447681;
                }
                break;
            case 495:
                if (str.equals("FollowShowActionLink")) {
                    return 2002489866;
                }
                if (str.equals("NTActionLink")) {
                    return 1943855489;
                }
                if (str.equals("PageCrisisInfo")) {
                    return -2096842763;
                }
                if (str.equals("PageRecommendationInfoToPageRexTagsConnection")) {
                    return -1851957902;
                }
                if (str.equals("PlaceListItemToRecommendingCommentsConnection")) {
                    return 834585523;
                }
                break;
            case 496:
                if (str.equals("AlternatePersona")) {
                    return 1473232661;
                }
                break;
            case 498:
                if (str.equals("CatalogItemUnitPrice")) {
                    return -115326996;
                }
                if (str.equals("GroupCommerceProductItem")) {
                    return 907417532;
                }
                if (str.equals("PaginatedPeopleYouMayKnowFeedUnitUsersConnection")) {
                    return -964009042;
                }
                if (str.equals("Save")) {
                    return -909341490;
                }
                break;
            case 499:
                if (str.equals("ComposedEntityAtRange")) {
                    return 233203638;
                }
                break;
            case 500:
                if (str.equals("Actor")) {
                    return 482887193;
                }
                if (str.equals("PlaceSuggestionInfo")) {
                    return -155130242;
                }
                break;
            case 501:
                if (str.equals("PrivacyEducationInfo")) {
                    return 4478602;
                }
                if (str.equals("Savable")) {
                    return 1575234428;
                }
                break;
            case 502:
                if (str.equals("PageExclusivePostInfo")) {
                    return 1028337215;
                }
                if (str.equals("PagePostPromotionInfo")) {
                    return -1568598034;
                }
                if (str.equals("ProductMatchStoryInfo")) {
                    return 1832126447;
                }
                if (str.equals("ProfileNavigationInfo")) {
                    return 724974753;
                }
                break;
            case 503:
                if (str.equals("PageRecommendationInfo")) {
                    return 817432669;
                }
                if (str.equals("PaginatedPagesYouMayLikeFeedUnitItemContentConnection")) {
                    return -1229159773;
                }
                if (str.equals("Snoozable")) {
                    return 1314427801;
                }
                if (str.equals("Soundbite")) {
                    return -1702338028;
                }
                break;
            case 504:
                if (str.equals("CarouselInfiniteScrollEdge")) {
                    return 330402016;
                }
                if (str.equals("FBToMessengerThreadActionLink")) {
                    return -371319207;
                }
                if (str.equals("PageBrowserCategoryInfo")) {
                    return 1942328754;
                }
                if (str.equals("XFBIFUDebugInfo")) {
                    return -669880289;
                }
                break;
            case 505:
                if (str.equals("GroupsYouShouldJoinFeedUnitItem")) {
                    return -666590892;
                }
                break;
            case 506:
                if (str.equals("DisplayTimeBlockAppealWarning")) {
                    return 1914502665;
                }
                if (str.equals("PlaceListMapRenderingInfo")) {
                    return 1219768381;
                }
                break;
            case 507:
                if (str.equals("WorkChecklistItem")) {
                    return 327529191;
                }
                break;
            case 508:
                if (str.equals("BylineFragment")) {
                    return 706264810;
                }
                if (str.equals("PageRecommendationsTagsInfo")) {
                    return -1586966763;
                }
                if (str.equals("PlaceListInvitedFriendsInfo")) {
                    return 426355637;
                }
                if (str.equals("SoundbiteTheme")) {
                    return -985302539;
                }
                if (str.equals("StreamingImage")) {
                    return -1382845655;
                }
                if (str.equals("SwipeableFrame")) {
                    return 1505799555;
                }
                break;
            case 510:
                if (str.equals("BoostedComponent")) {
                    return 485016088;
                }
                break;
            case 511:
                if (str.equals("XFBActiveNowStatusTrayFeedObjectUsersToShowConnection")) {
                    return -2052479246;
                }
                break;
        }
    }
}
