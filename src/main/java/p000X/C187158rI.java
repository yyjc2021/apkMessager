package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.rsys.audio.frame.gen.AudioFrame;
import com.facebook.rsys.audio.gen.AudioApi;
import com.facebook.rsys.audio.gen.AudioDeviceApi;
import com.facebook.rsys.audio.gen.AudioDeviceModule;
import com.facebook.rsys.audio.gen.AudioProxy;
import com.facebook.rsys.audio.gen.AudioSource;
import com.facebook.rsys.audio.gen.AudioSourceSink;
import com.facebook.rsys.audio.gen.AudioStreamSource;
import com.facebook.rsys.audio.gen.PlaybackVolumeParametersDeprecated;
import com.facebook.rsys.audiomodule.gen.AudioModule;
import com.facebook.rsys.base.gen.FeatureHolder;
import com.facebook.rsys.callinfo.gen.CallInfoObserver;
import com.facebook.rsys.callinfo.gen.CallInfoReadCallback;
import com.facebook.rsys.callinfo.gen.UserProfilesReadCallback;
import com.facebook.rsys.callintent.gen.CallIntentFactory;
import com.facebook.rsys.callintent.gen.CallMetadata;
import com.facebook.rsys.callintent.gen.SignalingUserContext;
import com.facebook.rsys.callmanager.callclient.gen.CallManagerCallClient;
import com.facebook.rsys.callmanager.gen.Call;
import com.facebook.rsys.callmanager.gen.CallApi;
import com.facebook.rsys.camera.gen.CameraApi;
import com.facebook.rsys.camera.gen.CameraProxy;
import com.facebook.rsys.chatdtransportsender.gen.ChatDPublishDataContainer;
import com.facebook.rsys.chatdtransportsender.gen.ChatDTransportSenderApi;
import com.facebook.rsys.clienttransportmonitor.gen.ClientTransportMonitorProxy;
import com.facebook.rsys.clienttransportmonitor.gen.RetinaStats;
import com.facebook.rsys.crypto.gen.CryptoApi;
import com.facebook.rsys.crypto.gen.ParticipantIdentityInfo;
import com.facebook.rsys.datachannel.gen.DataApi;
import com.facebook.rsys.datachannel.gen.DataTransport;
import com.facebook.rsys.devxcallagent.gen.DevXAgentCallApi;
import com.facebook.rsys.dtmf.gen.DtmfApi;
import com.facebook.rsys.environmentvariables.gen.EnvironmentVariablesProxy;
import com.facebook.rsys.execution.gen.Task;
import com.facebook.rsys.execution.gen.TaskExecutor;
import com.facebook.rsys.filelogging.gen.LargeLogUploadProxy;
import com.facebook.rsys.filelogging.gen.LogFile;
import com.facebook.rsys.filelogging.gen.LogFileData;
import com.facebook.rsys.filelogging.gen.LogFileStats;
import com.facebook.rsys.grid.gen.GridApi;
import com.facebook.rsys.groupexpansion.gen.GroupExpansionCompletedCallback;
import com.facebook.rsys.groupexpansion.gen.GroupExpansionProxy;
import com.facebook.rsys.hdvideo.gen.HdVideoApi;
import com.facebook.rsys.hdvideo.gen.HdVideoProxy;
import com.facebook.rsys.legacyvideorenderer.gen.LegacyRenderTarget;
import com.facebook.rsys.legacyvideorenderer.gen.LegacyVideoRenderer;
import com.facebook.rsys.log.gen.RslogApi;
import com.facebook.rsys.mediaprocessing.gen.MediaProcessingApi;
import com.facebook.rsys.mediastats.gen.AudioLevelsCallback;
import com.facebook.rsys.mediastats.gen.MediaStatsApi;
import com.facebook.rsys.mediastats.gen.MediaStatsListener;
import com.facebook.rsys.mosaicgrid.gen.MosaicGridApi;
import com.facebook.rsys.networkinfo.gen.NetworkInfoCallback;
import com.facebook.rsys.polls.gen.PollsApi;
import com.facebook.rsys.raisehands.gen.RaiseHandsApi;
import com.facebook.rsys.reactions.gen.ReactionsApi;
import com.facebook.rsys.screenshare.gen.PeerScreenShareStates;
import com.facebook.rsys.screenshare.gen.ScreenShareApi;
import com.facebook.rsys.starrating.gen.StarRatingApi;
import com.facebook.rsys.stream.gen.StreamApi;
import com.facebook.rsys.stream.gen.VideoCapturePropertiesListener;
import com.facebook.rsys.stream.gen.VideoStreamController;
import com.facebook.rsys.syncedclock.gen.SyncedClockCallbacks;
import com.facebook.rsys.transport.gen.SignalingTransportCallback;
import com.facebook.rsys.transport.gen.SignalingTransportCallbackExt;
import com.facebook.rsys.transport.gen.SignalingTransportProxy;
import com.facebook.rsys.transport.gen.SignalingTransportSink;
import com.facebook.rsys.tslog.gen.TslogApi;
import com.facebook.rsys.tslog.gen.TslogCounterApi;
import com.facebook.rsys.tslog.gen.TslogEngineApi;
import com.facebook.rsys.tslog.gen.TslogStreamApi;
import com.facebook.rsys.turnallocation.gen.TurnAllocationCallback;
import com.facebook.rsys.video.gen.MediaProcessor;
import com.facebook.rsys.videoeffectcommunication.gen.GetGroupEffectConfirmationCompletion;
import com.facebook.rsys.videoeffectcommunication.gen.GroupEffectConfirmationPromptCompletion;
import com.facebook.rsys.videoeffectcommunication.gen.UnapprovedEffectAlertCompletion;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationApi;
import com.facebook.rsys.videoinput.api.gen.VideoInputApi;
import com.facebook.rsys.videorender.gen.VideoRenderApi;
import com.facebook.rsys.videorender.gen.VideoRenderFrameCallback;
import com.facebook.rsys.videorender.gen.VideoRenderProxy;
import com.facebook.rsys.videorender.gen.VideoRenderSurface;
import com.facebook.rsys.videosubscriptions.gen.VideoSubscriptionsApi;
import com.facebook.rsys.wearabledevicestate.gen.WearableDeviceStateApi;
import com.facebook.smartcapture.logging.C0251MC;
import com.mapbox.mapboxsdk.C0424R;

