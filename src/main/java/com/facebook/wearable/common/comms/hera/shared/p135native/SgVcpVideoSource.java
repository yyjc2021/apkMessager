package com.facebook.wearable.common.comms.hera.shared.p135native;

import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.facebook.jni.HybridData;
import com.facebook.wearable.common.comms.hera.shared.soloader.HeraNativeLoader;
import com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC061004r;
import p000X.AbstractC269016z;
import p000X.AbstractC41821JoE;
import p000X.AnonymousClass001;
import p000X.C0Es;
import p000X.C0VW;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C18N;
import p000X.C24420xj;
import p000X.C24750yX;
import p000X.C51215On6;
import p000X.InterfaceC09350Kg;
import p000X.SurfaceHolderCallbackC54153QxF;

/* loaded from: classes10.dex */
public final class SgVcpVideoSource implements IRawVideoSource {
    public static final Companion Companion = new Companion();
    public final C0WC activeFlow;
    public final C0WF isVideoSourceActive;
    public final HybridData mHybridData;
    public Function1 onCameraErrorCallback;
    public Function0 onCaptureStartedCallback;
    public final C51215On6 previewViewSink;
    public final boolean shouldExpectPreviewSurface;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public final class CameraError {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CameraError[] $VALUES;
        public static final CameraError INTERNAL_ERROR = new CameraError("INTERNAL_ERROR", 0);
        public static final CameraError DOWNSCALE_ERROR = new CameraError("DOWNSCALE_ERROR", 1);
        public static final CameraError TAMPER_WARNING = new CameraError("TAMPER_WARNING", 2);
        public static final CameraError TAMPER_ERROR = new CameraError("TAMPER_ERROR", 3);
        public static final CameraError HINGE_CLOSED = new CameraError("HINGE_CLOSED", 4);

        public static final /* synthetic */ CameraError[] $values() {
            return new CameraError[]{INTERNAL_ERROR, DOWNSCALE_ERROR, TAMPER_WARNING, TAMPER_ERROR, HINGE_CLOSED};
        }

        static {
            CameraError[] cameraErrorArr$values = $values();
            $VALUES = cameraErrorArr$values;
            $ENTRIES = AbstractC269016z.A00(cameraErrorArr$values);
        }

        public CameraError(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static CameraError valueOf(String str) {
            return (CameraError) Enum.valueOf(CameraError.class, str);
        }

        public static CameraError[] values() {
            return (CameraError[]) $VALUES.clone();
        }
    }

    public SgVcpVideoSource(boolean z) {
        this.shouldExpectPreviewSurface = z;
        HeraNativeLoader.load();
        this.mHybridData = initHybrid(z);
        this.previewViewSink = new C51215On6(new SgVcpVideoSource$previewViewSink$1(this));
        C0VW c0vw = new C0VW(C18N.A0g());
        this.activeFlow = c0vw;
        this.isVideoSourceActive = c0vw;
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    public static Object getPreviewView$delegate(SgVcpVideoSource sgVcpVideoSource) {
        return new C24420xj(C51215On6.class, sgVcpVideoSource.previewViewSink, "view", "getView()Landroid/view/SurfaceView;");
    }

    private final native HybridData initHybrid(boolean z);

    public static final native boolean isAvailable();

    private final void onCameraError(int i) {
        try {
            CameraError cameraError = (CameraError) AbstractC061004r.A04(CameraError.values(), i);
            if (cameraError == null) {
                cameraError = CameraError.INTERNAL_ERROR;
            }
            Function1 function1 = this.onCameraErrorCallback;
            if (function1 != null) {
                function1.invoke(cameraError);
            }
        } catch (Throwable th) {
            UtilsKt.handleUncaughtException(th);
        }
    }

    private final void onCaptureStarted() {
        try {
            Function0 function0 = this.onCaptureStartedCallback;
            if (function0 != null) {
                function0.invoke();
            }
        } catch (Throwable th) {
            UtilsKt.handleUncaughtException(th);
        }
    }

    private final native void releaseNative();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void setPreviewSurface(Surface surface);

    private final native void startNative();

    private final native void stopNative();

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource
    public void addOutput(IRawVideoSource.Output output) {
        throw AnonymousClass001.A0q("addOutput not supported");
    }

    public final Function1 getOnCameraErrorCallback() {
        return this.onCameraErrorCallback;
    }

    public final Function0 getOnCaptureStartedCallback() {
        return this.onCaptureStartedCallback;
    }

    public SurfaceView getPreviewView() {
        return this.previewViewSink.A01;
    }

    public C0WF isVideoSourceActive() {
        return this.isVideoSourceActive;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource
    public Object release(InterfaceC09350Kg interfaceC09350Kg) {
        this.activeFlow.D60(C18N.A0g());
        releaseNative();
        return C0Es.A00;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource
    public void releaseBlocking() {
        AbstractC41821JoE.releaseBlocking(this);
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource
    public void removeOutput(IRawVideoSource.Output output) {
        throw AnonymousClass001.A0q("removeOutput not supported");
    }

    public final void setOnCameraErrorCallback(Function1 function1) {
        this.onCameraErrorCallback = function1;
    }

    public final void setOnCaptureStartedCallback(Function0 function0) {
        this.onCaptureStartedCallback = function0;
    }

    public void setPreviewView(SurfaceView surfaceView) {
        C51215On6 c51215On6 = this.previewViewSink;
        C51215On6.A00(c51215On6);
        c51215On6.A01 = null;
        c51215On6.A02 = null;
        if (surfaceView != null) {
            Surface surface = surfaceView.getHolder().getSurface();
            if (surface != null && surface.isValid()) {
                SurfaceHolderCallbackC54153QxF surfaceHolderCallbackC54153QxF = c51215On6.A04;
                SurfaceHolder holder = surfaceView.getHolder();
                C24750yX.A0C(holder);
                surfaceHolderCallbackC54153QxF.surfaceCreated(holder);
            }
            SurfaceHolder holder2 = surfaceView.getHolder();
            if (holder2 != null) {
                holder2.addCallback(c51215On6.A04);
            }
            c51215On6.A01 = surfaceView;
        }
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource
    public Object start(InterfaceC09350Kg interfaceC09350Kg) {
        this.activeFlow.D60(AnonymousClass001.A0K());
        startNative();
        return C0Es.A00;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource
    public void startBlocking() {
        AbstractC41821JoE.startBlocking(this);
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource
    public Object stop(InterfaceC09350Kg interfaceC09350Kg) {
        this.activeFlow.D60(C18N.A0g());
        stopNative();
        return C0Es.A00;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource
    public void stopBlocking() {
        AbstractC41821JoE.stopBlocking(this);
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final boolean isAvailable() {
            return SgVcpVideoSource.isAvailable();
        }

        public Companion() {
        }
    }
}
