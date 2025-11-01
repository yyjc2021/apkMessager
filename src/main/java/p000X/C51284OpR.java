package p000X;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mci.Execution;
import com.facebook.rsys.camera.gen.Camera;
import com.facebook.rsys.camera.gen.CameraStallHandler;
import com.facebook.rsys.codecavatarstatesync.gen.CodecAvatarModelConfigurationModel;
import com.facebook.rsys.codecavatarstatesync.gen.CodecavatarstatesyncApi;
import com.facebook.rsys.codecavatarstatesync.gen.ServerGeneratedVideoConfiguration;
import com.facebook.rsys.codecavatarstatesync.gen.ServerGeneratedVideoConfigurationsModel;
import com.facebook.rsys.coplay.gen.CoplayMatchState;
import com.facebook.rsys.coplay.gen.CoplayOutputState;
import com.facebook.rsys.cowatch.gen.CowatchAddMediaDialogModel;
import com.facebook.rsys.cowatch.gen.CowatchImpressionEvent;
import com.facebook.rsys.cowatch.gen.CowatchLoggingModel;
import com.facebook.rsys.cowatch.gen.CowatchReelsMediaHashtagModel;
import com.facebook.rsys.devxagent.gen.DevXAgentCallStartParams;
import com.facebook.rsys.devxagent.gen.VoiceAdContext;
import com.facebook.rsys.livevideo.gen.LiveStreamOptInInfo;
import com.facebook.rsys.livevideo.gen.LiveVideoApi;
import com.facebook.rsys.livevideo.gen.LiveVideoCreationParameters;
import com.facebook.rsys.livevideo.gen.LiveVideoModel;
import com.facebook.rsys.livevideo.gen.LiveVideoStartParameters;
import com.facebook.rsys.media.gen.UserStreamInfo;
import com.facebook.rsys.metaaivoicestate.gen.GenAiBizAgentViewModel;
import com.facebook.rsys.mosaicgrid.gen.FrameSize;
import com.facebook.rsys.mosaicgrid.gen.GridParticipantMediaInfo;
import com.facebook.rsys.mosaicgrid.gen.MosaicGridParams;
import com.facebook.rsys.netobject.gen.NetObjectSessionCreationConfig;
import com.facebook.rsys.odin.gen.PredictionResult;
import com.facebook.rsys.polls.gen.PollPermissionsModel;
import com.facebook.rsys.polls.gen.PollsCreateActionParams;
import com.facebook.rsys.polls.gen.PollsPendingActionModel;
import com.facebook.rsys.raisehands.gen.RaisedHandsActionModel;
import com.facebook.rsys.raisehands.gen.RaisedHandsE2eeStateCloneActionParams;
import com.facebook.rsys.reactions.gen.SendEmojiInputModel;
import com.facebook.rsys.realtimesession.gen.RealtimeSessionCreateParams;
import com.facebook.rsys.realtimesession.gen.RealtimeSessionManagerApi;
import com.facebook.rsys.snapshot.gen.SnapshotModel;
import com.facebook.rsys.snapshot.gen.SnapshotPendingSnapshot;
import com.facebook.rsys.stream.gen.CustomVideoCodecInfo;
import com.facebook.rsys.stream.gen.LocalVideoStream;
import com.facebook.rsys.stream.gen.StreamCallbacks;
import com.facebook.rsys.stream.gen.VideoStreamSendParams;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationParticipant;
import com.facebook.rsys.voiceads.gen.AdContext;
import com.mapbox.mapboxsdk.C0424R;

/* renamed from: X.OpR */
/* loaded from: classes10.dex */
public final class C51284OpR implements InterfaceC881448s {

    /* renamed from: $t */
    public final int f3093$t;

    public C51284OpR(int i) {
        this.f3093$t = i;
    }

    public static C51284OpR A00(int i) {
        return new C51284OpR(i);
    }

