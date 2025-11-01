package p000X;

import android.graphics.Matrix;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.audiograph.AudioGraphClientProvider;
import com.facebook.rsys.rtc.RSVideoFrame;
import com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import org.webrtc.JavaI420Buffer;
import org.webrtc.VideoFrame;
import org.webrtc.legacy.SurfaceTextureHelper;
import org.webrtc.legacy.videoengine.ARGBBuffer;
import org.webrtc.legacy.videoengine.NV21Buffer;
import org.webrtc.legacy.videoengine.YUV420888Buffer;
import redex.C$StoreFenceHelper;

/* renamed from: X.8MW */
/* loaded from: classes5.dex */
public final class C8MW implements InterfaceC22235AiE, RtcCameraViewCoordinator {
    public Runnable A00;
    public QK6 A01;
    public SurfaceTextureHelper A02;
    public AudioGraphClientProvider A03;
    public RtcCameraViewCoordinator A04;
    public Function0 A05 = C8MX.A00;
    public final C273418w A06;
    public final C1Ae A07;
    public volatile InterfaceC21936Acv A08;

    public C8MW(C1Ae c1Ae) {
        this.A07 = c1Ae;
        this.A06 = C273318u.A03(c1Ae.A00.A00, 65552);
    }

    @Override // com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator
    public void CwQ(AudioGraphClientProvider audioGraphClientProvider) {
        this.A03 = audioGraphClientProvider;
        RtcCameraViewCoordinator rtcCameraViewCoordinator = this.A04;
        if (rtcCameraViewCoordinator != null) {
            rtcCameraViewCoordinator.CwQ(audioGraphClientProvider);
        }
    }

    @Override // p000X.InterfaceC22235AiE
    public void D0J(Callable callable) {
        this.A05 = callable != null ? new C55321RfK(callable, 44) : AXP.A00;
    }

    @Override // p000X.InterfaceC22235AiE
    public SurfaceTextureHelper getSurfaceTextureHelper() {
        SurfaceTextureHelper surfaceTextureHelper = this.A02;
        if (surfaceTextureHelper != null) {
            return surfaceTextureHelper;
        }
        SurfaceTextureHelper surfaceTextureHelperCreate = SurfaceTextureHelper.create("LegacyMediaCaptureSink", null);
        this.A02 = surfaceTextureHelperCreate;
        this.A00 = new API(this);
        return surfaceTextureHelperCreate;
    }

    @Override // p000X.InterfaceC22235AiE
    public boolean hasSharedGlContext() {
        return false;
    }

    @Override // p000X.InterfaceC22235AiE
    public void onCapturedFrameARGB(ARGBBuffer aRGBBuffer, int i, int i2) {
        throw AnonymousClass001.A0q("ARGBBuffer type is not supported.");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0026  */
    @Override // p000X.InterfaceC22235AiE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCapturedFrameNV21(NV21Buffer nV21Buffer) {
        boolean z;
        InterfaceC21936Acv interfaceC21936Acv = this.A08;
        if (interfaceC21936Acv != null) {
            VideoFrame videoFrame = new VideoFrame(new org.webrtc.NV21Buffer(nV21Buffer.mData, nV21Buffer.width, nV21Buffer.height, null), nV21Buffer.mRotation, 0L);
            C80113nm c80113nmA00 = AbstractC79973nY.A00();
            if (c80113nmA00 != null) {
                z = C8JG.A03(c80113nmA00);
            }
            interfaceC21936Acv.BQ5(new RSVideoFrame(videoFrame, z, -1));
            videoFrame.release();
        }
    }

