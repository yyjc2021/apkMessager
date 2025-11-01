package com.facebook.wearable.common.comms.hera.shared.host;

import android.view.Surface;
import com.facebook.common.dextricks.DexStore;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraVideoBridge;
import com.facebook.wearable.common.comms.hera.shared.context.HeraContext;
import com.facebook.wearable.common.comms.hera.shared.host.config.CameraOutputRotation;
import com.facebook.wearable.common.comms.hera.shared.host.config.HeraHostConfig;
import com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource;
import com.facebook.wearable.common.comms.rtc.hera.intf.IVideoReceiver;
import com.facebook.wearable.common.comms.rtc.hera.intf.IVideoSender;
import com.facebook.wearable.common.comms.rtc.hera.util.Log;
import com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase;
import com.facebook.wearable.common.comms.rtc.hera.video.mixer.RawVideoMixer;
import com.facebook.wearable.common.comms.rtc.hera.video.util.VideoSize;
import com.meta.wearable.warp.core.intf.common.IManagedBufferPool;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import java.util.Iterator;
import java.util.Map;
import java.util.function.BiConsumer;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC069208n;
import p000X.AbstractC10760Rg;
import p000X.AbstractC36437HSs;
import p000X.AbstractC42681u7;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50864Ofz;
import p000X.AbstractC51863P6w;
import p000X.AbstractC54591RCk;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0M7;
import p000X.C0RQ;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C22457Alx;
import p000X.C24750yX;
import p000X.C43309Kct;
import p000X.C4D0;
import p000X.C51860P6t;
import p000X.C51861P6u;
import p000X.C52654Pr2;
import p000X.EnumC52197Pff;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC55829RqR;
import p000X.InterfaceC55830RqS;
import p000X.InterfaceC55921RsP;
import p000X.InterfaceC55922RsQ;
import p000X.InterfaceC56182RxN;
import p000X.QYg;

/* loaded from: classes10.dex */
public final class VideoStreamsManager {
    public static final String TAG = "Hera.VideoStreamsMgr";
    public final RawVideoMixer cameraVideoMixer;
    public final C4D0 coroutineScope;
    public String currentCallId;
    public final boolean enableFusionCamera;
    public final IHeraHostEventLogger eventLogger;
    public IRawVideoSource.SurfaceOutput externalSurfaceOutput;
    public boolean firstFrameReceived;
    public boolean firstFrameSentToPeer;
    public final Function0 frameSentToPeerListener;
    public final InterfaceC56182RxN onEncodedVideoFrameCallback;
    public final RawVideoMixer peerVideoMixer;
    public final Map remoteClients;
    public final InterfaceC55922RsQ remoteVideoEndpoint;
    public final IHeraVideoBridge videoBridge;
    public final RawVideoMixer videoForwardMixer;
    public static final Companion Companion = new Companion();
    public static final QYg VIEWPORT_PIP = new QYg(0.25f, 0.5f, 0.15f, 0.25f);

    public final class VideoConfig {
        public final int iframeInterval;
        public final int initBitrate;
        public final int initFps;
        public final int initHeight;
        public final int initWidth;

        public VideoConfig(int i, int i2, int i3, int i4, int i5) {
            this.initWidth = i;
            this.initHeight = i2;
            this.initFps = i3;
            this.initBitrate = i4;
            this.iframeInterval = i5;
        }

        public final int getIframeInterval() {
            return this.iframeInterval;
        }

        public final int getInitBitrate() {
            return this.initBitrate;
        }

        public final int getInitFps() {
            return this.initFps;
        }

        public final int getInitHeight() {
            return this.initHeight;
        }

