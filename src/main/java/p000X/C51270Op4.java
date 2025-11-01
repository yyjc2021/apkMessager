package p000X;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.facebook.camerarollprocessor.model.EulerAngle;
import com.facebook.camerarollprocessor.model.Face;
import com.facebook.camerarollprocessor.model.FaceBox;
import com.facebook.camerarollprocessor.model.ImageInfo;
import com.facebook.camerarollprocessor.model.Location;
import com.facebook.camerarollprocessor.model.MediaFeatureData;
import com.facebook.camerarollprocessor.model.XRayConcept;
import com.facebook.checkpoint.CheckpointMetadata;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.common.gcmcompat.OneoffTask;
import com.facebook.common.locale.Country;
import com.facebook.composer.camera.logging.InspirationLoggingInfo;
import com.facebook.composer.focuspoint.model.ComposerFocusPoint;
import com.facebook.composer.media.AiComposerMediaAttachmentData;
import com.facebook.composer.media.ComposerMedia;
import com.facebook.composer.media.ComposerMediaLinkedReelMetaData;
import com.facebook.composer.media.ComposerMediaMetaAiImagineMetaData;
import com.facebook.composer.media.ComposerMediaOverlayData;
import com.facebook.composer.mediaeffect.model.ComposerMediaTemplate;
import com.facebook.composer.mediaeffect.model.ComposerMediaTemplateGroup;
import com.facebook.composer.mediaeffect.model.ComposerSparkARData;
import com.facebook.composer.mediaeffect.model.CreativeFactoryEditingData;
import com.facebook.composer.minutiae.model.MinutiaeObject;
import com.facebook.composer.publish.errordetails.ErrorDetails;
import com.facebook.composer.stories.camerarollinspiration.logging.model.CameraRollInspirationLoggerModel;
import com.facebook.composer.stories.camerarollinspiration.mediaprovider.model.CollageLoggingInfo;
import com.facebook.composer.stories.camerarollinspiration.suggestions.model.InspirationRMSClip;
import com.facebook.composer.stories.camerarollinspiration.suggestions.model.InspirationSuggestionSelectionModel;
import com.facebook.composer.stories.camerarollinspiration.suggestions.model.PrivacyTextWithEntitiesData;
import com.facebook.composer.stories.camerarollinspiration.suggestions.model.PrivacyTextWithEntitiesImageData;
import com.facebook.composer.stories.camerarollinspiration.suggestions.model.StoryViewerCardCtaEntryPointData;
import com.facebook.composer.stories.camerarollinspiration.suggestions.model.StoryViewerCardEntryPointData;
import com.facebook.composer.stories.camerarollinspiration.suggestions.model.SuggestionMemoryLoggingInfo;
import com.facebook.composer.stories.camerarollinspiration.suggestions.model.SuggestionModel;
import com.facebook.composer.stories.camerarollinspiration.tryit.models.TryItSurfaceContext;
import com.facebook.contacts.graphql.Contact;
import com.facebook.contacts.graphql.ContactPhone;
import com.facebook.contacts.interfaces.model.ContactsUploadState;
import com.facebook.contacts.interfaces.model.ContactsUploadVisibility;
import com.facebook.contacts.model.PhonebookAddress;
import com.facebook.contacts.model.PhonebookContact;
import com.facebook.contacts.model.PhonebookContactField;
import com.facebook.contacts.model.PhonebookContactMetadata;
import com.facebook.contacts.model.PhonebookEmailAddress;
import com.facebook.contacts.model.PhonebookEvent;
import com.facebook.contacts.model.PhonebookInstantMessaging;
import com.facebook.contacts.model.PhonebookNickname;
import com.facebook.contacts.model.PhonebookOrganization;
import com.facebook.contacts.model.PhonebookPhoneNumber;
import com.facebook.contacts.model.PhonebookRelation;
import com.facebook.contacts.model.PhonebookWebsite;
import com.facebook.contacts.model.PhonebookWhatsappProfile;
import com.facebook.contacts.picker.SingleTapActionConfig;
import com.facebook.contacts.protocol.push.ContactsMessengerUserMap;
import com.facebook.contacts.server.AddContactParams;
import com.facebook.contacts.server.AddContactResult;
import com.facebook.contacts.server.DeleteContactParams;
import com.facebook.contacts.server.FetchAllContactsParams;
import com.facebook.contacts.server.FetchAllContactsResult;
import com.facebook.contacts.server.FetchContactsParams;
import com.facebook.contacts.server.FetchDeltaContactsParams;
import com.facebook.contacts.server.FetchDeltaContactsResult;
import com.facebook.contacts.server.FetchPaymentEligibleContactsParams;
import com.facebook.contacts.server.UpdateContactIsMessengerUserParams;
import com.facebook.contacts.server.UploadBulkContactChange;
import com.facebook.contacts.server.UploadContactsResult;
import com.facebook.contacts.server.UploadFriendFinderContactsParams;
import com.facebook.contacts.server.UploadFriendFinderContactsResult;
import com.facebook.crossposting.contentcompatibility.model.CrossPostingMetadata;
import com.facebook.crossposting.ipc.CxpDownstreamUseXpostMetadata;
import com.facebook.crossposting.ipc.ShareToInstagramDestinationModel;
import com.facebook.dialtone.common.DialtoneExtraStatusData;
import com.facebook.drawingview.model.DrawLine;
import com.facebook.drawingview.model.DrawPoint;
import com.facebook.drawingview.model.DrawQuad;
import com.facebook.drawingview.model.Stroke;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.events.story.ipc.EventsInspirationConfiguration;
import com.facebook.exoplayer.ipc.VideoPlayerServiceEvent;
import com.facebook.exoplayer.ipc.VpsCacheErrorEvent;
import com.facebook.exoplayer.ipc.VpsManifestParseErrorEvent;
import com.facebook.exoplayer.ipc.VpsPrefetchCacheEvictEvent;
import com.facebook.exoplayer.ipc.VpsPrefetchStartEvent;
import com.facebook.exoplayer.ipc.VpsVideoCacheDatabaseFullEvent;
import com.facebook.expression.effect.interactive.metadata.InteractiveEffectMetadata;
import com.facebook.expression.effect.profilecard.api.EffectProfileCardParams;
import com.facebook.facecast.broadcast.analytics.model.FacecastBroadcastAnalyticsBasicData;
import com.facebook.facedetection.model.TagDescriptor;
import com.facebook.fbavatar.CdsEditorParams;
import com.facebook.fbavatar.logging.AvatarScubaLoggerParams;
import com.facebook.fbavatar.navigation.NavigationParams;
import com.facebook.fblibraries.fblogin.InstagramSSOSessionInfo;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.fbshorts.sharesheet.coverphotoselector.model.CoverPhotoSelectionResultDataModel;
import com.facebook.fbshorts.sharesheet.createreelfromvod.model.ComposerCreateReelFromVodData;
import com.facebook.fbshorts.sharesheet.tagtopics.model.FbShareSheetSubTopicModel;
import com.facebook.feedplugins.groups.privateshare.PrivateGroupContentShareResult;
import com.facebook.fos.headersv2.fb4aorca.HeadersV2ConfigurationRequestParams;
import com.facebook.friends.methods.BlockUserMethod$Params;
import com.facebook.goodwill.ipc.GoodwillInspirationComposerLoggingParams;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.graphql.error.GraphQLError;
import com.facebook.graphql.executor.cachekey.JsonPathValue;
import com.facebook.graphql.model.GraphQLStoryAttachment;
import com.facebook.graphql.model.GraphQLTextWithEntities;
import com.facebook.graphql.model.SponsoredImpression;
import com.facebook.graphql.modelutil.parcel.ModelParcelHelper$LazyHolder;
import com.facebook.graphql.modelutil.parcel.TreeParcelable;
import com.facebook.groups.share.api.config.GroupInspirationConfiguration;
import com.facebook.growth.model.Birthday;
import com.facebook.growth.model.Contactpoint;
import com.facebook.growth.model.ContactpointType;
import com.facebook.growth.model.DeviceOwnerData;
import com.facebook.growth.model.FullName;
import com.facebook.inspiration.analytics.mediaaccuracy.model.MediaAccuracyMediaTranscodeParams;
import com.facebook.inspiration.contextualmetadata.model.InspirationContextualFeatureInfo;
import com.facebook.inspiration.emp.model.EMPModel;
import com.facebook.inspiration.model.InspirationGenAIMediaUploadInfo;
import com.facebook.inspiration.model.InspirationMultiCaptureState;
import com.facebook.ipc.composer.model.ComposerAffiliateLinksData;
import com.facebook.ipc.composer.model.ComposerCreatorStorefrontData;
import com.facebook.ipc.composer.model.ComposerExternalAudioUsageData;
import com.facebook.ipc.composer.model.ComposerTaggedUser;
import com.facebook.ipc.composer.model.ComposerVideoPollData;
import com.facebook.ipc.composer.model.ExternalSongOverlayInfo;
import com.facebook.ipc.inspiration.model.InspirationEditingData;
import com.facebook.ipc.inspiration.model.InspirationMediaState;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.photos.creativeediting.model.CreativeEditingData;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.video.creativeediting.model.VideoCreativeEditingData;
import com.facebook.videocodec.effects.model.MotionEffectGLConfig;
import com.facebook.videocodec.effects.persistence.common.PersistedGLRenderer;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.enums.EnumEntries;
import redex.C$StoreFenceHelper;