    @Override // p000X.InterfaceC22235AiE
    public void onCapturedFrameTex(int i, int i2, float[] fArr, int i3, long j, boolean z) {
        RSVideoFrame rSVideoFrame;
        long j2 = j;
        C24750yX.A0G(fArr, 2);
        InterfaceC21936Acv interfaceC21936Acv = this.A08;
        if (interfaceC21936Acv != null) {
            FbUserSession fbUserSession = C19p.A07;
            AbstractC93754aD.A1E(this.A06);
            if (!C18N.A1X(C1CO.A08(), 36324677316007736L) || (!C18N.A1X(C1CO.A08(), 36324677316073273L) && (!C18N.A1X(C1CO.A08(), 36324677316138810L) || !AbstractC165627oS.A1a(this.A05)))) {
                j2 = 0;
            }
            VideoFrame.TextureBuffer.Type type = VideoFrame.TextureBuffer.Type.OES;
            Matrix matrixA0D = AbstractC165647oU.A0D(fArr);
            SurfaceTextureHelper surfaceTextureHelper = this.A02;
            if (surfaceTextureHelper == null) {
                throw AnonymousClass001.A0O();
            }
            Handler handler = surfaceTextureHelper.handler;
            QK6 qk6 = this.A01;
            if (qk6 == null) {
                qk6 = new QK6();
                this.A01 = qk6;
            }
            VideoFrame videoFrame = new VideoFrame(new C55152RbI(matrixA0D, handler, new AWD(this.A00), type, qk6, i, i2, i, i2, i3), 0, j2);
            C80113nm c80113nmA00 = AbstractC79973nY.A00();
            if (c80113nmA00 != null && C8JG.A03(c80113nmA00)) {
                rSVideoFrame = new RSVideoFrame(videoFrame, true, 1);
            } else if (C1CO.A0C(36324677316007736L) && AbstractC165627oS.A1a(this.A05)) {
                rSVideoFrame = new RSVideoFrame();
                rSVideoFrame.refCount = new AtomicInteger(1);
                rSVideoFrame.mNativeHolder = RSVideoFrame.initNativeHolder(videoFrame, false, -1, 1);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                rSVideoFrame = new RSVideoFrame(videoFrame, false, -1);
            }
            interfaceC21936Acv.BQ5(rSVideoFrame);
            videoFrame.release();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f  */
    @Override // p000X.InterfaceC22235AiE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCapturedFrameYUV(YUV420888Buffer yUV420888Buffer) {
        boolean z;
        InterfaceC21936Acv interfaceC21936Acv = this.A08;
        if (interfaceC21936Acv != null) {
            int i = yUV420888Buffer.width;
            int i2 = yUV420888Buffer.height;
            VideoFrame videoFrame = new VideoFrame(JavaI420Buffer.A01(null, yUV420888Buffer.mYBuffer, yUV420888Buffer.mUBuffer, yUV420888Buffer.mVBuffer, i, i2, yUV420888Buffer.mYStride, yUV420888Buffer.mUStride, yUV420888Buffer.mVStride), yUV420888Buffer.mDeviceRotationDegrees, 0L);
            C80113nm c80113nmA00 = AbstractC79973nY.A00();
            if (c80113nmA00 != null) {
                z = C8JG.A03(c80113nmA00);
            }
            interfaceC21936Acv.BQ5(new RSVideoFrame(videoFrame, z, -1));
            videoFrame.release();
        }
    }

    @Override // p000X.InterfaceC22235AiE
    public void setCamera(RtcCameraViewCoordinator rtcCameraViewCoordinator) {
        this.A04 = rtcCameraViewCoordinator;
        if (rtcCameraViewCoordinator != null) {
            rtcCameraViewCoordinator.CwQ(this.A03);
        }
    }

    @Override // com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator
    public void suggestTargetFps(FbUserSession fbUserSession, int i) {
        C24750yX.A0G(fbUserSession, 0);
        RtcCameraViewCoordinator rtcCameraViewCoordinator = this.A04;
        if (rtcCameraViewCoordinator != null) {
            rtcCameraViewCoordinator.suggestTargetFps(fbUserSession, i);
        }
    }

    @Override // com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator
    public int suggestVideoCaptureSettings(int i, int i2, int i3) {
        RtcCameraViewCoordinator rtcCameraViewCoordinator = this.A04;
        if (rtcCameraViewCoordinator != null) {
            return rtcCameraViewCoordinator.suggestVideoCaptureSettings(i, i2, i3);
        }
        return 0;
    }

    @Override // com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator
    public void suggestVideoResolution(int i, int i2) {
        RtcCameraViewCoordinator rtcCameraViewCoordinator = this.A04;
        if (rtcCameraViewCoordinator != null) {
            rtcCameraViewCoordinator.suggestVideoResolution(i, i2);
        }
    }
}
