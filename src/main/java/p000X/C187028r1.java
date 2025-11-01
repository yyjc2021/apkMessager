package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.msys.mci.Execution;
import com.facebook.rsys.appinfo.gen.AppInfo;
import com.facebook.rsys.appstate.gen.AppstateApi;
import com.facebook.rsys.appstate.gen.AppstateModel;
import com.facebook.rsys.audio.frame.gen.AudioFrameDetails;
import com.facebook.rsys.audio.frame.gen.AudioFrameMetadata;
import com.facebook.rsys.audio.gen.AudioEncodedPacket;
import com.facebook.rsys.audio.gen.AudioInputRoute;
import com.facebook.rsys.audio.gen.AudioModel;
import com.facebook.rsys.audio.gen.AudioOutputRoute;
import com.facebook.rsys.audio.gen.AudioPipelineContext;
import com.facebook.rsys.audio.gen.AudioStream;
import com.facebook.rsys.audio.gen.EnableAudioParameters;
import com.facebook.rsys.audioevents.gen.AudioEventsModel;
import com.facebook.rsys.call.datamessage.gen.DataMessage;
import com.facebook.rsys.call.gen.AddUsersOptions;
import com.facebook.rsys.call.gen.CallNotification;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.call.gen.ParticipantMediaState;
import com.facebook.rsys.callcontext.gen.CallContext;
import com.facebook.rsys.callinfo.gen.CallInfo;
import com.facebook.rsys.callinfo.gen.UserProfile;
import com.facebook.rsys.callintent.gen.CallIntent;
import com.facebook.rsys.callintent.gen.CallIntentCreationResult;
import com.facebook.rsys.callintent.gen.IncomingCallInfo;
import com.facebook.rsys.callmanager.callintentcommon.gen.InitCallConfig;
import com.facebook.rsys.callmanager.gen.ApiBag;
import com.facebook.rsys.callmanager.gen.CallManagerConfig;
import com.facebook.rsys.callmanager.gen.CodecInfo;
import com.facebook.rsys.callmanager.gen.UserContext;
import com.facebook.rsys.camera.gen.CameraModel;
import com.facebook.rsys.chatdtransportsender.gen.ChatDTransportSenderSendInput;
import com.facebook.rsys.chatdtransportsender.gen.ChatdStats;
import com.facebook.rsys.clienttransportmonitor.gen.RsysCallStatus;
import com.facebook.rsys.crypto.gen.CryptoContextHolder;
import com.facebook.rsys.crypto.gen.CryptoE2eeModel;
import com.facebook.rsys.crypto.gen.CryptoParticipantIdentity;
import com.facebook.rsys.datachannel.gen.DataChannelConfig;
import com.facebook.rsys.datachannel.gen.DataChannelMessageParams;
import com.facebook.rsys.devicestats.gen.DeviceStatsApi;
import com.facebook.rsys.devxcallagent.gen.DevXAgentCallConfig;
import com.facebook.rsys.dominantspeaker.gen.DominantSpeakerModel;
import com.facebook.rsys.dtmf.gen.DtmfModel;
import com.facebook.rsys.ended.gen.EndedModel;
import com.facebook.rsys.ended.gen.ErrorMessageFallback;
import com.facebook.rsys.ended.gen.UnsupportedCapabilityFallbacks;
import com.facebook.rsys.ended.gen.VideoQuality;
import com.facebook.rsys.ended.gen.VideoStats;
import com.facebook.rsys.ended.gen.VoicemailInfo;
import com.facebook.rsys.grid.gen.GridDisplayEligibleStates;
import com.facebook.rsys.grid.gen.GridModel;
import com.facebook.rsys.grid.gen.GridOrderingParameters;
import com.facebook.rsys.log.gen.CallSummaryInfo;
import com.facebook.rsys.log.gen.LogModel;
import com.facebook.rsys.media.gen.StreamInfo;
import com.facebook.rsys.mediastats.gen.MediaStats;
import com.facebook.rsys.mediastats.gen.ScreenShareStats;
import com.facebook.rsys.mediastats.gen.VideoStreamStats;
import com.facebook.rsys.messagequeue.gen.MessageQueue;
import com.facebook.rsys.messagequeue.gen.MessageQueueItem;
import com.facebook.rsys.mosaicgrid.gen.MosaicGridModel;
import com.facebook.rsys.outgoingcallconfig.gen.OutgoingCallConfig;
import com.facebook.rsys.outgoingcallconfig.gen.StateSyncMessage;
import com.facebook.rsys.polls.gen.PollModel;
import com.facebook.rsys.polls.gen.PollOptionContentModel;
import com.facebook.rsys.polls.gen.PollOptionModel;
import com.facebook.rsys.polls.gen.PollParticipantModel;
import com.facebook.rsys.polls.gen.PollsFeatureModel;
import com.facebook.rsys.polls.gen.PollsRemoveVoteActionParams;
import com.facebook.rsys.polls.gen.PollsVoteActionParams;
import com.facebook.rsys.raisehands.gen.RaiseHandModel;
import com.facebook.rsys.raisehands.gen.RaisedHandsQueuerModel;
import com.facebook.rsys.reactions.gen.EmojiModel;
import com.facebook.rsys.reactions.gen.EmojiReactionsModel;
import com.facebook.rsys.reactions.gen.EmojiReactionsParticipantModel;
import com.facebook.rsys.roomtypecalling.gen.CallingAppContext;
import com.facebook.rsys.screenshare.gen.ScreenShareModel;
import com.facebook.rsys.starrating.gen.StarRatingModel;
import com.facebook.rsys.stream.gen.StreamModel;
import com.facebook.rsys.stream.gen.VideoStreamParams;
import com.facebook.rsys.transport.gen.ChatdSendStats;
import com.facebook.rsys.transport.gen.SendMessageAttemptStats;
import com.facebook.rsys.transport.gen.SendMessageStats;
import com.facebook.rsys.transport.gen.StatusUpdate;
import com.facebook.rsys.turnallocation.gen.TurnAllocationProxy;
import com.facebook.rsys.video.gen.VideoStream;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationModel;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationMultipeerMessage;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationSharedEffectInfo;
import com.facebook.rsys.videorender.gen.VideoRenderItem;
import com.facebook.rsys.videosubscriptions.gen.VideoSubscriptions;
import com.facebook.rsys.videosubscriptions.gen.VideoSubscriptionsModel;
import com.facebook.rsys.view.gen.MessengerCallingModel;
import com.facebook.smartcapture.logging.C0251MC;
import com.mapbox.mapboxsdk.C0424R;

/* renamed from: X.8r1 */
/* loaded from: classes5.dex */
public final class C187028r1 implements InterfaceC881448s {

    /* renamed from: $t */
    public final int f467$t;

    public C187028r1(int i) {
        this.f467$t = i;
    }

    public static C187028r1 A00(int i) {
        return new C187028r1(i);
    }

