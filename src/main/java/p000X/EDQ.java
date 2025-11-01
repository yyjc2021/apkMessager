package p000X;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.business.commerce.model.retail.CommerceData;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.font.FontAsset;
import com.facebook.messaging.media.resharehub.model.ReshareHubTabModel;
import com.facebook.messaging.media.service.LocalMediaLoadResult;
import com.facebook.messaging.media.upload.common.EncryptedPhotoUploadResult;
import com.facebook.messaging.media.viewer.adapter.MediaPagerAdapter$MediaSaveState;
import com.facebook.messaging.media.viewer.communityhighlights.model.CommunityHighlightsMediaViewerArgs;
import com.facebook.messaging.media.viewer.sharedalbum.model.SharedAlbumMediaViewerArgs;
import com.facebook.messaging.media.viewer.theme.MediaViewerTheme;
import com.facebook.messaging.memories.messagecontext.MemoryMessageContext;
import com.facebook.messaging.memories.model.MemoriesTrayPogModel;
import com.facebook.messaging.memories.model.MemoryHiddenThreadModel;
import com.facebook.messaging.memories.model.MemoryListItemModel;
import com.facebook.messaging.memories.model.MemoryPostsendMessageModel;
import com.facebook.messaging.memories.model.MemoryPresendMessageModel;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.memories.notifications.MessengerMemoriesNotification;
import com.facebook.messaging.memories.share.MemoryShareMetadata;
import com.facebook.messaging.messengerprefs.RingtoneInfo;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.AudioData;
import com.facebook.messaging.model.attachment.EphemeralMediaData;
import com.facebook.messaging.model.attachment.EphemeralMediaState;
import com.facebook.messaging.model.attachment.EphemeralMediaType;
import com.facebook.messaging.model.attribution.AttributionVisibility;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.business.MessageSuggestedReply;
import com.facebook.messaging.model.messagemetadata.MessageMetadataAtTextRange;
import com.facebook.messaging.model.messagemetadata.common.MessageMetadata;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.messages.ProfileRange;
import com.facebook.messaging.model.payment.PaymentRequestData;
import com.facebook.messaging.model.payment.PaymentTransactionData;
import com.facebook.messaging.model.platformmetadata.types.chatentity.MessagePlatformChatEntity;
import com.facebook.messaging.model.platformmetadata.types.persona.MessagePlatformPersona;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.share.ShareMedia;
import com.facebook.messaging.model.share.ShareProperty;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.AdsConversionsQPData;
import com.facebook.messaging.model.threads.BookingRequestDetail;
import com.facebook.messaging.model.threads.GroupThreadAssociatedObject;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadLabel;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.MentorshipThreadData;
import com.facebook.messaging.model.threads.MontageThreadPreview;
import com.facebook.messaging.model.threads.NewFriendBumpThreadData;
import com.facebook.messaging.model.threads.ProfessionalMetadata;
import com.facebook.messaging.model.threads.ProfileSellingInvoice;
import com.facebook.messaging.model.threads.RelatedPageThreadData;
import com.facebook.messaging.model.threads.SyncedGroupData;
import com.facebook.messaging.model.threads.ThreadBookingRequests;
import com.facebook.messaging.model.threads.ThreadConnectivityContextParam;
import com.facebook.messaging.model.threads.ThreadEventReminder;
import com.facebook.messaging.model.threads.ThreadGameData;
import com.facebook.messaging.model.threads.ThreadJoinRequest;
import com.facebook.messaging.model.threads.ThreadMediaPreview;
import com.facebook.messaging.model.threads.ThreadMetadata;
import com.facebook.messaging.model.threads.ThreadPageMessageAssignedAdmin;
import com.facebook.messaging.model.threads.ThreadPageMessageCustomerTag;
import com.facebook.messaging.model.threads.ThreadRtcRoomInfoData;
import com.facebook.messaging.model.threads.WorkchatSubthread;
import com.facebook.messaging.model.threads.ads.AdContextData;
import com.facebook.messaging.model.threads.ads.AdContextMediaAttachmentData;
import com.facebook.messaging.montage.composer.model.CameraPreviewConfig;
import com.facebook.messaging.montage.composer.model.MentionReshareModel;
import com.facebook.messaging.montage.forked.model.viewer.StoryViewerOverlayTracker;
import com.facebook.messaging.montage.forked.model.viewer.StoryviewerModel;
import com.facebook.messaging.montage.forked.model.viewer.StoryviewerReply;
import com.facebook.messaging.montage.forked.viewer.model.AudienceControlData;
import com.facebook.messaging.montage.forked.viewer.model.InlineActivityInfo;
import com.facebook.messaging.montage.forked.viewer.model.LightWeightReactionModel;
import com.facebook.messaging.montage.forked.viewer.model.ReactionStickerModel;
import com.facebook.messaging.montage.forked.viewer.model.StoryBucketLaunchConfig;
import com.facebook.messaging.montage.forked.viewer.model.ViewerInfo;
import com.facebook.messaging.montage.forked.viewer.overlays.slider.model.FbSliderVoteModel;
import com.facebook.messaging.montage.forked.viewer.overlays.slider.model.FbSliderVotesModel;
import com.facebook.messaging.montage.logging.MontagePostReliabilityLogging;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryCreationLoggerData;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import com.facebook.messaging.montage.model.IGCrossPostEligibleContent;
import com.facebook.messaging.montage.model.MontageBirthdayBucketPreview;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageBucketKey;
import com.facebook.messaging.montage.model.MontageBucketLooperLoggingItem;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageInboxNuxItem;
import com.facebook.messaging.montage.model.MontageNoteBucketPreview;
import com.facebook.messaging.montage.model.MontageSelfPogIGCrossPostBucketPreview;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.model.art.ArtAsset;
import com.facebook.messaging.montage.model.art.ArtAssetDimensions;
import com.facebook.messaging.montage.model.art.ArtCategoryItem;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.montage.model.art.ArtPickerCategory;
import com.facebook.messaging.montage.model.art.ArtPickerSection;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.messaging.montage.model.art.EffectAsset;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.montage.model.art.EffectMetaData;
import com.facebook.messaging.montage.model.art.ImageAsset;
import com.facebook.messaging.montage.model.art.StickerAsset;
import com.facebook.messaging.montage.model.art.TextAsset;
import com.facebook.messaging.montage.model.cards.MontageAddYoursSticker;
import com.facebook.messaging.montage.model.cards.MontageChannelSticker;
import com.facebook.messaging.montage.model.cards.MontageCommunitySticker;
import com.facebook.messaging.montage.model.cards.MontageEventsSticker;
import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.wellbeing.harmfulcontent.informtreatment.common.data.XMAInformTreatmentParams;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.payments.p2p.service.model.transactions.SendPaymentMessageParams;
import com.facebook.platform.opengraph.model.OpenGraphActionRobotext;
import com.facebook.presence.api.model.Note;
import com.facebook.push.constants.PushProperty;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.stickers.model.Sticker;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.enums.EnumEntries;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EDQ implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f1626$t;

    public EDQ(int i) {
        this.f1626$t = i;
    }

    public static EDQ A00(int i) {
        return new EDQ(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1487:0x1854 A[DONT_GENERATE] */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Integer num;
        Integer num2;
        Integer num3;
        Parcelable parcelable;
        String strA15;
        String strA152;
        long j;
        Object next;
        ArrayList arrayListA0u;
        MediaPagerAdapter$MediaSaveState mediaPagerAdapter$MediaSaveState;
        Parcelable audioData;
        switch (this.f1626$t) {
            case 0:
                ReshareHubTabModel reshareHubTabModel = new ReshareHubTabModel();
                reshareHubTabModel.A05 = ECI.A0x(parcel, reshareHubTabModel);
                reshareHubTabModel.A02 = EnumC34131dQ.values()[parcel.readInt()];
                if (parcel.readInt() == 0) {
                    reshareHubTabModel.A06 = null;
                } else {
                    reshareHubTabModel.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    reshareHubTabModel.A07 = null;
                } else {
                    reshareHubTabModel.A07 = parcel.readString();
                }
                reshareHubTabModel.A00 = parcel.readInt();
                reshareHubTabModel.A08 = parcel.readString();
                reshareHubTabModel.A04 = parcel.readInt() != 0 ? (ThreadKey) ThreadKey.CREATOR.createFromParcel(parcel) : null;
                reshareHubTabModel.A01 = parcel.readInt();
                reshareHubTabModel.A03 = FLJ.values()[parcel.readInt()];
                parcelable = reshareHubTabModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                return audioData;
            case 1:
                LocalMediaLoadResult localMediaLoadResult = new LocalMediaLoadResult();
                localMediaLoadResult.A00 = C51T.A00(parcel, MediaResource.CREATOR);
                parcelable = localMediaLoadResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 2:
                EncryptedPhotoUploadResult encryptedPhotoUploadResult = new EncryptedPhotoUploadResult();
                encryptedPhotoUploadResult.A05 = parcel.readString();
                String string = parcel.readString();
                Preconditions.checkNotNull(string);
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(string);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                Preconditions.checkNotNull(uriA04);
                encryptedPhotoUploadResult.A00 = uriA04;
                String string2 = parcel.readString();
                if (string2.equals("Success")) {
                    num = C0RG.A00;
                } else {
                    if (!string2.equals("Failure")) {
                        throw AnonymousClass001.A0L(string2);
                    }
                    num = C0RG.A01;
                }
                encryptedPhotoUploadResult.A01 = num;
                encryptedPhotoUploadResult.A03 = parcel.readString();
                encryptedPhotoUploadResult.A06 = (byte[]) parcel.readValue(null);
                encryptedPhotoUploadResult.A04 = parcel.readString();
                encryptedPhotoUploadResult.A02 = (Long) parcel.readValue(null);
                parcelable = encryptedPhotoUploadResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 3:
                C24750yX.A0G(parcel, 0);
                MediaPagerAdapter$MediaSaveState mediaPagerAdapter$MediaSaveState2 = new MediaPagerAdapter$MediaSaveState();
                String string3 = parcel.readString();
                if (string3 == null) {
                    throw AnonymousClass001.A0O();
                }
                mediaPagerAdapter$MediaSaveState2.A02 = string3;
                mediaPagerAdapter$MediaSaveState2.A00 = new IFJ(parcel.readInt(), C18O.A1T(parcel.readInt()), 2);
                mediaPagerAdapter$MediaSaveState2.A01 = new C194979Hm(C18O.A1T(parcel.readInt()), parcel.readInt() > 0, 5);
                mediaPagerAdapter$MediaSaveState = mediaPagerAdapter$MediaSaveState2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = mediaPagerAdapter$MediaSaveState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 4:
                String strA153 = AbstractC165627oS.A15(parcel);
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                CommunityHighlightsMediaViewerArgs communityHighlightsMediaViewerArgs = new CommunityHighlightsMediaViewerArgs();
                communityHighlightsMediaViewerArgs.A04 = strA153;
                communityHighlightsMediaViewerArgs.A05 = string4;
                communityHighlightsMediaViewerArgs.A01 = string5;
                communityHighlightsMediaViewerArgs.A02 = string6;
                communityHighlightsMediaViewerArgs.A00 = string7;
                communityHighlightsMediaViewerArgs.A03 = string8;
                mediaPagerAdapter$MediaSaveState = communityHighlightsMediaViewerArgs;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = mediaPagerAdapter$MediaSaveState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 5:
                C24750yX.A0G(parcel, 0);
                long j2 = parcel.readLong();
                String string9 = parcel.readString();
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                C24750yX.A0J(string9, arrayListCreateStringArrayList);
                SharedAlbumMediaViewerArgs sharedAlbumMediaViewerArgs = new SharedAlbumMediaViewerArgs();
                sharedAlbumMediaViewerArgs.A00 = j2;
                sharedAlbumMediaViewerArgs.A01 = string9;
                sharedAlbumMediaViewerArgs.A02 = arrayListCreateStringArrayList;
                mediaPagerAdapter$MediaSaveState = sharedAlbumMediaViewerArgs;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = mediaPagerAdapter$MediaSaveState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 6:
                MediaViewerTheme mediaViewerTheme = new MediaViewerTheme();
                mediaViewerTheme.A00 = ECI.A03(parcel, mediaViewerTheme);
                mediaViewerTheme.A01 = parcel.readInt();
                mediaViewerTheme.A03 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                mediaViewerTheme.A02 = parcel.readInt();
                parcelable = mediaViewerTheme;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 7:
                audioData = new MemoryMessageContext(AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.readLong());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 8:
                C24750yX.A0G(parcel, 0);
                boolean zA1S = C18P.A1S(parcel);
                MemoriesTrayPogModel.Consent consent = new MemoriesTrayPogModel.Consent();
                consent.A00 = zA1S;
                mediaPagerAdapter$MediaSaveState = consent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = mediaPagerAdapter$MediaSaveState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 9:
                C24750yX.A0G(parcel, 0);
                Parcelable.Creator creator = MemoriesTrayPogModel.Memory.CREATOR;
                ImmutableList immutableList = (ImmutableList) parcel.readSerializable();
                C24750yX.A0G(immutableList, 1);
                MemoriesTrayPogModel.Memory memory = new MemoriesTrayPogModel.Memory();
                memory.A00 = immutableList;
                mediaPagerAdapter$MediaSaveState = memory;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = mediaPagerAdapter$MediaSaveState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 10:
                Long lA0a = ECI.A01(parcel) == 0 ? null : C18O.A0a(parcel);
                Long lA0a2 = parcel.readInt() == 0 ? null : C18O.A0a(parcel);
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                C2TI c2tiValueOf = parcel.readInt() != 0 ? C2TI.valueOf(parcel.readString()) : null;
                String string12 = parcel.readString();
                ImmutableList immutableList2 = (ImmutableList) parcel.readSerializable();
                C24750yX.A0G(immutableList2, 7);
                MemoryHiddenThreadModel memoryHiddenThreadModel = new MemoryHiddenThreadModel();
                memoryHiddenThreadModel.A03 = lA0a;
                memoryHiddenThreadModel.A02 = lA0a2;
                memoryHiddenThreadModel.A04 = string10;
                memoryHiddenThreadModel.A06 = string11;
                memoryHiddenThreadModel.A00 = c2tiValueOf;
                memoryHiddenThreadModel.A05 = string12;
                memoryHiddenThreadModel.A01 = immutableList2;
                mediaPagerAdapter$MediaSaveState = memoryHiddenThreadModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = mediaPagerAdapter$MediaSaveState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 11:
                audioData = new MemoryListItemModel((Uri) C18O.A07(parcel, MemoryListItemModel.class), parcel.readInt() != 0 ? Boolean.valueOf(C18P.A1S(parcel)) : null, parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel), parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel), parcel.readInt() == 0 ? null : C18O.A0a(parcel), parcel.readInt() == 0 ? null : C18O.A0a(parcel), parcel.readInt() == 0 ? null : C18O.A0a(parcel), AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readLong(), parcel.readLong(), parcel.readLong());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 12:
                strA15 = AbstractC165627oS.A15(parcel);
                if (strA15 == null) {
                    strA15 = "";
                }
                MemoryPostsendMessageModel memoryPostsendMessageModel = new MemoryPostsendMessageModel();
                memoryPostsendMessageModel.A00 = strA15;
                mediaPagerAdapter$MediaSaveState = memoryPostsendMessageModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = mediaPagerAdapter$MediaSaveState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 13:
                strA15 = AbstractC165627oS.A15(parcel);
                C24750yX.A0G(strA15, 1);
                MemoryPostsendMessageModel memoryPostsendMessageModel2 = new MemoryPostsendMessageModel();
                memoryPostsendMessageModel2.A00 = strA15;
                mediaPagerAdapter$MediaSaveState = memoryPostsendMessageModel2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = mediaPagerAdapter$MediaSaveState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 14:
                strA152 = AbstractC165627oS.A15(parcel);
                if (strA152 == null) {
                    strA152 = "";
                }
                j = parcel.readLong();
                MemoryPresendMessageModel memoryPresendMessageModel = new MemoryPresendMessageModel();
                memoryPresendMessageModel.A01 = strA152;
                memoryPresendMessageModel.A00 = j;
                mediaPagerAdapter$MediaSaveState = memoryPresendMessageModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = mediaPagerAdapter$MediaSaveState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 15:
                strA152 = AbstractC165627oS.A15(parcel);
                j = parcel.readLong();
                C24750yX.A0G(strA152, 1);
                MemoryPresendMessageModel memoryPresendMessageModel2 = new MemoryPresendMessageModel();
                memoryPresendMessageModel2.A01 = strA152;
                memoryPresendMessageModel2.A00 = j;
                mediaPagerAdapter$MediaSaveState = memoryPresendMessageModel2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = mediaPagerAdapter$MediaSaveState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 16:
                String strA154 = AbstractC165627oS.A15(parcel);
                String string13 = parcel.readString();
                ThreadKey threadKey = (ThreadKey) C18O.A07(parcel, MemoryViewModel.class);
                String string14 = parcel.readString();
                long j3 = parcel.readLong();
                String string15 = parcel.readString();
                int i = parcel.readInt();
                int i2 = parcel.readInt();
                ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
                ArrayList<String> arrayListCreateStringArrayList3 = parcel.createStringArrayList();
                long j4 = parcel.readLong();
                String string16 = parcel.readString();
                String string17 = parcel.readString();
                boolean zA1S2 = C18P.A1S(parcel);
                String string18 = parcel.readString();
                long j5 = parcel.readLong();
                Long lA0a3 = parcel.readInt() == 0 ? null : C18O.A0a(parcel);
                Integer numA0W = parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null;
                Long lA0c = ECJ.A0c(parcel);
                int i3 = parcel.readInt();
                int i4 = parcel.readInt();
                ArrayList arrayListA0u2 = AnonymousClass001.A0u(i4);
                int iA01 = 0;
                while (iA01 != i4) {
                    iA01 = C18O.A01(parcel, MemoryViewModel.class.getClassLoader(), arrayListA0u2, iA01);
                }
                audioData = new MemoryViewModel(threadKey, numA0W, lA0a3, lA0c, strA154, string13, string14, string15, string16, string17, string18, arrayListCreateStringArrayList2, arrayListCreateStringArrayList3, arrayListA0u2, i, i2, i3, j3, j4, j5, zA1S2, C18P.A1S(parcel), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 17:
                String strA155 = AbstractC165627oS.A15(parcel);
                String string19 = parcel.readString();
                String string20 = parcel.readString();
                PushProperty pushProperty = (PushProperty) C18O.A07(parcel, MessengerMemoriesNotification.class);
                boolean zA1S3 = C18P.A1S(parcel);
                C18P.A1I(strA155, string19);
                MessengerMemoriesNotification messengerMemoriesNotification = new MessengerMemoriesNotification(EnumC83273tb.A2c, pushProperty);
                messengerMemoriesNotification.A02 = strA155;
                messengerMemoriesNotification.A01 = string19;
                messengerMemoriesNotification.A03 = string20;
                messengerMemoriesNotification.A00 = pushProperty;
                messengerMemoriesNotification.A04 = zA1S3;
                mediaPagerAdapter$MediaSaveState = messengerMemoriesNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = mediaPagerAdapter$MediaSaveState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 18:
                Long lA0a4 = ECI.A01(parcel) == 0 ? null : C18O.A0a(parcel);
                long j6 = parcel.readLong();
                String string21 = parcel.readString();
                long j7 = parcel.readLong();
                String string22 = parcel.readString();
                Integer numA0W2 = parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null;
                int i5 = parcel.readInt();
                ArrayList arrayListA0u3 = AnonymousClass001.A0u(i5);
                int iA012 = 0;
                while (iA012 != i5) {
                    iA012 = C18O.A01(parcel, MemoryShareMetadata.class.getClassLoader(), arrayListA0u3, iA012);
                }
                audioData = new MemoryShareMetadata(numA0W2, lA0a4, string21, string22, arrayListA0u3, j6, j7);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 19:
                RingtoneInfo ringtoneInfo = new RingtoneInfo();
                ringtoneInfo.A00 = ECI.A0x(parcel, ringtoneInfo);
                ringtoneInfo.A01 = parcel.readString();
                ringtoneInfo.A02 = parcel.readString();
                parcelable = ringtoneInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 20:
                audioData = new AudioData(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 21:
                EphemeralMediaData ephemeralMediaData = new EphemeralMediaData();
                ephemeralMediaData.A01 = EphemeralMediaState.valueOf(parcel.readString());
                ephemeralMediaData.A02 = EphemeralMediaType.valueOf(parcel.readString());
                ephemeralMediaData.A00 = parcel.readLong();
                parcelable = ephemeralMediaData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 22:
                AttributionVisibility attributionVisibility = new AttributionVisibility();
                attributionVisibility.A01 = C51T.A0L(parcel);
                attributionVisibility.A02 = C51T.A0L(parcel);
                attributionVisibility.A03 = C51T.A0L(parcel);
                attributionVisibility.A04 = C51T.A0L(parcel);
                attributionVisibility.A00 = C51T.A0L(parcel);
                parcelable = attributionVisibility;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 23:
                ContentAppAttribution contentAppAttribution = new ContentAppAttribution();
                contentAppAttribution.A08 = parcel.readString();
                contentAppAttribution.A04 = parcel.readString();
                contentAppAttribution.A06 = parcel.readString();
                contentAppAttribution.A05 = parcel.readString();
                contentAppAttribution.A07 = parcel.readString();
                contentAppAttribution.A0A = parcel.readString();
                HashMap mapA0w = AnonymousClass001.A0w();
                C51T.A0I(parcel, mapA0w);
                contentAppAttribution.A03 = ImmutableMap.copyOf((Map) mapA0w);
                contentAppAttribution.A01 = (AttributionVisibility) C18O.A07(parcel, AttributionVisibility.class);
                contentAppAttribution.A02 = FNC.A00(parcel.readInt());
                contentAppAttribution.A09 = parcel.readString();
                contentAppAttribution.A00 = (CallToAction) C18O.A07(parcel, CallToAction.class);
                parcelable = contentAppAttribution;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 24:
                MessageSuggestedReply messageSuggestedReply = new MessageSuggestedReply();
                if (ECI.A03(parcel, messageSuggestedReply) == 0) {
                    messageSuggestedReply.A00 = null;
                } else {
                    messageSuggestedReply.A00 = parcel.readString();
                }
                messageSuggestedReply.A01 = parcel.readInt() != 0 ? parcel.readString() : null;
                messageSuggestedReply.A02 = parcel.readString();
                messageSuggestedReply.A03 = C18P.A0j(parcel);
                HashSet hashSetA0x = AnonymousClass001.A0x();
                int i6 = parcel.readInt();
                int iA02 = 0;
                while (iA02 < i6) {
                    iA02 = C18O.A02(parcel, hashSetA0x, iA02);
                }
                messageSuggestedReply.A04 = Collections.unmodifiableSet(hashSetA0x);
                parcelable = messageSuggestedReply;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 25:
                C24750yX.A0G(parcel, 0);
                MessageMetadataAtTextRange messageMetadataAtTextRange = new MessageMetadataAtTextRange();
                int i7 = parcel.readInt();
                Iterator<E> it = FLN.A00.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((FLN) next).value == i7) {
                        }
                    } else {
                        next = null;
                    }
                }
                FLN fln = (FLN) next;
                if (fln == null) {
                    fln = FLN.A04;
                }
                messageMetadataAtTextRange.A02 = fln;
                messageMetadataAtTextRange.A01 = parcel.readInt();
                messageMetadataAtTextRange.A00 = parcel.readInt();
                messageMetadataAtTextRange.A03 = (MessageMetadata) C18O.A07(parcel, MessageMetadata.class);
                mediaPagerAdapter$MediaSaveState = messageMetadataAtTextRange;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = mediaPagerAdapter$MediaSaveState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 26:
                GenericAdminMessageInfo genericAdminMessageInfo = new GenericAdminMessageInfo();
                String string23 = parcel.readString();
                Preconditions.checkNotNull(string23);
                genericAdminMessageInfo.A09 = string23;
                genericAdminMessageInfo.A01 = parcel.readInt();
                genericAdminMessageInfo.A0O = AnonymousClass001.A1N(parcel.readInt());
                genericAdminMessageInfo.A0D = parcel.readString();
                genericAdminMessageInfo.A0I = parcel.readString();
                genericAdminMessageInfo.A0E = parcel.readString();
                genericAdminMessageInfo.A0H = parcel.readString();
                genericAdminMessageInfo.A02 = parcel.readInt();
                genericAdminMessageInfo.A0F = parcel.readString();
                genericAdminMessageInfo.A0G = parcel.readString();
                genericAdminMessageInfo.A0M = C18P.A1T(parcel);
                genericAdminMessageInfo.A04 = (GenericAdminMessageInfo.AdProperties) C18O.A07(parcel, GenericAdminMessageInfo.AdProperties.class);
                genericAdminMessageInfo.A0C = parcel.readString();
                genericAdminMessageInfo.A00 = parcel.readInt();
                genericAdminMessageInfo.A0K = C18P.A1S(parcel);
                genericAdminMessageInfo.A05 = (FLW) parcel.readSerializable();
                genericAdminMessageInfo.A0L = C51T.A0L(parcel);
                genericAdminMessageInfo.A03 = (GenericAdminMessageExtensibleData) C18O.A07(parcel, GenericAdminMessageExtensibleData.class);
                genericAdminMessageInfo.A0N = parcel.readInt() != 0;
                genericAdminMessageInfo.A0J = parcel.readString();
                genericAdminMessageInfo.A08 = FiK.A00(parcel.readInt());
                genericAdminMessageInfo.A0A = parcel.readString();
                genericAdminMessageInfo.A06 = AbstractC33085Fjh.A00(parcel.readInt());
                genericAdminMessageInfo.A07 = AbstractC33087Fjj.A00(parcel.readInt());
                genericAdminMessageInfo.A0B = parcel.readString();
                parcelable = genericAdminMessageInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 27:
                GenericAdminMessageInfo.AdProperties adProperties = new GenericAdminMessageInfo.AdProperties();
                adProperties.preferenceLink = parcel.readString();
                adProperties.adHideUri = parcel.readString();
                adProperties.adReportUri = parcel.readString();
                adProperties.adHelpUri = parcel.readString();
                adProperties.adClientToken = parcel.readString();
                adProperties.adId = parcel.readString();
                adProperties.isOffsiteAd = C18P.A1S(parcel);
                parcelable = adProperties;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 28:
                audioData = new ProfileRange(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 29:
                PaymentRequestData paymentRequestData = new PaymentRequestData();
                paymentRequestData.A04 = parcel.readString();
                paymentRequestData.A02 = parcel.readLong();
                paymentRequestData.A01 = parcel.readLong();
                paymentRequestData.A00 = parcel.readInt();
                paymentRequestData.A03 = parcel.readString();
                parcelable = paymentRequestData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 30:
                PaymentTransactionData paymentTransactionData = new PaymentTransactionData();
                paymentTransactionData.A04 = parcel.readString();
                paymentTransactionData.A02 = parcel.readLong();
                paymentTransactionData.A01 = parcel.readLong();
                paymentTransactionData.A00 = parcel.readInt();
                paymentTransactionData.A03 = parcel.readString();
                parcelable = paymentTransactionData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 31:
                C24750yX.A0G(parcel, 0);
                MessagePlatformChatEntity messagePlatformChatEntity = new MessagePlatformChatEntity();
                messagePlatformChatEntity.A00 = parcel.readString();
                messagePlatformChatEntity.A01 = parcel.readString();
                mediaPagerAdapter$MediaSaveState = messagePlatformChatEntity;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = mediaPagerAdapter$MediaSaveState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 32:
                audioData = new MessagePlatformPersona(parcel.readString(), parcel.readString(), parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C24750yX.A0G(parcel, 0);
                SentShareAttachment sentShareAttachment = new SentShareAttachment();
                EnumEntries enumEntries = FLS.A01;
                FLS flsA00 = AbstractC33154Fkr.A00(parcel.readString());
                Preconditions.checkNotNull(flsA00);
                sentShareAttachment.A01 = flsA00;
                sentShareAttachment.A02 = (Share) C18O.A07(parcel, Share.class);
                sentShareAttachment.A03 = (SendPaymentMessageParams) C18O.A07(parcel, SendPaymentMessageParams.class);
                sentShareAttachment.A04 = (SendTamXMAMessageParams) C18O.A07(parcel, SendTamXMAMessageParams.class);
                sentShareAttachment.A00 = (Bundle) C18O.A07(parcel, Bundle.class);
                mediaPagerAdapter$MediaSaveState = sentShareAttachment;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = mediaPagerAdapter$MediaSaveState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 34:
                C24750yX.A0G(parcel, 0);
                Share share = new Share();
                share.A0B = parcel.readString();
                share.A0H = parcel.readString();
                share.A0D = parcel.readString();
                share.A07 = parcel.readString();
                share.A0A = parcel.readString();
                ArrayList arrayListA0p = C18O.A0p(parcel, ShareMedia.class);
                C24750yX.A0K(arrayListA0p, "null cannot be cast to non-null type java.util.ArrayList<com.facebook.messaging.model.share.ShareMedia>");
                share.A04 = ImmutableList.copyOf((Collection) arrayListA0p);
                share.A0C = parcel.readString();
                ArrayList arrayListA0p2 = C18O.A0p(parcel, ShareProperty.class);
                C24750yX.A0K(arrayListA0p2, "null cannot be cast to non-null type java.util.ArrayList<com.facebook.messaging.model.share.ShareProperty>");
                share.A05 = ImmutableList.copyOf((Collection) arrayListA0p2);
                share.A02 = (OpenGraphActionRobotext) C18O.A07(parcel, OpenGraphActionRobotext.class);
                share.A06 = parcel.readString();
                share.A09 = parcel.readString();
                share.A00 = (CommerceData) C18O.A07(parcel, CommerceData.class);
                share.A03 = (SendTamXMAMessageParams) C18O.A07(parcel, SendTamXMAMessageParams.class);
                share.A08 = parcel.readString();
                share.A01 = (XMAInformTreatmentParams) C18O.A07(parcel, XMAInformTreatmentParams.class);
                share.A0J = parcel.readString();
                share.A0I = parcel.readString();
                share.A0F = parcel.readString();
                share.A0G = parcel.readString();
                share.A0E = parcel.readString();
                mediaPagerAdapter$MediaSaveState = share;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = mediaPagerAdapter$MediaSaveState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C24750yX.A0G(parcel, 0);
                ShareMedia shareMedia = new ShareMedia();
                shareMedia.A01 = parcel.readString();
                shareMedia.A00 = (ShareMedia.Type) C18O.A07(parcel, ShareMedia.Type.class);
                shareMedia.A03 = parcel.readString();
                shareMedia.A02 = parcel.readString();
                shareMedia.A04 = parcel.readString();
                mediaPagerAdapter$MediaSaveState = shareMedia;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = mediaPagerAdapter$MediaSaveState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 36:
                C24750yX.A0G(parcel, 0);
                ShareProperty shareProperty = new ShareProperty();
                shareProperty.A01 = parcel.readString();
                shareProperty.A02 = parcel.readString();
                shareProperty.A00 = parcel.readString();
                mediaPagerAdapter$MediaSaveState = shareProperty;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = mediaPagerAdapter$MediaSaveState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                AdsConversionsQPData adsConversionsQPData = new AdsConversionsQPData();
                adsConversionsQPData.A02 = ECI.A0x(parcel, adsConversionsQPData);
                adsConversionsQPData.A00 = parcel.readDouble();
                adsConversionsQPData.A03 = parcel.readString();
                if (parcel.readInt() == 0) {
                    adsConversionsQPData.A04 = null;
                } else {
                    adsConversionsQPData.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    adsConversionsQPData.A05 = null;
                } else {
                    adsConversionsQPData.A05 = parcel.readString();
                }
                adsConversionsQPData.A0F = ECI.A1X(parcel);
                if (parcel.readInt() == 0) {
                    adsConversionsQPData.A06 = null;
                } else {
                    adsConversionsQPData.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    adsConversionsQPData.A07 = null;
                } else {
                    adsConversionsQPData.A07 = parcel.readString();
                }
                adsConversionsQPData.A01 = parcel.readLong();
                if (parcel.readInt() == 0) {
                    adsConversionsQPData.A08 = null;
                } else {
                    adsConversionsQPData.A08 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    adsConversionsQPData.A09 = null;
                } else {
                    adsConversionsQPData.A09 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    adsConversionsQPData.A0A = null;
                } else {
                    adsConversionsQPData.A0A = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    adsConversionsQPData.A0B = null;
                } else {
                    adsConversionsQPData.A0B = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    adsConversionsQPData.A0C = null;
                } else {
                    adsConversionsQPData.A0C = parcel.readString();
                }
                adsConversionsQPData.A0D = parcel.readInt() != 0 ? parcel.readString() : null;
                adsConversionsQPData.A0E = C18P.A0j(parcel);
                parcelable = adsConversionsQPData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C24750yX.A0G(parcel, 0);
                BookingRequestDetail bookingRequestDetail = new BookingRequestDetail();
                bookingRequestDetail.A07 = parcel.readString();
                bookingRequestDetail.A08 = parcel.readString();
                String string24 = parcel.readString();
                EnumC40011Iya enumC40011Iya = EnumC40011Iya.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                if (string24 != null) {
                    enumC40011Iya = (EnumC40011Iya) EnumHelper.A00(string24, enumC40011Iya);
                }
                bookingRequestDetail.A01 = enumC40011Iya;
                bookingRequestDetail.A02 = parcel.readString();
                bookingRequestDetail.A00 = parcel.readLong();
                bookingRequestDetail.A05 = parcel.readString();
                bookingRequestDetail.A04 = parcel.readString();
                bookingRequestDetail.A03 = parcel.readString();
                bookingRequestDetail.A06 = parcel.readString();
                bookingRequestDetail.A09 = parcel.readString();
                bookingRequestDetail.A0A = parcel.readString();
                mediaPagerAdapter$MediaSaveState = bookingRequestDetail;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = mediaPagerAdapter$MediaSaveState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C24750yX.A0G(parcel, 0);
                audioData = new GroupThreadAssociatedObject(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                MarketplaceThreadData marketplaceThreadData = new MarketplaceThreadData();
                ClassLoader classLoaderA0Q = C18O.A0Q(marketplaceThreadData);
                ImmutableList immutableListCopyOf = null;
                if (parcel.readInt() == 0) {
                    marketplaceThreadData.A02 = null;
                } else {
                    marketplaceThreadData.A02 = (ProfileSellingInvoice) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    marketplaceThreadData.A00 = null;
                } else {
                    marketplaceThreadData.A00 = (MarketplaceThreadUserData) parcel.readParcelable(classLoaderA0Q);
                }
                marketplaceThreadData.A06 = AnonymousClass001.A1P(parcel.readInt(), 1);
                if (parcel.readInt() == 0) {
                    marketplaceThreadData.A04 = null;
                } else {
                    marketplaceThreadData.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    marketplaceThreadData.A05 = null;
                } else {
                    marketplaceThreadData.A05 = parcel.readString();
                }
                marketplaceThreadData.A07 = C18P.A1T(parcel);
                marketplaceThreadData.A08 = C18P.A1T(parcel);
                marketplaceThreadData.A09 = C18P.A1T(parcel);
                marketplaceThreadData.A0A = C18P.A1T(parcel);
                marketplaceThreadData.A0B = C18P.A1T(parcel);
                marketplaceThreadData.A0C = C18P.A1T(parcel);
                marketplaceThreadData.A0D = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    marketplaceThreadData.A01 = null;
                } else {
                    marketplaceThreadData.A01 = (MarketplaceThreadUserData) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() != 0) {
                    int i8 = parcel.readInt();
                    ArrayList arrayListA0u4 = AnonymousClass001.A0u(i8);
                    int iA013 = 0;
                    while (iA013 < i8) {
                        iA013 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u4, iA013);
                    }
                    immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0u4);
                }
                marketplaceThreadData.A03 = immutableListCopyOf;
                marketplaceThreadData.A0E = ECI.A1Z(parcel);
                parcelable = marketplaceThreadData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                MarketplaceThreadLabel marketplaceThreadLabel = new MarketplaceThreadLabel();
                marketplaceThreadLabel.A00 = ECI.A0x(parcel, marketplaceThreadLabel);
                marketplaceThreadLabel.A01 = parcel.readString();
                parcelable = marketplaceThreadLabel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                MarketplaceThreadUserData marketplaceThreadUserData = new MarketplaceThreadUserData();
                marketplaceThreadUserData.A09 = AnonymousClass001.A1P(ECI.A03(parcel, marketplaceThreadUserData), 1);
                marketplaceThreadUserData.A0A = ECI.A1Z(parcel);
                marketplaceThreadUserData.A01 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    marketplaceThreadUserData.A05 = null;
                } else {
                    marketplaceThreadUserData.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    marketplaceThreadUserData.A06 = null;
                } else {
                    marketplaceThreadUserData.A06 = parcel.readString();
                }
                marketplaceThreadUserData.A07 = parcel.readInt() != 0 ? parcel.readString() : null;
                marketplaceThreadUserData.A00 = parcel.readFloat();
                marketplaceThreadUserData.A02 = parcel.readInt();
                marketplaceThreadUserData.A03 = parcel.readInt();
                marketplaceThreadUserData.A08 = C18P.A0j(parcel);
                marketplaceThreadUserData.A04 = parcel.readLong();
                parcelable = marketplaceThreadUserData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                MentorshipThreadData mentorshipThreadData = new MentorshipThreadData();
                mentorshipThreadData.A00 = ECI.A03(parcel, mentorshipThreadData) == 0 ? null : parcel.readString();
                parcelable = mentorshipThreadData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 44:
                C24750yX.A0G(parcel, 0);
                MontageThreadPreview montageThreadPreview = new MontageThreadPreview();
                montageThreadPreview.A00 = parcel.readLong();
                String string25 = parcel.readString();
                if (string25 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                montageThreadPreview.A06 = string25;
                montageThreadPreview.A01 = (Attachment) C18O.A07(parcel, Attachment.class);
                montageThreadPreview.A07 = parcel.readString();
                montageThreadPreview.A08 = parcel.readString();
                Enum enumA06 = C51T.A06(parcel, C2A9.class);
                if (enumA06 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                montageThreadPreview.A02 = (C2A9) enumA06;
                montageThreadPreview.A05 = (MediaResource) C18O.A07(parcel, MediaResource.class);
                Parcelable parcelableA07 = C18O.A07(parcel, ParticipantInfo.class);
                if (parcelableA07 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                montageThreadPreview.A03 = (ParticipantInfo) parcelableA07;
                montageThreadPreview.A04 = (MontageMetadata) C18O.A07(parcel, MontageMetadata.class);
                mediaPagerAdapter$MediaSaveState = montageThreadPreview;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = mediaPagerAdapter$MediaSaveState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 45:
                NewFriendBumpThreadData newFriendBumpThreadData = new NewFriendBumpThreadData();
                AbstractC22353AkE.A1T(newFriendBumpThreadData);
                newFriendBumpThreadData.A00 = parcel.readLong();
                newFriendBumpThreadData.A01 = ECI.A1X(parcel);
                parcelable = newFriendBumpThreadData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 46:
                ProfessionalMetadata professionalMetadata = new ProfessionalMetadata();
                professionalMetadata.A00 = ECI.A03(parcel, professionalMetadata) == 0 ? null : parcel.readString();
                parcelable = professionalMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 47:
                ProfileSellingInvoice profileSellingInvoice = new ProfileSellingInvoice();
                profileSellingInvoice.A00 = ECI.A03(parcel, profileSellingInvoice) != 0 ? parcel.readString() : null;
                profileSellingInvoice.A01 = C18P.A0j(parcel);
                parcelable = profileSellingInvoice;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                RelatedPageThreadData relatedPageThreadData = new RelatedPageThreadData();
                ClassLoader classLoaderA0Q2 = C18O.A0Q(relatedPageThreadData);
                int iA022 = 0;
                ImmutableList immutableListCopyOf2 = null;
                if (parcel.readInt() == 0) {
                    relatedPageThreadData.A03 = null;
                } else {
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    int i9 = parcel.readInt();
                    for (int i10 = 0; i10 < i9; i10++) {
                        mapA0w2.put(parcel.readString(), parcel.readString());
                    }
                    relatedPageThreadData.A03 = ImmutableMap.copyOf((Map) mapA0w2);
                }
                if (parcel.readInt() == 0) {
                    relatedPageThreadData.A04 = null;
                } else {
                    relatedPageThreadData.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    relatedPageThreadData.A01 = null;
                } else {
                    int i11 = parcel.readInt();
                    ArrayList arrayListA0u5 = AnonymousClass001.A0u(i11);
                    for (int i12 = 0; i12 < i11; i12++) {
                        arrayListA0u5.add(EnumC32467FLj.values()[parcel.readInt()]);
                    }
                    relatedPageThreadData.A01 = ImmutableList.copyOf((Collection) arrayListA0u5);
                }
                if (parcel.readInt() == 0) {
                    relatedPageThreadData.A00 = null;
                } else {
                    relatedPageThreadData.A00 = (ThreadPageMessageAssignedAdmin) parcel.readParcelable(classLoaderA0Q2);
                }
                if (parcel.readInt() != 0) {
                    int i13 = parcel.readInt();
                    ArrayList arrayListA0u6 = AnonymousClass001.A0u(i13);
                    int iA014 = 0;
                    while (iA014 < i13) {
                        iA014 = C18O.A01(parcel, classLoaderA0Q2, arrayListA0u6, iA014);
                    }
                    immutableListCopyOf2 = ImmutableList.copyOf((Collection) arrayListA0u6);
                }
                relatedPageThreadData.A02 = immutableListCopyOf2;
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                int i14 = parcel.readInt();
                while (iA022 < i14) {
                    iA022 = C18O.A02(parcel, hashSetA0x2, iA022);
                }
                relatedPageThreadData.A05 = Collections.unmodifiableSet(hashSetA0x2);
                parcelable = relatedPageThreadData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 49:
                SyncedGroupData syncedGroupData = new SyncedGroupData();
                AbstractC22353AkE.A1T(syncedGroupData);
                syncedGroupData.A00 = parcel.readLong();
                syncedGroupData.A01 = ECJ.A0h(parcel);
                syncedGroupData.A02 = ECI.A1X(parcel);
                parcelable = syncedGroupData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                C24750yX.A0G(parcel, 0);
                ThreadBookingRequests threadBookingRequests = new ThreadBookingRequests();
                ImmutableMap.Builder builderA15 = ECF.A15();
                ImmutableMap.Builder builderA152 = ECF.A15();
                C4GG c4ggA0e = C18N.A0e(ThreadBookingRequests.A04);
                while (c4ggA0e.hasNext()) {
                    Object next2 = c4ggA0e.next();
                    builderA15.put(next2, AbstractC93744aC.A0W(parcel));
                    Parcelable parcelableA072 = C18O.A07(parcel, BookingRequestDetail.class);
                    if (parcelableA072 != null) {
                        builderA152.put(next2, parcelableA072);
                    }
                }
                threadBookingRequests.A00 = builderA15.build();
                threadBookingRequests.A01 = builderA152.build();
                threadBookingRequests.A03 = parcel.readString();
                threadBookingRequests.A02 = parcel.readString();
                mediaPagerAdapter$MediaSaveState = threadBookingRequests;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = mediaPagerAdapter$MediaSaveState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 51:
                ThreadConnectivityContextParam threadConnectivityContextParam = new ThreadConnectivityContextParam();
                threadConnectivityContextParam.A00 = ECI.A03(parcel, threadConnectivityContextParam) == 0 ? null : parcel.readString();
                threadConnectivityContextParam.A01 = parcel.readString();
                HashSet hashSetA0x3 = AnonymousClass001.A0x();
                int i15 = parcel.readInt();
                int iA023 = 0;
                while (iA023 < i15) {
                    iA023 = C18O.A02(parcel, hashSetA0x3, iA023);
                }
                threadConnectivityContextParam.A02 = Collections.unmodifiableSet(hashSetA0x3);
                parcelable = threadConnectivityContextParam;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 52:
                C24750yX.A0G(parcel, 0);
                ThreadEventReminder threadEventReminder = new ThreadEventReminder();
                String string26 = parcel.readString();
                if (string26 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                threadEventReminder.A06 = string26;
                threadEventReminder.A01 = parcel.readLong();
                threadEventReminder.A00 = parcel.readLong();
                threadEventReminder.A0B = AbstractC93754aD.A1T(parcel.readInt(), 1);
                String string27 = parcel.readString();
                if (string27 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                threadEventReminder.A09 = string27;
                int i16 = parcel.readInt();
                if (i16 != -1) {
                    ImmutableMap.Builder builderA153 = ECF.A15();
                    for (int i17 = 0; i17 < i16; i17++) {
                        Parcelable parcelableA073 = C18O.A07(parcel, UserKey.class);
                        if (parcelableA073 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        GraphQLStringDefUtil graphQLStringDefUtilA00 = GraphQLStringDefUtil.A00();
                        String string28 = parcel.readString();
                        if (string28 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        builderA153.put(parcelableA073, graphQLStringDefUtilA00.AVe("GraphQLLightweightEventGuestStatus", string28));
                    }
                    ImmutableMap immutableMapBuild = builderA153.build();
                    if (immutableMapBuild != null) {
                        threadEventReminder.A05 = immutableMapBuild;
                        threadEventReminder.A0A = C51T.A0L(parcel);
                        String string29 = parcel.readString();
                        if (string29 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        EnumC32494FMm enumC32494FMm = EnumC32494FMm.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                        EnumC32494FMm enumC32494FMm2 = (EnumC32494FMm) EnumHelper.A00(string29, enumC32494FMm);
                        if (enumC32494FMm2 == enumC32494FMm) {
                            enumC32494FMm2 = EnumC32494FMm.EVENT;
                        } else {
                            C24750yX.A0F(enumC32494FMm2);
                        }
                        threadEventReminder.A02 = enumC32494FMm2;
                        String string30 = parcel.readString();
                        if (string30 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        threadEventReminder.A07 = string30;
                        Parcelable parcelableA074 = C18O.A07(parcel, UserKey.class);
                        if (parcelableA074 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        threadEventReminder.A04 = (UserKey) parcelableA074;
                        Parcelable parcelableA075 = C18O.A07(parcel, ThreadKey.class);
                        if (parcelableA075 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        threadEventReminder.A03 = (ThreadKey) parcelableA075;
                        String string31 = parcel.readString();
                        if (string31 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        threadEventReminder.A08 = string31;
                        mediaPagerAdapter$MediaSaveState = threadEventReminder;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        audioData = mediaPagerAdapter$MediaSaveState;
                        synchronized (AnonymousClass085.A00) {
                        }
                    }
                }
                throw AnonymousClass001.A0P("Required value was null.");
            case 53:
                C24750yX.A0G(parcel, 0);
                ThreadGameData threadGameData = new ThreadGameData();
                threadGameData.A01 = parcel.readString();
                threadGameData.A00 = parcel.readInt();
                mediaPagerAdapter$MediaSaveState = threadGameData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = mediaPagerAdapter$MediaSaveState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 54:
                C24750yX.A0G(parcel, 0);
                ThreadJoinRequest threadJoinRequest = new ThreadJoinRequest();
                Parcelable parcelableA076 = C18O.A07(parcel, UserKey.class);
                if (parcelableA076 == null) {
                    throw AnonymousClass001.A0O();
                }
                threadJoinRequest.A03 = (UserKey) parcelableA076;
                threadJoinRequest.A01 = parcel.readLong();
                threadJoinRequest.A02 = (UserKey) C18O.A07(parcel, UserKey.class);
                threadJoinRequest.A00 = parcel.readInt();
                mediaPagerAdapter$MediaSaveState = threadJoinRequest;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = mediaPagerAdapter$MediaSaveState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 55:
                C24750yX.A0G(parcel, 0);
                ThreadMediaPreview threadMediaPreview = new ThreadMediaPreview();
                threadMediaPreview.A01 = (FL4) parcel.readSerializable();
                threadMediaPreview.A00 = (Uri) C18O.A07(parcel, Uri.class);
                mediaPagerAdapter$MediaSaveState = threadMediaPreview;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = mediaPagerAdapter$MediaSaveState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                ThreadMetadata threadMetadata = new ThreadMetadata();
                ClassLoader classLoaderA0Q3 = C18O.A0Q(threadMetadata);
                threadMetadata.A04 = AbstractC93754aD.A1R(parcel.readInt());
                if (parcel.readInt() == 0) {
                    threadMetadata.A03 = null;
                } else {
                    HashMap mapA0w3 = AnonymousClass001.A0w();
                    int i18 = parcel.readInt();
                    for (int i19 = 0; i19 < i18; i19++) {
                        mapA0w3.put(parcel.readString(), ThreadGameData.CREATOR.createFromParcel(parcel));
                    }
                    threadMetadata.A03 = ImmutableMap.copyOf((Map) mapA0w3);
                }
                threadMetadata.A02 = parcel.readInt() != 0 ? (MentorshipThreadData) parcel.readParcelable(classLoaderA0Q3) : null;
                threadMetadata.A00 = parcel.readInt();
                threadMetadata.A01 = (ThreadKey) ThreadKey.CREATOR.createFromParcel(parcel);
                parcelable = threadMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 57:
                ThreadPageMessageAssignedAdmin threadPageMessageAssignedAdmin = new ThreadPageMessageAssignedAdmin();
                threadPageMessageAssignedAdmin.A00 = ECI.A0x(parcel, threadPageMessageAssignedAdmin);
                threadPageMessageAssignedAdmin.A01 = parcel.readInt() != 0 ? parcel.readString() : null;
                threadPageMessageAssignedAdmin.A02 = C18P.A0j(parcel);
                parcelable = threadPageMessageAssignedAdmin;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 58:
                ThreadPageMessageCustomerTag threadPageMessageCustomerTag = new ThreadPageMessageCustomerTag();
                threadPageMessageCustomerTag.A01 = ECI.A0x(parcel, threadPageMessageCustomerTag);
                threadPageMessageCustomerTag.A02 = parcel.readString();
                threadPageMessageCustomerTag.A03 = parcel.readString();
                threadPageMessageCustomerTag.A00 = parcel.readInt() == 0 ? null : FMF.values()[parcel.readInt()];
                int iA024 = 0;
                threadPageMessageCustomerTag.A05 = AnonymousClass001.A1P(parcel.readInt(), 1);
                threadPageMessageCustomerTag.A06 = C18P.A1T(parcel);
                threadPageMessageCustomerTag.A07 = ECI.A1Y(parcel);
                HashSet hashSetA0x4 = AnonymousClass001.A0x();
                int i20 = parcel.readInt();
                while (iA024 < i20) {
                    iA024 = C18O.A02(parcel, hashSetA0x4, iA024);
                }
                threadPageMessageCustomerTag.A04 = Collections.unmodifiableSet(hashSetA0x4);
                parcelable = threadPageMessageCustomerTag;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 59:
                ThreadRtcRoomInfoData threadRtcRoomInfoData = new ThreadRtcRoomInfoData();
                threadRtcRoomInfoData.A00 = ECI.A03(parcel, threadRtcRoomInfoData);
                threadRtcRoomInfoData.A02 = parcel.readInt() != 0 ? parcel.readString() : null;
                threadRtcRoomInfoData.A03 = C18P.A0j(parcel);
                threadRtcRoomInfoData.A04 = parcel.readString();
                threadRtcRoomInfoData.A01 = parcel.readInt();
                HashSet hashSetA0x5 = AnonymousClass001.A0x();
                int i21 = parcel.readInt();
                int iA025 = 0;
                while (iA025 < i21) {
                    iA025 = C18O.A02(parcel, hashSetA0x5, iA025);
                }
                threadRtcRoomInfoData.A05 = Collections.unmodifiableSet(hashSetA0x5);
                parcelable = threadRtcRoomInfoData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 60:
                WorkchatSubthread workchatSubthread = new WorkchatSubthread();
                workchatSubthread.A07 = AnonymousClass001.A1P(ECI.A03(parcel, workchatSubthread), 1);
                workchatSubthread.A08 = ECI.A1Z(parcel);
                workchatSubthread.A01 = parcel.readLong();
                workchatSubthread.A02 = parcel.readLong();
                workchatSubthread.A04 = parcel.readInt() != 0 ? parcel.readString() : null;
                workchatSubthread.A05 = parcel.readString();
                workchatSubthread.A06 = C18P.A0j(parcel);
                workchatSubthread.A03 = parcel.readLong();
                workchatSubthread.A00 = parcel.readInt();
                parcelable = workchatSubthread;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 61:
                AdContextData adContextData = new AdContextData();
                ClassLoader classLoaderA0Q4 = C18O.A0Q(adContextData);
                if (parcel.readInt() == 0) {
                    adContextData.A02 = null;
                } else {
                    adContextData.A02 = AbstractC22359AkK.A0u(parcel, 6);
                }
                int i22 = parcel.readInt();
                ArrayList arrayListA0u7 = AnonymousClass001.A0u(i22);
                int iA026 = 0;
                int iA015 = 0;
                while (iA015 < i22) {
                    iA015 = C18O.A01(parcel, classLoaderA0Q4, arrayListA0u7, iA015);
                }
                adContextData.A01 = ImmutableList.copyOf((Collection) arrayListA0u7);
                if (parcel.readInt() == 0) {
                    adContextData.A03 = null;
                } else {
                    adContextData.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    adContextData.A04 = null;
                } else {
                    adContextData.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    adContextData.A05 = null;
                } else {
                    adContextData.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    adContextData.A06 = null;
                } else {
                    adContextData.A06 = parcel.readString();
                }
                adContextData.A0B = AnonymousClass001.A1P(parcel.readInt(), 1);
                if (parcel.readInt() == 0) {
                    adContextData.A00 = null;
                } else {
                    adContextData.A00 = (Uri) parcel.readParcelable(classLoaderA0Q4);
                }
                if (parcel.readInt() == 0) {
                    adContextData.A07 = null;
                } else {
                    adContextData.A07 = parcel.readString();
                }
                adContextData.A0C = C18P.A1T(parcel);
                adContextData.A0D = C18P.A1T(parcel);
                adContextData.A0E = ECI.A1Y(parcel);
                adContextData.A08 = parcel.readInt() != 0 ? parcel.readString() : null;
                adContextData.A09 = C18P.A0j(parcel);
                HashSet hashSetA0x6 = AnonymousClass001.A0x();
                int i23 = parcel.readInt();
                while (iA026 < i23) {
                    iA026 = C18O.A02(parcel, hashSetA0x6, iA026);
                }
                adContextData.A0A = Collections.unmodifiableSet(hashSetA0x6);
                parcelable = adContextData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 62:
                AdContextMediaAttachmentData adContextMediaAttachmentData = new AdContextMediaAttachmentData();
                adContextMediaAttachmentData.A00 = ECI.A03(parcel, adContextMediaAttachmentData) != 0 ? parcel.readString() : null;
                adContextMediaAttachmentData.A01 = C18P.A0j(parcel);
                HashSet hashSetA0x7 = AnonymousClass001.A0x();
                int i24 = parcel.readInt();
                int iA027 = 0;
                while (iA027 < i24) {
                    iA027 = C18O.A02(parcel, hashSetA0x7, iA027);
                }
                adContextMediaAttachmentData.A02 = Collections.unmodifiableSet(hashSetA0x7);
                parcelable = adContextMediaAttachmentData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                Float fValueOf = ECI.A01(parcel) == 0 ? null : Float.valueOf(parcel.readFloat());
                CameraPreviewConfig cameraPreviewConfig = new CameraPreviewConfig();
                cameraPreviewConfig.A00 = fValueOf;
                mediaPagerAdapter$MediaSaveState = cameraPreviewConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = mediaPagerAdapter$MediaSaveState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 64:
                MentionReshareModel mentionReshareModel = new MentionReshareModel();
                AbstractC22353AkE.A1T(mentionReshareModel);
                mentionReshareModel.A01 = (MontageUser) MontageUser.CREATOR.createFromParcel(parcel);
                mentionReshareModel.A00 = parcel.readFloat();
                mentionReshareModel.A02 = parcel.readString();
                parcelable = mentionReshareModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 65:
                C24750yX.A0G(parcel, 0);
                audioData = new StoryViewerOverlayTracker(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 66:
                StoryviewerModel storyviewerModel = new StoryviewerModel();
                ClassLoader classLoaderA0Q5 = C18O.A0Q(storyviewerModel);
                if (parcel.readInt() == 0) {
                    storyviewerModel.A02 = null;
                } else {
                    storyviewerModel.A02 = (StoryviewerReply) parcel.readParcelable(classLoaderA0Q5);
                }
                int iA028 = 0;
                storyviewerModel.A05 = AnonymousClass001.A1P(parcel.readInt(), 1);
                storyviewerModel.A06 = ECI.A1Y(parcel);
                storyviewerModel.A01 = parcel.readInt() != 0 ? (StoryViewerOverlayTracker) StoryViewerOverlayTracker.CREATOR.createFromParcel(parcel) : null;
                storyviewerModel.A00 = parcel.readInt();
                storyviewerModel.A03 = C18P.A0j(parcel);
                HashSet hashSetA0x8 = AnonymousClass001.A0x();
                int i25 = parcel.readInt();
                while (iA028 < i25) {
                    iA028 = C18O.A02(parcel, hashSetA0x8, iA028);
                }
                storyviewerModel.A04 = Collections.unmodifiableSet(hashSetA0x8);
                parcelable = storyviewerModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 67:
                StoryviewerReply storyviewerReply = new StoryviewerReply();
                storyviewerReply.A01 = ECI.A0x(parcel, storyviewerReply);
                storyviewerReply.A00 = parcel.readLong();
                parcelable = storyviewerReply;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 68:
                AudienceControlData audienceControlData = new AudienceControlData();
                if (ECI.A03(parcel, audienceControlData) == 0) {
                    audienceControlData.A00 = null;
                } else {
                    audienceControlData.A00 = parcel.readString();
                }
                audienceControlData.A01 = parcel.readString();
                audienceControlData.A07 = ECI.A1X(parcel);
                if (parcel.readInt() == 0) {
                    audienceControlData.A02 = null;
                } else {
                    audienceControlData.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    audienceControlData.A03 = null;
                } else {
                    audienceControlData.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    audienceControlData.A04 = null;
                } else {
                    audienceControlData.A04 = parcel.readString();
                }
                audienceControlData.A05 = parcel.readInt() != 0 ? parcel.readString() : null;
                audienceControlData.A06 = C18P.A0j(parcel);
                parcelable = audienceControlData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 69:
                InlineActivityInfo inlineActivityInfo = new InlineActivityInfo();
                if (ECI.A03(parcel, inlineActivityInfo) == 0) {
                    inlineActivityInfo.A00 = null;
                } else {
                    inlineActivityInfo.A00 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inlineActivityInfo.A01 = null;
                } else {
                    inlineActivityInfo.A01 = parcel.readString();
                }
                inlineActivityInfo.A02 = parcel.readInt() != 0 ? parcel.readString() : null;
                inlineActivityInfo.A03 = C18P.A0j(parcel);
                parcelable = inlineActivityInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 70:
                LightWeightReactionModel lightWeightReactionModel = new LightWeightReactionModel();
                lightWeightReactionModel.A00 = ECI.A03(parcel, lightWeightReactionModel);
                lightWeightReactionModel.A02 = parcel.readString();
                lightWeightReactionModel.A01 = parcel.readLong();
                parcelable = lightWeightReactionModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 71:
                ReactionStickerModel reactionStickerModel = new ReactionStickerModel();
                reactionStickerModel.A00 = ECI.A0x(parcel, reactionStickerModel);
                reactionStickerModel.A01 = parcel.readString();
                reactionStickerModel.A02 = parcel.readString();
                parcelable = reactionStickerModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 72:
                audioData = new StoryBucketLaunchConfig(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 73:
                ViewerInfo viewerInfo = new ViewerInfo();
                viewerInfo.A00 = ECI.A0x(parcel, viewerInfo);
                viewerInfo.A01 = ECJ.A0h(parcel);
                parcelable = viewerInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 74:
                FbSliderVoteModel fbSliderVoteModel = new FbSliderVoteModel();
                AbstractC22353AkE.A1T(fbSliderVoteModel);
                fbSliderVoteModel.A00 = parcel.readFloat();
                fbSliderVoteModel.A01 = parcel.readInt() == 0 ? null : (ViewerInfo) ViewerInfo.CREATOR.createFromParcel(parcel);
                parcelable = fbSliderVoteModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 75:
                FbSliderVotesModel fbSliderVotesModel = new FbSliderVotesModel();
                ClassLoader classLoaderA0Q6 = C18O.A0Q(fbSliderVotesModel);
                int iA016 = 0;
                fbSliderVotesModel.A03 = AbstractC93754aD.A1R(parcel.readInt());
                fbSliderVotesModel.A01 = parcel.readString();
                fbSliderVotesModel.A02 = ECJ.A0h(parcel);
                int i26 = parcel.readInt();
                ArrayList arrayListA0u8 = AnonymousClass001.A0u(i26);
                while (iA016 < i26) {
                    iA016 = C18O.A01(parcel, classLoaderA0Q6, arrayListA0u8, iA016);
                }
                fbSliderVotesModel.A00 = ImmutableList.copyOf((Collection) arrayListA0u8);
                parcelable = fbSliderVotesModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 76:
                MontagePostReliabilityLogging montagePostReliabilityLogging = new MontagePostReliabilityLogging();
                montagePostReliabilityLogging.A03 = ECI.A0x(parcel, montagePostReliabilityLogging);
                montagePostReliabilityLogging.A04 = parcel.readString();
                montagePostReliabilityLogging.A05 = parcel.readString();
                if (parcel.readInt() == 0) {
                    montagePostReliabilityLogging.A00 = null;
                } else {
                    montagePostReliabilityLogging.A00 = C6HV.values()[parcel.readInt()];
                }
                montagePostReliabilityLogging.A06 = parcel.readString();
                montagePostReliabilityLogging.A07 = parcel.readString();
                int iA029 = 0;
                if (parcel.readInt() == 0) {
                    montagePostReliabilityLogging.A01 = null;
                } else {
                    HashMap mapA0w4 = AnonymousClass001.A0w();
                    int i27 = parcel.readInt();
                    for (int i28 = 0; i28 < i27; i28++) {
                        mapA0w4.put(parcel.readString(), C18O.A0a(parcel));
                    }
                    montagePostReliabilityLogging.A01 = ImmutableMap.copyOf((Map) mapA0w4);
                }
                montagePostReliabilityLogging.A02 = parcel.readInt() != 0 ? AbstractC22359AkK.A0u(parcel, 4) : null;
                montagePostReliabilityLogging.A08 = parcel.readString();
                montagePostReliabilityLogging.A09 = parcel.readString();
                montagePostReliabilityLogging.A0A = C18P.A0j(parcel);
                montagePostReliabilityLogging.A0B = parcel.readString();
                HashSet hashSetA0x9 = AnonymousClass001.A0x();
                int i29 = parcel.readInt();
                while (iA029 < i29) {
                    iA029 = C18O.A02(parcel, hashSetA0x9, iA029);
                }
                montagePostReliabilityLogging.A0C = Collections.unmodifiableSet(hashSetA0x9);
                parcelable = montagePostReliabilityLogging;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 77:
                ArrayList arrayListA0u9 = null;
                Long lA0a5 = ECI.A01(parcel) == 0 ? null : C18O.A0a(parcel);
                if (parcel.readInt() == 0) {
                    arrayListA0u = null;
                } else {
                    int i30 = parcel.readInt();
                    arrayListA0u = AnonymousClass001.A0u(i30);
                    for (int i31 = 0; i31 != i30; i31++) {
                        C18N.A1R(arrayListA0u, parcel.readLong());
                    }
                }
                if (parcel.readInt() != 0) {
                    int i32 = parcel.readInt();
                    arrayListA0u9 = AnonymousClass001.A0u(i32);
                    for (int i33 = 0; i33 != i32; i33++) {
                        arrayListA0u9.add(EnumC40069Izj.valueOf(parcel.readString()));
                    }
                }
                audioData = new MessengerStoryCreationLoggerData(lA0a5, ECJ.A0c(parcel), arrayListA0u, arrayListA0u9);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 78:
                C24750yX.A0G(parcel, 0);
                audioData = new MessengerStoryViewerLoggerData(EnumC143056mU.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : C18O.A0a(parcel), parcel.readInt() != 0 ? C18O.A0a(parcel) : null, ECJ.A0c(parcel), parcel.readLong(), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 79:
                audioData = new IGCrossPostEligibleContent(AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 80:
                C24750yX.A0G(parcel, 0);
                audioData = new MontageBirthdayBucketPreview((User) C18O.A07(parcel, MontageBirthdayBucketPreview.class), parcel.readString(), parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 81:
                Parcelable parcelableA077 = C18O.A07(parcel, MontageBucketKey.class);
                Preconditions.checkNotNull(parcelableA077);
                audioData = new MontageBucket((MontageBucketKey) parcelableA077, (UserKey) C18O.A07(parcel, UserKey.class), C51T.A03(parcel, MontageCard.class), parcel.readString(), parcel.readInt(), C51T.A0L(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 82:
                C24750yX.A0G(parcel, 0);
                MontageBucketLooperLoggingItem montageBucketLooperLoggingItem = new MontageBucketLooperLoggingItem();
                montageBucketLooperLoggingItem.A03 = parcel.readLong();
                montageBucketLooperLoggingItem.A01 = parcel.readInt();
                montageBucketLooperLoggingItem.A02 = parcel.readInt();
                montageBucketLooperLoggingItem.A00 = parcel.readInt();
                mediaPagerAdapter$MediaSaveState = montageBucketLooperLoggingItem;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = mediaPagerAdapter$MediaSaveState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 83:
                C24750yX.A0G(parcel, 0);
                MontageInboxNuxItem montageInboxNuxItem = new MontageInboxNuxItem();
                ImmutableList immutableListA03 = C51T.A03(parcel, MontageCard.class);
                if (immutableListA03 == null) {
                    immutableListA03 = C18N.A0c();
                }
                montageInboxNuxItem.A00 = immutableListA03;
                montageInboxNuxItem.A01 = C51T.A0L(parcel);
                mediaPagerAdapter$MediaSaveState = montageInboxNuxItem;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = mediaPagerAdapter$MediaSaveState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 84:
                C24750yX.A0G(parcel, 0);
                audioData = new MontageNoteBucketPreview((Note) C18O.A07(parcel, MontageNoteBucketPreview.class), (User) C18O.A07(parcel, MontageNoteBucketPreview.class), EnumC51172Oe.valueOf(parcel.readString()), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 85:
                C24750yX.A0G(parcel, 0);
                audioData = new MontageSelfPogIGCrossPostBucketPreview((IGCrossPostEligibleContent) (parcel.readInt() == 0 ? null : IGCrossPostEligibleContent.CREATOR.createFromParcel(parcel)), (User) C18O.A07(parcel, MontageSelfPogIGCrossPostBucketPreview.class));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 86:
                FKP fkp = (FKP) C51T.A06(parcel, FKP.class);
                if (fkp == null) {
                    throw AnonymousClass001.A0P("Invalid art asset type: null");
                }
                int iOrdinal = fkp.ordinal();
                if (iOrdinal == 0) {
                    ImageAsset imageAsset = new ImageAsset(parcel, FKP.IMAGE);
                    imageAsset.A00 = parcel.readString();
                    mediaPagerAdapter$MediaSaveState = imageAsset;
                } else if (iOrdinal == 1) {
                    StickerAsset stickerAsset = new StickerAsset(parcel, FKP.STICKER);
                    stickerAsset.A00 = (Sticker) C18O.A07(parcel, Sticker.class);
                    mediaPagerAdapter$MediaSaveState = stickerAsset;
                } else {
                    if (iOrdinal != 2) {
                        throw C18O.A0W("Invalid art asset type: ", fkp.name());
                    }
                    TextAsset textAsset = new TextAsset(parcel, FKP.TEXT);
                    textAsset.A00 = parcel.readInt();
                    textAsset.A02 = (FKG) C51T.A06(parcel, FKG.class);
                    textAsset.A01 = (FontAsset) C18O.A07(parcel, FontAsset.class);
                    textAsset.A04 = parcel.readString();
                    textAsset.A03 = (EnumC32439FKg) C51T.A06(parcel, EnumC32439FKg.class);
                    mediaPagerAdapter$MediaSaveState = textAsset;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = mediaPagerAdapter$MediaSaveState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 87:
                ArtAssetDimensions artAssetDimensions = new ArtAssetDimensions();
                artAssetDimensions.A03 = parcel.readFloat();
                artAssetDimensions.A00 = parcel.readFloat();
                artAssetDimensions.A01 = parcel.readFloat();
                artAssetDimensions.A02 = parcel.readFloat();
                Enum enumA062 = C51T.A06(parcel, EnumC39770Iud.class);
                Preconditions.checkNotNull(enumA062);
                artAssetDimensions.A04 = (EnumC39770Iud) enumA062;
                Enum enumA063 = C51T.A06(parcel, FKQ.class);
                Preconditions.checkNotNull(enumA063);
                artAssetDimensions.A05 = (FKQ) enumA063;
                Enum enumA064 = C51T.A06(parcel, FKR.class);
                Preconditions.checkNotNull(enumA064);
                artAssetDimensions.A06 = (FKR) enumA064;
                parcelable = artAssetDimensions;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 88:
                ArtCategoryItem artCategoryItem = new ArtCategoryItem(parcel);
                artCategoryItem.A00 = C51T.A03(parcel, BaseItem.class);
                audioData = artCategoryItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 89:
                ArtItem artItem = new ArtItem(parcel);
                artItem.A05 = (Sticker) AbstractC93744aC.A0d(parcel, Sticker.class);
                artItem.A02 = (C40763JRi) AbstractC93744aC.A0d(parcel, C40763JRi.class);
                artItem.A03 = (EnumC39878IwN) AbstractC93744aC.A0d(parcel, EnumC39878IwN.class);
                artItem.A01 = (EnumC39884IwT) AbstractC93744aC.A0d(parcel, EnumC39884IwT.class);
                artItem.A00 = (FLH) AbstractC93744aC.A0d(parcel, FLH.class);
                Parcelable.Creator creator2 = ArtAsset.CREATOR;
                artItem.A06 = C51T.A01(parcel, creator2);
                artItem.A07 = C51T.A01(parcel, creator2);
                audioData = artItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                String string32 = parcel.readString();
                if (string32 == null) {
                    string32 = "";
                }
                String string33 = parcel.readString();
                if (string33 == null) {
                    string33 = "";
                }
                C8I3 c8i3 = (C8I3) C51T.A06(parcel, C8I3.class);
                if (c8i3 == null) {
                    c8i3 = C8I3.EFFECT;
                }
                String string34 = parcel.readString();
                if (string34 == null) {
                    string34 = "";
                }
                String string35 = parcel.readString();
                if (string35 == null) {
                    string35 = "";
                }
                audioData = new ArtPickerCategory(c8i3, string32, string33, string34, string35, C51T.A0L(parcel), C51T.A0L(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 91:
                ArtPickerSection artPickerSection = new ArtPickerSection();
                ArtPickerCategory artPickerCategory = (ArtPickerCategory) C18O.A07(parcel, ArtPickerCategory.class);
                artPickerCategory.getClass();
                artPickerSection.A00 = artPickerCategory;
                Parcelable[] parcelableArray = parcel.readParcelableArray(BaseItem.class.getClassLoader());
                parcelableArray.getClass();
                artPickerSection.A01 = ImmutableList.copyOf(Arrays.copyOf(parcelableArray, parcelableArray.length, BaseItem[].class));
                audioData = artPickerSection;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 92:
                CompositionInfo compositionInfo = new CompositionInfo();
                String string36 = parcel.readString();
                Integer[] numArrA00 = C0RG.A00(4);
                int length = numArrA00.length;
                int i34 = 0;
                while (true) {
                    if (i34 < length) {
                        num2 = numArrA00[i34];
                        if (!AbstractC33178FlF.A00(num2).equals(string36)) {
                            i34++;
                        }
                    } else {
                        num2 = C0RG.A0N;
                    }
                }
                compositionInfo.A0C = num2;
                String string37 = parcel.readString();
                Integer[] numArrA002 = C0RG.A00(7);
                int length2 = numArrA002.length;
                int i35 = 0;
                while (true) {
                    if (i35 < length2) {
                        num3 = numArrA002[i35];
                        if (!AbstractC33177FlE.A00(num3).equals(string37)) {
                            i35++;
                        }
                    } else {
                        num3 = C0RG.A0u;
                    }
                }
                compositionInfo.A0B = num3;
                compositionInfo.A00 = parcel.readInt();
                compositionInfo.A0E = parcel.readString();
                compositionInfo.A05 = parcel.readInt();
                compositionInfo.A06 = parcel.readInt();
                compositionInfo.A07 = parcel.readInt();
                compositionInfo.A09 = parcel.readInt();
                compositionInfo.A0L = parcel.readString();
                compositionInfo.A0A = parcel.readInt();
                compositionInfo.A0K = parcel.readString();
                compositionInfo.A0F = parcel.readString();
                compositionInfo.A0J = parcel.readString();
                String string38 = parcel.readString();
                if (string38 == null) {
                    string38 = "";
                }
                compositionInfo.A0D = string38;
                compositionInfo.A0I = parcel.readString();
                compositionInfo.A0G = parcel.readString();
                compositionInfo.A0H = parcel.readString();
                compositionInfo.A08 = parcel.readInt();
                compositionInfo.A01 = parcel.readInt();
                compositionInfo.A02 = parcel.readInt();
                compositionInfo.A03 = parcel.readInt();
                compositionInfo.A04 = parcel.readInt();
                parcelable = compositionInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 93:
                EffectAsset effectAsset = new EffectAsset();
                String string39 = parcel.readString();
                Preconditions.checkNotNull(string39);
                effectAsset.A08 = string39;
                effectAsset.A09 = parcel.readString();
                Enum enumA065 = C51T.A06(parcel, VersionedCapability.class);
                Preconditions.checkNotNull(enumA065);
                effectAsset.A04 = (VersionedCapability) enumA065;
                effectAsset.A05 = parcel.readString();
                effectAsset.A01 = parcel.readLong();
                effectAsset.A02 = parcel.readLong();
                String string40 = parcel.readString();
                Preconditions.checkNotNull(string40);
                effectAsset.A07 = string40;
                effectAsset.A00 = parcel.readInt();
                Enum enumA066 = C51T.A06(parcel, ARRequestAsset.CompressionMethod.class);
                Preconditions.checkNotNull(enumA066);
                effectAsset.A03 = (ARRequestAsset.CompressionMethod) enumA066;
                String string41 = parcel.readString();
                Preconditions.checkNotNull(string41);
                effectAsset.A06 = string41;
                parcelable = effectAsset;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 94:
                audioData = new EffectItem(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 95:
                EffectMetaData effectMetaData = new EffectMetaData();
                effectMetaData.A01 = (Sticker) C18O.A07(parcel, Sticker.class);
                effectMetaData.A00 = (Uri) C18O.A07(parcel, Uri.class);
                parcelable = effectMetaData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 96:
                MontageAddYoursSticker montageAddYoursSticker = new MontageAddYoursSticker();
                if (ECI.A03(parcel, montageAddYoursSticker) == 0) {
                    montageAddYoursSticker.A01 = null;
                } else {
                    montageAddYoursSticker.A01 = parcel.readString();
                }
                montageAddYoursSticker.A00 = parcel.readInt() != 0 ? (EJK) NQ3.A01(parcel) : null;
                parcelable = montageAddYoursSticker;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 97:
                MontageChannelSticker montageChannelSticker = new MontageChannelSticker();
                if (ECI.A03(parcel, montageChannelSticker) == 0) {
                    montageChannelSticker.A00 = null;
                } else {
                    montageChannelSticker.A00 = (MontageStickerOverlayBounds) MontageStickerOverlayBounds.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    montageChannelSticker.A02 = null;
                } else {
                    montageChannelSticker.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    montageChannelSticker.A03 = null;
                } else {
                    montageChannelSticker.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    montageChannelSticker.A01 = null;
                } else {
                    montageChannelSticker.A01 = AbstractC93744aC.A0W(parcel);
                }
                montageChannelSticker.A04 = parcel.readInt() != 0 ? parcel.readString() : null;
                montageChannelSticker.A05 = C18P.A0j(parcel);
                HashSet hashSetA0x10 = AnonymousClass001.A0x();
                int i36 = parcel.readInt();
                int iA0210 = 0;
                while (iA0210 < i36) {
                    iA0210 = C18O.A02(parcel, hashSetA0x10, iA0210);
                }
                montageChannelSticker.A06 = Collections.unmodifiableSet(hashSetA0x10);
                parcelable = montageChannelSticker;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 98:
                MontageCommunitySticker montageCommunitySticker = new MontageCommunitySticker();
                if (ECI.A03(parcel, montageCommunitySticker) == 0) {
                    montageCommunitySticker.A01 = null;
                } else {
                    montageCommunitySticker.A01 = parcel.readString();
                }
                montageCommunitySticker.A00 = parcel.readInt() != 0 ? (MontageStickerOverlayBounds) MontageStickerOverlayBounds.CREATOR.createFromParcel(parcel) : null;
                HashSet hashSetA0x11 = AnonymousClass001.A0x();
                int i37 = parcel.readInt();
                int iA0211 = 0;
                while (iA0211 < i37) {
                    iA0211 = C18O.A02(parcel, hashSetA0x11, iA0211);
                }
                montageCommunitySticker.A02 = Collections.unmodifiableSet(hashSetA0x11);
                parcelable = montageCommunitySticker;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 99:
                MontageEventsSticker montageEventsSticker = new MontageEventsSticker();
                montageEventsSticker.A0D = AnonymousClass001.A1P(ECI.A03(parcel, montageEventsSticker), 1);
                montageEventsSticker.A0E = ECI.A1Z(parcel);
                if (parcel.readInt() == 0) {
                    montageEventsSticker.A01 = null;
                } else {
                    montageEventsSticker.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    montageEventsSticker.A02 = null;
                } else {
                    montageEventsSticker.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    montageEventsSticker.A03 = null;
                } else {
                    montageEventsSticker.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    montageEventsSticker.A04 = null;
                } else {
                    montageEventsSticker.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    montageEventsSticker.A05 = null;
                } else {
                    montageEventsSticker.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    montageEventsSticker.A06 = null;
                } else {
                    montageEventsSticker.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    montageEventsSticker.A07 = null;
                } else {
                    montageEventsSticker.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    montageEventsSticker.A08 = null;
                } else {
                    montageEventsSticker.A08 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    montageEventsSticker.A09 = null;
                } else {
                    montageEventsSticker.A09 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    montageEventsSticker.A00 = null;
                } else {
                    montageEventsSticker.A00 = (MontageStickerOverlayBounds) MontageStickerOverlayBounds.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    montageEventsSticker.A0A = null;
                } else {
                    montageEventsSticker.A0A = parcel.readString();
                }
                montageEventsSticker.A0B = parcel.readInt() != 0 ? parcel.readString() : null;
                montageEventsSticker.A0C = C18P.A0j(parcel);
                parcelable = montageEventsSticker;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f1626$t) {
            case 0:
                return new ReshareHubTabModel[i];
            case 1:
                return new LocalMediaLoadResult[i];
            case 2:
                return new EncryptedPhotoUploadResult[i];
            case 3:
                return new MediaPagerAdapter$MediaSaveState[i];
            case 4:
                return new CommunityHighlightsMediaViewerArgs[i];
            case 5:
                return new SharedAlbumMediaViewerArgs[i];
            case 6:
                return new MediaViewerTheme[i];
            case 7:
                return new MemoryMessageContext[i];
            case 8:
                return new MemoriesTrayPogModel.Consent[i];
            case 9:
                return new MemoriesTrayPogModel.Memory[i];
            case 10:
                return new MemoryHiddenThreadModel[i];
            case 11:
                return new MemoryListItemModel[i];
            case 12:
            case 13:
                return new MemoryPostsendMessageModel[i];
            case 14:
            case 15:
                return new MemoryPresendMessageModel[i];
            case 16:
                return new MemoryViewModel[i];
            case 17:
                return new MessengerMemoriesNotification[i];
            case 18:
                return new MemoryShareMetadata[i];
            case 19:
                return new RingtoneInfo[i];
            case 20:
                return new AudioData[i];
            case 21:
                return new EphemeralMediaData[i];
            case 22:
                return new AttributionVisibility[i];
            case 23:
                return new ContentAppAttribution[i];
            case 24:
                return new MessageSuggestedReply[i];
            case 25:
                return new MessageMetadataAtTextRange[i];
            case 26:
                return new GenericAdminMessageInfo[i];
            case 27:
                return new GenericAdminMessageInfo.AdProperties[i];
            case 28:
                return new ProfileRange[i];
            case 29:
                return new PaymentRequestData[i];
            case 30:
                return new PaymentTransactionData[i];
            case 31:
                return new MessagePlatformChatEntity[i];
            case 32:
                return new MessagePlatformPersona[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new SentShareAttachment[i];
            case 34:
                return new Share[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new ShareMedia[i];
            case 36:
                return new ShareProperty[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new AdsConversionsQPData[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new BookingRequestDetail[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new GroupThreadAssociatedObject[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new MarketplaceThreadData[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new MarketplaceThreadLabel[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new MarketplaceThreadUserData[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new MentorshipThreadData[i];
            case 44:
                return new MontageThreadPreview[i];
            case 45:
                return new NewFriendBumpThreadData[i];
            case 46:
                return new ProfessionalMetadata[i];
            case 47:
                return new ProfileSellingInvoice[i];
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new RelatedPageThreadData[i];
            case 49:
                return new SyncedGroupData[i];
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new ThreadBookingRequests[i];
            case 51:
                return new ThreadConnectivityContextParam[i];
            case 52:
                return new ThreadEventReminder[i];
            case 53:
                return new ThreadGameData[i];
            case 54:
                return new ThreadJoinRequest[i];
            case 55:
                return new ThreadMediaPreview[i];
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return new ThreadMetadata[i];
            case 57:
                return new ThreadPageMessageAssignedAdmin[i];
            case 58:
                return new ThreadPageMessageCustomerTag[i];
            case 59:
                return new ThreadRtcRoomInfoData[i];
            case 60:
                return new WorkchatSubthread[i];
            case 61:
                return new AdContextData[i];
            case 62:
                return new AdContextMediaAttachmentData[i];
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return new CameraPreviewConfig[i];
            case 64:
                return new MentionReshareModel[i];
            case 65:
                return new StoryViewerOverlayTracker[i];
            case 66:
                return new StoryviewerModel[i];
            case 67:
                return new StoryviewerReply[i];
            case 68:
                return new AudienceControlData[i];
            case 69:
                return new InlineActivityInfo[i];
            case 70:
                return new LightWeightReactionModel[i];
            case 71:
                return new ReactionStickerModel[i];
            case 72:
                return new StoryBucketLaunchConfig[i];
            case 73:
                return new ViewerInfo[i];
            case 74:
                return new FbSliderVoteModel[i];
            case 75:
                return new FbSliderVotesModel[i];
            case 76:
                return new MontagePostReliabilityLogging[i];
            case 77:
                return new MessengerStoryCreationLoggerData[i];
            case 78:
                return new MessengerStoryViewerLoggerData[i];
            case 79:
                return new IGCrossPostEligibleContent[i];
            case 80:
                return new MontageBirthdayBucketPreview[i];
            case 81:
                return new MontageBucket[i];
            case 82:
                return new MontageBucketLooperLoggingItem[i];
            case 83:
                return new MontageInboxNuxItem[i];
            case 84:
                return new MontageNoteBucketPreview[i];
            case 85:
                return new MontageSelfPogIGCrossPostBucketPreview[i];
            case 86:
                return new ArtAsset[i];
            case 87:
                return new ArtAssetDimensions[i];
            case 88:
                return new ArtCategoryItem[i];
            case 89:
                return new ArtItem[i];
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new ArtPickerCategory[i];
            case 91:
                return new ArtPickerSection[i];
            case 92:
                return new CompositionInfo[i];
            case 93:
                return new EffectAsset[i];
            case 94:
                return new EffectItem[i];
            case 95:
                return new EffectMetaData[i];
            case 96:
                return new MontageAddYoursSticker[i];
            case 97:
                return new MontageChannelSticker[i];
            case 98:
                return new MontageCommunitySticker[i];
            case 99:
                return new MontageEventsSticker[i];
            default:
                return C18N.A1Z();
        }
    }
}