/* renamed from: X.Op4 */
/* loaded from: classes10.dex */
public final class C51270Op4 implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f3090$t;

    public C51270Op4(int i) {
        this.f3090$t = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:2086:0x1ab5 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:2115:0x1c4e A[DONT_GENERATE] */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Object objA00;
        PrivateGroupContentShareResult privateGroupContentShareResult;
        Integer num;
        ImmutableList immutableListCopyOf;
        Parcelable graphQLError;
        GoodwillInspirationComposerLoggingParams goodwillInspirationComposerLoggingParams;
        switch (this.f3090$t) {
            case 0:
                EulerAngle eulerAngle = new EulerAngle();
                AbstractC22353AkE.A1T(eulerAngle);
                eulerAngle.A00 = parcel.readFloat();
                eulerAngle.A01 = parcel.readFloat();
                eulerAngle.A02 = parcel.readFloat();
                goodwillInspirationComposerLoggingParams = eulerAngle;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                return graphQLError;
            case 1:
                Face face = new Face();
                AbstractC22353AkE.A1T(face);
                face.A00 = parcel.readFloat();
                face.A01 = parcel.readFloat();
                face.A02 = parcel.readFloat();
                goodwillInspirationComposerLoggingParams = face;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 2:
                FaceBox faceBox = new FaceBox();
                AbstractC22353AkE.A1T(faceBox);
                faceBox.A00 = parcel.readFloat();
                faceBox.A01 = parcel.readFloat();
                faceBox.A02 = parcel.readFloat();
                faceBox.A03 = parcel.readFloat();
                goodwillInspirationComposerLoggingParams = faceBox;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 3:
                ImageInfo imageInfo = new ImageInfo();
                AbstractC22353AkE.A1T(imageInfo);
                imageInfo.A00 = parcel.readFloat();
                imageInfo.A01 = parcel.readFloat();
                imageInfo.A02 = parcel.readFloat();
                goodwillInspirationComposerLoggingParams = imageInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 4:
                Location location = new Location();
                if (ECI.A03(parcel, location) == 0) {
                    location.A02 = null;
                } else {
                    location.A02 = parcel.readString();
                }
                location.A00 = parcel.readDouble();
                location.A03 = parcel.readInt() != 0 ? parcel.readString() : null;
                location.A01 = parcel.readDouble();
                location.A04 = C18P.A0j(parcel);
                goodwillInspirationComposerLoggingParams = location;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 5:
                MediaFeatureData mediaFeatureData = new MediaFeatureData();
                ClassLoader classLoaderA0Q = C18O.A0Q(mediaFeatureData);
                ImmutableList immutableListCopyOf2 = null;
                if (parcel.readInt() == 0) {
                    mediaFeatureData.A02 = null;
                } else {
                    int i = parcel.readInt();
                    ArrayList arrayListA0u = AnonymousClass001.A0u(i);
                    for (int i2 = 0; i2 < i; i2++) {
                        AbstractC50866Og1.A15(parcel, arrayListA0u);
                    }
                    mediaFeatureData.A02 = ImmutableList.copyOf((Collection) arrayListA0u);
                }
                if (parcel.readInt() == 0) {
                    mediaFeatureData.A03 = null;
                } else {
                    int i3 = parcel.readInt();
                    ArrayList arrayListA0u2 = AnonymousClass001.A0u(i3);
                    int iA01 = 0;
                    while (iA01 < i3) {
                        iA01 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u2, iA01);
                    }
                    mediaFeatureData.A03 = ImmutableList.copyOf((Collection) arrayListA0u2);
                }
                if (parcel.readInt() == 0) {
                    mediaFeatureData.A00 = null;
                } else {
                    mediaFeatureData.A00 = (Location) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    mediaFeatureData.A0B = null;
                } else {
                    mediaFeatureData.A0B = AbstractC50866Og1.A0j(parcel);
                }
                if (parcel.readInt() == 0) {
                    mediaFeatureData.A04 = null;
                } else {
                    int i4 = parcel.readInt();
                    ArrayList arrayListA0u3 = AnonymousClass001.A0u(i4);
                    for (int i5 = 0; i5 < i4; i5++) {
                        AbstractC50866Og1.A15(parcel, arrayListA0u3);
                    }
                    mediaFeatureData.A04 = ImmutableList.copyOf((Collection) arrayListA0u3);
                }
                if (parcel.readInt() == 0) {
                    mediaFeatureData.A0C = null;
                } else {
                    mediaFeatureData.A0C = AbstractC50866Og1.A0j(parcel);
                }
                if (parcel.readInt() == 0) {
                    mediaFeatureData.A05 = null;
                } else {
                    int i6 = parcel.readInt();
                    ArrayList arrayListA0u4 = AnonymousClass001.A0u(i6);
                    for (int i7 = 0; i7 < i6; i7++) {
                        AbstractC50866Og1.A15(parcel, arrayListA0u4);
                    }
                    mediaFeatureData.A05 = ImmutableList.copyOf((Collection) arrayListA0u4);
                }
                if (parcel.readInt() == 0) {
                    mediaFeatureData.A06 = null;
                } else {
                    int i8 = parcel.readInt();
                    ArrayList arrayListA0u5 = AnonymousClass001.A0u(i8);
                    int iA012 = 0;
                    while (iA012 < i8) {
                        iA012 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u5, iA012);
                    }
                    mediaFeatureData.A06 = ImmutableList.copyOf((Collection) arrayListA0u5);
                }
                if (parcel.readInt() == 0) {
                    mediaFeatureData.A07 = null;
                } else {
                    int i9 = parcel.readInt();
                    ArrayList arrayListA0u6 = AnonymousClass001.A0u(i9);
                    int iA013 = 0;
                    while (iA013 < i9) {
                        iA013 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u6, iA013);
                    }
                    mediaFeatureData.A07 = ImmutableList.copyOf((Collection) arrayListA0u6);
                }
                if (parcel.readInt() == 0) {
                    mediaFeatureData.A0D = null;
                } else {
                    mediaFeatureData.A0D = AbstractC50866Og1.A0j(parcel);
                }
                if (parcel.readInt() == 0) {
                    mediaFeatureData.A0E = null;
                } else {
                    mediaFeatureData.A0E = AbstractC50866Og1.A0j(parcel);
                }
                if (parcel.readInt() == 0) {
                    mediaFeatureData.A08 = null;
                } else {
                    int i10 = parcel.readInt();
                    ArrayList arrayListA0u7 = AnonymousClass001.A0u(i10);
                    int iA014 = 0;
                    while (iA014 < i10) {
                        iA014 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u7, iA014);
                    }
                    mediaFeatureData.A08 = ImmutableList.copyOf((Collection) arrayListA0u7);
                }
                if (parcel.readInt() == 0) {
                    mediaFeatureData.A01 = null;
                } else {
                    mediaFeatureData.A01 = AbstractC50863Ofy.A0T(parcel);
                }
                if (parcel.readInt() == 0) {
                    mediaFeatureData.A09 = null;
                } else {
                    int i11 = parcel.readInt();
                    ArrayList arrayListA0u8 = AnonymousClass001.A0u(i11);
                    for (int i12 = 0; i12 < i11; i12++) {
                        AbstractC50866Og1.A15(parcel, arrayListA0u8);
                    }
                    mediaFeatureData.A09 = ImmutableList.copyOf((Collection) arrayListA0u8);
                }
                if (parcel.readInt() != 0) {
                    int i13 = parcel.readInt();
                    ArrayList arrayListA0u9 = AnonymousClass001.A0u(i13);
                    int iA015 = 0;
                    while (iA015 < i13) {
                        iA015 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u9, iA015);
                    }
                    immutableListCopyOf2 = ImmutableList.copyOf((Collection) arrayListA0u9);
                }
                mediaFeatureData.A0A = immutableListCopyOf2;
                HashSet hashSetA0x = AnonymousClass001.A0x();
                int i14 = parcel.readInt();
                for (int i15 = 0; i15 < i14; i15++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x);
                }
                mediaFeatureData.A0F = Collections.unmodifiableSet(hashSetA0x);
                goodwillInspirationComposerLoggingParams = mediaFeatureData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 6:
                XRayConcept xRayConcept = new XRayConcept();
                xRayConcept.A01 = ECI.A03(parcel, xRayConcept);
                xRayConcept.A02 = parcel.readString();
                xRayConcept.A00 = parcel.readFloat();
                goodwillInspirationComposerLoggingParams = xRayConcept;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 7:
                CheckpointMetadata checkpointMetadata = new CheckpointMetadata();
                checkpointMetadata.A00 = parcel.readString();
                checkpointMetadata.A01 = ECI.A1X(parcel);
                graphQLError = checkpointMetadata;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 8:
                OneoffTask oneoffTask = new OneoffTask();
                oneoffTask.A04 = parcel.readString();
                oneoffTask.A05 = parcel.readString();
                oneoffTask.A08 = AnonymousClass001.A1P(parcel.readInt(), 1);
                oneoffTask.A06 = C18P.A1T(parcel);
                oneoffTask.A00 = parcel.readInt();
                oneoffTask.A07 = ECI.A1Z(parcel);
                oneoffTask.A03 = parcel.readBundle(C18O.A0Q(oneoffTask));
                oneoffTask.A02 = parcel.readLong();
                oneoffTask.A01 = parcel.readLong();
                goodwillInspirationComposerLoggingParams = oneoffTask;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 9:
                objA00 = Country.A00(null, parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                return objA00;
            case 10:
                InspirationLoggingInfo inspirationLoggingInfo = new InspirationLoggingInfo();
                AbstractC22353AkE.A1T(inspirationLoggingInfo);
                inspirationLoggingInfo.A01 = ECJ.A0h(parcel);
                int i16 = parcel.readInt();
                ArrayList arrayListA0u10 = AnonymousClass001.A0u(i16);
                int iA02 = 0;
                while (iA02 < i16) {
                    iA02 = ECI.A02(parcel, InspirationMediaState.CREATOR, arrayListA0u10, iA02);
                }
                inspirationLoggingInfo.A00 = ImmutableList.copyOf((Collection) arrayListA0u10);
                goodwillInspirationComposerLoggingParams = inspirationLoggingInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 11:
                ComposerFocusPoint composerFocusPoint = new ComposerFocusPoint();
                if (ECI.A03(parcel, composerFocusPoint) == 0) {
                    composerFocusPoint.A00 = null;
                } else {
                    composerFocusPoint.A00 = AbstractC44811L6q.A0R(parcel);
                }
                composerFocusPoint.A01 = parcel.readInt() != 0 ? AbstractC44811L6q.A0R(parcel) : null;
                goodwillInspirationComposerLoggingParams = composerFocusPoint;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 12:
                AiComposerMediaAttachmentData aiComposerMediaAttachmentData = new AiComposerMediaAttachmentData();
                if (ECI.A03(parcel, aiComposerMediaAttachmentData) == 0) {
                    aiComposerMediaAttachmentData.A00 = null;
                } else {
                    aiComposerMediaAttachmentData.A00 = parcel.readString();
                }
                aiComposerMediaAttachmentData.A01 = parcel.readInt() != 0 ? parcel.readString() : null;
                aiComposerMediaAttachmentData.A02 = C18P.A0j(parcel);
                goodwillInspirationComposerLoggingParams = aiComposerMediaAttachmentData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 13:
                ComposerMedia composerMedia = new ComposerMedia();
                ClassLoader classLoaderA0Q2 = C18O.A0Q(composerMedia);
                if (parcel.readInt() == 0) {
                    composerMedia.A0X = null;
                } else {
                    composerMedia.A0X = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMedia.A0D = null;
                } else {
                    composerMedia.A0D = (ComposerAffiliateLinksData) ComposerAffiliateLinksData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerMedia.A03 = null;
                } else {
                    composerMedia.A03 = (AiComposerMediaAttachmentData) parcel.readParcelable(classLoaderA0Q2);
                }
                if (parcel.readInt() == 0) {
                    composerMedia.A0Y = null;
                } else {
                    composerMedia.A0Y = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMedia.A0V = null;
                } else {
                    composerMedia.A0V = Boolean.valueOf(C18P.A1T(parcel));
                }
                if (parcel.readInt() == 0) {
                    composerMedia.A0Z = null;
                } else {
                    composerMedia.A0Z = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMedia.A0a = null;
                } else {
                    composerMedia.A0a = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMedia.A08 = null;
                } else {
                    composerMedia.A08 = (GraphQLTextWithEntities) NQ3.A01(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerMedia.A0W = null;
                } else {
                    composerMedia.A0W = Boolean.valueOf(C18P.A1T(parcel));
                }
                int i17 = parcel.readInt();
                ArrayList arrayListA0u11 = AnonymousClass001.A0u(i17);
                int iA022 = 0;
                while (iA022 < i17) {
                    iA022 = ECI.A02(parcel, InspirationContextualFeatureInfo.CREATOR, arrayListA0u11, iA022);
                }
                composerMedia.A0N = ImmutableList.copyOf((Collection) arrayListA0u11);
                if (parcel.readInt() == 0) {
                    composerMedia.A0K = null;
                } else {
                    composerMedia.A0K = (CreativeEditingData) CreativeEditingData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerMedia.A07 = null;
                } else {
                    composerMedia.A07 = (CreativeFactoryEditingData) CreativeFactoryEditingData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerMedia.A0E = null;
                } else {
                    composerMedia.A0E = (ComposerCreatorStorefrontData) ComposerCreatorStorefrontData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerMedia.A0b = null;
                } else {
                    composerMedia.A0b = parcel.readString();
                }
                HashMap mapA0w = AnonymousClass001.A0w();
                int i18 = parcel.readInt();
                for (int i19 = 0; i19 < i18; i19++) {
                    AbstractC50866Og1.A16(parcel, mapA0w);
                }
                composerMedia.A0U = ImmutableMap.copyOf((Map) mapA0w);
                int i20 = parcel.readInt();
                ArrayList arrayListA0u12 = AnonymousClass001.A0u(i20);
                for (int i21 = 0; i21 < i20; i21++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u12);
                }
                composerMedia.A0O = ImmutableList.copyOf((Collection) arrayListA0u12);
                composerMedia.A0k = C18P.A1T(parcel);
                composerMedia.A0l = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    composerMedia.A0F = null;
                } else {
                    composerMedia.A0F = (ComposerExternalAudioUsageData) ComposerExternalAudioUsageData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerMedia.A02 = null;
                } else {
                    composerMedia.A02 = (ComposerFocusPoint) ComposerFocusPoint.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerMedia.A0B = null;
                } else {
                    composerMedia.A0B = (InspirationGenAIMediaUploadInfo) InspirationGenAIMediaUploadInfo.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerMedia.A0c = null;
                } else {
                    composerMedia.A0c = parcel.readString();
                }
                composerMedia.A00 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    composerMedia.A05 = null;
                } else {
                    composerMedia.A05 = (ComposerMediaMetaAiImagineMetaData) parcel.readParcelable(classLoaderA0Q2);
                }
                if (parcel.readInt() == 0) {
                    composerMedia.A0H = null;
                } else {
                    composerMedia.A0H = (InspirationEditingData) InspirationEditingData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerMedia.A01 = null;
                } else {
                    composerMedia.A01 = (InspirationLoggingInfo) InspirationLoggingInfo.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerMedia.A0I = null;
                } else {
                    composerMedia.A0I = (InspirationMediaState) InspirationMediaState.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerMedia.A0C = null;
                } else {
                    composerMedia.A0C = (InspirationMultiCaptureState) InspirationMultiCaptureState.CREATOR.createFromParcel(parcel);
                }
                composerMedia.A0m = C18P.A1T(parcel);
                composerMedia.A0n = C18P.A1T(parcel);
                composerMedia.A0o = ECI.A1Y(parcel);
                if (parcel.readInt() == 0) {
                    composerMedia.A0A = null;
                } else {
                    composerMedia.A0A = Pg8.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    composerMedia.A04 = null;
                } else {
                    composerMedia.A04 = (ComposerMediaLinkedReelMetaData) parcel.readParcelable(classLoaderA0Q2);
                }
                if (parcel.readInt() == 0) {
                    composerMedia.A0d = null;
                } else {
                    composerMedia.A0d = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMedia.A09 = null;
                } else {
                    composerMedia.A09 = (MediaAccuracyMediaTranscodeParams) MediaAccuracyMediaTranscodeParams.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerMedia.A0J = null;
                } else {
                    composerMedia.A0J = AbstractC50866Og1.A0T(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerMedia.A0e = null;
                } else {
                    composerMedia.A0e = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMedia.A06 = null;
                } else {
                    composerMedia.A06 = (ComposerMediaOverlayData) parcel.readParcelable(classLoaderA0Q2);
                }
                if (parcel.readInt() == 0) {
                    composerMedia.A0f = null;
                } else {
                    composerMedia.A0f = parcel.readString();
                }
                int i22 = parcel.readInt();
                ArrayList arrayListA0u13 = AnonymousClass001.A0u(i22);
                int iA023 = 0;
                while (iA023 < i22) {
                    iA023 = ECI.A02(parcel, InspirationEditingData.CREATOR, arrayListA0u13, iA023);
                }
                composerMedia.A0P = ImmutableList.copyOf((Collection) arrayListA0u13);
                if (parcel.readInt() == 0) {
                    composerMedia.A0g = null;
                } else {
                    composerMedia.A0g = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMedia.A0L = null;
                } else {
                    composerMedia.A0L = (SDY) NQ3.A01(parcel);
                }
                int i23 = parcel.readInt();
                ArrayList arrayListA0u14 = AnonymousClass001.A0u(i23);
                int iA024 = 0;
                while (iA024 < i23) {
                    iA024 = ECI.A02(parcel, ComposerTaggedUser.CREATOR, arrayListA0u14, iA024);
                }
                composerMedia.A0Q = ImmutableList.copyOf((Collection) arrayListA0u14);
                if (parcel.readInt() == 0) {
                    composerMedia.A0h = null;
                } else {
                    composerMedia.A0h = parcel.readString();
                }
                int i24 = parcel.readInt();
                ArrayList arrayListA0u15 = AnonymousClass001.A0u(i24);
                int iA025 = 0;
                while (iA025 < i24) {
                    iA025 = ECI.A02(parcel, InspirationEditingData.CREATOR, arrayListA0u15, iA025);
                }
                composerMedia.A0R = ImmutableList.copyOf((Collection) arrayListA0u15);
                int i25 = parcel.readInt();
                ArrayList arrayListA0u16 = AnonymousClass001.A0u(i25);
                for (int i26 = 0; i26 < i25; i26++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u16);
                }
                composerMedia.A0S = ImmutableList.copyOf((Collection) arrayListA0u16);
                if (parcel.readInt() == 0) {
                    composerMedia.A0M = null;
                } else {
                    composerMedia.A0M = (VideoCreativeEditingData) VideoCreativeEditingData.CREATOR.createFromParcel(parcel);
                }
                int i27 = parcel.readInt();
                ArrayList arrayListA0u17 = AnonymousClass001.A0u(i27);
                for (int i28 = 0; i28 < i27; i28++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u17);
                }
                composerMedia.A0T = ImmutableList.copyOf((Collection) arrayListA0u17);
                composerMedia.A0G = parcel.readInt() != 0 ? (ComposerVideoPollData) ComposerVideoPollData.CREATOR.createFromParcel(parcel) : null;
                composerMedia.A0i = parcel.readString();
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                int i29 = parcel.readInt();
                for (int i30 = 0; i30 < i29; i30++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x2);
                }
                composerMedia.A0j = Collections.unmodifiableSet(hashSetA0x2);
                goodwillInspirationComposerLoggingParams = composerMedia;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 14:
                ComposerMediaLinkedReelMetaData composerMediaLinkedReelMetaData = new ComposerMediaLinkedReelMetaData();
                if (ECI.A03(parcel, composerMediaLinkedReelMetaData) == 0) {
                    composerMediaLinkedReelMetaData.A02 = null;
                } else {
                    composerMediaLinkedReelMetaData.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMediaLinkedReelMetaData.A00 = null;
                } else {
                    composerMediaLinkedReelMetaData.A00 = AbstractC50866Og1.A0T(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerMediaLinkedReelMetaData.A03 = null;
                } else {
                    composerMediaLinkedReelMetaData.A03 = parcel.readString();
                }
                composerMediaLinkedReelMetaData.A01 = parcel.readInt() != 0 ? (VideoCreativeEditingData) VideoCreativeEditingData.CREATOR.createFromParcel(parcel) : null;
                goodwillInspirationComposerLoggingParams = composerMediaLinkedReelMetaData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 15:
                ComposerMediaMetaAiImagineMetaData composerMediaMetaAiImagineMetaData = new ComposerMediaMetaAiImagineMetaData();
                if (ECI.A03(parcel, composerMediaMetaAiImagineMetaData) == 0) {
                    composerMediaMetaAiImagineMetaData.A02 = null;
                } else {
                    composerMediaMetaAiImagineMetaData.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMediaMetaAiImagineMetaData.A00 = null;
                } else {
                    composerMediaMetaAiImagineMetaData.A00 = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerMediaMetaAiImagineMetaData.A01 = null;
                } else {
                    composerMediaMetaAiImagineMetaData.A01 = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerMediaMetaAiImagineMetaData.A03 = null;
                } else {
                    composerMediaMetaAiImagineMetaData.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMediaMetaAiImagineMetaData.A04 = null;
                } else {
                    composerMediaMetaAiImagineMetaData.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMediaMetaAiImagineMetaData.A05 = null;
                } else {
                    composerMediaMetaAiImagineMetaData.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMediaMetaAiImagineMetaData.A06 = null;
                } else {
                    composerMediaMetaAiImagineMetaData.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMediaMetaAiImagineMetaData.A07 = null;
                } else {
                    composerMediaMetaAiImagineMetaData.A07 = parcel.readString();
                }
                composerMediaMetaAiImagineMetaData.A0A = ECI.A1X(parcel);
                composerMediaMetaAiImagineMetaData.A08 = parcel.readInt() != 0 ? parcel.readString() : null;
                composerMediaMetaAiImagineMetaData.A09 = C18P.A0j(parcel);
                goodwillInspirationComposerLoggingParams = composerMediaMetaAiImagineMetaData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 16:
                ComposerMediaOverlayData composerMediaOverlayData = new ComposerMediaOverlayData();
                composerMediaOverlayData.A00 = ECI.A03(parcel, composerMediaOverlayData) == 0 ? null : (ExternalSongOverlayInfo) ExternalSongOverlayInfo.CREATOR.createFromParcel(parcel);
                goodwillInspirationComposerLoggingParams = composerMediaOverlayData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 17:
                ComposerMediaTemplate composerMediaTemplate = new ComposerMediaTemplate();
                ClassLoader classLoaderA0Q3 = C18O.A0Q(composerMediaTemplate);
                composerMediaTemplate.A03 = parcel.readString();
                composerMediaTemplate.A0B = ECI.A1X(parcel);
                if (parcel.readInt() == 0) {
                    composerMediaTemplate.A02 = null;
                } else {
                    composerMediaTemplate.A02 = (ComposerSparkARData) parcel.readParcelable(classLoaderA0Q3);
                }
                if (parcel.readInt() == 0) {
                    composerMediaTemplate.A04 = null;
                } else {
                    composerMediaTemplate.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMediaTemplate.A05 = null;
                } else {
                    composerMediaTemplate.A05 = parcel.readString();
                }
                composerMediaTemplate.A00 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    composerMediaTemplate.A06 = null;
                } else {
                    composerMediaTemplate.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMediaTemplate.A07 = null;
                } else {
                    composerMediaTemplate.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMediaTemplate.A08 = null;
                } else {
                    composerMediaTemplate.A08 = parcel.readString();
                }
                composerMediaTemplate.A01 = parcel.readInt();
                composerMediaTemplate.A09 = parcel.readInt() != 0 ? parcel.readString() : null;
                composerMediaTemplate.A0A = C18P.A0j(parcel);
                goodwillInspirationComposerLoggingParams = composerMediaTemplate;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 18:
                ComposerMediaTemplateGroup composerMediaTemplateGroup = new ComposerMediaTemplateGroup();
                ClassLoader classLoaderA0Q4 = C18O.A0Q(composerMediaTemplateGroup);
                int i31 = parcel.readInt();
                ArrayList arrayListA0u18 = AnonymousClass001.A0u(i31);
                int iA016 = 0;
                while (iA016 < i31) {
                    iA016 = C18O.A01(parcel, classLoaderA0Q4, arrayListA0u18, iA016);
                }
                composerMediaTemplateGroup.A01 = ImmutableList.copyOf((Collection) arrayListA0u18);
                composerMediaTemplateGroup.A02 = parcel.readString();
                composerMediaTemplateGroup.A00 = parcel.readInt() == 0 ? null : PgZ.values()[parcel.readInt()];
                composerMediaTemplateGroup.A03 = parcel.readString();
                HashSet hashSetA0x3 = AnonymousClass001.A0x();
                int i32 = parcel.readInt();
                for (int i33 = 0; i33 < i32; i33++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x3);
                }
                composerMediaTemplateGroup.A04 = Collections.unmodifiableSet(hashSetA0x3);
                goodwillInspirationComposerLoggingParams = composerMediaTemplateGroup;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 19:
                ComposerSparkARData composerSparkARData = new ComposerSparkARData();
                AbstractC22353AkE.A1T(composerSparkARData);
                composerSparkARData.A01 = ImmutableList.copyOf((Collection) NQ3.A05(parcel));
                composerSparkARData.A00 = parcel.readInt() != 0 ? (C45703Lij) NQ3.A01(parcel) : null;
                composerSparkARData.A02 = C18P.A0j(parcel);
                goodwillInspirationComposerLoggingParams = composerSparkARData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 20:
                CreativeFactoryEditingData creativeFactoryEditingData = new CreativeFactoryEditingData();
                if (ECI.A03(parcel, creativeFactoryEditingData) == 0) {
                    creativeFactoryEditingData.A00 = null;
                } else {
                    creativeFactoryEditingData.A00 = PgZ.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    creativeFactoryEditingData.A05 = null;
                } else {
                    creativeFactoryEditingData.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    creativeFactoryEditingData.A06 = null;
                } else {
                    creativeFactoryEditingData.A06 = parcel.readString();
                }
                creativeFactoryEditingData.A04 = ImmutableList.copyOf((Collection) NQ3.A05(parcel));
                if (parcel.readInt() == 0) {
                    creativeFactoryEditingData.A07 = null;
                } else {
                    creativeFactoryEditingData.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    creativeFactoryEditingData.A02 = null;
                } else {
                    creativeFactoryEditingData.A02 = (MotionEffectGLConfig) MotionEffectGLConfig.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    creativeFactoryEditingData.A01 = null;
                } else {
                    creativeFactoryEditingData.A01 = AbstractC50866Og1.A0T(parcel);
                }
                creativeFactoryEditingData.A03 = parcel.readInt() != 0 ? (PersistedGLRenderer) PersistedGLRenderer.CREATOR.createFromParcel(parcel) : null;
                creativeFactoryEditingData.A08 = parcel.readString();
                HashSet hashSetA0x4 = AnonymousClass001.A0x();
                int i34 = parcel.readInt();
                for (int i35 = 0; i35 < i34; i35++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x4);
                }
                creativeFactoryEditingData.A09 = Collections.unmodifiableSet(hashSetA0x4);
                goodwillInspirationComposerLoggingParams = creativeFactoryEditingData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 21:
                MinutiaeObject minutiaeObject = new MinutiaeObject();
                if (ECI.A03(parcel, minutiaeObject) != 0) {
                    NQ3.A01(parcel);
                }
                if (parcel.readInt() == 0) {
                    minutiaeObject.A01 = null;
                } else {
                    minutiaeObject.A01 = (C45543Lff) NQ3.A01(parcel);
                }
                minutiaeObject.A05 = ECI.A1X(parcel);
                if (parcel.readInt() == 0) {
                    minutiaeObject.A03 = null;
                } else {
                    minutiaeObject.A03 = (GraphQLStoryAttachment) NQ3.A01(parcel);
                }
                if (parcel.readInt() == 0) {
                    minutiaeObject.A04 = null;
                } else {
                    minutiaeObject.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    minutiaeObject.A00 = null;
                } else {
                    minutiaeObject.A00 = (C31624Epn) NQ3.A01(parcel);
                }
                minutiaeObject.A02 = parcel.readInt() != 0 ? (C45544Lfg) NQ3.A01(parcel) : null;
                goodwillInspirationComposerLoggingParams = minutiaeObject;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 22:
                ErrorDetails errorDetails = new ErrorDetails();
                errorDetails.A00 = ECI.A03(parcel, errorDetails);
                if (parcel.readInt() == 0) {
                    errorDetails.A02 = null;
                } else {
                    errorDetails.A02 = AbstractC93744aC.A0W(parcel);
                }
                errorDetails.A0A = AnonymousClass001.A1P(parcel.readInt(), 1);
                if (parcel.readInt() == 0) {
                    errorDetails.A03 = null;
                } else {
                    errorDetails.A03 = C18O.A0a(parcel);
                }
                errorDetails.A0B = C18P.A1T(parcel);
                errorDetails.A0C = C18P.A1T(parcel);
                errorDetails.A0D = C18P.A1T(parcel);
                errorDetails.A0E = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    errorDetails.A01 = null;
                } else {
                    errorDetails.A01 = Boolean.valueOf(ECI.A1Z(parcel));
                }
                errorDetails.A04 = parcel.readString();
                if (parcel.readInt() == 0) {
                    errorDetails.A05 = null;
                } else {
                    errorDetails.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    errorDetails.A06 = null;
                } else {
                    errorDetails.A06 = parcel.readString();
                }
                errorDetails.A07 = parcel.readInt() != 0 ? parcel.readString() : null;
                errorDetails.A08 = parcel.readString();
                errorDetails.A09 = C18P.A0j(parcel);
                goodwillInspirationComposerLoggingParams = errorDetails;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 23:
                CameraRollInspirationLoggerModel cameraRollInspirationLoggerModel = new CameraRollInspirationLoggerModel();
                if (ECI.A03(parcel, cameraRollInspirationLoggerModel) == 0) {
                    cameraRollInspirationLoggerModel.A05 = null;
                } else {
                    cameraRollInspirationLoggerModel.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    cameraRollInspirationLoggerModel.A06 = null;
                } else {
                    cameraRollInspirationLoggerModel.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    cameraRollInspirationLoggerModel.A00 = null;
                } else {
                    cameraRollInspirationLoggerModel.A00 = PiX.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    cameraRollInspirationLoggerModel.A02 = null;
                } else {
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    int i36 = parcel.readInt();
                    for (int i37 = 0; i37 < i36; i37++) {
                        AbstractC50866Og1.A16(parcel, mapA0w2);
                    }
                    cameraRollInspirationLoggerModel.A02 = ImmutableMap.copyOf((Map) mapA0w2);
                }
                if (parcel.readInt() == 0) {
                    cameraRollInspirationLoggerModel.A07 = null;
                } else {
                    cameraRollInspirationLoggerModel.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    cameraRollInspirationLoggerModel.A03 = null;
                } else {
                    cameraRollInspirationLoggerModel.A03 = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    cameraRollInspirationLoggerModel.A04 = null;
                } else {
                    cameraRollInspirationLoggerModel.A04 = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    cameraRollInspirationLoggerModel.A08 = null;
                } else {
                    cameraRollInspirationLoggerModel.A08 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    cameraRollInspirationLoggerModel.A01 = null;
                } else {
                    cameraRollInspirationLoggerModel.A01 = Pf5.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    cameraRollInspirationLoggerModel.A09 = null;
                } else {
                    cameraRollInspirationLoggerModel.A09 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    cameraRollInspirationLoggerModel.A0A = null;
                } else {
                    cameraRollInspirationLoggerModel.A0A = parcel.readString();
                }
                cameraRollInspirationLoggerModel.A0B = parcel.readInt() != 0 ? parcel.readString() : null;
                cameraRollInspirationLoggerModel.A0C = C18P.A0j(parcel);
                goodwillInspirationComposerLoggingParams = cameraRollInspirationLoggerModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 24:
                CollageLoggingInfo collageLoggingInfo = new CollageLoggingInfo();
                collageLoggingInfo.A01 = ECI.A0x(parcel, collageLoggingInfo);
                int i38 = parcel.readInt();
                ArrayList arrayListA0u19 = AnonymousClass001.A0u(i38);
                int iA026 = 0;
                while (iA026 < i38) {
                    iA026 = ECI.A02(parcel, MediaData.CREATOR, arrayListA0u19, iA026);
                }
                collageLoggingInfo.A00 = ImmutableList.copyOf((Collection) arrayListA0u19);
                collageLoggingInfo.A02 = parcel.readString();
                collageLoggingInfo.A03 = parcel.readString();
                goodwillInspirationComposerLoggingParams = collageLoggingInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 25:
                InspirationRMSClip inspirationRMSClip = new InspirationRMSClip();
                inspirationRMSClip.A00 = ECI.A03(parcel, inspirationRMSClip);
                inspirationRMSClip.A02 = parcel.readInt() == 0 ? null : AbstractC50866Og1.A0T(parcel);
                inspirationRMSClip.A01 = parcel.readInt();
                HashSet hashSetA0x5 = AnonymousClass001.A0x();
                int i39 = parcel.readInt();
                for (int i40 = 0; i40 < i39; i40++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x5);
                }
                inspirationRMSClip.A03 = Collections.unmodifiableSet(hashSetA0x5);
                goodwillInspirationComposerLoggingParams = inspirationRMSClip;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 26:
                InspirationSuggestionSelectionModel inspirationSuggestionSelectionModel = new InspirationSuggestionSelectionModel();
                ClassLoader classLoaderA0Q5 = C18O.A0Q(inspirationSuggestionSelectionModel);
                if (parcel.readInt() == 0) {
                    inspirationSuggestionSelectionModel.A00 = null;
                } else {
                    inspirationSuggestionSelectionModel.A00 = (InspirationRMSClip) parcel.readParcelable(classLoaderA0Q5);
                }
                int i41 = parcel.readInt();
                ArrayList arrayListA0u20 = AnonymousClass001.A0u(i41);
                int iA017 = 0;
                while (iA017 < i41) {
                    iA017 = C18O.A01(parcel, classLoaderA0Q5, arrayListA0u20, iA017);
                }
                inspirationSuggestionSelectionModel.A02 = ImmutableList.copyOf((Collection) arrayListA0u20);
                inspirationSuggestionSelectionModel.A01 = parcel.readInt() != 0 ? (SuggestionModel) parcel.readParcelable(classLoaderA0Q5) : null;
                HashSet hashSetA0x6 = AnonymousClass001.A0x();
                int i42 = parcel.readInt();
                for (int i43 = 0; i43 < i42; i43++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x6);
                }
                inspirationSuggestionSelectionModel.A03 = Collections.unmodifiableSet(hashSetA0x6);
                goodwillInspirationComposerLoggingParams = inspirationSuggestionSelectionModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 27:
                PrivacyTextWithEntitiesData privacyTextWithEntitiesData = new PrivacyTextWithEntitiesData();
                ClassLoader classLoaderA0Q6 = C18O.A0Q(privacyTextWithEntitiesData);
                if (parcel.readInt() == 0) {
                    immutableListCopyOf = null;
                } else {
                    int i44 = parcel.readInt();
                    ArrayList arrayListA0u21 = AnonymousClass001.A0u(i44);
                    int iA018 = 0;
                    while (iA018 < i44) {
                        iA018 = C18O.A01(parcel, classLoaderA0Q6, arrayListA0u21, iA018);
                    }
                    immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0u21);
                }
                privacyTextWithEntitiesData.A02 = immutableListCopyOf;
                privacyTextWithEntitiesData.A03 = parcel.readString();
                privacyTextWithEntitiesData.A04 = parcel.readString();
                privacyTextWithEntitiesData.A00 = parcel.readInt();
                privacyTextWithEntitiesData.A01 = parcel.readInt();
                goodwillInspirationComposerLoggingParams = privacyTextWithEntitiesData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 28:
                PrivacyTextWithEntitiesImageData privacyTextWithEntitiesImageData = new PrivacyTextWithEntitiesImageData();
                if (ECI.A03(parcel, privacyTextWithEntitiesImageData) == 0) {
                    privacyTextWithEntitiesImageData.A01 = null;
                } else {
                    privacyTextWithEntitiesImageData.A01 = AbstractC93744aC.A0W(parcel);
                }
                privacyTextWithEntitiesImageData.A00 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    privacyTextWithEntitiesImageData.A02 = null;
                } else {
                    privacyTextWithEntitiesImageData.A02 = AbstractC93744aC.A0W(parcel);
                }
                privacyTextWithEntitiesImageData.A04 = parcel.readString();
                privacyTextWithEntitiesImageData.A03 = parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null;
                goodwillInspirationComposerLoggingParams = privacyTextWithEntitiesImageData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 29:
                StoryViewerCardCtaEntryPointData storyViewerCardCtaEntryPointData = new StoryViewerCardCtaEntryPointData();
                if (ECI.A03(parcel, storyViewerCardCtaEntryPointData) == 0) {
                    storyViewerCardCtaEntryPointData.A00 = null;
                } else {
                    storyViewerCardCtaEntryPointData.A00 = PgF.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    storyViewerCardCtaEntryPointData.A01 = null;
                } else {
                    storyViewerCardCtaEntryPointData.A01 = EnumC56757SUr.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    storyViewerCardCtaEntryPointData.A03 = null;
                } else {
                    storyViewerCardCtaEntryPointData.A03 = Pj7.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    storyViewerCardCtaEntryPointData.A04 = null;
                } else {
                    storyViewerCardCtaEntryPointData.A04 = parcel.readString();
                }
                storyViewerCardCtaEntryPointData.A02 = parcel.readInt() != 0 ? EnumC39959Ixg.values()[parcel.readInt()] : null;
                HashSet hashSetA0x7 = AnonymousClass001.A0x();
                int i45 = parcel.readInt();
                for (int i46 = 0; i46 < i45; i46++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x7);
                }
                storyViewerCardCtaEntryPointData.A05 = Collections.unmodifiableSet(hashSetA0x7);
                goodwillInspirationComposerLoggingParams = storyViewerCardCtaEntryPointData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 30:
                StoryViewerCardEntryPointData storyViewerCardEntryPointData = new StoryViewerCardEntryPointData();
                ClassLoader classLoaderA0Q7 = C18O.A0Q(storyViewerCardEntryPointData);
                if (parcel.readInt() == 0) {
                    storyViewerCardEntryPointData.A08 = null;
                } else {
                    storyViewerCardEntryPointData.A08 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    storyViewerCardEntryPointData.A00 = null;
                } else {
                    storyViewerCardEntryPointData.A00 = PgG.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    storyViewerCardEntryPointData.A05 = null;
                } else {
                    int i47 = parcel.readInt();
                    ArrayList arrayListA0u22 = AnonymousClass001.A0u(i47);
                    int iA019 = 0;
                    while (iA019 < i47) {
                        iA019 = C18O.A01(parcel, classLoaderA0Q7, arrayListA0u22, iA019);
                    }
                    storyViewerCardEntryPointData.A05 = ImmutableList.copyOf((Collection) arrayListA0u22);
                }
                if (parcel.readInt() == 0) {
                    storyViewerCardEntryPointData.A01 = null;
                } else {
                    storyViewerCardEntryPointData.A01 = EnumC39960Ixh.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    storyViewerCardEntryPointData.A09 = null;
                } else {
                    storyViewerCardEntryPointData.A09 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    storyViewerCardEntryPointData.A04 = null;
                } else {
                    storyViewerCardEntryPointData.A04 = (StoryViewerCardCtaEntryPointData) parcel.readParcelable(classLoaderA0Q7);
                }
                if (parcel.readInt() == 0) {
                    storyViewerCardEntryPointData.A0A = null;
                } else {
                    storyViewerCardEntryPointData.A0A = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    storyViewerCardEntryPointData.A03 = null;
                } else {
                    storyViewerCardEntryPointData.A03 = (PrivacyTextWithEntitiesData) parcel.readParcelable(classLoaderA0Q7);
                }
                if (parcel.readInt() == 0) {
                    storyViewerCardEntryPointData.A06 = null;
                } else {
                    storyViewerCardEntryPointData.A06 = Boolean.valueOf(C18P.A1T(parcel));
                }
                if (parcel.readInt() == 0) {
                    storyViewerCardEntryPointData.A07 = null;
                } else {
                    storyViewerCardEntryPointData.A07 = Boolean.valueOf(ECI.A1Z(parcel));
                }
                storyViewerCardEntryPointData.A02 = parcel.readInt() != 0 ? EnumC39960Ixh.values()[parcel.readInt()] : null;
                storyViewerCardEntryPointData.A0B = C18P.A0j(parcel);
                goodwillInspirationComposerLoggingParams = storyViewerCardEntryPointData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 31:
                SuggestionMemoryLoggingInfo suggestionMemoryLoggingInfo = new SuggestionMemoryLoggingInfo();
                suggestionMemoryLoggingInfo.A00 = ECI.A03(parcel, suggestionMemoryLoggingInfo) == 0 ? null : AbstractC93744aC.A0W(parcel);
                suggestionMemoryLoggingInfo.A01 = parcel.readString();
                suggestionMemoryLoggingInfo.A02 = parcel.readString();
                suggestionMemoryLoggingInfo.A03 = parcel.readString();
                suggestionMemoryLoggingInfo.A04 = parcel.readString();
                suggestionMemoryLoggingInfo.A05 = parcel.readString();
                goodwillInspirationComposerLoggingParams = suggestionMemoryLoggingInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 32:
                SuggestionModel suggestionModel = new SuggestionModel();
                ClassLoader classLoaderA0Q8 = C18O.A0Q(suggestionModel);
                if (parcel.readInt() == 0) {
                    suggestionModel.A01 = null;
                } else {
                    suggestionModel.A01 = (CollageLoggingInfo) CollageLoggingInfo.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    suggestionModel.A07 = null;
                } else {
                    suggestionModel.A07 = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    suggestionModel.A04 = null;
                } else {
                    suggestionModel.A04 = (EMPModel) EMPModel.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    suggestionModel.A00 = null;
                } else {
                    suggestionModel.A00 = Ph0.values()[parcel.readInt()];
                }
                suggestionModel.A0B = AnonymousClass001.A1P(parcel.readInt(), 1);
                int i48 = parcel.readInt();
                ArrayList arrayListA0u23 = AnonymousClass001.A0u(i48);
                int iA027 = 0;
                while (iA027 < i48) {
                    iA027 = ECI.A02(parcel, MediaData.CREATOR, arrayListA0u23, iA027);
                }
                suggestionModel.A05 = ImmutableList.copyOf((Collection) arrayListA0u23);
                if (parcel.readInt() == 0) {
                    suggestionModel.A08 = null;
                } else {
                    suggestionModel.A08 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    suggestionModel.A09 = null;
                } else {
                    suggestionModel.A09 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    suggestionModel.A06 = null;
                } else {
                    suggestionModel.A06 = Boolean.valueOf(ECI.A1Y(parcel));
                }
                if (parcel.readInt() == 0) {
                    suggestionModel.A02 = null;
                } else {
                    suggestionModel.A02 = (StoryViewerCardEntryPointData) parcel.readParcelable(classLoaderA0Q8);
                }
                suggestionModel.A03 = parcel.readInt() != 0 ? (SuggestionMemoryLoggingInfo) parcel.readParcelable(classLoaderA0Q8) : null;
                HashSet hashSetA0x8 = AnonymousClass001.A0x();
                int i49 = parcel.readInt();
                for (int i50 = 0; i50 < i49; i50++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x8);
                }
                suggestionModel.A0A = Collections.unmodifiableSet(hashSetA0x8);
                goodwillInspirationComposerLoggingParams = suggestionModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                TryItSurfaceContext tryItSurfaceContext = new TryItSurfaceContext();
                if (ECI.A03(parcel, tryItSurfaceContext) == 0) {
                    tryItSurfaceContext.A01 = null;
                } else {
                    tryItSurfaceContext.A01 = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    tryItSurfaceContext.A00 = null;
                } else {
                    tryItSurfaceContext.A00 = EnumC52249Pib.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    tryItSurfaceContext.A03 = null;
                } else {
                    tryItSurfaceContext.A03 = parcel.readString();
                }
                tryItSurfaceContext.A02 = parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null;
                tryItSurfaceContext.A04 = C18P.A0j(parcel);
                goodwillInspirationComposerLoggingParams = tryItSurfaceContext;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 34:
                ContactPhone contactPhone = new ContactPhone();
                contactPhone.mId = parcel.readString();
                contactPhone.mLabel = parcel.readString();
                contactPhone.mDisplayNumber = parcel.readString();
                contactPhone.mUniversalNumber = parcel.readString();
                contactPhone.mIsVerified = ECI.A1X(parcel);
                goodwillInspirationComposerLoggingParams = contactPhone;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                ContactsUploadState contactsUploadState = new ContactsUploadState();
                contactsUploadState.A03 = (EnumC46566MFt) Enum.valueOf(EnumC46566MFt.class, parcel.readString());
                contactsUploadState.A01 = parcel.readInt();
                contactsUploadState.A00 = parcel.readInt();
                contactsUploadState.A02 = parcel.readInt();
                contactsUploadState.A04 = (OperationResult) C18O.A07(parcel, OperationResult.class);
                contactsUploadState.A05 = (ServiceException) C18O.A07(parcel, ServiceException.class);
                goodwillInspirationComposerLoggingParams = contactsUploadState;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 36:
                objA00 = ((ContactsUploadVisibility[]) ContactsUploadVisibility.class.getEnumConstants())[parcel.readInt()];
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                PhonebookAddress phonebookAddress = new PhonebookAddress(parcel);
                phonebookAddress.A02 = parcel.readString();
                phonebookAddress.A07 = parcel.readString();
                phonebookAddress.A04 = parcel.readString();
                phonebookAddress.A03 = parcel.readString();
                phonebookAddress.A00 = parcel.readString();
                phonebookAddress.A06 = parcel.readString();
                phonebookAddress.A05 = parcel.readString();
                phonebookAddress.A01 = parcel.readString();
                goodwillInspirationComposerLoggingParams = phonebookAddress;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                PhonebookContact phonebookContact = new PhonebookContact();
                phonebookContact.A0B = parcel.readString();
                phonebookContact.A0C = parcel.readString();
                phonebookContact.A0E = parcel.readString();
                phonebookContact.A0D = parcel.readString();
                phonebookContact.A0J = parcel.readString();
                phonebookContact.A0F = parcel.readString();
                phonebookContact.A0K = parcel.readString();
                phonebookContact.A0H = parcel.readString();
                phonebookContact.A0I = parcel.readString();
                phonebookContact.A0G = parcel.readString();
                phonebookContact.A0M = C51T.A0L(parcel);
                phonebookContact.A0L = C51T.A0L(parcel);
                ArrayList arrayListA0p = C18O.A0p(parcel, PhonebookPhoneNumber.class);
                phonebookContact.A07 = arrayListA0p == null ? ImmutableList.m410of() : ImmutableList.copyOf((Collection) arrayListA0p);
                phonebookContact.A02 = AbstractC50865Og0.A0W(parcel, PhonebookEmailAddress.class);
                phonebookContact.A04 = AbstractC50865Og0.A0W(parcel, PhonebookInstantMessaging.class);
                phonebookContact.A05 = AbstractC50865Og0.A0W(parcel, PhonebookNickname.class);
                phonebookContact.A00 = AbstractC50865Og0.A0W(parcel, PhonebookAddress.class);
                phonebookContact.A09 = AbstractC50865Og0.A0W(parcel, PhonebookWebsite.class);
                phonebookContact.A08 = arrayListA0p == null ? ImmutableList.m410of() : ImmutableList.copyOf((Collection) C18O.A0p(parcel, PhonebookRelation.class));
                phonebookContact.A06 = AbstractC50865Og0.A0W(parcel, PhonebookOrganization.class);
                phonebookContact.A03 = AbstractC50865Og0.A0W(parcel, PhonebookEvent.class);
                phonebookContact.A01 = AbstractC50865Og0.A0W(parcel, PhonebookContactMetadata.class);
                phonebookContact.A0A = AbstractC50865Og0.A0W(parcel, PhonebookWhatsappProfile.class);
                goodwillInspirationComposerLoggingParams = phonebookContact;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                graphQLError = new PhonebookContactField(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                PhonebookContactMetadata phonebookContactMetadata = new PhonebookContactMetadata();
                phonebookContactMetadata.A02 = parcel.readString();
                phonebookContactMetadata.A00 = parcel.readInt();
                phonebookContactMetadata.A08 = C51T.A0L(parcel);
                phonebookContactMetadata.A01 = parcel.readLong();
                phonebookContactMetadata.A04 = C51T.A0L(parcel);
                phonebookContactMetadata.A05 = C51T.A0L(parcel);
                phonebookContactMetadata.A07 = C51T.A0L(parcel);
                phonebookContactMetadata.A06 = C51T.A0L(parcel);
                phonebookContactMetadata.A03 = parcel.readString();
                goodwillInspirationComposerLoggingParams = phonebookContactMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                PhonebookEmailAddress phonebookEmailAddress = new PhonebookEmailAddress(parcel);
                phonebookEmailAddress.A00 = parcel.readString();
                phonebookEmailAddress.A01 = parcel.readString();
                goodwillInspirationComposerLoggingParams = phonebookEmailAddress;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                PhonebookEvent phonebookEvent = new PhonebookEvent(parcel);
                phonebookEvent.A00 = parcel.readString();
                goodwillInspirationComposerLoggingParams = phonebookEvent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                PhonebookInstantMessaging phonebookInstantMessaging = new PhonebookInstantMessaging(parcel);
                phonebookInstantMessaging.A01 = parcel.readString();
                phonebookInstantMessaging.A02 = parcel.readString();
                phonebookInstantMessaging.A00 = parcel.readString();
                goodwillInspirationComposerLoggingParams = phonebookInstantMessaging;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 44:
                PhonebookNickname phonebookNickname = new PhonebookNickname(parcel);
                phonebookNickname.A00 = parcel.readString();
                goodwillInspirationComposerLoggingParams = phonebookNickname;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 45:
                PhonebookOrganization phonebookOrganization = new PhonebookOrganization(parcel);
                phonebookOrganization.A00 = parcel.readString();
                phonebookOrganization.A06 = parcel.readString();
                phonebookOrganization.A01 = parcel.readString();
                phonebookOrganization.A02 = parcel.readString();
                phonebookOrganization.A05 = parcel.readString();
                phonebookOrganization.A04 = parcel.readString();
                phonebookOrganization.A03 = parcel.readString();
                goodwillInspirationComposerLoggingParams = phonebookOrganization;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 46:
                PhonebookPhoneNumber phonebookPhoneNumber = new PhonebookPhoneNumber(parcel);
                phonebookPhoneNumber.A00 = parcel.readString();
                phonebookPhoneNumber.A01 = parcel.readString();
                goodwillInspirationComposerLoggingParams = phonebookPhoneNumber;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 47:
                PhonebookRelation phonebookRelation = new PhonebookRelation(parcel);
                phonebookRelation.A00 = parcel.readString();
                goodwillInspirationComposerLoggingParams = phonebookRelation;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                PhonebookWebsite phonebookWebsite = new PhonebookWebsite(parcel);
                phonebookWebsite.A00 = parcel.readString();
                goodwillInspirationComposerLoggingParams = phonebookWebsite;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 49:
                PhonebookWhatsappProfile phonebookWhatsappProfile = new PhonebookWhatsappProfile();
                phonebookWhatsappProfile.A01 = parcel.readString();
                phonebookWhatsappProfile.A00 = parcel.readString();
                goodwillInspirationComposerLoggingParams = phonebookWhatsappProfile;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                SingleTapActionConfig singleTapActionConfig = new SingleTapActionConfig();
                singleTapActionConfig.A01 = parcel.readString();
                singleTapActionConfig.A00 = parcel.readString();
                singleTapActionConfig.A02 = ECI.A1X(parcel);
                goodwillInspirationComposerLoggingParams = singleTapActionConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 51:
                ContactsMessengerUserMap contactsMessengerUserMap = new ContactsMessengerUserMap();
                contactsMessengerUserMap.A00 = ImmutableMap.copyOf((Map) parcel.readHashMap(ContactsMessengerUserMap.class.getClassLoader()));
                goodwillInspirationComposerLoggingParams = contactsMessengerUserMap;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 52:
                AddContactParams addContactParams = new AddContactParams();
                addContactParams.A03 = parcel.readString();
                addContactParams.A01 = parcel.readString();
                addContactParams.A02 = parcel.readString();
                addContactParams.A00 = parcel.readString();
                addContactParams.A04 = C51T.A0L(parcel);
                goodwillInspirationComposerLoggingParams = addContactParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 53:
                AddContactResult addContactResult = new AddContactResult();
                addContactResult.A00 = (Contact) C18O.A07(parcel, Contact.class);
                addContactResult.A01 = C51T.A0L(parcel);
                goodwillInspirationComposerLoggingParams = addContactResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 54:
                DeleteContactParams deleteContactParams = new DeleteContactParams();
                deleteContactParams.A00 = (Contact) C18O.A07(parcel, Contact.class);
                goodwillInspirationComposerLoggingParams = deleteContactParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 55:
                FetchAllContactsParams fetchAllContactsParams = new FetchAllContactsParams();
                fetchAllContactsParams.A00 = parcel.readInt();
                fetchAllContactsParams.A02 = parcel.readString();
                fetchAllContactsParams.A01 = parcel.readLong();
                goodwillInspirationComposerLoggingParams = fetchAllContactsParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                FetchAllContactsResult fetchAllContactsResult = new FetchAllContactsResult(parcel);
                fetchAllContactsResult.A00 = ECI.A0j(parcel, Contact.class);
                fetchAllContactsResult.A02 = parcel.readString();
                fetchAllContactsResult.A04 = ECI.A1X(parcel);
                fetchAllContactsResult.A01 = parcel.readString();
                fetchAllContactsResult.A03 = parcel.readString();
                goodwillInspirationComposerLoggingParams = fetchAllContactsResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 57:
                FetchContactsParams fetchContactsParams = new FetchContactsParams();
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                Preconditions.checkNotNull(arrayListCreateStringArrayList);
                fetchContactsParams.A00 = ImmutableSet.A08(arrayListCreateStringArrayList);
                goodwillInspirationComposerLoggingParams = fetchContactsParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 58:
                FetchDeltaContactsParams fetchDeltaContactsParams = new FetchDeltaContactsParams();
                fetchDeltaContactsParams.A00 = parcel.readInt();
                fetchDeltaContactsParams.A01 = parcel.readString();
                goodwillInspirationComposerLoggingParams = fetchDeltaContactsParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 59:
                FetchDeltaContactsResult fetchDeltaContactsResult = new FetchDeltaContactsResult(parcel);
                fetchDeltaContactsResult.A00 = ECI.A0j(parcel, Contact.class);
                fetchDeltaContactsResult.A01 = ImmutableList.copyOf((Collection) parcel.createStringArrayList());
                fetchDeltaContactsResult.A02 = parcel.readString();
                fetchDeltaContactsResult.A03 = ECI.A1X(parcel);
                goodwillInspirationComposerLoggingParams = fetchDeltaContactsResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 60:
                FetchPaymentEligibleContactsParams fetchPaymentEligibleContactsParams = new FetchPaymentEligibleContactsParams();
                fetchPaymentEligibleContactsParams.A01 = parcel.readString();
                fetchPaymentEligibleContactsParams.A00 = parcel.readInt();
                goodwillInspirationComposerLoggingParams = fetchPaymentEligibleContactsParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 61:
                UpdateContactIsMessengerUserParams updateContactIsMessengerUserParams = new UpdateContactIsMessengerUserParams();
                updateContactIsMessengerUserParams.A00 = parcel.readString();
                updateContactIsMessengerUserParams.A01 = C51T.A0L(parcel);
                goodwillInspirationComposerLoggingParams = updateContactIsMessengerUserParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 62:
                UploadBulkContactChange uploadBulkContactChange = new UploadBulkContactChange();
                uploadBulkContactChange.A02 = parcel.readString();
                uploadBulkContactChange.A00 = (PhonebookContact) C18O.A07(parcel, PhonebookContact.class);
                uploadBulkContactChange.A01 = (EnumC46551MFb) Enum.valueOf(EnumC46551MFb.class, parcel.readString());
                uploadBulkContactChange.A03 = parcel.readString();
                goodwillInspirationComposerLoggingParams = uploadBulkContactChange;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                UploadContactsResult uploadContactsResult = new UploadContactsResult();
                uploadContactsResult.A01 = parcel.readString();
                uploadContactsResult.A00 = ImmutableList.copyOf((Collection) parcel.createTypedArrayList(Contact.CREATOR));
                goodwillInspirationComposerLoggingParams = uploadContactsResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 64:
                UploadFriendFinderContactsParams uploadFriendFinderContactsParams = new UploadFriendFinderContactsParams();
                String string = parcel.readString();
                if (string.equals("CONTACT_IMPORTER")) {
                    num = C0RG.A00;
                } else if (string.equals(AbstractC44809L6o.A00(208))) {
                    num = C0RG.A01;
                } else {
                    if (!string.equals("QUICK_PROMOTION")) {
                        throw AnonymousClass001.A0L(string);
                    }
                    num = C0RG.A0C;
                }
                uploadFriendFinderContactsParams.A01 = num;
                uploadFriendFinderContactsParams.A03 = parcel.readString();
                uploadFriendFinderContactsParams.A00 = ECI.A0j(parcel, UploadBulkContactChange.class);
                uploadFriendFinderContactsParams.A04 = C51T.A0L(parcel);
                uploadFriendFinderContactsParams.A02 = parcel.readString();
                goodwillInspirationComposerLoggingParams = uploadFriendFinderContactsParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 65:
                UploadFriendFinderContactsResult uploadFriendFinderContactsResult = new UploadFriendFinderContactsResult();
                uploadFriendFinderContactsResult.A01 = parcel.readString();
                uploadFriendFinderContactsResult.A00 = (MHP) Enum.valueOf(MHP.class, parcel.readString());
                goodwillInspirationComposerLoggingParams = uploadFriendFinderContactsResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 66:
                CrossPostingMetadata crossPostingMetadata = new CrossPostingMetadata();
                if (ECI.A03(parcel, crossPostingMetadata) == 0) {
                    crossPostingMetadata.A01 = null;
                } else {
                    crossPostingMetadata.A01 = EnumC52223Pgm.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    crossPostingMetadata.A03 = null;
                } else {
                    crossPostingMetadata.A03 = PhS.values()[parcel.readInt()];
                }
                crossPostingMetadata.A05 = AbstractC93744aC.A0W(parcel);
                if (parcel.readInt() == 0) {
                    crossPostingMetadata.A00 = null;
                } else {
                    crossPostingMetadata.A00 = EnumC56808SWq.values()[parcel.readInt()];
                }
                crossPostingMetadata.A0A = AnonymousClass001.A1P(parcel.readInt(), 1);
                crossPostingMetadata.A0B = C18P.A1T(parcel);
                crossPostingMetadata.A0C = C18P.A1T(parcel);
                crossPostingMetadata.A0D = C18P.A1T(parcel);
                crossPostingMetadata.A0E = C18P.A1T(parcel);
                crossPostingMetadata.A0F = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    crossPostingMetadata.A06 = null;
                } else {
                    crossPostingMetadata.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    crossPostingMetadata.A02 = null;
                } else {
                    crossPostingMetadata.A02 = PgE.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    crossPostingMetadata.A04 = null;
                } else {
                    int i51 = parcel.readInt();
                    ArrayList arrayListA0u24 = AnonymousClass001.A0u(i51);
                    for (int i52 = 0; i52 < i51; i52++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u24);
                    }
                    crossPostingMetadata.A04 = ImmutableList.copyOf((Collection) arrayListA0u24);
                }
                crossPostingMetadata.A0G = ECI.A1Y(parcel);
                crossPostingMetadata.A07 = parcel.readInt() != 0 ? parcel.readString() : null;
                crossPostingMetadata.A08 = C18P.A0j(parcel);
                HashSet hashSetA0x9 = AnonymousClass001.A0x();
                int i53 = parcel.readInt();
                for (int i54 = 0; i54 < i53; i54++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x9);
                }
                crossPostingMetadata.A09 = Collections.unmodifiableSet(hashSetA0x9);
                goodwillInspirationComposerLoggingParams = crossPostingMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 67:
                int iA0110 = ECI.A01(parcel);
                EnumC46634MIq enumC46634MIqValueOf = EnumC46634MIq.valueOf(parcel.readString());
                C24750yX.A0G(enumC46634MIqValueOf, 2);
                CxpDownstreamUseXpostMetadata cxpDownstreamUseXpostMetadata = new CxpDownstreamUseXpostMetadata();
                cxpDownstreamUseXpostMetadata.xpostingFlow = iA0110;
                cxpDownstreamUseXpostMetadata.denyReason = enumC46634MIqValueOf;
                privateGroupContentShareResult = cxpDownstreamUseXpostMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                objA00 = privateGroupContentShareResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 68:
                ShareToInstagramDestinationModel shareToInstagramDestinationModel = new ShareToInstagramDestinationModel();
                if (ECI.A03(parcel, shareToInstagramDestinationModel) == 0) {
                    shareToInstagramDestinationModel.A00 = null;
                } else {
                    shareToInstagramDestinationModel.A00 = EnumC52223Pgm.values()[parcel.readInt()];
                }
                shareToInstagramDestinationModel.A05 = ECI.A1X(parcel);
                shareToInstagramDestinationModel.A02 = parcel.readString();
                shareToInstagramDestinationModel.A01 = parcel.readInt() != 0 ? PgE.values()[parcel.readInt()] : null;
                shareToInstagramDestinationModel.A03 = parcel.readString();
                shareToInstagramDestinationModel.A04 = parcel.readString();
                goodwillInspirationComposerLoggingParams = shareToInstagramDestinationModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 69:
                DialtoneExtraStatusData dialtoneExtraStatusData = new DialtoneExtraStatusData();
                dialtoneExtraStatusData.A03 = AnonymousClass001.A1N(parcel.readByte());
                dialtoneExtraStatusData.A04 = AbstractC93754aD.A1V(parcel);
                dialtoneExtraStatusData.A00 = AbstractC93754aD.A1V(parcel);
                dialtoneExtraStatusData.A02 = AbstractC93754aD.A1V(parcel);
                dialtoneExtraStatusData.A01 = parcel.readByte() != 0;
                graphQLError = dialtoneExtraStatusData;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 70:
                DrawLine drawLine = new DrawLine(parcel);
                drawLine.mPreviousX = parcel.readFloat();
                drawLine.mPreviousY = parcel.readFloat();
                graphQLError = drawLine;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 71:
                graphQLError = new DrawPoint(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 72:
                DrawQuad drawQuad = new DrawQuad(parcel);
                drawQuad.mPreviousX = parcel.readFloat();
                drawQuad.mPreviousY = parcel.readFloat();
                drawQuad.mControlX = parcel.readFloat();
                drawQuad.mControlY = parcel.readFloat();
                graphQLError = drawQuad;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 73:
                Stroke stroke = new Stroke();
                stroke.mIsCancelled = false;
                LinkedList linkedListA11 = C18N.A11();
                stroke.mDrawPoints = linkedListA11;
                parcel.readList(linkedListA11, DrawQuad.class.getClassLoader());
                graphQLError = stroke;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 74:
                EventsInspirationConfiguration eventsInspirationConfiguration = new EventsInspirationConfiguration();
                eventsInspirationConfiguration.A00 = ECI.A03(parcel, eventsInspirationConfiguration);
                if (parcel.readInt() == 0) {
                    eventsInspirationConfiguration.A02 = null;
                } else {
                    eventsInspirationConfiguration.A02 = parcel.readString();
                }
                eventsInspirationConfiguration.A01 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    eventsInspirationConfiguration.A03 = null;
                } else {
                    eventsInspirationConfiguration.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    eventsInspirationConfiguration.A04 = null;
                } else {
                    eventsInspirationConfiguration.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    eventsInspirationConfiguration.A05 = null;
                } else {
                    eventsInspirationConfiguration.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    eventsInspirationConfiguration.A06 = null;
                } else {
                    eventsInspirationConfiguration.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    eventsInspirationConfiguration.A07 = null;
                } else {
                    eventsInspirationConfiguration.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    eventsInspirationConfiguration.A08 = null;
                } else {
                    eventsInspirationConfiguration.A08 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    eventsInspirationConfiguration.A09 = null;
                } else {
                    eventsInspirationConfiguration.A09 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    eventsInspirationConfiguration.A0A = null;
                } else {
                    eventsInspirationConfiguration.A0A = parcel.readString();
                }
                eventsInspirationConfiguration.A0B = parcel.readInt() != 0 ? parcel.readString() : null;
                eventsInspirationConfiguration.A0C = C18P.A0j(parcel);
                eventsInspirationConfiguration.A0D = ECI.A1X(parcel);
                goodwillInspirationComposerLoggingParams = eventsInspirationConfiguration;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 75:
                C24750yX.A0G(parcel, 0);
                EnumEntries enumEntries = EnumC52203Pfl.A01;
                int i55 = parcel.readInt();
                SparseArray sparseArray = EnumC52203Pfl.A00;
                if (sparseArray.get(i55) == null) {
                    throw AnonymousClass001.A0L(AbstractC93724aA.A00(733));
                }
                Object obj = sparseArray.get(i55);
                C24750yX.A0C(obj);
                AbstractC52983Pwl abstractC52983Pwl = AbstractC52983Pwl.$redex_init_class;
                switch (((EnumC52203Pfl) obj).ordinal()) {
                    case 1:
                        VpsPrefetchCacheEvictEvent vpsPrefetchCacheEvictEvent = new VpsPrefetchCacheEvictEvent();
                        vpsPrefetchCacheEvictEvent.A00 = parcel.readString();
                        objA00 = vpsPrefetchCacheEvictEvent;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 2:
                    case 3:
                    case 4:
                    default:
                        throw AnonymousClass001.A0L("Unknown event type");
                    case 5:
                        VpsCacheErrorEvent vpsCacheErrorEvent = new VpsCacheErrorEvent();
                        vpsCacheErrorEvent.A02 = parcel.readString();
                        vpsCacheErrorEvent.A04 = parcel.readString();
                        vpsCacheErrorEvent.A03 = parcel.readString();
                        vpsCacheErrorEvent.A01 = parcel.readInt();
                        vpsCacheErrorEvent.A00 = parcel.readInt();
                        privateGroupContentShareResult = vpsCacheErrorEvent;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        objA00 = privateGroupContentShareResult;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 6:
                        VpsPrefetchStartEvent vpsPrefetchStartEvent = new VpsPrefetchStartEvent();
                        vpsPrefetchStartEvent.A00 = parcel.readString();
                        objA00 = vpsPrefetchStartEvent;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 7:
                        VpsVideoCacheDatabaseFullEvent vpsVideoCacheDatabaseFullEvent = new VpsVideoCacheDatabaseFullEvent();
                        vpsVideoCacheDatabaseFullEvent.A00 = parcel.readString();
                        privateGroupContentShareResult = vpsVideoCacheDatabaseFullEvent;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        objA00 = privateGroupContentShareResult;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 8:
                        VpsManifestParseErrorEvent vpsManifestParseErrorEvent = new VpsManifestParseErrorEvent();
                        vpsManifestParseErrorEvent.A01 = parcel.readString();
                        vpsManifestParseErrorEvent.A00 = (Exception) parcel.readSerializable();
                        objA00 = vpsManifestParseErrorEvent;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 9:
                        objA00 = null;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                }
            case 76:
                C24750yX.A0G(parcel, 0);
                InteractiveEffectMetadata interactiveEffectMetadata = new InteractiveEffectMetadata();
                String string2 = parcel.readString();
                C24750yX.A0F(string2);
                interactiveEffectMetadata.A00 = string2;
                privateGroupContentShareResult = interactiveEffectMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                objA00 = privateGroupContentShareResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 77:
                EffectProfileCardParams effectProfileCardParams = new EffectProfileCardParams();
                ClassLoader classLoaderA0Q9 = C18O.A0Q(effectProfileCardParams);
                if (parcel.readInt() == 0) {
                    effectProfileCardParams.A01 = null;
                } else {
                    effectProfileCardParams.A01 = parcel.readString();
                }
                effectProfileCardParams.A00 = parcel.readInt() != 0 ? (EffectItem) parcel.readParcelable(classLoaderA0Q9) : null;
                goodwillInspirationComposerLoggingParams = effectProfileCardParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 78:
                FacecastBroadcastAnalyticsBasicData facecastBroadcastAnalyticsBasicData = new FacecastBroadcastAnalyticsBasicData();
                facecastBroadcastAnalyticsBasicData.A02 = ECI.A0x(parcel, facecastBroadcastAnalyticsBasicData);
                facecastBroadcastAnalyticsBasicData.A03 = parcel.readString();
                if (parcel.readInt() == 0) {
                    facecastBroadcastAnalyticsBasicData.A00 = null;
                } else {
                    facecastBroadcastAnalyticsBasicData.A00 = EnumC52241Phl.values()[parcel.readInt()];
                }
                facecastBroadcastAnalyticsBasicData.A04 = parcel.readString();
                facecastBroadcastAnalyticsBasicData.A01 = parcel.readInt() != 0 ? PhJ.values()[parcel.readInt()] : null;
                HashSet hashSetA0x10 = AnonymousClass001.A0x();
                int i56 = parcel.readInt();
                for (int i57 = 0; i57 < i56; i57++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x10);
                }
                facecastBroadcastAnalyticsBasicData.A05 = Collections.unmodifiableSet(hashSetA0x10);
                goodwillInspirationComposerLoggingParams = facecastBroadcastAnalyticsBasicData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 79:
                C24750yX.A0G(parcel, 0);
                TagDescriptor tagDescriptor = new TagDescriptor();
                tagDescriptor._targetId = parcel.readFloat();
                tagDescriptor.f3524_x = parcel.readFloat();
                tagDescriptor.f3525_y = parcel.readFloat();
                tagDescriptor._left = parcel.readFloat();
                tagDescriptor._top = parcel.readFloat();
                tagDescriptor._right = parcel.readFloat();
                tagDescriptor._bottom = parcel.readFloat();
                tagDescriptor._scale = parcel.readInt();
                tagDescriptor._model = parcel.readInt();
                tagDescriptor._confidence = parcel.readFloat();
                tagDescriptor._crop = parcel.createByteArray();
                tagDescriptor._cropWidth = parcel.readInt();
                tagDescriptor._cropHeight = parcel.readInt();
                privateGroupContentShareResult = tagDescriptor;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                objA00 = privateGroupContentShareResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 80:
                CdsEditorParams cdsEditorParams = new CdsEditorParams();
                if (ECI.A03(parcel, cdsEditorParams) == 0) {
                    cdsEditorParams.A01 = null;
                } else {
                    cdsEditorParams.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    cdsEditorParams.A02 = null;
                } else {
                    cdsEditorParams.A02 = parcel.readString();
                }
                cdsEditorParams.A08 = AbstractC93754aD.A1R(parcel.readInt());
                if (parcel.readInt() == 0) {
                    cdsEditorParams.A03 = null;
                } else {
                    cdsEditorParams.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    cdsEditorParams.A04 = null;
                } else {
                    cdsEditorParams.A04 = parcel.readString();
                }
                cdsEditorParams.A05 = parcel.readInt() != 0 ? parcel.readString() : null;
                cdsEditorParams.A00 = parcel.readInt();
                cdsEditorParams.A06 = C18P.A0j(parcel);
                HashSet hashSetA0x11 = AnonymousClass001.A0x();
                int i58 = parcel.readInt();
                for (int i59 = 0; i59 < i58; i59++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x11);
                }
                cdsEditorParams.A07 = Collections.unmodifiableSet(hashSetA0x11);
                goodwillInspirationComposerLoggingParams = cdsEditorParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 81:
                C24750yX.A0G(parcel, 0);
                AvatarScubaLoggerParams avatarScubaLoggerParams = new AvatarScubaLoggerParams();
                avatarScubaLoggerParams.A01 = String.valueOf(parcel.readString());
                avatarScubaLoggerParams.A00 = String.valueOf(parcel.readString());
                avatarScubaLoggerParams.A03 = String.valueOf(parcel.readString());
                avatarScubaLoggerParams.A02 = String.valueOf(parcel.readString());
                objA00 = avatarScubaLoggerParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 82:
                NavigationParams navigationParams = new NavigationParams();
                navigationParams.A00 = ECI.A0x(parcel, navigationParams);
                navigationParams.A05 = AnonymousClass001.A1P(parcel.readInt(), 1);
                navigationParams.A01 = parcel.readString();
                navigationParams.A02 = parcel.readString();
                navigationParams.A03 = parcel.readString();
                navigationParams.A04 = ECJ.A0h(parcel);
                navigationParams.A06 = C18P.A1T(parcel);
                navigationParams.A07 = ECI.A1Z(parcel);
                goodwillInspirationComposerLoggingParams = navigationParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 83:
                InstagramSSOSessionInfo instagramSSOSessionInfo = new InstagramSSOSessionInfo();
                instagramSSOSessionInfo.A03 = parcel.readString();
                instagramSSOSessionInfo.A00 = parcel.readString();
                instagramSSOSessionInfo.A04 = parcel.readString();
                instagramSSOSessionInfo.A02 = parcel.readString();
                instagramSSOSessionInfo.A01 = parcel.readString();
                instagramSSOSessionInfo.A06 = AnonymousClass001.A1N(parcel.readByte());
                instagramSSOSessionInfo.A05 = parcel.readByte() != 0;
                goodwillInspirationComposerLoggingParams = instagramSSOSessionInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 84:
                CoverPhotoSelectionResultDataModel coverPhotoSelectionResultDataModel = new CoverPhotoSelectionResultDataModel();
                if (ECI.A03(parcel, coverPhotoSelectionResultDataModel) == 0) {
                    coverPhotoSelectionResultDataModel.A00 = null;
                } else {
                    coverPhotoSelectionResultDataModel.A00 = EnumC52155Pdf.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    coverPhotoSelectionResultDataModel.A02 = null;
                } else {
                    coverPhotoSelectionResultDataModel.A02 = parcel.readString();
                }
                coverPhotoSelectionResultDataModel.A01 = parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null;
                coverPhotoSelectionResultDataModel.A05 = AbstractC93754aD.A1R(parcel.readInt());
                coverPhotoSelectionResultDataModel.A03 = C18P.A0j(parcel);
                HashSet hashSetA0x12 = AnonymousClass001.A0x();
                int i60 = parcel.readInt();
                for (int i61 = 0; i61 < i60; i61++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x12);
                }
                coverPhotoSelectionResultDataModel.A04 = Collections.unmodifiableSet(hashSetA0x12);
                goodwillInspirationComposerLoggingParams = coverPhotoSelectionResultDataModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 85:
                ComposerCreateReelFromVodData composerCreateReelFromVodData = new ComposerCreateReelFromVodData();
                ClassLoader classLoaderA0Q10 = C18O.A0Q(composerCreateReelFromVodData);
                if (parcel.readInt() == 0) {
                    composerCreateReelFromVodData.A06 = null;
                } else {
                    composerCreateReelFromVodData.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerCreateReelFromVodData.A00 = null;
                } else {
                    composerCreateReelFromVodData.A00 = (Uri) parcel.readParcelable(classLoaderA0Q10);
                }
                if (parcel.readInt() == 0) {
                    composerCreateReelFromVodData.A01 = null;
                } else {
                    composerCreateReelFromVodData.A01 = (InspirationEditingData) InspirationEditingData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerCreateReelFromVodData.A04 = null;
                } else {
                    composerCreateReelFromVodData.A04 = Boolean.valueOf(ECI.A1X(parcel));
                }
                if (parcel.readInt() == 0) {
                    composerCreateReelFromVodData.A05 = null;
                } else {
                    composerCreateReelFromVodData.A05 = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerCreateReelFromVodData.A07 = null;
                } else {
                    composerCreateReelFromVodData.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerCreateReelFromVodData.A02 = null;
                } else {
                    composerCreateReelFromVodData.A02 = AbstractC50866Og1.A0T(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerCreateReelFromVodData.A08 = null;
                } else {
                    composerCreateReelFromVodData.A08 = parcel.readString();
                }
                composerCreateReelFromVodData.A03 = parcel.readInt() != 0 ? (VideoCreativeEditingData) VideoCreativeEditingData.CREATOR.createFromParcel(parcel) : null;
                goodwillInspirationComposerLoggingParams = composerCreateReelFromVodData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 86:
                FbShareSheetSubTopicModel fbShareSheetSubTopicModel = new FbShareSheetSubTopicModel();
                fbShareSheetSubTopicModel.A00 = ECI.A0x(parcel, fbShareSheetSubTopicModel);
                fbShareSheetSubTopicModel.A01 = parcel.readString();
                fbShareSheetSubTopicModel.A02 = parcel.readString();
                fbShareSheetSubTopicModel.A03 = parcel.readString();
                fbShareSheetSubTopicModel.A04 = ECJ.A0h(parcel);
                fbShareSheetSubTopicModel.A05 = ECI.A1X(parcel);
                goodwillInspirationComposerLoggingParams = fbShareSheetSubTopicModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 87:
                int iA0111 = ECI.A01(parcel);
                LinkedHashSet linkedHashSet = new LinkedHashSet(iA0111);
                for (int i62 = 0; i62 != iA0111; i62++) {
                    AbstractC50863Ofy.A1J(parcel, linkedHashSet);
                }
                String string3 = parcel.readString();
                C24750yX.A0G(string3, 2);
                PrivateGroupContentShareResult privateGroupContentShareResult2 = new PrivateGroupContentShareResult();
                privateGroupContentShareResult2.A01 = linkedHashSet;
                privateGroupContentShareResult2.A00 = string3;
                privateGroupContentShareResult = privateGroupContentShareResult2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                objA00 = privateGroupContentShareResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 88:
                HeadersV2ConfigurationRequestParams headersV2ConfigurationRequestParams = new HeadersV2ConfigurationRequestParams();
                headersV2ConfigurationRequestParams.A03 = parcel.readString();
                headersV2ConfigurationRequestParams.A02 = parcel.readString();
                headersV2ConfigurationRequestParams.A07 = parcel.readString();
                headersV2ConfigurationRequestParams.A04 = parcel.readString();
                headersV2ConfigurationRequestParams.A08 = parcel.readString();
                headersV2ConfigurationRequestParams.A00 = parcel.readInt();
                headersV2ConfigurationRequestParams.A05 = parcel.readString();
                headersV2ConfigurationRequestParams.A09 = C51T.A0L(parcel);
                headersV2ConfigurationRequestParams.A0A = C51T.A0L(parcel);
                headersV2ConfigurationRequestParams.A01 = parcel.readString();
                headersV2ConfigurationRequestParams.A06 = parcel.readString();
                goodwillInspirationComposerLoggingParams = headersV2ConfigurationRequestParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 89:
                BlockUserMethod$Params blockUserMethod$Params = new BlockUserMethod$Params();
                blockUserMethod$Params.A01 = parcel.readLong();
                String string4 = parcel.readString();
                blockUserMethod$Params.A02 = string4 != null ? (Pi2) EnumHelper.A00(string4, Pi2.A02) : Pi2.A01;
                boolean[] zArr = new boolean[1];
                parcel.readBooleanArray(zArr);
                boolean z = zArr[0];
                blockUserMethod$Params.A04 = z;
                if (z) {
                    blockUserMethod$Params.A00 = -1L;
                    List<String> listA0t = AnonymousClass001.A0t();
                    blockUserMethod$Params.A03 = listA0t;
                    parcel.readStringList(listA0t);
                    goodwillInspirationComposerLoggingParams = blockUserMethod$Params;
                } else {
                    blockUserMethod$Params.A00 = parcel.readLong();
                    goodwillInspirationComposerLoggingParams = blockUserMethod$Params;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                GoodwillInspirationComposerLoggingParams goodwillInspirationComposerLoggingParams2 = new GoodwillInspirationComposerLoggingParams();
                if (ECI.A03(parcel, goodwillInspirationComposerLoggingParams2) == 0) {
                    goodwillInspirationComposerLoggingParams2.A00 = null;
                } else {
                    goodwillInspirationComposerLoggingParams2.A00 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    goodwillInspirationComposerLoggingParams2.A01 = null;
                } else {
                    goodwillInspirationComposerLoggingParams2.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    goodwillInspirationComposerLoggingParams2.A02 = null;
                } else {
                    goodwillInspirationComposerLoggingParams2.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    goodwillInspirationComposerLoggingParams2.A03 = null;
                } else {
                    goodwillInspirationComposerLoggingParams2.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    goodwillInspirationComposerLoggingParams2.A04 = null;
                } else {
                    goodwillInspirationComposerLoggingParams2.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    goodwillInspirationComposerLoggingParams2.A05 = null;
                } else {
                    goodwillInspirationComposerLoggingParams2.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    goodwillInspirationComposerLoggingParams2.A06 = null;
                } else {
                    goodwillInspirationComposerLoggingParams2.A06 = parcel.readString();
                }
                goodwillInspirationComposerLoggingParams2.A07 = parcel.readInt() != 0 ? parcel.readString() : null;
                goodwillInspirationComposerLoggingParams2.A08 = C18P.A0j(parcel);
                goodwillInspirationComposerLoggingParams = goodwillInspirationComposerLoggingParams2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 91:
                graphQLError = new GraphQLError(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 92:
                String string5 = parcel.readString();
                JsonPathValue jsonPathValue = new JsonPathValue();
                jsonPathValue.mValue = string5;
                graphQLError = jsonPathValue;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 93:
                SponsoredImpression sponsoredImpression = new SponsoredImpression();
                sponsoredImpression.A07 = C51T.A0L(parcel);
                sponsoredImpression.A08 = C51T.A0L(parcel);
                sponsoredImpression.A01 = parcel.readInt();
                sponsoredImpression.A00 = parcel.readInt();
                ArrayList arrayListA0p2 = C18O.A0p(parcel, String.class);
                Preconditions.checkNotNull(arrayListA0p2);
                sponsoredImpression.A03 = arrayListA0p2;
                sponsoredImpression.A04 = C51T.A0L(parcel);
                sponsoredImpression.A02 = parcel.readInt();
                sponsoredImpression.A05 = C51T.A0L(parcel);
                sponsoredImpression.A06 = C51T.A0L(parcel);
                goodwillInspirationComposerLoggingParams = sponsoredImpression;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 94:
                ModelParcelHelper$LazyHolder modelParcelHelper$LazyHolder = new ModelParcelHelper$LazyHolder();
                int i63 = parcel.readInt();
                modelParcelHelper$LazyHolder.A00 = i63;
                Preconditions.checkState(AnonymousClass001.A1P(i63, 2));
                modelParcelHelper$LazyHolder.A01 = C18O.A07(parcel, NQ3.class);
                goodwillInspirationComposerLoggingParams = modelParcelHelper$LazyHolder;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 95:
                try {
                    objA00 = TreeParcelable.A00(parcel);
                } catch (Exception e) {
                    e.printStackTrace();
                    objA00 = null;
                }
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 96:
                GroupInspirationConfiguration groupInspirationConfiguration = new GroupInspirationConfiguration();
                if (ECI.A03(parcel, groupInspirationConfiguration) == 0) {
                    groupInspirationConfiguration.A00 = null;
                } else {
                    groupInspirationConfiguration.A00 = parcel.readString();
                }
                groupInspirationConfiguration.A01 = parcel.readInt() != 0 ? parcel.readString() : null;
                groupInspirationConfiguration.A02 = parcel.readString();
                groupInspirationConfiguration.A03 = C18P.A0j(parcel);
                goodwillInspirationComposerLoggingParams = groupInspirationConfiguration;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 97:
                Birthday birthday = new Birthday();
                birthday.A00 = parcel.readInt();
                birthday.A01 = parcel.readInt();
                birthday.A02 = parcel.readInt();
                goodwillInspirationComposerLoggingParams = birthday;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 98:
                Contactpoint contactpoint = new Contactpoint();
                contactpoint.normalized = parcel.readString();
                contactpoint.type = ContactpointType.valueOf(parcel.readString());
                contactpoint.isoCountryCode = parcel.readString();
                goodwillInspirationComposerLoggingParams = contactpoint;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                graphQLError = goodwillInspirationComposerLoggingParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 99:
                DeviceOwnerData deviceOwnerData = new DeviceOwnerData();
                deviceOwnerData.A00 = (Birthday) C18O.A07(parcel, Birthday.class);
                List<String> listA0t2 = AnonymousClass001.A0t();
                parcel.readStringList(listA0t2);
                deviceOwnerData.A02 = new LinkedHashSet(listA0t2);
                List<String> listA0t3 = AnonymousClass001.A0t();
                parcel.readStringList(listA0t3);
                deviceOwnerData.A03 = new LinkedHashSet(listA0t3);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                parcel.readTypedList(arrayListA0t, FullName.CREATOR);
                deviceOwnerData.A04 = new LinkedHashSet(arrayListA0t);
                List<String> listA0t4 = AnonymousClass001.A0t();
                parcel.readStringList(listA0t4);
                deviceOwnerData.A05 = new LinkedHashSet(listA0t4);
                deviceOwnerData.A01 = parcel.readString();
                graphQLError = deviceOwnerData;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f3090$t) {
            case 0:
                return new EulerAngle[i];
            case 1:
                return new Face[i];
            case 2:
                return new FaceBox[i];
            case 3:
                return new ImageInfo[i];
            case 4:
                return new Location[i];
            case 5:
                return new MediaFeatureData[i];
            case 6:
                return new XRayConcept[i];
            case 7:
                return new CheckpointMetadata[i];
            case 8:
                return new OneoffTask[i];
            case 9:
                return new Country[i];
            case 10:
                return new InspirationLoggingInfo[i];
            case 11:
                return new ComposerFocusPoint[i];
            case 12:
                return new AiComposerMediaAttachmentData[i];
            case 13:
                return new ComposerMedia[i];
            case 14:
                return new ComposerMediaLinkedReelMetaData[i];
            case 15:
                return new ComposerMediaMetaAiImagineMetaData[i];
            case 16:
                return new ComposerMediaOverlayData[i];
            case 17:
                return new ComposerMediaTemplate[i];
            case 18:
                return new ComposerMediaTemplateGroup[i];
            case 19:
                return new ComposerSparkARData[i];
            case 20:
                return new CreativeFactoryEditingData[i];
            case 21:
                return new MinutiaeObject[i];
            case 22:
                return new ErrorDetails[i];
            case 23:
                return new CameraRollInspirationLoggerModel[i];
            case 24:
                return new CollageLoggingInfo[i];
            case 25:
                return new InspirationRMSClip[i];
            case 26:
                return new InspirationSuggestionSelectionModel[i];
            case 27:
                return new PrivacyTextWithEntitiesData[i];
            case 28:
                return new PrivacyTextWithEntitiesImageData[i];
            case 29:
                return new StoryViewerCardCtaEntryPointData[i];
            case 30:
                return new StoryViewerCardEntryPointData[i];
            case 31:
                return new SuggestionMemoryLoggingInfo[i];
            case 32:
                return new SuggestionModel[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new TryItSurfaceContext[i];
            case 34:
                return new ContactPhone[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new ContactsUploadState[i];
            case 36:
                return new ContactsUploadVisibility[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new PhonebookAddress[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new PhonebookContact[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new PhonebookContactField[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new PhonebookContactMetadata[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new PhonebookEmailAddress[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new PhonebookEvent[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new PhonebookInstantMessaging[i];
            case 44:
                return new PhonebookNickname[i];
            case 45:
                return new PhonebookOrganization[i];
            case 46:
                return new PhonebookPhoneNumber[i];
            case 47:
                return new PhonebookRelation[i];
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new PhonebookWebsite[i];
            case 49:
                return new PhonebookWhatsappProfile[i];
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new SingleTapActionConfig[i];
            case 51:
                return new ContactsMessengerUserMap[i];
            case 52:
                return new AddContactParams[i];
            case 53:
                return new AddContactResult[i];
            case 54:
                return new DeleteContactParams[i];
            case 55:
                return new FetchAllContactsParams[i];
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return new FetchAllContactsResult[i];
            case 57:
                return new FetchContactsParams[i];
            case 58:
                return new FetchDeltaContactsParams[i];
            case 59:
                return new FetchDeltaContactsResult[i];
            case 60:
                return new FetchPaymentEligibleContactsParams[i];
            case 61:
                return new UpdateContactIsMessengerUserParams[i];
            case 62:
                return new UploadBulkContactChange[i];
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return new UploadContactsResult[i];
            case 64:
                return new UploadFriendFinderContactsParams[i];
            case 65:
                return new UploadFriendFinderContactsResult[i];
            case 66:
                return new CrossPostingMetadata[i];
            case 67:
                return new CxpDownstreamUseXpostMetadata[i];
            case 68:
                return new ShareToInstagramDestinationModel[i];
            case 69:
                return new DialtoneExtraStatusData[i];
            case 70:
                return new DrawLine[i];
            case 71:
                return new DrawPoint[i];
            case 72:
                return new DrawQuad[i];
            case 73:
                return new Stroke[i];
            case 74:
                return new EventsInspirationConfiguration[i];
            case 75:
                return new VideoPlayerServiceEvent[i];
            case 76:
                return new InteractiveEffectMetadata[i];
            case 77:
                return new EffectProfileCardParams[i];
            case 78:
                return new FacecastBroadcastAnalyticsBasicData[i];
            case 79:
                return new TagDescriptor[i];
            case 80:
                return new CdsEditorParams[i];
            case 81:
                return new AvatarScubaLoggerParams[i];
            case 82:
                return new NavigationParams[i];
            case 83:
                return new InstagramSSOSessionInfo[i];
            case 84:
                return new CoverPhotoSelectionResultDataModel[i];
            case 85:
                return new ComposerCreateReelFromVodData[i];
            case 86:
                return new FbShareSheetSubTopicModel[i];
            case 87:
                return new PrivateGroupContentShareResult[i];
            case 88:
                return new HeadersV2ConfigurationRequestParams[i];
            case 89:
                return new BlockUserMethod$Params[i];
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new GoodwillInspirationComposerLoggingParams[i];
            case 91:
                return new GraphQLError[i];
            case 92:
                return new JsonPathValue[i];
            case 93:
                return new SponsoredImpression[i];
            case 94:
                return new ModelParcelHelper$LazyHolder[i];
            case 95:
                return new TreeParcelable[i];
            case 96:
                return new GroupInspirationConfiguration[i];
            case 97:
                return new Birthday[i];
            case 98:
                return new Contactpoint[i];
            case 99:
                return new DeviceOwnerData[i];
            default:
                return C18N.A1Z();
        }
    }
}
