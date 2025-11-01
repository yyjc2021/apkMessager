package com.facebook.wearable.common.comms.hera.host.camera;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.wearable.common.comms.hera.host.camera.core.HeraHostCameraSurfaceAdapter;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraHost;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC36435HSq;
import p000X.C03R;
import p000X.C0RQ;
import p000X.C0RU;
import p000X.C18960nH;
import p000X.C24750yX;
import p000X.InterfaceC56152Rwr;
import p000X.L6K;
import p000X.R6C;

/* loaded from: classes10.dex */
public final class HeraMessengerLiteCameraCoordinator {
    public static IHeraHost heraHost;
    public static HeraHostCameraSurfaceAdapter input;
    public static Function0 toHostCamera;
    public static Function0 toWearableCamera;
    public static final HeraMessengerLiteCameraCoordinator INSTANCE = new HeraMessengerLiteCameraCoordinator();
    public static final AtomicBoolean initialized = AbstractC36435HSq.A1K(false);
    public static final AtomicBoolean isCameraOn = AbstractC36435HSq.A1K(false);

    /* renamed from: com.facebook.wearable.common.comms.hera.host.camera.HeraMessengerLiteCameraCoordinator$configureCameraPipeline$1 */
    public final class C02781 extends C0RQ implements Function0 {
        public final /* synthetic */ L6K $previewController;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02781(L6K l6k) {
            super(0);
            this.$previewController = l6k;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            this.$previewController.enable(true);
            return true;
        }
    }

    /* renamed from: com.facebook.wearable.common.comms.hera.host.camera.HeraMessengerLiteCameraCoordinator$configureCameraPipeline$2 */
    public final class C02792 extends C0RQ implements Function0 {
        public final /* synthetic */ L6K $previewController;
        public final /* synthetic */ InterfaceC56152Rwr $surfacePipeComponent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02792(L6K l6k, InterfaceC56152Rwr interfaceC56152Rwr) {
            super(0);
            this.$previewController = l6k;
            this.$surfacePipeComponent = interfaceC56152Rwr;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String str;
            IHeraHost iHeraHost = HeraMessengerLiteCameraCoordinator.heraHost;
            if (iHeraHost != null) {
                IHeraCallManager callManager = iHeraHost.getCallManager();
                boolean z = false;
                if (callManager != null) {
                    L6K l6k = this.$previewController;
                    InterfaceC56152Rwr interfaceC56152Rwr = this.$surfacePipeComponent;
                    l6k.enable(false);
                    HeraHostCameraSurfaceAdapter heraHostCameraSurfaceAdapter = HeraMessengerLiteCameraCoordinator.input;
                    str = "input";
                    if (heraHostCameraSurfaceAdapter != null) {
                        heraHostCameraSurfaceAdapter.release();
                        HeraHostCameraSurfaceAdapter heraHostCameraSurfaceAdapter2 = HeraMessengerLiteCameraCoordinator.input;
                        if (heraHostCameraSurfaceAdapter2 != null) {
                            heraHostCameraSurfaceAdapter2.initNewSurface();
                            callManager.getCurrentDesiredCamera();
                            HeraHostCameraSurfaceAdapter heraHostCameraSurfaceAdapter3 = HeraMessengerLiteCameraCoordinator.input;
                            if (heraHostCameraSurfaceAdapter3 != null) {
                                R6C glInput = heraHostCameraSurfaceAdapter3.getGlInput();
                                HeraHostCameraSurfaceAdapter heraHostCameraSurfaceAdapter4 = HeraMessengerLiteCameraCoordinator.input;
                                if (heraHostCameraSurfaceAdapter4 != null) {
                                    interfaceC56152Rwr.D01(heraHostCameraSurfaceAdapter4.width, heraHostCameraSurfaceAdapter4.height, glInput);
                                    z = true;
                                }
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
            }
            str = "heraHost";
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    public final void configureCameraPipeline(IHeraHost iHeraHost, L6K l6k, InterfaceC56152Rwr interfaceC56152Rwr) {
        boolean zA0V = C24750yX.A0V(iHeraHost, l6k);
        C24750yX.A0G(interfaceC56152Rwr, 2);
        AtomicBoolean atomicBoolean = initialized;
        if (atomicBoolean.get()) {
            return;
        }
        heraHost = iHeraHost;
        input = new HeraHostCameraSurfaceAdapter(iHeraHost);
        C02781 c02781 = new C02781(l6k);
        toHostCamera = c02781;
        C02792 c02792 = new C02792(l6k, interfaceC56152Rwr);
        toWearableCamera = c02792;
        iHeraHost.configureCameraSourcesCallback(c02781, c02792);
        atomicBoolean.set(zA0V);
    }

    public final void onLiteCameraDestroyed(FbUserSession fbUserSession) {
        String str;
        AtomicBoolean atomicBoolean = initialized;
        if (!atomicBoolean.get()) {
            C18960nH.A0F(HeraMessengerLiteCameraCoordinatorKt.TAG, "HeraLiteCameraCoordinator not initialized upon lite camera destroyed");
            return;
        }
        atomicBoolean.set(false);
        HeraHostCameraSurfaceAdapter heraHostCameraSurfaceAdapter = input;
        if (heraHostCameraSurfaceAdapter == null) {
            str = "input";
        } else {
            heraHostCameraSurfaceAdapter.release();
            IHeraHost iHeraHost = heraHost;
            if (iHeraHost != null) {
                iHeraHost.configureCameraSourcesCallback(null, null);
                return;
            }
            str = "heraHost";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public final void onLiteCameraStarted(L6K l6k, Context context, int i) {
        String str;
        C24750yX.A0G(l6k, 0);
        isCameraOn.compareAndSet(false, true);
        IHeraHost iHeraHost = heraHost;
        if (iHeraHost != null) {
            IHeraCallManager callManager = iHeraHost.getCallManager();
            if (callManager != null) {
                if (callManager.isWearableCameraEnabled()) {
                    C03R currentDesiredCamera = callManager.getCurrentDesiredCamera();
                    String str2 = (String) currentDesiredCamera.first;
                    Object obj = currentDesiredCamera.second;
                    if (str2 != null && !str2.equals(ConstantsKt.DEVICE_ID_HOST) && str2.length() > 0 && obj != null) {
                        Function0 function0 = toWearableCamera;
                        if (function0 != null) {
                            function0.invoke();
                            return;
                        }
                        str = "toWearableCamera";
                    }
                }
                l6k.enable(true);
                return;
            }
            return;
        }
        str = "heraHost";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public final void onLiteCameraStopped(FbUserSession fbUserSession) {
        if (!initialized.get()) {
            C18960nH.A0F(HeraMessengerLiteCameraCoordinatorKt.TAG, "HeraLiteCameraCoordinator not initialized upon lite camera stopped");
            return;
        }
        HeraHostCameraSurfaceAdapter heraHostCameraSurfaceAdapter = input;
        if (heraHostCameraSurfaceAdapter == null) {
            C24750yX.A0O("input");
            throw C0RU.createAndThrow();
        }
        heraHostCameraSurfaceAdapter.release();
    }
}