/* renamed from: X.8rI */
/* loaded from: classes5.dex */
public final class C187158rI implements InterfaceC881448s {

    /* renamed from: $t */
    public final int f474$t;

    public C187158rI(int i) {
        this.f474$t = i;
    }

    public static C187158rI A00(int i) {
        return new C187158rI(i);
    }

    @Override // p000X.InterfaceC881448s
    public /* bridge */ /* synthetic */ Object AIL(McfReference mcfReference) {
        switch (this.f474$t) {
            case 0:
                return AudioFrame.CProxy.createFromMcfType(mcfReference);
            case 1:
                return AudioApi.CProxy.createFromMcfType(mcfReference);
            case 2:
                return AudioDeviceApi.CProxy.createFromMcfType(mcfReference);
            case 3:
                return AudioDeviceModule.CProxy.createFromMcfType(mcfReference);
            case 4:
                return AudioProxy.CProxy.createFromMcfType(mcfReference);
            case 5:
                return AudioSource.CProxy.createFromMcfType(mcfReference);
            case 6:
                return AudioSourceSink.CProxy.createFromMcfType(mcfReference);
            case 7:
                return AudioStreamSource.CProxy.createFromMcfType(mcfReference);
            case 8:
                C8Sa.A00();
                return PlaybackVolumeParametersDeprecated.createFromMcfType(mcfReference);
            case 9:
                return AudioModule.CProxy.createFromMcfType(mcfReference);
            case 10:
                return FeatureHolder.CProxy.createFromMcfType(mcfReference);
            case 11:
                return CallInfoObserver.CProxy.createFromMcfType(mcfReference);
            case 12:
                return CallInfoReadCallback.CProxy.createFromMcfType(mcfReference);
            case 13:
                return UserProfilesReadCallback.CProxy.createFromMcfType(mcfReference);
            case 14:
                return CallIntentFactory.CProxy.createFromMcfType(mcfReference);
            case 15:
                AnonymousClass915.A00();
                return CallMetadata.createFromMcfType(mcfReference);
            case 16:
                return SignalingUserContext.createFromMcfType(mcfReference);
            case 17:
                return CallManagerCallClient.CProxy.createFromMcfType(mcfReference);
            case 18:
                return Call.CProxy.createFromMcfType(mcfReference);
            case 19:
                return CallApi.CProxy.createFromMcfType(mcfReference);
            case 20:
                return CameraApi.CProxy.createFromMcfType(mcfReference);
            case 21:
                return CameraProxy.CProxy.createFromMcfType(mcfReference);
            case 22:
                C8R1.A00();
                return ChatDPublishDataContainer.createFromMcfType(mcfReference);
            case 23:
                return ChatDTransportSenderApi.CProxy.createFromMcfType(mcfReference);
            case 24:
                return ClientTransportMonitorProxy.CProxy.createFromMcfType(mcfReference);
            case 25:
                C8OZ.A00();
                return RetinaStats.createFromMcfType(mcfReference);
            case 26:
                return CryptoApi.CProxy.createFromMcfType(mcfReference);
            case 27:
                C8S0.A00();
                return ParticipantIdentityInfo.createFromMcfType(mcfReference);
            case 28:
                return DataApi.CProxy.createFromMcfType(mcfReference);
            case 29:
                return DataTransport.CProxy.createFromMcfType(mcfReference);
            case 30:
                return DevXAgentCallApi.CProxy.createFromMcfType(mcfReference);
            case 31:
                return DtmfApi.CProxy.createFromMcfType(mcfReference);
            case 32:
                return EnvironmentVariablesProxy.CProxy.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return Task.CProxy.createFromMcfType(mcfReference);
            case 34:
                return TaskExecutor.CProxy.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return LargeLogUploadProxy.CProxy.createFromMcfType(mcfReference);
            case 36:
                return LogFile.CProxy.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                AnonymousClass995.A00();
                return LogFileData.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                AnonymousClass995.A00();
                return LogFileStats.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return GridApi.CProxy.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return GroupExpansionCompletedCallback.CProxy.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return GroupExpansionProxy.CProxy.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return HdVideoApi.CProxy.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return HdVideoProxy.CProxy.createFromMcfType(mcfReference);
            case 44:
                return LegacyRenderTarget.CProxy.createFromMcfType(mcfReference);
            case 45:
                return LegacyVideoRenderer.CProxy.createFromMcfType(mcfReference);
            case 46:
                return RslogApi.CProxy.createFromMcfType(mcfReference);
            case 47:
                return MediaProcessingApi.CProxy.createFromMcfType(mcfReference);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return AudioLevelsCallback.CProxy.createFromMcfType(mcfReference);
            case 49:
                return MediaStatsApi.CProxy.createFromMcfType(mcfReference);
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return MediaStatsListener.CProxy.createFromMcfType(mcfReference);
            case 51:
                return MosaicGridApi.CProxy.createFromMcfType(mcfReference);
            case 52:
                return NetworkInfoCallback.CProxy.createFromMcfType(mcfReference);
            case 53:
                return PollsApi.CProxy.createFromMcfType(mcfReference);
            case 54:
                return RaiseHandsApi.CProxy.createFromMcfType(mcfReference);
            case 55:
                return ReactionsApi.CProxy.createFromMcfType(mcfReference);
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                C8PR.A00();
                return PeerScreenShareStates.createFromMcfType(mcfReference);
            case 57:
                return ScreenShareApi.CProxy.createFromMcfType(mcfReference);
            case 58:
                return StarRatingApi.CProxy.createFromMcfType(mcfReference);
            case 59:
                return StreamApi.CProxy.createFromMcfType(mcfReference);
            case 60:
                return VideoCapturePropertiesListener.CProxy.createFromMcfType(mcfReference);
            case 61:
                return VideoStreamController.CProxy.createFromMcfType(mcfReference);
            case 62:
                return SyncedClockCallbacks.CProxy.createFromMcfType(mcfReference);
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return SignalingTransportCallback.CProxy.createFromMcfType(mcfReference);
            case 64:
                return SignalingTransportCallbackExt.CProxy.createFromMcfType(mcfReference);
            case 65:
                return SignalingTransportProxy.CProxy.createFromMcfType(mcfReference);
            case 66:
                return SignalingTransportSink.CProxy.createFromMcfType(mcfReference);
            case 67:
                return TslogApi.CProxy.createFromMcfType(mcfReference);
            case 68:
                return TslogCounterApi.CProxy.createFromMcfType(mcfReference);
            case 69:
                return TslogEngineApi.CProxy.createFromMcfType(mcfReference);
            case 70:
                return TslogStreamApi.CProxy.createFromMcfType(mcfReference);
            case 71:
                return TurnAllocationCallback.CProxy.createFromMcfType(mcfReference);
            case 72:
                return MediaProcessor.CProxy.createFromMcfType(mcfReference);
            case 73:
                return GetGroupEffectConfirmationCompletion.CProxy.createFromMcfType(mcfReference);
            case 74:
                return GroupEffectConfirmationPromptCompletion.CProxy.createFromMcfType(mcfReference);
            case 75:
                return UnapprovedEffectAlertCompletion.CProxy.createFromMcfType(mcfReference);
            case 76:
                return VideoEffectCommunicationApi.CProxy.createFromMcfType(mcfReference);
            case 77:
                return VideoInputApi.CProxy.createFromMcfType(mcfReference);
            case 78:
                return VideoRenderApi.CProxy.createFromMcfType(mcfReference);
            case 79:
                return VideoRenderFrameCallback.CProxy.createFromMcfType(mcfReference);
            case 80:
                return VideoRenderProxy.CProxy.createFromMcfType(mcfReference);
            case 81:
                return VideoRenderSurface.CProxy.createFromMcfType(mcfReference);
            case 82:
                return VideoSubscriptionsApi.CProxy.createFromMcfType(mcfReference);
            case 83:
                return WearableDeviceStateApi.CProxy.createFromMcfType(mcfReference);
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC881448s
    public Class B0o() {
        switch (this.f474$t) {
            case 0:
                return AudioFrame.class;
            case 1:
                return AudioApi.class;
            case 2:
                return AudioDeviceApi.class;
            case 3:
                return AudioDeviceModule.class;
            case 4:
                return AudioProxy.class;
            case 5:
                return AudioSource.class;
            case 6:
                return AudioSourceSink.class;
            case 7:
                return AudioStreamSource.class;
            case 8:
                return PlaybackVolumeParametersDeprecated.class;
            case 9:
                return AudioModule.class;
            case 10:
                return FeatureHolder.class;
            case 11:
                return CallInfoObserver.class;
            case 12:
                return CallInfoReadCallback.class;
            case 13:
                return UserProfilesReadCallback.class;
            case 14:
                return CallIntentFactory.class;
            case 15:
                return CallMetadata.class;
            case 16:
                return SignalingUserContext.class;
            case 17:
                return CallManagerCallClient.class;
            case 18:
                return Call.class;
            case 19:
                return CallApi.class;
            case 20:
                return CameraApi.class;
            case 21:
                return CameraProxy.class;
            case 22:
                return ChatDPublishDataContainer.class;
            case 23:
                return ChatDTransportSenderApi.class;
            case 24:
                return ClientTransportMonitorProxy.class;
            case 25:
                return RetinaStats.class;
            case 26:
                return CryptoApi.class;
            case 27:
                return ParticipantIdentityInfo.class;
            case 28:
                return DataApi.class;
            case 29:
                return DataTransport.class;
            case 30:
                return DevXAgentCallApi.class;
            case 31:
                return DtmfApi.class;
            case 32:
                return EnvironmentVariablesProxy.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return Task.class;
            case 34:
                return TaskExecutor.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return LargeLogUploadProxy.class;
            case 36:
                return LogFile.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return LogFileData.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return LogFileStats.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return GridApi.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return GroupExpansionCompletedCallback.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return GroupExpansionProxy.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return HdVideoApi.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return HdVideoProxy.class;
            case 44:
                return LegacyRenderTarget.class;
            case 45:
                return LegacyVideoRenderer.class;
            case 46:
                return RslogApi.class;
            case 47:
                return MediaProcessingApi.class;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return AudioLevelsCallback.class;
            case 49:
                return MediaStatsApi.class;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return MediaStatsListener.class;
            case 51:
                return MosaicGridApi.class;
            case 52:
                return NetworkInfoCallback.class;
            case 53:
                return PollsApi.class;
            case 54:
                return RaiseHandsApi.class;
            case 55:
                return ReactionsApi.class;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return PeerScreenShareStates.class;
            case 57:
                return ScreenShareApi.class;
            case 58:
                return StarRatingApi.class;
            case 59:
                return StreamApi.class;
            case 60:
                return VideoCapturePropertiesListener.class;
            case 61:
                return VideoStreamController.class;
            case 62:
                return SyncedClockCallbacks.class;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return SignalingTransportCallback.class;
            case 64:
                return SignalingTransportCallbackExt.class;
            case 65:
                return SignalingTransportProxy.class;
            case 66:
                return SignalingTransportSink.class;
            case 67:
                return TslogApi.class;
            case 68:
                return TslogCounterApi.class;
            case 69:
                return TslogEngineApi.class;
            case 70:
                return TslogStreamApi.class;
            case 71:
                return TurnAllocationCallback.class;
            case 72:
                return MediaProcessor.class;
            case 73:
                return GetGroupEffectConfirmationCompletion.class;
            case 74:
                return GroupEffectConfirmationPromptCompletion.class;
            case 75:
                return UnapprovedEffectAlertCompletion.class;
            case 76:
                return VideoEffectCommunicationApi.class;
            case 77:
                return VideoInputApi.class;
            case 78:
                return VideoRenderApi.class;
            case 79:
                return VideoRenderFrameCallback.class;
            case 80:
                return VideoRenderProxy.class;
            case 81:
                return VideoRenderSurface.class;
            case 82:
                return VideoSubscriptionsApi.class;
            case 83:
                return WearableDeviceStateApi.class;
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC881448s
    public long BLZ() {
        switch (this.f474$t) {
            case 0:
                long j = AudioFrame.CProxy.sMcfTypeId;
                if (j != 0) {
                    return j;
                }
                long jNativeGetMcfTypeId = AudioFrame.CProxy.nativeGetMcfTypeId();
                AudioFrame.CProxy.sMcfTypeId = jNativeGetMcfTypeId;
                return jNativeGetMcfTypeId;
            case 1:
                long j2 = AudioApi.CProxy.sMcfTypeId;
                if (j2 != 0) {
                    return j2;
                }
                long jNativeGetMcfTypeId2 = AudioApi.CProxy.nativeGetMcfTypeId();
                AudioApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId2;
                return jNativeGetMcfTypeId2;
            case 2:
                long j3 = AudioDeviceApi.CProxy.sMcfTypeId;
                if (j3 != 0) {
                    return j3;
                }
                long jNativeGetMcfTypeId3 = AudioDeviceApi.CProxy.nativeGetMcfTypeId();
                AudioDeviceApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId3;
                return jNativeGetMcfTypeId3;
            case 3:
                long j4 = AudioDeviceModule.CProxy.sMcfTypeId;
                if (j4 != 0) {
                    return j4;
                }
                long jNativeGetMcfTypeId4 = AudioDeviceModule.CProxy.nativeGetMcfTypeId();
                AudioDeviceModule.CProxy.sMcfTypeId = jNativeGetMcfTypeId4;
                return jNativeGetMcfTypeId4;
            case 4:
                long j5 = AudioProxy.CProxy.sMcfTypeId;
                if (j5 != 0) {
                    return j5;
                }
                long jNativeGetMcfTypeId5 = AudioProxy.CProxy.nativeGetMcfTypeId();
                AudioProxy.CProxy.sMcfTypeId = jNativeGetMcfTypeId5;
                return jNativeGetMcfTypeId5;
            case 5:
                long j6 = AudioSource.CProxy.sMcfTypeId;
                if (j6 != 0) {
                    return j6;
                }
                long jNativeGetMcfTypeId6 = AudioSource.CProxy.nativeGetMcfTypeId();
                AudioSource.CProxy.sMcfTypeId = jNativeGetMcfTypeId6;
                return jNativeGetMcfTypeId6;
            case 6:
                long j7 = AudioSourceSink.CProxy.sMcfTypeId;
                if (j7 != 0) {
                    return j7;
                }
                long jNativeGetMcfTypeId7 = AudioSourceSink.CProxy.nativeGetMcfTypeId();
                AudioSourceSink.CProxy.sMcfTypeId = jNativeGetMcfTypeId7;
                return jNativeGetMcfTypeId7;
            case 7:
                long j8 = AudioStreamSource.CProxy.sMcfTypeId;
                if (j8 != 0) {
                    return j8;
                }
                long jNativeGetMcfTypeId8 = AudioStreamSource.CProxy.nativeGetMcfTypeId();
                AudioStreamSource.CProxy.sMcfTypeId = jNativeGetMcfTypeId8;
                return jNativeGetMcfTypeId8;
            case 8:
                C8Sa.A00();
                long j9 = PlaybackVolumeParametersDeprecated.sMcfTypeId;
                if (j9 != 0) {
                    return j9;
                }
                long jNativeGetMcfTypeId9 = PlaybackVolumeParametersDeprecated.nativeGetMcfTypeId();
                PlaybackVolumeParametersDeprecated.sMcfTypeId = jNativeGetMcfTypeId9;
                return jNativeGetMcfTypeId9;
            case 9:
                long j10 = AudioModule.CProxy.sMcfTypeId;
                if (j10 != 0) {
                    return j10;
                }
                long jNativeGetMcfTypeId10 = AudioModule.CProxy.nativeGetMcfTypeId();
                AudioModule.CProxy.sMcfTypeId = jNativeGetMcfTypeId10;
                return jNativeGetMcfTypeId10;
            case 10:
                long j11 = FeatureHolder.CProxy.sMcfTypeId;
                if (j11 != 0) {
                    return j11;
                }
                long jNativeGetMcfTypeId11 = FeatureHolder.CProxy.nativeGetMcfTypeId();
                FeatureHolder.CProxy.sMcfTypeId = jNativeGetMcfTypeId11;
                return jNativeGetMcfTypeId11;
            case 11:
                long j12 = CallInfoObserver.CProxy.sMcfTypeId;
                if (j12 != 0) {
                    return j12;
                }
                long jNativeGetMcfTypeId12 = CallInfoObserver.CProxy.nativeGetMcfTypeId();
                CallInfoObserver.CProxy.sMcfTypeId = jNativeGetMcfTypeId12;
                return jNativeGetMcfTypeId12;
            case 12:
                long j13 = CallInfoReadCallback.CProxy.sMcfTypeId;
                if (j13 != 0) {
                    return j13;
                }
                long jNativeGetMcfTypeId13 = CallInfoReadCallback.CProxy.nativeGetMcfTypeId();
                CallInfoReadCallback.CProxy.sMcfTypeId = jNativeGetMcfTypeId13;
                return jNativeGetMcfTypeId13;
            case 13:
                long j14 = UserProfilesReadCallback.CProxy.sMcfTypeId;
                if (j14 != 0) {
                    return j14;
                }
                long jNativeGetMcfTypeId14 = UserProfilesReadCallback.CProxy.nativeGetMcfTypeId();
                UserProfilesReadCallback.CProxy.sMcfTypeId = jNativeGetMcfTypeId14;
                return jNativeGetMcfTypeId14;
            case 14:
                long j15 = CallIntentFactory.CProxy.sMcfTypeId;
                if (j15 != 0) {
                    return j15;
                }
                long jNativeGetMcfTypeId15 = CallIntentFactory.CProxy.nativeGetMcfTypeId();
                CallIntentFactory.CProxy.sMcfTypeId = jNativeGetMcfTypeId15;
                return jNativeGetMcfTypeId15;
            case 15:
                AnonymousClass915.A00();
                long j16 = CallMetadata.sMcfTypeId;
                if (j16 != 0) {
                    return j16;
                }
                long jNativeGetMcfTypeId16 = CallMetadata.nativeGetMcfTypeId();
                CallMetadata.sMcfTypeId = jNativeGetMcfTypeId16;
                return jNativeGetMcfTypeId16;
            case 16:
                long j17 = SignalingUserContext.sMcfTypeId;
                if (j17 != 0) {
                    return j17;
                }
                long jNativeGetMcfTypeId17 = SignalingUserContext.nativeGetMcfTypeId();
                SignalingUserContext.sMcfTypeId = jNativeGetMcfTypeId17;
                return jNativeGetMcfTypeId17;
            case 17:
                long j18 = CallManagerCallClient.CProxy.sMcfTypeId;
                if (j18 != 0) {
                    return j18;
                }
                long jNativeGetMcfTypeId18 = CallManagerCallClient.CProxy.nativeGetMcfTypeId();
                CallManagerCallClient.CProxy.sMcfTypeId = jNativeGetMcfTypeId18;
                return jNativeGetMcfTypeId18;
            case 18:
                long j19 = Call.CProxy.sMcfTypeId;
                if (j19 != 0) {
                    return j19;
                }
                long jNativeGetMcfTypeId19 = Call.CProxy.nativeGetMcfTypeId();
                Call.CProxy.sMcfTypeId = jNativeGetMcfTypeId19;
                return jNativeGetMcfTypeId19;
            case 19:
                long j20 = CallApi.CProxy.sMcfTypeId;
                if (j20 != 0) {
                    return j20;
                }
                long jNativeGetMcfTypeId20 = CallApi.CProxy.nativeGetMcfTypeId();
                CallApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId20;
                return jNativeGetMcfTypeId20;
            case 20:
                long j21 = CameraApi.CProxy.sMcfTypeId;
                if (j21 != 0) {
                    return j21;
                }
                long jNativeGetMcfTypeId21 = CameraApi.CProxy.nativeGetMcfTypeId();
                CameraApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId21;
                return jNativeGetMcfTypeId21;
            case 21:
                long j22 = CameraProxy.CProxy.sMcfTypeId;
                if (j22 != 0) {
                    return j22;
                }
                long jNativeGetMcfTypeId22 = CameraProxy.CProxy.nativeGetMcfTypeId();
                CameraProxy.CProxy.sMcfTypeId = jNativeGetMcfTypeId22;
                return jNativeGetMcfTypeId22;
            case 22:
                C8R1.A00();
                long j23 = ChatDPublishDataContainer.sMcfTypeId;
                if (j23 != 0) {
                    return j23;
                }
                long jNativeGetMcfTypeId23 = ChatDPublishDataContainer.nativeGetMcfTypeId();
                ChatDPublishDataContainer.sMcfTypeId = jNativeGetMcfTypeId23;
                return jNativeGetMcfTypeId23;
            case 23:
                long j24 = ChatDTransportSenderApi.CProxy.sMcfTypeId;
                if (j24 != 0) {
                    return j24;
                }
                long jNativeGetMcfTypeId24 = ChatDTransportSenderApi.CProxy.nativeGetMcfTypeId();
                ChatDTransportSenderApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId24;
                return jNativeGetMcfTypeId24;
            case 24:
                long j25 = ClientTransportMonitorProxy.CProxy.sMcfTypeId;
                if (j25 != 0) {
                    return j25;
                }
                long jNativeGetMcfTypeId25 = ClientTransportMonitorProxy.CProxy.nativeGetMcfTypeId();
                ClientTransportMonitorProxy.CProxy.sMcfTypeId = jNativeGetMcfTypeId25;
                return jNativeGetMcfTypeId25;
            case 25:
                C8OZ.A00();
                long j26 = RetinaStats.sMcfTypeId;
                if (j26 != 0) {
                    return j26;
                }
                long jNativeGetMcfTypeId26 = RetinaStats.nativeGetMcfTypeId();
                RetinaStats.sMcfTypeId = jNativeGetMcfTypeId26;
                return jNativeGetMcfTypeId26;
            case 26:
                long j27 = CryptoApi.CProxy.sMcfTypeId;
                if (j27 != 0) {
                    return j27;
                }
                long jNativeGetMcfTypeId27 = CryptoApi.CProxy.nativeGetMcfTypeId();
                CryptoApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId27;
                return jNativeGetMcfTypeId27;
            case 27:
                C8S0.A00();
                long j28 = ParticipantIdentityInfo.sMcfTypeId;
                if (j28 != 0) {
                    return j28;
                }
                long jNativeGetMcfTypeId28 = ParticipantIdentityInfo.nativeGetMcfTypeId();
                ParticipantIdentityInfo.sMcfTypeId = jNativeGetMcfTypeId28;
                return jNativeGetMcfTypeId28;
            case 28:
                long j29 = DataApi.CProxy.sMcfTypeId;
                if (j29 != 0) {
                    return j29;
                }
                long jNativeGetMcfTypeId29 = DataApi.CProxy.nativeGetMcfTypeId();
                DataApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId29;
                return jNativeGetMcfTypeId29;
            case 29:
                long j30 = DataTransport.CProxy.sMcfTypeId;
                if (j30 != 0) {
                    return j30;
                }
                long jNativeGetMcfTypeId30 = DataTransport.CProxy.nativeGetMcfTypeId();
                DataTransport.CProxy.sMcfTypeId = jNativeGetMcfTypeId30;
                return jNativeGetMcfTypeId30;
            case 30:
                long j31 = DevXAgentCallApi.CProxy.sMcfTypeId;
                if (j31 != 0) {
                    return j31;
                }
                long jNativeGetMcfTypeId31 = DevXAgentCallApi.CProxy.nativeGetMcfTypeId();
                DevXAgentCallApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId31;
                return jNativeGetMcfTypeId31;
            case 31:
                long j32 = DtmfApi.CProxy.sMcfTypeId;
                if (j32 != 0) {
                    return j32;
                }
                long jNativeGetMcfTypeId32 = DtmfApi.CProxy.nativeGetMcfTypeId();
                DtmfApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId32;
                return jNativeGetMcfTypeId32;
            case 32:
                long j33 = EnvironmentVariablesProxy.CProxy.sMcfTypeId;
                if (j33 != 0) {
                    return j33;
                }
                long jNativeGetMcfTypeId33 = EnvironmentVariablesProxy.CProxy.nativeGetMcfTypeId();
                EnvironmentVariablesProxy.CProxy.sMcfTypeId = jNativeGetMcfTypeId33;
                return jNativeGetMcfTypeId33;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                long j34 = Task.CProxy.sMcfTypeId;
                if (j34 != 0) {
                    return j34;
                }
                long jNativeGetMcfTypeId34 = Task.CProxy.nativeGetMcfTypeId();
                Task.CProxy.sMcfTypeId = jNativeGetMcfTypeId34;
                return jNativeGetMcfTypeId34;
            case 34:
                long j35 = TaskExecutor.CProxy.sMcfTypeId;
                if (j35 != 0) {
                    return j35;
                }
                long jNativeGetMcfTypeId35 = TaskExecutor.CProxy.nativeGetMcfTypeId();
                TaskExecutor.CProxy.sMcfTypeId = jNativeGetMcfTypeId35;
                return jNativeGetMcfTypeId35;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                long j36 = LargeLogUploadProxy.CProxy.sMcfTypeId;
                if (j36 != 0) {
                    return j36;
                }
                long jNativeGetMcfTypeId36 = LargeLogUploadProxy.CProxy.nativeGetMcfTypeId();
                LargeLogUploadProxy.CProxy.sMcfTypeId = jNativeGetMcfTypeId36;
                return jNativeGetMcfTypeId36;
            case 36:
                long j37 = LogFile.CProxy.sMcfTypeId;
                if (j37 != 0) {
                    return j37;
                }
                long jNativeGetMcfTypeId37 = LogFile.CProxy.nativeGetMcfTypeId();
                LogFile.CProxy.sMcfTypeId = jNativeGetMcfTypeId37;
                return jNativeGetMcfTypeId37;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                AnonymousClass995.A00();
                long j38 = LogFileData.sMcfTypeId;
                if (j38 != 0) {
                    return j38;
                }
                long jNativeGetMcfTypeId38 = LogFileData.nativeGetMcfTypeId();
                LogFileData.sMcfTypeId = jNativeGetMcfTypeId38;
                return jNativeGetMcfTypeId38;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                AnonymousClass995.A00();
                long j39 = LogFileStats.sMcfTypeId;
                if (j39 != 0) {
                    return j39;
                }
                long jNativeGetMcfTypeId39 = LogFileStats.nativeGetMcfTypeId();
                LogFileStats.sMcfTypeId = jNativeGetMcfTypeId39;
                return jNativeGetMcfTypeId39;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                long j40 = GridApi.CProxy.sMcfTypeId;
                if (j40 != 0) {
                    return j40;
                }
                long jNativeGetMcfTypeId40 = GridApi.CProxy.nativeGetMcfTypeId();
                GridApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId40;
                return jNativeGetMcfTypeId40;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                long j41 = GroupExpansionCompletedCallback.CProxy.sMcfTypeId;
                if (j41 != 0) {
                    return j41;
                }
                long jNativeGetMcfTypeId41 = GroupExpansionCompletedCallback.CProxy.nativeGetMcfTypeId();
                GroupExpansionCompletedCallback.CProxy.sMcfTypeId = jNativeGetMcfTypeId41;
                return jNativeGetMcfTypeId41;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                long j42 = GroupExpansionProxy.CProxy.sMcfTypeId;
                if (j42 != 0) {
                    return j42;
                }
                long jNativeGetMcfTypeId42 = GroupExpansionProxy.CProxy.nativeGetMcfTypeId();
                GroupExpansionProxy.CProxy.sMcfTypeId = jNativeGetMcfTypeId42;
                return jNativeGetMcfTypeId42;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                long j43 = HdVideoApi.CProxy.sMcfTypeId;
                if (j43 != 0) {
                    return j43;
                }
                long jNativeGetMcfTypeId43 = HdVideoApi.CProxy.nativeGetMcfTypeId();
                HdVideoApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId43;
                return jNativeGetMcfTypeId43;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                long j44 = HdVideoProxy.CProxy.sMcfTypeId;
                if (j44 != 0) {
                    return j44;
                }
                long jNativeGetMcfTypeId44 = HdVideoProxy.CProxy.nativeGetMcfTypeId();
                HdVideoProxy.CProxy.sMcfTypeId = jNativeGetMcfTypeId44;
                return jNativeGetMcfTypeId44;
            case 44:
                long j45 = LegacyRenderTarget.CProxy.sMcfTypeId;
                if (j45 != 0) {
                    return j45;
                }
                long jNativeGetMcfTypeId45 = LegacyRenderTarget.CProxy.nativeGetMcfTypeId();
                LegacyRenderTarget.CProxy.sMcfTypeId = jNativeGetMcfTypeId45;
                return jNativeGetMcfTypeId45;
            case 45:
                long j46 = LegacyVideoRenderer.CProxy.sMcfTypeId;
                if (j46 != 0) {
                    return j46;
                }
                long jNativeGetMcfTypeId46 = LegacyVideoRenderer.CProxy.nativeGetMcfTypeId();
                LegacyVideoRenderer.CProxy.sMcfTypeId = jNativeGetMcfTypeId46;
                return jNativeGetMcfTypeId46;
            case 46:
                long j47 = RslogApi.CProxy.sMcfTypeId;
                if (j47 != 0) {
                    return j47;
                }
                long jNativeGetMcfTypeId47 = RslogApi.CProxy.nativeGetMcfTypeId();
                RslogApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId47;
                return jNativeGetMcfTypeId47;
            case 47:
                long j48 = MediaProcessingApi.CProxy.sMcfTypeId;
                if (j48 != 0) {
                    return j48;
                }
                long jNativeGetMcfTypeId48 = MediaProcessingApi.CProxy.nativeGetMcfTypeId();
                MediaProcessingApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId48;
                return jNativeGetMcfTypeId48;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                long j49 = AudioLevelsCallback.CProxy.sMcfTypeId;
                if (j49 != 0) {
                    return j49;
                }
                long jNativeGetMcfTypeId49 = AudioLevelsCallback.CProxy.nativeGetMcfTypeId();
                AudioLevelsCallback.CProxy.sMcfTypeId = jNativeGetMcfTypeId49;
                return jNativeGetMcfTypeId49;
            case 49:
                long j50 = MediaStatsApi.CProxy.sMcfTypeId;
                if (j50 != 0) {
                    return j50;
                }
                long jNativeGetMcfTypeId50 = MediaStatsApi.CProxy.nativeGetMcfTypeId();
                MediaStatsApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId50;
                return jNativeGetMcfTypeId50;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                long j51 = MediaStatsListener.CProxy.sMcfTypeId;
                if (j51 != 0) {
                    return j51;
                }
                long jNativeGetMcfTypeId51 = MediaStatsListener.CProxy.nativeGetMcfTypeId();
                MediaStatsListener.CProxy.sMcfTypeId = jNativeGetMcfTypeId51;
                return jNativeGetMcfTypeId51;
            case 51:
                long j52 = MosaicGridApi.CProxy.sMcfTypeId;
                if (j52 != 0) {
                    return j52;
                }
                long jNativeGetMcfTypeId52 = MosaicGridApi.CProxy.nativeGetMcfTypeId();
                MosaicGridApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId52;
                return jNativeGetMcfTypeId52;
            case 52:
                long j53 = NetworkInfoCallback.CProxy.sMcfTypeId;
                if (j53 != 0) {
                    return j53;
                }
                long jNativeGetMcfTypeId53 = NetworkInfoCallback.CProxy.nativeGetMcfTypeId();
                NetworkInfoCallback.CProxy.sMcfTypeId = jNativeGetMcfTypeId53;
                return jNativeGetMcfTypeId53;
            case 53:
                long j54 = PollsApi.CProxy.sMcfTypeId;
                if (j54 != 0) {
                    return j54;
                }
                long jNativeGetMcfTypeId54 = PollsApi.CProxy.nativeGetMcfTypeId();
                PollsApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId54;
                return jNativeGetMcfTypeId54;
            case 54:
                long j55 = RaiseHandsApi.CProxy.sMcfTypeId;
                if (j55 != 0) {
                    return j55;
                }
                long jNativeGetMcfTypeId55 = RaiseHandsApi.CProxy.nativeGetMcfTypeId();
                RaiseHandsApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId55;
                return jNativeGetMcfTypeId55;
            case 55:
                long j56 = ReactionsApi.CProxy.sMcfTypeId;
                if (j56 != 0) {
                    return j56;
                }
                long jNativeGetMcfTypeId56 = ReactionsApi.CProxy.nativeGetMcfTypeId();
                ReactionsApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId56;
                return jNativeGetMcfTypeId56;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                C8PR.A00();
                long j57 = PeerScreenShareStates.sMcfTypeId;
                if (j57 != 0) {
                    return j57;
                }
                long jNativeGetMcfTypeId57 = PeerScreenShareStates.nativeGetMcfTypeId();
                PeerScreenShareStates.sMcfTypeId = jNativeGetMcfTypeId57;
                return jNativeGetMcfTypeId57;
            case 57:
                long j58 = ScreenShareApi.CProxy.sMcfTypeId;
                if (j58 != 0) {
                    return j58;
                }
                long jNativeGetMcfTypeId58 = ScreenShareApi.CProxy.nativeGetMcfTypeId();
                ScreenShareApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId58;
                return jNativeGetMcfTypeId58;
            case 58:
                long j59 = StarRatingApi.CProxy.sMcfTypeId;
                if (j59 != 0) {
                    return j59;
                }
                long jNativeGetMcfTypeId59 = StarRatingApi.CProxy.nativeGetMcfTypeId();
                StarRatingApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId59;
                return jNativeGetMcfTypeId59;
            case 59:
                long j60 = StreamApi.CProxy.sMcfTypeId;
                if (j60 != 0) {
                    return j60;
                }
                long jNativeGetMcfTypeId60 = StreamApi.CProxy.nativeGetMcfTypeId();
                StreamApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId60;
                return jNativeGetMcfTypeId60;
            case 60:
                long j61 = VideoCapturePropertiesListener.CProxy.sMcfTypeId;
                if (j61 != 0) {
                    return j61;
                }
                long jNativeGetMcfTypeId61 = VideoCapturePropertiesListener.CProxy.nativeGetMcfTypeId();
                VideoCapturePropertiesListener.CProxy.sMcfTypeId = jNativeGetMcfTypeId61;
                return jNativeGetMcfTypeId61;
            case 61:
                long j62 = VideoStreamController.CProxy.sMcfTypeId;
                if (j62 != 0) {
                    return j62;
                }
                long jNativeGetMcfTypeId62 = VideoStreamController.CProxy.nativeGetMcfTypeId();
                VideoStreamController.CProxy.sMcfTypeId = jNativeGetMcfTypeId62;
                return jNativeGetMcfTypeId62;
            case 62:
                long j63 = SyncedClockCallbacks.CProxy.sMcfTypeId;
                if (j63 != 0) {
                    return j63;
                }
                long jNativeGetMcfTypeId63 = SyncedClockCallbacks.CProxy.nativeGetMcfTypeId();
                SyncedClockCallbacks.CProxy.sMcfTypeId = jNativeGetMcfTypeId63;
                return jNativeGetMcfTypeId63;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                long j64 = SignalingTransportCallback.CProxy.sMcfTypeId;
                if (j64 != 0) {
                    return j64;
                }
                long jNativeGetMcfTypeId64 = SignalingTransportCallback.CProxy.nativeGetMcfTypeId();
                SignalingTransportCallback.CProxy.sMcfTypeId = jNativeGetMcfTypeId64;
                return jNativeGetMcfTypeId64;
            case 64:
                long j65 = SignalingTransportCallbackExt.CProxy.sMcfTypeId;
                if (j65 != 0) {
                    return j65;
                }
                long jNativeGetMcfTypeId65 = SignalingTransportCallbackExt.CProxy.nativeGetMcfTypeId();
                SignalingTransportCallbackExt.CProxy.sMcfTypeId = jNativeGetMcfTypeId65;
                return jNativeGetMcfTypeId65;
            case 65:
                long j66 = SignalingTransportProxy.CProxy.sMcfTypeId;
                if (j66 != 0) {
                    return j66;
                }
                long jNativeGetMcfTypeId66 = SignalingTransportProxy.CProxy.nativeGetMcfTypeId();
                SignalingTransportProxy.CProxy.sMcfTypeId = jNativeGetMcfTypeId66;
                return jNativeGetMcfTypeId66;
            case 66:
                long j67 = SignalingTransportSink.CProxy.sMcfTypeId;
                if (j67 != 0) {
                    return j67;
                }
                long jNativeGetMcfTypeId67 = SignalingTransportSink.CProxy.nativeGetMcfTypeId();
                SignalingTransportSink.CProxy.sMcfTypeId = jNativeGetMcfTypeId67;
                return jNativeGetMcfTypeId67;
            case 67:
                long j68 = TslogApi.CProxy.sMcfTypeId;
                if (j68 != 0) {
                    return j68;
                }
                long jNativeGetMcfTypeId68 = TslogApi.CProxy.nativeGetMcfTypeId();
                TslogApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId68;
                return jNativeGetMcfTypeId68;
            case 68:
                long j69 = TslogCounterApi.CProxy.sMcfTypeId;
                if (j69 != 0) {
                    return j69;
                }
                long jNativeGetMcfTypeId69 = TslogCounterApi.CProxy.nativeGetMcfTypeId();
                TslogCounterApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId69;
                return jNativeGetMcfTypeId69;
            case 69:
                long j70 = TslogEngineApi.CProxy.sMcfTypeId;
                if (j70 != 0) {
                    return j70;
                }
                long jNativeGetMcfTypeId70 = TslogEngineApi.CProxy.nativeGetMcfTypeId();
                TslogEngineApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId70;
                return jNativeGetMcfTypeId70;
            case 70:
                long j71 = TslogStreamApi.CProxy.sMcfTypeId;
                if (j71 != 0) {
                    return j71;
                }
                long jNativeGetMcfTypeId71 = TslogStreamApi.CProxy.nativeGetMcfTypeId();
                TslogStreamApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId71;
                return jNativeGetMcfTypeId71;
            case 71:
                long j72 = TurnAllocationCallback.CProxy.sMcfTypeId;
                if (j72 != 0) {
                    return j72;
                }
                long jNativeGetMcfTypeId72 = TurnAllocationCallback.CProxy.nativeGetMcfTypeId();
                TurnAllocationCallback.CProxy.sMcfTypeId = jNativeGetMcfTypeId72;
                return jNativeGetMcfTypeId72;
            case 72:
                long j73 = MediaProcessor.CProxy.sMcfTypeId;
                if (j73 != 0) {
                    return j73;
                }
                long jNativeGetMcfTypeId73 = MediaProcessor.CProxy.nativeGetMcfTypeId();
                MediaProcessor.CProxy.sMcfTypeId = jNativeGetMcfTypeId73;
                return jNativeGetMcfTypeId73;
            case 73:
                long j74 = GetGroupEffectConfirmationCompletion.CProxy.sMcfTypeId;
                if (j74 != 0) {
                    return j74;
                }
                long jNativeGetMcfTypeId74 = GetGroupEffectConfirmationCompletion.CProxy.nativeGetMcfTypeId();
                GetGroupEffectConfirmationCompletion.CProxy.sMcfTypeId = jNativeGetMcfTypeId74;
                return jNativeGetMcfTypeId74;
            case 74:
                long j75 = GroupEffectConfirmationPromptCompletion.CProxy.sMcfTypeId;
                if (j75 != 0) {
                    return j75;
                }
                long jNativeGetMcfTypeId75 = GroupEffectConfirmationPromptCompletion.CProxy.nativeGetMcfTypeId();
                GroupEffectConfirmationPromptCompletion.CProxy.sMcfTypeId = jNativeGetMcfTypeId75;
                return jNativeGetMcfTypeId75;
            case 75:
                long j76 = UnapprovedEffectAlertCompletion.CProxy.sMcfTypeId;
                if (j76 != 0) {
                    return j76;
                }
                long jNativeGetMcfTypeId76 = UnapprovedEffectAlertCompletion.CProxy.nativeGetMcfTypeId();
                UnapprovedEffectAlertCompletion.CProxy.sMcfTypeId = jNativeGetMcfTypeId76;
                return jNativeGetMcfTypeId76;
            case 76:
                long j77 = VideoEffectCommunicationApi.CProxy.sMcfTypeId;
                if (j77 != 0) {
                    return j77;
                }
                long jNativeGetMcfTypeId77 = VideoEffectCommunicationApi.CProxy.nativeGetMcfTypeId();
                VideoEffectCommunicationApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId77;
                return jNativeGetMcfTypeId77;
            case 77:
                long j78 = VideoInputApi.CProxy.sMcfTypeId;
                if (j78 != 0) {
                    return j78;
                }
                long jNativeGetMcfTypeId78 = VideoInputApi.CProxy.nativeGetMcfTypeId();
                VideoInputApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId78;
                return jNativeGetMcfTypeId78;
            case 78:
                long j79 = VideoRenderApi.CProxy.sMcfTypeId;
                if (j79 != 0) {
                    return j79;
                }
                long jNativeGetMcfTypeId79 = VideoRenderApi.CProxy.nativeGetMcfTypeId();
                VideoRenderApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId79;
                return jNativeGetMcfTypeId79;
            case 79:
                long j80 = VideoRenderFrameCallback.CProxy.sMcfTypeId;
                if (j80 != 0) {
                    return j80;
                }
                long jNativeGetMcfTypeId80 = VideoRenderFrameCallback.CProxy.nativeGetMcfTypeId();
                VideoRenderFrameCallback.CProxy.sMcfTypeId = jNativeGetMcfTypeId80;
                return jNativeGetMcfTypeId80;
            case 80:
                long j81 = VideoRenderProxy.CProxy.sMcfTypeId;
                if (j81 != 0) {
                    return j81;
                }
                long jNativeGetMcfTypeId81 = VideoRenderProxy.CProxy.nativeGetMcfTypeId();
                VideoRenderProxy.CProxy.sMcfTypeId = jNativeGetMcfTypeId81;
                return jNativeGetMcfTypeId81;
            case 81:
                long j82 = VideoRenderSurface.CProxy.sMcfTypeId;
                if (j82 != 0) {
                    return j82;
                }
                long jNativeGetMcfTypeId82 = VideoRenderSurface.CProxy.nativeGetMcfTypeId();
                VideoRenderSurface.CProxy.sMcfTypeId = jNativeGetMcfTypeId82;
                return jNativeGetMcfTypeId82;
            case 82:
                long j83 = VideoSubscriptionsApi.CProxy.sMcfTypeId;
                if (j83 != 0) {
                    return j83;
                }
                long jNativeGetMcfTypeId83 = VideoSubscriptionsApi.CProxy.nativeGetMcfTypeId();
                VideoSubscriptionsApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId83;
                return jNativeGetMcfTypeId83;
            case 83:
                long j84 = WearableDeviceStateApi.CProxy.sMcfTypeId;
                if (j84 != 0) {
                    return j84;
                }
                long jNativeGetMcfTypeId84 = WearableDeviceStateApi.CProxy.nativeGetMcfTypeId();
                WearableDeviceStateApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId84;
                return jNativeGetMcfTypeId84;
            default:
                return 0L;
        }
    }
}
