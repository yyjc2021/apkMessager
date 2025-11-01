package p000X;

import com.facebook.messaging.wearable.callengine.RsysBridge;
import com.facebook.messaging.wearable.callengine.WarpMessengerCallEngine;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rsys.audio.gen.AudioModel;
import com.facebook.rsys.audio.gen.AudioStream;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.call.gen.ParticipantMediaState;
import com.facebook.rsys.callcontext.gen.CallContext;
import com.facebook.rsys.callinfo.gen.CallInfo;
import com.facebook.rsys.callinfo.gen.UserProfile;
import com.facebook.rsys.codecavatarstatesync.gen.CodecAvatarModelConfigurationModel;
import com.facebook.rsys.codecavatarstatesync.gen.CodecavatarstatesyncApi;
import com.facebook.rsys.codecavatarstatesync.gen.ServerGeneratedVideoConfiguration;
import com.facebook.rsys.codecavatarstatesync.gen.ServerGeneratedVideoConfigurationsModel;
import com.facebook.rsys.ended.gen.EndedModel;
import com.facebook.rsys.log.gen.LogModel;
import com.facebook.rsys.roomtypecalling.gen.CallingAppContext;
import com.facebook.rsys.state.gen.State;
import com.facebook.rsys.video.gen.VideoStream;
import com.facebook.wearable.airshield.security.Hash;
import com.facebook.wearable.airshield.security.PrivateKey;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger;
import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.Call;
import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.CallCoreActions$AddCallToList;
import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.CallCoreActions$CallDelta;
import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.CallCoreActions$RemoveCallFromList;
import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.CallIntent;
import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.DisconnectIntent;
import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.Participant;
import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.ThreadInfo;
import com.facebook.wearable.datax.Connection;
import com.facebook.wearable.datax.LocalChannel;
import com.facebook.wearable.datax.RemoteChannel;
import com.facebook.wearable.datax.TypedBuffer;
import com.meta.warp.core.api.engine.audio.AudioActions$UpdateDefaultAudioStreamState;
import com.meta.warp.core.api.engine.camera.CameraActions$UpdateCameraState;
import com.meta.warp.core.api.engine.codecavatar.CodecAvatarActions$SetCodecAvatarAvailable;
import com.meta.warp.core.api.engine.codecavatar.CodecAvatarActions$SetCodecAvatarOnDesired;
import com.meta.warp.core.api.engine.codecavatar.CodecAvatarActions$SetCodecAvatarPreviewVideoUri;
import com.meta.warp.core.api.engine.codecavatar.CodecAvatarActions$UpdateCodecAvatarStreamState;
import com.meta.warp.core.api.engine.video.VideoCallParticipantState;
import com.meta.warp.core.api.engine.video.VideoCallState;
import com.meta.wearable.acdc.sdk.device.common.LinkConnectionJob;
import com.meta.wearable.comms.calling.hera.engine.base.Any;
import com.meta.wearable.comms.calling.hera.engine.codecavatar.FeatureCodecAvatar;
import com.oculus.applinks.EnableTrust;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* renamed from: X.OlY */
/* loaded from: classes10.dex */
public final class C51173OlY extends C0L1 implements Function1 {

    /* renamed from: $t */
    public final int f3084$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C51173OlY(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        int i3;
        String str2;
        this.f3084$t = i;
        switch (i) {
            case 0:
                cls = WarpMessengerCallEngine.class;
                str = "handleRsysState(Lcom/facebook/wearable/common/comms/rtc/callengine2/extension/RsysState;)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleRsysState";
                break;
            case 1:
                cls = WarpMessengerCallEngine.class;
                str = "handleCallIdUpdated(Ljava/lang/String;)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleCallIdUpdated";
                break;
            case 2:
                cls = WarpMessengerCallEngine.class;
                str = "registerCameras(Ljava/util/List;)V";
                i2 = 0;
                i3 = 1;
                str2 = "registerCameras";
                break;
            case 3:
                cls = WarpMessengerCallEngine.class;
                str = "handleCameraPermissionChange(Z)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleCameraPermissionChange";
                break;
            case 4:
                cls = RBW.class;
                str = "onPendingMessagesChanged(Ljava/util/List;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onPendingMessagesChanged";
                break;
            case 5:
                cls = RBW.class;
                str = "onActiveMessageChanged(Ljava/lang/String;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onActiveMessageChanged";
                break;
            case 6:
                cls = C54038Qmm.class;
                str = "parseChannelMessage(Lcom/facebook/wearable/datax/TypedBuffer;)V";
                i2 = 0;
                i3 = 1;
                str2 = "parseChannelMessage";
                break;
            case 7:
                cls = Q92.class;
                str = "deallocateNative(J)V";
                i2 = 0;
                i3 = 1;
                str2 = "deallocateNative";
                break;
            case 8:
                cls = Q94.class;
                str = "deallocateNative(J)V";
                i2 = 0;
                i3 = 1;
                str2 = "deallocateNative";
                break;
            case 9:
                cls = Q95.class;
                str = "deallocateNative(J)V";
                i2 = 0;
                i3 = 1;
                str2 = "deallocateNative";
                break;
            case 10:
                cls = LinkConnectionJob.class;
                str = "handlePreambleConnectionOnReceived(Lcom/facebook/wearable/connectivity/iolinks/IOLinkPipeline$ReceiveContext;)V";
                i2 = 0;
                i3 = 1;
                str2 = "handlePreambleConnectionOnReceived";
                break;
            case 11:
                cls = C51251OoY.class;
                str = "handleDeviceReady(Lcom/meta/wearable/applinks/sdk/LinkedDevice;)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleDeviceReady";
                break;
            case 12:
                cls = C51251OoY.class;
                str = "handleDeviceDisposed(Lcom/meta/wearable/applinks/sdk/LinkedDevice;)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleDeviceDisposed";
                break;
            case 13:
                cls = C53914QiW.class;
                str = "handleLinkSwitchStateEvent(Lcom/facebook/wearable/connectivity/linkmanager/api/LinkSwitchStateEvent;)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleLinkSwitchStateEvent";
                break;
            case 14:
            case 16:
            case 18:
            case 19:
                cls = C53914QiW.class;
                str = "handleLinkFailure(Ljava/lang/Throwable;)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleLinkFailure";
                break;
            case 15:
                cls = C53914QiW.class;
                str = "handleLinkEncrypted(Lcom/facebook/wearable/connectivity/security/linksetup/Challenges;)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleLinkEncrypted";
                break;
            case 17:
                cls = C53914QiW.class;
                str = "handleLinkReceived(Lcom/facebook/wearable/connectivity/iolinks/IOLinkPipeline$ReceiveContext;)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleLinkReceived";
                break;
            case 20:
                cls = C53914QiW.class;
                str = "setupPreambleOnReceived(Lcom/facebook/wearable/connectivity/iolinks/IOLinkPipeline$ReceiveContext;)V";
                i2 = 0;
                i3 = 1;
                str2 = "setupPreambleOnReceived";
                break;
            case 21:
            case 23:
                cls = C52722PsF.class;
                str = "handleDeviceReady(Lcom/meta/wearable/applinks/sdk/LinkedDevice;)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleDeviceReady";
                break;
            case 22:
            case 24:
                cls = C52722PsF.class;
                str = "handleDeviceDisposed(Lcom/meta/wearable/applinks/sdk/LinkedDevice;)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleDeviceDisposed";
                break;
            case 25:
                cls = C53562QOe.class;
                str = "handleError(Lcom/facebook/wearable/datax/ProtocolException;)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleError";
                break;
            case 26:
            case 31:
            case 32:
                cls = RZZ.class;
                str = "getterNotNull(Ljava/lang/Object;)Ljava/lang/Object;";
                i2 = 0;
                i3 = 1;
                str2 = "getterNotNull";
                break;
            case 27:
                cls = RZF.class;
                str = "getStringValue(Ljava/lang/Object;)Ljava/lang/String;";
                i2 = 0;
                i3 = 1;
                str2 = "getStringValue";
                break;
            case 28:
                cls = RZZ.class;
                str = "getter(Ljava/lang/Object;)Ljava/lang/Object;";
                i2 = 0;
                i3 = 1;
                str2 = "getter";
                break;
            case 29:
                cls = InterfaceC55772Rp7.class;
                str = "test(Ljava/lang/Object;)Z";
                i2 = 0;
                i3 = 1;
                str2 = "test";
                break;
            case 30:
            default:
                cls = RZP.class;
                str = "test(Ljava/lang/Object;)Z";
                i2 = 0;
                i3 = 1;
                str2 = "test";
                break;
        }
        super(i3, obj, cls, str2, str, i2);
    }

