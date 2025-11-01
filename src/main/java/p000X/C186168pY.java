package p000X;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.activation.otms.model.OTMSContextualEntrypoint;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.video.events.VideoCacheStatus;
import com.facebook.video.heroplayer.ipc.AudioFocusLossSettings;
import com.facebook.webrtc.common.RtcUserCapabilitiesField;
import com.facebook.webrtc.models.FbWebrtcDataMessage;
import com.facebook.webrtc.models.FbWebrtcDataMessageHeader;
import com.facebook.webrtc.models.FbWebrtcGenericDataMessage;
import com.facebook.xapp.messaging.activation.messagepostauthor.model.MessagePostAuthorItem;
import com.facebook.xapp.messaging.aibot.initparams.AiComposerPreviewMetadata;
import com.facebook.xapp.messaging.aibot.initparams.AudioPromptMetadata;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenLoadPreviewParamsMetadata;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;
import com.facebook.xapp.messaging.aibot.initparams.PhotoPromptMetadata;
import com.facebook.xapp.messaging.aibot.initparams.XmaPreviewMetadata;
import com.facebook.xapp.messaging.browser.model.MessengerWebViewParams;
import com.facebook.xapp.messaging.commmunitymessaging.role.participantmetadata.CommunityRoleParticipantMetadata;
import com.facebook.xapp.messaging.composer.activation.initparams.MessagePostAuthorItemInitMetadata;
import com.facebook.xapp.messaging.composer.activation.otms.initparams.OTMSInitMetadata;
import com.facebook.xapp.messaging.composer.profile.initparams.ProfileDirectorySummaryInitMetadata;
import com.facebook.xapp.messaging.composer.send.metadata.AiBotMessageQPLLogMetadata;
import com.facebook.xapp.messaging.composer.send.metadata.SubsequentSendMetadata;
import com.facebook.xapp.messaging.emoji.service.FetchRecentEmojiResult;
import com.facebook.xapp.messaging.feature.communitymessaging.coreevents.threadinitparamsmetadata.MessengerCommunityCoreEventsThreadInitParams;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;
import com.facebook.xapp.messaging.profiledirectory.model.ProfileDirectorySummary;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionCount;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionsCount;
import com.facebook.xapp.messaging.reactions.reactors.model.Reactor;
import com.facebook.xapp.messaging.threadview.initparams.metadataprovider.metaaithreadsummary.model.MetaAiThreadSummaryMetadata;
import com.facebook.xapp.messaging.threadview.initparams.model.ComposerFocusOnLoad;
import com.facebook.xapp.messaging.threadview.initparams.model.ComposerInitialTextMetadata;
import com.facebook.xapp.messaging.threadview.initparams.model.ComposerShouldFocusOnLoadMetadata;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.facebook.xapp.messaging.threadview.model.aibotforwarded.AiForwardedMetadata;
import com.facebook.xapp.messaging.threadview.model.aigenerated.AIGeneratedMetadata;
import com.facebook.xapp.messaging.threadview.model.groupedmessages.GroupedMessageForwardMetadata;
import com.facebook.xapp.messaging.threadview.model.highlightstab.HighlightsTabMetadata;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;
import com.facebook.xapp.messaging.threadview.model.writewithai.WriteWithAiMetadata;
import com.facebook.xapp.messaging.threadview.surface.key.SurfaceKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemePayloadMap;
import com.facebook.zero.common.util.CarrierAndSimMccMnc;
import com.facebook.zero.protocol.params.FetchZeroTokenRequestParams;
import com.google.firebase.messaging.RemoteMessage;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.8pY */
/* loaded from: classes5.dex */
public final class C186168pY implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f396$t;

    public C186168pY(int i) {
        this.f396$t = i;
    }

    public static final OnThreadOpenLoadPreviewParamsMetadata A00(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        Parcelable.Creator creator = OnThreadOpenLoadPreviewParamsMetadata.CREATOR;
        Object objCreateFromParcel = parcel.readInt() == 0 ? null : AiComposerPreviewMetadata.CREATOR.createFromParcel(parcel);
        OnThreadOpenLoadPreviewParamsMetadata onThreadOpenLoadPreviewParamsMetadata = new OnThreadOpenLoadPreviewParamsMetadata();
        onThreadOpenLoadPreviewParamsMetadata.A00 = (AiComposerPreviewMetadata) objCreateFromParcel;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return onThreadOpenLoadPreviewParamsMetadata;
    }

    public static final MessagePostAuthorItemInitMetadata A01(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        Parcelable.Creator creator = MessagePostAuthorItemInitMetadata.CREATOR;
        MessagePostAuthorItem messagePostAuthorItem = (MessagePostAuthorItem) C18O.A07(parcel, MessagePostAuthorItemInitMetadata.class);
        C24750yX.A0G(messagePostAuthorItem, 1);
        MessagePostAuthorItemInitMetadata messagePostAuthorItemInitMetadata = new MessagePostAuthorItemInitMetadata();
        messagePostAuthorItemInitMetadata.A00 = messagePostAuthorItem;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return messagePostAuthorItemInitMetadata;
    }

    public static final OTMSInitMetadata A02(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        Parcelable.Creator creator = OTMSInitMetadata.CREATOR;
        OTMSContextualEntrypoint oTMSContextualEntrypoint = (OTMSContextualEntrypoint) C18O.A07(parcel, OTMSInitMetadata.class);
        C24750yX.A0G(oTMSContextualEntrypoint, 1);
        OTMSInitMetadata oTMSInitMetadata = new OTMSInitMetadata();
        oTMSInitMetadata.A00 = oTMSContextualEntrypoint;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return oTMSInitMetadata;
    }

    public static final ProfileDirectorySummaryInitMetadata A03(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        Parcelable.Creator creator = ProfileDirectorySummaryInitMetadata.CREATOR;
        ProfileDirectorySummary profileDirectorySummary = (ProfileDirectorySummary) C18O.A07(parcel, ProfileDirectorySummaryInitMetadata.class);
        C24750yX.A0G(profileDirectorySummary, 1);
        ProfileDirectorySummaryInitMetadata profileDirectorySummaryInitMetadata = new ProfileDirectorySummaryInitMetadata();
        profileDirectorySummaryInitMetadata.A00 = profileDirectorySummary;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return profileDirectorySummaryInitMetadata;
    }

    public static final MetaAiThreadSummaryMetadata A04(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        AnonymousClass289 anonymousClass289 = MetaAiThreadSummaryMetadata.A02;
        long j = parcel.readLong();
        int i = parcel.readInt();
        MetaAiThreadSummaryMetadata metaAiThreadSummaryMetadata = new MetaAiThreadSummaryMetadata();
        metaAiThreadSummaryMetadata.A01 = j;
        metaAiThreadSummaryMetadata.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return metaAiThreadSummaryMetadata;
    }

    public static final ComposerInitialTextMetadata A05(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        Parcelable.Creator creator = ComposerInitialTextMetadata.CREATOR;
        String string = parcel.readString();
        ComposerInitialTextMetadata composerInitialTextMetadata = new ComposerInitialTextMetadata();
        composerInitialTextMetadata.A00 = string;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return composerInitialTextMetadata;
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Integer num;
        Parcelable surfaceKey;
        switch (this.f396$t) {
            case 0:
                surfaceKey = new VideoCacheStatus(AbstractC165627oS.A15(parcel), C18P.A1S(parcel));
                break;
            case 1:
                surfaceKey = new AudioFocusLossSettings(parcel);
                break;
            case 2:
                surfaceKey = new RtcUserCapabilitiesField(parcel);
                break;
            case 3:
                surfaceKey = new FbWebrtcDataMessage(parcel);
                break;
            case 4:
                surfaceKey = new FbWebrtcDataMessageHeader(parcel);
                break;
            case 5:
                surfaceKey = new FbWebrtcGenericDataMessage(parcel);
                break;
            case 6:
                surfaceKey = A00(parcel);
                break;
            case 7:
                C24750yX.A0G(parcel, 0);
                AnonymousClass289 anonymousClass289 = OnThreadOpenSendMessageParamsMetadata.A0M;
                surfaceKey = new OnThreadOpenSendMessageParamsMetadata((AudioPromptMetadata) (parcel.readInt() != 0 ? AudioPromptMetadata.CREATOR.createFromParcel(parcel) : null), (PhotoPromptMetadata) (parcel.readInt() == 0 ? null : PhotoPromptMetadata.CREATOR.createFromParcel(parcel)), (XmaPreviewMetadata) (parcel.readInt() == 0 ? null : XmaPreviewMetadata.CREATOR.createFromParcel(parcel)), parcel.readInt() == 0 ? null : Boolean.valueOf(C18P.A1S(parcel)), parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.createStringArrayList());
                break;
            case 8:
                surfaceKey = new MessengerWebViewParams(parcel);
                break;
            case 9:
                C24750yX.A0G(parcel, 0);
                AnonymousClass289 anonymousClass2892 = CommunityRoleParticipantMetadata.A01;
                surfaceKey = new CommunityRoleParticipantMetadata(EnumC182658ij.valueOf(parcel.readString()));
                break;
            case 10:
                surfaceKey = A01(parcel);
                break;
            case 11:
                surfaceKey = A02(parcel);
                break;
            case 12:
                surfaceKey = A03(parcel);
                break;
            case 13:
                C24750yX.A0G(parcel, 0);
                surfaceKey = new AiBotMessageQPLLogMetadata(C18P.A1S(parcel));
                break;
            case 14:
                C24750yX.A0G(parcel, 0);
                surfaceKey = new SubsequentSendMetadata(C18P.A1S(parcel));
                break;
            case 15:
                C24750yX.A0G(parcel, 0);
                surfaceKey = new FetchRecentEmojiResult(parcel);
                break;
            case 16:
                surfaceKey = new MessengerCommunityCoreEventsThreadInitParams(parcel);
                break;
            case 17:
                C24750yX.A0G(parcel, 0);
                AnonymousClass289 anonymousClass2893 = ThreadPreviewParams.A04;
                surfaceKey = new ThreadPreviewParams(parcel.readInt() == 0 ? null : Pj8.valueOf(parcel.readString()), parcel.readString(), parcel.readInt(), C18P.A1S(parcel));
                break;
            case 18:
                surfaceKey = new Reaction(AbstractC165627oS.A15(parcel), AbstractC131246Fo.A00(parcel.readString()));
                break;
            case 19:
                surfaceKey = new MessageReactionCount(parcel);
                break;
            case 20:
                surfaceKey = new MessageReactionsCount(parcel);
                break;
            case 21:
                surfaceKey = new Reactor(AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), C18P.A1S(parcel));
                break;
            case 22:
                surfaceKey = A04(parcel);
                break;
            case 23:
                surfaceKey = A05(parcel);
                break;
            case 24:
                C24750yX.A0G(parcel, 0);
                AnonymousClass289 anonymousClass2894 = ComposerShouldFocusOnLoadMetadata.A01;
                surfaceKey = new ComposerShouldFocusOnLoadMetadata((ComposerFocusOnLoad) ComposerFocusOnLoad.CREATOR.createFromParcel(parcel));
                break;
            case 25:
                C24750yX.A0G(parcel, 0);
                surfaceKey = new MailboxThreadSourceKey((ThreadKey) C18O.A07(parcel, MailboxThreadSourceKey.class), (SurfaceKey) C18O.A07(parcel, MailboxThreadSourceKey.class));
                break;
            case 26:
                C24750yX.A0G(parcel, 0);
                surfaceKey = new AiForwardedMetadata(AnonymousClass001.A1N(parcel.readInt()), parcel.readInt() != 0);
                break;
            case 27:
                C24750yX.A0G(parcel, 0);
                int i = parcel.readInt();
                ArrayList arrayListA0u = AnonymousClass001.A0u(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayListA0u.add(Boolean.valueOf(C18P.A1S(parcel)));
                }
                surfaceKey = new AIGeneratedMetadata(arrayListA0u, parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.createStringArrayList());
                break;
            case 28:
                C24750yX.A0G(parcel, 0);
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                int i3 = parcel.readInt();
                ArrayList arrayListA0u2 = AnonymousClass001.A0u(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayListA0u2.add(C18O.A0a(parcel));
                }
                surfaceKey = new GroupedMessageForwardMetadata(parcel.readString(), arrayListCreateStringArrayList, arrayListA0u2);
                break;
            case 29:
                C24750yX.A0G(parcel, 0);
                surfaceKey = new HighlightsTabMetadata(parcel.readInt() == 0 ? null : EnumC140076h0.valueOf(parcel.readString()), AnonymousClass636.valueOf(parcel.readString()), (InterfaceC161617hP) parcel.readValue(HighlightsTabMetadata.class.getClassLoader()), C18P.A1S(parcel));
                break;
            case 30:
                surfaceKey = new Photo(parcel);
                break;
            case 31:
                String strA15 = AbstractC165627oS.A15(parcel);
                String string = parcel.readString();
                Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(C18P.A1S(parcel));
                if (parcel.readInt() == 0) {
                    num = null;
                } else {
                    String string2 = parcel.readString();
                    if (string2.equals("STYLE_1")) {
                        num = C0RG.A00;
                    } else {
                        if (!string2.equals("STYLE_2")) {
                            throw AnonymousClass001.A0L(string2);
                        }
                        num = C0RG.A01;
                    }
                }
                surfaceKey = new StickerPackMetadata(boolValueOf, num, parcel.readInt() != 0 ? C18O.A0a(parcel) : null, strA15, string, parcel.readString(), C18P.A1S(parcel));
                break;
            case 32:
                surfaceKey = new VideoAttachment(parcel);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C24750yX.A0G(parcel, 0);
                surfaceKey = new WriteWithAiMetadata(C18P.A1S(parcel));
                break;
            case 34:
                C24750yX.A0G(parcel, 0);
                surfaceKey = new SurfaceKey(parcel.readInt());
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                surfaceKey = new ThreadThemePayloadMap(parcel);
                break;
            case 36:
                surfaceKey = new CarrierAndSimMccMnc(parcel);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                surfaceKey = new CarrierAndSimMccMnc.MccMncPair(parcel);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                FetchZeroTokenRequestParams fetchZeroTokenRequestParams = new FetchZeroTokenRequestParams(parcel);
                fetchZeroTokenRequestParams.A04 = AnonymousClass001.A1N(parcel.readByte());
                fetchZeroTokenRequestParams.A03 = parcel.readByte() != 0;
                fetchZeroTokenRequestParams.A01 = parcel.readString();
                fetchZeroTokenRequestParams.A02 = parcel.readString();
                fetchZeroTokenRequestParams.A00 = parcel.readString();
                surfaceKey = fetchZeroTokenRequestParams;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                int iA00 = C2HF.A00(parcel);
                Bundle bundleA02 = null;
                while (parcel.dataPosition() < iA00) {
                    int i5 = parcel.readInt();
                    if (((char) i5) != 2) {
                        C2HF.A09(parcel, i5);
                    } else {
                        bundleA02 = C2HF.A02(parcel, i5);
                    }
                }
                C2HF.A08(parcel, iA00);
                RemoteMessage remoteMessage = new RemoteMessage();
                remoteMessage.A00 = bundleA02;
                surfaceKey = remoteMessage;
                break;
            default:
                return null;
        }
        synchronized (AnonymousClass085.A00) {
        }
        return surfaceKey;
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f396$t) {
            case 0:
                return new VideoCacheStatus[i];
            case 1:
                return new AudioFocusLossSettings[i];
            case 2:
                return new RtcUserCapabilitiesField[i];
            case 3:
                return new FbWebrtcDataMessage[i];
            case 4:
                return new FbWebrtcDataMessageHeader[i];
            case 5:
                return new FbWebrtcGenericDataMessage[i];
            case 6:
                return new OnThreadOpenLoadPreviewParamsMetadata[i];
            case 7:
                return new OnThreadOpenSendMessageParamsMetadata[i];
            case 8:
                return new MessengerWebViewParams[i];
            case 9:
                return new CommunityRoleParticipantMetadata[i];
            case 10:
                return new MessagePostAuthorItemInitMetadata[i];
            case 11:
                return new OTMSInitMetadata[i];
            case 12:
                return new ProfileDirectorySummaryInitMetadata[i];
            case 13:
                return new AiBotMessageQPLLogMetadata[i];
            case 14:
                return new SubsequentSendMetadata[i];
            case 15:
                return new FetchRecentEmojiResult[i];
            case 16:
                return new MessengerCommunityCoreEventsThreadInitParams[i];
            case 17:
                return new ThreadPreviewParams[i];
            case 18:
                return new Reaction[i];
            case 19:
                return new MessageReactionCount[i];
            case 20:
                return new MessageReactionsCount[i];
            case 21:
                return new Reactor[i];
            case 22:
                return new MetaAiThreadSummaryMetadata[i];
            case 23:
                return new ComposerInitialTextMetadata[i];
            case 24:
                return new ComposerShouldFocusOnLoadMetadata[i];
            case 25:
                return new MailboxThreadSourceKey[i];
            case 26:
                return new AiForwardedMetadata[i];
            case 27:
                return new AIGeneratedMetadata[i];
            case 28:
                return new GroupedMessageForwardMetadata[i];
            case 29:
                return new HighlightsTabMetadata[i];
            case 30:
                return new Photo[i];
            case 31:
                return new StickerPackMetadata[i];
            case 32:
                return new VideoAttachment[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new WriteWithAiMetadata[i];
            case 34:
                return new SurfaceKey[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new ThreadThemePayloadMap[i];
            case 36:
                return new CarrierAndSimMccMnc[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new CarrierAndSimMccMnc.MccMncPair[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new FetchZeroTokenRequestParams[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new RemoteMessage[i];
            default:
                return C18N.A1Z();
        }
    }
}
