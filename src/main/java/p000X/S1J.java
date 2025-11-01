package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.djinni.mcf.exception.Exception;
import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.rsys.appdrivenaudio.gen.AppDrivenAudioDevice;
import com.facebook.rsys.appdrivenaudio.gen.AppDrivenAudioTransport;
import com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerListener;
import com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerProxy;
import com.facebook.rsys.audiomixerholder.gen.AudioMixerHolder;
import com.facebook.rsys.callmanager.callintentcommon.gen.RejectCallParams;
import com.facebook.rsys.clienttransportmonitor.gen.SocketStateStats;
import com.facebook.rsys.coexcallcontext.gen.CoexCallContext;
import com.facebook.rsys.coexcallcontext.gen.CowatchContext;
import com.facebook.rsys.countdowntimer.gen.CountdownTimerApi;
import com.facebook.rsys.countdowntimer.gen.CountdownTimerFeatureModel;
import com.facebook.rsys.countdowntimer.gen.CountdownTimerModel;
import com.facebook.rsys.cowatch.gen.CowatchAddMediaDialogPrefetchModel;
import com.facebook.rsys.cowatch.gen.CowatchAdminMessageModel;
import com.facebook.rsys.cowatch.gen.CowatchBrowseSurfaceApi;
import com.facebook.rsys.cowatch.gen.CowatchClosedCaptionCallback;
import com.facebook.rsys.cowatch.gen.CowatchComponentCollectionModel;
import com.facebook.rsys.cowatch.gen.CowatchExternalMediaConfig;
import com.facebook.rsys.cowatch.gen.CowatchFetchAutoplaySuccessCallback;
import com.facebook.rsys.cowatch.gen.CowatchFetchMediaFailureCallback;
import com.facebook.rsys.cowatch.gen.CowatchFetchMediaSuccessCallback;
import com.facebook.rsys.cowatch.gen.CowatchFetchSuggestedContentQueueFailureCallback;
import com.facebook.rsys.cowatch.gen.CowatchFetchSuggestedContentQueueSuccessCallback;
import com.facebook.rsys.cowatch.gen.CowatchLiveClockProxy;
import com.facebook.rsys.cowatch.gen.CowatchLoggingApi;
import com.facebook.rsys.cowatch.gen.CowatchLoggingMetadata;
import com.facebook.rsys.cowatch.gen.CowatchMediaTabModel;
import com.facebook.rsys.cowatch.gen.CowatchPlayerCaptionModel;
import com.facebook.rsys.cowatch.gen.CowatchPlayerCaptionsModel;
import com.facebook.rsys.cowatch.gen.CowatchPlayerIosModel;
import com.facebook.rsys.cowatch.gen.CowatchRankingMetadata;
import com.facebook.rsys.cowatchad.gen.CowatchAdInsertionPoint;
import com.facebook.rsys.cowatchad.gen.CowatchAdMediaPlayerApi;
import com.facebook.rsys.cowatchad.gen.CowatchAdPlayerApi;
import com.facebook.rsys.cowatchad.gen.CowatchAdStore;
import com.facebook.rsys.cowatchad.gen.CowatchAdStoreAdBreakCompletion;
import com.facebook.rsys.cowatchad.gen.CowatchAdStoreAdInsertionPointsCompletion;
import com.facebook.rsys.devxagent.gen.DevXAgentApi;
import com.facebook.rsys.devxagent.gen.DevXAgentAppProxy;
import com.facebook.rsys.grid.gen.GridGroupOptions;
import com.facebook.rsys.heracryptocontextfactory.gen.HeraTincanIdentityStoreProxy;
import com.facebook.rsys.heracryptocontextfactory.gen.IdentityKey;
import com.facebook.rsys.heracryptocontextfactory.gen.PublicKeyHolder;
import com.facebook.rsys.livevideo.gen.LiveVideoBroadcastLifecycleCallback;
import com.facebook.rsys.livevideo.gen.LiveVideoCancelCreatedNotStartedParameters;
import com.facebook.rsys.livevideo.gen.LiveVideoEndParameters;
import com.facebook.rsys.livevideo.gen.LiveVideoMetadata;
import com.facebook.rsys.livevideo.gen.LiveVideoStore;
import com.facebook.rsys.livevideo.gen.LiveVideoStoreHandler;
import com.facebook.rsys.livewith.gen.LiveWithApi;
import com.facebook.rsys.livewith.gen.LiveWithGuest;
import com.facebook.rsys.livewith.gen.LiveWithModel;
import com.facebook.rsys.metaaivoicestate.api.gen.ChatHistory;
import com.facebook.rsys.metaaivoicestate.api.gen.ChatMessage;
import com.facebook.rsys.metaaivoicestate.api.gen.LocationData;
import com.facebook.rsys.metaaivoicestate.api.gen.ReadAloudData;
import com.facebook.rsys.metaaivoicestate.api.gen.SummarizeUnreadToolData;
import com.facebook.rsys.metaaivoicestate.api.gen.UnreadMessage;
import com.facebook.rsys.metaaivoicestate.gen.CommandData;
import com.facebook.rsys.metaaivoicestate.gen.CreatorBotClientReadyMessage;
import com.facebook.rsys.metaaivoicestate.gen.GenAiMediaStats;
import com.facebook.rsys.metaaivoicestate.gen.GenAiTextPromptViewModel;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiCaption;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiConnectState;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiMediaStatsProxy;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceCommand;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiWearableAppEventsProxy;
import com.facebook.rsys.metaaivoicestate.gen.PromptData;
import com.facebook.rsys.metaaivoicestate.gen.PsiToolRequest;
import com.facebook.rsys.metaaivoicestate.gen.SendMessageCommandData;
import com.facebook.rsys.metaaivoicestate.gen.ShapeOfFeedCommandData;
import com.facebook.rsys.metaaivoicestate.gen.ThreadSummaryCommandData;
import com.facebook.rsys.metaaivoicestate.gen.TurnMetaData;
import com.facebook.rsys.metaaivoicestate.gen.UgcBotChangeResult;
import com.facebook.rsys.metaaivoicestate.gen.WearableAppEvent;
import com.facebook.rsys.netobject.gen.NetObjectPeerMetadata;
import com.facebook.rsys.netobject.gen.NetObjectSessionCallback;
import com.facebook.rsys.netobject.gen.NetObjectSessionListener;
import com.facebook.rsys.netobject.gen.RawDataListener;
import com.facebook.rsys.perf.holders.gen.PerfListener;
import com.facebook.rsys.perf.holders.gen.PerfListenerFactory;
import com.facebook.rsys.perf.holders.gen.PerfLoggerHolder;
import com.facebook.rsys.polls.gen.PollOptionPermissionsModel;
import com.facebook.rsys.polls.gen.PollsFeaturePermissionsModel;
import com.facebook.rsys.polls.gen.PollsRemoveActionParams;
import com.facebook.rsys.reactions.gen.PendingReactionModel;
import com.facebook.rsys.reactions.gen.ReactionModel;
import com.facebook.rsys.snapshot.gen.SnapshotApi;
import com.facebook.rsys.snapshot.gen.SnapshotBuffer;
import com.facebook.rsys.snapshot.gen.SnapshotCompleteModel;
import com.facebook.rsys.snapshot.gen.SnapshotDeleteCommand;
import com.facebook.rsys.snapshot.gen.SnapshotDismissCommand;
import com.facebook.rsys.snapshot.gen.SnapshotProxyDiscardCallback;
import com.facebook.rsys.snapshot.gen.SnapshotProxySaveCallback;
import com.facebook.rsys.snapshot.gen.SnapshotProxySendCallback;
import com.facebook.rsys.snapshot.gen.SnapshotProxyStitchCallback;
import com.facebook.rsys.snapshot.gen.SnapshotRecaptureCommand;
import com.facebook.rsys.snapshot.gen.SnapshotSendCommand;
import com.facebook.rsys.transport.gen.MessageReceiveCallbacks;
import com.facebook.rsys.transport.gen.SignalingMessageIncomingStats;
import com.facebook.rsys.transport.gen.UllcEdgerayAddress;
import com.facebook.rsys.video.gen.ProcessedFrameCallbacks;
import com.facebook.rsys.videoeffect.gen.PendingFetchEffectModel;
import com.facebook.rsys.videoeffect.gen.VideoEffect;
import com.facebook.rsys.videoeffect.gen.VideoEffectApi;
import com.facebook.rsys.videoeffect.gen.VideoEffectAttribution;
import com.facebook.rsys.videoeffect.gen.VideoEffectInstruction;
import com.facebook.rsys.videoeffect.gen.VideoEffectLicense;
import com.facebook.rsys.videoeffect.gen.VideoEffectModel;
import com.facebook.rsys.videoeffect.gen.VideoEffectPeerEffectModel;
import com.facebook.rsys.videoeffect.gen.VideoEffectPrivacyModel;
import com.facebook.rsys.videoeffect.gen.VideoEffectRandomPickerModel;
import com.facebook.rsys.videoeffect.gen.VideoEffectSaveInfo;
import com.facebook.rsys.videoeffect.gen.VideoEffectVariantConfiguration;
import com.facebook.rsys.videoeffect.gen.VideoEffectVariantModel;
import com.facebook.rsys.videoeffectcommunication.gen.PeerConsentVideoEffectAlertCompletion;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationAdditionalEffectInfo;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationCallLayoutRemovingState;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationGroupEffectSharingState;
import com.facebook.rsys.videoescalation.gen.VideoEscalationModel;
import com.facebook.rsys.voiceads.gen.VoiceAdsModel;
import com.facebook.rsys.wearabledevicestate.gen.WearableDeviceStateProxy;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.mapbox.mapboxsdk.C0424R;

/* loaded from: classes11.dex */
public final class S1J implements InterfaceC881448s {

    /* renamed from: $t */
    public final int f3301$t;

    public S1J(int i) {
        this.f3301$t = i;
    }

    public static S1J A00(int i) {
        return new S1J(i);
    }