    @Override // p000X.InterfaceC881448s
    public /* bridge */ /* synthetic */ Object AIL(McfReference mcfReference) {
        switch (this.f3093$t) {
            case 0:
                C8PP.A00();
                return Camera.createFromMcfType(mcfReference);
            case 1:
                return CameraStallHandler.CProxy.createFromMcfType(mcfReference);
            case 2:
                AbstractC51288OpV.A00();
                return CodecAvatarModelConfigurationModel.createFromMcfType(mcfReference);
            case 3:
                return CodecavatarstatesyncApi.CProxy.createFromMcfType(mcfReference);
            case 4:
                AbstractC51288OpV.A00();
                return ServerGeneratedVideoConfiguration.createFromMcfType(mcfReference);
            case 5:
                AbstractC51288OpV.A00();
                return ServerGeneratedVideoConfigurationsModel.createFromMcfType(mcfReference);
            case 6:
                AbstractC53302QBh.A00();
                return CoplayMatchState.createFromMcfType(mcfReference);
            case 7:
                AbstractC53302QBh.A00();
                return CoplayOutputState.createFromMcfType(mcfReference);
            case 8:
                AbstractC56310S0c.A00();
                return CowatchAddMediaDialogModel.createFromMcfType(mcfReference);
            case 9:
                AbstractC56310S0c.A00();
                return CowatchImpressionEvent.createFromMcfType(mcfReference);
            case 10:
                AbstractC56310S0c.A00();
                return CowatchLoggingModel.createFromMcfType(mcfReference);
            case 11:
                AbstractC56310S0c.A00();
                return CowatchReelsMediaHashtagModel.createFromMcfType(mcfReference);
            case 12:
                return DevXAgentCallStartParams.createFromMcfType(mcfReference);
            case 13:
                return VoiceAdContext.createFromMcfType(mcfReference);
            case 14:
                AbstractC58284T7v.A00();
                return LiveStreamOptInInfo.createFromMcfType(mcfReference);
            case 15:
                return LiveVideoApi.CProxy.createFromMcfType(mcfReference);
            case 16:
                AbstractC58284T7v.A00();
                return LiveVideoCreationParameters.createFromMcfType(mcfReference);
            case 17:
                AbstractC58284T7v.A00();
                return LiveVideoModel.createFromMcfType(mcfReference);
            case 18:
                AbstractC58284T7v.A00();
                return LiveVideoStartParameters.createFromMcfType(mcfReference);
            case 19:
                AbstractC204649nS.A00();
                return UserStreamInfo.createFromMcfType(mcfReference);
            case 20:
                AbstractC58287T7y.A00();
                return GenAiBizAgentViewModel.createFromMcfType(mcfReference);
            case 21:
                AbstractC189778wl.A00();
                return FrameSize.createFromMcfType(mcfReference);
            case 22:
                AbstractC189778wl.A00();
                return GridParticipantMediaInfo.createFromMcfType(mcfReference);
            case 23:
                AbstractC189778wl.A00();
                return MosaicGridParams.createFromMcfType(mcfReference);
            case 24:
                AbstractC58288T7z.A00();
                return NetObjectSessionCreationConfig.createFromMcfType(mcfReference);
            case 25:
                if (!AbstractC52355Pli.A00) {
                    Execution.initialize();
                    C20050pB.loadLibrary("jniperflogger");
                    C20050pB.loadLibrary("rsysodmljni");
                    AbstractC52355Pli.A00 = true;
                }
                return PredictionResult.createFromMcfType(mcfReference);
            case 26:
                AbstractC204679nV.A00();
                return PollPermissionsModel.createFromMcfType(mcfReference);
            case 27:
                AbstractC204679nV.A00();
                return PollsCreateActionParams.createFromMcfType(mcfReference);
            case 28:
                AbstractC204679nV.A00();
                return PollsPendingActionModel.createFromMcfType(mcfReference);
            case 29:
                C8OB.A00();
                return RaisedHandsActionModel.createFromMcfType(mcfReference);
            case 30:
                C8OB.A00();
                return RaisedHandsE2eeStateCloneActionParams.createFromMcfType(mcfReference);
            case 31:
                C8OI.A00();
                return SendEmojiInputModel.createFromMcfType(mcfReference);
            case 32:
                AbstractC53303QBi.A00();
                return RealtimeSessionCreateParams.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return RealtimeSessionManagerApi.CProxy.createFromMcfType(mcfReference);
            case 34:
                T80.A00();
                return SnapshotModel.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return SnapshotPendingSnapshot.createFromMcfType(mcfReference);
            case 36:
                AbstractC204689nW.A00();
                return CustomVideoCodecInfo.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                AbstractC204689nW.A00();
                return LocalVideoStream.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return StreamCallbacks.CProxy.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                AbstractC204689nW.A00();
                return VideoStreamSendParams.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                AbstractC176788Nt.A00();
                return VideoEffectCommunicationParticipant.createFromMcfType(mcfReference);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                AbstractC53304QBj.A00();
                return AdContext.createFromMcfType(mcfReference);
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC881448s
    public Class B0o() {
        switch (this.f3093$t) {
            case 0:
                return Camera.class;
            case 1:
                return CameraStallHandler.class;
            case 2:
                return CodecAvatarModelConfigurationModel.class;
            case 3:
                return CodecavatarstatesyncApi.class;
            case 4:
                return ServerGeneratedVideoConfiguration.class;
            case 5:
                return ServerGeneratedVideoConfigurationsModel.class;
            case 6:
                return CoplayMatchState.class;
            case 7:
                return CoplayOutputState.class;
            case 8:
                return CowatchAddMediaDialogModel.class;
            case 9:
                return CowatchImpressionEvent.class;
            case 10:
                return CowatchLoggingModel.class;
            case 11:
                return CowatchReelsMediaHashtagModel.class;
            case 12:
                return DevXAgentCallStartParams.class;
            case 13:
                return VoiceAdContext.class;
            case 14:
                return LiveStreamOptInInfo.class;
            case 15:
                return LiveVideoApi.class;
            case 16:
                return LiveVideoCreationParameters.class;
            case 17:
                return LiveVideoModel.class;
            case 18:
                return LiveVideoStartParameters.class;
            case 19:
                return UserStreamInfo.class;
            case 20:
                return GenAiBizAgentViewModel.class;
            case 21:
                return FrameSize.class;
            case 22:
                return GridParticipantMediaInfo.class;
            case 23:
                return MosaicGridParams.class;
            case 24:
                return NetObjectSessionCreationConfig.class;
            case 25:
                return PredictionResult.class;
            case 26:
                return PollPermissionsModel.class;
            case 27:
                return PollsCreateActionParams.class;
            case 28:
                return PollsPendingActionModel.class;
            case 29:
                return RaisedHandsActionModel.class;
            case 30:
                return RaisedHandsE2eeStateCloneActionParams.class;
            case 31:
                return SendEmojiInputModel.class;
            case 32:
                return RealtimeSessionCreateParams.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return RealtimeSessionManagerApi.class;
            case 34:
                return SnapshotModel.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return SnapshotPendingSnapshot.class;
            case 36:
                return CustomVideoCodecInfo.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return LocalVideoStream.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return StreamCallbacks.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return VideoStreamSendParams.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return VideoEffectCommunicationParticipant.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return AdContext.class;
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC881448s
    public long BLZ() {
        switch (this.f3093$t) {
            case 0:
                C8PP.A00();
                long j = Camera.sMcfTypeId;
                if (j != 0) {
                    return j;
                }
                long jNativeGetMcfTypeId = Camera.nativeGetMcfTypeId();
                Camera.sMcfTypeId = jNativeGetMcfTypeId;
                return jNativeGetMcfTypeId;
            case 1:
                long j2 = CameraStallHandler.CProxy.sMcfTypeId;
                if (j2 != 0) {
                    return j2;
                }
                long jNativeGetMcfTypeId2 = CameraStallHandler.CProxy.nativeGetMcfTypeId();
                CameraStallHandler.CProxy.sMcfTypeId = jNativeGetMcfTypeId2;
                return jNativeGetMcfTypeId2;
            case 2:
                AbstractC51288OpV.A00();
                long j3 = CodecAvatarModelConfigurationModel.sMcfTypeId;
                if (j3 != 0) {
                    return j3;
                }
                long jNativeGetMcfTypeId3 = CodecAvatarModelConfigurationModel.nativeGetMcfTypeId();
                CodecAvatarModelConfigurationModel.sMcfTypeId = jNativeGetMcfTypeId3;
                return jNativeGetMcfTypeId3;
            case 3:
                long j4 = CodecavatarstatesyncApi.CProxy.sMcfTypeId;
                if (j4 != 0) {
                    return j4;
                }
                long jNativeGetMcfTypeId4 = CodecavatarstatesyncApi.CProxy.nativeGetMcfTypeId();
                CodecavatarstatesyncApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId4;
                return jNativeGetMcfTypeId4;
            case 4:
                AbstractC51288OpV.A00();
                long j5 = ServerGeneratedVideoConfiguration.sMcfTypeId;
                if (j5 != 0) {
                    return j5;
                }
                long jNativeGetMcfTypeId5 = ServerGeneratedVideoConfiguration.nativeGetMcfTypeId();
                ServerGeneratedVideoConfiguration.sMcfTypeId = jNativeGetMcfTypeId5;
                return jNativeGetMcfTypeId5;
            case 5:
                AbstractC51288OpV.A00();
                long j6 = ServerGeneratedVideoConfigurationsModel.sMcfTypeId;
                if (j6 != 0) {
                    return j6;
                }
                long jNativeGetMcfTypeId6 = ServerGeneratedVideoConfigurationsModel.nativeGetMcfTypeId();
                ServerGeneratedVideoConfigurationsModel.sMcfTypeId = jNativeGetMcfTypeId6;
                return jNativeGetMcfTypeId6;
            case 6:
                AbstractC53302QBh.A00();
                long j7 = CoplayMatchState.sMcfTypeId;
                if (j7 != 0) {
                    return j7;
                }
                long jNativeGetMcfTypeId7 = CoplayMatchState.nativeGetMcfTypeId();
                CoplayMatchState.sMcfTypeId = jNativeGetMcfTypeId7;
                return jNativeGetMcfTypeId7;
            case 7:
                AbstractC53302QBh.A00();
                long j8 = CoplayOutputState.sMcfTypeId;
                if (j8 != 0) {
                    return j8;
                }
                long jNativeGetMcfTypeId8 = CoplayOutputState.nativeGetMcfTypeId();
                CoplayOutputState.sMcfTypeId = jNativeGetMcfTypeId8;
                return jNativeGetMcfTypeId8;
            case 8:
                AbstractC56310S0c.A00();
                long j9 = CowatchAddMediaDialogModel.sMcfTypeId;
                if (j9 != 0) {
                    return j9;
                }
                long jNativeGetMcfTypeId9 = CowatchAddMediaDialogModel.nativeGetMcfTypeId();
                CowatchAddMediaDialogModel.sMcfTypeId = jNativeGetMcfTypeId9;
                return jNativeGetMcfTypeId9;
            case 9:
                AbstractC56310S0c.A00();
                long j10 = CowatchImpressionEvent.sMcfTypeId;
                if (j10 != 0) {
                    return j10;
                }
                long jNativeGetMcfTypeId10 = CowatchImpressionEvent.nativeGetMcfTypeId();
                CowatchImpressionEvent.sMcfTypeId = jNativeGetMcfTypeId10;
                return jNativeGetMcfTypeId10;
            case 10:
                AbstractC56310S0c.A00();
                long j11 = CowatchLoggingModel.sMcfTypeId;
                if (j11 != 0) {
                    return j11;
                }
                long jNativeGetMcfTypeId11 = CowatchLoggingModel.nativeGetMcfTypeId();
                CowatchLoggingModel.sMcfTypeId = jNativeGetMcfTypeId11;
                return jNativeGetMcfTypeId11;
            case 11:
                AbstractC56310S0c.A00();
                long j12 = CowatchReelsMediaHashtagModel.sMcfTypeId;
                if (j12 != 0) {
                    return j12;
                }
                long jNativeGetMcfTypeId12 = CowatchReelsMediaHashtagModel.nativeGetMcfTypeId();
                CowatchReelsMediaHashtagModel.sMcfTypeId = jNativeGetMcfTypeId12;
                return jNativeGetMcfTypeId12;
            case 12:
                long j13 = DevXAgentCallStartParams.sMcfTypeId;
                if (j13 != 0) {
                    return j13;
                }
                long jNativeGetMcfTypeId13 = DevXAgentCallStartParams.nativeGetMcfTypeId();
                DevXAgentCallStartParams.sMcfTypeId = jNativeGetMcfTypeId13;
                return jNativeGetMcfTypeId13;
            case 13:
                long j14 = VoiceAdContext.sMcfTypeId;
                if (j14 != 0) {
                    return j14;
                }
                long jNativeGetMcfTypeId14 = VoiceAdContext.nativeGetMcfTypeId();
                VoiceAdContext.sMcfTypeId = jNativeGetMcfTypeId14;
                return jNativeGetMcfTypeId14;
            case 14:
                AbstractC58284T7v.A00();
                long j15 = LiveStreamOptInInfo.sMcfTypeId;
                if (j15 != 0) {
                    return j15;
                }
                long jNativeGetMcfTypeId15 = LiveStreamOptInInfo.nativeGetMcfTypeId();
                LiveStreamOptInInfo.sMcfTypeId = jNativeGetMcfTypeId15;
                return jNativeGetMcfTypeId15;
            case 15:
                long j16 = LiveVideoApi.CProxy.sMcfTypeId;
                if (j16 != 0) {
                    return j16;
                }
                long jNativeGetMcfTypeId16 = LiveVideoApi.CProxy.nativeGetMcfTypeId();
                LiveVideoApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId16;
                return jNativeGetMcfTypeId16;
            case 16:
                AbstractC58284T7v.A00();
                long j17 = LiveVideoCreationParameters.sMcfTypeId;
                if (j17 != 0) {
                    return j17;
                }
                long jNativeGetMcfTypeId17 = LiveVideoCreationParameters.nativeGetMcfTypeId();
                LiveVideoCreationParameters.sMcfTypeId = jNativeGetMcfTypeId17;
                return jNativeGetMcfTypeId17;
            case 17:
                AbstractC58284T7v.A00();
                long j18 = LiveVideoModel.sMcfTypeId;
                if (j18 != 0) {
                    return j18;
                }
                long jNativeGetMcfTypeId18 = LiveVideoModel.nativeGetMcfTypeId();
                LiveVideoModel.sMcfTypeId = jNativeGetMcfTypeId18;
                return jNativeGetMcfTypeId18;
            case 18:
                AbstractC58284T7v.A00();
                long j19 = LiveVideoStartParameters.sMcfTypeId;
                if (j19 != 0) {
                    return j19;
                }
                long jNativeGetMcfTypeId19 = LiveVideoStartParameters.nativeGetMcfTypeId();
                LiveVideoStartParameters.sMcfTypeId = jNativeGetMcfTypeId19;
                return jNativeGetMcfTypeId19;
            case 19:
                AbstractC204649nS.A00();
                long j20 = UserStreamInfo.sMcfTypeId;
                if (j20 != 0) {
                    return j20;
                }
                long jNativeGetMcfTypeId20 = UserStreamInfo.nativeGetMcfTypeId();
                UserStreamInfo.sMcfTypeId = jNativeGetMcfTypeId20;
                return jNativeGetMcfTypeId20;
            case 20:
                AbstractC58287T7y.A00();
                long j21 = GenAiBizAgentViewModel.sMcfTypeId;
                if (j21 != 0) {
                    return j21;
                }
                long jNativeGetMcfTypeId21 = GenAiBizAgentViewModel.nativeGetMcfTypeId();
                GenAiBizAgentViewModel.sMcfTypeId = jNativeGetMcfTypeId21;
                return jNativeGetMcfTypeId21;
            case 21:
                AbstractC189778wl.A00();
                long j22 = FrameSize.sMcfTypeId;
                if (j22 != 0) {
                    return j22;
                }
                long jNativeGetMcfTypeId22 = FrameSize.nativeGetMcfTypeId();
                FrameSize.sMcfTypeId = jNativeGetMcfTypeId22;
                return jNativeGetMcfTypeId22;
            case 22:
                AbstractC189778wl.A00();
                long j23 = GridParticipantMediaInfo.sMcfTypeId;
                if (j23 != 0) {
                    return j23;
                }
                long jNativeGetMcfTypeId23 = GridParticipantMediaInfo.nativeGetMcfTypeId();
                GridParticipantMediaInfo.sMcfTypeId = jNativeGetMcfTypeId23;
                return jNativeGetMcfTypeId23;
            case 23:
                AbstractC189778wl.A00();
                long j24 = MosaicGridParams.sMcfTypeId;
                if (j24 != 0) {
                    return j24;
                }
                long jNativeGetMcfTypeId24 = MosaicGridParams.nativeGetMcfTypeId();
                MosaicGridParams.sMcfTypeId = jNativeGetMcfTypeId24;
                return jNativeGetMcfTypeId24;
            case 24:
                AbstractC58288T7z.A00();
                long j25 = NetObjectSessionCreationConfig.sMcfTypeId;
                if (j25 != 0) {
                    return j25;
                }
                long jNativeGetMcfTypeId25 = NetObjectSessionCreationConfig.nativeGetMcfTypeId();
                NetObjectSessionCreationConfig.sMcfTypeId = jNativeGetMcfTypeId25;
                return jNativeGetMcfTypeId25;
            case 25:
                if (!AbstractC52355Pli.A00) {
                    Execution.initialize();
                    C20050pB.loadLibrary("jniperflogger");
                    C20050pB.loadLibrary("rsysodmljni");
                    AbstractC52355Pli.A00 = true;
                }
                long j26 = PredictionResult.sMcfTypeId;
                if (j26 != 0) {
                    return j26;
                }
                long jNativeGetMcfTypeId26 = PredictionResult.nativeGetMcfTypeId();
                PredictionResult.sMcfTypeId = jNativeGetMcfTypeId26;
                return jNativeGetMcfTypeId26;
            case 26:
                AbstractC204679nV.A00();
                long j27 = PollPermissionsModel.sMcfTypeId;
                if (j27 != 0) {
                    return j27;
                }
                long jNativeGetMcfTypeId27 = PollPermissionsModel.nativeGetMcfTypeId();
                PollPermissionsModel.sMcfTypeId = jNativeGetMcfTypeId27;
                return jNativeGetMcfTypeId27;
            case 27:
                AbstractC204679nV.A00();
                long j28 = PollsCreateActionParams.sMcfTypeId;
                if (j28 != 0) {
                    return j28;
                }
                long jNativeGetMcfTypeId28 = PollsCreateActionParams.nativeGetMcfTypeId();
                PollsCreateActionParams.sMcfTypeId = jNativeGetMcfTypeId28;
                return jNativeGetMcfTypeId28;
            case 28:
                AbstractC204679nV.A00();
                long j29 = PollsPendingActionModel.sMcfTypeId;
                if (j29 != 0) {
                    return j29;
                }
                long jNativeGetMcfTypeId29 = PollsPendingActionModel.nativeGetMcfTypeId();
                PollsPendingActionModel.sMcfTypeId = jNativeGetMcfTypeId29;
                return jNativeGetMcfTypeId29;
            case 29:
                C8OB.A00();
                long j30 = RaisedHandsActionModel.sMcfTypeId;
                if (j30 != 0) {
                    return j30;
                }
                long jNativeGetMcfTypeId30 = RaisedHandsActionModel.nativeGetMcfTypeId();
                RaisedHandsActionModel.sMcfTypeId = jNativeGetMcfTypeId30;
                return jNativeGetMcfTypeId30;
            case 30:
                C8OB.A00();
                long j31 = RaisedHandsE2eeStateCloneActionParams.sMcfTypeId;
                if (j31 != 0) {
                    return j31;
                }
                long jNativeGetMcfTypeId31 = RaisedHandsE2eeStateCloneActionParams.nativeGetMcfTypeId();
                RaisedHandsE2eeStateCloneActionParams.sMcfTypeId = jNativeGetMcfTypeId31;
                return jNativeGetMcfTypeId31;
            case 31:
                C8OI.A00();
                long j32 = SendEmojiInputModel.sMcfTypeId;
                if (j32 != 0) {
                    return j32;
                }
                long jNativeGetMcfTypeId32 = SendEmojiInputModel.nativeGetMcfTypeId();
                SendEmojiInputModel.sMcfTypeId = jNativeGetMcfTypeId32;
                return jNativeGetMcfTypeId32;
            case 32:
                AbstractC53303QBi.A00();
                long j33 = RealtimeSessionCreateParams.sMcfTypeId;
                if (j33 != 0) {
                    return j33;
                }
                long jNativeGetMcfTypeId33 = RealtimeSessionCreateParams.nativeGetMcfTypeId();
                RealtimeSessionCreateParams.sMcfTypeId = jNativeGetMcfTypeId33;
                return jNativeGetMcfTypeId33;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                long j34 = RealtimeSessionManagerApi.CProxy.sMcfTypeId;
                if (j34 != 0) {
                    return j34;
                }
                long jNativeGetMcfTypeId34 = RealtimeSessionManagerApi.CProxy.nativeGetMcfTypeId();
                RealtimeSessionManagerApi.CProxy.sMcfTypeId = jNativeGetMcfTypeId34;
                return jNativeGetMcfTypeId34;
            case 34:
                T80.A00();
                long j35 = SnapshotModel.sMcfTypeId;
                if (j35 != 0) {
                    return j35;
                }
                long jNativeGetMcfTypeId35 = SnapshotModel.nativeGetMcfTypeId();
                SnapshotModel.sMcfTypeId = jNativeGetMcfTypeId35;
                return jNativeGetMcfTypeId35;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                long j36 = SnapshotPendingSnapshot.sMcfTypeId;
                if (j36 != 0) {
                    return j36;
                }
                long jNativeGetMcfTypeId36 = SnapshotPendingSnapshot.nativeGetMcfTypeId();
                SnapshotPendingSnapshot.sMcfTypeId = jNativeGetMcfTypeId36;
                return jNativeGetMcfTypeId36;
            case 36:
                AbstractC204689nW.A00();
                long j37 = CustomVideoCodecInfo.sMcfTypeId;
                if (j37 != 0) {
                    return j37;
                }
                long jNativeGetMcfTypeId37 = CustomVideoCodecInfo.nativeGetMcfTypeId();
                CustomVideoCodecInfo.sMcfTypeId = jNativeGetMcfTypeId37;
                return jNativeGetMcfTypeId37;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                AbstractC204689nW.A00();
                long j38 = LocalVideoStream.sMcfTypeId;
                if (j38 != 0) {
                    return j38;
                }
                long jNativeGetMcfTypeId38 = LocalVideoStream.nativeGetMcfTypeId();
                LocalVideoStream.sMcfTypeId = jNativeGetMcfTypeId38;
                return jNativeGetMcfTypeId38;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                long j39 = StreamCallbacks.CProxy.sMcfTypeId;
                if (j39 != 0) {
                    return j39;
                }
                long jNativeGetMcfTypeId39 = StreamCallbacks.CProxy.nativeGetMcfTypeId();
                StreamCallbacks.CProxy.sMcfTypeId = jNativeGetMcfTypeId39;
                return jNativeGetMcfTypeId39;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                AbstractC204689nW.A00();
                long j40 = VideoStreamSendParams.sMcfTypeId;
                if (j40 != 0) {
                    return j40;
                }
                long jNativeGetMcfTypeId40 = VideoStreamSendParams.nativeGetMcfTypeId();
                VideoStreamSendParams.sMcfTypeId = jNativeGetMcfTypeId40;
                return jNativeGetMcfTypeId40;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                AbstractC176788Nt.A00();
                long j41 = VideoEffectCommunicationParticipant.sMcfTypeId;
                if (j41 != 0) {
                    return j41;
                }
                long jNativeGetMcfTypeId41 = VideoEffectCommunicationParticipant.nativeGetMcfTypeId();
                VideoEffectCommunicationParticipant.sMcfTypeId = jNativeGetMcfTypeId41;
                return jNativeGetMcfTypeId41;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                AbstractC53304QBj.A00();
                long j42 = AdContext.sMcfTypeId;
                if (j42 != 0) {
                    return j42;
                }
                long jNativeGetMcfTypeId42 = AdContext.nativeGetMcfTypeId();
                AdContext.sMcfTypeId = jNativeGetMcfTypeId42;
                return jNativeGetMcfTypeId42;
            default:
                return 0L;
        }
    }
}