        public final int getInitWidth() {
            return this.initWidth;
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager", m489f = "VideoStreamsManager.kt", i = {0}, m490l = {363, 365}, m491m = "getVideoForwardInput", n = {"this"}, s = {"L$0"})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager$getVideoForwardInput$1 */
    public final class C03321 extends C0M7 {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C03321(InterfaceC09350Kg interfaceC09350Kg) {
            super(interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VideoStreamsManager.this.getVideoForwardInput(this);
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager", m489f = "VideoStreamsManager.kt", i = {}, m490l = {326}, m491m = "onCallEnded", n = {}, s = {})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager$onCallEnded$1 */
    public final class C03331 extends C0M7 {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C03331(InterfaceC09350Kg interfaceC09350Kg) {
            super(interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VideoStreamsManager.this.onCallEnded(this);
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager", m489f = "VideoStreamsManager.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 4}, m490l = {231, 233, 239, 242, 247}, m491m = "onRemoteAvailability", n = {"this", "client", "remoteNodeId", "this", "client", "remoteNodeId", "this", "client", "remoteNodeId", "this", "this"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0", "L$0"})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager$onRemoteAvailability$1 */
    public final class C03341 extends C0M7 {
        public int I$0;
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public C03341(InterfaceC09350Kg interfaceC09350Kg) {
            super(interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VideoStreamsManager.this.onRemoteAvailability(0, false, null, this);
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager", m489f = "VideoStreamsManager.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2}, m490l = {280, 282, 284}, m491m = "startClientCameraReceiver", n = {"this", DexStore.CONFIG_FILENAME, "callId", "remoteNodeId", "isCurrentNodeAlreadyActivated", "this", DexStore.CONFIG_FILENAME, "callId", "remoteNodeId", "isCurrentNodeAlreadyActivated", "this", "callId", "remoteNodeId", "isCurrentNodeAlreadyActivated"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1"})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager$startClientCameraReceiver$1 */
    public final class C03351 extends C0M7 {
        public int I$0;
        public int I$1;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;
        public /* synthetic */ Object result;

        public C03351(InterfaceC09350Kg interfaceC09350Kg) {
            super(interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VideoStreamsManager.this.startClientCameraReceiver(0, null, null, this);
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager", m489f = "VideoStreamsManager.kt", i = {0}, m490l = {263, 264}, m491m = "startPeerVideoMixer", n = {"this"}, s = {"L$0"})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager$startPeerVideoMixer$1 */
    public final class C03371 extends C0M7 {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C03371(InterfaceC09350Kg interfaceC09350Kg) {
            super(interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VideoStreamsManager.this.startPeerVideoMixer(this);
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager", m489f = "VideoStreamsManager.kt", i = {0}, m490l = {268, 269}, m491m = "stopPeerVideoMixer", n = {"this"}, s = {"L$0"})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager$stopPeerVideoMixer$1 */
    public final class C03381 extends C0M7 {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C03381(InterfaceC09350Kg interfaceC09350Kg) {
            super(interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VideoStreamsManager.this.stopPeerVideoMixer(this);
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager", m489f = "VideoStreamsManager.kt", i = {0, 0}, m490l = {309}, m491m = "stopReceivingFromClient", n = {"this", "remoteNodeId"}, s = {"L$0", "I$0"})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager$stopReceivingFromClient$1 */
    public final class C03391 extends C0M7 {
        public int I$0;
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C03391(InterfaceC09350Kg interfaceC09350Kg) {
            super(interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VideoStreamsManager.this.stopReceivingFromClient(0, this);
        }
    }

    /* renamed from: com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager$stopReceivingFromClient$3 */
    public final class C03403 extends C0RQ implements Function0 {
        public final /* synthetic */ int $remoteNodeId;
        public final /* synthetic */ VideoStreamsManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03403(int i, VideoStreamsManager videoStreamsManager) {
            super(0);
            this.$remoteNodeId = i;
            this.this$0 = videoStreamsManager;
        }

        @Override // kotlin.jvm.functions.Function0
        public final C0Es invoke() {
            String strA0V = AbstractC10760Rg.A0V("REMOTE_CLIENT_NOT_EXISTS, remoteNodeId:", this.$remoteNodeId);
            WarpLog.Companion.m486w(VideoStreamsManager.TAG, AbstractC10760Rg.A0Z("Skipped stop receiving from client, reason: ", strA0V), (Throwable) null);
            VideoStreamsManager videoStreamsManager = this.this$0;
            String str = videoStreamsManager.currentCallId;
            if (str == null) {
                return null;
            }
            videoStreamsManager.eventLogger.handleSoftErrorMessage(str, "STOP_RECEIVER", strA0V);
            return C0Es.A00;
        }
    }

    public VideoStreamsManager(HeraHostConfig heraHostConfig) {
        int i;
        C24750yX.A0G(heraHostConfig, 1);
        HeraContext heraContext = heraHostConfig.heraContext;
        String strA0t = AbstractC50863Ofy.A0t(C4D0.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C4D0 c4d0 = (C4D0) heraContext.getObject(strA0t);
        if (c4d0 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.coroutineScope = c4d0;
        HeraContext heraContext2 = heraHostConfig.heraContext;
        String strA00 = AbstractC069208n.A00(InterfaceC55922RsQ.class);
        if (strA00 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        InterfaceC55922RsQ interfaceC55922RsQ = (InterfaceC55922RsQ) heraContext2.getObject(strA00);
        if (interfaceC55922RsQ == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.remoteVideoEndpoint = interfaceC55922RsQ;
        HeraContext heraContext3 = heraHostConfig.heraContext;
        String strA002 = AbstractC069208n.A00(IHeraVideoBridge.class);
        if (strA002 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        IHeraVideoBridge iHeraVideoBridge = (IHeraVideoBridge) heraContext3.getObject(strA002);
        if (iHeraVideoBridge == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.videoBridge = iHeraVideoBridge;
        HeraContext heraContext4 = heraHostConfig.heraContext;
        String strA003 = AbstractC069208n.A00(IHeraHostEventLogger.class);
        if (strA003 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        IHeraHostEventLogger iHeraHostEventLogger = (IHeraHostEventLogger) heraContext4.getObject(strA003);
        if (iHeraHostEventLogger == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.eventLogger = iHeraHostEventLogger;
        VideoStreamsManager$frameSentToPeerListener$1 videoStreamsManager$frameSentToPeerListener$1 = new VideoStreamsManager$frameSentToPeerListener$1(this);
        this.frameSentToPeerListener = videoStreamsManager$frameSentToPeerListener$1;
        this.onEncodedVideoFrameCallback = new InterfaceC56182RxN() { // from class: com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager$onEncodedVideoFrameCallback$1
            @Override // p000X.InterfaceC56182RxN
            public void onEncodedVideoFrame(IManagedBufferPool.IManagedBuffer iManagedBuffer, int i2, int i3, long j) {
                C24750yX.A0G(iManagedBuffer, 0);
                iManagedBuffer.dispose();
                VideoStreamsManager videoStreamsManager = this.this$0;
                if (videoStreamsManager.firstFrameReceived) {
                    return;
                }
                videoStreamsManager.eventLogger.handleFirstVideoFrameReceived(videoStreamsManager.currentCallId, null, null);
                this.this$0.firstFrameReceived = true;
            }
        };
        Object sharedEglContext = iHeraVideoBridge.getSharedEglContext();
        if (sharedEglContext != null) {
            this.cameraVideoMixer = new RawVideoMixer((EglBase.Context) sharedEglContext, videoStreamsManager$frameSentToPeerListener$1);
            sharedEglContext = iHeraVideoBridge.getSharedEglContext();
            if (sharedEglContext != null) {
                this.peerVideoMixer = new RawVideoMixer((EglBase.Context) sharedEglContext, null);
                sharedEglContext = iHeraVideoBridge.getSharedEglContext();
                if (sharedEglContext != null) {
                    this.videoForwardMixer = new RawVideoMixer((EglBase.Context) sharedEglContext, null);
                    this.remoteClients = C18N.A10();
                    this.enableFusionCamera = heraHostConfig.enableFusionCamera;
                    HeraContext heraContext5 = heraHostConfig.heraContext;
                    String strA004 = AbstractC069208n.A00(CameraOutputRotation.class);
                    if (strA004 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    CameraOutputRotation cameraOutputRotation = (CameraOutputRotation) heraContext5.getObject(strA004);
                    if (cameraOutputRotation == null || (i = cameraOutputRotation.rotationDegrees) == 0) {
                        return;
                    }
                    AbstractC42681u7.A02(null, null, new VideoStreamsManager$1$1(this, i, null), c4d0, 3);
                    return;
                }
            }
        }
        C24750yX.A0K(sharedEglContext, "null cannot be cast to non-null type com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase.Context");
        throw C0RU.createAndThrow();
    }

    public static /* synthetic */ void getRemoteClients$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logCallMediaStreamSessionEnded(String str) {
        IHeraHostEventLogger iHeraHostEventLogger = this.eventLogger;
        if (iHeraHostEventLogger == null) {
            WarpLog.Companion.m481e(TAG, "Event logger is null, skip logging video stream ended", new String[0]);
        } else {
            iHeraHostEventLogger.handleMediaStreamEndEventMessage(str, null, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logCallVideoStreamFirstFrameRendered(String str) {
        if (this.eventLogger == null) {
            WarpLog.Companion.m481e(TAG, "Event logger is null, skip logging video stream requested", new String[0]);
        } else {
            WarpLog.Companion.m478d(TAG, "Call video stream first frame rendered");
            this.eventLogger.handleVideoFrameEventMessage(str, null, null);
        }
    }

    private final void logCallVideoStreamRequested(String str) {
        IHeraHostEventLogger iHeraHostEventLogger = this.eventLogger;
        if (iHeraHostEventLogger == null) {
            WarpLog.Companion.m481e(TAG, "Event logger is null, skip logging video stream requested", new String[0]);
        } else {
            iHeraHostEventLogger.handleVideoActionEventMessage(str, "SEND_VIDEO_REQUEST_TO_GLASSES", null);
        }
    }

    private final void updateVideoMixerParams() {
        AbstractC51863P6w abstractC51863P6w;
        RemoteClientVideoState remoteClientVideoState = (RemoteClientVideoState) AbstractC93744aC.A0h(this.remoteClients, EnumC52197Pff.A03.nodeId);
        boolean z = remoteClientVideoState != null ? remoteClientVideoState.cameraEnabled : false;
        RemoteClientVideoState remoteClientVideoState2 = (RemoteClientVideoState) AbstractC93744aC.A0h(this.remoteClients, EnumC52197Pff.A08.nodeId);
        if (remoteClientVideoState2 == null || (abstractC51863P6w = remoteClientVideoState2.cameraMixerInput) == null) {
            return;
        }
        QYg qYg = (this.enableFusionCamera && z) ? VIEWPORT_PIP : QYg.A04;
        C24750yX.A0G(qYg, 0);
        abstractC51863P6w.A02 = qYg;
    }

    public final String getDebugStats() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        synchronized (this.remoteClients) {
            if (this.remoteClients.isEmpty()) {
                sbA0k.append("no remote clients available");
                sbA0k.append('\n');
            } else {
                Map map = this.remoteClients;
                final VideoStreamsManager$getDebugStats$1$1 videoStreamsManager$getDebugStats$1$1 = new VideoStreamsManager$getDebugStats$1$1(sbA0k);
                map.forEach(new BiConsumer(videoStreamsManager$getDebugStats$1$1) { // from class: com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager$sam$java_util_function_BiConsumer$0
                    public final /* synthetic */ Function2 function;

                    {
                        C24750yX.A0G(videoStreamsManager$getDebugStats$1$1, 1);
                        this.function = videoStreamsManager$getDebugStats$1$1;
                    }

                    @Override // java.util.function.BiConsumer
                    public final /* synthetic */ void accept(Object obj, Object obj2) {
                        this.function.invoke(obj, obj2);
                    }
                });
            }
        }
        return C24750yX.A03(sbA0k);
    }

    public final Map getRemoteClients() {
        return this.remoteClients;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007b, code lost:
    
        if (r3 == r6) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getVideoForwardInput(InterfaceC09350Kg interfaceC09350Kg) {
        C03321 c03321;
        VideoStreamsManager videoStreamsManager;
        C52654Pr2 c52654Pr2;
        C51860P6t c51860P6t;
        if (interfaceC09350Kg instanceof C03321) {
            c03321 = (C03321) interfaceC09350Kg;
            int i = c03321.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03321.label = i - Integer.MIN_VALUE;
            } else {
                c03321 = new C03321(interfaceC09350Kg);
            }
        }
        Object objA00 = c03321.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c03321.label;
        if (i2 == 0) {
            C0AX.A01(objA00);
            RawVideoMixer rawVideoMixer = this.videoForwardMixer;
            c03321.L$0 = this;
            c03321.label = 1;
            if (rawVideoMixer.start(c03321) != c0ay) {
                videoStreamsManager = this;
            }
            return c0ay;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
            AbstractC54591RCk abstractC54591RCk = (AbstractC54591RCk) objA00;
            C22457Alx c22457Alx = new C22457Alx(Companion.getZOrderForClient(EnumC52197Pff.A08.nodeId), 23, abstractC54591RCk);
            if (abstractC54591RCk instanceof C51861P6u) {
                C51861P6u c51861P6u = (C51861P6u) abstractC54591RCk;
                c52654Pr2 = c51861P6u.A05;
                c51860P6t = c51861P6u;
            } else {
                C51860P6t c51860P6t2 = (C51860P6t) abstractC54591RCk;
                c52654Pr2 = c51860P6t2.A01;
                c51860P6t = c51860P6t2;
            }
            c52654Pr2.A04.A04(c51860P6t, c22457Alx);
            abstractC54591RCk.A00(true);
            return abstractC54591RCk;
        }
        videoStreamsManager = (VideoStreamsManager) c03321.L$0;
        C0AX.A01(objA00);
        RawVideoMixer rawVideoMixer2 = videoStreamsManager.videoForwardMixer;
        c03321.L$0 = null;
        c03321.label = 2;
        objA00 = Log.A00("Hera.RawVideoMixer", "addFrameInput()", c03321, new C43309Kct(rawVideoMixer2, null, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onCallEnded(InterfaceC09350Kg interfaceC09350Kg) {
        C03331 c03331;
        Iterator itA0u;
        if (interfaceC09350Kg instanceof C03331) {
            c03331 = (C03331) interfaceC09350Kg;
            int i = c03331.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03331.label = i - Integer.MIN_VALUE;
            } else {
                c03331 = new C03331(interfaceC09350Kg);
            }
        }
        Object obj = c03331.result;
        int i2 = c03331.label;
        if (i2 == 0) {
            C0AX.A01(obj);
            itA0u = C18O.A0u(this.remoteClients);
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            itA0u = (Iterator) c03331.L$0;
            C0AX.A01(obj);
        }
        while (itA0u.hasNext()) {
            RemoteClientVideoState remoteClientVideoState = (RemoteClientVideoState) itA0u.next();
            c03331.L$0 = itA0u;
            c03331.label = 1;
            remoteClientVideoState.deinitReceiver(c03331);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ab A[Catch: all -> 0x012b, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:50:0x00ff, B:34:0x00ab, B:21:0x005a, B:37:0x00b8), top: B:63:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ff A[Catch: all -> 0x012b, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:50:0x00ff, B:34:0x00ab, B:21:0x005a, B:37:0x00b8), top: B:63:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onRemoteAvailability(int i, boolean z, InterfaceC55829RqR interfaceC55829RqR, InterfaceC09350Kg interfaceC09350Kg) {
        C03341 c03341;
        RemoteClientVideoState remoteClientVideoState;
        VideoStreamsManager videoStreamsManager;
        RemoteClientVideoState remoteClientVideoState2;
        RemoteClientVideoState remoteClientVideoState3;
        Boolean boolValueOf;
        if (interfaceC09350Kg instanceof C03341) {
            c03341 = (C03341) interfaceC09350Kg;
            int i2 = c03341.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03341.label = i2 - Integer.MIN_VALUE;
            } else {
                c03341 = new C03341(interfaceC09350Kg);
            }
        }
        Object obj = c03341.result;
        C0AY c0ay = C0AY.A02;
        int i3 = c03341.label;
        if (i3 == 0) {
            C0AX.A01(obj);
            WarpLog.Companion companion = WarpLog.Companion;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("onRemoteAvailability: remoteNodeId=");
            sbA0k.append(i);
            companion.m478d(TAG, AbstractC50864Ofz.A17(", available=", sbA0k, z));
            synchronized (this.remoteClients) {
                if (z) {
                    boolean zContainsKey = this.remoteClients.containsKey(new Integer(i));
                    if (!zContainsKey) {
                        RemoteClientVideoState remoteClientVideoState4 = new RemoteClientVideoState(this, i, interfaceC55829RqR, false);
                        c03341.L$0 = this;
                        c03341.L$1 = remoteClientVideoState4;
                        c03341.I$0 = i;
                        c03341.label = 1;
                        remoteClientVideoState4.initAndStartSender(c03341);
                        videoStreamsManager = this;
                        remoteClientVideoState2 = remoteClientVideoState4;
                        remoteClientVideoState3 = remoteClientVideoState2;
                        if (i == EnumC52197Pff.A08.nodeId) {
                        }
                        synchronized (videoStreamsManager.remoteClients) {
                        }
                    }
                } else {
                    remoteClientVideoState = (RemoteClientVideoState) this.remoteClients.remove(new Integer(i));
                    if (remoteClientVideoState != null) {
                        c03341.L$0 = this;
                        c03341.L$1 = remoteClientVideoState;
                        c03341.I$0 = i;
                        c03341.label = 3;
                        remoteClientVideoState.deinitSenderReceiver(c03341);
                        videoStreamsManager = this;
                        if (i == EnumC52197Pff.A08.nodeId) {
                        }
                        synchronized (videoStreamsManager.remoteClients) {
                        }
                    }
                }
            }
            return C0Es.A00;
        }
        if (i3 == 1) {
            i = c03341.I$0;
            RemoteClientVideoState remoteClientVideoState5 = (RemoteClientVideoState) c03341.L$1;
            videoStreamsManager = (VideoStreamsManager) c03341.L$0;
            C0AX.A01(obj);
            remoteClientVideoState2 = remoteClientVideoState5;
            remoteClientVideoState3 = remoteClientVideoState2;
            if (i == EnumC52197Pff.A08.nodeId) {
                c03341.L$0 = videoStreamsManager;
                c03341.L$1 = remoteClientVideoState2;
                c03341.I$0 = i;
                c03341.label = 2;
                Object objInitAndStartForwardSender = remoteClientVideoState2.initAndStartForwardSender(c03341);
                remoteClientVideoState3 = remoteClientVideoState2;
                if (objInitAndStartForwardSender == c0ay) {
                    return c0ay;
                }
            }
            synchronized (videoStreamsManager.remoteClients) {
            }
        } else if (i3 == 2) {
            i = c03341.I$0;
            Object obj2 = c03341.L$1;
            videoStreamsManager = (VideoStreamsManager) c03341.L$0;
            C0AX.A01(obj);
            remoteClientVideoState3 = obj2;
            synchronized (videoStreamsManager.remoteClients) {
                videoStreamsManager.remoteClients.put(new Integer(i), remoteClientVideoState3);
            }
        } else if (i3 == 3) {
            i = c03341.I$0;
            remoteClientVideoState = (RemoteClientVideoState) c03341.L$1;
            videoStreamsManager = (VideoStreamsManager) c03341.L$0;
            C0AX.A01(obj);
            if (i == EnumC52197Pff.A08.nodeId) {
                c03341.L$0 = videoStreamsManager;
                c03341.L$1 = null;
                c03341.label = 4;
                if (remoteClientVideoState.deinitForwardSender(c03341) == c0ay) {
                    return c0ay;
                }
            }
            synchronized (videoStreamsManager.remoteClients) {
            }
        } else if (i3 == 4) {
            videoStreamsManager = (VideoStreamsManager) c03341.L$0;
            C0AX.A01(obj);
            synchronized (videoStreamsManager.remoteClients) {
                boolValueOf = Boolean.valueOf(videoStreamsManager.remoteClients.isEmpty());
            }
            if (boolValueOf.booleanValue()) {
                RawVideoMixer rawVideoMixer = videoStreamsManager.cameraVideoMixer;
                c03341.L$0 = videoStreamsManager;
                c03341.L$1 = null;
                c03341.label = 5;
                if (rawVideoMixer.stop(c03341) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i3 != 5) {
                throw AnonymousClass001.A0N();
            }
            videoStreamsManager = (VideoStreamsManager) c03341.L$0;
            C0AX.A01(obj);
        }
        videoStreamsManager.updateVideoMixerParams();
        return C0Es.A00;
    }

    public final Object release(InterfaceC09350Kg interfaceC09350Kg) {
        Object objRelease = this.videoBridge.release(interfaceC09350Kg);
        return objRelease != C0AY.A02 ? C0Es.A00 : objRelease;
    }

    public final void setCameraEnabled(int i, boolean z) {
        RemoteClientVideoState remoteClientVideoState = (RemoteClientVideoState) AbstractC93744aC.A0h(this.remoteClients, i);
        if (remoteClientVideoState != null) {
            remoteClientVideoState.cameraEnabled = z;
            AbstractC51863P6w abstractC51863P6w = remoteClientVideoState.cameraMixerInput;
            if (abstractC51863P6w != null) {
                abstractC51863P6w.A00(z);
            }
        }
        updateVideoMixerParams();
    }

    public final void setCameraOutputSurface(Surface surface, int i, int i2) {
        IRawVideoSource.SurfaceOutput surfaceOutput = this.externalSurfaceOutput;
        if (surfaceOutput != null) {
            this.cameraVideoMixer.removeOutput(surfaceOutput);
            this.externalSurfaceOutput = null;
        }
        if (surface != null) {
            IRawVideoSource.SurfaceOutput surfaceOutput2 = new IRawVideoSource.SurfaceOutput(surface);
            this.cameraVideoMixer.addOutput(surfaceOutput2);
            surfaceOutput2.setOutputParams(null, new VideoSize(i, i2));
            this.externalSurfaceOutput = surfaceOutput2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object startClientCameraReceiver(int i, VideoConfig videoConfig, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C03351 c03351;
        VideoStreamsManager videoStreamsManager;
        int i2;
        int i3;
        RemoteClientVideoState remoteClientVideoState;
        int i4;
        if (interfaceC09350Kg instanceof C03351) {
            c03351 = (C03351) interfaceC09350Kg;
            int i5 = c03351.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c03351.label = i5 - Integer.MIN_VALUE;
            } else {
                c03351 = new C03351(interfaceC09350Kg);
            }
        }
        Object obj = c03351.result;
        C0AY c0ay = C0AY.A02;
        int i6 = c03351.label;
        if (i6 == 0) {
            C0AX.A01(obj);
            WarpLog.Companion.m478d(TAG, AbstractC10760Rg.A0i("enable camera on ", " and start receiving from client camera", i));
            RemoteClientVideoState remoteClientVideoState2 = (RemoteClientVideoState) this.remoteClients.get(new Integer(i));
            int i7 = remoteClientVideoState2 != null ? remoteClientVideoState2.cameraEnabled : 0;
            c03351.L$0 = this;
            c03351.L$1 = videoConfig;
            c03351.L$2 = str;
            c03351.I$0 = i;
            c03351.I$1 = i7;
            c03351.label = 1;
            stopReceivingFromClient(i, c03351);
            videoStreamsManager = this;
            i2 = i7;
        } else {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        throw AnonymousClass001.A0N();
                    }
                    int i8 = c03351.I$1;
                    i = c03351.I$0;
                    str = (String) c03351.L$1;
                    videoStreamsManager = (VideoStreamsManager) c03351.L$0;
                    C0AX.A01(obj);
                    i4 = i8;
                    WarpLog.Companion companion = WarpLog.Companion;
                    if (i4 != 0) {
                        companion.m478d(TAG, "Logging video stream requested.");
                        videoStreamsManager.logCallVideoStreamRequested(str);
                    } else {
                        companion.m478d(TAG, "Skipped logging video stream requested.");
                    }
                    videoStreamsManager.setCameraEnabled(i, true);
                    videoStreamsManager.updateVideoMixerParams();
                    return C0Es.A00;
                }
                int i9 = c03351.I$1;
                i = c03351.I$0;
                str = (String) c03351.L$2;
                videoConfig = (VideoConfig) c03351.L$1;
                videoStreamsManager = (VideoStreamsManager) c03351.L$0;
                C0AX.A01(obj);
                i3 = i9;
                remoteClientVideoState = (RemoteClientVideoState) videoStreamsManager.remoteClients.get(new Integer(i));
                if (remoteClientVideoState != null) {
                    c03351.L$0 = videoStreamsManager;
                    c03351.L$1 = str;
                    c03351.L$2 = null;
                    c03351.I$0 = i;
                    c03351.I$1 = i3;
                    c03351.label = 3;
                    i4 = i3;
                    if (remoteClientVideoState.initAndStartReceiver(videoConfig, str, c03351) == c0ay) {
                        return c0ay;
                    }
                    WarpLog.Companion companion2 = WarpLog.Companion;
                    if (i4 != 0) {
                    }
                    videoStreamsManager.setCameraEnabled(i, true);
                    videoStreamsManager.updateVideoMixerParams();
                }
                return C0Es.A00;
            }
            int i10 = c03351.I$1;
            i = c03351.I$0;
            str = (String) c03351.L$2;
            videoConfig = (VideoConfig) c03351.L$1;
            videoStreamsManager = (VideoStreamsManager) c03351.L$0;
            C0AX.A01(obj);
            i2 = i10;
        }
        videoStreamsManager.currentCallId = str;
        RawVideoMixer rawVideoMixer = videoStreamsManager.cameraVideoMixer;
        c03351.L$0 = videoStreamsManager;
        c03351.L$1 = videoConfig;
        c03351.L$2 = str;
        c03351.I$0 = i;
        c03351.I$1 = i2;
        c03351.label = 2;
        i3 = i2;
        if (rawVideoMixer.start(c03351) == c0ay) {
            return c0ay;
        }
        remoteClientVideoState = (RemoteClientVideoState) videoStreamsManager.remoteClients.get(new Integer(i));
        if (remoteClientVideoState != null) {
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object startPeerVideoMixer(InterfaceC09350Kg interfaceC09350Kg) {
        C03371 c03371;
        VideoStreamsManager videoStreamsManager;
        if (interfaceC09350Kg instanceof C03371) {
            c03371 = (C03371) interfaceC09350Kg;
            int i = c03371.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03371.label = i - Integer.MIN_VALUE;
            } else {
                c03371 = new C03371(interfaceC09350Kg);
            }
        }
        Object obj = c03371.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c03371.label;
        if (i2 == 0) {
            C0AX.A01(obj);
            RawVideoMixer rawVideoMixer = this.peerVideoMixer;
            c03371.L$0 = this;
            c03371.label = 1;
            if (rawVideoMixer.start(c03371) == c0ay) {
                return c0ay;
            }
            videoStreamsManager = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return C0Es.A00;
            }
            videoStreamsManager = (VideoStreamsManager) c03371.L$0;
            C0AX.A01(obj);
        }
        IHeraVideoBridge iHeraVideoBridge = videoStreamsManager.videoBridge;
        RawVideoMixer rawVideoMixer2 = videoStreamsManager.peerVideoMixer;
        c03371.L$0 = null;
        c03371.label = 2;
        if (iHeraVideoBridge.maybeInitPeerVideoProxy(rawVideoMixer2, c03371) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object stopPeerVideoMixer(InterfaceC09350Kg interfaceC09350Kg) {
        C03381 c03381;
        VideoStreamsManager videoStreamsManager;
        if (interfaceC09350Kg instanceof C03381) {
            c03381 = (C03381) interfaceC09350Kg;
            int i = c03381.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03381.label = i - Integer.MIN_VALUE;
            } else {
                c03381 = new C03381(interfaceC09350Kg);
            }
        }
        Object obj = c03381.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c03381.label;
        if (i2 == 0) {
            C0AX.A01(obj);
            IHeraVideoBridge iHeraVideoBridge = this.videoBridge;
            c03381.L$0 = this;
            c03381.label = 1;
            if (iHeraVideoBridge.deinitPeerVideoProxy(c03381) == c0ay) {
                return c0ay;
            }
            videoStreamsManager = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return C0Es.A00;
            }
            videoStreamsManager = (VideoStreamsManager) c03381.L$0;
            C0AX.A01(obj);
        }
        RawVideoMixer rawVideoMixer = videoStreamsManager.peerVideoMixer;
        c03381.L$0 = null;
        c03381.label = 2;
        if (rawVideoMixer.stop(c03381) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object stopReceivingFromClient(int i, InterfaceC09350Kg interfaceC09350Kg) {
        C03391 c03391;
        if (interfaceC09350Kg instanceof C03391) {
            c03391 = (C03391) interfaceC09350Kg;
            int i2 = c03391.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03391.label = i2 - Integer.MIN_VALUE;
            } else {
                c03391 = new C03391(interfaceC09350Kg);
            }
        }
        Object obj = c03391.result;
        int i3 = c03391.label;
        if (i3 == 0) {
            C0AX.A01(obj);
            WarpLog.Companion.m478d(TAG, AbstractC10760Rg.A0V("stop receiving from client camera on remoteNodeId ", i));
            RemoteClientVideoState remoteClientVideoState = (RemoteClientVideoState) this.remoteClients.get(new Integer(i));
            if (remoteClientVideoState != null) {
                setCameraEnabled(i, false);
                c03391.L$0 = this;
                c03391.I$0 = i;
                c03391.label = 1;
                remoteClientVideoState.deinitReceiver(c03391);
            }
        } else {
            if (i3 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }

    public final class Companion {

        public abstract /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[EnumC52197Pff.values().length];
                try {
                    AbstractC36437HSs.A1T(EnumC52197Pff.A03, iArr);
                } catch (NoSuchFieldError unused) {
                }
                try {
                    AbstractC36437HSs.A1U(EnumC52197Pff.A08, iArr);
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int getZOrderForClient(int i) {
            EnumC52197Pff enumC52197Pff = (EnumC52197Pff) AbstractC93744aC.A0h(EnumC52197Pff.A00, i);
            if (enumC52197Pff == null) {
                return -1;
            }
            int iOrdinal = enumC52197Pff.ordinal();
            if (iOrdinal != 1) {
                return iOrdinal == 0 ? 100 : -1;
            }
            return 0;
        }

        public Companion() {
        }
    }

    public final class RemoteClientVideoState {
        public boolean cameraEnabled;
        public AbstractC51863P6w cameraMixerInput;
        public boolean firstFrameRendered;
        public final InterfaceC55829RqR mediaFactory;
        public final int remoteNodeId;
        public final /* synthetic */ VideoStreamsManager this$0;
        public final IVideoSender videoForwardSender;
        public IVideoReceiver videoReceiver;
        public final IVideoSender videoSender;

        public RemoteClientVideoState(VideoStreamsManager videoStreamsManager, int i, InterfaceC55829RqR interfaceC55829RqR, boolean z) {
            C24750yX.A0G(interfaceC55829RqR, 3);
            this.this$0 = videoStreamsManager;
            this.remoteNodeId = i;
            this.mediaFactory = interfaceC55829RqR;
            this.cameraEnabled = z;
            InterfaceC55921RsP interfaceC55921RsPCreateMediaSender = interfaceC55829RqR.createMediaSender(i, videoStreamsManager.peerVideoMixer);
            C24750yX.A0K(interfaceC55921RsPCreateMediaSender, "null cannot be cast to non-null type com.facebook.wearable.common.comms.rtc.hera.intf.IVideoSender");
            IVideoSender iVideoSender = (IVideoSender) interfaceC55921RsPCreateMediaSender;
            iVideoSender.setEnableResScaling(true);
            this.videoSender = iVideoSender;
            InterfaceC55921RsP interfaceC55921RsPCreateMediaSender2 = interfaceC55829RqR.createMediaSender(i + 1, videoStreamsManager.videoForwardMixer);
            C24750yX.A0K(interfaceC55921RsPCreateMediaSender2, "null cannot be cast to non-null type com.facebook.wearable.common.comms.rtc.hera.intf.IVideoSender");
            this.videoForwardSender = (IVideoSender) interfaceC55921RsPCreateMediaSender2;
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object deinitForwardSender(InterfaceC09350Kg interfaceC09350Kg) {
            VideoStreamsManager$RemoteClientVideoState$deinitForwardSender$1 videoStreamsManager$RemoteClientVideoState$deinitForwardSender$1;
            RemoteClientVideoState remoteClientVideoState;
            if (interfaceC09350Kg instanceof VideoStreamsManager$RemoteClientVideoState$deinitForwardSender$1) {
                videoStreamsManager$RemoteClientVideoState$deinitForwardSender$1 = (VideoStreamsManager$RemoteClientVideoState$deinitForwardSender$1) interfaceC09350Kg;
                int i = videoStreamsManager$RemoteClientVideoState$deinitForwardSender$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    videoStreamsManager$RemoteClientVideoState$deinitForwardSender$1.label = i - Integer.MIN_VALUE;
                } else {
                    videoStreamsManager$RemoteClientVideoState$deinitForwardSender$1 = new VideoStreamsManager$RemoteClientVideoState$deinitForwardSender$1(this, interfaceC09350Kg);
                }
            }
            Object obj = videoStreamsManager$RemoteClientVideoState$deinitForwardSender$1.result;
            C0AY c0ay = C0AY.A02;
            int i2 = videoStreamsManager$RemoteClientVideoState$deinitForwardSender$1.label;
            if (i2 == 0) {
                C0AX.A01(obj);
                this.videoForwardSender.deactivate();
                this.this$0.remoteVideoEndpoint.removeLocalVideoSender(this.videoForwardSender);
                IHeraVideoBridge iHeraVideoBridge = this.this$0.videoBridge;
                videoStreamsManager$RemoteClientVideoState$deinitForwardSender$1.L$0 = this;
                videoStreamsManager$RemoteClientVideoState$deinitForwardSender$1.label = 1;
                if (iHeraVideoBridge.deinitForwardVideoProxy(videoStreamsManager$RemoteClientVideoState$deinitForwardSender$1) == c0ay) {
                    return c0ay;
                }
                remoteClientVideoState = this;
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                remoteClientVideoState = (RemoteClientVideoState) videoStreamsManager$RemoteClientVideoState$deinitForwardSender$1.L$0;
                C0AX.A01(obj);
            }
            RawVideoMixer rawVideoMixer = remoteClientVideoState.this$0.videoForwardMixer;
            videoStreamsManager$RemoteClientVideoState$deinitForwardSender$1.L$0 = null;
            videoStreamsManager$RemoteClientVideoState$deinitForwardSender$1.label = 2;
            if (rawVideoMixer.stop(videoStreamsManager$RemoteClientVideoState$deinitForwardSender$1) == c0ay) {
                return c0ay;
            }
            return C0Es.A00;
        }

        public final Object deinitReceiver(InterfaceC09350Kg interfaceC09350Kg) {
            AbstractC51863P6w abstractC51863P6w = this.cameraMixerInput;
            if (abstractC51863P6w != null) {
                abstractC51863P6w.A00(false);
                abstractC51863P6w.release();
            }
            this.cameraMixerInput = null;
            IVideoReceiver iVideoReceiver = this.videoReceiver;
            if (iVideoReceiver != null) {
                VideoStreamsManager videoStreamsManager = this.this$0;
                this.firstFrameRendered = false;
                videoStreamsManager.firstFrameSentToPeer = false;
                videoStreamsManager.firstFrameReceived = false;
                iVideoReceiver.setFrameListener(null);
                iVideoReceiver.disconnect();
                videoStreamsManager.remoteVideoEndpoint.removeLocalVideoReceiver(iVideoReceiver);
                videoStreamsManager.logCallMediaStreamSessionEnded(videoStreamsManager.currentCallId);
            }
            this.videoReceiver = null;
            return C0Es.A00;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object deinitSenderReceiver(InterfaceC09350Kg interfaceC09350Kg) {
            C0328x4dacf1d0 c0328x4dacf1d0;
            RemoteClientVideoState remoteClientVideoState;
            if (interfaceC09350Kg instanceof C0328x4dacf1d0) {
                c0328x4dacf1d0 = (C0328x4dacf1d0) interfaceC09350Kg;
                int i = c0328x4dacf1d0.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0328x4dacf1d0.label = i - Integer.MIN_VALUE;
                } else {
                    c0328x4dacf1d0 = new C0328x4dacf1d0(this, interfaceC09350Kg);
                }
            }
            Object obj = c0328x4dacf1d0.result;
            int i2 = c0328x4dacf1d0.label;
            if (i2 == 0) {
                C0AX.A01(obj);
                c0328x4dacf1d0.L$0 = this;
                c0328x4dacf1d0.label = 1;
                deinitReceiver(c0328x4dacf1d0);
                remoteClientVideoState = this;
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                remoteClientVideoState = (RemoteClientVideoState) c0328x4dacf1d0.L$0;
                C0AX.A01(obj);
            }
            remoteClientVideoState.videoSender.deactivate();
            remoteClientVideoState.this$0.remoteVideoEndpoint.removeLocalVideoSender(remoteClientVideoState.videoSender);
            return C0Es.A00;
        }

        public final boolean getCameraEnabled() {
            return this.cameraEnabled;
        }

        public final AbstractC51863P6w getCameraMixerInput() {
            return this.cameraMixerInput;
        }

        public final String getDebugStats() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("VSend:");
            IVideoSender iVideoSender = this.videoSender;
            sbA0k.append(iVideoSender != null ? iVideoSender.getDebugStats() : "no sender");
            sbA0k.append('\n');
            sbA0k.append("VReceive:");
            IVideoReceiver iVideoReceiver = this.videoReceiver;
            sbA0k.append(iVideoReceiver != null ? iVideoReceiver.getDebugStats() : "no receiver");
            sbA0k.append('\n');
            sbA0k.append("VForward:");
            sbA0k.append(this.videoForwardSender.getDebugStats());
            sbA0k.append('\n');
            return C24750yX.A03(sbA0k);
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object initAndStartForwardSender(InterfaceC09350Kg interfaceC09350Kg) {
            C0329xa1daf8de c0329xa1daf8de;
            RemoteClientVideoState remoteClientVideoState;
            if (interfaceC09350Kg instanceof C0329xa1daf8de) {
                c0329xa1daf8de = (C0329xa1daf8de) interfaceC09350Kg;
                int i = c0329xa1daf8de.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0329xa1daf8de.label = i - Integer.MIN_VALUE;
                } else {
                    c0329xa1daf8de = new C0329xa1daf8de(this, interfaceC09350Kg);
                }
            }
            Object obj = c0329xa1daf8de.result;
            C0AY c0ay = C0AY.A02;
            int i2 = c0329xa1daf8de.label;
            if (i2 == 0) {
                C0AX.A01(obj);
                RawVideoMixer rawVideoMixer = this.this$0.videoForwardMixer;
                c0329xa1daf8de.L$0 = this;
                c0329xa1daf8de.label = 1;
                if (rawVideoMixer.start(c0329xa1daf8de) == c0ay) {
                    return c0ay;
                }
                remoteClientVideoState = this;
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    remoteClientVideoState = (RemoteClientVideoState) c0329xa1daf8de.L$0;
                    C0AX.A01(obj);
                    InterfaceC55922RsQ interfaceC55922RsQ = remoteClientVideoState.this$0.remoteVideoEndpoint;
                    IVideoSender iVideoSender = remoteClientVideoState.videoForwardSender;
                    interfaceC55922RsQ.addLocalVideoSender(iVideoSender, remoteClientVideoState.remoteNodeId, iVideoSender.getStreamId());
                    remoteClientVideoState.videoForwardSender.activate();
                    return C0Es.A00;
                }
                remoteClientVideoState = (RemoteClientVideoState) c0329xa1daf8de.L$0;
                C0AX.A01(obj);
            }
            VideoStreamsManager videoStreamsManager = remoteClientVideoState.this$0;
            IHeraVideoBridge iHeraVideoBridge = videoStreamsManager.videoBridge;
            RawVideoMixer rawVideoMixer2 = videoStreamsManager.videoForwardMixer;
            c0329xa1daf8de.L$0 = remoteClientVideoState;
            c0329xa1daf8de.label = 2;
            if (iHeraVideoBridge.maybeInitForwardVideoProxy(rawVideoMixer2, c0329xa1daf8de) == c0ay) {
                return c0ay;
            }
            InterfaceC55922RsQ interfaceC55922RsQ2 = remoteClientVideoState.this$0.remoteVideoEndpoint;
            IVideoSender iVideoSender2 = remoteClientVideoState.videoForwardSender;
            interfaceC55922RsQ2.addLocalVideoSender(iVideoSender2, remoteClientVideoState.remoteNodeId, iVideoSender2.getStreamId());
            remoteClientVideoState.videoForwardSender.activate();
            return C0Es.A00;
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x00cf  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object initAndStartReceiver(VideoConfig videoConfig, String str, InterfaceC09350Kg interfaceC09350Kg) {
            C0330x4d9caee5 c0330x4d9caee5;
            RemoteClientVideoState remoteClientVideoState;
            if (interfaceC09350Kg instanceof C0330x4d9caee5) {
                c0330x4d9caee5 = (C0330x4d9caee5) interfaceC09350Kg;
                int i = c0330x4d9caee5.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0330x4d9caee5.label = i - Integer.MIN_VALUE;
                } else {
                    c0330x4d9caee5 = new C0330x4d9caee5(this, interfaceC09350Kg);
                }
            }
            Object objA00 = c0330x4d9caee5.result;
            C0AY c0ay = C0AY.A02;
            int i2 = c0330x4d9caee5.label;
            if (i2 == 0) {
                C0AX.A01(objA00);
                if (this.cameraMixerInput == null) {
                    RawVideoMixer rawVideoMixer = this.this$0.cameraVideoMixer;
                    c0330x4d9caee5.L$0 = this;
                    c0330x4d9caee5.L$1 = videoConfig;
                    c0330x4d9caee5.L$2 = str;
                    c0330x4d9caee5.label = 1;
                    objA00 = Log.A00("Hera.RawVideoMixer", "addSurfaceInput()", c0330x4d9caee5, new C43309Kct(rawVideoMixer, null, 1));
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                    remoteClientVideoState = this;
                }
                return C0Es.A00;
            }
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            str = (String) c0330x4d9caee5.L$2;
            videoConfig = (VideoConfig) c0330x4d9caee5.L$1;
            remoteClientVideoState = (RemoteClientVideoState) c0330x4d9caee5.L$0;
            C0AX.A01(objA00);
            AbstractC51863P6w abstractC51863P6w = (AbstractC51863P6w) objA00;
            C22457Alx c22457Alx = new C22457Alx(VideoStreamsManager.Companion.getZOrderForClient(remoteClientVideoState.remoteNodeId), 23, abstractC51863P6w);
            if (!(abstractC51863P6w instanceof C51861P6u)) {
                throw new NullPointerException("context");
            }
            C51861P6u c51861P6u = (C51861P6u) abstractC51863P6w;
            c51861P6u.A05.A04.A04(c51861P6u, c22457Alx);
            abstractC51863P6w.A00(remoteClientVideoState.cameraEnabled);
            remoteClientVideoState.cameraMixerInput = abstractC51863P6w;
            VideoStreamsManager videoStreamsManager = remoteClientVideoState.this$0;
            InterfaceC55830RqS interfaceC55830RqSCreateMediaReceiver = remoteClientVideoState.mediaFactory.createMediaReceiver(remoteClientVideoState.remoteNodeId, abstractC51863P6w, videoStreamsManager.onEncodedVideoFrameCallback, null, new C0331xebeb142(remoteClientVideoState, videoStreamsManager, str), false, false);
            C24750yX.A0K(interfaceC55830RqSCreateMediaReceiver, "null cannot be cast to non-null type com.facebook.wearable.common.comms.rtc.hera.intf.IVideoReceiver");
            IVideoReceiver iVideoReceiver = (IVideoReceiver) interfaceC55830RqSCreateMediaReceiver;
            remoteClientVideoState.videoReceiver = iVideoReceiver;
            remoteClientVideoState.this$0.remoteVideoEndpoint.addLocalVideoReceiver(iVideoReceiver, remoteClientVideoState.remoteNodeId, iVideoReceiver.getStreamId());
            iVideoReceiver.connect(new Integer(videoConfig.initWidth), new Integer(videoConfig.initHeight), new Integer(videoConfig.initFps), new Integer(videoConfig.initBitrate), new Integer(videoConfig.iframeInterval), null, null, null);
            return C0Es.A00;
        }

        public final Object initAndStartSender(InterfaceC09350Kg interfaceC09350Kg) {
            InterfaceC55922RsQ interfaceC55922RsQ = this.this$0.remoteVideoEndpoint;
            IVideoSender iVideoSender = this.videoSender;
            interfaceC55922RsQ.addLocalVideoSender(iVideoSender, this.remoteNodeId, iVideoSender.getStreamId());
            this.videoSender.activate();
            return C0Es.A00;
        }

        public final void setCameraEnabled(boolean z) {
            this.cameraEnabled = z;
        }

        public final void setCameraMixerInput(AbstractC51863P6w abstractC51863P6w) {
            this.cameraMixerInput = abstractC51863P6w;
        }

        public /* synthetic */ RemoteClientVideoState(VideoStreamsManager videoStreamsManager, int i, InterfaceC55829RqR interfaceC55829RqR, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(videoStreamsManager, i, interfaceC55829RqR, (i2 & 4) != 0 ? false : z);
        }
    }

    /* renamed from: com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager$startClientCameraReceiver$3 */
    public final class C03363 extends C0RQ implements Function0 {
        public final /* synthetic */ String $callId;
        public final /* synthetic */ int $remoteNodeId;
        public final /* synthetic */ VideoStreamsManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03363(int i, VideoStreamsManager videoStreamsManager, String str) {
            super(0);
            this.$remoteNodeId = i;
            this.this$0 = videoStreamsManager;
            this.$callId = str;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m583invoke() {
            String strA0V = AbstractC10760Rg.A0V("REMOTE_CLIENT_NOT_EXISTS, remoteNodeId:", this.$remoteNodeId);
            WarpLog.Companion.m481e(VideoStreamsManager.TAG, AbstractC10760Rg.A0Z("Failed to start receiving from client, reason: ", strA0V), new String[0]);
            this.this$0.eventLogger.handleSoftErrorMessage(this.$callId, "START_RECEIVER", strA0V);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m583invoke();
            return C0Es.A00;
        }
    }
}