    @Override // p000X.InterfaceC881448s
    public /* bridge */ /* synthetic */ Object AIL(McfReference mcfReference) {
        switch (this.f3301$t) {
            case 0:
                return Exception.createFromMcfType(mcfReference);
            case 1:
                return AppDrivenAudioDevice.CProxy.createFromMcfType(mcfReference);
            case 2:
                return AppDrivenAudioTransport.CProxy.createFromMcfType(mcfReference);
            case 3:
                return AudioStateManagerListener.CProxy.createFromMcfType(mcfReference);
            case 4:
                return AudioStateManagerProxy.CProxy.createFromMcfType(mcfReference);
            case 5:
                return AudioMixerHolder.CProxy.createFromMcfType(mcfReference);
            case 6:
                AbstractC58279T7q.A00();
                return RejectCallParams.createFromMcfType(mcfReference);
            case 7:
                C8OZ.A00();
                return SocketStateStats.createFromMcfType(mcfReference);
            case 8:
                AbstractC58280T7r.A00();
                return CoexCallContext.createFromMcfType(mcfReference);
            case 9:
                AbstractC58280T7r.A00();
                return CowatchContext.createFromMcfType(mcfReference);
            case 10:
                return CountdownTimerApi.CProxy.createFromMcfType(mcfReference);
            case 11:
                AbstractC58281T7s.A00();
                return CountdownTimerFeatureModel.createFromMcfType(mcfReference);
            case 12:
                AbstractC58281T7s.A00();
                return CountdownTimerModel.createFromMcfType(mcfReference);
            case 13:
                AbstractC56310S0c.A00();
                return CowatchAddMediaDialogPrefetchModel.createFromMcfType(mcfReference);
            case 14:
                AbstractC56310S0c.A00();
                return CowatchAdminMessageModel.createFromMcfType(mcfReference);
            case 15:
                return CowatchBrowseSurfaceApi.CProxy.createFromMcfType(mcfReference);
            case 16:
                return CowatchClosedCaptionCallback.CProxy.createFromMcfType(mcfReference);
            case 17:
                AbstractC56310S0c.A00();
                return CowatchComponentCollectionModel.createFromMcfType(mcfReference);
            case 18:
                AbstractC56310S0c.A00();
                return CowatchExternalMediaConfig.createFromMcfType(mcfReference);
            case 19:
                return CowatchFetchAutoplaySuccessCallback.CProxy.createFromMcfType(mcfReference);
            case 20:
                return CowatchFetchMediaFailureCallback.CProxy.createFromMcfType(mcfReference);
            case 21:
                return CowatchFetchMediaSuccessCallback.CProxy.createFromMcfType(mcfReference);
            case 22:
                return CowatchFetchSuggestedContentQueueFailureCallback.CProxy.createFromMcfType(mcfReference);
            case 23:
                return CowatchFetchSuggestedContentQueueSuccessCallback.CProxy.createFromMcfType(mcfReference);
            case 24:
                return CowatchLiveClockProxy.CProxy.createFromMcfType(mcfReference);
            case 25:
                return CowatchLoggingApi.CProxy.createFromMcfType(mcfReference);
            case 26:
                AbstractC56310S0c.A00();
                return CowatchLoggingMetadata.createFromMcfType(mcfReference);
            case 27:
                AbstractC56310S0c.A00();
                return CowatchMediaTabModel.createFromMcfType(mcfReference);
            case 28:
                AbstractC56310S0c.A00();
                return CowatchPlayerCaptionModel.createFromMcfType(mcfReference);
            case 29:
                AbstractC56310S0c.A00();
                return CowatchPlayerCaptionsModel.createFromMcfType(mcfReference);
            case 30:
                AbstractC56310S0c.A00();
                return CowatchPlayerIosModel.createFromMcfType(mcfReference);
            case 31:
                AbstractC56310S0c.A00();
                return CowatchRankingMetadata.createFromMcfType(mcfReference);
            case 32:
                AbstractC58282T7t.A00();
                return CowatchAdInsertionPoint.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return CowatchAdMediaPlayerApi.CProxy.createFromMcfType(mcfReference);
            case 34:
                return CowatchAdPlayerApi.CProxy.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return CowatchAdStore.CProxy.createFromMcfType(mcfReference);
            case 36:
                return CowatchAdStoreAdBreakCompletion.CProxy.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return CowatchAdStoreAdInsertionPointsCompletion.CProxy.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return DevXAgentApi.CProxy.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return DevXAgentAppProxy.CProxy.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C8No.A00();
                return GridGroupOptions.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return HeraTincanIdentityStoreProxy.CProxy.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                AbstractC58283T7u.A00();
                return IdentityKey.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                AbstractC58283T7u.A00();
                return PublicKeyHolder.createFromMcfType(mcfReference);
            case 44:
                return LiveVideoBroadcastLifecycleCallback.CProxy.createFromMcfType(mcfReference);
            case 45:
                AbstractC58284T7v.A00();
                return LiveVideoCancelCreatedNotStartedParameters.createFromMcfType(mcfReference);
            case 46:
                AbstractC58284T7v.A00();
                return LiveVideoEndParameters.createFromMcfType(mcfReference);
            case 47:
                AbstractC58284T7v.A00();
                return LiveVideoMetadata.createFromMcfType(mcfReference);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return LiveVideoStore.CProxy.createFromMcfType(mcfReference);
            case 49:
                return LiveVideoStoreHandler.CProxy.createFromMcfType(mcfReference);
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return LiveWithApi.CProxy.createFromMcfType(mcfReference);
            case 51:
                AbstractC58285T7w.A00();
                return LiveWithGuest.createFromMcfType(mcfReference);
            case 52:
                AbstractC58285T7w.A00();
                return LiveWithModel.createFromMcfType(mcfReference);
            case 53:
                AbstractC58286T7x.A00();
                return ChatHistory.createFromMcfType(mcfReference);
            case 54:
                AbstractC58286T7x.A00();
                return ChatMessage.createFromMcfType(mcfReference);
            case 55:
                AbstractC58286T7x.A00();
                return LocationData.createFromMcfType(mcfReference);
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                AbstractC58286T7x.A00();
                return ReadAloudData.createFromMcfType(mcfReference);
            case 57:
                AbstractC58286T7x.A00();
                return SummarizeUnreadToolData.createFromMcfType(mcfReference);
            case 58:
                AbstractC58286T7x.A00();
                return UnreadMessage.createFromMcfType(mcfReference);
            case 59:
                AbstractC58287T7y.A00();
                return CommandData.createFromMcfType(mcfReference);
            case 60:
                AbstractC58287T7y.A00();
                return CreatorBotClientReadyMessage.createFromMcfType(mcfReference);
            case 61:
                AbstractC58287T7y.A00();
                return GenAiMediaStats.createFromMcfType(mcfReference);
            case 62:
                AbstractC58287T7y.A00();
                return GenAiTextPromptViewModel.createFromMcfType(mcfReference);
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                AbstractC58287T7y.A00();
                return MetaAiCaption.createFromMcfType(mcfReference);
            case 64:
                AbstractC58287T7y.A00();
                return MetaAiConnectState.createFromMcfType(mcfReference);
            case 65:
                return MetaAiMediaStatsProxy.CProxy.createFromMcfType(mcfReference);
            case 66:
                AbstractC58287T7y.A00();
                return MetaAiVoiceCommand.createFromMcfType(mcfReference);
            case 67:
                return MetaAiWearableAppEventsProxy.CProxy.createFromMcfType(mcfReference);
            case 68:
                AbstractC58287T7y.A00();
                return PromptData.createFromMcfType(mcfReference);
            case 69:
                AbstractC58287T7y.A00();
                return PsiToolRequest.createFromMcfType(mcfReference);
            case 70:
                AbstractC58287T7y.A00();
                return SendMessageCommandData.createFromMcfType(mcfReference);
            case 71:
                AbstractC58287T7y.A00();
                return ShapeOfFeedCommandData.createFromMcfType(mcfReference);
            case 72:
                AbstractC58287T7y.A00();
                return ThreadSummaryCommandData.createFromMcfType(mcfReference);
            case 73:
                AbstractC58287T7y.A00();
                return TurnMetaData.createFromMcfType(mcfReference);
            case 74:
                AbstractC58287T7y.A00();
                return UgcBotChangeResult.createFromMcfType(mcfReference);
            case 75:
                AbstractC58287T7y.A00();
                return WearableAppEvent.createFromMcfType(mcfReference);
            case 76:
                AbstractC58288T7z.A00();
                return NetObjectPeerMetadata.createFromMcfType(mcfReference);
            case 77:
                return NetObjectSessionCallback.CProxy.createFromMcfType(mcfReference);
            case 78:
                return NetObjectSessionListener.CProxy.createFromMcfType(mcfReference);
            case 79:
                return RawDataListener.CProxy.createFromMcfType(mcfReference);
            case 80:
                return PerfListener.CProxy.createFromMcfType(mcfReference);
            case 81:
                return PerfListenerFactory.CProxy.createFromMcfType(mcfReference);
            case 82:
                return PerfLoggerHolder.createFromMcfType(mcfReference);
            case 83:
                AbstractC204679nV.A00();
                return PollOptionPermissionsModel.createFromMcfType(mcfReference);
            case 84:
                AbstractC204679nV.A00();
                return PollsFeaturePermissionsModel.createFromMcfType(mcfReference);
            case 85:
                AbstractC204679nV.A00();
                return PollsRemoveActionParams.createFromMcfType(mcfReference);
            case 86:
                C8OI.A00();
                return PendingReactionModel.createFromMcfType(mcfReference);
            case 87:
                C8OI.A00();
                return ReactionModel.createFromMcfType(mcfReference);
            case 88:
                return SnapshotApi.CProxy.createFromMcfType(mcfReference);
            case 89:
                return SnapshotBuffer.createFromMcfType(mcfReference);
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return SnapshotCompleteModel.createFromMcfType(mcfReference);
            case 91:
                T80.A00();
                return SnapshotDeleteCommand.createFromMcfType(mcfReference);
            case 92:
                T80.A00();
                return SnapshotDismissCommand.createFromMcfType(mcfReference);
            case 93:
                return SnapshotProxyDiscardCallback.CProxy.createFromMcfType(mcfReference);
            case 94:
                return SnapshotProxySaveCallback.CProxy.createFromMcfType(mcfReference);
            case 95:
                return SnapshotProxySendCallback.CProxy.createFromMcfType(mcfReference);
            case 96:
                return SnapshotProxyStitchCallback.CProxy.createFromMcfType(mcfReference);
            case 97:
                T80.A00();
                return SnapshotRecaptureCommand.createFromMcfType(mcfReference);
            case 98:
                T80.A00();
                return SnapshotSendCommand.createFromMcfType(mcfReference);
            case 99:
                return MessageReceiveCallbacks.CProxy.createFromMcfType(mcfReference);
            case 100:
                AbstractC118495hp.A00();
                return SignalingMessageIncomingStats.createFromMcfType(mcfReference);
            case 101:
                AbstractC118495hp.A00();
                return UllcEdgerayAddress.createFromMcfType(mcfReference);
            case 102:
                return ProcessedFrameCallbacks.CProxy.createFromMcfType(mcfReference);
            case 103:
                return PendingFetchEffectModel.createFromMcfType(mcfReference);
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                return VideoEffect.createFromMcfType(mcfReference);
            case 105:
                return VideoEffectApi.CProxy.createFromMcfType(mcfReference);
            case 106:
                return VideoEffectAttribution.createFromMcfType(mcfReference);
            case 107:
                return VideoEffectInstruction.createFromMcfType(mcfReference);
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                return VideoEffectLicense.createFromMcfType(mcfReference);
            case 109:
                return VideoEffectModel.createFromMcfType(mcfReference);
            case 110:
                return VideoEffectPeerEffectModel.createFromMcfType(mcfReference);
            case 111:
                return VideoEffectPrivacyModel.createFromMcfType(mcfReference);
            case 112:
                return VideoEffectRandomPickerModel.createFromMcfType(mcfReference);
            case 113:
                return VideoEffectSaveInfo.createFromMcfType(mcfReference);
            case 114:
                return VideoEffectVariantConfiguration.createFromMcfType(mcfReference);
            case 115:
                return VideoEffectVariantModel.createFromMcfType(mcfReference);
            case 116:
                return PeerConsentVideoEffectAlertCompletion.CProxy.createFromMcfType(mcfReference);
            case 117:
                AbstractC176788Nt.A00();
                return VideoEffectCommunicationAdditionalEffectInfo.createFromMcfType(mcfReference);
            case 118:
                AbstractC176788Nt.A00();
                return VideoEffectCommunicationCallLayoutRemovingState.createFromMcfType(mcfReference);
            case 119:
                AbstractC176788Nt.A00();
                return VideoEffectCommunicationGroupEffectSharingState.createFromMcfType(mcfReference);
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                T82.A00();
                return VideoEscalationModel.createFromMcfType(mcfReference);
            case 121:
                AbstractC53304QBj.A00();
                return VoiceAdsModel.createFromMcfType(mcfReference);
            case 122:
                return WearableDeviceStateProxy.CProxy.createFromMcfType(mcfReference);
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC881448s
    public Class B0o() {
        switch (this.f3301$t) {
            case 0:
                return Exception.class;
            case 1:
                return AppDrivenAudioDevice.class;
            case 2:
                return AppDrivenAudioTransport.class;
            case 3:
                return AudioStateManagerListener.class;
            case 4:
                return AudioStateManagerProxy.class;
            case 5:
                return AudioMixerHolder.class;
            case 6:
                return RejectCallParams.class;
            case 7:
                return SocketStateStats.class;
            case 8:
                return CoexCallContext.class;
            case 9:
                return CowatchContext.class;
            case 10:
                return CountdownTimerApi.class;
            case 11:
                return CountdownTimerFeatureModel.class;
            case 12:
                return CountdownTimerModel.class;
            case 13:
                return CowatchAddMediaDialogPrefetchModel.class;
            case 14:
                return CowatchAdminMessageModel.class;
            case 15:
                return CowatchBrowseSurfaceApi.class;
            case 16:
                return CowatchClosedCaptionCallback.class;
            case 17:
                return CowatchComponentCollectionModel.class;
            case 18:
                return CowatchExternalMediaConfig.class;
            case 19:
                return CowatchFetchAutoplaySuccessCallback.class;
            case 20:
                return CowatchFetchMediaFailureCallback.class;
            case 21:
                return CowatchFetchMediaSuccessCallback.class;
            case 22:
                return CowatchFetchSuggestedContentQueueFailureCallback.class;
            case 23:
                return CowatchFetchSuggestedContentQueueSuccessCallback.class;
            case 24:
                return CowatchLiveClockProxy.class;
            case 25:
                return CowatchLoggingApi.class;
            case 26:
                return CowatchLoggingMetadata.class;
            case 27:
                return CowatchMediaTabModel.class;
            case 28:
                return CowatchPlayerCaptionModel.class;
            case 29:
                return CowatchPlayerCaptionsModel.class;
            case 30:
                return CowatchPlayerIosModel.class;
            case 31:
                return CowatchRankingMetadata.class;
            case 32:
                return CowatchAdInsertionPoint.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return CowatchAdMediaPlayerApi.class;
            case 34:
                return CowatchAdPlayerApi.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return CowatchAdStore.class;
            case 36:
                return CowatchAdStoreAdBreakCompletion.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return CowatchAdStoreAdInsertionPointsCompletion.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return DevXAgentApi.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return DevXAgentAppProxy.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return GridGroupOptions.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return HeraTincanIdentityStoreProxy.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return IdentityKey.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return PublicKeyHolder.class;
            case 44:
                return LiveVideoBroadcastLifecycleCallback.class;
            case 45:
                return LiveVideoCancelCreatedNotStartedParameters.class;
            case 46:
                return LiveVideoEndParameters.class;
            case 47:
                return LiveVideoMetadata.class;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return LiveVideoStore.class;
            case 49:
                return LiveVideoStoreHandler.class;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return LiveWithApi.class;
            case 51:
                return LiveWithGuest.class;
            case 52:
                return LiveWithModel.class;
            case 53:
                return ChatHistory.class;
            case 54:
                return ChatMessage.class;
            case 55:
                return LocationData.class;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return ReadAloudData.class;
            case 57:
                return SummarizeUnreadToolData.class;
            case 58:
                return UnreadMessage.class;
            case 59:
                return CommandData.class;
            case 60:
                return CreatorBotClientReadyMessage.class;
            case 61:
                return GenAiMediaStats.class;
            case 62:
                return GenAiTextPromptViewModel.class;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return MetaAiCaption.class;
            case 64:
                return MetaAiConnectState.class;
            case 65:
                return MetaAiMediaStatsProxy.class;
            case 66:
                return MetaAiVoiceCommand.class;
            case 67:
                return MetaAiWearableAppEventsProxy.class;
            case 68:
                return PromptData.class;
            case 69:
                return PsiToolRequest.class;
            case 70:
                return SendMessageCommandData.class;
            case 71:
                return ShapeOfFeedCommandData.class;
            case 72:
                return ThreadSummaryCommandData.class;
            case 73:
                return TurnMetaData.class;
            case 74:
                return UgcBotChangeResult.class;
            case 75:
                return WearableAppEvent.class;
            case 76:
                return NetObjectPeerMetadata.class;
            case 77:
                return NetObjectSessionCallback.class;
            case 78:
                return NetObjectSessionListener.class;
            case 79:
                return RawDataListener.class;
            case 80:
                return PerfListener.class;
            case 81:
                return PerfListenerFactory.class;
            case 82:
                return PerfLoggerHolder.class;
            case 83:
                return PollOptionPermissionsModel.class;
            case 84:
                return PollsFeaturePermissionsModel.class;
            case 85:
                return PollsRemoveActionParams.class;
            case 86:
                return PendingReactionModel.class;
            case 87:
                return ReactionModel.class;
            case 88:
                return SnapshotApi.class;
            case 89:
                return SnapshotBuffer.class;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return SnapshotCompleteModel.class;
            case 91:
                return SnapshotDeleteCommand.class;
            case 92:
                return SnapshotDismissCommand.class;
            case 93:
                return SnapshotProxyDiscardCallback.class;
            case 94:
                return SnapshotProxySaveCallback.class;
            case 95:
                return SnapshotProxySendCallback.class;
            case 96:
                return SnapshotProxyStitchCallback.class;
            case 97:
                return SnapshotRecaptureCommand.class;
            case 98:
                return SnapshotSendCommand.class;
            case 99:
                return MessageReceiveCallbacks.class;
            case 100:
                return SignalingMessageIncomingStats.class;
            case 101:
                return UllcEdgerayAddress.class;
            case 102:
                return ProcessedFrameCallbacks.class;
            case 103:
                return PendingFetchEffectModel.class;
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                return VideoEffect.class;
            case 105:
                return VideoEffectApi.class;
            case 106:
                return VideoEffectAttribution.class;
            case 107:
                return VideoEffectInstruction.class;
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                return VideoEffectLicense.class;
            case 109:
                return VideoEffectModel.class;
            case 110:
                return VideoEffectPeerEffectModel.class;
            case 111:
                return VideoEffectPrivacyModel.class;
            case 112:
                return VideoEffectRandomPickerModel.class;
            case 113:
                return VideoEffectSaveInfo.class;
            case 114:
                return VideoEffectVariantConfiguration.class;
            case 115:
                return VideoEffectVariantModel.class;
            case 116:
                return PeerConsentVideoEffectAlertCompletion.class;
            case 117:
                return VideoEffectCommunicationAdditionalEffectInfo.class;
            case 118:
                return VideoEffectCommunicationCallLayoutRemovingState.class;
            case 119:
                return VideoEffectCommunicationGroupEffectSharingState.class;
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                return VideoEscalationModel.class;
            case 121:
                return VoiceAdsModel.class;
            case 122:
                return WearableDeviceStateProxy.class;
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC881448s
    public long BLZ() {
        switch (this.f3301$t) {
            case 0:
                long j = Exception.sMcfTypeId;
                if (j != 0) {
                    return j;
                }
                long jNativeGetMcfTypeId = Exception.nativeGetMcfTypeId();
                Exception.sMcfTypeId = jNativeGetMcfTypeId;
                return jNativeGetMcfTypeId;
            case 1:
                long j2 = AppDrivenAudioDevice.CProxy.sMcfTypeId;
                if (j2 != 0) {
                    return j2;
                }
                long jNativeGetMcfTypeId2 = AppDrivenAudioDevice.CProxy.nativeGetMcfTypeId();
                AppDrivenAudioDevice.CProxy.sMcfTypeId = jNativeGetMcfTypeId2;
                return jNativeGetMcfTypeId2;
            case 2:
                long j3 = AppDrivenAudioTransport.CProxy.sMcfTypeId;
                if (j3 != 0) {
                    return j3;
                }
                long jNativeGetMcfTypeId3 = AppDrivenAudioTransport.CProxy.nativeGetMcfTypeId();
                AppDrivenAudioTransport.CProxy.sMcfTypeId = jNativeGetMcfTypeId3;
                return jNativeGetMcfTypeId3;
            case 3:
                long j4 = AudioStateManagerListener.CProxy.sMcfTypeId;
                if (j4 != 0) {
                    return j4;
                }
                long jNativeGetMcfTypeId4 = AudioStateManagerListener.CProxy.nativeGetMcfTypeId();
                AudioStateManagerListener.CProxy.sMcfTypeId = jNativeGetMcfTypeId4;
                return jNativeGetMcfTypeId4;
            case 4:
                long j5 = AudioStateManagerProxy.CProxy.sMcfTypeId;
                if (j5 != 0) {
                    return j5;
                }
                long jNativeGetMcfTypeId5 = AudioStateManagerProxy.CProxy.nativeGetMcfTypeId();
                AudioStateManagerProxy.CProxy.sMcfTypeId = jNativeGetMcfTypeId5;
                return jNativeGetMcfTypeId5;
            case 5:
                long j6 = AudioMixerHolder.CProxy.sMcfTypeId;
                if (j6 != 0) {
                    return j6;
                }
                long jNativeGetMcfTypeId6 = AudioMixerHolder.CProxy.nativeGetMcfTypeId();
                AudioMixerHolder.CProxy.sMcfTypeId = jNativeGetMcfTypeId6;
                return jNativeGetMcfTypeId6;
            case 6:
                AbstractC58279T7q.A00();
                long j7 = RejectCallParams.sMcfTypeId;
                if (j7 != 0) {
                    return j7;
                }
                long jNativeGetMcfTypeId7 = RejectCallParams.nativeGetMcfTypeId();
                RejectCallParams.sMcfTypeId = jNativeGetMcfTypeId7;
                return jNativeGetMcfTypeId7;
            case 7:
                C8OZ.A00();
                long j8 = SocketStateStats.sMcfTypeId;
                if (j8 != 0) {
                    return j8;
                }
                long jNativeGetMcfTypeId8 = SocketStateStats.nativeGetMcfTypeId();
                SocketStateStats.sMcfTypeId = jNativeGetMcfTypeId8;
                return jNativeGetMcfTypeId8;
            case 8:
                AbstractC58280T7r.A00();
                long j9 = CoexCallContext.sMcfTypeId;
                if (j9 != 0) {
                    return j9;
                }
                long jNativeGetMcfTypeId9 = CoexCallContext.nativeGetMcfTypeId();
                CoexCallContext.sMcfTypeId = jNativeGetMcfTypeId9;
                return jNativeGetMcfTypeId9;
            case 9:
                AbstractC58280T7r.A00();
                long j10 = CowatchContext.sMcfTypeId;
                if (j10 != 0) {
                    return j10;
                }
                long jNativeGetMcfTypeId10 = CowatchContext.nativeGetMcfTypeId();
                CowatchContext.sMcfTypeId = jNativeGetMcfTypeId10;
                return jNativeGetMcfTypeId10;
            case 10:
                long j11 = CountdownTimerApi.CProxy.sMcfTypeId;
                if (j11 != 0) {
                    return j11;
                }
                long jNativeGetMcfTypeId11 = CountdownTimerApi.CProxy.nativeGetMcfTypeId();
                CountdownTimerApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId11;
                return jNativeGetMcfTypeId11;
            case 11:
                AbstractC58281T7s.A00();
                long j12 = CountdownTimerFeatureModel.sMcfTypeId;
                if (j12 != 0) {
                    return j12;
                }
                long jNativeGetMcfTypeId12 = CountdownTimerFeatureModel.nativeGetMcfTypeId();
                CountdownTimerFeatureModel.sMcfTypeId = jNativeGetMcfTypeId12;
                return jNativeGetMcfTypeId12;
            case 12:
                AbstractC58281T7s.A00();
                long j13 = CountdownTimerModel.sMcfTypeId;
                if (j13 != 0) {
                    return j13;
                }
                long jNativeGetMcfTypeId13 = CountdownTimerModel.nativeGetMcfTypeId();
                CountdownTimerModel.sMcfTypeId = jNativeGetMcfTypeId13;
                return jNativeGetMcfTypeId13;
            case 13:
                AbstractC56310S0c.A00();
                long j14 = CowatchAddMediaDialogPrefetchModel.sMcfTypeId;
                if (j14 != 0) {
                    return j14;
                }
                long jNativeGetMcfTypeId14 = CowatchAddMediaDialogPrefetchModel.nativeGetMcfTypeId();
                CowatchAddMediaDialogPrefetchModel.sMcfTypeId = jNativeGetMcfTypeId14;
                return jNativeGetMcfTypeId14;
            case 14:
                AbstractC56310S0c.A00();
                long j15 = CowatchAdminMessageModel.sMcfTypeId;
                if (j15 != 0) {
                    return j15;
                }
                long jNativeGetMcfTypeId15 = CowatchAdminMessageModel.nativeGetMcfTypeId();
                CowatchAdminMessageModel.sMcfTypeId = jNativeGetMcfTypeId15;
                return jNativeGetMcfTypeId15;
            case 15:
                long j16 = CowatchBrowseSurfaceApi.CProxy.sMcfTypeId;
                if (j16 != 0) {
                    return j16;
                }
                long jNativeGetMcfTypeId16 = CowatchBrowseSurfaceApi.CProxy.nativeGetMcfTypeId();
                CowatchBrowseSurfaceApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId16;
                return jNativeGetMcfTypeId16;
            case 16:
                long j17 = CowatchClosedCaptionCallback.CProxy.sMcfTypeId;
                if (j17 != 0) {
                    return j17;
                }
                long jNativeGetMcfTypeId17 = CowatchClosedCaptionCallback.CProxy.nativeGetMcfTypeId();
                CowatchClosedCaptionCallback.CProxy.sMcfTypeId = jNativeGetMcfTypeId17;
                return jNativeGetMcfTypeId17;
            case 17:
                AbstractC56310S0c.A00();
                long j18 = CowatchComponentCollectionModel.sMcfTypeId;
                if (j18 != 0) {
                    return j18;
                }
                long jNativeGetMcfTypeId18 = CowatchComponentCollectionModel.nativeGetMcfTypeId();
                CowatchComponentCollectionModel.sMcfTypeId = jNativeGetMcfTypeId18;
                return jNativeGetMcfTypeId18;
            case 18:
                AbstractC56310S0c.A00();
                long j19 = CowatchExternalMediaConfig.sMcfTypeId;
                if (j19 != 0) {
                    return j19;
                }
                long jNativeGetMcfTypeId19 = CowatchExternalMediaConfig.nativeGetMcfTypeId();
                CowatchExternalMediaConfig.sMcfTypeId = jNativeGetMcfTypeId19;
                return jNativeGetMcfTypeId19;
            case 19:
                long j20 = CowatchFetchAutoplaySuccessCallback.CProxy.sMcfTypeId;
                if (j20 != 0) {
                    return j20;
                }
                long jNativeGetMcfTypeId20 = CowatchFetchAutoplaySuccessCallback.CProxy.nativeGetMcfTypeId();
                CowatchFetchAutoplaySuccessCallback.CProxy.sMcfTypeId = jNativeGetMcfTypeId20;
                return jNativeGetMcfTypeId20;
            case 20:
                long j21 = CowatchFetchMediaFailureCallback.CProxy.sMcfTypeId;
                if (j21 != 0) {
                    return j21;
                }
                long jNativeGetMcfTypeId21 = CowatchFetchMediaFailureCallback.CProxy.nativeGetMcfTypeId();
                CowatchFetchMediaFailureCallback.CProxy.sMcfTypeId = jNativeGetMcfTypeId21;
                return jNativeGetMcfTypeId21;
            case 21:
                long j22 = CowatchFetchMediaSuccessCallback.CProxy.sMcfTypeId;
                if (j22 != 0) {
                    return j22;
                }
                long jNativeGetMcfTypeId22 = CowatchFetchMediaSuccessCallback.CProxy.nativeGetMcfTypeId();
                CowatchFetchMediaSuccessCallback.CProxy.sMcfTypeId = jNativeGetMcfTypeId22;
                return jNativeGetMcfTypeId22;
            case 22:
                long j23 = CowatchFetchSuggestedContentQueueFailureCallback.CProxy.sMcfTypeId;
                if (j23 != 0) {
                    return j23;
                }
                long jNativeGetMcfTypeId23 = CowatchFetchSuggestedContentQueueFailureCallback.CProxy.nativeGetMcfTypeId();
                CowatchFetchSuggestedContentQueueFailureCallback.CProxy.sMcfTypeId = jNativeGetMcfTypeId23;
                return jNativeGetMcfTypeId23;
            case 23:
                long j24 = CowatchFetchSuggestedContentQueueSuccessCallback.CProxy.sMcfTypeId;
                if (j24 != 0) {
                    return j24;
                }
                long jNativeGetMcfTypeId24 = CowatchFetchSuggestedContentQueueSuccessCallback.CProxy.nativeGetMcfTypeId();
                CowatchFetchSuggestedContentQueueSuccessCallback.CProxy.sMcfTypeId = jNativeGetMcfTypeId24;
                return jNativeGetMcfTypeId24;
            case 24:
                long j25 = CowatchLiveClockProxy.CProxy.sMcfTypeId;
                if (j25 != 0) {
                    return j25;
                }
                long jNativeGetMcfTypeId25 = CowatchLiveClockProxy.CProxy.nativeGetMcfTypeId();
                CowatchLiveClockProxy.CProxy.sMcfTypeId = jNativeGetMcfTypeId25;
                return jNativeGetMcfTypeId25;
            case 25:
                long j26 = CowatchLoggingApi.CProxy.sMcfTypeId;
                if (j26 != 0) {
                    return j26;
                }
                long jNativeGetMcfTypeId26 = CowatchLoggingApi.CProxy.nativeGetMcfTypeId();
                CowatchLoggingApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId26;
                return jNativeGetMcfTypeId26;
            case 26:
                AbstractC56310S0c.A00();
                long j27 = CowatchLoggingMetadata.sMcfTypeId;
                if (j27 != 0) {
                    return j27;
                }
                long jNativeGetMcfTypeId27 = CowatchLoggingMetadata.nativeGetMcfTypeId();
                CowatchLoggingMetadata.sMcfTypeId = jNativeGetMcfTypeId27;
                return jNativeGetMcfTypeId27;
            case 27:
                AbstractC56310S0c.A00();
                long j28 = CowatchMediaTabModel.sMcfTypeId;
                if (j28 != 0) {
                    return j28;
                }
                long jNativeGetMcfTypeId28 = CowatchMediaTabModel.nativeGetMcfTypeId();
                CowatchMediaTabModel.sMcfTypeId = jNativeGetMcfTypeId28;
                return jNativeGetMcfTypeId28;
            case 28:
                AbstractC56310S0c.A00();
                long j29 = CowatchPlayerCaptionModel.sMcfTypeId;
                if (j29 != 0) {
                    return j29;
                }
                long jNativeGetMcfTypeId29 = CowatchPlayerCaptionModel.nativeGetMcfTypeId();
                CowatchPlayerCaptionModel.sMcfTypeId = jNativeGetMcfTypeId29;
                return jNativeGetMcfTypeId29;
            case 29:
                AbstractC56310S0c.A00();
                long j30 = CowatchPlayerCaptionsModel.sMcfTypeId;
                if (j30 != 0) {
                    return j30;
                }
                long jNativeGetMcfTypeId30 = CowatchPlayerCaptionsModel.nativeGetMcfTypeId();
                CowatchPlayerCaptionsModel.sMcfTypeId = jNativeGetMcfTypeId30;
                return jNativeGetMcfTypeId30;
            case 30:
                AbstractC56310S0c.A00();
                long j31 = CowatchPlayerIosModel.sMcfTypeId;
                if (j31 != 0) {
                    return j31;
                }
                long jNativeGetMcfTypeId31 = CowatchPlayerIosModel.nativeGetMcfTypeId();
                CowatchPlayerIosModel.sMcfTypeId = jNativeGetMcfTypeId31;
                return jNativeGetMcfTypeId31;
            case 31:
                AbstractC56310S0c.A00();
                long j32 = CowatchRankingMetadata.sMcfTypeId;
                if (j32 != 0) {
                    return j32;
                }
                long jNativeGetMcfTypeId32 = CowatchRankingMetadata.nativeGetMcfTypeId();
                CowatchRankingMetadata.sMcfTypeId = jNativeGetMcfTypeId32;
                return jNativeGetMcfTypeId32;
            case 32:
                AbstractC58282T7t.A00();
                long j33 = CowatchAdInsertionPoint.sMcfTypeId;
                if (j33 != 0) {
                    return j33;
                }
                long jNativeGetMcfTypeId33 = CowatchAdInsertionPoint.nativeGetMcfTypeId();
                CowatchAdInsertionPoint.sMcfTypeId = jNativeGetMcfTypeId33;
                return jNativeGetMcfTypeId33;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                long j34 = CowatchAdMediaPlayerApi.CProxy.sMcfTypeId;
                if (j34 != 0) {
                    return j34;
                }
                long jNativeGetMcfTypeId34 = CowatchAdMediaPlayerApi.CProxy.nativeGetMcfTypeId();
                CowatchAdMediaPlayerApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId34;
                return jNativeGetMcfTypeId34;
            case 34:
                long j35 = CowatchAdPlayerApi.CProxy.sMcfTypeId;
                if (j35 != 0) {
                    return j35;
                }
                long jNativeGetMcfTypeId35 = CowatchAdPlayerApi.CProxy.nativeGetMcfTypeId();
                CowatchAdPlayerApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId35;
                return jNativeGetMcfTypeId35;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                long j36 = CowatchAdStore.CProxy.sMcfTypeId;
                if (j36 != 0) {
                    return j36;
                }
                long jNativeGetMcfTypeId36 = CowatchAdStore.CProxy.nativeGetMcfTypeId();
                CowatchAdStore.CProxy.sMcfTypeId = jNativeGetMcfTypeId36;
                return jNativeGetMcfTypeId36;
            case 36:
                long j37 = CowatchAdStoreAdBreakCompletion.CProxy.A00;
                if (j37 != 0) {
                    return j37;
                }
                long jNativeGetMcfTypeId37 = CowatchAdStoreAdBreakCompletion.CProxy.nativeGetMcfTypeId();
                CowatchAdStoreAdBreakCompletion.CProxy.A00 = jNativeGetMcfTypeId37;
                return jNativeGetMcfTypeId37;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                long j38 = CowatchAdStoreAdInsertionPointsCompletion.CProxy.A00;
                if (j38 != 0) {
                    return j38;
                }
                long jNativeGetMcfTypeId38 = CowatchAdStoreAdInsertionPointsCompletion.CProxy.nativeGetMcfTypeId();
                CowatchAdStoreAdInsertionPointsCompletion.CProxy.A00 = jNativeGetMcfTypeId38;
                return jNativeGetMcfTypeId38;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                long j39 = DevXAgentApi.CProxy.sMcfTypeId;
                if (j39 != 0) {
                    return j39;
                }
                long jNativeGetMcfTypeId39 = DevXAgentApi.CProxy.nativeGetMcfTypeId();
                DevXAgentApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId39;
                return jNativeGetMcfTypeId39;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                long j40 = DevXAgentAppProxy.CProxy.sMcfTypeId;
                if (j40 != 0) {
                    return j40;
                }
                long jNativeGetMcfTypeId40 = DevXAgentAppProxy.CProxy.nativeGetMcfTypeId();
                DevXAgentAppProxy.CProxy.sMcfTypeId = jNativeGetMcfTypeId40;
                return jNativeGetMcfTypeId40;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C8No.A00();
                long j41 = GridGroupOptions.sMcfTypeId;
                if (j41 != 0) {
                    return j41;
                }
                long jNativeGetMcfTypeId41 = GridGroupOptions.nativeGetMcfTypeId();
                GridGroupOptions.sMcfTypeId = jNativeGetMcfTypeId41;
                return jNativeGetMcfTypeId41;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                long j42 = HeraTincanIdentityStoreProxy.CProxy.sMcfTypeId;
                if (j42 != 0) {
                    return j42;
                }
                long jNativeGetMcfTypeId42 = HeraTincanIdentityStoreProxy.CProxy.nativeGetMcfTypeId();
                HeraTincanIdentityStoreProxy.CProxy.sMcfTypeId = jNativeGetMcfTypeId42;
                return jNativeGetMcfTypeId42;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                AbstractC58283T7u.A00();
                long j43 = IdentityKey.sMcfTypeId;
                if (j43 != 0) {
                    return j43;
                }
                long jNativeGetMcfTypeId43 = IdentityKey.nativeGetMcfTypeId();
                IdentityKey.sMcfTypeId = jNativeGetMcfTypeId43;
                return jNativeGetMcfTypeId43;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                AbstractC58283T7u.A00();
                long j44 = PublicKeyHolder.sMcfTypeId;
                if (j44 != 0) {
                    return j44;
                }
                long jNativeGetMcfTypeId44 = PublicKeyHolder.nativeGetMcfTypeId();
                PublicKeyHolder.sMcfTypeId = jNativeGetMcfTypeId44;
                return jNativeGetMcfTypeId44;
            case 44:
                long j45 = LiveVideoBroadcastLifecycleCallback.CProxy.sMcfTypeId;
                if (j45 != 0) {
                    return j45;
                }
                long jNativeGetMcfTypeId45 = LiveVideoBroadcastLifecycleCallback.CProxy.nativeGetMcfTypeId();
                LiveVideoBroadcastLifecycleCallback.CProxy.sMcfTypeId = jNativeGetMcfTypeId45;
                return jNativeGetMcfTypeId45;
            case 45:
                AbstractC58284T7v.A00();
                long j46 = LiveVideoCancelCreatedNotStartedParameters.sMcfTypeId;
                if (j46 != 0) {
                    return j46;
                }
                long jNativeGetMcfTypeId46 = LiveVideoCancelCreatedNotStartedParameters.nativeGetMcfTypeId();
                LiveVideoCancelCreatedNotStartedParameters.sMcfTypeId = jNativeGetMcfTypeId46;
                return jNativeGetMcfTypeId46;
            case 46:
                AbstractC58284T7v.A00();
                long j47 = LiveVideoEndParameters.sMcfTypeId;
                if (j47 != 0) {
                    return j47;
                }
                long jNativeGetMcfTypeId47 = LiveVideoEndParameters.nativeGetMcfTypeId();
                LiveVideoEndParameters.sMcfTypeId = jNativeGetMcfTypeId47;
                return jNativeGetMcfTypeId47;
            case 47:
                AbstractC58284T7v.A00();
                long j48 = LiveVideoMetadata.sMcfTypeId;
                if (j48 != 0) {
                    return j48;
                }
                long jNativeGetMcfTypeId48 = LiveVideoMetadata.nativeGetMcfTypeId();
                LiveVideoMetadata.sMcfTypeId = jNativeGetMcfTypeId48;
                return jNativeGetMcfTypeId48;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                long j49 = LiveVideoStore.CProxy.sMcfTypeId;
                if (j49 != 0) {
                    return j49;
                }
                long jNativeGetMcfTypeId49 = LiveVideoStore.CProxy.nativeGetMcfTypeId();
                LiveVideoStore.CProxy.sMcfTypeId = jNativeGetMcfTypeId49;
                return jNativeGetMcfTypeId49;
            case 49:
                long j50 = LiveVideoStoreHandler.CProxy.sMcfTypeId;
                if (j50 != 0) {
                    return j50;
                }
                long jNativeGetMcfTypeId50 = LiveVideoStoreHandler.CProxy.nativeGetMcfTypeId();
                LiveVideoStoreHandler.CProxy.sMcfTypeId = jNativeGetMcfTypeId50;
                return jNativeGetMcfTypeId50;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                long j51 = LiveWithApi.CProxy.sMcfTypeId;
                if (j51 != 0) {
                    return j51;
                }
                long jNativeGetMcfTypeId51 = LiveWithApi.CProxy.nativeGetMcfTypeId();
                LiveWithApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId51;
                return jNativeGetMcfTypeId51;
            case 51:
                AbstractC58285T7w.A00();
                long j52 = LiveWithGuest.sMcfTypeId;
                if (j52 != 0) {
                    return j52;
                }
                long jNativeGetMcfTypeId52 = LiveWithGuest.nativeGetMcfTypeId();
                LiveWithGuest.sMcfTypeId = jNativeGetMcfTypeId52;
                return jNativeGetMcfTypeId52;
            case 52:
                AbstractC58285T7w.A00();
                long j53 = LiveWithModel.sMcfTypeId;
                if (j53 != 0) {
                    return j53;
                }
                long jNativeGetMcfTypeId53 = LiveWithModel.nativeGetMcfTypeId();
                LiveWithModel.sMcfTypeId = jNativeGetMcfTypeId53;
                return jNativeGetMcfTypeId53;
            case 53:
                AbstractC58286T7x.A00();
                long j54 = ChatHistory.sMcfTypeId;
                if (j54 != 0) {
                    return j54;
                }
                long jNativeGetMcfTypeId54 = ChatHistory.nativeGetMcfTypeId();
                ChatHistory.sMcfTypeId = jNativeGetMcfTypeId54;
                return jNativeGetMcfTypeId54;
            case 54:
                AbstractC58286T7x.A00();
                long j55 = ChatMessage.sMcfTypeId;
                if (j55 != 0) {
                    return j55;
                }
                long jNativeGetMcfTypeId55 = ChatMessage.nativeGetMcfTypeId();
                ChatMessage.sMcfTypeId = jNativeGetMcfTypeId55;
                return jNativeGetMcfTypeId55;
            case 55:
                AbstractC58286T7x.A00();
                long j56 = LocationData.sMcfTypeId;
                if (j56 != 0) {
                    return j56;
                }
                long jNativeGetMcfTypeId56 = LocationData.nativeGetMcfTypeId();
                LocationData.sMcfTypeId = jNativeGetMcfTypeId56;
                return jNativeGetMcfTypeId56;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                AbstractC58286T7x.A00();
                long j57 = ReadAloudData.sMcfTypeId;
                if (j57 != 0) {
                    return j57;
                }
                long jNativeGetMcfTypeId57 = ReadAloudData.nativeGetMcfTypeId();
                ReadAloudData.sMcfTypeId = jNativeGetMcfTypeId57;
                return jNativeGetMcfTypeId57;
            case 57:
                AbstractC58286T7x.A00();
                long j58 = SummarizeUnreadToolData.sMcfTypeId;
                if (j58 != 0) {
                    return j58;
                }
                long jNativeGetMcfTypeId58 = SummarizeUnreadToolData.nativeGetMcfTypeId();
                SummarizeUnreadToolData.sMcfTypeId = jNativeGetMcfTypeId58;
                return jNativeGetMcfTypeId58;
            case 58:
                AbstractC58286T7x.A00();
                long j59 = UnreadMessage.sMcfTypeId;
                if (j59 != 0) {
                    return j59;
                }
                long jNativeGetMcfTypeId59 = UnreadMessage.nativeGetMcfTypeId();
                UnreadMessage.sMcfTypeId = jNativeGetMcfTypeId59;
                return jNativeGetMcfTypeId59;
            case 59:
                AbstractC58287T7y.A00();
                long j60 = CommandData.sMcfTypeId;
                if (j60 != 0) {
                    return j60;
                }
                long jNativeGetMcfTypeId60 = CommandData.nativeGetMcfTypeId();
                CommandData.sMcfTypeId = jNativeGetMcfTypeId60;
                return jNativeGetMcfTypeId60;
            case 60:
                AbstractC58287T7y.A00();
                long j61 = CreatorBotClientReadyMessage.sMcfTypeId;
                if (j61 != 0) {
                    return j61;
                }
                long jNativeGetMcfTypeId61 = CreatorBotClientReadyMessage.nativeGetMcfTypeId();
                CreatorBotClientReadyMessage.sMcfTypeId = jNativeGetMcfTypeId61;
                return jNativeGetMcfTypeId61;
            case 61:
                AbstractC58287T7y.A00();
                long j62 = GenAiMediaStats.sMcfTypeId;
                if (j62 != 0) {
                    return j62;
                }
                long jNativeGetMcfTypeId62 = GenAiMediaStats.nativeGetMcfTypeId();
                GenAiMediaStats.sMcfTypeId = jNativeGetMcfTypeId62;
                return jNativeGetMcfTypeId62;
            case 62:
                AbstractC58287T7y.A00();
                long j63 = GenAiTextPromptViewModel.sMcfTypeId;
                if (j63 != 0) {
                    return j63;
                }
                long jNativeGetMcfTypeId63 = GenAiTextPromptViewModel.nativeGetMcfTypeId();
                GenAiTextPromptViewModel.sMcfTypeId = jNativeGetMcfTypeId63;
                return jNativeGetMcfTypeId63;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                AbstractC58287T7y.A00();
                long j64 = MetaAiCaption.sMcfTypeId;
                if (j64 != 0) {
                    return j64;
                }
                long jNativeGetMcfTypeId64 = MetaAiCaption.nativeGetMcfTypeId();
                MetaAiCaption.sMcfTypeId = jNativeGetMcfTypeId64;
                return jNativeGetMcfTypeId64;
            case 64:
                AbstractC58287T7y.A00();
                long j65 = MetaAiConnectState.sMcfTypeId;
                if (j65 != 0) {
                    return j65;
                }
                long jNativeGetMcfTypeId65 = MetaAiConnectState.nativeGetMcfTypeId();
                MetaAiConnectState.sMcfTypeId = jNativeGetMcfTypeId65;
                return jNativeGetMcfTypeId65;
            case 65:
                long j66 = MetaAiMediaStatsProxy.CProxy.sMcfTypeId;
                if (j66 != 0) {
                    return j66;
                }
                long jNativeGetMcfTypeId66 = MetaAiMediaStatsProxy.CProxy.nativeGetMcfTypeId();
                MetaAiMediaStatsProxy.CProxy.sMcfTypeId = jNativeGetMcfTypeId66;
                return jNativeGetMcfTypeId66;
            case 66:
                AbstractC58287T7y.A00();
                long j67 = MetaAiVoiceCommand.sMcfTypeId;
                if (j67 != 0) {
                    return j67;
                }
                long jNativeGetMcfTypeId67 = MetaAiVoiceCommand.nativeGetMcfTypeId();
                MetaAiVoiceCommand.sMcfTypeId = jNativeGetMcfTypeId67;
                return jNativeGetMcfTypeId67;
            case 67:
                long j68 = MetaAiWearableAppEventsProxy.CProxy.sMcfTypeId;
                if (j68 != 0) {
                    return j68;
                }
                long jNativeGetMcfTypeId68 = MetaAiWearableAppEventsProxy.CProxy.nativeGetMcfTypeId();
                MetaAiWearableAppEventsProxy.CProxy.sMcfTypeId = jNativeGetMcfTypeId68;
                return jNativeGetMcfTypeId68;
            case 68:
                AbstractC58287T7y.A00();
                long j69 = PromptData.sMcfTypeId;
                if (j69 != 0) {
                    return j69;
                }
                long jNativeGetMcfTypeId69 = PromptData.nativeGetMcfTypeId();
                PromptData.sMcfTypeId = jNativeGetMcfTypeId69;
                return jNativeGetMcfTypeId69;
            case 69:
                AbstractC58287T7y.A00();
                long j70 = PsiToolRequest.sMcfTypeId;
                if (j70 != 0) {
                    return j70;
                }
                long jNativeGetMcfTypeId70 = PsiToolRequest.nativeGetMcfTypeId();
                PsiToolRequest.sMcfTypeId = jNativeGetMcfTypeId70;
                return jNativeGetMcfTypeId70;
            case 70:
                AbstractC58287T7y.A00();
                long j71 = SendMessageCommandData.sMcfTypeId;
                if (j71 != 0) {
                    return j71;
                }
                long jNativeGetMcfTypeId71 = SendMessageCommandData.nativeGetMcfTypeId();
                SendMessageCommandData.sMcfTypeId = jNativeGetMcfTypeId71;
                return jNativeGetMcfTypeId71;
            case 71:
                AbstractC58287T7y.A00();
                long j72 = ShapeOfFeedCommandData.sMcfTypeId;
                if (j72 != 0) {
                    return j72;
                }
                long jNativeGetMcfTypeId72 = ShapeOfFeedCommandData.nativeGetMcfTypeId();
                ShapeOfFeedCommandData.sMcfTypeId = jNativeGetMcfTypeId72;
                return jNativeGetMcfTypeId72;
            case 72:
                AbstractC58287T7y.A00();
                long j73 = ThreadSummaryCommandData.sMcfTypeId;
                if (j73 != 0) {
                    return j73;
                }
                long jNativeGetMcfTypeId73 = ThreadSummaryCommandData.nativeGetMcfTypeId();
                ThreadSummaryCommandData.sMcfTypeId = jNativeGetMcfTypeId73;
                return jNativeGetMcfTypeId73;
            case 73:
                AbstractC58287T7y.A00();
                long j74 = TurnMetaData.sMcfTypeId;
                if (j74 != 0) {
                    return j74;
                }
                long jNativeGetMcfTypeId74 = TurnMetaData.nativeGetMcfTypeId();
                TurnMetaData.sMcfTypeId = jNativeGetMcfTypeId74;
                return jNativeGetMcfTypeId74;
            case 74:
                AbstractC58287T7y.A00();
                long j75 = UgcBotChangeResult.sMcfTypeId;
                if (j75 != 0) {
                    return j75;
                }
                long jNativeGetMcfTypeId75 = UgcBotChangeResult.nativeGetMcfTypeId();
                UgcBotChangeResult.sMcfTypeId = jNativeGetMcfTypeId75;
                return jNativeGetMcfTypeId75;
            case 75:
                AbstractC58287T7y.A00();
                long j76 = WearableAppEvent.sMcfTypeId;
                if (j76 != 0) {
                    return j76;
                }
                long jNativeGetMcfTypeId76 = WearableAppEvent.nativeGetMcfTypeId();
                WearableAppEvent.sMcfTypeId = jNativeGetMcfTypeId76;
                return jNativeGetMcfTypeId76;
            case 76:
                AbstractC58288T7z.A00();
                long j77 = NetObjectPeerMetadata.sMcfTypeId;
                if (j77 != 0) {
                    return j77;
                }
                long jNativeGetMcfTypeId77 = NetObjectPeerMetadata.nativeGetMcfTypeId();
                NetObjectPeerMetadata.sMcfTypeId = jNativeGetMcfTypeId77;
                return jNativeGetMcfTypeId77;
            case 77:
                long j78 = NetObjectSessionCallback.CProxy.sMcfTypeId;
                if (j78 != 0) {
                    return j78;
                }
                long jNativeGetMcfTypeId78 = NetObjectSessionCallback.CProxy.nativeGetMcfTypeId();
                NetObjectSessionCallback.CProxy.sMcfTypeId = jNativeGetMcfTypeId78;
                return jNativeGetMcfTypeId78;
            case 78:
                long j79 = NetObjectSessionListener.CProxy.sMcfTypeId;
                if (j79 != 0) {
                    return j79;
                }
                long jNativeGetMcfTypeId79 = NetObjectSessionListener.CProxy.nativeGetMcfTypeId();
                NetObjectSessionListener.CProxy.sMcfTypeId = jNativeGetMcfTypeId79;
                return jNativeGetMcfTypeId79;
            case 79:
                long j80 = RawDataListener.CProxy.sMcfTypeId;
                if (j80 != 0) {
                    return j80;
                }
                long jNativeGetMcfTypeId80 = RawDataListener.CProxy.nativeGetMcfTypeId();
                RawDataListener.CProxy.sMcfTypeId = jNativeGetMcfTypeId80;
                return jNativeGetMcfTypeId80;
            case 80:
                long j81 = PerfListener.CProxy.sMcfTypeId;
                if (j81 != 0) {
                    return j81;
                }
                long jNativeGetMcfTypeId81 = PerfListener.CProxy.nativeGetMcfTypeId();
                PerfListener.CProxy.sMcfTypeId = jNativeGetMcfTypeId81;
                return jNativeGetMcfTypeId81;
            case 81:
                long j82 = PerfListenerFactory.CProxy.sMcfTypeId;
                if (j82 != 0) {
                    return j82;
                }
                long jNativeGetMcfTypeId82 = PerfListenerFactory.CProxy.nativeGetMcfTypeId();
                PerfListenerFactory.CProxy.sMcfTypeId = jNativeGetMcfTypeId82;
                return jNativeGetMcfTypeId82;
            case 82:
                long j83 = PerfLoggerHolder.sMcfTypeId;
                if (j83 != 0) {
                    return j83;
                }
                long jNativeGetMcfTypeId83 = PerfLoggerHolder.nativeGetMcfTypeId();
                PerfLoggerHolder.sMcfTypeId = jNativeGetMcfTypeId83;
                return jNativeGetMcfTypeId83;
            case 83:
                AbstractC204679nV.A00();
                long j84 = PollOptionPermissionsModel.sMcfTypeId;
                if (j84 != 0) {
                    return j84;
                }
                long jNativeGetMcfTypeId84 = PollOptionPermissionsModel.nativeGetMcfTypeId();
                PollOptionPermissionsModel.sMcfTypeId = jNativeGetMcfTypeId84;
                return jNativeGetMcfTypeId84;
            case 84:
                AbstractC204679nV.A00();
                long j85 = PollsFeaturePermissionsModel.sMcfTypeId;
                if (j85 != 0) {
                    return j85;
                }
                long jNativeGetMcfTypeId85 = PollsFeaturePermissionsModel.nativeGetMcfTypeId();
                PollsFeaturePermissionsModel.sMcfTypeId = jNativeGetMcfTypeId85;
                return jNativeGetMcfTypeId85;
            case 85:
                AbstractC204679nV.A00();
                long j86 = PollsRemoveActionParams.sMcfTypeId;
                if (j86 != 0) {
                    return j86;
                }
                long jNativeGetMcfTypeId86 = PollsRemoveActionParams.nativeGetMcfTypeId();
                PollsRemoveActionParams.sMcfTypeId = jNativeGetMcfTypeId86;
                return jNativeGetMcfTypeId86;
            case 86:
                C8OI.A00();
                long j87 = PendingReactionModel.sMcfTypeId;
                if (j87 != 0) {
                    return j87;
                }
                long jNativeGetMcfTypeId87 = PendingReactionModel.nativeGetMcfTypeId();
                PendingReactionModel.sMcfTypeId = jNativeGetMcfTypeId87;
                return jNativeGetMcfTypeId87;
            case 87:
                C8OI.A00();
                long j88 = ReactionModel.sMcfTypeId;
                if (j88 != 0) {
                    return j88;
                }
                long jNativeGetMcfTypeId88 = ReactionModel.nativeGetMcfTypeId();
                ReactionModel.sMcfTypeId = jNativeGetMcfTypeId88;
                return jNativeGetMcfTypeId88;
            case 88:
                long j89 = SnapshotApi.CProxy.sMcfTypeId;
                if (j89 != 0) {
                    return j89;
                }
                long jNativeGetMcfTypeId89 = SnapshotApi.CProxy.nativeGetMcfTypeId();
                SnapshotApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId89;
                return jNativeGetMcfTypeId89;
            case 89:
                long j90 = SnapshotBuffer.sMcfTypeId;
                if (j90 != 0) {
                    return j90;
                }
                long jNativeGetMcfTypeId90 = SnapshotBuffer.nativeGetMcfTypeId();
                SnapshotBuffer.sMcfTypeId = jNativeGetMcfTypeId90;
                return jNativeGetMcfTypeId90;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                long j91 = SnapshotCompleteModel.sMcfTypeId;
                if (j91 != 0) {
                    return j91;
                }
                long jNativeGetMcfTypeId91 = SnapshotCompleteModel.nativeGetMcfTypeId();
                SnapshotCompleteModel.sMcfTypeId = jNativeGetMcfTypeId91;
                return jNativeGetMcfTypeId91;
            case 91:
                T80.A00();
                long j92 = SnapshotDeleteCommand.sMcfTypeId;
                if (j92 != 0) {
                    return j92;
                }
                long jNativeGetMcfTypeId92 = SnapshotDeleteCommand.nativeGetMcfTypeId();
                SnapshotDeleteCommand.sMcfTypeId = jNativeGetMcfTypeId92;
                return jNativeGetMcfTypeId92;
            case 92:
                T80.A00();
                long j93 = SnapshotDismissCommand.sMcfTypeId;
                if (j93 != 0) {
                    return j93;
                }
                long jNativeGetMcfTypeId93 = SnapshotDismissCommand.nativeGetMcfTypeId();
                SnapshotDismissCommand.sMcfTypeId = jNativeGetMcfTypeId93;
                return jNativeGetMcfTypeId93;
            case 93:
                long j94 = SnapshotProxyDiscardCallback.CProxy.sMcfTypeId;
                if (j94 != 0) {
                    return j94;
                }
                long jNativeGetMcfTypeId94 = SnapshotProxyDiscardCallback.CProxy.nativeGetMcfTypeId();
                SnapshotProxyDiscardCallback.CProxy.sMcfTypeId = jNativeGetMcfTypeId94;
                return jNativeGetMcfTypeId94;
            case 94:
                long j95 = SnapshotProxySaveCallback.CProxy.sMcfTypeId;
                if (j95 != 0) {
                    return j95;
                }
                long jNativeGetMcfTypeId95 = SnapshotProxySaveCallback.CProxy.nativeGetMcfTypeId();
                SnapshotProxySaveCallback.CProxy.sMcfTypeId = jNativeGetMcfTypeId95;
                return jNativeGetMcfTypeId95;
            case 95:
                long j96 = SnapshotProxySendCallback.CProxy.sMcfTypeId;
                if (j96 != 0) {
                    return j96;
                }
                long jNativeGetMcfTypeId96 = SnapshotProxySendCallback.CProxy.nativeGetMcfTypeId();
                SnapshotProxySendCallback.CProxy.sMcfTypeId = jNativeGetMcfTypeId96;
                return jNativeGetMcfTypeId96;
            case 96:
                long j97 = SnapshotProxyStitchCallback.CProxy.sMcfTypeId;
                if (j97 != 0) {
                    return j97;
                }
                long jNativeGetMcfTypeId97 = SnapshotProxyStitchCallback.CProxy.nativeGetMcfTypeId();
                SnapshotProxyStitchCallback.CProxy.sMcfTypeId = jNativeGetMcfTypeId97;
                return jNativeGetMcfTypeId97;
            case 97:
                T80.A00();
                long j98 = SnapshotRecaptureCommand.sMcfTypeId;
                if (j98 != 0) {
                    return j98;
                }
                long jNativeGetMcfTypeId98 = SnapshotRecaptureCommand.nativeGetMcfTypeId();
                SnapshotRecaptureCommand.sMcfTypeId = jNativeGetMcfTypeId98;
                return jNativeGetMcfTypeId98;
            case 98:
                T80.A00();
                long j99 = SnapshotSendCommand.sMcfTypeId;
                if (j99 != 0) {
                    return j99;
                }
                long jNativeGetMcfTypeId99 = SnapshotSendCommand.nativeGetMcfTypeId();
                SnapshotSendCommand.sMcfTypeId = jNativeGetMcfTypeId99;
                return jNativeGetMcfTypeId99;
            case 99:
                long j100 = MessageReceiveCallbacks.CProxy.A00;
                if (j100 != 0) {
                    return j100;
                }
                long jNativeGetMcfTypeId100 = MessageReceiveCallbacks.CProxy.nativeGetMcfTypeId();
                MessageReceiveCallbacks.CProxy.A00 = jNativeGetMcfTypeId100;
                return jNativeGetMcfTypeId100;
            case 100:
                AbstractC118495hp.A00();
                long j101 = SignalingMessageIncomingStats.sMcfTypeId;
                if (j101 != 0) {
                    return j101;
                }
                long jNativeGetMcfTypeId101 = SignalingMessageIncomingStats.nativeGetMcfTypeId();
                SignalingMessageIncomingStats.sMcfTypeId = jNativeGetMcfTypeId101;
                return jNativeGetMcfTypeId101;
            case 101:
                AbstractC118495hp.A00();
                long j102 = UllcEdgerayAddress.sMcfTypeId;
                if (j102 != 0) {
                    return j102;
                }
                long jNativeGetMcfTypeId102 = UllcEdgerayAddress.nativeGetMcfTypeId();
                UllcEdgerayAddress.sMcfTypeId = jNativeGetMcfTypeId102;
                return jNativeGetMcfTypeId102;
            case 102:
                long j103 = ProcessedFrameCallbacks.CProxy.sMcfTypeId;
                if (j103 != 0) {
                    return j103;
                }
                long jNativeGetMcfTypeId103 = ProcessedFrameCallbacks.CProxy.nativeGetMcfTypeId();
                ProcessedFrameCallbacks.CProxy.sMcfTypeId = jNativeGetMcfTypeId103;
                return jNativeGetMcfTypeId103;
            case 103:
                long j104 = PendingFetchEffectModel.sMcfTypeId;
                if (j104 != 0) {
                    return j104;
                }
                long jNativeGetMcfTypeId104 = PendingFetchEffectModel.nativeGetMcfTypeId();
                PendingFetchEffectModel.sMcfTypeId = jNativeGetMcfTypeId104;
                return jNativeGetMcfTypeId104;
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                long j105 = VideoEffect.sMcfTypeId;
                if (j105 != 0) {
                    return j105;
                }
                long jNativeGetMcfTypeId105 = VideoEffect.nativeGetMcfTypeId();
                VideoEffect.sMcfTypeId = jNativeGetMcfTypeId105;
                return jNativeGetMcfTypeId105;
            case 105:
                long j106 = VideoEffectApi.CProxy.sMcfTypeId;
                if (j106 != 0) {
                    return j106;
                }
                long jNativeGetMcfTypeId106 = VideoEffectApi.CProxy.nativeGetMcfTypeId();
                VideoEffectApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId106;
                return jNativeGetMcfTypeId106;
            case 106:
                long j107 = VideoEffectAttribution.sMcfTypeId;
                if (j107 != 0) {
                    return j107;
                }
                long jNativeGetMcfTypeId107 = VideoEffectAttribution.nativeGetMcfTypeId();
                VideoEffectAttribution.sMcfTypeId = jNativeGetMcfTypeId107;
                return jNativeGetMcfTypeId107;
            case 107:
                long j108 = VideoEffectInstruction.sMcfTypeId;
                if (j108 != 0) {
                    return j108;
                }
                long jNativeGetMcfTypeId108 = VideoEffectInstruction.nativeGetMcfTypeId();
                VideoEffectInstruction.sMcfTypeId = jNativeGetMcfTypeId108;
                return jNativeGetMcfTypeId108;
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                long j109 = VideoEffectLicense.sMcfTypeId;
                if (j109 != 0) {
                    return j109;
                }
                long jNativeGetMcfTypeId109 = VideoEffectLicense.nativeGetMcfTypeId();
                VideoEffectLicense.sMcfTypeId = jNativeGetMcfTypeId109;
                return jNativeGetMcfTypeId109;
            case 109:
                long j110 = VideoEffectModel.sMcfTypeId;
                if (j110 != 0) {
                    return j110;
                }
                long jNativeGetMcfTypeId110 = VideoEffectModel.nativeGetMcfTypeId();
                VideoEffectModel.sMcfTypeId = jNativeGetMcfTypeId110;
                return jNativeGetMcfTypeId110;
            case 110:
                long j111 = VideoEffectPeerEffectModel.sMcfTypeId;
                if (j111 != 0) {
                    return j111;
                }
                long jNativeGetMcfTypeId111 = VideoEffectPeerEffectModel.nativeGetMcfTypeId();
                VideoEffectPeerEffectModel.sMcfTypeId = jNativeGetMcfTypeId111;
                return jNativeGetMcfTypeId111;
            case 111:
                long j112 = VideoEffectPrivacyModel.sMcfTypeId;
                if (j112 != 0) {
                    return j112;
                }
                long jNativeGetMcfTypeId112 = VideoEffectPrivacyModel.nativeGetMcfTypeId();
                VideoEffectPrivacyModel.sMcfTypeId = jNativeGetMcfTypeId112;
                return jNativeGetMcfTypeId112;
            case 112:
                long j113 = VideoEffectRandomPickerModel.sMcfTypeId;
                if (j113 != 0) {
                    return j113;
                }
                long jNativeGetMcfTypeId113 = VideoEffectRandomPickerModel.nativeGetMcfTypeId();
                VideoEffectRandomPickerModel.sMcfTypeId = jNativeGetMcfTypeId113;
                return jNativeGetMcfTypeId113;
            case 113:
                long j114 = VideoEffectSaveInfo.sMcfTypeId;
                if (j114 != 0) {
                    return j114;
                }
                long jNativeGetMcfTypeId114 = VideoEffectSaveInfo.nativeGetMcfTypeId();
                VideoEffectSaveInfo.sMcfTypeId = jNativeGetMcfTypeId114;
                return jNativeGetMcfTypeId114;
            case 114:
                long j115 = VideoEffectVariantConfiguration.sMcfTypeId;
                if (j115 != 0) {
                    return j115;
                }
                long jNativeGetMcfTypeId115 = VideoEffectVariantConfiguration.nativeGetMcfTypeId();
                VideoEffectVariantConfiguration.sMcfTypeId = jNativeGetMcfTypeId115;
                return jNativeGetMcfTypeId115;
            case 115:
                long j116 = VideoEffectVariantModel.sMcfTypeId;
                if (j116 != 0) {
                    return j116;
                }
                long jNativeGetMcfTypeId116 = VideoEffectVariantModel.nativeGetMcfTypeId();
                VideoEffectVariantModel.sMcfTypeId = jNativeGetMcfTypeId116;
                return jNativeGetMcfTypeId116;
            case 116:
                long j117 = PeerConsentVideoEffectAlertCompletion.CProxy.sMcfTypeId;
                if (j117 != 0) {
                    return j117;
                }
                long jNativeGetMcfTypeId117 = PeerConsentVideoEffectAlertCompletion.CProxy.nativeGetMcfTypeId();
                PeerConsentVideoEffectAlertCompletion.CProxy.sMcfTypeId = jNativeGetMcfTypeId117;
                return jNativeGetMcfTypeId117;
            case 117:
                AbstractC176788Nt.A00();
                long j118 = VideoEffectCommunicationAdditionalEffectInfo.sMcfTypeId;
                if (j118 != 0) {
                    return j118;
                }
                long jNativeGetMcfTypeId118 = VideoEffectCommunicationAdditionalEffectInfo.nativeGetMcfTypeId();
                VideoEffectCommunicationAdditionalEffectInfo.sMcfTypeId = jNativeGetMcfTypeId118;
                return jNativeGetMcfTypeId118;
            case 118:
                AbstractC176788Nt.A00();
                long j119 = VideoEffectCommunicationCallLayoutRemovingState.sMcfTypeId;
                if (j119 != 0) {
                    return j119;
                }
                long jNativeGetMcfTypeId119 = VideoEffectCommunicationCallLayoutRemovingState.nativeGetMcfTypeId();
                VideoEffectCommunicationCallLayoutRemovingState.sMcfTypeId = jNativeGetMcfTypeId119;
                return jNativeGetMcfTypeId119;
            case 119:
                AbstractC176788Nt.A00();
                long j120 = VideoEffectCommunicationGroupEffectSharingState.sMcfTypeId;
                if (j120 != 0) {
                    return j120;
                }
                long jNativeGetMcfTypeId120 = VideoEffectCommunicationGroupEffectSharingState.nativeGetMcfTypeId();
                VideoEffectCommunicationGroupEffectSharingState.sMcfTypeId = jNativeGetMcfTypeId120;
                return jNativeGetMcfTypeId120;
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                T82.A00();
                long j121 = VideoEscalationModel.sMcfTypeId;
                if (j121 != 0) {
                    return j121;
                }
                long jNativeGetMcfTypeId121 = VideoEscalationModel.nativeGetMcfTypeId();
                VideoEscalationModel.sMcfTypeId = jNativeGetMcfTypeId121;
                return jNativeGetMcfTypeId121;
            case 121:
                AbstractC53304QBj.A00();
                long j122 = VoiceAdsModel.sMcfTypeId;
                if (j122 != 0) {
                    return j122;
                }
                long jNativeGetMcfTypeId122 = VoiceAdsModel.nativeGetMcfTypeId();
                VoiceAdsModel.sMcfTypeId = jNativeGetMcfTypeId122;
                return jNativeGetMcfTypeId122;
            case 122:
                long j123 = WearableDeviceStateProxy.CProxy.sMcfTypeId;
                if (j123 != 0) {
                    return j123;
                }
                long jNativeGetMcfTypeId123 = WearableDeviceStateProxy.CProxy.nativeGetMcfTypeId();
                WearableDeviceStateProxy.CProxy.sMcfTypeId = jNativeGetMcfTypeId123;
                return jNativeGetMcfTypeId123;
            default:
                return 0L;
        }
    }
}
