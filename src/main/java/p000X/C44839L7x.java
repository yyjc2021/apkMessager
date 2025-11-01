package p000X;

import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.api.model.Reaction;
import com.facebook.presence.note.models.MentionData;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.presence.note.models.ParcelableNoteWithUserListWrapper;
import com.facebook.presence.note.music.lyrics.LyricsEntry;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.notify.MessengerNoteMentionNotification;
import com.facebook.presence.note.notify.MessengerNoteReactionNotification;
import com.facebook.presence.note.p096ui.nux.model.NuxStatus;
import com.facebook.presence.note.presentation.models.NotePresentationDecoration;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import com.facebook.privacy.audience.model.PrivacyOptionsResult;
import com.facebook.privacy.audience.model.SelectablePrivacyData;
import com.facebook.privacy.audience.uafprivacyoption.UAFPrivacyAudienceMember;
import com.facebook.privacy.audience.uafprivacyoption.UAFPrivacyImage;
import com.facebook.privacy.audience.uafprivacyoption.UAFPrivacyOption;
import com.facebook.privacy.audience.uafprivacyoption.UAFPrivacyRowInput;
import com.facebook.privacy.audience.uafprivacyoption.UAFPrivacyRowInputTargetingFields;
import com.facebook.push.fbpushtoken.RegisterPushTokenNoUserParams;
import com.facebook.push.fbpushtoken.RegisterPushTokenResult;
import com.facebook.push.fbpushtoken.UnregisterPushTokenParams;
import com.facebook.push.fbpushtokencommon.RegisterPushTokenParams;
import com.facebook.push.fbpushtokencommon.ZRParams;
import com.facebook.quickinvite.protocol.methods.SendInviteMethod$Params;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.quickpromotion.protocol.QuickPromotionDefinitionsFetchResult;
import com.facebook.quicksilver.common.sharing.GameAsyncShareExtras;
import com.facebook.quicksilver.common.sharing.GameEntityShareExtras;
import com.facebook.quicksilver.common.sharing.GameScreenshotShareExtras;
import com.facebook.quicksilver.common.sharing.GamesContextPickerFilterParams;
import com.facebook.quicksilver.common.sharing.InstantGameImageShareMedia;
import com.facebook.quicksilver.common.sharing.InstantGameVideoShareMedia;
import com.facebook.quicksilver.model.CloudGamingGredosVirtualGamepad;
import com.facebook.quicksilver.model.CloudGamingSupportedFeature;
import com.facebook.quicksilver.model.QuicksilverIntentExtras;
import com.facebook.quicksilver.webviewcommon.api.QuicksilverWebViewParams;
import com.facebook.rapidreporting.model.DialogConfig;
import com.facebook.rapidreporting.model.DialogStateData;
import com.facebook.rapidreporting.model.Tag;
import com.facebook.rapidreporting.util.Range;
import com.facebook.rtc.interfaces.CallSurfaceLoggingParams;
import com.facebook.rtc.interfaces.LinkLogMetadata;
import com.facebook.rtc.interfaces.RoomsJoinOptions;
import com.facebook.rtc.interfaces.RtcCallStartParams;
import com.facebook.rtc.interfaces.RtcCallVideoOptions;
import com.facebook.rtc.interfaces.WebrtcUiHandlerListenerParams;
import com.facebook.rtc.tab.viewdata.calllogs.api.CallLog;
import com.facebook.saved.server.UpdateSavedStateParams;
import com.facebook.search.serverdriven.dedup.SearchTypeaheadSuggestionKeys;
import com.facebook.search.sts.common.GraphSearchKeywordDirectNavResult;
import com.facebook.search.sts.common.GraphSearchKeywordDisambiguationInfo;
import com.facebook.search.sts.common.GraphSearchKeywordDisambiguationResult;
import com.facebook.search.sts.common.GraphSearchKeywordHighConfidenceResult;
import com.facebook.search.sts.common.GraphSearchKeywordStructuredInfo;
import com.facebook.search.sts.common.SearchKeywordResultIcon;
import com.facebook.search.sts.common.SearchKeywordStructuredBadgeInfo;
import com.facebook.search.sts.common.SearchKeywordStructuredText;
import com.facebook.securedaction.challenges.SecuredActionChallengeData;
import com.facebook.securedaction.protocol.SecuredActionAssetUriFetchMethod$Result;
import com.facebook.securedaction.protocol.SecuredActionValidateChallengeParams;
import com.facebook.share.model.ComposerAppAttribution;
import com.facebook.share.model.LinksPreview;
import com.facebook.share.model.OpenGraphShareItemData;
import com.facebook.share.model.ShareItem;
import com.facebook.share.protocol.LinksPreviewParams;
import com.facebook.smartcapture.camera.DialogTexts;
import com.facebook.smartcapture.camera.sizesetter.FixedSizes;
import com.facebook.smartcapture.camera.sizesetter.Size;
import com.facebook.smartcapture.capture.DefaultEvidenceRecorderProvider;
import com.facebook.smartcapture.capture.SelfieEvidence;
import com.facebook.smartcapture.config.ChallengeProvider;
import com.facebook.smartcapture.download.FbVoltronAndNmlModulesDownloader;
import com.facebook.smartcapture.experimentation.DefaultIdCaptureExperimentConfigProvider;
import com.facebook.smartcapture.experimentation.DefaultSelfieCaptureExperimentConfigProvider;
import com.facebook.smartcapture.facetracker.ARDeliveryFaceTrackerModelsProvider;
import com.facebook.smartcapture.facetracker.FaceTrackerModelsProvider;
import com.facebook.smartcapture.facetracker.FallingBackModelsProvider;
import com.facebook.smartcapture.facetracker.FbTrackerProvider;
import com.facebook.smartcapture.facetracker.GraphApiFaceTrackerModelsProvider;
import com.facebook.smartcapture.flow.C0249x2b6f93b6;
import com.facebook.smartcapture.flow.FbCardScannerExperimentConfig;
import com.facebook.smartcapture.flow.IdCaptureConfig;
import com.facebook.smartcapture.flow.SelfieCaptureConfig;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.smartcapture.p109ui.DefaultIdCaptureUi;
import com.facebook.smartcapture.p109ui.DefaultSelfieCaptureUi;
import com.facebook.smartcapture.p109ui.FbCreditCardUi;
import com.facebook.smartcapture.p109ui.XMDSIdCaptureUi;
import com.facebook.smartcapture.p109ui.XMDSSelfieCaptureUi;
import com.facebook.smartcapture.p109ui.consent.ResolvedConsentTextsProvider;
import com.facebook.smartcapture.resources.DefaultResourcesProvider;
import com.facebook.smartcapture.resources.XMDSResourcesProvider;
import com.facebook.smartcapture.resources.stringoverride.passthrough.StringNoOverrideFactory;
import com.facebook.spherical.model.PanoBounds;
import com.facebook.spherical.photo.metadata.SphericalPhotoData;
import com.facebook.user.model.User;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.L7x */
/* loaded from: classes9.dex */
public final class C44839L7x implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f2648$t;

    public C44839L7x(int i) {
        this.f2648$t = i;
    }

    public static final ParcelableNoteWithUserListWrapper A00(Parcel parcel) {
        int iA01 = ECI.A01(parcel);
        ArrayList arrayListA0u = AnonymousClass001.A0u(iA01);
        int iA012 = 0;
        while (iA012 != iA01) {
            iA012 = C18O.A01(parcel, ParcelableNoteWithUserListWrapper.class.getClassLoader(), arrayListA0u, iA012);
        }
        ParcelableNoteWithUserListWrapper parcelableNoteWithUserListWrapper = new ParcelableNoteWithUserListWrapper();
        parcelableNoteWithUserListWrapper.A00 = arrayListA0u;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return parcelableNoteWithUserListWrapper;
    }

    public static MessengerNoteMentionNotification A01(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        MessengerNoteMentionNotification messengerNoteMentionNotification = new MessengerNoteMentionNotification(parcel);
        String string = parcel.readString();
        if (string == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        messengerNoteMentionNotification.A03 = string;
        String string2 = parcel.readString();
        if (string2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        messengerNoteMentionNotification.A00 = string2;
        String string3 = parcel.readString();
        if (string3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        messengerNoteMentionNotification.A01 = string3;
        String string4 = parcel.readString();
        if (string4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        messengerNoteMentionNotification.A02 = string4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return messengerNoteMentionNotification;
    }

    public static MessengerNoteReactionNotification A02(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        MessengerNoteReactionNotification messengerNoteReactionNotification = new MessengerNoteReactionNotification(parcel);
        String string = parcel.readString();
        if (string == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        messengerNoteReactionNotification.A02 = string;
        String string2 = parcel.readString();
        if (string2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        messengerNoteReactionNotification.A00 = string2;
        String string3 = parcel.readString();
        if (string3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        messengerNoteReactionNotification.A01 = string3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return messengerNoteReactionNotification;
    }

    public static SelectablePrivacyData A03(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        SelectablePrivacyData selectablePrivacyData = new SelectablePrivacyData();
        selectablePrivacyData.A00 = (PrivacyOptionsResult) C18O.A07(parcel, PrivacyOptionsResult.class);
        selectablePrivacyData.A01 = (UAFPrivacyOption) C18O.A07(parcel, UAFPrivacyOption.class);
        selectablePrivacyData.A03 = C51T.A0L(parcel);
        selectablePrivacyData.A04 = C51T.A0L(parcel);
        selectablePrivacyData.A02 = C51T.A0L(parcel);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return selectablePrivacyData;
    }

    public static final UAFPrivacyAudienceMember A04(Parcel parcel) {
        String strA15 = AbstractC165627oS.A15(parcel);
        String string = parcel.readString();
        String string2 = parcel.readString();
        UAFPrivacyAudienceMember uAFPrivacyAudienceMember = new UAFPrivacyAudienceMember();
        uAFPrivacyAudienceMember.typeName = strA15;
        uAFPrivacyAudienceMember.f3809id = string;
        uAFPrivacyAudienceMember.name = string2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return uAFPrivacyAudienceMember;
    }

    public static final UAFPrivacyImage A05(Parcel parcel) {
        String strA15 = AbstractC165627oS.A15(parcel);
        UAFPrivacyImage uAFPrivacyImage = new UAFPrivacyImage();
        uAFPrivacyImage.name = strA15;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return uAFPrivacyImage;
    }

    public static final UAFPrivacyRowInputTargetingFields A06(Parcel parcel) {
        String strA15 = AbstractC165627oS.A15(parcel);
        String string = parcel.readString();
        UAFPrivacyRowInputTargetingFields uAFPrivacyRowInputTargetingFields = new UAFPrivacyRowInputTargetingFields();
        uAFPrivacyRowInputTargetingFields.targetedPublishingFields = strA15;
        uAFPrivacyRowInputTargetingFields.targetedPublishingId = string;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return uAFPrivacyRowInputTargetingFields;
    }

    public static QuickPromotionDefinition.Animation A07(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        QuickPromotionDefinition.Animation animation = new QuickPromotionDefinition.Animation();
        animation.setSlug = parcel.readString();
        animation.assetUrl = parcel.readString();
        animation.mode = parcel.readString();
        animation.name = parcel.readString();
        animation.f3814id = parcel.readString();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return animation;
    }

    public static QuickPromotionDefinition.BulletListItem A08(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        QuickPromotionDefinition.BulletListItem bulletListItem = new QuickPromotionDefinition.BulletListItem();
        bulletListItem.title = parcel.readString();
        bulletListItem.subtitle = parcel.readString();
        bulletListItem.icon = (QuickPromotionDefinition.ImageParameters) C18O.A07(parcel, QuickPromotionDefinition.ImageParameters.class);
        bulletListItem.dark_icon = (QuickPromotionDefinition.ImageParameters) C18O.A07(parcel, QuickPromotionDefinition.ImageParameters.class);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bulletListItem;
    }

    public static QuickPromotionDefinition.SocialContext A09(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        QuickPromotionDefinition.SocialContext socialContext = new QuickPromotionDefinition.SocialContext();
        String string = parcel.readString();
        if (string == null) {
            throw AnonymousClass001.A0O();
        }
        socialContext.text = string;
        socialContext.friendIds = ImmutableList.copyOf((Collection) parcel.createStringArrayList());
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return socialContext;
    }

    public static QuickPromotionDefinitionsFetchResult A0A(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        QuickPromotionDefinitionsFetchResult quickPromotionDefinitionsFetchResult = new QuickPromotionDefinitionsFetchResult();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        quickPromotionDefinitionsFetchResult.quickPromotionDefinitions = arrayListA0t;
        parcel.readList(arrayListA0t, QuickPromotionDefinition.class.getClassLoader());
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return quickPromotionDefinitionsFetchResult;
    }

    public static GameAsyncShareExtras A0B(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        GameAsyncShareExtras gameAsyncShareExtras = new GameAsyncShareExtras(parcel);
        gameAsyncShareExtras.A01 = C0RG.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return gameAsyncShareExtras;
    }

    public static GameEntityShareExtras A0C(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        GameEntityShareExtras gameEntityShareExtras = new GameEntityShareExtras(parcel);
        gameEntityShareExtras.A00 = C0RG.A0C;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return gameEntityShareExtras;
    }

    public static GameScreenshotShareExtras A0D(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        GameScreenshotShareExtras gameScreenshotShareExtras = new GameScreenshotShareExtras(parcel);
        gameScreenshotShareExtras.A00 = C0RG.A0Y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return gameScreenshotShareExtras;
    }

    public static GamesContextPickerFilterParams A0E(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        GamesContextPickerFilterParams gamesContextPickerFilterParams = new GamesContextPickerFilterParams();
        Class cls = Integer.TYPE;
        gamesContextPickerFilterParams.A02 = (Integer) AbstractC93744aC.A0d(parcel, cls);
        gamesContextPickerFilterParams.A01 = (Integer) AbstractC93744aC.A0d(parcel, cls);
        LinkedList linkedListA11 = C18N.A11();
        parcel.readList(linkedListA11, ImmutableList.class.getClassLoader());
        gamesContextPickerFilterParams.A00 = ImmutableList.copyOf((Collection) linkedListA11);
        gamesContextPickerFilterParams.A03 = parcel.readString();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return gamesContextPickerFilterParams;
    }

    public static QuicksilverIntentExtras A0F(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        QuicksilverIntentExtras quicksilverIntentExtras = new QuicksilverIntentExtras();
        quicksilverIntentExtras.A0F = parcel.readString();
        quicksilverIntentExtras.A0M = parcel.readString();
        quicksilverIntentExtras.A01 = (MJ1) parcel.readSerializable();
        quicksilverIntentExtras.A08 = parcel.readString();
        quicksilverIntentExtras.A0K = parcel.readString();
        quicksilverIntentExtras.A02 = AbstractC44815L6u.A0Z(parcel.createStringArrayList());
        quicksilverIntentExtras.A0B = parcel.readString();
        quicksilverIntentExtras.A0G = parcel.readString();
        String string = parcel.readString();
        boolean z = true;
        quicksilverIntentExtras.A0R = string != null && (string.equals(ConstantsKt.CAMERA_ID_BACK) || string.equals("true"));
        quicksilverIntentExtras.A00 = parcel.readInt();
        String string2 = parcel.readString();
        quicksilverIntentExtras.A0T = string2 != null && (string2.equals(ConstantsKt.CAMERA_ID_BACK) || string2.equals("true"));
        quicksilverIntentExtras.A0P = AbstractC44815L6u.A1U(parcel);
        quicksilverIntentExtras.A0Q = AbstractC44815L6u.A1U(parcel);
        quicksilverIntentExtras.A0O = AbstractC44815L6u.A1U(parcel);
        quicksilverIntentExtras.A0N = AbstractC44815L6u.A1U(parcel);
        String string3 = parcel.readString();
        if (string3 == null || (!string3.equals(ConstantsKt.CAMERA_ID_BACK) && !string3.equals("true"))) {
            z = false;
        }
        quicksilverIntentExtras.A0S = z;
        quicksilverIntentExtras.A04 = parcel.readString();
        quicksilverIntentExtras.A05 = parcel.readString();
        quicksilverIntentExtras.A06 = parcel.readString();
        quicksilverIntentExtras.A09 = parcel.readString();
        quicksilverIntentExtras.A0J = parcel.readString();
        quicksilverIntentExtras.A0E = parcel.readString();
        quicksilverIntentExtras.A0D = parcel.readString();
        quicksilverIntentExtras.A0A = parcel.readString();
        quicksilverIntentExtras.A07 = parcel.readString();
        quicksilverIntentExtras.A03 = parcel.readString();
        quicksilverIntentExtras.A0C = parcel.readString();
        String string4 = parcel.readString();
        if (string4 == null) {
            string4 = "STANDARD";
        }
        quicksilverIntentExtras.A0I = string4;
        quicksilverIntentExtras.A0H = parcel.readString();
        quicksilverIntentExtras.A0L = parcel.readString();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return quicksilverIntentExtras;
    }

    public static Tag A0G(Parcel parcel) {
        Tag tag = new Tag();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        tag.A08 = arrayListA0t;
        tag.A0A = true;
        tag.A06 = parcel.readString();
        tag.A07 = parcel.readString();
        tag.A0B = AnonymousClass001.A1U(AbstractC93744aC.A0d(parcel, Boolean.class));
        tag.A09 = AnonymousClass001.A1U(AbstractC93744aC.A0d(parcel, Boolean.class));
        tag.A00 = parcel.readInt();
        parcel.readList(arrayListA0t, Tag.class.getClassLoader());
        tag.A05 = parcel.readString();
        tag.A03 = parcel.readString();
        tag.A02 = parcel.readString();
        tag.A04 = parcel.readString();
        tag.A0A = AnonymousClass001.A1U(AbstractC93744aC.A0d(parcel, Boolean.class));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C4GG it = ImmutableList.copyOf((Collection) tag.A08).iterator();
        while (it.hasNext()) {
            ((Tag) it.next()).A01 = tag;
        }
        return tag;
    }

    public static C44839L7x A0H(int i) {
        return new C44839L7x(i);
    }

    public static final Size A0I(Parcel parcel) {
        int iA01 = ECI.A01(parcel);
        int i = parcel.readInt();
        Size size = new Size();
        size.A01 = iA01;
        size.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return size;
    }

    public static ChallengeProvider A0J(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        ChallengeProvider challengeProvider = new ChallengeProvider();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        challengeProvider.A03 = arrayListA0t;
        parcel.readList(arrayListA0t, EnumC39886IwV.class.getClassLoader());
        Class cls = Integer.TYPE;
        challengeProvider.A00 = (Integer) AbstractC93744aC.A0d(parcel, cls);
        challengeProvider.A02 = (Integer) AbstractC93744aC.A0d(parcel, cls);
        challengeProvider.A01 = (Integer) AbstractC93744aC.A0d(parcel, cls);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return challengeProvider;
    }

    public static final ARDeliveryFaceTrackerModelsProvider A0K(Parcel parcel) {
        VersionedCapability versionedCapabilityValueOf = VersionedCapability.valueOf(AbstractC165627oS.A15(parcel));
        C24750yX.A0G(versionedCapabilityValueOf, 1);
        ARDeliveryFaceTrackerModelsProvider aRDeliveryFaceTrackerModelsProvider = new ARDeliveryFaceTrackerModelsProvider();
        aRDeliveryFaceTrackerModelsProvider.A00 = versionedCapabilityValueOf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return aRDeliveryFaceTrackerModelsProvider;
    }

    public static final FallingBackModelsProvider A0L(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        FaceTrackerModelsProvider faceTrackerModelsProvider = (FaceTrackerModelsProvider) C18O.A07(parcel, FallingBackModelsProvider.class);
        FaceTrackerModelsProvider faceTrackerModelsProvider2 = (FaceTrackerModelsProvider) C18O.A07(parcel, FallingBackModelsProvider.class);
        C18P.A1I(faceTrackerModelsProvider, faceTrackerModelsProvider2);
        FallingBackModelsProvider fallingBackModelsProvider = new FallingBackModelsProvider();
        fallingBackModelsProvider.A00 = faceTrackerModelsProvider;
        fallingBackModelsProvider.A01 = faceTrackerModelsProvider2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return fallingBackModelsProvider;
    }

    public static FbTrackerProvider A0M(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        FbTrackerProvider fbTrackerProvider = new FbTrackerProvider();
        fbTrackerProvider.A00 = "standalone";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return fbTrackerProvider;
    }

    public static ResolvedConsentTextsProvider A0N(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        EnumMap enumMap = new EnumMap(EnumC46583MGq.class);
        EnumC46583MGq enumC46583MGq = EnumC46583MGq.A09;
        AbstractC44814L6t.A17(parcel, enumC46583MGq, enumMap);
        EnumC46583MGq enumC46583MGq2 = EnumC46583MGq.A08;
        AbstractC44814L6t.A17(parcel, enumC46583MGq2, enumMap);
        EnumC46583MGq enumC46583MGq3 = EnumC46583MGq.A0B;
        AbstractC44814L6t.A17(parcel, enumC46583MGq3, enumMap);
        EnumC46583MGq enumC46583MGq4 = EnumC46583MGq.A0A;
        AbstractC44814L6t.A17(parcel, enumC46583MGq4, enumMap);
        EnumC46583MGq enumC46583MGq5 = EnumC46583MGq.A06;
        AbstractC44814L6t.A17(parcel, enumC46583MGq5, enumMap);
        EnumC46583MGq enumC46583MGq6 = EnumC46583MGq.A02;
        AbstractC44814L6t.A17(parcel, enumC46583MGq6, enumMap);
        EnumC46583MGq enumC46583MGq7 = EnumC46583MGq.A03;
        AbstractC44814L6t.A17(parcel, enumC46583MGq7, enumMap);
        EnumC46583MGq enumC46583MGq8 = EnumC46583MGq.A04;
        AbstractC44814L6t.A17(parcel, enumC46583MGq8, enumMap);
        EnumC46583MGq enumC46583MGq9 = EnumC46583MGq.A07;
        AbstractC44814L6t.A17(parcel, enumC46583MGq9, enumMap);
        EnumC46583MGq enumC46583MGq10 = EnumC46583MGq.A05;
        AbstractC44814L6t.A17(parcel, enumC46583MGq10, enumMap);
        EnumC46583MGq enumC46583MGq11 = EnumC46583MGq.A0I;
        AbstractC44814L6t.A17(parcel, enumC46583MGq11, enumMap);
        EnumC46583MGq enumC46583MGq12 = EnumC46583MGq.A0C;
        AbstractC44814L6t.A17(parcel, enumC46583MGq12, enumMap);
        EnumC46583MGq enumC46583MGq13 = EnumC46583MGq.A0F;
        AbstractC44814L6t.A17(parcel, enumC46583MGq13, enumMap);
        EnumC46583MGq enumC46583MGq14 = EnumC46583MGq.A0D;
        AbstractC44814L6t.A17(parcel, enumC46583MGq14, enumMap);
        EnumC46583MGq enumC46583MGq15 = EnumC46583MGq.A0E;
        AbstractC44814L6t.A17(parcel, enumC46583MGq15, enumMap);
        EnumC46583MGq enumC46583MGq16 = EnumC46583MGq.A0H;
        AbstractC44814L6t.A17(parcel, enumC46583MGq16, enumMap);
        EnumC46583MGq enumC46583MGq17 = EnumC46583MGq.A0G;
        AbstractC44814L6t.A17(parcel, enumC46583MGq17, enumMap);
        C40242J6f c40242J6f = new C40242J6f();
        c40242J6f.A07 = AbstractC47381MhC.A00(enumC46583MGq, enumMap);
        c40242J6f.A06 = AbstractC47381MhC.A00(enumC46583MGq2, enumMap);
        c40242J6f.A09 = AbstractC47381MhC.A00(enumC46583MGq3, enumMap);
        c40242J6f.A08 = AbstractC47381MhC.A00(enumC46583MGq4, enumMap);
        c40242J6f.A04 = AbstractC47381MhC.A00(enumC46583MGq5, enumMap);
        c40242J6f.A00 = AbstractC47381MhC.A00(enumC46583MGq6, enumMap);
        c40242J6f.A01 = AbstractC47381MhC.A00(enumC46583MGq7, enumMap);
        c40242J6f.A02 = AbstractC47381MhC.A00(enumC46583MGq8, enumMap);
        c40242J6f.A05 = AbstractC47381MhC.A00(enumC46583MGq9, enumMap);
        c40242J6f.A03 = AbstractC47381MhC.A00(enumC46583MGq10, enumMap);
        c40242J6f.A0G = AbstractC47381MhC.A00(enumC46583MGq11, enumMap);
        c40242J6f.A0A = AbstractC47381MhC.A00(enumC46583MGq12, enumMap);
        c40242J6f.A0D = AbstractC47381MhC.A00(enumC46583MGq13, enumMap);
        c40242J6f.A0B = AbstractC47381MhC.A00(enumC46583MGq14, enumMap);
        c40242J6f.A0C = AbstractC47381MhC.A00(enumC46583MGq15, enumMap);
        c40242J6f.A0F = AbstractC47381MhC.A00(enumC46583MGq16, enumMap);
        c40242J6f.A0E = AbstractC47381MhC.A00(enumC46583MGq17, enumMap);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ResolvedConsentTextsProvider resolvedConsentTextsProvider = new ResolvedConsentTextsProvider();
        resolvedConsentTextsProvider.A00 = c40242J6f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return resolvedConsentTextsProvider;
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Integer num;
        EnumC46629MIl enumC46629MIlValueOf;
        MGU mguValueOf;
        Parcelable xMDSSelfieCaptureUi;
        switch (this.f2648$t) {
            case 0:
                C24750yX.A0G(parcel, 0);
                xMDSSelfieCaptureUi = new NoteWithUserInfo((Note) Note.CREATOR.createFromParcel(parcel), (User) C18O.A07(parcel, NoteWithUserInfo.class));
                break;
            case 1:
                xMDSSelfieCaptureUi = new Reaction(AbstractC165627oS.A15(parcel), parcel.readInt());
                break;
            case 2:
                xMDSSelfieCaptureUi = new MentionData(AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readInt());
                break;
            case 3:
                xMDSSelfieCaptureUi = new NoteViewerDataModel(EnumC131656Hr.valueOf(AbstractC165627oS.A15(parcel)), parcel.readInt() == 0 ? null : EnumC56827SXp.valueOf(parcel.readString()), (NavigationTrigger) C18O.A07(parcel, NoteViewerDataModel.class), EnumC51172Oe.valueOf(parcel.readString()), parcel.readInt(), C18P.A1S(parcel));
                break;
            case 4:
                xMDSSelfieCaptureUi = A00(parcel);
                break;
            case 5:
                C24750yX.A0G(parcel, 0);
                xMDSSelfieCaptureUi = new LyricsEntry(parcel.readLong(), parcel.readLong(), parcel.readString());
                break;
            case 6:
                C24750yX.A0G(parcel, 0);
                xMDSSelfieCaptureUi = new MusicData(parcel.readInt() == 0 ? null : C18O.A0a(parcel), parcel.readInt() != 0 ? C18O.A0a(parcel) : null, ECJ.A0c(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readLong(), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel));
                break;
            case 7:
                xMDSSelfieCaptureUi = A01(parcel);
                break;
            case 8:
                xMDSSelfieCaptureUi = A02(parcel);
                break;
            case 9:
                xMDSSelfieCaptureUi = new NotePresentationDecoration(EnumC32444FKl.valueOf(AbstractC165627oS.A15(parcel)), EnumC32445FKm.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : AbstractC44811L6q.A0R(parcel), parcel.readInt() == 0 ? null : AbstractC44811L6q.A0R(parcel), parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel), parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat());
                break;
            case 10:
                xMDSSelfieCaptureUi = NotesAudienceControlType.valueOf(AbstractC165627oS.A15(parcel));
                break;
            case 11:
                xMDSSelfieCaptureUi = NotesAudienceListType.valueOf(AbstractC165627oS.A15(parcel));
                break;
            case 12:
                xMDSSelfieCaptureUi = new NuxStatus(parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel), AbstractC165627oS.A15(parcel), C18P.A1S(parcel));
                break;
            case 13:
                xMDSSelfieCaptureUi = new PrivacyOptionsResult(parcel);
                break;
            case 14:
                xMDSSelfieCaptureUi = A03(parcel);
                break;
            case 15:
                xMDSSelfieCaptureUi = A04(parcel);
                break;
            case 16:
                xMDSSelfieCaptureUi = A05(parcel);
                break;
            case 17:
                C24750yX.A0G(parcel, 0);
                String string = parcel.readString();
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                boolean zA1S = C18P.A1S(parcel);
                boolean zA1S2 = C18P.A1S(parcel);
                boolean zA1S3 = C18P.A1S(parcel);
                boolean zA1S4 = C18P.A1S(parcel);
                MGU mguValueOf2 = MGU.valueOf(parcel.readString());
                Pej pejValueOf = Pej.valueOf(parcel.readString());
                MGV mgvValueOf = parcel.readInt() == 0 ? null : MGV.valueOf(parcel.readString());
                ImmutableList immutableListA00 = AbstractC47336MgO.A00(parcel);
                ImmutableList immutableListA002 = AbstractC47336MgO.A00(parcel);
                UAFPrivacyImage uAFPrivacyImage = (UAFPrivacyImage) (parcel.readInt() == 0 ? null : UAFPrivacyImage.CREATOR.createFromParcel(parcel));
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                parcel.readStringList(arrayListA0t);
                ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    C24750yX.A0G(strA0h, 0);
                    try {
                        mguValueOf = MGU.valueOf(strA0h);
                    } catch (IllegalArgumentException unused) {
                        mguValueOf = MGU.A06;
                    }
                    arrayListA1R.add(mguValueOf);
                }
                xMDSSelfieCaptureUi = new UAFPrivacyOption(uAFPrivacyImage, pejValueOf, mguValueOf2, (UAFPrivacyRowInput) (parcel.readInt() != 0 ? UAFPrivacyRowInput.CREATOR.createFromParcel(parcel) : null), mgvValueOf, immutableListA00, immutableListA002, C18N.A0d(arrayListA1R), string, string2, string3, string4, string5, string6, string7, string8, zA1S, zA1S2, zA1S3, zA1S4);
                break;
            case 18:
                Object objCreateFromParcel = ECI.A01(parcel) == 0 ? null : UAFPrivacyRowInputTargetingFields.CREATOR.createFromParcel(parcel);
                ImmutableList immutableListA0R = AbstractC44813L6s.A0R(parcel);
                List<String> listA0y = AbstractC22356AkH.A0y(immutableListA0R);
                parcel.readStringList(listA0y);
                xMDSSelfieCaptureUi = new UAFPrivacyRowInput(MGT.valueOf(parcel.readString()), (UAFPrivacyRowInputTargetingFields) objCreateFromParcel, MG7.valueOf(parcel.readString()), immutableListA0R, C18N.A0d(listA0y));
                break;
            case 19:
                xMDSSelfieCaptureUi = A06(parcel);
                break;
            case 20:
                xMDSSelfieCaptureUi = new RegisterPushTokenNoUserParams(parcel);
                break;
            case 21:
                xMDSSelfieCaptureUi = new RegisterPushTokenResult(parcel);
                break;
            case 22:
                xMDSSelfieCaptureUi = new UnregisterPushTokenParams(parcel);
                break;
            case 23:
                C24750yX.A0G(parcel, 0);
                xMDSSelfieCaptureUi = new RegisterPushTokenParams(parcel);
                break;
            case 24:
                C24750yX.A0G(parcel, 0);
                boolean z = parcel.readInt() == 1;
                String string9 = parcel.readString();
                if (string9 == null) {
                    string9 = "";
                }
                String string10 = parcel.readString();
                if (string10 == null) {
                    string10 = "";
                }
                String string11 = parcel.readString();
                xMDSSelfieCaptureUi = new ZRParams(z, string9, string10, string11 != null ? string11 : "");
                break;
            case 25:
                xMDSSelfieCaptureUi = new SendInviteMethod$Params(parcel);
                break;
            case 26:
                xMDSSelfieCaptureUi = A07(parcel);
                break;
            case 27:
                xMDSSelfieCaptureUi = A08(parcel);
                break;
            case 28:
                xMDSSelfieCaptureUi = A09(parcel);
                break;
            case 29:
                xMDSSelfieCaptureUi = A0A(parcel);
                break;
            case 30:
                xMDSSelfieCaptureUi = A0B(parcel);
                break;
            case 31:
                xMDSSelfieCaptureUi = A0C(parcel);
                break;
            case 32:
                xMDSSelfieCaptureUi = A0D(parcel);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                xMDSSelfieCaptureUi = A0E(parcel);
                break;
            case 34:
                C24750yX.A0G(parcel, 0);
                InstantGameImageShareMedia instantGameImageShareMedia = new InstantGameImageShareMedia();
                String string12 = parcel.readString();
                if (string12 == null) {
                    string12 = "";
                }
                instantGameImageShareMedia.A00 = string12;
                xMDSSelfieCaptureUi = instantGameImageShareMedia;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C24750yX.A0G(parcel, 0);
                InstantGameVideoShareMedia instantGameVideoShareMedia = new InstantGameVideoShareMedia();
                String string13 = parcel.readString();
                xMDSSelfieCaptureUi = instantGameVideoShareMedia;
                if (string13 != null) {
                    instantGameVideoShareMedia.A00 = C0C4.A04(string13);
                    xMDSSelfieCaptureUi = instantGameVideoShareMedia;
                    break;
                }
                break;
            case 36:
                C24750yX.A0G(parcel, 0);
                xMDSSelfieCaptureUi = new CloudGamingGredosVirtualGamepad(parcel);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C24750yX.A0G(parcel, 0);
                CloudGamingSupportedFeature cloudGamingSupportedFeature = new CloudGamingSupportedFeature();
                try {
                    String string14 = parcel.readString();
                    if (string14 == null) {
                        string14 = "";
                    }
                    enumC46629MIlValueOf = EnumC46629MIl.valueOf(string14);
                } catch (IllegalArgumentException e) {
                    AbstractC19000nL.A04("CloudGamingSupportedFeature", "Failed to parse GraphQLCloudGamingSupportedFeature from parcel", e);
                    enumC46629MIlValueOf = null;
                }
                cloudGamingSupportedFeature.A00 = enumC46629MIlValueOf;
                xMDSSelfieCaptureUi = cloudGamingSupportedFeature;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                xMDSSelfieCaptureUi = A0F(parcel);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C24750yX.A0G(parcel, 0);
                QuicksilverWebViewParams quicksilverWebViewParams = new QuicksilverWebViewParams();
                quicksilverWebViewParams.A08 = parcel.readString();
                ArrayList arrayListA0p = C18O.A0p(parcel, String.class);
                if (!(arrayListA0p instanceof List)) {
                    arrayListA0p = null;
                }
                quicksilverWebViewParams.A0D = arrayListA0p;
                ArrayList arrayListA0p2 = C18O.A0p(parcel, String.class);
                if (!(arrayListA0p2 instanceof List)) {
                    arrayListA0p2 = null;
                }
                quicksilverWebViewParams.A0E = arrayListA0p2;
                ArrayList arrayListA0p3 = C18O.A0p(parcel, String.class);
                quicksilverWebViewParams.A0C = arrayListA0p3 instanceof List ? arrayListA0p3 : null;
                quicksilverWebViewParams.A09 = parcel.readString();
                quicksilverWebViewParams.A0J = AnonymousClass001.A1P(parcel.readInt(), 1);
                quicksilverWebViewParams.A03 = parcel.readString();
                quicksilverWebViewParams.A02 = parcel.readString();
                quicksilverWebViewParams.A04 = parcel.readString();
                quicksilverWebViewParams.A05 = parcel.readString();
                quicksilverWebViewParams.A00 = parcel.readInt();
                quicksilverWebViewParams.A0F = C18P.A1T(parcel);
                quicksilverWebViewParams.A0K = C18P.A1T(parcel);
                quicksilverWebViewParams.A0I = C18P.A1T(parcel);
                quicksilverWebViewParams.A0H = C18P.A1T(parcel);
                quicksilverWebViewParams.A01 = parcel.readString();
                quicksilverWebViewParams.A06 = parcel.readString();
                quicksilverWebViewParams.A07 = parcel.readString();
                quicksilverWebViewParams.A0A = parcel.readString();
                quicksilverWebViewParams.A0B = parcel.readString();
                quicksilverWebViewParams.A0G = ECI.A1Z(parcel);
                xMDSSelfieCaptureUi = quicksilverWebViewParams;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                xMDSSelfieCaptureUi = new DialogConfig(parcel);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                xMDSSelfieCaptureUi = new DialogStateData(parcel);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                xMDSSelfieCaptureUi = A0G(parcel);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                xMDSSelfieCaptureUi = new Range(parcel);
                break;
            case 44:
                xMDSSelfieCaptureUi = new CallSurfaceLoggingParams(parcel);
                break;
            case 45:
                xMDSSelfieCaptureUi = new LinkLogMetadata(parcel);
                break;
            case 46:
                xMDSSelfieCaptureUi = new RoomsJoinOptions(parcel);
                break;
            case 47:
                xMDSSelfieCaptureUi = new RtcCallStartParams(parcel);
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C24750yX.A0G(parcel, 0);
                xMDSSelfieCaptureUi = new RtcCallVideoOptions(C18P.A1S(parcel), C18P.A1S(parcel));
                break;
            case 49:
                xMDSSelfieCaptureUi = new WebrtcUiHandlerListenerParams(parcel);
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                C24750yX.A0G(parcel, 0);
                ThreadKey threadKey = (ThreadKey) C18O.A07(parcel, CallLog.class);
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                long j = parcel.readLong();
                long j2 = parcel.readLong();
                String string17 = parcel.readString();
                if (string17.equals("INCOMING")) {
                    num = C0RG.A00;
                } else if (string17.equals("OUTGOING")) {
                    num = C0RG.A01;
                } else {
                    if (!string17.equals("MISSED")) {
                        throw AnonymousClass001.A0L(string17);
                    }
                    num = C0RG.A0C;
                }
                xMDSSelfieCaptureUi = new CallLog(threadKey, num, string15, string16, parcel.readString(), parcel.readString(), parcel.createStringArrayList(), j, j2, AnonymousClass001.A1N(parcel.readInt()), parcel.readInt() != 0);
                break;
            case 51:
                xMDSSelfieCaptureUi = new UpdateSavedStateParams(parcel);
                break;
            case 52:
                xMDSSelfieCaptureUi = new SearchTypeaheadSuggestionKeys(parcel);
                break;
            case 53:
                xMDSSelfieCaptureUi = new GraphSearchKeywordDirectNavResult(parcel);
                break;
            case 54:
                xMDSSelfieCaptureUi = new GraphSearchKeywordDisambiguationInfo(parcel);
                break;
            case 55:
                xMDSSelfieCaptureUi = new GraphSearchKeywordDisambiguationResult(parcel);
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                xMDSSelfieCaptureUi = new GraphSearchKeywordHighConfidenceResult(parcel);
                break;
            case 57:
                xMDSSelfieCaptureUi = new GraphSearchKeywordStructuredInfo(parcel);
                break;
            case 58:
                xMDSSelfieCaptureUi = new SearchKeywordResultIcon(parcel);
                break;
            case 59:
                xMDSSelfieCaptureUi = new SearchKeywordStructuredBadgeInfo(parcel);
                break;
            case 60:
                xMDSSelfieCaptureUi = new SearchKeywordStructuredText(parcel);
                break;
            case 61:
                xMDSSelfieCaptureUi = new SecuredActionChallengeData(parcel);
                break;
            case 62:
                SecuredActionAssetUriFetchMethod$Result securedActionAssetUriFetchMethod$Result = new SecuredActionAssetUriFetchMethod$Result();
                Map mapA0w = AnonymousClass001.A0w();
                securedActionAssetUriFetchMethod$Result.A00 = mapA0w;
                parcel.readMap(mapA0w, Map.class.getClassLoader());
                xMDSSelfieCaptureUi = securedActionAssetUriFetchMethod$Result;
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                xMDSSelfieCaptureUi = new SecuredActionValidateChallengeParams(parcel);
                break;
            case 64:
                xMDSSelfieCaptureUi = new ComposerAppAttribution(parcel);
                break;
            case 65:
                xMDSSelfieCaptureUi = new LinksPreview(parcel);
                break;
            case 66:
                xMDSSelfieCaptureUi = new LinksPreview.Media(parcel);
                break;
            case 67:
                xMDSSelfieCaptureUi = new LinksPreview.MisinformationAction(parcel);
                break;
            case 68:
                xMDSSelfieCaptureUi = new LinksPreview.MisinformationData(parcel);
                break;
            case 69:
                xMDSSelfieCaptureUi = new OpenGraphShareItemData(parcel);
                break;
            case 70:
                xMDSSelfieCaptureUi = new ShareItem(parcel);
                break;
            case 71:
                xMDSSelfieCaptureUi = new LinksPreviewParams(parcel);
                break;
            case 72:
                xMDSSelfieCaptureUi = new DialogTexts(AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                break;
            case 73:
                C24750yX.A0G(parcel, 0);
                Parcelable.Creator creator = Size.CREATOR;
                xMDSSelfieCaptureUi = new FixedSizes((Size) creator.createFromParcel(parcel), (Size) creator.createFromParcel(parcel), C18P.A1S(parcel));
                break;
            case 74:
                xMDSSelfieCaptureUi = A0I(parcel);
                break;
            case 75:
                C24750yX.A0G(parcel, 0);
                DefaultEvidenceRecorderProvider defaultEvidenceRecorderProvider = new DefaultEvidenceRecorderProvider();
                defaultEvidenceRecorderProvider.A04 = parcel.readString();
                defaultEvidenceRecorderProvider.A01 = parcel.readLong();
                defaultEvidenceRecorderProvider.A05 = parcel.readString();
                parcel.readStringList(defaultEvidenceRecorderProvider.A06);
                defaultEvidenceRecorderProvider.A00 = parcel.readInt();
                defaultEvidenceRecorderProvider.A03 = AbstractC22359AkK.A0u(parcel, 3);
                defaultEvidenceRecorderProvider.A02 = (RectF) C18O.A07(parcel, RectF.class);
                xMDSSelfieCaptureUi = defaultEvidenceRecorderProvider;
                break;
            case 76:
                xMDSSelfieCaptureUi = new SelfieEvidence(parcel);
                break;
            case 77:
                xMDSSelfieCaptureUi = A0J(parcel);
                break;
            case 78:
                ECH.A1B(parcel);
                xMDSSelfieCaptureUi = new FbVoltronAndNmlModulesDownloader();
                break;
            case 79:
                ECH.A1B(parcel);
                xMDSSelfieCaptureUi = new DefaultIdCaptureExperimentConfigProvider();
                break;
            case 80:
                ECH.A1B(parcel);
                xMDSSelfieCaptureUi = new DefaultSelfieCaptureExperimentConfigProvider();
                break;
            case 81:
                xMDSSelfieCaptureUi = A0K(parcel);
                break;
            case 82:
                xMDSSelfieCaptureUi = A0L(parcel);
                break;
            case 83:
                xMDSSelfieCaptureUi = A0M(parcel);
                break;
            case 84:
                ECH.A1B(parcel);
                xMDSSelfieCaptureUi = new GraphApiFaceTrackerModelsProvider();
                break;
            case 85:
                C24750yX.A0G(parcel, 0);
                xMDSSelfieCaptureUi = new FbCardScannerExperimentConfig(parcel.readInt(), parcel.readFloat(), C18P.A1S(parcel));
                break;
            case 86:
                C24750yX.A0G(parcel, 0);
                C0249x2b6f93b6 c0249x2b6f93b6 = new C0249x2b6f93b6();
                c0249x2b6f93b6.A00 = (FbCardScannerExperimentConfig) C18O.A07(parcel, FbCardScannerExperimentConfig.class);
                xMDSSelfieCaptureUi = c0249x2b6f93b6;
                break;
            case 87:
                xMDSSelfieCaptureUi = new IdCaptureConfig(parcel);
                break;
            case 88:
                xMDSSelfieCaptureUi = new SelfieCaptureConfig(parcel);
                break;
            case 89:
                ECH.A1B(parcel);
                xMDSSelfieCaptureUi = new DefaultResourcesProvider();
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                ECH.A1B(parcel);
                xMDSSelfieCaptureUi = new XMDSResourcesProvider();
                break;
            case 91:
                ECH.A1B(parcel);
                xMDSSelfieCaptureUi = new StringNoOverrideFactory();
                break;
            case 92:
                ECH.A1B(parcel);
                xMDSSelfieCaptureUi = new DefaultIdCaptureUi();
                break;
            case 93:
                ECH.A1B(parcel);
                xMDSSelfieCaptureUi = new DefaultSelfieCaptureUi();
                break;
            case 94:
                ECH.A1B(parcel);
                xMDSSelfieCaptureUi = new FbCreditCardUi();
                break;
            case 95:
                ECH.A1B(parcel);
                xMDSSelfieCaptureUi = new XMDSIdCaptureUi();
                break;
            case 96:
                ECH.A1B(parcel);
                xMDSSelfieCaptureUi = new XMDSSelfieCaptureUi();
                break;
            case 97:
                xMDSSelfieCaptureUi = A0N(parcel);
                break;
            case 98:
                xMDSSelfieCaptureUi = new PanoBounds(parcel);
                break;
            case 99:
                xMDSSelfieCaptureUi = new SphericalPhotoData(parcel);
                break;
            default:
                return null;
        }
        synchronized (AnonymousClass085.A00) {
        }
        return xMDSSelfieCaptureUi;
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f2648$t) {
            case 0:
                return new NoteWithUserInfo[i];
            case 1:
                return new Reaction[i];
            case 2:
                return new MentionData[i];
            case 3:
                return new NoteViewerDataModel[i];
            case 4:
                return new ParcelableNoteWithUserListWrapper[i];
            case 5:
                return new LyricsEntry[i];
            case 6:
                return new MusicData[i];
            case 7:
                return new MessengerNoteMentionNotification[i];
            case 8:
                return new MessengerNoteReactionNotification[i];
            case 9:
                return new NotePresentationDecoration[i];
            case 10:
                return new NotesAudienceControlType[i];
            case 11:
                return new NotesAudienceListType[i];
            case 12:
                return new NuxStatus[i];
            case 13:
                return new PrivacyOptionsResult[i];
            case 14:
                return new SelectablePrivacyData[i];
            case 15:
                return new UAFPrivacyAudienceMember[i];
            case 16:
                return new UAFPrivacyImage[i];
            case 17:
                return new UAFPrivacyOption[i];
            case 18:
                return new UAFPrivacyRowInput[i];
            case 19:
                return new UAFPrivacyRowInputTargetingFields[i];
            case 20:
                return new RegisterPushTokenNoUserParams[i];
            case 21:
                return new RegisterPushTokenResult[i];
            case 22:
                return new UnregisterPushTokenParams[i];
            case 23:
                return new RegisterPushTokenParams[i];
            case 24:
                return new ZRParams[i];
            case 25:
                return new SendInviteMethod$Params[i];
            case 26:
                return new QuickPromotionDefinition.Animation[i];
            case 27:
                return new QuickPromotionDefinition.BulletListItem[i];
            case 28:
                return new QuickPromotionDefinition.SocialContext[i];
            case 29:
                return new QuickPromotionDefinitionsFetchResult[i];
            case 30:
                return new GameAsyncShareExtras[i];
            case 31:
                return new GameEntityShareExtras[i];
            case 32:
                return new GameScreenshotShareExtras[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new GamesContextPickerFilterParams[i];
            case 34:
                return new InstantGameImageShareMedia[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new InstantGameVideoShareMedia[i];
            case 36:
                return new CloudGamingGredosVirtualGamepad[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new CloudGamingSupportedFeature[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new QuicksilverIntentExtras[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new QuicksilverWebViewParams[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new DialogConfig[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new DialogStateData[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new Tag[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new Range[i];
            case 44:
                return new CallSurfaceLoggingParams[i];
            case 45:
                return new LinkLogMetadata[i];
            case 46:
                return new RoomsJoinOptions[i];
            case 47:
                return new RtcCallStartParams[i];
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new RtcCallVideoOptions[i];
            case 49:
                return new WebrtcUiHandlerListenerParams[i];
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new CallLog[i];
            case 51:
                return new UpdateSavedStateParams[i];
            case 52:
                return new SearchTypeaheadSuggestionKeys[i];
            case 53:
                return new GraphSearchKeywordDirectNavResult[i];
            case 54:
                return new GraphSearchKeywordDisambiguationInfo[i];
            case 55:
                return new GraphSearchKeywordDisambiguationResult[i];
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return new GraphSearchKeywordHighConfidenceResult[i];
            case 57:
                return new GraphSearchKeywordStructuredInfo[i];
            case 58:
                return new SearchKeywordResultIcon[i];
            case 59:
                return new SearchKeywordStructuredBadgeInfo[i];
            case 60:
                return new SearchKeywordStructuredText[i];
            case 61:
                return new SecuredActionChallengeData[i];
            case 62:
                return new SecuredActionAssetUriFetchMethod$Result[i];
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return new SecuredActionValidateChallengeParams[i];
            case 64:
                return new ComposerAppAttribution[i];
            case 65:
                return new LinksPreview[i];
            case 66:
                return new LinksPreview.Media[i];
            case 67:
                return new LinksPreview.MisinformationAction[i];
            case 68:
                return new LinksPreview.MisinformationData[i];
            case 69:
                return new OpenGraphShareItemData[i];
            case 70:
                return new ShareItem[i];
            case 71:
                return new LinksPreviewParams[i];
            case 72:
                return new DialogTexts[i];
            case 73:
                return new FixedSizes[i];
            case 74:
                return new Size[i];
            case 75:
                return new DefaultEvidenceRecorderProvider[i];
            case 76:
                return new SelfieEvidence[i];
            case 77:
                return new ChallengeProvider[i];
            case 78:
                return new FbVoltronAndNmlModulesDownloader[i];
            case 79:
                return new DefaultIdCaptureExperimentConfigProvider[i];
            case 80:
                return new DefaultSelfieCaptureExperimentConfigProvider[i];
            case 81:
                return new ARDeliveryFaceTrackerModelsProvider[i];
            case 82:
                return new FallingBackModelsProvider[i];
            case 83:
                return new FbTrackerProvider[i];
            case 84:
                return new GraphApiFaceTrackerModelsProvider[i];
            case 85:
                return new FbCardScannerExperimentConfig[i];
            case 86:
                return new C0249x2b6f93b6[i];
            case 87:
                return new IdCaptureConfig[i];
            case 88:
                return new SelfieCaptureConfig[i];
            case 89:
                return new DefaultResourcesProvider[i];
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new XMDSResourcesProvider[i];
            case 91:
                return new StringNoOverrideFactory[i];
            case 92:
                return new DefaultIdCaptureUi[i];
            case 93:
                return new DefaultSelfieCaptureUi[i];
            case 94:
                return new FbCreditCardUi[i];
            case 95:
                return new XMDSIdCaptureUi[i];
            case 96:
                return new XMDSSelfieCaptureUi[i];
            case 97:
                return new ResolvedConsentTextsProvider[i];
            case 98:
                return new PanoBounds[i];
            case 99:
                return new SphericalPhotoData[i];
            default:
                return C18N.A1Z();
        }
    }
}