    public static final Participant A00(CallParticipant callParticipant, boolean z, boolean z2) {
        EnumC51292Opf enumC51292Opf;
        String str;
        C24750yX.A0G(callParticipant, 0);
        UserProfile userProfile = callParticipant.userProfile;
        C24750yX.A0B(userProfile);
        switch (callParticipant.state) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                enumC51292Opf = EnumC51292Opf.PARTICIPANT_STATE_PRE_CALL;
                break;
            case 7:
                enumC51292Opf = EnumC51292Opf.PARTICIPANT_STATE_CONNECTED;
                break;
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
                enumC51292Opf = EnumC51292Opf.PARTICIPANT_STATE_NOT_IN_CALL;
                break;
            case 12:
                enumC51292Opf = EnumC51292Opf.PARTICIPANT_STATE_UNREACHABLE;
                break;
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
                enumC51292Opf = EnumC51292Opf.PARTICIPANT_STATE_WAITING_APPROVAL;
                break;
            default:
                enumC51292Opf = EnumC51292Opf.PARTICIPANT_STATE_UNKNOWN;
                break;
        }
        C51291Opd c51291OpdNewBuilder = Participant.newBuilder();
        String str2 = userProfile.userId;
        c51291OpdNewBuilder.A02();
        Participant participant = (Participant) c51291OpdNewBuilder.A00;
        str2.getClass();
        participant.id_ = str2;
        String str3 = userProfile.name;
        if (str3 != null) {
            c51291OpdNewBuilder.A02();
            Participant participant2 = (Participant) c51291OpdNewBuilder.A00;
            participant2.bitField0_ |= 4;
            participant2.name_ = str3;
        }
        if (z2 && (str = userProfile.profilePictureUrl) != null) {
            c51291OpdNewBuilder.A02();
            Participant participant3 = (Participant) c51291OpdNewBuilder.A00;
            participant3.bitField0_ |= 8;
            participant3.profileImageUrl_ = str;
        }
        c51291OpdNewBuilder.A02();
        ((Participant) c51291OpdNewBuilder.A00).isSelf_ = z;
        c51291OpdNewBuilder.A02();
        ((Participant) c51291OpdNewBuilder.A00).state_ = enumC51292Opf.getNumber();
        return (Participant) c51291OpdNewBuilder.A01();
    }

    public static final EnumC51294Oph A01(CallParticipant callParticipant) {
        ArrayList arrayList;
        Object next;
        ParticipantMediaState participantMediaState = callParticipant.mediaState;
        if (participantMediaState != null && (arrayList = participantMediaState.videoStreams) != null) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((VideoStream) next).streamInfo.streamType == 1) {
                    break;
                }
            }
            VideoStream videoStream = (VideoStream) next;
            if (videoStream != null) {
                int i = videoStream.streamState;
                if (Integer.valueOf(i) != null) {
                    if (i == 0) {
                        return EnumC51294Oph.VIDEO_STREAM_STATE_DISABLED;
                    }
                    if (i == 1) {
                        return EnumC51294Oph.VIDEO_STREAM_STATE_REQUESTING_APPROVAL;
                    }
                    if (i == 2) {
                        return EnumC51294Oph.VIDEO_STREAM_STATE_STREAMING_OFF;
                    }
                    if (i == 3) {
                        return EnumC51294Oph.VIDEO_STREAM_STATE_ENABLED;
                    }
                    if (i == 4) {
                        return EnumC51294Oph.VIDEO_STREAM_STATE_PAUSED;
                    }
                }
            }
        }
        return EnumC51294Oph.VIDEO_STREAM_STATE_UNSPECIFIED;
    }

    public static C52078PVa A02(String str, boolean z) {
        C52078PVa c52078PVaNewBuilder = CodecAvatarActions$SetCodecAvatarOnDesired.newBuilder();
        c52078PVaNewBuilder.A02();
        ((CodecAvatarActions$SetCodecAvatarOnDesired) c52078PVaNewBuilder.A00).arbitraryCallId_ = str;
        c52078PVaNewBuilder.A02();
        ((CodecAvatarActions$SetCodecAvatarOnDesired) c52078PVaNewBuilder.A00).codecAvatarOnDesired_ = z;
        return c52078PVaNewBuilder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:550:0x0166 A[PHI: r0 r4
      0x0166: PHI (r0v383 kotlin.jvm.functions.Function1) = 
      (r0v341 kotlin.jvm.functions.Function1)
      (r0v377 kotlin.jvm.functions.Function1)
      (r0v382 kotlin.jvm.functions.Function1)
      (r0v392 kotlin.jvm.functions.Function1)
     binds: [B:549:0x0164, B:523:0x008e, B:522:0x006b, B:520:0x0059] A[DONT_GENERATE, DONT_INLINE]
      0x0166: PHI (r4v20 java.lang.Object) = (r4v11 ??), (r4v18 ??), (r4v19 ??), (r4v21 ??) binds: [B:549:0x0164, B:523:0x008e, B:522:0x006b, B:520:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:557:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:576:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:659:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:679:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:714:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:720:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:724:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:725:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:732:0x05be  */
    /* JADX WARN: Removed duplicated region for block: B:744:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:752:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:798:0x06ed  */
    /* JADX WARN: Removed duplicated region for block: B:808:0x073a  */
    /* JADX WARN: Removed duplicated region for block: B:815:0x0757  */
    /* JADX WARN: Removed duplicated region for block: B:819:0x0793  */
    /* JADX WARN: Removed duplicated region for block: B:823:0x079b  */
    /* JADX WARN: Removed duplicated region for block: B:834:0x07c7  */
    /* JADX WARN: Removed duplicated region for block: B:841:0x0818  */
    /* JADX WARN: Removed duplicated region for block: B:845:0x0827  */
    /* JADX WARN: Removed duplicated region for block: B:849:0x082f  */
    /* JADX WARN: Removed duplicated region for block: B:850:0x0833  */
    /* JADX WARN: Removed duplicated region for block: B:880:0x089c  */
    /* JADX WARN: Removed duplicated region for block: B:899:0x08d0  */
    /* JADX WARN: Removed duplicated region for block: B:900:0x08d4  */
    /* JADX WARN: Removed duplicated region for block: B:903:0x08ed  */
    /* JADX WARN: Removed duplicated region for block: B:920:0x0924  */
    /* JADX WARN: Removed duplicated region for block: B:924:0x0957  */
    /* JADX WARN: Removed duplicated region for block: B:930:0x0974 A[LOOP:5: B:928:0x096e->B:930:0x0974, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:931:0x097e  */
    /* JADX WARN: Removed duplicated region for block: B:937:0x09ae  */
    /* JADX WARN: Removed duplicated region for block: B:978:0x0b0c  */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v18, types: [X.QiW, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v19, types: [X.QiW, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v21, types: [X.3mZ, java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        BTR btr;
        String str;
        int size;
        CallInfo callInfo;
        String string;
        int i;
        EnumC51293Opg enumC51293Opg;
        String str2;
        EnumC52275Pjh enumC52275Pjh;
        DisconnectIntent disconnectIntent;
        EnumC51305Oq1 enumC51305Oq1;
        String str3;
        EnumC51294Oph enumC51294OphA01;
        C51283OpI c51283OpI;
        AbstractC51181Om7 abstractC51181Om7A01;
        C40811JTm c40811JTm;
        ServerGeneratedVideoConfigurationsModel serverGeneratedVideoConfigurationsModel;
        EnumC52267PjZ enumC52267PjZ;
        String str4;
        int iOrdinal;
        C52078PVa c52078PVaA02;
        Iterator it;
        ServerGeneratedVideoConfiguration serverGeneratedVideoConfiguration;
        ArrayList arrayList;
        Iterator it2;
        CallParticipant callParticipant;
        CallParticipant callParticipant2;
        ParticipantMediaState participantMediaState;
        ArrayList arrayList2;
        Object next;
        CallParticipant callParticipant3;
        ArrayList arrayList3;
        BTR btr2;
        Object obj2;
        CallInfo callInfo2;
        C40811JTm c40811JTm2;
        String str5;
        String str6;
        EnumC51301Ops enumC51301Ops;
        C51303Opu c51303OpuNewBuilder;
        String str7;
        CallContext callContext;
        String str8;
        State state;
        QJ6 qj6;
        Connection connection;
        C53919Qis c53919QisOnReceivedWithInterrupt;
        C52408Pmo c52408PmoA03;
        C54038Qmm c54038Qmm;
        Object obj3;
        Function1 function1;
        StringBuilder sbA0k;
        String str9;
        C06E c06e;
        QNN qnn;
        C06E c06e2;
        QNN qnn2;
        Object next2;
        switch (this.f3084$t) {
            case 0:
                C51289OpW c51289OpW = (C51289OpW) obj;
                C24750yX.A0G(c51289OpW, 0);
                WarpMessengerCallEngine warpMessengerCallEngine = (WarpMessengerCallEngine) this.receiver;
                C51289OpW c51289OpW2 = warpMessengerCallEngine.A02;
                String str10 = (c51289OpW2 == null || (state = c51289OpW2.A06) == null) ? null : state.localCallId;
                State state2 = c51289OpW.A06;
                if (!C24750yX.areEqual(str10, state2.localCallId)) {
                    if (str10 != null) {
                        PTX ptxNewBuilder = CallCoreActions$RemoveCallFromList.newBuilder();
                        ((CallCoreActions$RemoveCallFromList) AbstractC51198OmT.A00(ptxNewBuilder)).callId_ = str10;
                        warpMessengerCallEngine.dispatchBlocking(AbstractC51319OqP.A01.A01(ptxNewBuilder.A01()));
                        warpMessengerCallEngine.A0H.unlinkRemoteId(str10);
                    }
                    String str11 = state2.localCallId;
                    if (str11 != null) {
                        CallModel callModel = c51289OpW.A02;
                        String strA00 = (callModel == null || callModel.initialDirection != 1) ? AbstractC36434HSp.A00(80) : "INCOMING";
                        IHeraHostEventLogger iHeraHostEventLogger = warpMessengerCallEngine.A0H;
                        LogModel logModel = c51289OpW.A05;
                        iHeraHostEventLogger.handleCallInstanceAdded(str11, logModel != null ? logModel.callTrigger : null, strA00);
                        if (callModel != null) {
                            int i2 = callModel.initialDirection;
                            if (i2 == 1) {
                                iHeraHostEventLogger.handleNotifyClientsStartMessage(null, str11, null);
                            } else if (i2 == 0) {
                                if (C24750yX.areEqual((logModel == null || (str8 = logModel.callTrigger) == null) ? null : AbstractC93754aD.A0t(str8), "STELLA_CALL")) {
                                    iHeraHostEventLogger.handleUserInitiatedCallFromAssistant(logModel != null ? logModel.callTrigger : null, str11, null);
                                } else {
                                    iHeraHostEventLogger.handleUserInitiatedCallFromUi(logModel != null ? logModel.callTrigger : null, str11, null);
                                }
                            }
                        }
                        RsysBridge rsysBridge = warpMessengerCallEngine.A0G;
                        WarpMessengerCallEngine.A05(warpMessengerCallEngine, rsysBridge.A06());
                        WarpMessengerCallEngine.A04(warpMessengerCallEngine, AbstractC08530Ft.A00(rsysBridge.A01, "android.permission.RECORD_AUDIO") == 0);
                        if (!C24750yX.areEqual(logModel != null ? logModel.callTrigger : null, "HERA_WRIST")) {
                            boolean z = c51289OpW.A07;
                            iHeraHostEventLogger.setCallTypeVideo(str11, z);
                            C51302Opt c51302OptNewBuilder = CallIntent.newBuilder();
                            String str12 = state2.selfUserId;
                            c51302OptNewBuilder.A02();
                            CallIntent callIntent = (CallIntent) c51302OptNewBuilder.A00;
                            str12.getClass();
                            callIntent.selfId_ = str12;
                            if (logModel == null || (str6 = logModel.callTrigger) == null) {
                                str6 = "NON_ENGINE";
                            }
                            c51302OptNewBuilder.A02();
                            ((CallIntent) c51302OptNewBuilder.A00).trigger_ = str6;
                            c51302OptNewBuilder.A02();
                            ((CallIntent) c51302OptNewBuilder.A00).startWithVideo_ = z;
                            if (callModel != null && (callContext = callModel.callContext) != null && callContext.roomType == 0) {
                                CallingAppContext callingAppContextCreateFromMcfType = CallingAppContext.createFromMcfType(callContext.appContext);
                                C24750yX.A0C(callingAppContextCreateFromMcfType);
                                boolean zContains = AbstractC16250gj.A1H(2, 4).contains(Integer.valueOf(callingAppContextCreateFromMcfType.threadType));
                                c51302OptNewBuilder.A02();
                                ((CallIntent) c51302OptNewBuilder.A00).isGroup_ = zContains;
                                boolean zContains2 = AbstractC16250gj.A1H(3, 4).contains(Integer.valueOf(callingAppContextCreateFromMcfType.threadType));
                                c51302OptNewBuilder.A02();
                                ((CallIntent) c51302OptNewBuilder.A00).useEncryption_ = zContains2;
                            }
                            CallIntent callIntent2 = (CallIntent) c51302OptNewBuilder.A01();
                            if (callModel != null) {
                                int i3 = callModel.initialDirection;
                                if (Integer.valueOf(i3) == null) {
                                    enumC51301Ops = EnumC51301Ops.CALL_ROLE_UNSPECIFIED;
                                    c51303OpuNewBuilder = Call.newBuilder();
                                    EnumC51299Opq enumC51299Opq = EnumC51299Opq.CALL_SERVICE_MESSENGER;
                                    c51303OpuNewBuilder.A02();
                                    ((Call) c51303OpuNewBuilder.A00).service_ = enumC51299Opq.getNumber();
                                    c51303OpuNewBuilder.A02();
                                    ((Call) c51303OpuNewBuilder.A00).id_ = str11;
                                    int i4 = QWF.A01.A00.nodeId;
                                    c51303OpuNewBuilder.A02();
                                    Call call = (Call) c51303OpuNewBuilder.A00;
                                    call.bitField0_ |= 4;
                                    call.hostDeviceId_ = i4;
                                    c51303OpuNewBuilder.A02();
                                    ((Call) c51303OpuNewBuilder.A00).role_ = enumC51301Ops.getNumber();
                                    c51303OpuNewBuilder.A02();
                                    Call call2 = (Call) c51303OpuNewBuilder.A00;
                                    callIntent2.getClass();
                                    call2.intent_ = callIntent2;
                                    EnumC51300Opr enumC51300Opr = EnumC51300Opr.CALL_STATE_PRE;
                                    c51303OpuNewBuilder.A02();
                                    ((Call) c51303OpuNewBuilder.A00).state_ = enumC51300Opr.getNumber();
                                    if (callModel != null && (str7 = callModel.sharedCallId) != null && !AbstractC18130li.A0Q(str7)) {
                                        c51303OpuNewBuilder.A02();
                                        Call call3 = (Call) c51303OpuNewBuilder.A00;
                                        call3.bitField0_ |= 1;
                                        call3.remoteId_ = str7;
                                        iHeraHostEventLogger.linkCallIdWithRemoteId(str11, str7);
                                    }
                                    C51304Opy c51304OpyNewBuilder = CallCoreActions$AddCallToList.newBuilder();
                                    Call call4 = (Call) c51303OpuNewBuilder.A01();
                                    c51304OpyNewBuilder.A02();
                                    CallCoreActions$AddCallToList callCoreActions$AddCallToList = (CallCoreActions$AddCallToList) c51304OpyNewBuilder.A00;
                                    call4.getClass();
                                    callCoreActions$AddCallToList.call_ = call4;
                                    warpMessengerCallEngine.dispatchBlocking(AbstractC51319OqP.A00.A01(c51304OpyNewBuilder.A01()));
                                } else {
                                    if (i3 == 0) {
                                        enumC51301Ops = EnumC51301Ops.CALL_ROLE_CALLER;
                                    } else if (i3 == 1) {
                                        enumC51301Ops = EnumC51301Ops.CALL_ROLE_CALLEE;
                                    }
                                    c51303OpuNewBuilder = Call.newBuilder();
                                    EnumC51299Opq enumC51299Opq2 = EnumC51299Opq.CALL_SERVICE_MESSENGER;
                                    c51303OpuNewBuilder.A02();
                                    ((Call) c51303OpuNewBuilder.A00).service_ = enumC51299Opq2.getNumber();
                                    c51303OpuNewBuilder.A02();
                                    ((Call) c51303OpuNewBuilder.A00).id_ = str11;
                                    int i42 = QWF.A01.A00.nodeId;
                                    c51303OpuNewBuilder.A02();
                                    Call call5 = (Call) c51303OpuNewBuilder.A00;
                                    call5.bitField0_ |= 4;
                                    call5.hostDeviceId_ = i42;
                                    c51303OpuNewBuilder.A02();
                                    ((Call) c51303OpuNewBuilder.A00).role_ = enumC51301Ops.getNumber();
                                    c51303OpuNewBuilder.A02();
                                    Call call22 = (Call) c51303OpuNewBuilder.A00;
                                    callIntent2.getClass();
                                    call22.intent_ = callIntent2;
                                    EnumC51300Opr enumC51300Opr2 = EnumC51300Opr.CALL_STATE_PRE;
                                    c51303OpuNewBuilder.A02();
                                    ((Call) c51303OpuNewBuilder.A00).state_ = enumC51300Opr2.getNumber();
                                    if (callModel != null) {
                                        c51303OpuNewBuilder.A02();
                                        Call call32 = (Call) c51303OpuNewBuilder.A00;
                                        call32.bitField0_ |= 1;
                                        call32.remoteId_ = str7;
                                        iHeraHostEventLogger.linkCallIdWithRemoteId(str11, str7);
                                    }
                                    C51304Opy c51304OpyNewBuilder2 = CallCoreActions$AddCallToList.newBuilder();
                                    Call call42 = (Call) c51303OpuNewBuilder.A01();
                                    c51304OpyNewBuilder2.A02();
                                    CallCoreActions$AddCallToList callCoreActions$AddCallToList2 = (CallCoreActions$AddCallToList) c51304OpyNewBuilder2.A00;
                                    call42.getClass();
                                    callCoreActions$AddCallToList2.call_ = call42;
                                    warpMessengerCallEngine.dispatchBlocking(AbstractC51319OqP.A00.A01(c51304OpyNewBuilder2.A01()));
                                }
                            }
                            return C0Es.A00;
                        }
                        if (((MobileConfigUnsafeContext) C4e7.A00()).Ac4(36320949287863286L) && (c40811JTm2 = warpMessengerCallEngine.A0F) != null && c40811JTm2.A03 && (str5 = state2.localCallId) != null) {
                            InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) C8S7.A01.invoke(str5);
                            if (interfaceC186928qq != null) {
                                InterfaceC881448s interfaceC881448s = CodecavatarstatesyncApi.CONVERTER;
                                C24750yX.A0D(interfaceC881448s);
                                CodecavatarstatesyncApi codecavatarstatesyncApi = (CodecavatarstatesyncApi) interfaceC186928qq.AZE(interfaceC881448s);
                                if (codecavatarstatesyncApi != null) {
                                    C18960nH.A0E("WarpMessengerCallEngine", AbstractC10760Rg.A0Z("codecAvatarApi initializeCodecAvatar w/ callId: ", str5));
                                    codecavatarstatesyncApi.initializeCodecAvatar(new CodecAvatarModelConfigurationModel(c40811JTm2.A02, c40811JTm2.A01, true));
                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                    PVZ pvzNewBuilder = CodecAvatarActions$SetCodecAvatarAvailable.newBuilder();
                                    ((CodecAvatarActions$SetCodecAvatarAvailable) AbstractC51198OmT.A00(pvzNewBuilder)).arbitraryCallId_ = str5;
                                    ((CodecAvatarActions$SetCodecAvatarAvailable) AbstractC51198OmT.A00(pvzNewBuilder)).codecAvatarAvailable_ = true;
                                    arrayListA0t.add(QDS.A00.A01(pvzNewBuilder.A01()));
                                    arrayListA0t.add(QDS.A01.A01(A02(str5, true).A01()));
                                    Iterator it3 = arrayListA0t.iterator();
                                    while (it3.hasNext()) {
                                        warpMessengerCallEngine.dispatchBlocking((Any) it3.next());
                                    }
                                    C51226One c51226One = warpMessengerCallEngine.A0U;
                                    boolean zA1X = C18N.A1X(C4e7.A00(), 36320949288584192L);
                                    FeatureCodecAvatar featureCodecAvatar = c51226One.A00;
                                    if (featureCodecAvatar != null) {
                                        featureCodecAvatar.setAutoDeviceStateControlEnabled(zA1X);
                                    }
                                } else {
                                    C18960nH.A0E("WarpMessengerCallEngine", "codecAvatarApi is null when invoking setCodecAvatarOn");
                                }
                            }
                            return C0Es.A00;
                        }
                    }
                    warpMessengerCallEngine.A04 = EnumC51305Oq1.AUDIO_STREAM_STATE_UNSPECIFIED;
                    warpMessengerCallEngine.A01 = EnumC51294Oph.VIDEO_STREAM_STATE_UNSPECIFIED;
                    warpMessengerCallEngine.A06 = VideoCallState.DEFAULT_INSTANCE;
                    warpMessengerCallEngine.A05 = EnumC52267PjZ.CODEC_AVATAR_STREAM_STATE_UNSPECIFIED;
                }
                if (state2.localCallId != null) {
                    C51283OpI c51283OpI2 = new C51283OpI(warpMessengerCallEngine, 1);
                    C51283OpI c51283OpI3 = new C51283OpI(warpMessengerCallEngine, 2);
                    boolean z2 = warpMessengerCallEngine.A0K.includeProfilePicture;
                    C51290Opc c51290OpcNewBuilder = ThreadInfo.newBuilder();
                    CallModel callModel2 = c51289OpW.A02;
                    if ((callModel2 != null && (callInfo2 = callModel2.callInfo) != null && (str = callInfo2.name) != null) || ((btr = c51289OpW.A00) != null && (str = btr.A01) != null)) {
                        ThreadInfo threadInfo = (ThreadInfo) AbstractC51198OmT.A00(c51290OpcNewBuilder);
                        threadInfo.bitField0_ |= 16;
                        threadInfo.name_ = str;
                    }
                    if (callModel2 == null) {
                        size = 0;
                        Participant participantA00 = null;
                        if (size > 1 || (btr2 = c51289OpW.A00) == null || (obj2 = btr2.A00) == null) {
                            if (z2 && callModel2 != null && (callInfo = callModel2.callInfo) != null && (string = callInfo.threadPhotoURL) != null) {
                            }
                            ThreadInfo threadInfo2 = (ThreadInfo) c51290OpcNewBuilder.A01();
                            List<CallParticipant> listA0m = (callModel2 == null || (arrayList3 = callModel2.remoteParticipants) == null) ? C17700kr.A00 : AbstractC12100Xa.A0m(arrayList3);
                            ArrayList arrayList4 = new ArrayList(AnonymousClass177.A1Q(listA0m, 10));
                            for (CallParticipant callParticipant4 : listA0m) {
                                if (callParticipant4 == null) {
                                    C24750yX.A0F(callParticipant4);
                                }
                                arrayList4.add(A00(callParticipant4, false, z2));
                            }
                            if (callModel2 != null && (callParticipant3 = callModel2.selfParticipant) != null) {
                                participantA00 = A00(callParticipant3, true, z2);
                            }
                            ArrayList arrayListA0f = AbstractC12100Xa.A0f(participantA00, arrayList4);
                            i = state2.callState;
                            if (i == 1) {
                                enumC51293Opg = EnumC51293Opg.IN_CALL_STATE_CONTACTING;
                                C51295Opi c51295OpiNewBuilder = CallCoreActions$CallDelta.newBuilder();
                                str2 = state2.localCallId;
                                if (str2 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                c51295OpiNewBuilder.A02();
                                ((CallCoreActions$CallDelta) c51295OpiNewBuilder.A00).id_ = str2;
                                c51295OpiNewBuilder.A02();
                                CallCoreActions$CallDelta callCoreActions$CallDelta = (CallCoreActions$CallDelta) c51295OpiNewBuilder.A00;
                                threadInfo2.getClass();
                                callCoreActions$CallDelta.threadInfo_ = threadInfo2;
                                callCoreActions$CallDelta.bitField0_ |= 2;
                                c51295OpiNewBuilder.A02();
                                ((CallCoreActions$CallDelta) c51295OpiNewBuilder.A00).hasParticipants_ = true;
                                HashSet hashSetA0h = AbstractC12100Xa.A0h(AbstractC12100Xa.A0j(arrayListA0f));
                                c51295OpiNewBuilder.A02();
                                CallCoreActions$CallDelta callCoreActions$CallDelta2 = (CallCoreActions$CallDelta) c51295OpiNewBuilder.A00;
                                InterfaceC56206RyA interfaceC56206RyABkp = callCoreActions$CallDelta2.participants_;
                                if (!((AbstractC51190OmI) interfaceC56206RyABkp).A00) {
                                    int size2 = interfaceC56206RyABkp.size();
                                    int i5 = size2 * 2;
                                    if (size2 == 0) {
                                        i5 = 10;
                                    }
                                    interfaceC56206RyABkp = interfaceC56206RyABkp.Bkp(i5);
                                    callCoreActions$CallDelta2.participants_ = interfaceC56206RyABkp;
                                }
                                AbstractC51238Oo2.A03(hashSetA0h, interfaceC56206RyABkp);
                                c51295OpiNewBuilder.A02();
                                CallCoreActions$CallDelta callCoreActions$CallDelta3 = (CallCoreActions$CallDelta) c51295OpiNewBuilder.A00;
                                callCoreActions$CallDelta3.inCallState_ = enumC51293Opg.getNumber();
                                callCoreActions$CallDelta3.bitField0_ |= 8;
                                EndedModel endedModel = c51289OpW.A04;
                                if (endedModel == null) {
                                    disconnectIntent = DisconnectIntent.DEFAULT_INSTANCE;
                                    C24750yX.A0C(disconnectIntent);
                                } else {
                                    int i6 = endedModel.reason;
                                    if (i6 == 0) {
                                        if (!endedModel.remoteEnded) {
                                            enumC52275Pjh = EnumC52275Pjh.DISCONNECT_REASON_REJECTED;
                                        } else if (callModel2 == null || callModel2.initialDirection != 1) {
                                            enumC52275Pjh = EnumC52275Pjh.DISCONNECT_REASON_PEER_REJECTED;
                                        }
                                        C52029PTd c52029PTdNewBuilder = DisconnectIntent.newBuilder();
                                        ((DisconnectIntent) AbstractC51198OmT.A00(c52029PTdNewBuilder)).reason_ = enumC52275Pjh.getNumber();
                                        String str13 = endedModel.subReason;
                                        DisconnectIntent disconnectIntent2 = (DisconnectIntent) AbstractC51198OmT.A00(c52029PTdNewBuilder);
                                        str13.getClass();
                                        disconnectIntent2.bitField0_ |= 1;
                                        disconnectIntent2.subReason_ = str13;
                                        disconnectIntent = (DisconnectIntent) c52029PTdNewBuilder.A01();
                                    } else if (i6 != 1) {
                                        enumC52275Pjh = i6 != 2 ? i6 != 3 ? i6 != 4 ? i6 != 5 ? i6 != 7 ? EnumC52275Pjh.DISCONNECT_REASON_ERROR : EnumC52275Pjh.DISCONNECT_REASON_DROPPED : EnumC52275Pjh.DISCONNECT_REASON_TRANSFERRED : EnumC52275Pjh.DISCONNECT_REASON_MISSED : EnumC52275Pjh.DISCONNECT_REASON_NO_ANSWER : EnumC52275Pjh.DISCONNECT_REASON_BUSY;
                                        C52029PTd c52029PTdNewBuilder2 = DisconnectIntent.newBuilder();
                                        ((DisconnectIntent) AbstractC51198OmT.A00(c52029PTdNewBuilder2)).reason_ = enumC52275Pjh.getNumber();
                                        String str132 = endedModel.subReason;
                                        DisconnectIntent disconnectIntent22 = (DisconnectIntent) AbstractC51198OmT.A00(c52029PTdNewBuilder2);
                                        str132.getClass();
                                        disconnectIntent22.bitField0_ |= 1;
                                        disconnectIntent22.subReason_ = str132;
                                        disconnectIntent = (DisconnectIntent) c52029PTdNewBuilder2.A01();
                                    } else {
                                        if (!endedModel.remoteEnded) {
                                            enumC52275Pjh = EnumC52275Pjh.DISCONNECT_REASON_LOCAL;
                                        } else if (endedModel.wasConnected) {
                                            enumC52275Pjh = EnumC52275Pjh.DISCONNECT_REASON_REMOTE;
                                        }
                                        C52029PTd c52029PTdNewBuilder22 = DisconnectIntent.newBuilder();
                                        ((DisconnectIntent) AbstractC51198OmT.A00(c52029PTdNewBuilder22)).reason_ = enumC52275Pjh.getNumber();
                                        String str1322 = endedModel.subReason;
                                        DisconnectIntent disconnectIntent222 = (DisconnectIntent) AbstractC51198OmT.A00(c52029PTdNewBuilder22);
                                        str1322.getClass();
                                        disconnectIntent222.bitField0_ |= 1;
                                        disconnectIntent222.subReason_ = str1322;
                                        disconnectIntent = (DisconnectIntent) c52029PTdNewBuilder22.A01();
                                    }
                                }
                                c51295OpiNewBuilder.A02();
                                CallCoreActions$CallDelta callCoreActions$CallDelta4 = (CallCoreActions$CallDelta) c51295OpiNewBuilder.A00;
                                disconnectIntent.getClass();
                                callCoreActions$CallDelta4.disconnectState_ = disconnectIntent;
                                callCoreActions$CallDelta4.bitField0_ |= 64;
                                if (callModel2 != null) {
                                    String str14 = callModel2.sharedCallId;
                                    if (str14 != null && !AbstractC18130li.A0Q(str14)) {
                                        c51295OpiNewBuilder.A02();
                                        CallCoreActions$CallDelta callCoreActions$CallDelta5 = (CallCoreActions$CallDelta) c51295OpiNewBuilder.A00;
                                        callCoreActions$CallDelta5.bitField0_ |= 1;
                                        callCoreActions$CallDelta5.remoteId_ = str14;
                                    }
                                    boolean z3 = callModel2.inviteRequestedVideo;
                                    c51295OpiNewBuilder.A02();
                                    CallCoreActions$CallDelta callCoreActions$CallDelta6 = (CallCoreActions$CallDelta) c51295OpiNewBuilder.A00;
                                    callCoreActions$CallDelta6.bitField0_ |= 128;
                                    callCoreActions$CallDelta6.startWithVideo_ = z3;
                                }
                                AbstractC51181Om7 abstractC51181Om7A012 = c51295OpiNewBuilder.A01();
                                ECa eCa = new ECa(warpMessengerCallEngine, 1);
                                if (!C24750yX.areEqual(c51283OpI2.invoke(), abstractC51181Om7A012)) {
                                    c51283OpI3.A02(abstractC51181Om7A012);
                                    eCa.invoke(abstractC51181Om7A012);
                                }
                                if (callModel2 == null || (callParticipant2 = callModel2.selfParticipant) == null || (participantMediaState = callParticipant2.mediaState) == null || (arrayList2 = participantMediaState.audioStreams) == null) {
                                    AudioModel audioModel = c51289OpW.A01;
                                    enumC51305Oq1 = (audioModel == null || !audioModel.micOnDesired) ? EnumC51305Oq1.AUDIO_STREAM_STATE_DISABLED : EnumC51305Oq1.AUDIO_STREAM_STATE_ENABLED;
                                    if (warpMessengerCallEngine.A04 != enumC51305Oq1) {
                                        if (enumC51305Oq1 == EnumC51305Oq1.AUDIO_STREAM_STATE_ENABLED) {
                                            RsysBridge rsysBridge2 = warpMessengerCallEngine.A0G;
                                            if (AbstractC08530Ft.A00(rsysBridge2.A01, "android.permission.RECORD_AUDIO") == 0 && !warpMessengerCallEngine.A09) {
                                                WarpMessengerCallEngine.A04(warpMessengerCallEngine, rsysBridge2.A06());
                                            }
                                        }
                                        C51306Oq2 c51306Oq2NewBuilder = AudioActions$UpdateDefaultAudioStreamState.newBuilder();
                                        String str15 = state2.localCallId;
                                        c51306Oq2NewBuilder.A02();
                                        AudioActions$UpdateDefaultAudioStreamState audioActions$UpdateDefaultAudioStreamState = (AudioActions$UpdateDefaultAudioStreamState) c51306Oq2NewBuilder.A00;
                                        str15.getClass();
                                        audioActions$UpdateDefaultAudioStreamState.callId_ = str15;
                                        c51306Oq2NewBuilder.A02();
                                        ((AudioActions$UpdateDefaultAudioStreamState) c51306Oq2NewBuilder.A00).state_ = enumC51305Oq1.getNumber();
                                        warpMessengerCallEngine.dispatchBlocking(AbstractC51320OqV.A00.A01(c51306Oq2NewBuilder.A01()));
                                        warpMessengerCallEngine.A04 = enumC51305Oq1;
                                    }
                                    str3 = warpMessengerCallEngine.A07;
                                    if (str3 != null) {
                                        ((ENT) warpMessengerCallEngine.A0G.A0J.getValue()).A00(str3);
                                    }
                                    enumC51294OphA01 = (callModel2 != null || (callParticipant = callModel2.selfParticipant) == null) ? EnumC51294Oph.VIDEO_STREAM_STATE_UNSPECIFIED : A01(callParticipant);
                                    String str16 = state2.localCallId;
                                    if (warpMessengerCallEngine.A01 != enumC51294OphA01) {
                                        PVX pvxNewBuilder = CameraActions$UpdateCameraState.newBuilder();
                                        CameraActions$UpdateCameraState cameraActions$UpdateCameraState = (CameraActions$UpdateCameraState) AbstractC51198OmT.A00(pvxNewBuilder);
                                        str16.getClass();
                                        cameraActions$UpdateCameraState.arbitraryCallId_ = str16;
                                        CameraActions$UpdateCameraState cameraActions$UpdateCameraState2 = (CameraActions$UpdateCameraState) AbstractC51198OmT.A00(pvxNewBuilder);
                                        cameraActions$UpdateCameraState2.state_ = enumC51294OphA01.getNumber();
                                        cameraActions$UpdateCameraState2.bitField0_ |= 1;
                                        warpMessengerCallEngine.dispatchBlocking(AbstractC53362QDu.A03.A01(pvxNewBuilder.A01()));
                                        EnumC51294Oph enumC51294Oph = warpMessengerCallEngine.A01;
                                        C24750yX.A0G(enumC51294Oph, 0);
                                        EnumC51294Oph enumC51294Oph2 = EnumC51294Oph.VIDEO_STREAM_STATE_UNSPECIFIED;
                                        if (enumC51294Oph != enumC51294Oph2) {
                                            boolean z4 = enumC51294Oph != EnumC51294Oph.VIDEO_STREAM_STATE_DISABLED;
                                            if (enumC51294OphA01 != enumC51294Oph2) {
                                                boolean z5 = enumC51294OphA01 != EnumC51294Oph.VIDEO_STREAM_STATE_DISABLED;
                                                if (z4 != z5) {
                                                    warpMessengerCallEngine.A0G.A03();
                                                }
                                                warpMessengerCallEngine.A01 = enumC51294OphA01;
                                            }
                                        }
                                    }
                                    String str17 = state2.localCallId;
                                    c51283OpI = new C51283OpI(warpMessengerCallEngine, 3);
                                    C51283OpI c51283OpI4 = new C51283OpI(warpMessengerCallEngine, 4);
                                    C51296Opj c51296OpjNewBuilder = VideoCallState.newBuilder();
                                    if (callModel2 != null && (arrayList = callModel2.remoteParticipants) != null) {
                                        it2 = arrayList.iterator();
                                        while (it2.hasNext()) {
                                            CallParticipant callParticipant5 = (CallParticipant) it2.next();
                                            C51297Opk c51297OpkNewBuilder = VideoCallParticipantState.newBuilder();
                                            String str18 = callParticipant5.userId;
                                            c51297OpkNewBuilder.A02();
                                            VideoCallParticipantState videoCallParticipantState = (VideoCallParticipantState) c51297OpkNewBuilder.A00;
                                            str18.getClass();
                                            videoCallParticipantState.participantId_ = str18;
                                            EnumC51294Oph enumC51294OphA012 = A01(callParticipant5);
                                            c51297OpkNewBuilder.A02();
                                            ((VideoCallParticipantState) c51297OpkNewBuilder.A00).videoState_ = enumC51294OphA012.getNumber();
                                            c51296OpjNewBuilder.A02();
                                            VideoCallState videoCallState = (VideoCallState) c51296OpjNewBuilder.A00;
                                            AbstractC51181Om7 abstractC51181Om7A013 = c51297OpkNewBuilder.A01();
                                            InterfaceC56206RyA interfaceC56206RyABkp2 = videoCallState.participantStates_;
                                            if (!((AbstractC51190OmI) interfaceC56206RyABkp2).A00) {
                                                int size3 = interfaceC56206RyABkp2.size();
                                                int i7 = size3 * 2;
                                                if (size3 == 0) {
                                                    i7 = 10;
                                                }
                                                interfaceC56206RyABkp2 = interfaceC56206RyABkp2.Bkp(i7);
                                                videoCallState.participantStates_ = interfaceC56206RyABkp2;
                                            }
                                            interfaceC56206RyABkp2.add(abstractC51181Om7A013);
                                        }
                                    }
                                    abstractC51181Om7A01 = c51296OpjNewBuilder.A01();
                                    C22481AmL c22481AmL = new C22481AmL(str17, warpMessengerCallEngine, 31);
                                    if (!C24750yX.areEqual(c51283OpI.invoke(), abstractC51181Om7A01)) {
                                        c51283OpI4.A02(abstractC51181Om7A01);
                                        c22481AmL.invoke(abstractC51181Om7A01);
                                    }
                                    if (((MobileConfigUnsafeContext) C4e7.A00()).Ac4(36320949287863286L) && (c40811JTm = warpMessengerCallEngine.A0F) != null && c40811JTm.A03) {
                                        serverGeneratedVideoConfigurationsModel = c51289OpW.A03;
                                        if (serverGeneratedVideoConfigurationsModel != null || (serverGeneratedVideoConfiguration = serverGeneratedVideoConfigurationsModel.selfParticipant) == null) {
                                            enumC52267PjZ = EnumC52267PjZ.CODEC_AVATAR_STREAM_STATE_UNSPECIFIED;
                                            if (enumC52267PjZ != warpMessengerCallEngine.A05 && (str4 = state2.localCallId) != null) {
                                                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                                C52080PVc c52080PVcNewBuilder = CodecAvatarActions$UpdateCodecAvatarStreamState.newBuilder();
                                                ((CodecAvatarActions$UpdateCodecAvatarStreamState) AbstractC51198OmT.A00(c52080PVcNewBuilder)).arbitraryCallId_ = str4;
                                                ((CodecAvatarActions$UpdateCodecAvatarStreamState) AbstractC51198OmT.A00(c52080PVcNewBuilder)).state_ = enumC52267PjZ.getNumber();
                                                arrayListA0t2.add(QDS.A03.A01(c52080PVcNewBuilder.A01()));
                                                iOrdinal = enumC52267PjZ.ordinal();
                                                if (iOrdinal == 2) {
                                                    if (iOrdinal == 1) {
                                                        c52078PVaA02 = A02(str4, false);
                                                    }
                                                    it = arrayListA0t2.iterator();
                                                    while (it.hasNext()) {
                                                        warpMessengerCallEngine.dispatchBlocking((Any) it.next());
                                                    }
                                                    warpMessengerCallEngine.A05 = enumC52267PjZ;
                                                } else {
                                                    String str19 = c40811JTm.A00;
                                                    if (str19 != null) {
                                                        C52079PVb c52079PVbNewBuilder = CodecAvatarActions$SetCodecAvatarPreviewVideoUri.newBuilder();
                                                        ((CodecAvatarActions$SetCodecAvatarPreviewVideoUri) AbstractC51198OmT.A00(c52079PVbNewBuilder)).arbitraryCallId_ = str4;
                                                        ((CodecAvatarActions$SetCodecAvatarPreviewVideoUri) AbstractC51198OmT.A00(c52079PVbNewBuilder)).codecAvatarPreviewVideoUri_ = str19;
                                                        arrayListA0t2.add(QDS.A02.A01(c52079PVbNewBuilder.A01()));
                                                    }
                                                    c52078PVaA02 = A02(str4, true);
                                                }
                                                arrayListA0t2.add(QDS.A01.A01(c52078PVaA02.A01()));
                                                it = arrayListA0t2.iterator();
                                                while (it.hasNext()) {
                                                }
                                                warpMessengerCallEngine.A05 = enumC52267PjZ;
                                            }
                                        } else {
                                            int i8 = serverGeneratedVideoConfiguration.codecAvatarModeState;
                                            if (Integer.valueOf(i8) != null) {
                                                if (i8 == 2) {
                                                    enumC52267PjZ = EnumC52267PjZ.CODEC_AVATAR_STREAM_STATE_ENABLED;
                                                } else if (i8 == 0) {
                                                    enumC52267PjZ = EnumC52267PjZ.CODEC_AVATAR_STREAM_STATE_DISABLED;
                                                }
                                                if (enumC52267PjZ != warpMessengerCallEngine.A05) {
                                                    ArrayList arrayListA0t22 = AnonymousClass001.A0t();
                                                    C52080PVc c52080PVcNewBuilder2 = CodecAvatarActions$UpdateCodecAvatarStreamState.newBuilder();
                                                    ((CodecAvatarActions$UpdateCodecAvatarStreamState) AbstractC51198OmT.A00(c52080PVcNewBuilder2)).arbitraryCallId_ = str4;
                                                    ((CodecAvatarActions$UpdateCodecAvatarStreamState) AbstractC51198OmT.A00(c52080PVcNewBuilder2)).state_ = enumC52267PjZ.getNumber();
                                                    arrayListA0t22.add(QDS.A03.A01(c52080PVcNewBuilder2.A01()));
                                                    iOrdinal = enumC52267PjZ.ordinal();
                                                    if (iOrdinal == 2) {
                                                    }
                                                    arrayListA0t22.add(QDS.A01.A01(c52078PVaA02.A01()));
                                                    it = arrayListA0t22.iterator();
                                                    while (it.hasNext()) {
                                                    }
                                                    warpMessengerCallEngine.A05 = enumC52267PjZ;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    Iterator it4 = arrayList2.iterator();
                                    while (true) {
                                        if (it4.hasNext()) {
                                            next = it4.next();
                                            if (((AudioStream) next).type == 1) {
                                            }
                                        } else {
                                            next = null;
                                        }
                                    }
                                    AudioStream audioStream = (AudioStream) next;
                                    if (audioStream != null && audioStream.streamId != null) {
                                        int i9 = audioStream.streamState;
                                        if (i9 == 0) {
                                            enumC51305Oq1 = EnumC51305Oq1.AUDIO_STREAM_STATE_DISABLING;
                                        } else if (i9 != 1) {
                                            if (i9 == 2) {
                                                enumC51305Oq1 = EnumC51305Oq1.AUDIO_STREAM_STATE_ENABLING;
                                            } else if (i9 != 3) {
                                                enumC51305Oq1 = EnumC51305Oq1.AUDIO_STREAM_STATE_UNSPECIFIED;
                                            }
                                        }
                                    }
                                    if (warpMessengerCallEngine.A04 != enumC51305Oq1) {
                                    }
                                    str3 = warpMessengerCallEngine.A07;
                                    if (str3 != null) {
                                    }
                                    if (callModel2 != null) {
                                        String str162 = state2.localCallId;
                                        if (warpMessengerCallEngine.A01 != enumC51294OphA01) {
                                        }
                                        String str172 = state2.localCallId;
                                        c51283OpI = new C51283OpI(warpMessengerCallEngine, 3);
                                        C51283OpI c51283OpI42 = new C51283OpI(warpMessengerCallEngine, 4);
                                        C51296Opj c51296OpjNewBuilder2 = VideoCallState.newBuilder();
                                        if (callModel2 != null) {
                                            it2 = arrayList.iterator();
                                            while (it2.hasNext()) {
                                            }
                                        }
                                        abstractC51181Om7A01 = c51296OpjNewBuilder2.A01();
                                        C22481AmL c22481AmL2 = new C22481AmL(str172, warpMessengerCallEngine, 31);
                                        if (!C24750yX.areEqual(c51283OpI.invoke(), abstractC51181Om7A01)) {
                                        }
                                        if (((MobileConfigUnsafeContext) C4e7.A00()).Ac4(36320949287863286L)) {
                                            serverGeneratedVideoConfigurationsModel = c51289OpW.A03;
                                            if (serverGeneratedVideoConfigurationsModel != null) {
                                                enumC52267PjZ = EnumC52267PjZ.CODEC_AVATAR_STREAM_STATE_UNSPECIFIED;
                                                if (enumC52267PjZ != warpMessengerCallEngine.A05) {
                                                }
                                            }
                                        }
                                    }
                                }
                            } else if (i != 2) {
                                enumC51293Opg = i != 3 ? i == 4 ? EnumC51293Opg.IN_CALL_STATE_ENDED : EnumC51293Opg.IN_CALL_STATE_UNKNOWN : EnumC51293Opg.IN_CALL_STATE_ENDING;
                                C51295Opi c51295OpiNewBuilder2 = CallCoreActions$CallDelta.newBuilder();
                                str2 = state2.localCallId;
                                if (str2 == null) {
                                }
                            } else if (callModel2 != null) {
                                int i10 = callModel2.inCallState;
                                if (Integer.valueOf(i10) != null) {
                                    if (i10 != 1) {
                                        if (i10 == 5) {
                                            enumC51293Opg = EnumC51293Opg.IN_CALL_STATE_CONNECTING;
                                        } else if (i10 == 7) {
                                            enumC51293Opg = EnumC51293Opg.IN_CALL_STATE_ACTIVE;
                                        } else if (i10 == 2) {
                                            enumC51293Opg = EnumC51293Opg.IN_CALL_STATE_RINGING;
                                        } else if (i10 == 4) {
                                            enumC51293Opg = EnumC51293Opg.IN_CALL_STATE_DIALING;
                                        }
                                    }
                                    C51295Opi c51295OpiNewBuilder22 = CallCoreActions$CallDelta.newBuilder();
                                    str2 = state2.localCallId;
                                    if (str2 == null) {
                                    }
                                }
                            }
                        } else {
                            string = obj2.toString();
                        }
                        ThreadInfo threadInfo3 = (ThreadInfo) AbstractC51198OmT.A00(c51290OpcNewBuilder);
                        string.getClass();
                        threadInfo3.bitField0_ |= 32;
                        threadInfo3.threadImageUrl_ = string;
                        ThreadInfo threadInfo22 = (ThreadInfo) c51290OpcNewBuilder.A01();
                        if (callModel2 == null) {
                            ArrayList arrayList42 = new ArrayList(AnonymousClass177.A1Q(listA0m, 10));
                            while (r14.hasNext()) {
                            }
                            if (callModel2 != null) {
                                participantA00 = A00(callParticipant3, true, z2);
                            }
                            ArrayList arrayListA0f2 = AbstractC12100Xa.A0f(participantA00, arrayList42);
                            i = state2.callState;
                            if (i == 1) {
                            }
                        }
                    } else {
                        CallContext callContext2 = callModel2.callContext;
                        if (callContext2 != null && callContext2.roomType == 0) {
                            CallingAppContext callingAppContextCreateFromMcfType2 = CallingAppContext.createFromMcfType(callContext2.appContext);
                            C24750yX.A0C(callingAppContextCreateFromMcfType2);
                            String str20 = callingAppContextCreateFromMcfType2.threadID;
                            if (str20 != null) {
                                c51290OpcNewBuilder.A02();
                                ThreadInfo threadInfo4 = (ThreadInfo) c51290OpcNewBuilder.A00;
                                threadInfo4.bitField0_ |= 1;
                                threadInfo4.id_ = str20;
                            }
                        }
                        ArrayList arrayList5 = callModel2.remoteParticipants;
                        if (arrayList5 != null) {
                            size = arrayList5.size();
                        }
                        Participant participantA002 = null;
                        if (size > 1) {
                            if (z2) {
                                ThreadInfo threadInfo32 = (ThreadInfo) AbstractC51198OmT.A00(c51290OpcNewBuilder);
                                string.getClass();
                                threadInfo32.bitField0_ |= 32;
                                threadInfo32.threadImageUrl_ = string;
                            }
                            ThreadInfo threadInfo222 = (ThreadInfo) c51290OpcNewBuilder.A01();
                            if (callModel2 == null) {
                            }
                        }
                    }
                    return C0Es.A00;
                }
                warpMessengerCallEngine.A02 = c51289OpW;
                return C0Es.A00;
            case 1:
                String str21 = (String) obj;
                WarpMessengerCallEngine warpMessengerCallEngine2 = (WarpMessengerCallEngine) this.receiver;
                if (!C24750yX.areEqual(warpMessengerCallEngine2.A07, str21)) {
                    warpMessengerCallEngine2.A07 = str21;
                }
                return C0Es.A00;
            case 2:
                List list = (List) obj;
                C24750yX.A0G(list, 0);
                WarpMessengerCallEngine.A03((WarpMessengerCallEngine) this.receiver, list);
                return C0Es.A00;
            case 3:
                WarpMessengerCallEngine.A05((WarpMessengerCallEngine) this.receiver, AnonymousClass001.A1U(obj));
                return C0Es.A00;
            case 4:
            case 5:
                C24750yX.A0G(obj, 0);
                return C0Es.A00;
            case 6:
                C54038Qmm c54038Qmm2 = (C54038Qmm) AbstractC22356AkH.A0o(obj, this);
                C54038Qmm.A01(c54038Qmm2, new C51175Ola(obj, c54038Qmm2, 2));
                return C0Es.A00;
            case 7:
                Connection.deallocateNative(AnonymousClass001.A07(obj));
                return C0Es.A00;
            case 8:
                LocalChannel.deallocateNative(AnonymousClass001.A07(obj));
                return C0Es.A00;
            case 9:
                RemoteChannel.deallocateNative(AnonymousClass001.A07(obj));
                return C0Es.A00;
            case 10:
                qj6 = (QJ6) obj;
                LinkConnectionJob linkConnectionJob = (LinkConnectionJob) AbstractC22356AkH.A0o(qj6, this);
                connection = linkConnectionJob.A07;
                ByteBuffer byteBuffer = qj6.A00;
                if (byteBuffer != null) {
                    c53919QisOnReceivedWithInterrupt = connection.onReceivedWithInterrupt(byteBuffer);
                    if (C24750yX.areEqual(c53919QisOnReceivedWithInterrupt, AbstractC53325QCh.A00)) {
                        c52408PmoA03 = qj6.A02.A03();
                        c54038Qmm = linkConnectionJob.A00;
                        if (c54038Qmm != null) {
                            if (c52408PmoA03 == null || (qnn2 = c52408PmoA03.A00) == null || (c06e = qnn2.A00) == null) {
                                c06e = new C06E();
                            }
                            C06E c06e3 = new C06E();
                            c06e3.add(connection.receiveFragment.A00());
                            if (c52408PmoA03 != null && (qnn = c52408PmoA03.A00) != null && (c06e2 = qnn.A01) != null) {
                                c06e3.addAll(c06e2);
                            }
                            C54038Qmm.A03(c54038Qmm, new C55046RYj(new QNN(c06e, c06e3), 9));
                        }
                        return C0Es.A00;
                    }
                    if (C24750yX.areEqual(c53919QisOnReceivedWithInterrupt, AbstractC53325QCh.A01)) {
                        qj6.A01.add(connection.receiveFragment.A00());
                    }
                    return C0Es.A00;
                }
                C24750yX.A0O("received");
                throw C0RU.createAndThrow();
            case 11:
                C53914QiW c53914QiW = (C53914QiW) obj;
                C51251OoY c51251OoY = (C51251OoY) AbstractC22356AkH.A0o(c53914QiW, this);
                ConcurrentHashMap concurrentHashMap = c51251OoY.A08;
                UUID uuid = c53914QiW.A0B;
                concurrentHashMap.put(uuid, c53914QiW);
                int size4 = concurrentHashMap.size();
                int i11 = c51251OoY.A00;
                if (size4 > i11) {
                    AbstractC51209Omj.A00("lam:LinkedAppManager", AbstractC10760Rg.A0V("Rejecting accepted device, exceeded maximum number of devices ", i11));
                    concurrentHashMap.remove(uuid);
                    C53914QiW.A01(c53914QiW, new C51055OjH(7));
                    return C0Es.A00;
                }
                function1 = c51251OoY.A0G;
                obj3 = c53914QiW;
                if (function1 != null) {
                    function1.invoke(obj3);
                }
                return C0Es.A00;
            case 12:
                C53914QiW c53914QiW2 = (C53914QiW) obj;
                C51251OoY c51251OoY2 = (C51251OoY) AbstractC22356AkH.A0o(c53914QiW2, this);
                Object objRemove = c51251OoY2.A08.remove(c53914QiW2.A0B);
                if (objRemove != null) {
                    function1 = c51251OoY2.A0I;
                    obj3 = objRemove;
                    if (function1 != null) {
                    }
                }
                return C0Es.A00;
            case 13:
                C53914QiW c53914QiW3 = (C53914QiW) AbstractC22356AkH.A0o(obj, this);
                if (obj instanceof P76) {
                    sbA0k = AnonymousClass001.A0k();
                    str9 = "Link switch started ";
                } else if (obj instanceof P75) {
                    sbA0k = AnonymousClass001.A0k();
                    str9 = "Link switch output switched ";
                } else if (obj instanceof P74) {
                    sbA0k = AnonymousClass001.A0k();
                    str9 = "Link switch input switched ";
                } else {
                    if (!(obj instanceof P73)) {
                        throw C18N.A16();
                    }
                    sbA0k = AnonymousClass001.A0k();
                    str9 = "Link switch completed ";
                }
                sbA0k.append(str9);
                AbstractC51209Omj.A00("lam:LinkedDevice", AnonymousClass001.A0b(c53914QiW3.A0B, sbA0k));
                return C0Es.A00;
            case 14:
            case 16:
            case 18:
            case 19:
            default:
                C53914QiW c53914QiW4 = (C53914QiW) AbstractC22356AkH.A0o(obj, this);
                C53914QiW.A01(c53914QiW4, new C51175Ola(obj, c53914QiW4, 6));
                return C0Es.A00;
            case 15:
                C52851PuW c52851PuW = (C52851PuW) obj;
                C24750yX.A0G(c52851PuW, 0);
                C53914QiW c53914QiW5 = (C53914QiW) this.receiver;
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("Link encrypted ");
                AbstractC51209Omj.A00("lam:LinkedDevice", AnonymousClass001.A0b(c53914QiW5.A0B, sbA0k2));
                C53562QOe c53562QOe = c53914QiW5.A03;
                if (c53562QOe != null) {
                    Hash hash = c52851PuW.A00;
                    Hash hash2 = c52851PuW.A01;
                    C18O.A1K(hash, 0, hash2);
                    c53562QOe.A00 = hash;
                    c53562QOe.A01 = hash2;
                }
                C53562QOe c53562QOe2 = c53914QiW5.A03;
                if (c53562QOe2 != null) {
                    c53562QOe2.A04.register(c53562QOe2.A06);
                }
                C53562QOe c53562QOe3 = c53914QiW5.A03;
                if (c53562QOe3 != null) {
                    try {
                        Hash hash3 = c53562QOe3.A01;
                        if (hash3 == null) {
                            C18960nH.A0H("lam:LinkAuthentication", "No tx challenge! Cannot authenticate", null);
                            c53562QOe3.A0A.invoke(new C79433mZ(C53919Qis.A03));
                        } else {
                            QTD qtd = Hash.Companion;
                            PrivateKey privateKey = c53562QOe3.A02;
                            byte[] bArrSerialize = privateKey.recoverPublicKey().serialize();
                            C24750yX.A0G(bArrSerialize, 0);
                            Hash hash4 = new Hash(null);
                            hash4.hashBytes(bArrSerialize);
                            byte[] byteArray = hash4.toByteArray();
                            byte[] byteArray2 = privateKey.sign(hash3).toByteArray();
                            C52103PVz c52103PVzNewBuilder = EnableTrust.newBuilder();
                            AbstractC51192OmL abstractC51192OmL = AbstractC51192OmL.A00;
                            ((EnableTrust) c52103PVzNewBuilder.A00).identifier_ = AbstractC51238Oo2.A02(c52103PVzNewBuilder, byteArray, byteArray.length);
                            ((EnableTrust) c52103PVzNewBuilder.A00).signature_ = AbstractC51238Oo2.A02(c52103PVzNewBuilder, byteArray2, byteArray2.length);
                            AbstractC51181Om7 abstractC51181Om7A014 = c52103PVzNewBuilder.A01();
                            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(abstractC51181Om7A014.getSerializedSize());
                            C24750yX.A0F(byteBufferAllocateDirect);
                            abstractC51181Om7A014.writeTo(new PdI(byteBufferAllocateDirect));
                            byteBufferAllocateDirect.flip();
                            c53562QOe3.A05.send(new TypedBuffer(EnumC52276Pji.ENABLE_TRUST.getNumber(), byteBufferAllocateDirect));
                        }
                    } catch (Throwable unused) {
                    }
                }
                return C0Es.A00;
            case 17:
                qj6 = (QJ6) obj;
                connection = ((C53914QiW) AbstractC22356AkH.A0o(qj6, this)).A07;
                ByteBuffer byteBuffer2 = qj6.A00;
                if (byteBuffer2 != null) {
                    c53919QisOnReceivedWithInterrupt = connection.onReceivedWithInterrupt(byteBuffer2);
                    if (C24750yX.areEqual(c53919QisOnReceivedWithInterrupt, AbstractC53325QCh.A01)) {
                    }
                    return C0Es.A00;
                }
                C24750yX.A0O("received");
                throw C0RU.createAndThrow();
            case 20:
                qj6 = (QJ6) obj;
                C53914QiW c53914QiW6 = (C53914QiW) AbstractC22356AkH.A0o(qj6, this);
                connection = c53914QiW6.A08;
                ByteBuffer byteBuffer3 = qj6.A00;
                if (byteBuffer3 != null) {
                    c53919QisOnReceivedWithInterrupt = connection.onReceivedWithInterrupt(byteBuffer3);
                    if (C24750yX.areEqual(c53919QisOnReceivedWithInterrupt, AbstractC53325QCh.A00)) {
                        c52408PmoA03 = qj6.A02.A03();
                        c54038Qmm = c53914QiW6.A02;
                        if (c54038Qmm != null) {
                        }
                        return C0Es.A00;
                    }
                    if (C24750yX.areEqual(c53919QisOnReceivedWithInterrupt, AbstractC53325QCh.A01)) {
                    }
                    return C0Es.A00;
                }
                C24750yX.A0O("received");
                throw C0RU.createAndThrow();
            case 21:
            case 23:
                obj3 = (C53914QiW) obj;
                C52722PsF c52722PsF = (C52722PsF) AbstractC22356AkH.A0o(obj3, this);
                StringBuilder sbA0k3 = AnonymousClass001.A0k();
                sbA0k3.append("handleDeviceReady device=");
                sbA0k3.append(obj3.A0B);
                sbA0k3.append(" ioLink=");
                AbstractC51209Omj.A00("lam:LinkedDeviceManager", AnonymousClass001.A0b(obj3.A00, sbA0k3));
                function1 = c52722PsF.A0A;
                function1.invoke(obj3);
                return C0Es.A00;
            case 22:
            case 24:
                obj3 = (C53914QiW) obj;
                C52722PsF c52722PsF2 = (C52722PsF) AbstractC22356AkH.A0o(obj3, this);
                StringBuilder sbA0k4 = AnonymousClass001.A0k();
                sbA0k4.append("handleDeviceDisposed device=");
                AbstractC51209Omj.A00("lam:LinkedDeviceManager", AnonymousClass001.A0b(obj3.A0B, sbA0k4));
                c52722PsF2.A03 = null;
                function1 = c52722PsF2.A0B;
                function1.invoke(obj3);
                return C0Es.A00;
            case 25:
                obj3 = (C79433mZ) obj;
                C53562QOe c53562QOe4 = (C53562QOe) AbstractC22356AkH.A0o(obj3, this);
                int i12 = obj3.error.A00;
                Iterator it5 = C53747QaE.A05.iterator();
                while (true) {
                    if (it5.hasNext()) {
                        next2 = it5.next();
                        if (((C53747QaE) next2).A00 == i12) {
                        }
                    } else {
                        next2 = null;
                    }
                }
                if (C24750yX.areEqual(next2, C53747QaE.A04)) {
                    C53562QOe.A00(c53562QOe4, new C55043RYg(c53562QOe4, 21));
                    return C0Es.A00;
                }
                C18960nH.A0Q("lam:LinkAuthentication", obj3, next2 == null ? "Failed to authenticate, received unknown error" : AnonymousClass001.A0Z(next2, "Failed to authenticate with error: ", AnonymousClass001.A0k()));
                function1 = c53562QOe4.A0A;
                function1.invoke(obj3);
                return C0Es.A00;
            case 26:
            case 31:
            case 32:
                RZZ rzz = (RZZ) this.receiver;
                Object obj4 = rzz.A00.get(obj);
                if (obj4 == null) {
                    throw C18O.A0X("Field ", rzz.A00.name, " is not set");
                }
                return obj4;
            case 27:
                RZF rzf = (RZF) this.receiver;
                C55393Rh9 c55393Rh9 = rzf.A02;
                RZZ rzz2 = c55393Rh9.A05;
                Object obj5 = rzz2.A00.get(obj);
                if (obj5 == null) {
                    throw C18O.A0X("Field ", rzz2.A00.name, " is not set");
                }
                int iA01 = AnonymousClass001.A01(obj5);
                Object objA0a = AbstractC12100Xa.A0a(rzf.A01, iA01 - 1);
                return objA0a == null ? AbstractC10760Rg.A0I(iA01, "The value ", " of ", c55393Rh9.A03, " does not have a corresponding string representation") : objA0a;
            case 28:
                return ((RZZ) this.receiver).A00.get(obj);
            case 29:
                return Boolean.valueOf(((InterfaceC55772Rp7) this.receiver).test(obj));
            case 30:
                return AnonymousClass001.A0K();
        }
    }
}
