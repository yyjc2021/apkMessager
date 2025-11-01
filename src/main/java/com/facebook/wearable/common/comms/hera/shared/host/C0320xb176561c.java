package com.facebook.wearable.common.comms.hera.shared.host;

import com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager;
import com.facebook.wearable.common.util.queue.JobQueue;
import com.meta.warp.core.api.engine.camera.CameraHardware;
import com.meta.wearable.comms.calling.hera.engine.camera.FeatureCameraApi;
import com.meta.wearable.comms.calling.hera.engine.camera.FeatureCameraProviderProxy;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165627oS;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C24750yX;
import p000X.C4D0;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImpl$cameraProviderProxyImpl$1$switchCamera2$$inlined$runOnQueue$1", m489f = "HeraHostSharedImpl.kt", i = {}, m490l = {353}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImpl$cameraProviderProxyImpl$1$switchCamera2$$inlined$runOnQueue$1 */
/* loaded from: classes10.dex */
public final class C0320xb176561c extends C0NU implements Function2 {
    public final /* synthetic */ String $callId$inlined;
    public final /* synthetic */ String $currentCallId$inlined;
    public final /* synthetic */ CameraHardware $newCamera$inlined;
    public final /* synthetic */ CameraHardware $oldCamera$inlined;
    public int label;
    public final /* synthetic */ HeraHostSharedImpl this$0;
    public final /* synthetic */ HeraHostSharedImpl this$0$inline_fun;

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImpl$cameraProviderProxyImpl$1$switchCamera2$$inlined$runOnQueue$1$1", m489f = "HeraHostSharedImpl.kt", i = {}, m490l = {365, 376}, m491m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImpl$cameraProviderProxyImpl$1$switchCamera2$$inlined$runOnQueue$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends C0NU implements Function1 {
        public final /* synthetic */ String $callId$inlined;
        public final /* synthetic */ String $currentCallId$inlined;
        public final /* synthetic */ CameraHardware $newCamera$inlined;
        public final /* synthetic */ CameraHardware $oldCamera$inlined;
        public int label;
        public final /* synthetic */ HeraHostSharedImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InterfaceC09350Kg interfaceC09350Kg, HeraHostSharedImpl heraHostSharedImpl, CameraHardware cameraHardware, String str, CameraHardware cameraHardware2, String str2) {
            super(1, interfaceC09350Kg);
            this.this$0 = heraHostSharedImpl;
            this.$newCamera$inlined = cameraHardware;
            this.$callId$inlined = str;
            this.$oldCamera$inlined = cameraHardware2;
            this.$currentCallId$inlined = str2;
        }

        @Override // p000X.AbstractC09620Lt
        public final InterfaceC09350Kg create(InterfaceC09350Kg interfaceC09350Kg) {
            return new AnonymousClass1(interfaceC09350Kg, this.this$0, this.$newCamera$inlined, this.$callId$inlined, this.$oldCamera$inlined, this.$currentCallId$inlined);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(InterfaceC09350Kg interfaceC09350Kg) {
            return ((AnonymousClass1) create(interfaceC09350Kg)).invokeSuspend(C0Es.A00);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0049  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x00de  */
        @Override // p000X.AbstractC09620Lt
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NumberFormatException {
            CameraHardware cameraHardware;
            String str;
            String str2;
            String str3;
            CameraHardware cameraHardware2;
            String str4;
            CameraHardware cameraHardware3;
            CameraHardware cameraHardware4;
            CameraHardware cameraHardware5;
            C0AY c0ay = C0AY.A02;
            int i = this.label;
            if (i == 0) {
                C0AX.A01(obj);
                IHeraCallManager iHeraCallManager = this.this$0.callManager;
                if (iHeraCallManager != null) {
                    CameraHardware cameraHardware6 = this.$newCamera$inlined;
                    if (cameraHardware6 != null) {
                        str2 = cameraHardware6.deviceId_;
                        str3 = cameraHardware6.cameraId_;
                    } else {
                        str2 = null;
                        str3 = null;
                    }
                    iHeraCallManager.setPendingCamera(str2, str3);
                }
                FeatureCameraProviderProxy featureCameraProviderProxy = this.this$0.externalCameraProviderProxy;
                if (featureCameraProviderProxy != null) {
                    featureCameraProviderProxy.switchCamera2(this.$callId$inlined, this.$oldCamera$inlined, this.$newCamera$inlined);
                }
                CameraHardware cameraHardware7 = this.$oldCamera$inlined;
                if (cameraHardware7 != null && !cameraHardware7.equals(this.$newCamera$inlined) && !C24750yX.areEqual(this.$oldCamera$inlined.deviceId_, ConstantsKt.DEVICE_ID_HOST) && (cameraHardware = this.$oldCamera$inlined) != null && (str = cameraHardware.deviceId_) != null) {
                    int i2 = Integer.parseInt(str);
                    VideoStreamsManager videoStreamsManager = this.this$0.videoStreamsManager;
                    this.label = 1;
                    videoStreamsManager.stopReceivingFromClient(i2, this);
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    cameraHardware3 = this.$oldCamera$inlined;
                    if (cameraHardware3 == null && (cameraHardware5 = this.$newCamera$inlined) != null && cameraHardware5.deviceId_ != null) {
                        WarpLog.Companion companion = WarpLog.Companion;
                        companion.m478d(HeraHostSharedImplKt.TAG, "Switching between active cameras");
                        CameraHardware cameraHardware8 = this.$newCamera$inlined;
                        if (C24750yX.areEqual(cameraHardware8 != null ? cameraHardware8.deviceId_ : null, ConstantsKt.DEVICE_ID_HOST)) {
                            if (this.this$0.appLifecycleObserver.isAppBackgrounded()) {
                                companion.m478d(HeraHostSharedImplKt.TAG, "App is in background, turning camera off");
                                this.this$0.getEngine().getCameraApi().setCameraOn(this.$currentCallId$inlined, false);
                            } else {
                                Function0 function0 = this.this$0.toHostCamera;
                                if (function0 != null && AbstractC165627oS.A1a(function0)) {
                                    FeatureCameraApi cameraApi = this.this$0.getEngine().getCameraApi();
                                    String str5 = this.$currentCallId$inlined;
                                    CameraHardware cameraHardware9 = this.$newCamera$inlined;
                                    cameraApi.updateActiveCamera(str5, cameraHardware9.deviceId_, cameraHardware9.cameraId_);
                                    IHeraCallManager iHeraCallManager2 = this.this$0.callManager;
                                    if (iHeraCallManager2 != null) {
                                        iHeraCallManager2.setPendingCamera(null, null);
                                    }
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    sbA0k.append("Camera switched to : ");
                                    CameraHardware cameraHardware10 = this.$newCamera$inlined;
                                    sbA0k.append(cameraHardware10 != null ? cameraHardware10.deviceId_ : null);
                                    sbA0k.append('-');
                                    sbA0k.append(cameraHardware10 != null ? cameraHardware10.cameraId_ : null);
                                    companion.m483i(HeraHostSharedImplKt.TAG, AnonymousClass001.A0e(" successfully", sbA0k));
                                }
                            }
                            companion.m486w(HeraHostSharedImplKt.TAG, "Camera switch failed, cancelling camera activation", (Throwable) null);
                            this.this$0.getEngine().getCameraApi().cancelCameraActivation(this.$currentCallId$inlined);
                        } else {
                            CameraHardware cameraHardware11 = this.$newCamera$inlined;
                            companion.m478d(HeraHostSharedImplKt.TAG, AbstractC10760Rg.A0Z("Switching to wearable camera: ", cameraHardware11 != null ? cameraHardware11.deviceId_ : null));
                            Function0 function02 = this.this$0.toWearableCamera;
                            if (function02 == null || !AbstractC165627oS.A1a(function02)) {
                                companion.m486w(HeraHostSharedImplKt.TAG, "Camera switch failed, cancelling camera activation", (Throwable) null);
                                this.this$0.getEngine().getCameraApi().cancelCameraActivation(this.$currentCallId$inlined);
                            }
                        }
                    } else if (cameraHardware3 == null && (cameraHardware4 = this.$newCamera$inlined) != null && !C24750yX.areEqual(cameraHardware4.deviceId_, ConstantsKt.DEVICE_ID_HOST)) {
                        WarpLog.Companion.m478d(HeraHostSharedImplKt.TAG, "Video was off, enabling remote camera");
                        this.this$0.getEngine().getCameraApi().setCameraOn(this.$currentCallId$inlined, true);
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
            }
            CameraHardware cameraHardware12 = this.$newCamera$inlined;
            if (cameraHardware12 != null && !C24750yX.areEqual(cameraHardware12.deviceId_, ConstantsKt.DEVICE_ID_HOST) && (cameraHardware2 = this.$newCamera$inlined) != null && (str4 = cameraHardware2.deviceId_) != null) {
                int i3 = Integer.parseInt(str4);
                HeraHostSharedImpl heraHostSharedImpl = this.this$0;
                VideoStreamsManager videoStreamsManager2 = heraHostSharedImpl.videoStreamsManager;
                VideoStreamsManager.VideoConfig videoConfig = heraHostSharedImpl.clientVideoConfig;
                String str6 = this.$currentCallId$inlined;
                this.label = 2;
                if (videoStreamsManager2.startClientCameraReceiver(i3, videoConfig, str6, this) == c0ay) {
                    return c0ay;
                }
            }
            cameraHardware3 = this.$oldCamera$inlined;
            if (cameraHardware3 == null) {
                if (cameraHardware3 == null) {
                    WarpLog.Companion.m478d(HeraHostSharedImplKt.TAG, "Video was off, enabling remote camera");
                    this.this$0.getEngine().getCameraApi().setCameraOn(this.$currentCallId$inlined, true);
                }
            }
            return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0320xb176561c(HeraHostSharedImpl heraHostSharedImpl, InterfaceC09350Kg interfaceC09350Kg, HeraHostSharedImpl heraHostSharedImpl2, CameraHardware cameraHardware, String str, CameraHardware cameraHardware2, String str2) {
        super(2, interfaceC09350Kg);
        this.this$0$inline_fun = heraHostSharedImpl;
        this.this$0 = heraHostSharedImpl2;
        this.$newCamera$inlined = cameraHardware;
        this.$callId$inlined = str;
        this.$oldCamera$inlined = cameraHardware2;
        this.$currentCallId$inlined = str2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new C0320xb176561c(this.this$0$inline_fun, interfaceC09350Kg, this.this$0, this.$newCamera$inlined, this.$callId$inlined, this.$oldCamera$inlined, this.$currentCallId$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C4D0 c4d0, InterfaceC09350Kg interfaceC09350Kg) {
        return ((C0320xb176561c) create(c4d0, interfaceC09350Kg)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            JobQueue jobQueue = this.this$0$inline_fun.queue;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(null, this.this$0, this.$newCamera$inlined, this.$callId$inlined, this.$oldCamera$inlined, this.$currentCallId$inlined);
            this.label = 1;
            if (jobQueue.A00(this, anonymousClass1) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }
}
