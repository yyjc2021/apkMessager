package p000X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.audience.model.interfaces.DirectShareAudience;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.composer.media.ComposerMedia;
import com.facebook.crossposting.ipc.CxpDownstreamUseXpostMetadata;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.events.story.ipc.EventsInspirationConfiguration;
import com.facebook.graphql.model.GraphQLTextWithEntities;
import com.facebook.groups.share.api.config.GroupInspirationConfiguration;
import com.facebook.inspiration.audiosharing.model.AudioTranscriptionTokenParam;
import com.facebook.inspiration.model.InspirationVideoTemplateTransitionContext;
import com.facebook.inspiration.model.InspirationVideoTemplateVideoTrack;
import com.facebook.inspiration.model.InspirationVideoTemplateVideoTransition;
import com.facebook.inspiration.model.InspirationWeekdayStickerModel;
import com.facebook.inspiration.model.LiveBloksStickersModel;
import com.facebook.inspiration.model.PendingStoryShortcutAudience;
import com.facebook.inspiration.model.RemoteAutoCreatedReelMediaItem;
import com.facebook.inspiration.model.SoundSyncState;
import com.facebook.inspiration.model.SubscribeStickerModel;
import com.facebook.inspiration.model.SuggestionComponentModel;
import com.facebook.inspiration.model.VideoSegmentContext;
import com.facebook.inspiration.model.attribution.AttributedAsset;
import com.facebook.inspiration.model.attribution.InspirationEffectAttribution;
import com.facebook.inspiration.model.attribution.License;
import com.facebook.inspiration.model.fonts.InspirationFont;
import com.facebook.inspiration.model.movableoverlay.AddYoursParticipationInfo;
import com.facebook.inspiration.model.movableoverlay.AddYoursTemplateParticipationInfo;
import com.facebook.inspiration.model.movableoverlay.AddYoursTemplatePinnedElement;
import com.facebook.inspiration.model.movableoverlay.AddYoursTemplateTileImpression;
import com.facebook.inspiration.model.movableoverlay.CreateStickerInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationAIGeneratedTextInputParams;
import com.facebook.inspiration.model.movableoverlay.InspirationAIStylesInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationAnswerReshareInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationBloksStickerInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationC50PostLinkStickerInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationChannelMessageReshareInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationChannelReshareInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationCommentReshareOverlayInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationCommunityReshareInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationDoodleParams;
import com.facebook.inspiration.model.movableoverlay.InspirationDoodleState;
import com.facebook.inspiration.model.movableoverlay.InspirationEventInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationFeelingsInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationForSaleStickerInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationFundraiserInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationFundraiserReshareInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationGiphyInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationGraphQLTextWithEntities;
import com.facebook.inspiration.model.movableoverlay.InspirationGroupEntityReshareInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationHashtagStickerOverlayInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationInitialTextToolTextParams;
import com.facebook.inspiration.model.movableoverlay.InspirationLazyStickerStyleInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationLinkInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayAvatarStickerInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayChannelInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayChannelMessageInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayCommunityInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayEmojiStickerInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayEventInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayFeedRemixStickerInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayFeelingsInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayFundraiserInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayGenericInteractiveStickerInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayGroupEntityInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayGroupInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayLinkInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayParamInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayParamsHolder;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayPhotoStickerInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayProductInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayStaticStickerInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlaySubscribeStickerInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayTryMetaAiImagineInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayWhatsappInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationPollInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationPostAndStoryReshareInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationProductInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationReactionInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationReshareBackgroundCreationInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationReshareHeaderInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationReshareInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationReshareLinkInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationReshareMediaInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationStaticStickerInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationStaticStickerReshareInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationStickerDrawableParams;
import com.facebook.inspiration.model.movableoverlay.InspirationStickerLocationInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationStickerNameInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationStickerParams;
import com.facebook.inspiration.model.movableoverlay.InspirationTagStickerOverlayInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationTextMention;
import com.facebook.inspiration.model.movableoverlay.InspirationTextParams;
import com.facebook.inspiration.model.movableoverlay.InspirationTextState;
import com.facebook.inspiration.model.movableoverlay.InspirationTextStyle;
import com.facebook.inspiration.model.movableoverlay.InspirationVoterRegistrationInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationWeatherInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationWhatsappInfo;
import com.facebook.inspiration.model.movableoverlay.SnapbackStrategy;
import com.facebook.inspiration.model.movableoverlay.TextToolActiveState;
import com.facebook.inspiration.model.movableoverlay.VideoMediaStickerMeta;
import com.facebook.inspiration.model.movableoverlay.VideoMediaTextMeta;
import com.facebook.inspiration.model.movableoverlay.caption.InspirationCaptionStickerInfo;
import com.facebook.inspiration.model.movableoverlay.common.InspirationOverlayPosition;
import com.facebook.inspiration.model.movableoverlay.music.InspirationMusicStickerInfo;
import com.facebook.inspiration.model.movableoverlay.timedelements.InspirationTimedElementParams;
import com.facebook.inspiration.model.multimedia.InspirationMultimediaBackupData;
import com.facebook.inspiration.model.pagescta.InspirationPagesCtaModel;
import com.facebook.inspiration.model.pagescta.InspirationPagesCtaParams;
import com.facebook.inspiration.model.pagescta.InspirationPagesStructuredCtaModel;
import com.facebook.inspiration.mvabigrocks.model.TextAudioMVAFileRefs;
import com.facebook.inspiration.reshare.ipc.ReshareToStoryMetadata;
import com.facebook.ipc.composer.model.ComposerLocation;
import com.facebook.ipc.composer.model.ComposerPageTargetData;
import com.facebook.ipc.composer.model.DateStickerOverlay;
import com.facebook.ipc.inspiration.config.rms.MediaStickerPlaceholderModel;
import com.facebook.ipc.media.data.metaverse.MetaGalleryMetadata;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.photos.creativeediting.model.MusicTrackParams;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;
import com.facebook.smartcapture.logging.C0251MC;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.QqH */
/* loaded from: classes10.dex */
public final class C54145QqH implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f3138$t;

    public C54145QqH(int i) {
        this.f3138$t = i;
    }

    public static PhX A00(Parcel parcel) {
        if (parcel.readInt() != 0) {
            return PhX.values()[parcel.readInt()];
        }
        return null;
    }

    public static InspirationOverlayPosition A01(Parcel parcel) {
        return (InspirationOverlayPosition) InspirationOverlayPosition.CREATOR.createFromParcel(parcel);
    }

    public static InspirationOverlayPosition A02(Parcel parcel) {
        if (parcel.readInt() != 0) {
            return (InspirationOverlayPosition) InspirationOverlayPosition.CREATOR.createFromParcel(parcel);
        }
        return null;
    }

    public static InspirationOverlayPosition A03(Parcel parcel, int i) {
        if (i == 0) {
            return null;
        }
        return (InspirationOverlayPosition) InspirationOverlayPosition.CREATOR.createFromParcel(parcel);
    }

    public static C54145QqH A04(int i) {
        return new C54145QqH(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object A05(Parcel parcel, int i) {
        ReshareToStoryMetadata reshareToStoryMetadata;
        switch (i) {
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                InspirationOverlayFundraiserInfo inspirationOverlayFundraiserInfo = new InspirationOverlayFundraiserInfo();
                inspirationOverlayFundraiserInfo.A03 = ECI.A0x(parcel, inspirationOverlayFundraiserInfo);
                inspirationOverlayFundraiserInfo.A04 = parcel.readString();
                inspirationOverlayFundraiserInfo.A05 = parcel.readString();
                inspirationOverlayFundraiserInfo.A00 = parcel.readInt();
                inspirationOverlayFundraiserInfo.A02 = parcel.readInt() != 0 ? A01(parcel) : null;
                inspirationOverlayFundraiserInfo.A01 = A00(parcel);
                HashSet hashSetA0x = AnonymousClass001.A0x();
                int i2 = parcel.readInt();
                for (int i3 = 0; i3 < i2; i3++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x);
                }
                inspirationOverlayFundraiserInfo.A06 = Collections.unmodifiableSet(hashSetA0x);
                reshareToStoryMetadata = inspirationOverlayFundraiserInfo;
                break;
            case 51:
                InspirationOverlayGenericInteractiveStickerInfo inspirationOverlayGenericInteractiveStickerInfo = new InspirationOverlayGenericInteractiveStickerInfo();
                inspirationOverlayGenericInteractiveStickerInfo.A01 = ECI.A03(parcel, inspirationOverlayGenericInteractiveStickerInfo) != 0 ? A01(parcel) : null;
                inspirationOverlayGenericInteractiveStickerInfo.A00 = A00(parcel);
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                int i4 = parcel.readInt();
                for (int i5 = 0; i5 < i4; i5++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x2);
                }
                inspirationOverlayGenericInteractiveStickerInfo.A02 = Collections.unmodifiableSet(hashSetA0x2);
                reshareToStoryMetadata = inspirationOverlayGenericInteractiveStickerInfo;
                break;
            case 52:
                InspirationOverlayGroupEntityInfo inspirationOverlayGroupEntityInfo = new InspirationOverlayGroupEntityInfo();
                inspirationOverlayGroupEntityInfo.A03 = ECI.A0x(parcel, inspirationOverlayGroupEntityInfo);
                inspirationOverlayGroupEntityInfo.A00 = parcel.readInt();
                inspirationOverlayGroupEntityInfo.A04 = parcel.readString();
                inspirationOverlayGroupEntityInfo.A05 = parcel.readString();
                inspirationOverlayGroupEntityInfo.A01 = parcel.readInt();
                inspirationOverlayGroupEntityInfo.A02 = A03(parcel, parcel.readInt());
                HashSet hashSetA0x3 = AnonymousClass001.A0x();
                int i6 = parcel.readInt();
                for (int i7 = 0; i7 < i6; i7++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x3);
                }
                inspirationOverlayGroupEntityInfo.A06 = Collections.unmodifiableSet(hashSetA0x3);
                reshareToStoryMetadata = inspirationOverlayGroupEntityInfo;
                break;
            case 53:
                InspirationOverlayGroupInfo inspirationOverlayGroupInfo = new InspirationOverlayGroupInfo();
                inspirationOverlayGroupInfo.A01 = ECI.A0x(parcel, inspirationOverlayGroupInfo);
                inspirationOverlayGroupInfo.A02 = parcel.readString();
                inspirationOverlayGroupInfo.A00 = A03(parcel, parcel.readInt());
                HashSet hashSetA0x4 = AnonymousClass001.A0x();
                int i8 = parcel.readInt();
                for (int i9 = 0; i9 < i8; i9++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x4);
                }
                inspirationOverlayGroupInfo.A03 = Collections.unmodifiableSet(hashSetA0x4);
                reshareToStoryMetadata = inspirationOverlayGroupInfo;
                break;
            case 54:
                InspirationOverlayLinkInfo inspirationOverlayLinkInfo = new InspirationOverlayLinkInfo();
                inspirationOverlayLinkInfo.A00 = A03(parcel, ECI.A03(parcel, inspirationOverlayLinkInfo));
                inspirationOverlayLinkInfo.A01 = parcel.readString();
                HashSet hashSetA0x5 = AnonymousClass001.A0x();
                int i10 = parcel.readInt();
                for (int i11 = 0; i11 < i10; i11++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x5);
                }
                inspirationOverlayLinkInfo.A02 = Collections.unmodifiableSet(hashSetA0x5);
                reshareToStoryMetadata = inspirationOverlayLinkInfo;
                break;
            case 55:
                InspirationOverlayParamInfo inspirationOverlayParamInfo = new InspirationOverlayParamInfo();
                ClassLoader classLoaderA0Q = C18O.A0Q(inspirationOverlayParamInfo);
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A00 = null;
                } else {
                    inspirationOverlayParamInfo.A00 = (AddYoursParticipationInfo) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A01 = null;
                } else {
                    inspirationOverlayParamInfo.A01 = (AddYoursTemplateParticipationInfo) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A0D = null;
                } else {
                    inspirationOverlayParamInfo.A0D = (InspirationOverlayFeedRemixStickerInfo) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A0G = null;
                } else {
                    inspirationOverlayParamInfo.A0G = (InspirationOverlayGenericInteractiveStickerInfo) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A02 = null;
                } else {
                    inspirationOverlayParamInfo.A02 = (InspirationAIStylesInfo) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A03 = null;
                } else {
                    inspirationOverlayParamInfo.A03 = (InspirationBloksStickerInfo) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A04 = null;
                } else {
                    inspirationOverlayParamInfo.A04 = (InspirationC50PostLinkStickerInfo) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A05 = null;
                } else {
                    inspirationOverlayParamInfo.A05 = (InspirationCommentReshareOverlayInfo) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A06 = null;
                } else {
                    inspirationOverlayParamInfo.A06 = (InspirationHashtagStickerOverlayInfo) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A0V = null;
                } else {
                    inspirationOverlayParamInfo.A0V = (InspirationMusicStickerInfo) InspirationMusicStickerInfo.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A07 = null;
                } else {
                    inspirationOverlayParamInfo.A07 = (InspirationOverlayAvatarStickerInfo) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A08 = null;
                } else {
                    inspirationOverlayParamInfo.A08 = (InspirationOverlayChannelInfo) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A09 = null;
                } else {
                    inspirationOverlayParamInfo.A09 = (InspirationOverlayChannelMessageInfo) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A0A = null;
                } else {
                    inspirationOverlayParamInfo.A0A = (InspirationOverlayCommunityInfo) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A0B = null;
                } else {
                    inspirationOverlayParamInfo.A0B = (InspirationOverlayEmojiStickerInfo) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A0C = null;
                } else {
                    inspirationOverlayParamInfo.A0C = (InspirationOverlayEventInfo) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A0E = null;
                } else {
                    inspirationOverlayParamInfo.A0E = (InspirationOverlayFeelingsInfo) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A0F = null;
                } else {
                    inspirationOverlayParamInfo.A0F = (InspirationOverlayFundraiserInfo) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A0H = null;
                } else {
                    inspirationOverlayParamInfo.A0H = (InspirationOverlayGroupEntityInfo) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A0I = null;
                } else {
                    inspirationOverlayParamInfo.A0I = (InspirationOverlayGroupInfo) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A0K = null;
                } else {
                    inspirationOverlayParamInfo.A0K = (InspirationOverlayPhotoStickerInfo) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A0L = null;
                } else {
                    inspirationOverlayParamInfo.A0L = (InspirationOverlayProductInfo) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A0M = null;
                } else {
                    inspirationOverlayParamInfo.A0M = (InspirationOverlayStaticStickerInfo) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A0J = null;
                } else {
                    inspirationOverlayParamInfo.A0J = (InspirationOverlayLinkInfo) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A0P = null;
                } else {
                    inspirationOverlayParamInfo.A0P = (InspirationOverlayWhatsappInfo) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A0N = null;
                } else {
                    inspirationOverlayParamInfo.A0N = (InspirationOverlaySubscribeStickerInfo) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A0O = null;
                } else {
                    inspirationOverlayParamInfo.A0O = (InspirationOverlayTryMetaAiImagineInfo) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A0Q = null;
                } else {
                    inspirationOverlayParamInfo.A0Q = (InspirationPollInfo) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A0R = null;
                } else {
                    inspirationOverlayParamInfo.A0R = (InspirationReactionInfo) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A0S = null;
                } else {
                    inspirationOverlayParamInfo.A0S = (InspirationReshareInfo) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamInfo.A0T = null;
                } else {
                    inspirationOverlayParamInfo.A0T = (InspirationTagStickerOverlayInfo) parcel.readParcelable(classLoaderA0Q);
                }
                inspirationOverlayParamInfo.A0U = parcel.readInt() != 0 ? (InspirationVoterRegistrationInfo) parcel.readParcelable(classLoaderA0Q) : null;
                reshareToStoryMetadata = inspirationOverlayParamInfo;
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                InspirationOverlayParamsHolder inspirationOverlayParamsHolder = new InspirationOverlayParamsHolder();
                ClassLoader classLoaderA0Q2 = C18O.A0Q(inspirationOverlayParamsHolder);
                if (parcel.readInt() == 0) {
                    inspirationOverlayParamsHolder.A00 = null;
                } else {
                    inspirationOverlayParamsHolder.A00 = (InspirationStickerParams) parcel.readParcelable(classLoaderA0Q2);
                }
                inspirationOverlayParamsHolder.A01 = parcel.readInt() != 0 ? (InspirationTextParams) parcel.readParcelable(classLoaderA0Q2) : null;
                reshareToStoryMetadata = inspirationOverlayParamsHolder;
                break;
            case 57:
                InspirationOverlayPhotoStickerInfo inspirationOverlayPhotoStickerInfo = new InspirationOverlayPhotoStickerInfo();
                inspirationOverlayPhotoStickerInfo.A00 = A03(parcel, ECI.A03(parcel, inspirationOverlayPhotoStickerInfo));
                HashSet hashSetA0x6 = AnonymousClass001.A0x();
                int i12 = parcel.readInt();
                for (int i13 = 0; i13 < i12; i13++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x6);
                }
                inspirationOverlayPhotoStickerInfo.A01 = Collections.unmodifiableSet(hashSetA0x6);
                reshareToStoryMetadata = inspirationOverlayPhotoStickerInfo;
                break;
            case 58:
                InspirationOverlayProductInfo inspirationOverlayProductInfo = new InspirationOverlayProductInfo();
                inspirationOverlayProductInfo.A01 = ECI.A0x(parcel, inspirationOverlayProductInfo);
                inspirationOverlayProductInfo.A02 = parcel.readString();
                inspirationOverlayProductInfo.A00 = parcel.readInt();
                reshareToStoryMetadata = inspirationOverlayProductInfo;
                break;
            case 59:
                InspirationOverlayStaticStickerInfo inspirationOverlayStaticStickerInfo = new InspirationOverlayStaticStickerInfo();
                inspirationOverlayStaticStickerInfo.A01 = ECI.A03(parcel, inspirationOverlayStaticStickerInfo) != 0 ? A01(parcel) : null;
                inspirationOverlayStaticStickerInfo.A02 = parcel.readString();
                inspirationOverlayStaticStickerInfo.A03 = parcel.readString();
                inspirationOverlayStaticStickerInfo.A00 = A00(parcel);
                HashSet hashSetA0x7 = AnonymousClass001.A0x();
                int i14 = parcel.readInt();
                for (int i15 = 0; i15 < i14; i15++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x7);
                }
                inspirationOverlayStaticStickerInfo.A04 = Collections.unmodifiableSet(hashSetA0x7);
                reshareToStoryMetadata = inspirationOverlayStaticStickerInfo;
                break;
            case 60:
                InspirationOverlaySubscribeStickerInfo inspirationOverlaySubscribeStickerInfo = new InspirationOverlaySubscribeStickerInfo();
                inspirationOverlaySubscribeStickerInfo.A00 = A03(parcel, ECI.A03(parcel, inspirationOverlaySubscribeStickerInfo));
                HashSet hashSetA0x8 = AnonymousClass001.A0x();
                int i16 = parcel.readInt();
                for (int i17 = 0; i17 < i16; i17++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x8);
                }
                inspirationOverlaySubscribeStickerInfo.A01 = Collections.unmodifiableSet(hashSetA0x8);
                reshareToStoryMetadata = inspirationOverlaySubscribeStickerInfo;
                break;
            case 61:
                InspirationOverlayTryMetaAiImagineInfo inspirationOverlayTryMetaAiImagineInfo = new InspirationOverlayTryMetaAiImagineInfo();
                inspirationOverlayTryMetaAiImagineInfo.A00 = A03(parcel, ECI.A03(parcel, inspirationOverlayTryMetaAiImagineInfo));
                inspirationOverlayTryMetaAiImagineInfo.A01 = parcel.readString();
                HashSet hashSetA0x9 = AnonymousClass001.A0x();
                int i18 = parcel.readInt();
                for (int i19 = 0; i19 < i18; i19++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x9);
                }
                inspirationOverlayTryMetaAiImagineInfo.A02 = Collections.unmodifiableSet(hashSetA0x9);
                reshareToStoryMetadata = inspirationOverlayTryMetaAiImagineInfo;
                break;
            case 62:
                InspirationOverlayWhatsappInfo inspirationOverlayWhatsappInfo = new InspirationOverlayWhatsappInfo();
                inspirationOverlayWhatsappInfo.A00 = A03(parcel, ECI.A03(parcel, inspirationOverlayWhatsappInfo));
                inspirationOverlayWhatsappInfo.A01 = parcel.readString();
                HashSet hashSetA0x10 = AnonymousClass001.A0x();
                int i20 = parcel.readInt();
                for (int i21 = 0; i21 < i20; i21++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x10);
                }
                inspirationOverlayWhatsappInfo.A02 = Collections.unmodifiableSet(hashSetA0x10);
                reshareToStoryMetadata = inspirationOverlayWhatsappInfo;
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                InspirationPollInfo inspirationPollInfo = new InspirationPollInfo();
                if (ECI.A03(parcel, inspirationPollInfo) == 0) {
                    inspirationPollInfo.A09 = null;
                } else {
                    inspirationPollInfo.A09 = C18O.A0a(parcel);
                }
                inspirationPollInfo.A0A = parcel.readString();
                inspirationPollInfo.A0B = parcel.readString();
                inspirationPollInfo.A05 = parcel.readInt();
                inspirationPollInfo.A0C = parcel.readString();
                inspirationPollInfo.A0D = parcel.readString();
                inspirationPollInfo.A0I = AnonymousClass001.A1P(parcel.readInt(), 1);
                inspirationPollInfo.A0J = ECI.A1Y(parcel);
                inspirationPollInfo.A08 = parcel.readInt() != 0 ? A01(parcel) : null;
                inspirationPollInfo.A0E = parcel.readString();
                inspirationPollInfo.A00 = parcel.readFloat();
                inspirationPollInfo.A01 = parcel.readFloat();
                inspirationPollInfo.A02 = parcel.readFloat();
                inspirationPollInfo.A03 = parcel.readFloat();
                inspirationPollInfo.A0F = parcel.readString();
                inspirationPollInfo.A04 = parcel.readFloat();
                inspirationPollInfo.A0G = parcel.readString();
                inspirationPollInfo.A07 = A00(parcel);
                inspirationPollInfo.A06 = parcel.readInt();
                HashSet hashSetA0x11 = AnonymousClass001.A0x();
                int i22 = parcel.readInt();
                for (int i23 = 0; i23 < i22; i23++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x11);
                }
                inspirationPollInfo.A0H = Collections.unmodifiableSet(hashSetA0x11);
                reshareToStoryMetadata = inspirationPollInfo;
                break;
            case 64:
                InspirationPostAndStoryReshareInfo inspirationPostAndStoryReshareInfo = new InspirationPostAndStoryReshareInfo();
                ClassLoader classLoaderA0Q3 = C18O.A0Q(inspirationPostAndStoryReshareInfo);
                if (parcel.readInt() == 0) {
                    inspirationPostAndStoryReshareInfo.A09 = null;
                } else {
                    inspirationPostAndStoryReshareInfo.A09 = parcel.readString();
                }
                inspirationPostAndStoryReshareInfo.A0F = AnonymousClass001.A1P(parcel.readInt(), 1);
                inspirationPostAndStoryReshareInfo.A0G = ECI.A1Y(parcel);
                if (parcel.readInt() == 0) {
                    inspirationPostAndStoryReshareInfo.A00 = null;
                } else {
                    inspirationPostAndStoryReshareInfo.A00 = (CxpDownstreamUseXpostMetadata) parcel.readParcelable(classLoaderA0Q3);
                }
                if (parcel.readInt() == 0) {
                    inspirationPostAndStoryReshareInfo.A06 = null;
                } else {
                    inspirationPostAndStoryReshareInfo.A06 = EnumC52177Peh.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationPostAndStoryReshareInfo.A0A = null;
                } else {
                    inspirationPostAndStoryReshareInfo.A0A = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationPostAndStoryReshareInfo.A0B = null;
                } else {
                    inspirationPostAndStoryReshareInfo.A0B = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationPostAndStoryReshareInfo.A03 = null;
                } else {
                    inspirationPostAndStoryReshareInfo.A03 = (InspirationReshareHeaderInfo) parcel.readParcelable(classLoaderA0Q3);
                }
                if (parcel.readInt() == 0) {
                    inspirationPostAndStoryReshareInfo.A0C = null;
                } else {
                    inspirationPostAndStoryReshareInfo.A0C = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationPostAndStoryReshareInfo.A04 = null;
                } else {
                    inspirationPostAndStoryReshareInfo.A04 = (InspirationReshareLinkInfo) parcel.readParcelable(classLoaderA0Q3);
                }
                if (parcel.readInt() == 0) {
                    inspirationPostAndStoryReshareInfo.A05 = null;
                } else {
                    inspirationPostAndStoryReshareInfo.A05 = (InspirationReshareMediaInfo) parcel.readParcelable(classLoaderA0Q3);
                }
                if (parcel.readInt() == 0) {
                    inspirationPostAndStoryReshareInfo.A01 = null;
                } else {
                    inspirationPostAndStoryReshareInfo.A01 = Pf1.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationPostAndStoryReshareInfo.A02 = null;
                } else {
                    inspirationPostAndStoryReshareInfo.A02 = Pdl.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationPostAndStoryReshareInfo.A07 = null;
                } else {
                    inspirationPostAndStoryReshareInfo.A07 = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationPostAndStoryReshareInfo.A0D = null;
                } else {
                    inspirationPostAndStoryReshareInfo.A0D = parcel.readString();
                }
                inspirationPostAndStoryReshareInfo.A08 = parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null;
                HashSet hashSetA0x12 = AnonymousClass001.A0x();
                int i24 = parcel.readInt();
                for (int i25 = 0; i25 < i24; i25++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x12);
                }
                inspirationPostAndStoryReshareInfo.A0E = Collections.unmodifiableSet(hashSetA0x12);
                reshareToStoryMetadata = inspirationPostAndStoryReshareInfo;
                break;
            case 65:
                InspirationProductInfo inspirationProductInfo = new InspirationProductInfo();
                inspirationProductInfo.A01 = ECI.A0x(parcel, inspirationProductInfo);
                inspirationProductInfo.A02 = parcel.readString();
                inspirationProductInfo.A00 = parcel.readInt();
                reshareToStoryMetadata = inspirationProductInfo;
                break;
            case 66:
                InspirationReactionInfo inspirationReactionInfo = new InspirationReactionInfo();
                inspirationReactionInfo.A00 = A03(parcel, ECI.A03(parcel, inspirationReactionInfo));
                inspirationReactionInfo.A01 = parcel.readString();
                HashSet hashSetA0x13 = AnonymousClass001.A0x();
                int i26 = parcel.readInt();
                for (int i27 = 0; i27 < i26; i27++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x13);
                }
                inspirationReactionInfo.A02 = Collections.unmodifiableSet(hashSetA0x13);
                reshareToStoryMetadata = inspirationReactionInfo;
                break;
            case 67:
                InspirationReshareBackgroundCreationInfo inspirationReshareBackgroundCreationInfo = new InspirationReshareBackgroundCreationInfo();
                ImmutableList immutableListCopyOf = null;
                if (ECI.A03(parcel, inspirationReshareBackgroundCreationInfo) == 0) {
                    inspirationReshareBackgroundCreationInfo.A02 = null;
                } else {
                    inspirationReshareBackgroundCreationInfo.A02 = PeQ.values()[parcel.readInt()];
                }
                if (parcel.readInt() != 0) {
                    int i28 = parcel.readInt();
                    ArrayList arrayListA0u = AnonymousClass001.A0u(i28);
                    for (int i29 = 0; i29 < i28; i29++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u);
                    }
                    immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0u);
                }
                inspirationReshareBackgroundCreationInfo.A03 = immutableListCopyOf;
                inspirationReshareBackgroundCreationInfo.A04 = C18P.A0j(parcel);
                inspirationReshareBackgroundCreationInfo.A00 = parcel.readFloat();
                inspirationReshareBackgroundCreationInfo.A01 = parcel.readInt();
                HashSet hashSetA0x14 = AnonymousClass001.A0x();
                int i30 = parcel.readInt();
                for (int i31 = 0; i31 < i30; i31++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x14);
                }
                inspirationReshareBackgroundCreationInfo.A05 = Collections.unmodifiableSet(hashSetA0x14);
                reshareToStoryMetadata = inspirationReshareBackgroundCreationInfo;
                break;
            case 68:
                InspirationReshareHeaderInfo inspirationReshareHeaderInfo = new InspirationReshareHeaderInfo();
                inspirationReshareHeaderInfo.A01 = ECI.A0x(parcel, inspirationReshareHeaderInfo);
                if (parcel.readInt() == 0) {
                    inspirationReshareHeaderInfo.A02 = null;
                } else {
                    inspirationReshareHeaderInfo.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationReshareHeaderInfo.A00 = null;
                } else {
                    inspirationReshareHeaderInfo.A00 = Boolean.valueOf(ECI.A1X(parcel));
                }
                inspirationReshareHeaderInfo.A03 = parcel.readInt() != 0 ? parcel.readString() : null;
                inspirationReshareHeaderInfo.A04 = C18P.A0j(parcel);
                reshareToStoryMetadata = inspirationReshareHeaderInfo;
                break;
            case 69:
                InspirationReshareInfo inspirationReshareInfo = new InspirationReshareInfo();
                ClassLoader classLoaderA0Q4 = C18O.A0Q(inspirationReshareInfo);
                if (parcel.readInt() == 0) {
                    inspirationReshareInfo.A0A = null;
                } else {
                    inspirationReshareInfo.A0A = (InspirationReshareBackgroundCreationInfo) parcel.readParcelable(classLoaderA0Q4);
                }
                inspirationReshareInfo.A0E = AnonymousClass001.A1P(parcel.readInt(), 1);
                if (parcel.readInt() == 0) {
                    inspirationReshareInfo.A00 = null;
                } else {
                    inspirationReshareInfo.A00 = (EventsInspirationConfiguration) EventsInspirationConfiguration.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationReshareInfo.A01 = null;
                } else {
                    inspirationReshareInfo.A01 = (GroupInspirationConfiguration) GroupInspirationConfiguration.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationReshareInfo.A03 = null;
                } else {
                    inspirationReshareInfo.A03 = (InspirationAnswerReshareInfo) parcel.readParcelable(classLoaderA0Q4);
                }
                if (parcel.readInt() == 0) {
                    inspirationReshareInfo.A04 = null;
                } else {
                    inspirationReshareInfo.A04 = (InspirationChannelMessageReshareInfo) parcel.readParcelable(classLoaderA0Q4);
                }
                if (parcel.readInt() == 0) {
                    inspirationReshareInfo.A05 = null;
                } else {
                    inspirationReshareInfo.A05 = (InspirationChannelReshareInfo) parcel.readParcelable(classLoaderA0Q4);
                }
                if (parcel.readInt() == 0) {
                    inspirationReshareInfo.A06 = null;
                } else {
                    inspirationReshareInfo.A06 = (InspirationCommunityReshareInfo) parcel.readParcelable(classLoaderA0Q4);
                }
                if (parcel.readInt() == 0) {
                    inspirationReshareInfo.A07 = null;
                } else {
                    inspirationReshareInfo.A07 = (InspirationFundraiserReshareInfo) parcel.readParcelable(classLoaderA0Q4);
                }
                if (parcel.readInt() == 0) {
                    inspirationReshareInfo.A08 = null;
                } else {
                    inspirationReshareInfo.A08 = (InspirationGroupEntityReshareInfo) parcel.readParcelable(classLoaderA0Q4);
                }
                if (parcel.readInt() == 0) {
                    inspirationReshareInfo.A09 = null;
                } else {
                    inspirationReshareInfo.A09 = (InspirationPostAndStoryReshareInfo) parcel.readParcelable(classLoaderA0Q4);
                }
                if (parcel.readInt() == 0) {
                    inspirationReshareInfo.A0B = null;
                } else {
                    inspirationReshareInfo.A0B = (InspirationStaticStickerReshareInfo) parcel.readParcelable(classLoaderA0Q4);
                }
                inspirationReshareInfo.A0F = C18P.A1T(parcel);
                inspirationReshareInfo.A0G = ECI.A1Y(parcel);
                inspirationReshareInfo.A0C = parcel.readInt() != 0 ? A01(parcel) : null;
                inspirationReshareInfo.A02 = A00(parcel);
                HashSet hashSetA0x15 = AnonymousClass001.A0x();
                int i32 = parcel.readInt();
                for (int i33 = 0; i33 < i32; i33++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x15);
                }
                inspirationReshareInfo.A0D = Collections.unmodifiableSet(hashSetA0x15);
                reshareToStoryMetadata = inspirationReshareInfo;
                break;
            case 70:
                InspirationReshareLinkInfo inspirationReshareLinkInfo = new InspirationReshareLinkInfo();
                inspirationReshareLinkInfo.A00 = ECI.A03(parcel, inspirationReshareLinkInfo) != 0 ? parcel.readString() : null;
                inspirationReshareLinkInfo.A01 = C18P.A0j(parcel);
                reshareToStoryMetadata = inspirationReshareLinkInfo;
                break;
            case 71:
                InspirationReshareMediaInfo inspirationReshareMediaInfo = new InspirationReshareMediaInfo();
                inspirationReshareMediaInfo.A01 = ECI.A03(parcel, inspirationReshareMediaInfo);
                inspirationReshareMediaInfo.A00 = parcel.readFloat();
                int i34 = parcel.readInt();
                ArrayList arrayListA0u2 = AnonymousClass001.A0u(i34);
                for (int i35 = 0; i35 < i34; i35++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u2);
                }
                inspirationReshareMediaInfo.A03 = ImmutableList.copyOf((Collection) arrayListA0u2);
                int i36 = parcel.readInt();
                ArrayList arrayListA0u3 = AnonymousClass001.A0u(i36);
                int iA02 = 0;
                while (iA02 < i36) {
                    iA02 = ECI.A02(parcel, PersistableRect.CREATOR, arrayListA0u3, iA02);
                }
                inspirationReshareMediaInfo.A04 = ImmutableList.copyOf((Collection) arrayListA0u3);
                if (parcel.readInt() == 0) {
                    inspirationReshareMediaInfo.A02 = null;
                } else {
                    inspirationReshareMediaInfo.A02 = EnumC52177Peh.values()[parcel.readInt()];
                }
                inspirationReshareMediaInfo.A08 = ECI.A1X(parcel);
                inspirationReshareMediaInfo.A05 = parcel.readInt() != 0 ? parcel.readString() : null;
                inspirationReshareMediaInfo.A06 = C18P.A0j(parcel);
                HashSet hashSetA0x16 = AnonymousClass001.A0x();
                int i37 = parcel.readInt();
                for (int i38 = 0; i38 < i37; i38++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x16);
                }
                inspirationReshareMediaInfo.A07 = Collections.unmodifiableSet(hashSetA0x16);
                reshareToStoryMetadata = inspirationReshareMediaInfo;
                break;
            case 72:
                InspirationStaticStickerInfo inspirationStaticStickerInfo = new InspirationStaticStickerInfo();
                AbstractC22353AkE.A1T(inspirationStaticStickerInfo);
                inspirationStaticStickerInfo.A01 = ECJ.A0h(parcel);
                int i39 = parcel.readInt();
                ArrayList arrayListA0u4 = AnonymousClass001.A0u(i39);
                for (int i40 = 0; i40 < i39; i40++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u4);
                }
                inspirationStaticStickerInfo.A00 = ImmutableList.copyOf((Collection) arrayListA0u4);
                reshareToStoryMetadata = inspirationStaticStickerInfo;
                break;
            case 73:
                InspirationStaticStickerReshareInfo inspirationStaticStickerReshareInfo = new InspirationStaticStickerReshareInfo();
                inspirationStaticStickerReshareInfo.A00 = ECI.A0x(parcel, inspirationStaticStickerReshareInfo);
                reshareToStoryMetadata = inspirationStaticStickerReshareInfo;
                break;
            case 74:
                InspirationStickerDrawableParams inspirationStickerDrawableParams = new InspirationStickerDrawableParams();
                AbstractC22353AkE.A1T(inspirationStickerDrawableParams);
                inspirationStickerDrawableParams.A00 = parcel.readFloat();
                inspirationStickerDrawableParams.A01 = parcel.readFloat();
                reshareToStoryMetadata = inspirationStickerDrawableParams;
                break;
            case 75:
                InspirationStickerLocationInfo inspirationStickerLocationInfo = new InspirationStickerLocationInfo();
                inspirationStickerLocationInfo.A04 = AbstractC50865Og0.A1Y(parcel, inspirationStickerLocationInfo);
                inspirationStickerLocationInfo.A01 = parcel.readString();
                inspirationStickerLocationInfo.A02 = parcel.readString();
                inspirationStickerLocationInfo.A00 = parcel.readInt();
                inspirationStickerLocationInfo.A03 = parcel.readString();
                reshareToStoryMetadata = inspirationStickerLocationInfo;
                break;
            case 76:
                InspirationStickerNameInfo inspirationStickerNameInfo = new InspirationStickerNameInfo();
                if (ECI.A03(parcel, inspirationStickerNameInfo) == 0) {
                    inspirationStickerNameInfo.A00 = null;
                } else {
                    inspirationStickerNameInfo.A00 = parcel.readString();
                }
                inspirationStickerNameInfo.A01 = parcel.readInt() != 0 ? parcel.readString() : null;
                inspirationStickerNameInfo.A02 = C18P.A0j(parcel);
                reshareToStoryMetadata = inspirationStickerNameInfo;
                break;
            case 77:
                InspirationStickerParams inspirationStickerParams = new InspirationStickerParams();
                ClassLoader classLoaderA0Q5 = C18O.A0Q(inspirationStickerParams);
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0F = null;
                } else {
                    inspirationStickerParams.A0F = (AddYoursParticipationInfo) parcel.readParcelable(classLoaderA0Q5);
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0G = null;
                } else {
                    inspirationStickerParams.A0G = (AddYoursTemplateParticipationInfo) parcel.readParcelable(classLoaderA0Q5);
                }
                int i41 = parcel.readInt();
                ArrayList arrayListA0u5 = AnonymousClass001.A0u(i41);
                for (int i42 = 0; i42 < i41; i42++) {
                    AnonymousClass001.A1J(arrayListA0u5, parcel.readInt());
                }
                inspirationStickerParams.A0j = ImmutableList.copyOf((Collection) arrayListA0u5);
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0q = null;
                } else {
                    inspirationStickerParams.A0q = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0r = null;
                } else {
                    inspirationStickerParams.A0r = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0H = null;
                } else {
                    inspirationStickerParams.A0H = (CreateStickerInfo) parcel.readParcelable(classLoaderA0Q5);
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0f = null;
                } else {
                    inspirationStickerParams.A0f = (DateStickerOverlay) DateStickerOverlay.CREATOR.createFromParcel(parcel);
                }
                inspirationStickerParams.A16 = AnonymousClass001.A1P(parcel.readInt(), 1);
                inspirationStickerParams.A17 = C18P.A1T(parcel);
                int i43 = parcel.readInt();
                ArrayList arrayListA0u6 = AnonymousClass001.A0u(i43);
                int iA01 = 0;
                while (iA01 < i43) {
                    iA01 = C18O.A01(parcel, classLoaderA0Q5, arrayListA0u6, iA01);
                }
                inspirationStickerParams.A0k = ImmutableList.copyOf((Collection) arrayListA0u6);
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0R = null;
                } else {
                    inspirationStickerParams.A0R = (InspirationOverlayFeedRemixStickerInfo) parcel.readParcelable(classLoaderA0Q5);
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0s = null;
                } else {
                    inspirationStickerParams.A0s = parcel.readString();
                }
                inspirationStickerParams.A18 = C18P.A1T(parcel);
                inspirationStickerParams.A19 = C18P.A1T(parcel);
                inspirationStickerParams.A07 = parcel.readInt();
                inspirationStickerParams.A01 = parcel.readFloat();
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0I = null;
                } else {
                    inspirationStickerParams.A0I = (InspirationAIStylesInfo) parcel.readParcelable(classLoaderA0Q5);
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0J = null;
                } else {
                    inspirationStickerParams.A0J = (InspirationBloksStickerInfo) parcel.readParcelable(classLoaderA0Q5);
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0c = null;
                } else {
                    inspirationStickerParams.A0c = (InspirationCaptionStickerInfo) InspirationCaptionStickerInfo.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0K = null;
                } else {
                    inspirationStickerParams.A0K = (InspirationEventInfo) parcel.readParcelable(classLoaderA0Q5);
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0L = null;
                } else {
                    inspirationStickerParams.A0L = (InspirationFeelingsInfo) parcel.readParcelable(classLoaderA0Q5);
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0M = null;
                } else {
                    inspirationStickerParams.A0M = (InspirationFundraiserInfo) parcel.readParcelable(classLoaderA0Q5);
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0N = null;
                } else {
                    inspirationStickerParams.A0N = (InspirationGiphyInfo) parcel.readParcelable(classLoaderA0Q5);
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0O = null;
                } else {
                    inspirationStickerParams.A0O = (InspirationHashtagStickerOverlayInfo) parcel.readParcelable(classLoaderA0Q5);
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0Q = null;
                } else {
                    inspirationStickerParams.A0Q = (InspirationLinkInfo) parcel.readParcelable(classLoaderA0Q5);
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0d = null;
                } else {
                    inspirationStickerParams.A0d = (InspirationMusicStickerInfo) InspirationMusicStickerInfo.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0T = null;
                } else {
                    inspirationStickerParams.A0T = (InspirationProductInfo) parcel.readParcelable(classLoaderA0Q5);
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0V = null;
                } else {
                    inspirationStickerParams.A0V = (InspirationStaticStickerInfo) parcel.readParcelable(classLoaderA0Q5);
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0t = null;
                } else {
                    inspirationStickerParams.A0t = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0Y = null;
                } else {
                    inspirationStickerParams.A0Y = (InspirationVoterRegistrationInfo) parcel.readParcelable(classLoaderA0Q5);
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0Z = null;
                } else {
                    inspirationStickerParams.A0Z = (InspirationWeatherInfo) parcel.readParcelable(classLoaderA0Q5);
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0a = null;
                } else {
                    inspirationStickerParams.A0a = (InspirationWhatsappInfo) parcel.readParcelable(classLoaderA0Q5);
                }
                inspirationStickerParams.A1A = C18P.A1T(parcel);
                inspirationStickerParams.A1B = C18P.A1T(parcel);
                inspirationStickerParams.A1C = C18P.A1T(parcel);
                inspirationStickerParams.A1D = C18P.A1T(parcel);
                inspirationStickerParams.A1E = C18P.A1T(parcel);
                inspirationStickerParams.A1F = C18P.A1T(parcel);
                inspirationStickerParams.A1G = C18P.A1T(parcel);
                inspirationStickerParams.A1H = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0P = null;
                } else {
                    inspirationStickerParams.A0P = (InspirationLazyStickerStyleInfo) parcel.readParcelable(classLoaderA0Q5);
                }
                inspirationStickerParams.A02 = parcel.readFloat();
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0u = null;
                } else {
                    inspirationStickerParams.A0u = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0p = null;
                } else {
                    inspirationStickerParams.A0p = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0n = null;
                } else {
                    inspirationStickerParams.A0n = AbstractC44811L6q.A0R(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0i = null;
                } else {
                    inspirationStickerParams.A0i = AbstractC50864Ofz.A0b(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0g = null;
                } else {
                    inspirationStickerParams.A0g = (MediaStickerPlaceholderModel) MediaStickerPlaceholderModel.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0o = null;
                } else {
                    inspirationStickerParams.A0o = AbstractC44811L6q.A0R(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0X = null;
                } else {
                    inspirationStickerParams.A0X = (InspirationStickerNameInfo) parcel.readParcelable(classLoaderA0Q5);
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0S = null;
                } else {
                    inspirationStickerParams.A0S = (InspirationPollInfo) parcel.readParcelable(classLoaderA0Q5);
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0v = null;
                } else {
                    inspirationStickerParams.A0v = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0w = null;
                } else {
                    inspirationStickerParams.A0w = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0U = null;
                } else {
                    inspirationStickerParams.A0U = (InspirationReshareInfo) parcel.readParcelable(classLoaderA0Q5);
                }
                inspirationStickerParams.A03 = parcel.readFloat();
                inspirationStickerParams.A00 = parcel.readDouble();
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0C = null;
                } else {
                    inspirationStickerParams.A0C = Pj6.values()[parcel.readInt()];
                }
                inspirationStickerParams.A08 = parcel.readInt();
                inspirationStickerParams.A0x = parcel.readString();
                inspirationStickerParams.A1I = C18P.A1T(parcel);
                inspirationStickerParams.A1J = C18P.A1T(parcel);
                inspirationStickerParams.A1K = C18P.A1T(parcel);
                inspirationStickerParams.A1L = C18P.A1T(parcel);
                inspirationStickerParams.A1M = C18P.A1T(parcel);
                inspirationStickerParams.A1N = C18P.A1T(parcel);
                inspirationStickerParams.A1O = C18P.A1T(parcel);
                inspirationStickerParams.A1P = ECI.A1Y(parcel);
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0y = null;
                } else {
                    inspirationStickerParams.A0y = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0b = null;
                } else {
                    inspirationStickerParams.A0b = (SnapbackStrategy) parcel.readParcelable(classLoaderA0Q5);
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0z = null;
                } else {
                    inspirationStickerParams.A0z = parcel.readString();
                }
                inspirationStickerParams.A09 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A10 = null;
                } else {
                    inspirationStickerParams.A10 = parcel.readString();
                }
                inspirationStickerParams.A04 = parcel.readFloat();
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0W = null;
                } else {
                    inspirationStickerParams.A0W = (InspirationStickerLocationInfo) parcel.readParcelable(classLoaderA0Q5);
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0h = null;
                } else {
                    inspirationStickerParams.A0h = (MetaGalleryMetadata) MetaGalleryMetadata.CREATOR.createFromParcel(parcel);
                }
                inspirationStickerParams.A11 = parcel.readString();
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0D = null;
                } else {
                    inspirationStickerParams.A0D = Pj6.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A0E = null;
                } else {
                    inspirationStickerParams.A0E = PhX.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationStickerParams.A12 = null;
                } else {
                    inspirationStickerParams.A12 = parcel.readString();
                }
                inspirationStickerParams.A0B = parcel.readLong();
                inspirationStickerParams.A0e = parcel.readInt() != 0 ? (InspirationTimedElementParams) InspirationTimedElementParams.CREATOR.createFromParcel(parcel) : null;
                inspirationStickerParams.A05 = parcel.readFloat();
                inspirationStickerParams.A13 = C18P.A0j(parcel);
                inspirationStickerParams.A14 = parcel.readString();
                int i44 = parcel.readInt();
                ArrayList arrayListA0u7 = AnonymousClass001.A0u(i44);
                for (int i45 = 0; i45 < i44; i45++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u7);
                }
                inspirationStickerParams.A0l = ImmutableList.copyOf((Collection) arrayListA0u7);
                int i46 = parcel.readInt();
                ArrayList arrayListA0u8 = AnonymousClass001.A0u(i46);
                for (int i47 = 0; i47 < i46; i47++) {
                    AnonymousClass001.A1J(arrayListA0u8, parcel.readInt());
                }
                inspirationStickerParams.A0m = ImmutableList.copyOf((Collection) arrayListA0u8);
                inspirationStickerParams.A0A = parcel.readInt();
                inspirationStickerParams.A06 = parcel.readFloat();
                HashSet hashSetA0x17 = AnonymousClass001.A0x();
                int i48 = parcel.readInt();
                for (int i49 = 0; i49 < i48; i49++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x17);
                }
                inspirationStickerParams.A15 = Collections.unmodifiableSet(hashSetA0x17);
                reshareToStoryMetadata = inspirationStickerParams;
                break;
            case 78:
                InspirationTagStickerOverlayInfo inspirationTagStickerOverlayInfo = new InspirationTagStickerOverlayInfo();
                if (ECI.A03(parcel, inspirationTagStickerOverlayInfo) == 0) {
                    inspirationTagStickerOverlayInfo.A02 = null;
                } else {
                    inspirationTagStickerOverlayInfo.A02 = (InspirationTimedElementParams) InspirationTimedElementParams.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationTagStickerOverlayInfo.A01 = null;
                } else {
                    inspirationTagStickerOverlayInfo.A01 = A01(parcel);
                }
                inspirationTagStickerOverlayInfo.A00 = parcel.readInt() != 0 ? PhX.values()[parcel.readInt()] : null;
                inspirationTagStickerOverlayInfo.A03 = C18P.A0j(parcel);
                inspirationTagStickerOverlayInfo.A04 = parcel.readString();
                inspirationTagStickerOverlayInfo.A05 = parcel.readString();
                HashSet hashSetA0x18 = AnonymousClass001.A0x();
                int i50 = parcel.readInt();
                for (int i51 = 0; i51 < i50; i51++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x18);
                }
                inspirationTagStickerOverlayInfo.A06 = Collections.unmodifiableSet(hashSetA0x18);
                reshareToStoryMetadata = inspirationTagStickerOverlayInfo;
                break;
            case 79:
                InspirationTextMention inspirationTextMention = new InspirationTextMention();
                int iA03 = ECI.A03(parcel, inspirationTextMention);
                ArrayList arrayListA0u9 = AnonymousClass001.A0u(iA03);
                int iA022 = 0;
                while (iA022 < iA03) {
                    iA022 = ECI.A02(parcel, PersistableRect.CREATOR, arrayListA0u9, iA022);
                }
                inspirationTextMention.A01 = ImmutableList.copyOf((Collection) arrayListA0u9);
                inspirationTextMention.A02 = parcel.readString();
                if (parcel.readInt() == 0) {
                    inspirationTextMention.A03 = null;
                } else {
                    inspirationTextMention.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationTextMention.A04 = null;
                } else {
                    inspirationTextMention.A04 = parcel.readString();
                }
                inspirationTextMention.A05 = parcel.readInt() != 0 ? parcel.readString() : null;
                inspirationTextMention.A00 = A00(parcel);
                inspirationTextMention.A06 = parcel.readString();
                HashSet hashSetA0x19 = AnonymousClass001.A0x();
                int i52 = parcel.readInt();
                for (int i53 = 0; i53 < i52; i53++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x19);
                }
                inspirationTextMention.A07 = Collections.unmodifiableSet(hashSetA0x19);
                reshareToStoryMetadata = inspirationTextMention;
                break;
            case 80:
                InspirationTextParams inspirationTextParams = new InspirationTextParams();
                ClassLoader classLoaderA0Q6 = C18O.A0Q(inspirationTextParams);
                if (parcel.readInt() == 0) {
                    inspirationTextParams.A0K = null;
                } else {
                    inspirationTextParams.A0K = (InspirationAIGeneratedTextInputParams) parcel.readParcelable(classLoaderA0Q6);
                }
                if (parcel.readInt() == 0) {
                    inspirationTextParams.A0T = null;
                } else {
                    inspirationTextParams.A0T = AbstractC44811L6q.A0R(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationTextParams.A0U = null;
                } else {
                    inspirationTextParams.A0U = AbstractC44811L6q.A0R(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationTextParams.A0V = null;
                } else {
                    inspirationTextParams.A0V = AbstractC44811L6q.A0R(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationTextParams.A0W = null;
                } else {
                    inspirationTextParams.A0W = AbstractC44811L6q.A0R(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationTextParams.A0Z = null;
                } else {
                    inspirationTextParams.A0Z = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationTextParams.A0J = null;
                } else {
                    inspirationTextParams.A0J = (InspirationFont) InspirationFont.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationTextParams.A0X = null;
                } else {
                    inspirationTextParams.A0X = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationTextParams.A0a = null;
                } else {
                    inspirationTextParams.A0a = parcel.readString();
                }
                inspirationTextParams.A0B = parcel.readInt();
                inspirationTextParams.A01 = parcel.readFloat();
                if (parcel.readInt() == 0) {
                    inspirationTextParams.A0P = null;
                } else {
                    inspirationTextParams.A0P = AbstractC50864Ofz.A0b(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationTextParams.A0L = null;
                } else {
                    inspirationTextParams.A0L = (InspirationGraphQLTextWithEntities) InspirationGraphQLTextWithEntities.CREATOR.createFromParcel(parcel);
                }
                inspirationTextParams.A0g = AnonymousClass001.A1P(parcel.readInt(), 1);
                inspirationTextParams.A0h = C18P.A1T(parcel);
                inspirationTextParams.A0i = C18P.A1T(parcel);
                inspirationTextParams.A02 = parcel.readFloat();
                if (parcel.readInt() == 0) {
                    inspirationTextParams.A0Q = null;
                } else {
                    inspirationTextParams.A0Q = AbstractC50864Ofz.A0b(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationTextParams.A0Y = null;
                } else {
                    inspirationTextParams.A0Y = AbstractC93744aC.A0W(parcel);
                }
                inspirationTextParams.A0b = parcel.readString();
                inspirationTextParams.A03 = parcel.readFloat();
                inspirationTextParams.A00 = parcel.readDouble();
                inspirationTextParams.A0C = parcel.readInt();
                inspirationTextParams.A0D = parcel.readInt();
                if (parcel.readInt() == 0) {
                    inspirationTextParams.A0I = null;
                } else {
                    inspirationTextParams.A0I = Pij.values()[parcel.readInt()];
                }
                inspirationTextParams.A0c = parcel.readString();
                inspirationTextParams.A0E = parcel.readInt();
                inspirationTextParams.A04 = parcel.readFloat();
                inspirationTextParams.A05 = parcel.readFloat();
                inspirationTextParams.A06 = parcel.readFloat();
                inspirationTextParams.A0j = C18P.A1T(parcel);
                inspirationTextParams.A0k = C18P.A1T(parcel);
                inspirationTextParams.A0l = C18P.A1T(parcel);
                inspirationTextParams.A0m = ECI.A1Y(parcel);
                inspirationTextParams.A07 = parcel.readFloat();
                if (parcel.readInt() == 0) {
                    inspirationTextParams.A0N = null;
                } else {
                    inspirationTextParams.A0N = (SnapbackStrategy) parcel.readParcelable(classLoaderA0Q6);
                }
                inspirationTextParams.A0d = parcel.readString();
                inspirationTextParams.A0F = parcel.readInt();
                int i54 = parcel.readInt();
                ArrayList arrayListA0u10 = AnonymousClass001.A0u(i54);
                int iA012 = 0;
                while (iA012 < i54) {
                    iA012 = C18O.A01(parcel, classLoaderA0Q6, arrayListA0u10, iA012);
                }
                inspirationTextParams.A0R = ImmutableList.copyOf((Collection) arrayListA0u10);
                inspirationTextParams.A08 = parcel.readFloat();
                if (parcel.readInt() == 0) {
                    inspirationTextParams.A0M = null;
                } else {
                    inspirationTextParams.A0M = (InspirationTextStyle) parcel.readParcelable(classLoaderA0Q6);
                }
                inspirationTextParams.A0H = parcel.readLong();
                inspirationTextParams.A0O = parcel.readInt() != 0 ? (InspirationTimedElementParams) InspirationTimedElementParams.CREATOR.createFromParcel(parcel) : null;
                inspirationTextParams.A09 = parcel.readFloat();
                inspirationTextParams.A0e = parcel.readString();
                int i55 = parcel.readInt();
                ArrayList arrayListA0u11 = AnonymousClass001.A0u(i55);
                for (int i56 = 0; i56 < i55; i56++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u11);
                }
                inspirationTextParams.A0S = ImmutableList.copyOf((Collection) arrayListA0u11);
                inspirationTextParams.A0G = parcel.readInt();
                inspirationTextParams.A0A = parcel.readFloat();
                HashSet hashSetA0x20 = AnonymousClass001.A0x();
                int i57 = parcel.readInt();
                for (int i58 = 0; i58 < i57; i58++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x20);
                }
                inspirationTextParams.A0f = Collections.unmodifiableSet(hashSetA0x20);
                reshareToStoryMetadata = inspirationTextParams;
                break;
            case 81:
                InspirationTextState inspirationTextState = new InspirationTextState();
                ClassLoader classLoaderA0Q7 = C18O.A0Q(inspirationTextState);
                if (parcel.readInt() == 0) {
                    inspirationTextState.A03 = null;
                } else {
                    int i59 = parcel.readInt();
                    ArrayList arrayListA0u12 = AnonymousClass001.A0u(i59);
                    for (int i60 = 0; i60 < i59; i60++) {
                        AnonymousClass001.A1J(arrayListA0u12, parcel.readInt());
                    }
                    inspirationTextState.A03 = ImmutableList.copyOf((Collection) arrayListA0u12);
                }
                inspirationTextState.A05 = AnonymousClass001.A1P(parcel.readInt(), 1);
                inspirationTextState.A06 = C18P.A1T(parcel);
                inspirationTextState.A07 = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    inspirationTextState.A00 = null;
                } else {
                    inspirationTextState.A00 = (InspirationPollInfo) parcel.readParcelable(classLoaderA0Q7);
                }
                inspirationTextState.A08 = C18P.A1T(parcel);
                inspirationTextState.A09 = ECI.A1Y(parcel);
                if (parcel.readInt() == 0) {
                    inspirationTextState.A02 = null;
                } else {
                    inspirationTextState.A02 = EnumC52159Pdm.values()[parcel.readInt()];
                }
                inspirationTextState.A01 = parcel.readInt() != 0 ? (TextToolActiveState) parcel.readParcelable(classLoaderA0Q7) : null;
                HashSet hashSetA0x21 = AnonymousClass001.A0x();
                int i61 = parcel.readInt();
                for (int i62 = 0; i62 < i61; i62++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x21);
                }
                inspirationTextState.A04 = Collections.unmodifiableSet(hashSetA0x21);
                reshareToStoryMetadata = inspirationTextState;
                break;
            case 82:
                InspirationTextStyle inspirationTextStyle = new InspirationTextStyle();
                inspirationTextStyle.A05 = AbstractC50865Og0.A1Y(parcel, inspirationTextStyle);
                inspirationTextStyle.A03 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                inspirationTextStyle.A00 = parcel.readInt();
                inspirationTextStyle.A01 = parcel.readInt();
                inspirationTextStyle.A04 = parcel.readString();
                inspirationTextStyle.A02 = parcel.readInt();
                reshareToStoryMetadata = inspirationTextStyle;
                break;
            case 83:
                InspirationVoterRegistrationInfo inspirationVoterRegistrationInfo = new InspirationVoterRegistrationInfo();
                inspirationVoterRegistrationInfo.A00 = A03(parcel, ECI.A03(parcel, inspirationVoterRegistrationInfo));
                inspirationVoterRegistrationInfo.A01 = parcel.readString();
                HashSet hashSetA0x22 = AnonymousClass001.A0x();
                int i63 = parcel.readInt();
                for (int i64 = 0; i64 < i63; i64++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x22);
                }
                inspirationVoterRegistrationInfo.A02 = Collections.unmodifiableSet(hashSetA0x22);
                reshareToStoryMetadata = inspirationVoterRegistrationInfo;
                break;
            case 84:
                InspirationWeatherInfo inspirationWeatherInfo = new InspirationWeatherInfo();
                inspirationWeatherInfo.A00 = ECI.A0x(parcel, inspirationWeatherInfo);
                reshareToStoryMetadata = inspirationWeatherInfo;
                break;
            case 85:
                InspirationWhatsappInfo inspirationWhatsappInfo = new InspirationWhatsappInfo();
                AbstractC22353AkE.A1T(inspirationWhatsappInfo);
                inspirationWhatsappInfo.A00 = ECJ.A0h(parcel);
                inspirationWhatsappInfo.A01 = parcel.readString();
                reshareToStoryMetadata = inspirationWhatsappInfo;
                break;
            case 86:
                SnapbackStrategy snapbackStrategy = new SnapbackStrategy();
                if (ECI.A03(parcel, snapbackStrategy) == 0) {
                    snapbackStrategy.A03 = null;
                } else {
                    snapbackStrategy.A03 = AbstractC50864Ofz.A0b(parcel);
                }
                if (parcel.readInt() == 0) {
                    snapbackStrategy.A04 = null;
                } else {
                    snapbackStrategy.A04 = AbstractC50864Ofz.A0b(parcel);
                }
                if (parcel.readInt() == 0) {
                    snapbackStrategy.A00 = null;
                } else {
                    snapbackStrategy.A00 = Pe4.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    snapbackStrategy.A01 = null;
                } else {
                    snapbackStrategy.A01 = Pe4.values()[parcel.readInt()];
                }
                snapbackStrategy.A02 = parcel.readInt() != 0 ? Pe4.values()[parcel.readInt()] : null;
                HashSet hashSetA0x23 = AnonymousClass001.A0x();
                int i65 = parcel.readInt();
                for (int i66 = 0; i66 < i65; i66++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x23);
                }
                snapbackStrategy.A05 = Collections.unmodifiableSet(hashSetA0x23);
                reshareToStoryMetadata = snapbackStrategy;
                break;
            case 87:
                TextToolActiveState textToolActiveState = new TextToolActiveState();
                textToolActiveState.A00 = parcel.readInt() == 0 ? null : (InspirationTextParams) parcel.readParcelable(C18O.A0Q(textToolActiveState));
                textToolActiveState.A01 = AnonymousClass001.A1P(parcel.readInt(), 1);
                textToolActiveState.A02 = C18P.A1T(parcel);
                textToolActiveState.A03 = ECI.A1Z(parcel);
                reshareToStoryMetadata = textToolActiveState;
                break;
            case 88:
                VideoMediaStickerMeta videoMediaStickerMeta = new VideoMediaStickerMeta();
                if (ECI.A03(parcel, videoMediaStickerMeta) == 0) {
                    videoMediaStickerMeta.A01 = null;
                } else {
                    videoMediaStickerMeta.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    videoMediaStickerMeta.A02 = null;
                } else {
                    videoMediaStickerMeta.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    videoMediaStickerMeta.A00 = null;
                } else {
                    videoMediaStickerMeta.A00 = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    videoMediaStickerMeta.A03 = null;
                } else {
                    videoMediaStickerMeta.A03 = parcel.readString();
                }
                videoMediaStickerMeta.A04 = parcel.readInt() != 0 ? parcel.readString() : null;
                videoMediaStickerMeta.A05 = C18P.A0j(parcel);
                reshareToStoryMetadata = videoMediaStickerMeta;
                break;
            case 89:
                VideoMediaTextMeta videoMediaTextMeta = new VideoMediaTextMeta();
                if (ECI.A03(parcel, videoMediaTextMeta) == 0) {
                    videoMediaTextMeta.A08 = null;
                } else {
                    videoMediaTextMeta.A08 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    videoMediaTextMeta.A09 = null;
                } else {
                    videoMediaTextMeta.A09 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    videoMediaTextMeta.A00 = null;
                } else {
                    videoMediaTextMeta.A00 = AbstractC50866Og1.A0j(parcel);
                }
                if (parcel.readInt() == 0) {
                    videoMediaTextMeta.A0A = null;
                } else {
                    videoMediaTextMeta.A0A = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    videoMediaTextMeta.A01 = null;
                } else {
                    videoMediaTextMeta.A01 = AbstractC50866Og1.A0j(parcel);
                }
                if (parcel.readInt() == 0) {
                    videoMediaTextMeta.A02 = null;
                } else {
                    videoMediaTextMeta.A02 = AbstractC50866Og1.A0j(parcel);
                }
                if (parcel.readInt() == 0) {
                    videoMediaTextMeta.A03 = null;
                } else {
                    videoMediaTextMeta.A03 = AbstractC50866Og1.A0j(parcel);
                }
                if (parcel.readInt() == 0) {
                    videoMediaTextMeta.A04 = null;
                } else {
                    videoMediaTextMeta.A04 = AbstractC50866Og1.A0j(parcel);
                }
                if (parcel.readInt() == 0) {
                    videoMediaTextMeta.A05 = null;
                } else {
                    videoMediaTextMeta.A05 = AbstractC50866Og1.A0j(parcel);
                }
                if (parcel.readInt() == 0) {
                    videoMediaTextMeta.A06 = null;
                } else {
                    videoMediaTextMeta.A06 = AbstractC50866Og1.A0j(parcel);
                }
                videoMediaTextMeta.A07 = parcel.readInt() != 0 ? AbstractC50866Og1.A0j(parcel) : null;
                reshareToStoryMetadata = videoMediaTextMeta;
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                InspirationCaptionStickerInfo inspirationCaptionStickerInfo = new InspirationCaptionStickerInfo();
                inspirationCaptionStickerInfo.A01 = ECI.A03(parcel, inspirationCaptionStickerInfo);
                inspirationCaptionStickerInfo.A02 = parcel.readInt();
                int i67 = parcel.readInt();
                ArrayList arrayListA0u13 = AnonymousClass001.A0u(i67);
                int iA023 = 0;
                while (iA023 < i67) {
                    iA023 = ECI.A02(parcel, AudioTranscriptionTokenParam.CREATOR, arrayListA0u13, iA023);
                }
                inspirationCaptionStickerInfo.A07 = ImmutableList.copyOf((Collection) arrayListA0u13);
                inspirationCaptionStickerInfo.A00 = parcel.readFloat();
                inspirationCaptionStickerInfo.A09 = ECI.A1X(parcel);
                inspirationCaptionStickerInfo.A06 = A03(parcel, parcel.readInt());
                inspirationCaptionStickerInfo.A03 = parcel.readInt();
                inspirationCaptionStickerInfo.A04 = parcel.readInt();
                inspirationCaptionStickerInfo.A05 = parcel.readInt();
                HashSet hashSetA0x24 = AnonymousClass001.A0x();
                int i68 = parcel.readInt();
                for (int i69 = 0; i69 < i68; i69++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x24);
                }
                inspirationCaptionStickerInfo.A08 = Collections.unmodifiableSet(hashSetA0x24);
                reshareToStoryMetadata = inspirationCaptionStickerInfo;
                break;
            case 91:
                InspirationOverlayPosition inspirationOverlayPosition = new InspirationOverlayPosition();
                AbstractC22353AkE.A1T(inspirationOverlayPosition);
                inspirationOverlayPosition.A00 = parcel.readFloat();
                inspirationOverlayPosition.A01 = parcel.readFloat();
                inspirationOverlayPosition.A02 = parcel.readFloat();
                inspirationOverlayPosition.A03 = parcel.readFloat();
                inspirationOverlayPosition.A04 = parcel.readFloat();
                reshareToStoryMetadata = inspirationOverlayPosition;
                break;
            case 92:
                InspirationMusicStickerInfo inspirationMusicStickerInfo = new InspirationMusicStickerInfo();
                inspirationMusicStickerInfo.A0A = ECI.A0x(parcel, inspirationMusicStickerInfo);
                inspirationMusicStickerInfo.A0B = parcel.readString();
                inspirationMusicStickerInfo.A01 = parcel.readInt();
                inspirationMusicStickerInfo.A02 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    inspirationMusicStickerInfo.A0C = null;
                } else {
                    inspirationMusicStickerInfo.A0C = parcel.readString();
                }
                inspirationMusicStickerInfo.A03 = parcel.readInt();
                inspirationMusicStickerInfo.A0L = AnonymousClass001.A1P(parcel.readInt(), 1);
                inspirationMusicStickerInfo.A0M = C18P.A1T(parcel);
                inspirationMusicStickerInfo.A0N = C18P.A1T(parcel);
                inspirationMusicStickerInfo.A0O = C18P.A1T(parcel);
                inspirationMusicStickerInfo.A0P = ECI.A1Y(parcel);
                if (parcel.readInt() == 0) {
                    inspirationMusicStickerInfo.A0D = null;
                } else {
                    inspirationMusicStickerInfo.A0D = parcel.readString();
                }
                inspirationMusicStickerInfo.A0E = parcel.readString();
                inspirationMusicStickerInfo.A04 = parcel.readInt();
                inspirationMusicStickerInfo.A05 = parcel.readInt();
                inspirationMusicStickerInfo.A06 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    inspirationMusicStickerInfo.A0F = null;
                } else {
                    inspirationMusicStickerInfo.A0F = parcel.readString();
                }
                inspirationMusicStickerInfo.A07 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    inspirationMusicStickerInfo.A0G = null;
                } else {
                    inspirationMusicStickerInfo.A0G = parcel.readString();
                }
                inspirationMusicStickerInfo.A08 = parcel.readInt();
                inspirationMusicStickerInfo.A0H = parcel.readInt() != 0 ? parcel.readString() : null;
                inspirationMusicStickerInfo.A09 = A02(parcel);
                inspirationMusicStickerInfo.A00 = parcel.readDouble();
                inspirationMusicStickerInfo.A0I = parcel.readString();
                inspirationMusicStickerInfo.A0J = parcel.readString();
                HashSet hashSetA0x25 = AnonymousClass001.A0x();
                int i70 = parcel.readInt();
                for (int i71 = 0; i71 < i70; i71++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x25);
                }
                inspirationMusicStickerInfo.A0K = Collections.unmodifiableSet(hashSetA0x25);
                reshareToStoryMetadata = inspirationMusicStickerInfo;
                break;
            case 93:
                InspirationTimedElementParams inspirationTimedElementParams = new InspirationTimedElementParams();
                inspirationTimedElementParams.A00 = ECI.A03(parcel, inspirationTimedElementParams);
                inspirationTimedElementParams.A01 = parcel.readInt();
                reshareToStoryMetadata = inspirationTimedElementParams;
                break;
            case 94:
                InspirationMultimediaBackupData inspirationMultimediaBackupData = new InspirationMultimediaBackupData();
                inspirationMultimediaBackupData.A00 = ECI.A03(parcel, inspirationMultimediaBackupData) == 0 ? null : (ComposerMedia) ComposerMedia.CREATOR.createFromParcel(parcel);
                reshareToStoryMetadata = inspirationMultimediaBackupData;
                break;
            case 95:
                InspirationPagesCtaModel inspirationPagesCtaModel = new InspirationPagesCtaModel();
                ClassLoader classLoaderA0Q8 = C18O.A0Q(inspirationPagesCtaModel);
                int iA013 = 0;
                inspirationPagesCtaModel.A0B = AnonymousClass001.A1P(parcel.readInt(), 1);
                if (parcel.readInt() == 0) {
                    inspirationPagesCtaModel.A05 = null;
                } else {
                    inspirationPagesCtaModel.A05 = parcel.readString();
                }
                inspirationPagesCtaModel.A0C = C18P.A1T(parcel);
                int i72 = parcel.readInt();
                ArrayList arrayListA0u14 = AnonymousClass001.A0u(i72);
                int iA014 = 0;
                while (iA014 < i72) {
                    iA014 = C18O.A01(parcel, classLoaderA0Q8, arrayListA0u14, iA014);
                }
                inspirationPagesCtaModel.A01 = ImmutableList.copyOf((Collection) arrayListA0u14);
                if (parcel.readInt() == 0) {
                    inspirationPagesCtaModel.A06 = null;
                } else {
                    inspirationPagesCtaModel.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationPagesCtaModel.A00 = null;
                } else {
                    inspirationPagesCtaModel.A00 = (ComposerLocation) ComposerLocation.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationPagesCtaModel.A07 = null;
                } else {
                    inspirationPagesCtaModel.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationPagesCtaModel.A08 = null;
                } else {
                    inspirationPagesCtaModel.A08 = parcel.readString();
                }
                inspirationPagesCtaModel.A09 = parcel.readInt() != 0 ? parcel.readString() : null;
                inspirationPagesCtaModel.A0D = C18P.A1T(parcel);
                inspirationPagesCtaModel.A0E = C18P.A1T(parcel);
                inspirationPagesCtaModel.A0F = C18P.A1T(parcel);
                inspirationPagesCtaModel.A0G = ECI.A1Y(parcel);
                int i73 = parcel.readInt();
                ArrayList arrayListA0u15 = AnonymousClass001.A0u(i73);
                int iA015 = 0;
                while (iA015 < i73) {
                    iA015 = C18O.A01(parcel, classLoaderA0Q8, arrayListA0u15, iA015);
                }
                inspirationPagesCtaModel.A02 = ImmutableList.copyOf((Collection) arrayListA0u15);
                int i74 = parcel.readInt();
                ArrayList arrayListA0u16 = AnonymousClass001.A0u(i74);
                int iA016 = 0;
                while (iA016 < i74) {
                    iA016 = C18O.A01(parcel, classLoaderA0Q8, arrayListA0u16, iA016);
                }
                inspirationPagesCtaModel.A03 = ImmutableList.copyOf((Collection) arrayListA0u16);
                int i75 = parcel.readInt();
                ArrayList arrayListA0u17 = AnonymousClass001.A0u(i75);
                while (iA013 < i75) {
                    iA013 = C18O.A01(parcel, classLoaderA0Q8, arrayListA0u17, iA013);
                }
                inspirationPagesCtaModel.A04 = ImmutableList.copyOf((Collection) arrayListA0u17);
                inspirationPagesCtaModel.A0A = C18P.A0j(parcel);
                reshareToStoryMetadata = inspirationPagesCtaModel;
                break;
            case 96:
                InspirationPagesCtaParams inspirationPagesCtaParams = new InspirationPagesCtaParams();
                ClassLoader classLoaderA0Q9 = C18O.A0Q(inspirationPagesCtaParams);
                ImmutableList immutableListCopyOf2 = null;
                if (parcel.readInt() == 0) {
                    inspirationPagesCtaParams.A02 = null;
                } else {
                    inspirationPagesCtaParams.A02 = parcel.readString();
                }
                inspirationPagesCtaParams.A03 = parcel.readString();
                if (parcel.readInt() == 0) {
                    inspirationPagesCtaParams.A00 = null;
                } else {
                    inspirationPagesCtaParams.A00 = EnumC52190Pev.values()[parcel.readInt()];
                }
                if (parcel.readInt() != 0) {
                    int i76 = parcel.readInt();
                    ArrayList arrayListA0u18 = AnonymousClass001.A0u(i76);
                    int iA017 = 0;
                    while (iA017 < i76) {
                        iA017 = C18O.A01(parcel, classLoaderA0Q9, arrayListA0u18, iA017);
                    }
                    immutableListCopyOf2 = ImmutableList.copyOf((Collection) arrayListA0u18);
                }
                inspirationPagesCtaParams.A01 = immutableListCopyOf2;
                inspirationPagesCtaParams.A04 = C18P.A0j(parcel);
                inspirationPagesCtaParams.A05 = parcel.readString();
                inspirationPagesCtaParams.A06 = parcel.readString();
                HashSet hashSetA0x26 = AnonymousClass001.A0x();
                int i77 = parcel.readInt();
                for (int i78 = 0; i78 < i77; i78++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x26);
                }
                inspirationPagesCtaParams.A07 = Collections.unmodifiableSet(hashSetA0x26);
                reshareToStoryMetadata = inspirationPagesCtaParams;
                break;
            case 97:
                InspirationPagesStructuredCtaModel inspirationPagesStructuredCtaModel = new InspirationPagesStructuredCtaModel();
                if (ECI.A03(parcel, inspirationPagesStructuredCtaModel) == 0) {
                    inspirationPagesStructuredCtaModel.A00 = null;
                } else {
                    inspirationPagesStructuredCtaModel.A00 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationPagesStructuredCtaModel.A01 = null;
                } else {
                    inspirationPagesStructuredCtaModel.A01 = parcel.readString();
                }
                inspirationPagesStructuredCtaModel.A02 = parcel.readInt() != 0 ? parcel.readString() : null;
                inspirationPagesStructuredCtaModel.A03 = C18P.A0j(parcel);
                reshareToStoryMetadata = inspirationPagesStructuredCtaModel;
                break;
            case 98:
                TextAudioMVAFileRefs textAudioMVAFileRefs = new TextAudioMVAFileRefs();
                textAudioMVAFileRefs.A00 = ECI.A0x(parcel, textAudioMVAFileRefs);
                textAudioMVAFileRefs.A01 = parcel.readString();
                reshareToStoryMetadata = textAudioMVAFileRefs;
                break;
            case 99:
                ReshareToStoryMetadata reshareToStoryMetadata2 = new ReshareToStoryMetadata();
                reshareToStoryMetadata2.A00 = ECI.A03(parcel, reshareToStoryMetadata2) != 0 ? parcel.readString() : null;
                reshareToStoryMetadata2.A01 = C18P.A0j(parcel);
                reshareToStoryMetadata = reshareToStoryMetadata2;
                break;
            default:
                return null;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        synchronized (AnonymousClass085.A00) {
        }
        return reshareToStoryMetadata;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        InspirationOverlayFeelingsInfo inspirationOverlayFeelingsInfo;
        int i = this.f3138$t;
        switch (i) {
            case 0:
                InspirationVideoTemplateVideoTrack inspirationVideoTemplateVideoTrack = new InspirationVideoTemplateVideoTrack();
                ClassLoader classLoaderA0Q = C18O.A0Q(inspirationVideoTemplateVideoTrack);
                int i2 = parcel.readInt();
                ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
                int iA01 = 0;
                int iA012 = 0;
                while (iA012 < i2) {
                    iA012 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u, iA012);
                }
                inspirationVideoTemplateVideoTrack.A00 = ImmutableList.copyOf((Collection) arrayListA0u);
                int i3 = parcel.readInt();
                ArrayList arrayListA0u2 = AnonymousClass001.A0u(i3);
                int iA013 = 0;
                while (iA013 < i3) {
                    iA013 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u2, iA013);
                }
                inspirationVideoTemplateVideoTrack.A01 = ImmutableList.copyOf((Collection) arrayListA0u2);
                int i4 = parcel.readInt();
                ArrayList arrayListA0u3 = AnonymousClass001.A0u(i4);
                int iA014 = 0;
                while (iA014 < i4) {
                    iA014 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u3, iA014);
                }
                inspirationVideoTemplateVideoTrack.A02 = ImmutableList.copyOf((Collection) arrayListA0u3);
                int i5 = parcel.readInt();
                ArrayList arrayListA0u4 = AnonymousClass001.A0u(i5);
                while (iA01 < i5) {
                    iA01 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u4, iA01);
                }
                inspirationVideoTemplateVideoTrack.A03 = ImmutableList.copyOf((Collection) arrayListA0u4);
                inspirationOverlayFeelingsInfo = inspirationVideoTemplateVideoTrack;
                break;
            case 1:
                InspirationVideoTemplateVideoTransition inspirationVideoTemplateVideoTransition = new InspirationVideoTemplateVideoTransition();
                ClassLoader classLoaderA0Q2 = C18O.A0Q(inspirationVideoTemplateVideoTransition);
                inspirationVideoTemplateVideoTransition.A00 = parcel.readInt();
                int i6 = parcel.readInt();
                ArrayList arrayListA0u5 = AnonymousClass001.A0u(i6);
                int iA015 = 0;
                while (iA015 < i6) {
                    iA015 = C18O.A01(parcel, classLoaderA0Q2, arrayListA0u5, iA015);
                }
                inspirationVideoTemplateVideoTransition.A03 = ImmutableList.copyOf((Collection) arrayListA0u5);
                if (parcel.readInt() == 0) {
                    inspirationVideoTemplateVideoTransition.A04 = null;
                } else {
                    inspirationVideoTemplateVideoTransition.A04 = parcel.readString();
                }
                inspirationVideoTemplateVideoTransition.A01 = parcel.readInt();
                inspirationVideoTemplateVideoTransition.A02 = parcel.readInt() != 0 ? (InspirationVideoTemplateTransitionContext) parcel.readParcelable(classLoaderA0Q2) : null;
                inspirationVideoTemplateVideoTransition.A05 = parcel.readString();
                HashSet hashSetA0x = AnonymousClass001.A0x();
                int i7 = parcel.readInt();
                for (int i8 = 0; i8 < i7; i8++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x);
                }
                inspirationVideoTemplateVideoTransition.A06 = Collections.unmodifiableSet(hashSetA0x);
                inspirationOverlayFeelingsInfo = inspirationVideoTemplateVideoTransition;
                break;
            case 2:
                InspirationWeekdayStickerModel inspirationWeekdayStickerModel = new InspirationWeekdayStickerModel();
                AbstractC22353AkE.A1T(inspirationWeekdayStickerModel);
                inspirationWeekdayStickerModel.A00 = ECJ.A0h(parcel);
                inspirationWeekdayStickerModel.A01 = parcel.readString();
                inspirationWeekdayStickerModel.A02 = parcel.readString();
                inspirationWeekdayStickerModel.A03 = ECI.A1X(parcel);
                inspirationOverlayFeelingsInfo = inspirationWeekdayStickerModel;
                break;
            case 3:
                LiveBloksStickersModel liveBloksStickersModel = new LiveBloksStickersModel();
                liveBloksStickersModel.A01 = ECI.A0x(parcel, liveBloksStickersModel);
                int i9 = parcel.readInt();
                ArrayList arrayListA0u6 = AnonymousClass001.A0u(i9);
                for (int i10 = 0; i10 < i9; i10++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u6);
                }
                liveBloksStickersModel.A00 = ImmutableList.copyOf((Collection) arrayListA0u6);
                inspirationOverlayFeelingsInfo = liveBloksStickersModel;
                break;
            case 4:
                PendingStoryShortcutAudience pendingStoryShortcutAudience = new PendingStoryShortcutAudience();
                if (ECI.A03(parcel, pendingStoryShortcutAudience) == 0) {
                    pendingStoryShortcutAudience.A00 = null;
                } else {
                    pendingStoryShortcutAudience.A00 = (DirectShareAudience) DirectShareAudience.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    pendingStoryShortcutAudience.A02 = null;
                } else {
                    pendingStoryShortcutAudience.A02 = (ComposerPageTargetData) ComposerPageTargetData.CREATOR.createFromParcel(parcel);
                }
                pendingStoryShortcutAudience.A01 = parcel.readInt() != 0 ? (ViewerContext) ViewerContext.CREATOR.createFromParcel(parcel) : null;
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                int i11 = parcel.readInt();
                for (int i12 = 0; i12 < i11; i12++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x2);
                }
                pendingStoryShortcutAudience.A03 = Collections.unmodifiableSet(hashSetA0x2);
                inspirationOverlayFeelingsInfo = pendingStoryShortcutAudience;
                break;
            case 5:
                RemoteAutoCreatedReelMediaItem remoteAutoCreatedReelMediaItem = new RemoteAutoCreatedReelMediaItem();
                if (ECI.A03(parcel, remoteAutoCreatedReelMediaItem) == 0) {
                    remoteAutoCreatedReelMediaItem.A00 = null;
                } else {
                    remoteAutoCreatedReelMediaItem.A00 = (MusicTrackParams) MusicTrackParams.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    remoteAutoCreatedReelMediaItem.A01 = null;
                } else {
                    remoteAutoCreatedReelMediaItem.A01 = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    remoteAutoCreatedReelMediaItem.A02 = null;
                } else {
                    remoteAutoCreatedReelMediaItem.A02 = AbstractC93744aC.A0W(parcel);
                }
                remoteAutoCreatedReelMediaItem.A05 = parcel.readString();
                remoteAutoCreatedReelMediaItem.A0A = ECI.A1X(parcel);
                if (parcel.readInt() == 0) {
                    remoteAutoCreatedReelMediaItem.A03 = null;
                } else {
                    remoteAutoCreatedReelMediaItem.A03 = AbstractC93744aC.A0W(parcel);
                }
                remoteAutoCreatedReelMediaItem.A04 = parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null;
                remoteAutoCreatedReelMediaItem.A06 = parcel.readString();
                remoteAutoCreatedReelMediaItem.A07 = parcel.readString();
                remoteAutoCreatedReelMediaItem.A08 = parcel.readString();
                remoteAutoCreatedReelMediaItem.A09 = parcel.readString();
                inspirationOverlayFeelingsInfo = remoteAutoCreatedReelMediaItem;
                break;
            case 6:
                SoundSyncState soundSyncState = new SoundSyncState();
                soundSyncState.A02 = ECI.A0x(parcel, soundSyncState);
                soundSyncState.A00 = parcel.readInt();
                int i13 = parcel.readInt();
                ArrayList arrayListA0u7 = AnonymousClass001.A0u(i13);
                for (int i14 = 0; i14 < i13; i14++) {
                    AnonymousClass001.A1J(arrayListA0u7, parcel.readInt());
                }
                soundSyncState.A01 = ImmutableList.copyOf((Collection) arrayListA0u7);
                inspirationOverlayFeelingsInfo = soundSyncState;
                break;
            case 7:
                SubscribeStickerModel subscribeStickerModel = new SubscribeStickerModel();
                subscribeStickerModel.A00 = AbstractC50865Og0.A1Y(parcel, subscribeStickerModel);
                inspirationOverlayFeelingsInfo = subscribeStickerModel;
                break;
            case 8:
                SuggestionComponentModel suggestionComponentModel = new SuggestionComponentModel();
                suggestionComponentModel.A00 = ECI.A0x(parcel, suggestionComponentModel);
                suggestionComponentModel.A01 = parcel.readString();
                suggestionComponentModel.A02 = parcel.readString();
                suggestionComponentModel.A03 = parcel.readString();
                inspirationOverlayFeelingsInfo = suggestionComponentModel;
                break;
            case 9:
                VideoSegmentContext videoSegmentContext = new VideoSegmentContext();
                if (ECI.A03(parcel, videoSegmentContext) == 0) {
                    videoSegmentContext.A03 = null;
                } else {
                    videoSegmentContext.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    videoSegmentContext.A02 = null;
                } else {
                    videoSegmentContext.A02 = Boolean.valueOf(ECI.A1X(parcel));
                }
                videoSegmentContext.A00 = parcel.readInt();
                videoSegmentContext.A01 = parcel.readInt();
                videoSegmentContext.A04 = parcel.readInt() != 0 ? parcel.readString() : null;
                videoSegmentContext.A05 = C18P.A0j(parcel);
                inspirationOverlayFeelingsInfo = videoSegmentContext;
                break;
            case 10:
                AttributedAsset attributedAsset = new AttributedAsset();
                if (ECI.A03(parcel, attributedAsset) == 0) {
                    attributedAsset.A00 = null;
                } else {
                    attributedAsset.A00 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    attributedAsset.A01 = null;
                } else {
                    attributedAsset.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    attributedAsset.A02 = null;
                } else {
                    attributedAsset.A02 = parcel.readString();
                }
                attributedAsset.A03 = parcel.readInt() != 0 ? parcel.readString() : null;
                attributedAsset.A04 = C18P.A0j(parcel);
                inspirationOverlayFeelingsInfo = attributedAsset;
                break;
            case 11:
                InspirationEffectAttribution inspirationEffectAttribution = new InspirationEffectAttribution();
                ClassLoader classLoaderA0Q3 = C18O.A0Q(inspirationEffectAttribution);
                int i15 = parcel.readInt();
                ArrayList arrayListA0u8 = AnonymousClass001.A0u(i15);
                int iA016 = 0;
                while (iA016 < i15) {
                    iA016 = C18O.A01(parcel, classLoaderA0Q3, arrayListA0u8, iA016);
                }
                inspirationEffectAttribution.A00 = ImmutableList.copyOf((Collection) arrayListA0u8);
                inspirationOverlayFeelingsInfo = inspirationEffectAttribution;
                break;
            case 12:
                License license = new License();
                ClassLoader classLoaderA0Q4 = C18O.A0Q(license);
                int i16 = parcel.readInt();
                ArrayList arrayListA0u9 = AnonymousClass001.A0u(i16);
                int iA017 = 0;
                while (iA017 < i16) {
                    iA017 = C18O.A01(parcel, classLoaderA0Q4, arrayListA0u9, iA017);
                }
                license.A00 = ImmutableList.copyOf((Collection) arrayListA0u9);
                if (parcel.readInt() == 0) {
                    license.A01 = null;
                } else {
                    license.A01 = parcel.readString();
                }
                license.A02 = parcel.readInt() != 0 ? parcel.readString() : null;
                license.A03 = C18P.A0j(parcel);
                inspirationOverlayFeelingsInfo = license;
                break;
            case 13:
                InspirationFont inspirationFont = new InspirationFont();
                inspirationFont.A06 = ECI.A0x(parcel, inspirationFont);
                inspirationFont.A07 = parcel.readString();
                inspirationFont.A08 = parcel.readString();
                int i17 = parcel.readInt();
                ArrayList arrayListA0u10 = AnonymousClass001.A0u(i17);
                for (int i18 = 0; i18 < i17; i18++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u10);
                }
                inspirationFont.A05 = ImmutableList.copyOf((Collection) arrayListA0u10);
                if (parcel.readInt() == 0) {
                    inspirationFont.A09 = null;
                } else {
                    inspirationFont.A09 = parcel.readString();
                }
                inspirationFont.A0A = parcel.readString();
                inspirationFont.A0B = parcel.readString();
                inspirationFont.A0E = AnonymousClass001.A1P(parcel.readInt(), 1);
                inspirationFont.A0F = C18P.A1T(parcel);
                inspirationFont.A0G = ECI.A1Z(parcel);
                inspirationFont.A01 = parcel.readInt();
                inspirationFont.A02 = parcel.readInt();
                inspirationFont.A00 = parcel.readFloat();
                inspirationFont.A0C = parcel.readString();
                inspirationFont.A0D = parcel.readString();
                inspirationFont.A03 = parcel.readInt();
                inspirationFont.A04 = parcel.readInt() != 0 ? Pg0.values()[parcel.readInt()] : null;
                inspirationOverlayFeelingsInfo = inspirationFont;
                break;
            case 14:
                AddYoursParticipationInfo addYoursParticipationInfo = new AddYoursParticipationInfo();
                if (ECI.A03(parcel, addYoursParticipationInfo) == 0) {
                    addYoursParticipationInfo.A03 = null;
                } else {
                    addYoursParticipationInfo.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    addYoursParticipationInfo.A04 = null;
                } else {
                    addYoursParticipationInfo.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    addYoursParticipationInfo.A05 = null;
                } else {
                    addYoursParticipationInfo.A05 = parcel.readString();
                }
                addYoursParticipationInfo.A00 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    addYoursParticipationInfo.A06 = null;
                } else {
                    addYoursParticipationInfo.A06 = parcel.readString();
                }
                addYoursParticipationInfo.A0E = AbstractC93754aD.A1R(parcel.readInt());
                if (parcel.readInt() == 0) {
                    addYoursParticipationInfo.A07 = null;
                } else {
                    addYoursParticipationInfo.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    addYoursParticipationInfo.A02 = null;
                } else {
                    addYoursParticipationInfo.A02 = A01(parcel);
                }
                if (parcel.readInt() == 0) {
                    addYoursParticipationInfo.A08 = null;
                } else {
                    addYoursParticipationInfo.A08 = parcel.readString();
                }
                addYoursParticipationInfo.A09 = parcel.readString();
                if (parcel.readInt() == 0) {
                    addYoursParticipationInfo.A01 = null;
                } else {
                    addYoursParticipationInfo.A01 = Pic.values()[parcel.readInt()];
                }
                addYoursParticipationInfo.A0A = parcel.readString();
                addYoursParticipationInfo.A0B = parcel.readInt() != 0 ? parcel.readString() : null;
                addYoursParticipationInfo.A0C = C18P.A0j(parcel);
                HashSet hashSetA0x3 = AnonymousClass001.A0x();
                int i19 = parcel.readInt();
                for (int i20 = 0; i20 < i19; i20++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x3);
                }
                addYoursParticipationInfo.A0D = Collections.unmodifiableSet(hashSetA0x3);
                inspirationOverlayFeelingsInfo = addYoursParticipationInfo;
                break;
            case 15:
                AddYoursTemplateParticipationInfo addYoursTemplateParticipationInfo = new AddYoursTemplateParticipationInfo();
                ClassLoader classLoaderA0Q5 = C18O.A0Q(addYoursTemplateParticipationInfo);
                addYoursTemplateParticipationInfo.A04 = parcel.readString();
                addYoursTemplateParticipationInfo.A05 = parcel.readString();
                addYoursTemplateParticipationInfo.A00 = parcel.readInt() != 0 ? Pii.values()[parcel.readInt()] : null;
                addYoursTemplateParticipationInfo.A01 = A02(parcel);
                addYoursTemplateParticipationInfo.A06 = parcel.readString();
                int i21 = parcel.readInt();
                ArrayList arrayListA0u11 = AnonymousClass001.A0u(i21);
                int iA018 = 0;
                while (iA018 < i21) {
                    iA018 = C18O.A01(parcel, classLoaderA0Q5, arrayListA0u11, iA018);
                }
                addYoursTemplateParticipationInfo.A02 = ImmutableList.copyOf((Collection) arrayListA0u11);
                addYoursTemplateParticipationInfo.A07 = parcel.readString();
                int i22 = parcel.readInt();
                ArrayList arrayListA0u12 = AnonymousClass001.A0u(i22);
                int iA019 = 0;
                while (iA019 < i22) {
                    iA019 = C18O.A01(parcel, classLoaderA0Q5, arrayListA0u12, iA019);
                }
                addYoursTemplateParticipationInfo.A03 = ImmutableList.copyOf((Collection) arrayListA0u12);
                HashSet hashSetA0x4 = AnonymousClass001.A0x();
                int i23 = parcel.readInt();
                for (int i24 = 0; i24 < i23; i24++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x4);
                }
                addYoursTemplateParticipationInfo.A08 = Collections.unmodifiableSet(hashSetA0x4);
                inspirationOverlayFeelingsInfo = addYoursTemplateParticipationInfo;
                break;
            case 16:
                AddYoursTemplatePinnedElement addYoursTemplatePinnedElement = new AddYoursTemplatePinnedElement();
                if (ECI.A03(parcel, addYoursTemplatePinnedElement) == 0) {
                    addYoursTemplatePinnedElement.A01 = null;
                } else {
                    addYoursTemplatePinnedElement.A01 = parcel.readString();
                }
                addYoursTemplatePinnedElement.A00 = parcel.readInt() != 0 ? PiW.values()[parcel.readInt()] : null;
                addYoursTemplatePinnedElement.A02 = C18P.A0j(parcel);
                inspirationOverlayFeelingsInfo = addYoursTemplatePinnedElement;
                break;
            case 17:
                AddYoursTemplateTileImpression addYoursTemplateTileImpression = new AddYoursTemplateTileImpression();
                ClassLoader classLoaderA0Q6 = C18O.A0Q(addYoursTemplateTileImpression);
                addYoursTemplateTileImpression.A01 = parcel.readString();
                addYoursTemplateTileImpression.A02 = parcel.readString();
                int i25 = parcel.readInt();
                ArrayList arrayListA0u13 = AnonymousClass001.A0u(i25);
                int iA0110 = 0;
                while (iA0110 < i25) {
                    iA0110 = C18O.A01(parcel, classLoaderA0Q6, arrayListA0u13, iA0110);
                }
                addYoursTemplateTileImpression.A00 = ImmutableList.copyOf((Collection) arrayListA0u13);
                addYoursTemplateTileImpression.A03 = parcel.readString();
                inspirationOverlayFeelingsInfo = addYoursTemplateTileImpression;
                break;
            case 18:
                CreateStickerInfo createStickerInfo = new CreateStickerInfo();
                createStickerInfo.A00 = ECI.A0x(parcel, createStickerInfo);
                createStickerInfo.A03 = AnonymousClass001.A1P(parcel.readInt(), 1);
                createStickerInfo.A04 = C18P.A1T(parcel);
                createStickerInfo.A05 = ECI.A1Z(parcel);
                createStickerInfo.A01 = parcel.readString();
                createStickerInfo.A02 = parcel.readString();
                inspirationOverlayFeelingsInfo = createStickerInfo;
                break;
            case 19:
                InspirationAIGeneratedTextInputParams inspirationAIGeneratedTextInputParams = new InspirationAIGeneratedTextInputParams();
                inspirationAIGeneratedTextInputParams.A08 = AnonymousClass001.A1P(ECI.A03(parcel, inspirationAIGeneratedTextInputParams), 1);
                if (parcel.readInt() == 0) {
                    inspirationAIGeneratedTextInputParams.A02 = null;
                } else {
                    inspirationAIGeneratedTextInputParams.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationAIGeneratedTextInputParams.A01 = null;
                } else {
                    inspirationAIGeneratedTextInputParams.A01 = Boolean.valueOf(ECI.A1Z(parcel));
                }
                if (parcel.readInt() == 0) {
                    inspirationAIGeneratedTextInputParams.A03 = null;
                } else {
                    inspirationAIGeneratedTextInputParams.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationAIGeneratedTextInputParams.A04 = null;
                } else {
                    inspirationAIGeneratedTextInputParams.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationAIGeneratedTextInputParams.A05 = null;
                } else {
                    inspirationAIGeneratedTextInputParams.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationAIGeneratedTextInputParams.A00 = null;
                } else {
                    inspirationAIGeneratedTextInputParams.A00 = Pdk.values()[parcel.readInt()];
                }
                inspirationAIGeneratedTextInputParams.A06 = parcel.readInt() != 0 ? parcel.readString() : null;
                inspirationAIGeneratedTextInputParams.A07 = C18P.A0j(parcel);
                inspirationOverlayFeelingsInfo = inspirationAIGeneratedTextInputParams;
                break;
            case 20:
                InspirationAIStylesInfo inspirationAIStylesInfo = new InspirationAIStylesInfo();
                inspirationAIStylesInfo.A00 = ECI.A0x(parcel, inspirationAIStylesInfo);
                inspirationAIStylesInfo.A01 = parcel.readString();
                inspirationAIStylesInfo.A02 = parcel.readString();
                inspirationAIStylesInfo.A03 = parcel.readString();
                inspirationOverlayFeelingsInfo = inspirationAIStylesInfo;
                break;
            case 21:
                InspirationAnswerReshareInfo inspirationAnswerReshareInfo = new InspirationAnswerReshareInfo();
                inspirationAnswerReshareInfo.A02 = ECI.A0x(parcel, inspirationAnswerReshareInfo);
                inspirationAnswerReshareInfo.A00 = parcel.readInt();
                inspirationAnswerReshareInfo.A03 = parcel.readString();
                inspirationAnswerReshareInfo.A01 = parcel.readInt();
                inspirationAnswerReshareInfo.A04 = parcel.readString();
                inspirationOverlayFeelingsInfo = inspirationAnswerReshareInfo;
                break;
            case 22:
                InspirationBloksStickerInfo inspirationBloksStickerInfo = new InspirationBloksStickerInfo();
                inspirationBloksStickerInfo.A04 = ECI.A0x(parcel, inspirationBloksStickerInfo);
                inspirationBloksStickerInfo.A05 = parcel.readString();
                inspirationBloksStickerInfo.A06 = parcel.readString();
                int i26 = parcel.readInt();
                ArrayList arrayListA0u14 = AnonymousClass001.A0u(i26);
                for (int i27 = 0; i27 < i26; i27++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u14);
                }
                inspirationBloksStickerInfo.A03 = ImmutableList.copyOf((Collection) arrayListA0u14);
                inspirationBloksStickerInfo.A01 = parcel.readInt() != 0 ? A01(parcel) : null;
                inspirationBloksStickerInfo.A07 = parcel.readString();
                inspirationBloksStickerInfo.A0A = ECI.A1X(parcel);
                inspirationBloksStickerInfo.A00 = parcel.readFloat();
                inspirationBloksStickerInfo.A08 = parcel.readString();
                inspirationBloksStickerInfo.A02 = A02(parcel);
                HashSet hashSetA0x5 = AnonymousClass001.A0x();
                int i28 = parcel.readInt();
                for (int i29 = 0; i29 < i28; i29++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x5);
                }
                inspirationBloksStickerInfo.A09 = Collections.unmodifiableSet(hashSetA0x5);
                inspirationOverlayFeelingsInfo = inspirationBloksStickerInfo;
                break;
            case 23:
                InspirationC50PostLinkStickerInfo inspirationC50PostLinkStickerInfo = new InspirationC50PostLinkStickerInfo();
                if (ECI.A03(parcel, inspirationC50PostLinkStickerInfo) == 0) {
                    inspirationC50PostLinkStickerInfo.A01 = null;
                } else {
                    inspirationC50PostLinkStickerInfo.A01 = parcel.readString();
                }
                inspirationC50PostLinkStickerInfo.A00 = parcel.readInt() != 0 ? A01(parcel) : null;
                inspirationC50PostLinkStickerInfo.A02 = C18P.A0j(parcel);
                HashSet hashSetA0x6 = AnonymousClass001.A0x();
                int i30 = parcel.readInt();
                for (int i31 = 0; i31 < i30; i31++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x6);
                }
                inspirationC50PostLinkStickerInfo.A03 = Collections.unmodifiableSet(hashSetA0x6);
                inspirationOverlayFeelingsInfo = inspirationC50PostLinkStickerInfo;
                break;
            case 24:
                InspirationChannelMessageReshareInfo inspirationChannelMessageReshareInfo = new InspirationChannelMessageReshareInfo();
                inspirationChannelMessageReshareInfo.A03 = ECI.A0x(parcel, inspirationChannelMessageReshareInfo);
                inspirationChannelMessageReshareInfo.A04 = parcel.readString();
                if (parcel.readInt() == 0) {
                    inspirationChannelMessageReshareInfo.A02 = null;
                } else {
                    inspirationChannelMessageReshareInfo.A02 = Pj8.values()[parcel.readInt()];
                }
                inspirationChannelMessageReshareInfo.A00 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    inspirationChannelMessageReshareInfo.A05 = null;
                } else {
                    inspirationChannelMessageReshareInfo.A05 = parcel.readString();
                }
                inspirationChannelMessageReshareInfo.A06 = parcel.readString();
                inspirationChannelMessageReshareInfo.A07 = parcel.readString();
                if (parcel.readInt() == 0) {
                    inspirationChannelMessageReshareInfo.A08 = null;
                } else {
                    inspirationChannelMessageReshareInfo.A08 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationChannelMessageReshareInfo.A09 = null;
                } else {
                    inspirationChannelMessageReshareInfo.A09 = parcel.readString();
                }
                inspirationChannelMessageReshareInfo.A01 = parcel.readInt() != 0 ? EnumC52224Pgn.values()[parcel.readInt()] : null;
                inspirationChannelMessageReshareInfo.A0A = parcel.readString();
                inspirationOverlayFeelingsInfo = inspirationChannelMessageReshareInfo;
                break;
            case 25:
                InspirationChannelReshareInfo inspirationChannelReshareInfo = new InspirationChannelReshareInfo();
                inspirationChannelReshareInfo.A01 = ECI.A0x(parcel, inspirationChannelReshareInfo);
                inspirationChannelReshareInfo.A02 = parcel.readString();
                inspirationChannelReshareInfo.A03 = parcel.readString();
                inspirationChannelReshareInfo.A04 = parcel.readString();
                inspirationChannelReshareInfo.A00 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    inspirationChannelReshareInfo.A05 = null;
                } else {
                    inspirationChannelReshareInfo.A05 = parcel.readString();
                }
                inspirationChannelReshareInfo.A06 = parcel.readInt() != 0 ? parcel.readString() : null;
                inspirationChannelReshareInfo.A07 = C18P.A0j(parcel);
                inspirationChannelReshareInfo.A08 = parcel.readString();
                inspirationChannelReshareInfo.A09 = parcel.readString();
                inspirationOverlayFeelingsInfo = inspirationChannelReshareInfo;
                break;
            case 26:
                InspirationCommentReshareOverlayInfo inspirationCommentReshareOverlayInfo = new InspirationCommentReshareOverlayInfo();
                inspirationCommentReshareOverlayInfo.A01 = ECI.A0x(parcel, inspirationCommentReshareOverlayInfo);
                inspirationCommentReshareOverlayInfo.A00 = A03(parcel, parcel.readInt());
                HashSet hashSetA0x7 = AnonymousClass001.A0x();
                int i32 = parcel.readInt();
                for (int i33 = 0; i33 < i32; i33++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x7);
                }
                inspirationCommentReshareOverlayInfo.A02 = Collections.unmodifiableSet(hashSetA0x7);
                inspirationOverlayFeelingsInfo = inspirationCommentReshareOverlayInfo;
                break;
            case 27:
                InspirationCommunityReshareInfo inspirationCommunityReshareInfo = new InspirationCommunityReshareInfo();
                inspirationCommunityReshareInfo.A00 = ECI.A0x(parcel, inspirationCommunityReshareInfo);
                inspirationCommunityReshareInfo.A01 = parcel.readString();
                inspirationCommunityReshareInfo.A02 = parcel.readString();
                inspirationCommunityReshareInfo.A03 = parcel.readInt() != 0 ? parcel.readString() : null;
                inspirationCommunityReshareInfo.A04 = parcel.readString();
                inspirationCommunityReshareInfo.A05 = C18P.A0j(parcel);
                inspirationCommunityReshareInfo.A06 = parcel.readString();
                inspirationOverlayFeelingsInfo = inspirationCommunityReshareInfo;
                break;
            case 28:
                InspirationDoodleParams inspirationDoodleParams = new InspirationDoodleParams();
                if (ECI.A03(parcel, inspirationDoodleParams) == 0) {
                    inspirationDoodleParams.A01 = null;
                } else {
                    inspirationDoodleParams.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationDoodleParams.A02 = null;
                } else {
                    inspirationDoodleParams.A02 = parcel.readString();
                }
                inspirationDoodleParams.A03 = parcel.readString();
                inspirationDoodleParams.A00 = parcel.readInt() != 0 ? AbstractC50864Ofz.A0b(parcel) : null;
                HashSet hashSetA0x8 = AnonymousClass001.A0x();
                int i34 = parcel.readInt();
                for (int i35 = 0; i35 < i34; i35++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x8);
                }
                inspirationDoodleParams.A04 = Collections.unmodifiableSet(hashSetA0x8);
                inspirationOverlayFeelingsInfo = inspirationDoodleParams;
                break;
            case 29:
                InspirationDoodleState inspirationDoodleState = new InspirationDoodleState();
                if (ECI.A03(parcel, inspirationDoodleState) == 0) {
                    inspirationDoodleState.A02 = null;
                } else {
                    inspirationDoodleState.A02 = EnumC40020Iyj.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationDoodleState.A03 = null;
                } else {
                    inspirationDoodleState.A03 = AbstractC93744aC.A0W(parcel);
                }
                inspirationDoodleState.A01 = parcel.readInt() != 0 ? PeP.values()[parcel.readInt()] : null;
                inspirationDoodleState.A00 = parcel.readFloat();
                HashSet hashSetA0x9 = AnonymousClass001.A0x();
                int i36 = parcel.readInt();
                for (int i37 = 0; i37 < i36; i37++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x9);
                }
                inspirationDoodleState.A04 = Collections.unmodifiableSet(hashSetA0x9);
                inspirationOverlayFeelingsInfo = inspirationDoodleState;
                break;
            case 30:
                InspirationEventInfo inspirationEventInfo = new InspirationEventInfo();
                inspirationEventInfo.A00 = ECI.A0x(parcel, inspirationEventInfo);
                inspirationEventInfo.A01 = parcel.readString();
                inspirationEventInfo.A02 = ECJ.A0h(parcel);
                inspirationOverlayFeelingsInfo = inspirationEventInfo;
                break;
            case 31:
                InspirationFeelingsInfo inspirationFeelingsInfo = new InspirationFeelingsInfo();
                int iA03 = ECI.A03(parcel, inspirationFeelingsInfo);
                ArrayList arrayListA0u15 = AnonymousClass001.A0u(iA03);
                for (int i38 = 0; i38 < iA03; i38++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u15);
                }
                inspirationFeelingsInfo.A02 = ImmutableList.copyOf((Collection) arrayListA0u15);
                inspirationFeelingsInfo.A00 = parcel.readFloat();
                inspirationFeelingsInfo.A03 = parcel.readString();
                inspirationFeelingsInfo.A04 = parcel.readString();
                inspirationFeelingsInfo.A05 = parcel.readString();
                inspirationFeelingsInfo.A06 = parcel.readString();
                inspirationFeelingsInfo.A07 = parcel.readString();
                inspirationFeelingsInfo.A01 = parcel.readFloat();
                inspirationOverlayFeelingsInfo = inspirationFeelingsInfo;
                break;
            case 32:
                InspirationForSaleStickerInfo inspirationForSaleStickerInfo = new InspirationForSaleStickerInfo();
                inspirationForSaleStickerInfo.A01 = ECI.A0x(parcel, inspirationForSaleStickerInfo);
                inspirationForSaleStickerInfo.A00 = A03(parcel, parcel.readInt());
                HashSet hashSetA0x10 = AnonymousClass001.A0x();
                int i39 = parcel.readInt();
                for (int i40 = 0; i40 < i39; i40++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x10);
                }
                inspirationForSaleStickerInfo.A02 = Collections.unmodifiableSet(hashSetA0x10);
                inspirationOverlayFeelingsInfo = inspirationForSaleStickerInfo;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                InspirationFundraiserInfo inspirationFundraiserInfo = new InspirationFundraiserInfo();
                inspirationFundraiserInfo.A01 = ECI.A0x(parcel, inspirationFundraiserInfo);
                inspirationFundraiserInfo.A02 = parcel.readString();
                inspirationFundraiserInfo.A00 = parcel.readInt();
                inspirationOverlayFeelingsInfo = inspirationFundraiserInfo;
                break;
            case 34:
                InspirationFundraiserReshareInfo inspirationFundraiserReshareInfo = new InspirationFundraiserReshareInfo();
                inspirationFundraiserReshareInfo.A02 = ECI.A03(parcel, inspirationFundraiserReshareInfo) != 0 ? parcel.readString() : null;
                inspirationFundraiserReshareInfo.A03 = parcel.readString();
                inspirationFundraiserReshareInfo.A01 = parcel.readInt();
                inspirationFundraiserReshareInfo.A04 = parcel.readString();
                inspirationFundraiserReshareInfo.A05 = parcel.readString();
                inspirationFundraiserReshareInfo.A00 = parcel.readDouble();
                inspirationFundraiserReshareInfo.A06 = C18P.A0j(parcel);
                inspirationOverlayFeelingsInfo = inspirationFundraiserReshareInfo;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                InspirationGiphyInfo inspirationGiphyInfo = new InspirationGiphyInfo();
                inspirationGiphyInfo.A00 = ECI.A0x(parcel, inspirationGiphyInfo);
                inspirationOverlayFeelingsInfo = inspirationGiphyInfo;
                break;
            case 36:
                C24750yX.A0G(parcel, 0);
                InspirationGraphQLTextWithEntities inspirationGraphQLTextWithEntities = new InspirationGraphQLTextWithEntities();
                GraphQLTextWithEntities graphQLTextWithEntitiesA00 = (GraphQLTextWithEntities) NQ3.A01(parcel);
                if (graphQLTextWithEntitiesA00 == null) {
                    graphQLTextWithEntitiesA00 = AbstractC57470So1.A00("");
                    C24750yX.A0C(graphQLTextWithEntitiesA00);
                }
                inspirationGraphQLTextWithEntities.textWithEntities = graphQLTextWithEntitiesA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                return inspirationGraphQLTextWithEntities;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                InspirationGroupEntityReshareInfo inspirationGroupEntityReshareInfo = new InspirationGroupEntityReshareInfo();
                inspirationGroupEntityReshareInfo.A02 = ECI.A0x(parcel, inspirationGroupEntityReshareInfo);
                inspirationGroupEntityReshareInfo.A00 = parcel.readInt();
                inspirationGroupEntityReshareInfo.A03 = parcel.readString();
                inspirationGroupEntityReshareInfo.A04 = parcel.readString();
                inspirationGroupEntityReshareInfo.A01 = parcel.readInt();
                inspirationOverlayFeelingsInfo = inspirationGroupEntityReshareInfo;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                InspirationHashtagStickerOverlayInfo inspirationHashtagStickerOverlayInfo = new InspirationHashtagStickerOverlayInfo();
                if (ECI.A03(parcel, inspirationHashtagStickerOverlayInfo) == 0) {
                    inspirationHashtagStickerOverlayInfo.A01 = null;
                } else {
                    inspirationHashtagStickerOverlayInfo.A01 = (InspirationTimedElementParams) InspirationTimedElementParams.CREATOR.createFromParcel(parcel);
                }
                inspirationHashtagStickerOverlayInfo.A00 = parcel.readInt() != 0 ? A01(parcel) : null;
                inspirationHashtagStickerOverlayInfo.A02 = parcel.readString();
                inspirationHashtagStickerOverlayInfo.A03 = parcel.readString();
                inspirationHashtagStickerOverlayInfo.A04 = C18P.A0j(parcel);
                HashSet hashSetA0x11 = AnonymousClass001.A0x();
                int i41 = parcel.readInt();
                for (int i42 = 0; i42 < i41; i42++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x11);
                }
                inspirationHashtagStickerOverlayInfo.A05 = Collections.unmodifiableSet(hashSetA0x11);
                inspirationOverlayFeelingsInfo = inspirationHashtagStickerOverlayInfo;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                InspirationInitialTextToolTextParams inspirationInitialTextToolTextParams = new InspirationInitialTextToolTextParams();
                if (ECI.A03(parcel, inspirationInitialTextToolTextParams) == 0) {
                    inspirationInitialTextToolTextParams.A03 = null;
                } else {
                    inspirationInitialTextToolTextParams.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationInitialTextToolTextParams.A04 = null;
                } else {
                    inspirationInitialTextToolTextParams.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationInitialTextToolTextParams.A02 = null;
                } else {
                    inspirationInitialTextToolTextParams.A02 = AbstractC44811L6q.A0R(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationInitialTextToolTextParams.A01 = null;
                } else {
                    inspirationInitialTextToolTextParams.A01 = (InspirationGraphQLTextWithEntities) InspirationGraphQLTextWithEntities.CREATOR.createFromParcel(parcel);
                }
                inspirationInitialTextToolTextParams.A00 = parcel.readInt() != 0 ? Pij.values()[parcel.readInt()] : null;
                inspirationOverlayFeelingsInfo = inspirationInitialTextToolTextParams;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                InspirationLazyStickerStyleInfo inspirationLazyStickerStyleInfo = new InspirationLazyStickerStyleInfo();
                inspirationLazyStickerStyleInfo.A00 = ECI.A03(parcel, inspirationLazyStickerStyleInfo);
                inspirationLazyStickerStyleInfo.A01 = parcel.readInt();
                inspirationLazyStickerStyleInfo.A02 = parcel.readInt();
                inspirationLazyStickerStyleInfo.A03 = parcel.readString();
                inspirationOverlayFeelingsInfo = inspirationLazyStickerStyleInfo;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                InspirationLinkInfo inspirationLinkInfo = new InspirationLinkInfo();
                AbstractC22353AkE.A1T(inspirationLinkInfo);
                inspirationLinkInfo.A00 = ECJ.A0h(parcel);
                inspirationLinkInfo.A01 = parcel.readString();
                inspirationOverlayFeelingsInfo = inspirationLinkInfo;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                InspirationOverlayAvatarStickerInfo inspirationOverlayAvatarStickerInfo = new InspirationOverlayAvatarStickerInfo();
                inspirationOverlayAvatarStickerInfo.A02 = ECI.A0x(parcel, inspirationOverlayAvatarStickerInfo);
                if (parcel.readInt() == 0) {
                    inspirationOverlayAvatarStickerInfo.A01 = null;
                } else {
                    inspirationOverlayAvatarStickerInfo.A01 = A01(parcel);
                }
                inspirationOverlayAvatarStickerInfo.A00 = parcel.readInt() != 0 ? PhX.values()[parcel.readInt()] : null;
                inspirationOverlayAvatarStickerInfo.A03 = C18P.A0j(parcel);
                HashSet hashSetA0x12 = AnonymousClass001.A0x();
                int i43 = parcel.readInt();
                for (int i44 = 0; i44 < i43; i44++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x12);
                }
                inspirationOverlayAvatarStickerInfo.A04 = Collections.unmodifiableSet(hashSetA0x12);
                inspirationOverlayFeelingsInfo = inspirationOverlayAvatarStickerInfo;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                InspirationOverlayChannelInfo inspirationOverlayChannelInfo = new InspirationOverlayChannelInfo();
                inspirationOverlayChannelInfo.A02 = ECI.A0x(parcel, inspirationOverlayChannelInfo);
                inspirationOverlayChannelInfo.A00 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    inspirationOverlayChannelInfo.A03 = null;
                } else {
                    inspirationOverlayChannelInfo.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationOverlayChannelInfo.A04 = null;
                } else {
                    inspirationOverlayChannelInfo.A04 = parcel.readString();
                }
                inspirationOverlayChannelInfo.A05 = parcel.readInt() != 0 ? parcel.readString() : null;
                inspirationOverlayChannelInfo.A01 = A02(parcel);
                inspirationOverlayChannelInfo.A06 = parcel.readString();
                inspirationOverlayChannelInfo.A07 = parcel.readString();
                inspirationOverlayChannelInfo.A08 = parcel.readString();
                inspirationOverlayChannelInfo.A09 = parcel.readString();
                inspirationOverlayChannelInfo.A0A = parcel.readString();
                HashSet hashSetA0x13 = AnonymousClass001.A0x();
                int i45 = parcel.readInt();
                for (int i46 = 0; i46 < i45; i46++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x13);
                }
                inspirationOverlayChannelInfo.A0B = Collections.unmodifiableSet(hashSetA0x13);
                inspirationOverlayFeelingsInfo = inspirationOverlayChannelInfo;
                break;
            case 44:
                InspirationOverlayChannelMessageInfo inspirationOverlayChannelMessageInfo = new InspirationOverlayChannelMessageInfo();
                if (ECI.A03(parcel, inspirationOverlayChannelMessageInfo) == 0) {
                    inspirationOverlayChannelMessageInfo.A01 = null;
                } else {
                    inspirationOverlayChannelMessageInfo.A01 = Pj8.values()[parcel.readInt()];
                }
                inspirationOverlayChannelMessageInfo.A03 = parcel.readString();
                inspirationOverlayChannelMessageInfo.A00 = parcel.readInt() != 0 ? EnumC52224Pgn.values()[parcel.readInt()] : null;
                inspirationOverlayChannelMessageInfo.A02 = A02(parcel);
                inspirationOverlayChannelMessageInfo.A04 = parcel.readString();
                HashSet hashSetA0x14 = AnonymousClass001.A0x();
                int i47 = parcel.readInt();
                for (int i48 = 0; i48 < i47; i48++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x14);
                }
                inspirationOverlayChannelMessageInfo.A05 = Collections.unmodifiableSet(hashSetA0x14);
                inspirationOverlayFeelingsInfo = inspirationOverlayChannelMessageInfo;
                break;
            case 45:
                InspirationOverlayCommunityInfo inspirationOverlayCommunityInfo = new InspirationOverlayCommunityInfo();
                inspirationOverlayCommunityInfo.A01 = ECI.A0x(parcel, inspirationOverlayCommunityInfo);
                inspirationOverlayCommunityInfo.A00 = parcel.readInt() != 0 ? A01(parcel) : null;
                inspirationOverlayCommunityInfo.A02 = C18P.A0j(parcel);
                HashSet hashSetA0x15 = AnonymousClass001.A0x();
                int i49 = parcel.readInt();
                for (int i50 = 0; i50 < i49; i50++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x15);
                }
                inspirationOverlayCommunityInfo.A03 = Collections.unmodifiableSet(hashSetA0x15);
                inspirationOverlayFeelingsInfo = inspirationOverlayCommunityInfo;
                break;
            case 46:
                InspirationOverlayEmojiStickerInfo inspirationOverlayEmojiStickerInfo = new InspirationOverlayEmojiStickerInfo();
                inspirationOverlayEmojiStickerInfo.A02 = ECI.A0x(parcel, inspirationOverlayEmojiStickerInfo);
                inspirationOverlayEmojiStickerInfo.A01 = parcel.readInt() != 0 ? A01(parcel) : null;
                inspirationOverlayEmojiStickerInfo.A00 = A00(parcel);
                HashSet hashSetA0x16 = AnonymousClass001.A0x();
                int i51 = parcel.readInt();
                for (int i52 = 0; i52 < i51; i52++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x16);
                }
                inspirationOverlayEmojiStickerInfo.A03 = Collections.unmodifiableSet(hashSetA0x16);
                inspirationOverlayFeelingsInfo = inspirationOverlayEmojiStickerInfo;
                break;
            case 47:
                InspirationOverlayEventInfo inspirationOverlayEventInfo = new InspirationOverlayEventInfo();
                inspirationOverlayEventInfo.A01 = ECI.A0x(parcel, inspirationOverlayEventInfo);
                inspirationOverlayEventInfo.A02 = parcel.readInt() != 0 ? parcel.readString() : null;
                inspirationOverlayEventInfo.A00 = A02(parcel);
                HashSet hashSetA0x17 = AnonymousClass001.A0x();
                int i53 = parcel.readInt();
                for (int i54 = 0; i54 < i53; i54++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x17);
                }
                inspirationOverlayEventInfo.A03 = Collections.unmodifiableSet(hashSetA0x17);
                inspirationOverlayFeelingsInfo = inspirationOverlayEventInfo;
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                InspirationOverlayFeedRemixStickerInfo inspirationOverlayFeedRemixStickerInfo = new InspirationOverlayFeedRemixStickerInfo();
                if (ECI.A03(parcel, inspirationOverlayFeedRemixStickerInfo) == 0) {
                    inspirationOverlayFeedRemixStickerInfo.A01 = null;
                } else {
                    inspirationOverlayFeedRemixStickerInfo.A01 = AbstractC50866Og1.A0j(parcel);
                }
                inspirationOverlayFeedRemixStickerInfo.A00 = parcel.readInt() != 0 ? A01(parcel) : null;
                inspirationOverlayFeedRemixStickerInfo.A02 = C18P.A0j(parcel);
                HashSet hashSetA0x18 = AnonymousClass001.A0x();
                int i55 = parcel.readInt();
                for (int i56 = 0; i56 < i55; i56++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x18);
                }
                inspirationOverlayFeedRemixStickerInfo.A03 = Collections.unmodifiableSet(hashSetA0x18);
                inspirationOverlayFeelingsInfo = inspirationOverlayFeedRemixStickerInfo;
                break;
            case 49:
                InspirationOverlayFeelingsInfo inspirationOverlayFeelingsInfo2 = new InspirationOverlayFeelingsInfo();
                inspirationOverlayFeelingsInfo2.A01 = ECI.A0x(parcel, inspirationOverlayFeelingsInfo2);
                inspirationOverlayFeelingsInfo2.A02 = parcel.readString();
                inspirationOverlayFeelingsInfo2.A03 = parcel.readString();
                inspirationOverlayFeelingsInfo2.A04 = parcel.readString();
                inspirationOverlayFeelingsInfo2.A00 = A03(parcel, parcel.readInt());
                inspirationOverlayFeelingsInfo2.A05 = parcel.readString();
                inspirationOverlayFeelingsInfo2.A06 = parcel.readString();
                HashSet hashSetA0x19 = AnonymousClass001.A0x();
                int i57 = parcel.readInt();
                for (int i58 = 0; i58 < i57; i58++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x19);
                }
                inspirationOverlayFeelingsInfo2.A07 = Collections.unmodifiableSet(hashSetA0x19);
                inspirationOverlayFeelingsInfo = inspirationOverlayFeelingsInfo2;
                break;
            default:
                return A05(parcel, i);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        synchronized (AnonymousClass085.A00) {
        }
        return inspirationOverlayFeelingsInfo;
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f3138$t) {
            case 0:
                return new InspirationVideoTemplateVideoTrack[i];
            case 1:
                return new InspirationVideoTemplateVideoTransition[i];
            case 2:
                return new InspirationWeekdayStickerModel[i];
            case 3:
                return new LiveBloksStickersModel[i];
            case 4:
                return new PendingStoryShortcutAudience[i];
            case 5:
                return new RemoteAutoCreatedReelMediaItem[i];
            case 6:
                return new SoundSyncState[i];
            case 7:
                return new SubscribeStickerModel[i];
            case 8:
                return new SuggestionComponentModel[i];
            case 9:
                return new VideoSegmentContext[i];
            case 10:
                return new AttributedAsset[i];
            case 11:
                return new InspirationEffectAttribution[i];
            case 12:
                return new License[i];
            case 13:
                return new InspirationFont[i];
            case 14:
                return new AddYoursParticipationInfo[i];
            case 15:
                return new AddYoursTemplateParticipationInfo[i];
            case 16:
                return new AddYoursTemplatePinnedElement[i];
            case 17:
                return new AddYoursTemplateTileImpression[i];
            case 18:
                return new CreateStickerInfo[i];
            case 19:
                return new InspirationAIGeneratedTextInputParams[i];
            case 20:
                return new InspirationAIStylesInfo[i];
            case 21:
                return new InspirationAnswerReshareInfo[i];
            case 22:
                return new InspirationBloksStickerInfo[i];
            case 23:
                return new InspirationC50PostLinkStickerInfo[i];
            case 24:
                return new InspirationChannelMessageReshareInfo[i];
            case 25:
                return new InspirationChannelReshareInfo[i];
            case 26:
                return new InspirationCommentReshareOverlayInfo[i];
            case 27:
                return new InspirationCommunityReshareInfo[i];
            case 28:
                return new InspirationDoodleParams[i];
            case 29:
                return new InspirationDoodleState[i];
            case 30:
                return new InspirationEventInfo[i];
            case 31:
                return new InspirationFeelingsInfo[i];
            case 32:
                return new InspirationForSaleStickerInfo[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new InspirationFundraiserInfo[i];
            case 34:
                return new InspirationFundraiserReshareInfo[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new InspirationGiphyInfo[i];
            case 36:
                return new InspirationGraphQLTextWithEntities[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new InspirationGroupEntityReshareInfo[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new InspirationHashtagStickerOverlayInfo[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new InspirationInitialTextToolTextParams[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new InspirationLazyStickerStyleInfo[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new InspirationLinkInfo[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new InspirationOverlayAvatarStickerInfo[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new InspirationOverlayChannelInfo[i];
            case 44:
                return new InspirationOverlayChannelMessageInfo[i];
            case 45:
                return new InspirationOverlayCommunityInfo[i];
            case 46:
                return new InspirationOverlayEmojiStickerInfo[i];
            case 47:
                return new InspirationOverlayEventInfo[i];
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new InspirationOverlayFeedRemixStickerInfo[i];
            case 49:
                return new InspirationOverlayFeelingsInfo[i];
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new InspirationOverlayFundraiserInfo[i];
            case 51:
                return new InspirationOverlayGenericInteractiveStickerInfo[i];
            case 52:
                return new InspirationOverlayGroupEntityInfo[i];
            case 53:
                return new InspirationOverlayGroupInfo[i];
            case 54:
                return new InspirationOverlayLinkInfo[i];
            case 55:
                return new InspirationOverlayParamInfo[i];
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return new InspirationOverlayParamsHolder[i];
            case 57:
                return new InspirationOverlayPhotoStickerInfo[i];
            case 58:
                return new InspirationOverlayProductInfo[i];
            case 59:
                return new InspirationOverlayStaticStickerInfo[i];
            case 60:
                return new InspirationOverlaySubscribeStickerInfo[i];
            case 61:
                return new InspirationOverlayTryMetaAiImagineInfo[i];
            case 62:
                return new InspirationOverlayWhatsappInfo[i];
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return new InspirationPollInfo[i];
            case 64:
                return new InspirationPostAndStoryReshareInfo[i];
            case 65:
                return new InspirationProductInfo[i];
            case 66:
                return new InspirationReactionInfo[i];
            case 67:
                return new InspirationReshareBackgroundCreationInfo[i];
            case 68:
                return new InspirationReshareHeaderInfo[i];
            case 69:
                return new InspirationReshareInfo[i];
            case 70:
                return new InspirationReshareLinkInfo[i];
            case 71:
                return new InspirationReshareMediaInfo[i];
            case 72:
                return new InspirationStaticStickerInfo[i];
            case 73:
                return new InspirationStaticStickerReshareInfo[i];
            case 74:
                return new InspirationStickerDrawableParams[i];
            case 75:
                return new InspirationStickerLocationInfo[i];
            case 76:
                return new InspirationStickerNameInfo[i];
            case 77:
                return new InspirationStickerParams[i];
            case 78:
                return new InspirationTagStickerOverlayInfo[i];
            case 79:
                return new InspirationTextMention[i];
            case 80:
                return new InspirationTextParams[i];
            case 81:
                return new InspirationTextState[i];
            case 82:
                return new InspirationTextStyle[i];
            case 83:
                return new InspirationVoterRegistrationInfo[i];
            case 84:
                return new InspirationWeatherInfo[i];
            case 85:
                return new InspirationWhatsappInfo[i];
            case 86:
                return new SnapbackStrategy[i];
            case 87:
                return new TextToolActiveState[i];
            case 88:
                return new VideoMediaStickerMeta[i];
            case 89:
                return new VideoMediaTextMeta[i];
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new InspirationCaptionStickerInfo[i];
            case 91:
                return new InspirationOverlayPosition[i];
            case 92:
                return new InspirationMusicStickerInfo[i];
            case 93:
                return new InspirationTimedElementParams[i];
            case 94:
                return new InspirationMultimediaBackupData[i];
            case 95:
                return new InspirationPagesCtaModel[i];
            case 96:
                return new InspirationPagesCtaParams[i];
            case 97:
                return new InspirationPagesStructuredCtaModel[i];
            case 98:
                return new TextAudioMVAFileRefs[i];
            case 99:
                return new ReshareToStoryMetadata[i];
            default:
                return C18N.A1Z();
        }
    }
}