    @Override // p000X.InterfaceC881448s
    public /* bridge */ /* synthetic */ Object AIL(McfReference mcfReference) {
        switch (this.f467$t) {
            case 0:
                if (!AbstractC198859aW.A00) {
                    Execution.initialize();
                    C20050pB.loadLibrary("jniperflogger");
                    C20050pB.loadLibrary("rsysappinfojni");
                    AbstractC198859aW.A00 = true;
                }
                return AppInfo.createFromMcfType(mcfReference);
            case 1:
                return AppstateApi.CProxy.createFromMcfType(mcfReference);
            case 2:
                AbstractC176738Nb.A00();
                return AppstateModel.createFromMcfType(mcfReference);
            case 3:
                return AudioFrameDetails.createFromMcfType(mcfReference);
            case 4:
                return AudioFrameMetadata.createFromMcfType(mcfReference);
            case 5:
                return AudioEncodedPacket.createFromMcfType(mcfReference);
            case 6:
                C8Sa.A00();
                return AudioInputRoute.createFromMcfType(mcfReference);
            case 7:
                C8Sa.A00();
                return AudioModel.createFromMcfType(mcfReference);
            case 8:
                C8Sa.A00();
                return AudioOutputRoute.createFromMcfType(mcfReference);
            case 9:
                return AudioPipelineContext.createFromMcfType(mcfReference);
            case 10:
                C8Sa.A00();
                return AudioStream.createFromMcfType(mcfReference);
            case 11:
                C8Sa.A00();
                return EnableAudioParameters.createFromMcfType(mcfReference);
            case 12:
                if (!AbstractC198869aX.A00) {
                    Execution.initialize();
                    C20050pB.loadLibrary("jniperflogger");
                    C20050pB.loadLibrary("rsysaudioeventsjni");
                    AbstractC198869aX.A00 = true;
                }
                return AudioEventsModel.createFromMcfType(mcfReference);
            case 13:
                if (!AbstractC198879aY.A00) {
                    Execution.initialize();
                    C20050pB.loadLibrary("jniperflogger");
                    C20050pB.loadLibrary("rsyscalldatamessagejni");
                    AbstractC198879aY.A00 = true;
                }
                return DataMessage.createFromMcfType(mcfReference);
            case 14:
                C8Pm.A00();
                return AddUsersOptions.createFromMcfType(mcfReference);
            case 15:
                C8Pm.A00();
                return CallNotification.createFromMcfType(mcfReference);
            case 16:
                C8Pm.A00();
                return CallParticipant.createFromMcfType(mcfReference);
            case 17:
                C8Pm.A00();
                return ParticipantMediaState.createFromMcfType(mcfReference);
            case 18:
                if (!AbstractC198889aZ.A00) {
                    Execution.initialize();
                    C20050pB.loadLibrary("jniperflogger");
                    C20050pB.loadLibrary("rsyscallcontextjni");
                    AbstractC198889aZ.A00 = true;
                }
                return CallContext.createFromMcfType(mcfReference);
            case 19:
                C8O8.A00();
                return CallInfo.createFromMcfType(mcfReference);
            case 20:
                C8O8.A00();
                return UserProfile.createFromMcfType(mcfReference);
            case 21:
                AnonymousClass915.A00();
                return CallIntent.createFromMcfType(mcfReference);
            case 22:
                AnonymousClass915.A00();
                return CallIntentCreationResult.createFromMcfType(mcfReference);
            case 23:
                AnonymousClass915.A00();
                return IncomingCallInfo.createFromMcfType(mcfReference);
            case 24:
                AbstractC58279T7q.A00();
                return InitCallConfig.createFromMcfType(mcfReference);
            case 25:
                return ApiBag.createFromMcfType(mcfReference);
            case 26:
                C8UP.A00();
                return CallManagerConfig.createFromMcfType(mcfReference);
            case 27:
                return CodecInfo.createFromMcfType(mcfReference);
            case 28:
                return UserContext.createFromMcfType(mcfReference);
            case 29:
                C8PP.A00();
                return CameraModel.createFromMcfType(mcfReference);
            case 30:
                C8R1.A00();
                return ChatDTransportSenderSendInput.createFromMcfType(mcfReference);
            case 31:
                C8R1.A00();
                return ChatdStats.createFromMcfType(mcfReference);
            case 32:
                C8OZ.A00();
                return RsysCallStatus.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return CryptoContextHolder.createFromMcfType(mcfReference);
            case 34:
                C8S0.A00();
                return CryptoE2eeModel.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C8S0.A00();
                return CryptoParticipantIdentity.createFromMcfType(mcfReference);
            case 36:
                return DataChannelConfig.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return DataChannelMessageParams.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return DeviceStatsApi.CProxy.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                AbstractC204639nR.A00();
                return DevXAgentCallConfig.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                if (!AbstractC185828od.A00) {
                    Execution.initialize();
                    C20050pB.loadLibrary("jniperflogger");
                    C20050pB.loadLibrary("rsysdominantspeakerjni");
                    AbstractC185828od.A00 = true;
                }
                return DominantSpeakerModel.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C8P6.A00();
                return DtmfModel.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                AbstractC176948Pw.A00();
                return EndedModel.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                AbstractC176948Pw.A00();
                return ErrorMessageFallback.createFromMcfType(mcfReference);
            case 44:
                AbstractC176948Pw.A00();
                return UnsupportedCapabilityFallbacks.createFromMcfType(mcfReference);
            case 45:
                AbstractC176948Pw.A00();
                return VideoQuality.createFromMcfType(mcfReference);
            case 46:
                AbstractC176948Pw.A00();
                return VideoStats.createFromMcfType(mcfReference);
            case 47:
                AbstractC176948Pw.A00();
                return VoicemailInfo.createFromMcfType(mcfReference);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C8No.A00();
                return GridDisplayEligibleStates.createFromMcfType(mcfReference);
            case 49:
                C8No.A00();
                return GridModel.createFromMcfType(mcfReference);
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                C8No.A00();
                return GridOrderingParameters.createFromMcfType(mcfReference);
            case 51:
                AbstractC184778ma.A00();
                return CallSummaryInfo.createFromMcfType(mcfReference);
            case 52:
                AbstractC184778ma.A00();
                return LogModel.createFromMcfType(mcfReference);
            case 53:
                AbstractC204649nS.A00();
                return StreamInfo.createFromMcfType(mcfReference);
            case 54:
                C8Pb.A00();
                return MediaStats.createFromMcfType(mcfReference);
            case 55:
                C8Pb.A00();
                return ScreenShareStats.createFromMcfType(mcfReference);
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                C8Pb.A00();
                return VideoStreamStats.createFromMcfType(mcfReference);
            case 57:
                AbstractC204659nT.A00();
                return MessageQueue.createFromMcfType(mcfReference);
            case 58:
                AbstractC204659nT.A00();
                return MessageQueueItem.createFromMcfType(mcfReference);
            case 59:
                AbstractC189778wl.A00();
                return MosaicGridModel.createFromMcfType(mcfReference);
            case 60:
                AbstractC204669nU.A00();
                return OutgoingCallConfig.createFromMcfType(mcfReference);
            case 61:
                AbstractC204669nU.A00();
                return StateSyncMessage.createFromMcfType(mcfReference);
            case 62:
                AbstractC204679nV.A00();
                return PollModel.createFromMcfType(mcfReference);
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                AbstractC204679nV.A00();
                return PollOptionContentModel.createFromMcfType(mcfReference);
            case 64:
                AbstractC204679nV.A00();
                return PollOptionModel.createFromMcfType(mcfReference);
            case 65:
                AbstractC204679nV.A00();
                return PollParticipantModel.createFromMcfType(mcfReference);
            case 66:
                AbstractC204679nV.A00();
                return PollsFeatureModel.createFromMcfType(mcfReference);
            case 67:
                AbstractC204679nV.A00();
                return PollsRemoveVoteActionParams.createFromMcfType(mcfReference);
            case 68:
                AbstractC204679nV.A00();
                return PollsVoteActionParams.createFromMcfType(mcfReference);
            case 69:
                C8OB.A00();
                return RaiseHandModel.createFromMcfType(mcfReference);
            case 70:
                C8OB.A00();
                return RaisedHandsQueuerModel.createFromMcfType(mcfReference);
            case 71:
                C8OI.A00();
                return EmojiModel.createFromMcfType(mcfReference);
            case 72:
                C8OI.A00();
                return EmojiReactionsModel.createFromMcfType(mcfReference);
            case 73:
                C8OI.A00();
                return EmojiReactionsParticipantModel.createFromMcfType(mcfReference);
            case 74:
                C8NN.A00();
                return CallingAppContext.createFromMcfType(mcfReference);
            case 75:
                C8PR.A00();
                return ScreenShareModel.createFromMcfType(mcfReference);
            case 76:
                return StarRatingModel.createFromMcfType(mcfReference);
            case 77:
                AbstractC204689nW.A00();
                return StreamModel.createFromMcfType(mcfReference);
            case 78:
                AbstractC204689nW.A00();
                return VideoStreamParams.createFromMcfType(mcfReference);
            case 79:
                return ChatdSendStats.createFromMcfType(mcfReference);
            case 80:
                return SendMessageAttemptStats.createFromMcfType(mcfReference);
            case 81:
                return SendMessageStats.createFromMcfType(mcfReference);
            case 82:
                return StatusUpdate.createFromMcfType(mcfReference);
            case 83:
                return TurnAllocationProxy.CProxy.createFromMcfType(mcfReference);
            case 84:
                AbstractC204699nX.A00();
                return VideoStream.createFromMcfType(mcfReference);
            case 85:
                AbstractC176788Nt.A00();
                return VideoEffectCommunicationModel.createFromMcfType(mcfReference);
            case 86:
                AbstractC176788Nt.A00();
                return VideoEffectCommunicationMultipeerMessage.createFromMcfType(mcfReference);
            case 87:
                AbstractC176788Nt.A00();
                return VideoEffectCommunicationSharedEffectInfo.createFromMcfType(mcfReference);
            case 88:
                C8Pd.A00();
                return VideoRenderItem.createFromMcfType(mcfReference);
            case 89:
                AbstractC176858Pc.A00();
                return VideoSubscriptions.createFromMcfType(mcfReference);
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                AbstractC176858Pc.A00();
                return VideoSubscriptionsModel.createFromMcfType(mcfReference);
            case 91:
                C8O4.A00();
                return MessengerCallingModel.createFromMcfType(mcfReference);
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC881448s
    public Class B0o() {
        switch (this.f467$t) {
            case 0:
                return AppInfo.class;
            case 1:
                return AppstateApi.class;
            case 2:
                return AppstateModel.class;
            case 3:
                return AudioFrameDetails.class;
            case 4:
                return AudioFrameMetadata.class;
            case 5:
                return AudioEncodedPacket.class;
            case 6:
                return AudioInputRoute.class;
            case 7:
                return AudioModel.class;
            case 8:
                return AudioOutputRoute.class;
            case 9:
                return AudioPipelineContext.class;
            case 10:
                return AudioStream.class;
            case 11:
                return EnableAudioParameters.class;
            case 12:
                return AudioEventsModel.class;
            case 13:
                return DataMessage.class;
            case 14:
                return AddUsersOptions.class;
            case 15:
                return CallNotification.class;
            case 16:
                return CallParticipant.class;
            case 17:
                return ParticipantMediaState.class;
            case 18:
                return CallContext.class;
            case 19:
                return CallInfo.class;
            case 20:
                return UserProfile.class;
            case 21:
                return CallIntent.class;
            case 22:
                return CallIntentCreationResult.class;
            case 23:
                return IncomingCallInfo.class;
            case 24:
                return InitCallConfig.class;
            case 25:
                return ApiBag.class;
            case 26:
                return CallManagerConfig.class;
            case 27:
                return CodecInfo.class;
            case 28:
                return UserContext.class;
            case 29:
                return CameraModel.class;
            case 30:
                return ChatDTransportSenderSendInput.class;
            case 31:
                return ChatdStats.class;
            case 32:
                return RsysCallStatus.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return CryptoContextHolder.class;
            case 34:
                return CryptoE2eeModel.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return CryptoParticipantIdentity.class;
            case 36:
                return DataChannelConfig.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return DataChannelMessageParams.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return DeviceStatsApi.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return DevXAgentCallConfig.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return DominantSpeakerModel.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return DtmfModel.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return EndedModel.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return ErrorMessageFallback.class;
            case 44:
                return UnsupportedCapabilityFallbacks.class;
            case 45:
                return VideoQuality.class;
            case 46:
                return VideoStats.class;
            case 47:
                return VoicemailInfo.class;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return GridDisplayEligibleStates.class;
            case 49:
                return GridModel.class;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return GridOrderingParameters.class;
            case 51:
                return CallSummaryInfo.class;
            case 52:
                return LogModel.class;
            case 53:
                return StreamInfo.class;
            case 54:
                return MediaStats.class;
            case 55:
                return ScreenShareStats.class;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return VideoStreamStats.class;
            case 57:
                return MessageQueue.class;
            case 58:
                return MessageQueueItem.class;
            case 59:
                return MosaicGridModel.class;
            case 60:
                return OutgoingCallConfig.class;
            case 61:
                return StateSyncMessage.class;
            case 62:
                return PollModel.class;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return PollOptionContentModel.class;
            case 64:
                return PollOptionModel.class;
            case 65:
                return PollParticipantModel.class;
            case 66:
                return PollsFeatureModel.class;
            case 67:
                return PollsRemoveVoteActionParams.class;
            case 68:
                return PollsVoteActionParams.class;
            case 69:
                return RaiseHandModel.class;
            case 70:
                return RaisedHandsQueuerModel.class;
            case 71:
                return EmojiModel.class;
            case 72:
                return EmojiReactionsModel.class;
            case 73:
                return EmojiReactionsParticipantModel.class;
            case 74:
                return CallingAppContext.class;
            case 75:
                return ScreenShareModel.class;
            case 76:
                return StarRatingModel.class;
            case 77:
                return StreamModel.class;
            case 78:
                return VideoStreamParams.class;
            case 79:
                return ChatdSendStats.class;
            case 80:
                return SendMessageAttemptStats.class;
            case 81:
                return SendMessageStats.class;
            case 82:
                return StatusUpdate.class;
            case 83:
                return TurnAllocationProxy.class;
            case 84:
                return VideoStream.class;
            case 85:
                return VideoEffectCommunicationModel.class;
            case 86:
                return VideoEffectCommunicationMultipeerMessage.class;
            case 87:
                return VideoEffectCommunicationSharedEffectInfo.class;
            case 88:
                return VideoRenderItem.class;
            case 89:
                return VideoSubscriptions.class;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return VideoSubscriptionsModel.class;
            case 91:
                return MessengerCallingModel.class;
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC881448s
    public long BLZ() {
        switch (this.f467$t) {
            case 0:
                if (!AbstractC198859aW.A00) {
                    Execution.initialize();
                    C20050pB.loadLibrary("jniperflogger");
                    C20050pB.loadLibrary("rsysappinfojni");
                    AbstractC198859aW.A00 = true;
                }
                long j = AppInfo.sMcfTypeId;
                if (j != 0) {
                    return j;
                }
                long jNativeGetMcfTypeId = AppInfo.nativeGetMcfTypeId();
                AppInfo.sMcfTypeId = jNativeGetMcfTypeId;
                return jNativeGetMcfTypeId;
            case 1:
                long j2 = AppstateApi.CProxy.sMcfTypeId;
                if (j2 != 0) {
                    return j2;
                }
                long jNativeGetMcfTypeId2 = AppstateApi.CProxy.nativeGetMcfTypeId();
                AppstateApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId2;
                return jNativeGetMcfTypeId2;
            case 2:
                AbstractC176738Nb.A00();
                long j3 = AppstateModel.sMcfTypeId;
                if (j3 != 0) {
                    return j3;
                }
                long jNativeGetMcfTypeId3 = AppstateModel.nativeGetMcfTypeId();
                AppstateModel.sMcfTypeId = jNativeGetMcfTypeId3;
                return jNativeGetMcfTypeId3;
            case 3:
                long j4 = AudioFrameDetails.sMcfTypeId;
                if (j4 != 0) {
                    return j4;
                }
                long jNativeGetMcfTypeId4 = AudioFrameDetails.nativeGetMcfTypeId();
                AudioFrameDetails.sMcfTypeId = jNativeGetMcfTypeId4;
                return jNativeGetMcfTypeId4;
            case 4:
                long j5 = AudioFrameMetadata.sMcfTypeId;
                if (j5 != 0) {
                    return j5;
                }
                long jNativeGetMcfTypeId5 = AudioFrameMetadata.nativeGetMcfTypeId();
                AudioFrameMetadata.sMcfTypeId = jNativeGetMcfTypeId5;
                return jNativeGetMcfTypeId5;
            case 5:
                long j6 = AudioEncodedPacket.sMcfTypeId;
                if (j6 != 0) {
                    return j6;
                }
                long jNativeGetMcfTypeId6 = AudioEncodedPacket.nativeGetMcfTypeId();
                AudioEncodedPacket.sMcfTypeId = jNativeGetMcfTypeId6;
                return jNativeGetMcfTypeId6;
            case 6:
                C8Sa.A00();
                long j7 = AudioInputRoute.sMcfTypeId;
                if (j7 != 0) {
                    return j7;
                }
                long jNativeGetMcfTypeId7 = AudioInputRoute.nativeGetMcfTypeId();
                AudioInputRoute.sMcfTypeId = jNativeGetMcfTypeId7;
                return jNativeGetMcfTypeId7;
            case 7:
                C8Sa.A00();
                long j8 = AudioModel.sMcfTypeId;
                if (j8 != 0) {
                    return j8;
                }
                long jNativeGetMcfTypeId8 = AudioModel.nativeGetMcfTypeId();
                AudioModel.sMcfTypeId = jNativeGetMcfTypeId8;
                return jNativeGetMcfTypeId8;
            case 8:
                C8Sa.A00();
                long j9 = AudioOutputRoute.sMcfTypeId;
                if (j9 != 0) {
                    return j9;
                }
                long jNativeGetMcfTypeId9 = AudioOutputRoute.nativeGetMcfTypeId();
                AudioOutputRoute.sMcfTypeId = jNativeGetMcfTypeId9;
                return jNativeGetMcfTypeId9;
            case 9:
                long j10 = AudioPipelineContext.sMcfTypeId;
                if (j10 != 0) {
                    return j10;
                }
                long jNativeGetMcfTypeId10 = AudioPipelineContext.nativeGetMcfTypeId();
                AudioPipelineContext.sMcfTypeId = jNativeGetMcfTypeId10;
                return jNativeGetMcfTypeId10;
            case 10:
                C8Sa.A00();
                long j11 = AudioStream.sMcfTypeId;
                if (j11 != 0) {
                    return j11;
                }
                long jNativeGetMcfTypeId11 = AudioStream.nativeGetMcfTypeId();
                AudioStream.sMcfTypeId = jNativeGetMcfTypeId11;
                return jNativeGetMcfTypeId11;
            case 11:
                C8Sa.A00();
                long j12 = EnableAudioParameters.sMcfTypeId;
                if (j12 != 0) {
                    return j12;
                }
                long jNativeGetMcfTypeId12 = EnableAudioParameters.nativeGetMcfTypeId();
                EnableAudioParameters.sMcfTypeId = jNativeGetMcfTypeId12;
                return jNativeGetMcfTypeId12;
            case 12:
                if (!AbstractC198869aX.A00) {
                    Execution.initialize();
                    C20050pB.loadLibrary("jniperflogger");
                    C20050pB.loadLibrary("rsysaudioeventsjni");
                    AbstractC198869aX.A00 = true;
                }
                long j13 = AudioEventsModel.sMcfTypeId;
                if (j13 != 0) {
                    return j13;
                }
                long jNativeGetMcfTypeId13 = AudioEventsModel.nativeGetMcfTypeId();
                AudioEventsModel.sMcfTypeId = jNativeGetMcfTypeId13;
                return jNativeGetMcfTypeId13;
            case 13:
                if (!AbstractC198879aY.A00) {
                    Execution.initialize();
                    C20050pB.loadLibrary("jniperflogger");
                    C20050pB.loadLibrary("rsyscalldatamessagejni");
                    AbstractC198879aY.A00 = true;
                }
                long j14 = DataMessage.sMcfTypeId;
                if (j14 != 0) {
                    return j14;
                }
                long jNativeGetMcfTypeId14 = DataMessage.nativeGetMcfTypeId();
                DataMessage.sMcfTypeId = jNativeGetMcfTypeId14;
                return jNativeGetMcfTypeId14;
            case 14:
                C8Pm.A00();
                long j15 = AddUsersOptions.sMcfTypeId;
                if (j15 != 0) {
                    return j15;
                }
                long jNativeGetMcfTypeId15 = AddUsersOptions.nativeGetMcfTypeId();
                AddUsersOptions.sMcfTypeId = jNativeGetMcfTypeId15;
                return jNativeGetMcfTypeId15;
            case 15:
                C8Pm.A00();
                long j16 = CallNotification.sMcfTypeId;
                if (j16 != 0) {
                    return j16;
                }
                long jNativeGetMcfTypeId16 = CallNotification.nativeGetMcfTypeId();
                CallNotification.sMcfTypeId = jNativeGetMcfTypeId16;
                return jNativeGetMcfTypeId16;
            case 16:
                C8Pm.A00();
                long j17 = CallParticipant.sMcfTypeId;
                if (j17 != 0) {
                    return j17;
                }
                long jNativeGetMcfTypeId17 = CallParticipant.nativeGetMcfTypeId();
                CallParticipant.sMcfTypeId = jNativeGetMcfTypeId17;
                return jNativeGetMcfTypeId17;
            case 17:
                C8Pm.A00();
                long j18 = ParticipantMediaState.sMcfTypeId;
                if (j18 != 0) {
                    return j18;
                }
                long jNativeGetMcfTypeId18 = ParticipantMediaState.nativeGetMcfTypeId();
                ParticipantMediaState.sMcfTypeId = jNativeGetMcfTypeId18;
                return jNativeGetMcfTypeId18;
            case 18:
                if (!AbstractC198889aZ.A00) {
                    Execution.initialize();
                    C20050pB.loadLibrary("jniperflogger");
                    C20050pB.loadLibrary("rsyscallcontextjni");
                    AbstractC198889aZ.A00 = true;
                }
                long j19 = CallContext.sMcfTypeId;
                if (j19 != 0) {
                    return j19;
                }
                long jNativeGetMcfTypeId19 = CallContext.nativeGetMcfTypeId();
                CallContext.sMcfTypeId = jNativeGetMcfTypeId19;
                return jNativeGetMcfTypeId19;
            case 19:
                C8O8.A00();
                long j20 = CallInfo.sMcfTypeId;
                if (j20 != 0) {
                    return j20;
                }
                long jNativeGetMcfTypeId20 = CallInfo.nativeGetMcfTypeId();
                CallInfo.sMcfTypeId = jNativeGetMcfTypeId20;
                return jNativeGetMcfTypeId20;
            case 20:
                C8O8.A00();
                long j21 = UserProfile.sMcfTypeId;
                if (j21 != 0) {
                    return j21;
                }
                long jNativeGetMcfTypeId21 = UserProfile.nativeGetMcfTypeId();
                UserProfile.sMcfTypeId = jNativeGetMcfTypeId21;
                return jNativeGetMcfTypeId21;
            case 21:
                AnonymousClass915.A00();
                long j22 = CallIntent.sMcfTypeId;
                if (j22 != 0) {
                    return j22;
                }
                long jNativeGetMcfTypeId22 = CallIntent.nativeGetMcfTypeId();
                CallIntent.sMcfTypeId = jNativeGetMcfTypeId22;
                return jNativeGetMcfTypeId22;
            case 22:
                AnonymousClass915.A00();
                long j23 = CallIntentCreationResult.sMcfTypeId;
                if (j23 != 0) {
                    return j23;
                }
                long jNativeGetMcfTypeId23 = CallIntentCreationResult.nativeGetMcfTypeId();
                CallIntentCreationResult.sMcfTypeId = jNativeGetMcfTypeId23;
                return jNativeGetMcfTypeId23;
            case 23:
                AnonymousClass915.A00();
                long j24 = IncomingCallInfo.sMcfTypeId;
                if (j24 != 0) {
                    return j24;
                }
                long jNativeGetMcfTypeId24 = IncomingCallInfo.nativeGetMcfTypeId();
                IncomingCallInfo.sMcfTypeId = jNativeGetMcfTypeId24;
                return jNativeGetMcfTypeId24;
            case 24:
                AbstractC58279T7q.A00();
                long j25 = InitCallConfig.sMcfTypeId;
                if (j25 != 0) {
                    return j25;
                }
                long jNativeGetMcfTypeId25 = InitCallConfig.nativeGetMcfTypeId();
                InitCallConfig.sMcfTypeId = jNativeGetMcfTypeId25;
                return jNativeGetMcfTypeId25;
            case 25:
                long j26 = ApiBag.sMcfTypeId;
                if (j26 != 0) {
                    return j26;
                }
                long jNativeGetMcfTypeId26 = ApiBag.nativeGetMcfTypeId();
                ApiBag.sMcfTypeId = jNativeGetMcfTypeId26;
                return jNativeGetMcfTypeId26;
            case 26:
                C8UP.A00();
                long j27 = CallManagerConfig.sMcfTypeId;
                if (j27 != 0) {
                    return j27;
                }
                long jNativeGetMcfTypeId27 = CallManagerConfig.nativeGetMcfTypeId();
                CallManagerConfig.sMcfTypeId = jNativeGetMcfTypeId27;
                return jNativeGetMcfTypeId27;
            case 27:
                long j28 = CodecInfo.sMcfTypeId;
                if (j28 != 0) {
                    return j28;
                }
                long jNativeGetMcfTypeId28 = CodecInfo.nativeGetMcfTypeId();
                CodecInfo.sMcfTypeId = jNativeGetMcfTypeId28;
                return jNativeGetMcfTypeId28;
            case 28:
                long j29 = UserContext.sMcfTypeId;
                if (j29 != 0) {
                    return j29;
                }
                long jNativeGetMcfTypeId29 = UserContext.nativeGetMcfTypeId();
                UserContext.sMcfTypeId = jNativeGetMcfTypeId29;
                return jNativeGetMcfTypeId29;
            case 29:
                C8PP.A00();
                long j30 = CameraModel.sMcfTypeId;
                if (j30 != 0) {
                    return j30;
                }
                long jNativeGetMcfTypeId30 = CameraModel.nativeGetMcfTypeId();
                CameraModel.sMcfTypeId = jNativeGetMcfTypeId30;
                return jNativeGetMcfTypeId30;
            case 30:
                C8R1.A00();
                long j31 = ChatDTransportSenderSendInput.sMcfTypeId;
                if (j31 != 0) {
                    return j31;
                }
                long jNativeGetMcfTypeId31 = ChatDTransportSenderSendInput.nativeGetMcfTypeId();
                ChatDTransportSenderSendInput.sMcfTypeId = jNativeGetMcfTypeId31;
                return jNativeGetMcfTypeId31;
            case 31:
                C8R1.A00();
                long j32 = ChatdStats.sMcfTypeId;
                if (j32 != 0) {
                    return j32;
                }
                long jNativeGetMcfTypeId32 = ChatdStats.nativeGetMcfTypeId();
                ChatdStats.sMcfTypeId = jNativeGetMcfTypeId32;
                return jNativeGetMcfTypeId32;
            case 32:
                C8OZ.A00();
                long j33 = RsysCallStatus.sMcfTypeId;
                if (j33 != 0) {
                    return j33;
                }
                long jNativeGetMcfTypeId33 = RsysCallStatus.nativeGetMcfTypeId();
                RsysCallStatus.sMcfTypeId = jNativeGetMcfTypeId33;
                return jNativeGetMcfTypeId33;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                long j34 = CryptoContextHolder.sMcfTypeId;
                if (j34 != 0) {
                    return j34;
                }
                long jNativeGetMcfTypeId34 = CryptoContextHolder.nativeGetMcfTypeId();
                CryptoContextHolder.sMcfTypeId = jNativeGetMcfTypeId34;
                return jNativeGetMcfTypeId34;
            case 34:
                C8S0.A00();
                long j35 = CryptoE2eeModel.sMcfTypeId;
                if (j35 != 0) {
                    return j35;
                }
                long jNativeGetMcfTypeId35 = CryptoE2eeModel.nativeGetMcfTypeId();
                CryptoE2eeModel.sMcfTypeId = jNativeGetMcfTypeId35;
                return jNativeGetMcfTypeId35;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C8S0.A00();
                long j36 = CryptoParticipantIdentity.sMcfTypeId;
                if (j36 != 0) {
                    return j36;
                }
                long jNativeGetMcfTypeId36 = CryptoParticipantIdentity.nativeGetMcfTypeId();
                CryptoParticipantIdentity.sMcfTypeId = jNativeGetMcfTypeId36;
                return jNativeGetMcfTypeId36;
            case 36:
                long j37 = DataChannelConfig.sMcfTypeId;
                if (j37 != 0) {
                    return j37;
                }
                long jNativeGetMcfTypeId37 = DataChannelConfig.nativeGetMcfTypeId();
                DataChannelConfig.sMcfTypeId = jNativeGetMcfTypeId37;
                return jNativeGetMcfTypeId37;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                long j38 = DataChannelMessageParams.sMcfTypeId;
                if (j38 != 0) {
                    return j38;
                }
                long jNativeGetMcfTypeId38 = DataChannelMessageParams.nativeGetMcfTypeId();
                DataChannelMessageParams.sMcfTypeId = jNativeGetMcfTypeId38;
                return jNativeGetMcfTypeId38;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                long j39 = DeviceStatsApi.CProxy.sMcfTypeId;
                if (j39 != 0) {
                    return j39;
                }
                long jNativeGetMcfTypeId39 = DeviceStatsApi.CProxy.nativeGetMcfTypeId();
                DeviceStatsApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId39;
                return jNativeGetMcfTypeId39;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                AbstractC204639nR.A00();
                long j40 = DevXAgentCallConfig.sMcfTypeId;
                if (j40 != 0) {
                    return j40;
                }
                long jNativeGetMcfTypeId40 = DevXAgentCallConfig.nativeGetMcfTypeId();
                DevXAgentCallConfig.sMcfTypeId = jNativeGetMcfTypeId40;
                return jNativeGetMcfTypeId40;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                if (!AbstractC185828od.A00) {
                    Execution.initialize();
                    C20050pB.loadLibrary("jniperflogger");
                    C20050pB.loadLibrary("rsysdominantspeakerjni");
                    AbstractC185828od.A00 = true;
                }
                long j41 = DominantSpeakerModel.sMcfTypeId;
                if (j41 != 0) {
                    return j41;
                }
                long jNativeGetMcfTypeId41 = DominantSpeakerModel.nativeGetMcfTypeId();
                DominantSpeakerModel.sMcfTypeId = jNativeGetMcfTypeId41;
                return jNativeGetMcfTypeId41;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C8P6.A00();
                long j42 = DtmfModel.sMcfTypeId;
                if (j42 != 0) {
                    return j42;
                }
                long jNativeGetMcfTypeId42 = DtmfModel.nativeGetMcfTypeId();
                DtmfModel.sMcfTypeId = jNativeGetMcfTypeId42;
                return jNativeGetMcfTypeId42;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                AbstractC176948Pw.A00();
                long j43 = EndedModel.sMcfTypeId;
                if (j43 != 0) {
                    return j43;
                }
                long jNativeGetMcfTypeId43 = EndedModel.nativeGetMcfTypeId();
                EndedModel.sMcfTypeId = jNativeGetMcfTypeId43;
                return jNativeGetMcfTypeId43;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                AbstractC176948Pw.A00();
                long j44 = ErrorMessageFallback.sMcfTypeId;
                if (j44 != 0) {
                    return j44;
                }
                long jNativeGetMcfTypeId44 = ErrorMessageFallback.nativeGetMcfTypeId();
                ErrorMessageFallback.sMcfTypeId = jNativeGetMcfTypeId44;
                return jNativeGetMcfTypeId44;
            case 44:
                AbstractC176948Pw.A00();
                long j45 = UnsupportedCapabilityFallbacks.sMcfTypeId;
                if (j45 != 0) {
                    return j45;
                }
                long jNativeGetMcfTypeId45 = UnsupportedCapabilityFallbacks.nativeGetMcfTypeId();
                UnsupportedCapabilityFallbacks.sMcfTypeId = jNativeGetMcfTypeId45;
                return jNativeGetMcfTypeId45;
            case 45:
                AbstractC176948Pw.A00();
                long j46 = VideoQuality.sMcfTypeId;
                if (j46 != 0) {
                    return j46;
                }
                long jNativeGetMcfTypeId46 = VideoQuality.nativeGetMcfTypeId();
                VideoQuality.sMcfTypeId = jNativeGetMcfTypeId46;
                return jNativeGetMcfTypeId46;
            case 46:
                AbstractC176948Pw.A00();
                long j47 = VideoStats.sMcfTypeId;
                if (j47 != 0) {
                    return j47;
                }
                long jNativeGetMcfTypeId47 = VideoStats.nativeGetMcfTypeId();
                VideoStats.sMcfTypeId = jNativeGetMcfTypeId47;
                return jNativeGetMcfTypeId47;
            case 47:
                AbstractC176948Pw.A00();
                long j48 = VoicemailInfo.sMcfTypeId;
                if (j48 != 0) {
                    return j48;
                }
                long jNativeGetMcfTypeId48 = VoicemailInfo.nativeGetMcfTypeId();
                VoicemailInfo.sMcfTypeId = jNativeGetMcfTypeId48;
                return jNativeGetMcfTypeId48;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C8No.A00();
                long j49 = GridDisplayEligibleStates.sMcfTypeId;
                if (j49 != 0) {
                    return j49;
                }
                long jNativeGetMcfTypeId49 = GridDisplayEligibleStates.nativeGetMcfTypeId();
                GridDisplayEligibleStates.sMcfTypeId = jNativeGetMcfTypeId49;
                return jNativeGetMcfTypeId49;
            case 49:
                C8No.A00();
                long j50 = GridModel.sMcfTypeId;
                if (j50 != 0) {
                    return j50;
                }
                long jNativeGetMcfTypeId50 = GridModel.nativeGetMcfTypeId();
                GridModel.sMcfTypeId = jNativeGetMcfTypeId50;
                return jNativeGetMcfTypeId50;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                C8No.A00();
                long j51 = GridOrderingParameters.sMcfTypeId;
                if (j51 != 0) {
                    return j51;
                }
                long jNativeGetMcfTypeId51 = GridOrderingParameters.nativeGetMcfTypeId();
                GridOrderingParameters.sMcfTypeId = jNativeGetMcfTypeId51;
                return jNativeGetMcfTypeId51;
            case 51:
                AbstractC184778ma.A00();
                long j52 = CallSummaryInfo.sMcfTypeId;
                if (j52 != 0) {
                    return j52;
                }
                long jNativeGetMcfTypeId52 = CallSummaryInfo.nativeGetMcfTypeId();
                CallSummaryInfo.sMcfTypeId = jNativeGetMcfTypeId52;
                return jNativeGetMcfTypeId52;
            case 52:
                AbstractC184778ma.A00();
                long j53 = LogModel.sMcfTypeId;
                if (j53 != 0) {
                    return j53;
                }
                long jNativeGetMcfTypeId53 = LogModel.nativeGetMcfTypeId();
                LogModel.sMcfTypeId = jNativeGetMcfTypeId53;
                return jNativeGetMcfTypeId53;
            case 53:
                AbstractC204649nS.A00();
                long j54 = StreamInfo.sMcfTypeId;
                if (j54 != 0) {
                    return j54;
                }
                long jNativeGetMcfTypeId54 = StreamInfo.nativeGetMcfTypeId();
                StreamInfo.sMcfTypeId = jNativeGetMcfTypeId54;
                return jNativeGetMcfTypeId54;
            case 54:
                C8Pb.A00();
                long j55 = MediaStats.sMcfTypeId;
                if (j55 != 0) {
                    return j55;
                }
                long jNativeGetMcfTypeId55 = MediaStats.nativeGetMcfTypeId();
                MediaStats.sMcfTypeId = jNativeGetMcfTypeId55;
                return jNativeGetMcfTypeId55;
            case 55:
                C8Pb.A00();
                long j56 = ScreenShareStats.sMcfTypeId;
                if (j56 != 0) {
                    return j56;
                }
                long jNativeGetMcfTypeId56 = ScreenShareStats.nativeGetMcfTypeId();
                ScreenShareStats.sMcfTypeId = jNativeGetMcfTypeId56;
                return jNativeGetMcfTypeId56;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                C8Pb.A00();
                long j57 = VideoStreamStats.sMcfTypeId;
                if (j57 != 0) {
                    return j57;
                }
                long jNativeGetMcfTypeId57 = VideoStreamStats.nativeGetMcfTypeId();
                VideoStreamStats.sMcfTypeId = jNativeGetMcfTypeId57;
                return jNativeGetMcfTypeId57;
            case 57:
                AbstractC204659nT.A00();
                long j58 = MessageQueue.sMcfTypeId;
                if (j58 != 0) {
                    return j58;
                }
                long jNativeGetMcfTypeId58 = MessageQueue.nativeGetMcfTypeId();
                MessageQueue.sMcfTypeId = jNativeGetMcfTypeId58;
                return jNativeGetMcfTypeId58;
            case 58:
                AbstractC204659nT.A00();
                long j59 = MessageQueueItem.sMcfTypeId;
                if (j59 != 0) {
                    return j59;
                }
                long jNativeGetMcfTypeId59 = MessageQueueItem.nativeGetMcfTypeId();
                MessageQueueItem.sMcfTypeId = jNativeGetMcfTypeId59;
                return jNativeGetMcfTypeId59;
            case 59:
                AbstractC189778wl.A00();
                long j60 = MosaicGridModel.sMcfTypeId;
                if (j60 != 0) {
                    return j60;
                }
                long jNativeGetMcfTypeId60 = MosaicGridModel.nativeGetMcfTypeId();
                MosaicGridModel.sMcfTypeId = jNativeGetMcfTypeId60;
                return jNativeGetMcfTypeId60;
            case 60:
                AbstractC204669nU.A00();
                long j61 = OutgoingCallConfig.sMcfTypeId;
                if (j61 != 0) {
                    return j61;
                }
                long jNativeGetMcfTypeId61 = OutgoingCallConfig.nativeGetMcfTypeId();
                OutgoingCallConfig.sMcfTypeId = jNativeGetMcfTypeId61;
                return jNativeGetMcfTypeId61;
            case 61:
                AbstractC204669nU.A00();
                long j62 = StateSyncMessage.sMcfTypeId;
                if (j62 != 0) {
                    return j62;
                }
                long jNativeGetMcfTypeId62 = StateSyncMessage.nativeGetMcfTypeId();
                StateSyncMessage.sMcfTypeId = jNativeGetMcfTypeId62;
                return jNativeGetMcfTypeId62;
            case 62:
                AbstractC204679nV.A00();
                long j63 = PollModel.sMcfTypeId;
                if (j63 != 0) {
                    return j63;
                }
                long jNativeGetMcfTypeId63 = PollModel.nativeGetMcfTypeId();
                PollModel.sMcfTypeId = jNativeGetMcfTypeId63;
                return jNativeGetMcfTypeId63;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                AbstractC204679nV.A00();
                long j64 = PollOptionContentModel.sMcfTypeId;
                if (j64 != 0) {
                    return j64;
                }
                long jNativeGetMcfTypeId64 = PollOptionContentModel.nativeGetMcfTypeId();
                PollOptionContentModel.sMcfTypeId = jNativeGetMcfTypeId64;
                return jNativeGetMcfTypeId64;
            case 64:
                AbstractC204679nV.A00();
                long j65 = PollOptionModel.sMcfTypeId;
                if (j65 != 0) {
                    return j65;
                }
                long jNativeGetMcfTypeId65 = PollOptionModel.nativeGetMcfTypeId();
                PollOptionModel.sMcfTypeId = jNativeGetMcfTypeId65;
                return jNativeGetMcfTypeId65;
            case 65:
                AbstractC204679nV.A00();
                long j66 = PollParticipantModel.sMcfTypeId;
                if (j66 != 0) {
                    return j66;
                }
                long jNativeGetMcfTypeId66 = PollParticipantModel.nativeGetMcfTypeId();
                PollParticipantModel.sMcfTypeId = jNativeGetMcfTypeId66;
                return jNativeGetMcfTypeId66;
            case 66:
                AbstractC204679nV.A00();
                long j67 = PollsFeatureModel.sMcfTypeId;
                if (j67 != 0) {
                    return j67;
                }
                long jNativeGetMcfTypeId67 = PollsFeatureModel.nativeGetMcfTypeId();
                PollsFeatureModel.sMcfTypeId = jNativeGetMcfTypeId67;
                return jNativeGetMcfTypeId67;
            case 67:
                AbstractC204679nV.A00();
                long j68 = PollsRemoveVoteActionParams.sMcfTypeId;
                if (j68 != 0) {
                    return j68;
                }
                long jNativeGetMcfTypeId68 = PollsRemoveVoteActionParams.nativeGetMcfTypeId();
                PollsRemoveVoteActionParams.sMcfTypeId = jNativeGetMcfTypeId68;
                return jNativeGetMcfTypeId68;
            case 68:
                AbstractC204679nV.A00();
                long j69 = PollsVoteActionParams.sMcfTypeId;
                if (j69 != 0) {
                    return j69;
                }
                long jNativeGetMcfTypeId69 = PollsVoteActionParams.nativeGetMcfTypeId();
                PollsVoteActionParams.sMcfTypeId = jNativeGetMcfTypeId69;
                return jNativeGetMcfTypeId69;
            case 69:
                C8OB.A00();
                long j70 = RaiseHandModel.sMcfTypeId;
                if (j70 != 0) {
                    return j70;
                }
                long jNativeGetMcfTypeId70 = RaiseHandModel.nativeGetMcfTypeId();
                RaiseHandModel.sMcfTypeId = jNativeGetMcfTypeId70;
                return jNativeGetMcfTypeId70;
            case 70:
                C8OB.A00();
                long j71 = RaisedHandsQueuerModel.sMcfTypeId;
                if (j71 != 0) {
                    return j71;
                }
                long jNativeGetMcfTypeId71 = RaisedHandsQueuerModel.nativeGetMcfTypeId();
                RaisedHandsQueuerModel.sMcfTypeId = jNativeGetMcfTypeId71;
                return jNativeGetMcfTypeId71;
            case 71:
                C8OI.A00();
                long j72 = EmojiModel.sMcfTypeId;
                if (j72 != 0) {
                    return j72;
                }
                long jNativeGetMcfTypeId72 = EmojiModel.nativeGetMcfTypeId();
                EmojiModel.sMcfTypeId = jNativeGetMcfTypeId72;
                return jNativeGetMcfTypeId72;
            case 72:
                C8OI.A00();
                long j73 = EmojiReactionsModel.sMcfTypeId;
                if (j73 != 0) {
                    return j73;
                }
                long jNativeGetMcfTypeId73 = EmojiReactionsModel.nativeGetMcfTypeId();
                EmojiReactionsModel.sMcfTypeId = jNativeGetMcfTypeId73;
                return jNativeGetMcfTypeId73;
            case 73:
                C8OI.A00();
                long j74 = EmojiReactionsParticipantModel.sMcfTypeId;
                if (j74 != 0) {
                    return j74;
                }
                long jNativeGetMcfTypeId74 = EmojiReactionsParticipantModel.nativeGetMcfTypeId();
                EmojiReactionsParticipantModel.sMcfTypeId = jNativeGetMcfTypeId74;
                return jNativeGetMcfTypeId74;
            case 74:
                C8NN.A00();
                long j75 = CallingAppContext.sMcfTypeId;
                if (j75 != 0) {
                    return j75;
                }
                long jNativeGetMcfTypeId75 = CallingAppContext.nativeGetMcfTypeId();
                CallingAppContext.sMcfTypeId = jNativeGetMcfTypeId75;
                return jNativeGetMcfTypeId75;
            case 75:
                C8PR.A00();
                long j76 = ScreenShareModel.sMcfTypeId;
                if (j76 != 0) {
                    return j76;
                }
                long jNativeGetMcfTypeId76 = ScreenShareModel.nativeGetMcfTypeId();
                ScreenShareModel.sMcfTypeId = jNativeGetMcfTypeId76;
                return jNativeGetMcfTypeId76;
            case 76:
                long j77 = StarRatingModel.sMcfTypeId;
                if (j77 != 0) {
                    return j77;
                }
                long jNativeGetMcfTypeId77 = StarRatingModel.nativeGetMcfTypeId();
                StarRatingModel.sMcfTypeId = jNativeGetMcfTypeId77;
                return jNativeGetMcfTypeId77;
            case 77:
                AbstractC204689nW.A00();
                long j78 = StreamModel.sMcfTypeId;
                if (j78 != 0) {
                    return j78;
                }
                long jNativeGetMcfTypeId78 = StreamModel.nativeGetMcfTypeId();
                StreamModel.sMcfTypeId = jNativeGetMcfTypeId78;
                return jNativeGetMcfTypeId78;
            case 78:
                AbstractC204689nW.A00();
                long j79 = VideoStreamParams.sMcfTypeId;
                if (j79 != 0) {
                    return j79;
                }
                long jNativeGetMcfTypeId79 = VideoStreamParams.nativeGetMcfTypeId();
                VideoStreamParams.sMcfTypeId = jNativeGetMcfTypeId79;
                return jNativeGetMcfTypeId79;
            case 79:
                long j80 = ChatdSendStats.sMcfTypeId;
                if (j80 != 0) {
                    return j80;
                }
                long jNativeGetMcfTypeId80 = ChatdSendStats.nativeGetMcfTypeId();
                ChatdSendStats.sMcfTypeId = jNativeGetMcfTypeId80;
                return jNativeGetMcfTypeId80;
            case 80:
                long j81 = SendMessageAttemptStats.sMcfTypeId;
                if (j81 != 0) {
                    return j81;
                }
                long jNativeGetMcfTypeId81 = SendMessageAttemptStats.nativeGetMcfTypeId();
                SendMessageAttemptStats.sMcfTypeId = jNativeGetMcfTypeId81;
                return jNativeGetMcfTypeId81;
            case 81:
                long j82 = SendMessageStats.sMcfTypeId;
                if (j82 != 0) {
                    return j82;
                }
                long jNativeGetMcfTypeId82 = SendMessageStats.nativeGetMcfTypeId();
                SendMessageStats.sMcfTypeId = jNativeGetMcfTypeId82;
                return jNativeGetMcfTypeId82;
            case 82:
                long j83 = StatusUpdate.sMcfTypeId;
                if (j83 != 0) {
                    return j83;
                }
                long jNativeGetMcfTypeId83 = StatusUpdate.nativeGetMcfTypeId();
                StatusUpdate.sMcfTypeId = jNativeGetMcfTypeId83;
                return jNativeGetMcfTypeId83;
            case 83:
                long j84 = TurnAllocationProxy.CProxy.sMcfTypeId;
                if (j84 != 0) {
                    return j84;
                }
                long jNativeGetMcfTypeId84 = TurnAllocationProxy.CProxy.nativeGetMcfTypeId();
                TurnAllocationProxy.CProxy.sMcfTypeId = jNativeGetMcfTypeId84;
                return jNativeGetMcfTypeId84;
            case 84:
                AbstractC204699nX.A00();
                long j85 = VideoStream.sMcfTypeId;
                if (j85 != 0) {
                    return j85;
                }
                long jNativeGetMcfTypeId85 = VideoStream.nativeGetMcfTypeId();
                VideoStream.sMcfTypeId = jNativeGetMcfTypeId85;
                return jNativeGetMcfTypeId85;
            case 85:
                AbstractC176788Nt.A00();
                long j86 = VideoEffectCommunicationModel.sMcfTypeId;
                if (j86 != 0) {
                    return j86;
                }
                long jNativeGetMcfTypeId86 = VideoEffectCommunicationModel.nativeGetMcfTypeId();
                VideoEffectCommunicationModel.sMcfTypeId = jNativeGetMcfTypeId86;
                return jNativeGetMcfTypeId86;
            case 86:
                AbstractC176788Nt.A00();
                long j87 = VideoEffectCommunicationMultipeerMessage.sMcfTypeId;
                if (j87 != 0) {
                    return j87;
                }
                long jNativeGetMcfTypeId87 = VideoEffectCommunicationMultipeerMessage.nativeGetMcfTypeId();
                VideoEffectCommunicationMultipeerMessage.sMcfTypeId = jNativeGetMcfTypeId87;
                return jNativeGetMcfTypeId87;
            case 87:
                AbstractC176788Nt.A00();
                long j88 = VideoEffectCommunicationSharedEffectInfo.sMcfTypeId;
                if (j88 != 0) {
                    return j88;
                }
                long jNativeGetMcfTypeId88 = VideoEffectCommunicationSharedEffectInfo.nativeGetMcfTypeId();
                VideoEffectCommunicationSharedEffectInfo.sMcfTypeId = jNativeGetMcfTypeId88;
                return jNativeGetMcfTypeId88;
            case 88:
                C8Pd.A00();
                long j89 = VideoRenderItem.sMcfTypeId;
                if (j89 != 0) {
                    return j89;
                }
                long jNativeGetMcfTypeId89 = VideoRenderItem.nativeGetMcfTypeId();
                VideoRenderItem.sMcfTypeId = jNativeGetMcfTypeId89;
                return jNativeGetMcfTypeId89;
            case 89:
                AbstractC176858Pc.A00();
                long j90 = VideoSubscriptions.sMcfTypeId;
                if (j90 != 0) {
                    return j90;
                }
                long jNativeGetMcfTypeId90 = VideoSubscriptions.nativeGetMcfTypeId();
                VideoSubscriptions.sMcfTypeId = jNativeGetMcfTypeId90;
                return jNativeGetMcfTypeId90;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                AbstractC176858Pc.A00();
                long j91 = VideoSubscriptionsModel.sMcfTypeId;
                if (j91 != 0) {
                    return j91;
                }
                long jNativeGetMcfTypeId91 = VideoSubscriptionsModel.nativeGetMcfTypeId();
                VideoSubscriptionsModel.sMcfTypeId = jNativeGetMcfTypeId91;
                return jNativeGetMcfTypeId91;
            case 91:
                C8O4.A00();
                long j92 = MessengerCallingModel.sMcfTypeId;
                if (j92 != 0) {
                    return j92;
                }
                long jNativeGetMcfTypeId92 = MessengerCallingModel.nativeGetMcfTypeId();
                MessengerCallingModel.sMcfTypeId = jNativeGetMcfTypeId92;
                return jNativeGetMcfTypeId92;
            default:
                return 0L;
        }
    }
}
