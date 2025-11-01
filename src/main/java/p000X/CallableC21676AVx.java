package p000X;

import android.graphics.ImageFormat;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.SystemClock;
import android.util.Log;
import com.facebook.cameracore.camerasdk.common.CameraStateException;
import com.facebook.cameracore.camerasdk.fboptic.Camera1Device;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import redex.C$StoreFenceHelper;

/* renamed from: X.AVx, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class CallableC21676AVx implements Callable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ int A04;
    public final /* synthetic */ SurfaceTexture A05;
    public final /* synthetic */ C207549t7 A06;
    public final /* synthetic */ C175088Ff A07;
    public final /* synthetic */ boolean A08;

    public CallableC21676AVx(SurfaceTexture surfaceTexture, C207549t7 c207549t7, C175088Ff c175088Ff, int i, int i2, int i3, int i4, int i5, boolean z) {
        this.A07 = c175088Ff;
        this.A05 = surfaceTexture;
        this.A00 = i;
        this.A04 = i2;
        this.A03 = i3;
        this.A06 = c207549t7;
        this.A02 = i4;
        this.A01 = i5;
        this.A08 = z;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws CameraStateException, IOException {
        int[] iArrA05;
        Camera.Size previewSize;
        int i;
        C207269sa c207269sa;
        C207269sa c207269sa2;
        SystemClock.elapsedRealtime();
        C175088Ff c175088Ff = this.A07;
        if (c175088Ff.A0J == null) {
            throw AnonymousClass001.A0T("Can't connect to the camera.");
        }
        if (c175088Ff.A0M) {
            throw AnonymousClass001.A0T("Release resources requested. Aborting preview operation.");
        }
        Camera camera = c175088Ff.A0J;
        SurfaceTexture surfaceTexture = this.A05;
        camera.setPreviewTexture(surfaceTexture);
        Camera camera2 = c175088Ff.A0J;
        int i2 = this.A00;
        camera2.setDisplayOrientation(C175088Ff.A00(c175088Ff.A05, i2));
        C54057QnH c54057QnH = c175088Ff.A07;
        synchronized (c54057QnH) {
            c54057QnH.A00.setRecordingHint(false);
            C54057QnH.A03(c54057QnH);
        }
        int i3 = this.A04;
        int i4 = this.A03;
        C207549t7 c207549t7 = this.A06;
        if (c175088Ff.A0J == null) {
            throw AnonymousClass001.A0T("Set sizes failed, camera not yet initialised");
        }
        C54057QnH c54057QnH2 = c175088Ff.A07;
        C8FU c8fu = c207549t7.A03;
        C8FQ c8fq = c207549t7.A00;
        C8FW c8fw = c207549t7.A02;
        C53568QOk c53568QOk = c207549t7.A01;
        if (c8fu.A01 == null) {
            throw AnonymousClass001.A0P("Camera settings are not set");
        }
        c8fu.A02(c8fq, c53568QOk);
        try {
            Camera1Device camera1Device = c8fw.A00;
            C8FU c8fu2 = camera1Device.A0C;
            InterfaceC55692Rmt c21276AFf = camera1Device.A05;
            if (c21276AFf == null) {
                c21276AFf = new C21276AFf(camera1Device);
                camera1Device.A05 = c21276AFf;
            }
            C208129uN c208129uN = camera1Device.A03;
            int i5 = 0;
            if (c208129uN != null && (c207269sa2 = c208129uN.A08) != null) {
                i5 = c207269sa2.A01;
            }
            int i6 = 0;
            if (c208129uN != null && (c207269sa = c208129uN.A08) != null) {
                i6 = c207269sa.A00;
            }
            InterfaceC21927Acl interfaceC21927Acl = c8fq.A00;
            synchronized (c8fu2) {
                if (c21276AFf == null) {
                    C175088Ff c175088Ff2 = C175088Ff.A0N;
                    if (c175088Ff2.A0J != null) {
                        c175088Ff2.A0J.setPreviewCallbackWithBuffer(null);
                    }
                } else {
                    int bitsPerPixel = ImageFormat.getBitsPerPixel(17);
                    if (bitsPerPixel == -1) {
                        throw AnonymousClass001.A0P(AbstractC10760Rg.A0i("ImageFormat.getBitsPerPixel for format ", " returned -1 ", 17));
                    }
                    int i7 = bitsPerPixel * i5 * i6;
                    if (i7 % 8 != 0) {
                        throw AnonymousClass001.A0P("Total bits for Frame callback buffer should be a multiple of 8");
                    }
                    C175088Ff c175088Ff3 = C175088Ff.A0N;
                    if (c175088Ff3.A0J != null) {
                        c175088Ff3.A0J.setPreviewCallbackWithBuffer(null);
                    }
                    int i8 = 0;
                    do {
                        try {
                            byte[] bArr = new byte[i7 / 8];
                            if (c175088Ff3.A0J != null) {
                                c175088Ff3.A0J.addCallbackBuffer(bArr);
                            }
                            i8++;
                        } catch (OutOfMemoryError e) {
                            if (c175088Ff3.A0J != null) {
                                c175088Ff3.A0J.setPreviewCallbackWithBuffer(null);
                            }
                            String strA0F = AbstractC10760Rg.A0F((i7 / 8) * 2, "Failed to allocate ", " bytes for preview size ", AbstractC10760Rg.A0B(i5, i6, "x"));
                            CameraStateException cameraStateException = new CameraStateException(strA0F, e, 10006);
                            Log.e("com.facebook.cameracore.camerasdk.common.CameraStateException", strA0F, e);
                            cameraStateException.mIsCameraClosed = false;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (interfaceC21927Acl == null) {
                                throw cameraStateException;
                            }
                            interfaceC21927Acl.Bsk(cameraStateException);
                        }
                    } while (i8 < 2);
                    C54057QnH c54057QnH3 = c175088Ff3.A07;
                    if (c54057QnH3 != null) {
                        synchronized (c54057QnH3) {
                            c54057QnH3.A00.setPreviewFormat(17);
                            c54057QnH3.A0D(true);
                        }
                    }
                    if (c175088Ff3.A0J != null) {
                        c175088Ff3.A0J.setPreviewCallbackWithBuffer(new A74(c175088Ff3, c21276AFf));
                    }
                }
            }
            C208129uN c208129uN2 = c8fu.A01;
            int i9 = c208129uN2.A01;
            int i10 = c208129uN2.A00;
            synchronized (c54057QnH2) {
                c54057QnH2.A00.setPictureSize(i9, i10);
                C54057QnH.A03(c54057QnH2);
            }
            C207269sa c207269sa3 = c8fu.A01.A08;
            if (c207269sa3 == null) {
                throw AnonymousClass001.A0P("Output surface is not set");
            }
            int i11 = c207269sa3.A01;
            int i12 = c207269sa3.A00;
            synchronized (c54057QnH2) {
                c54057QnH2.A00.setPreviewSize(i11, i12);
                C54057QnH.A03(c54057QnH2);
            }
            c175088Ff.A04 = surfaceTexture;
            c175088Ff.A00 = i2;
            c175088Ff.A01 = (360 - (i2 * 90)) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
            c175088Ff.A03 = i3;
            c175088Ff.A02 = i4;
            c54057QnH.A07();
            synchronized (c54057QnH) {
                c54057QnH.A00.isVideoSnapshotSupported();
            }
            synchronized (c54057QnH) {
                Camera.Parameters parameters = c54057QnH.A00;
                List<String> supportedAntibanding = parameters.getSupportedAntibanding();
                if (supportedAntibanding != null && supportedAntibanding.contains("auto")) {
                    parameters.setAntibanding("auto");
                }
                C54057QnH.A03(c54057QnH);
            }
            synchronized (c54057QnH) {
                Camera.Parameters parameters2 = c54057QnH.A00;
                List<String> supportedWhiteBalance = parameters2.getSupportedWhiteBalance();
                if (supportedWhiteBalance != null && supportedWhiteBalance.contains("auto")) {
                    parameters2.setWhiteBalance("auto");
                }
                C54057QnH.A03(c54057QnH);
            }
            int i13 = this.A02;
            int i14 = this.A01;
            boolean z = this.A08;
            synchronized (c54057QnH) {
                Camera.Parameters parameters3 = c54057QnH.A00;
                List<int[]> supportedPreviewFpsRange = parameters3.getSupportedPreviewFpsRange();
                if (z) {
                    if (i13 <= 0) {
                        i13 = 30;
                    }
                    int i15 = i13 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                    iArrA05 = null;
                    for (int[] iArr : supportedPreviewFpsRange) {
                        int i16 = iArr[1];
                        if (i16 >= i15 && (i = iArr[0]) < i15 && (iArrA05 == null || i16 < iArrA05[1] || i > iArrA05[0])) {
                            iArrA05 = iArr;
                        }
                    }
                    if (iArrA05 == null) {
                        iArrA05 = C54057QnH.A05(supportedPreviewFpsRange, 0);
                    }
                } else if (i14 > 0) {
                    int i17 = i14 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                    Iterator<int[]> it = supportedPreviewFpsRange.iterator();
                    iArrA05 = null;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        int[] next = it.next();
                        int i18 = next[1];
                        if (i18 <= i17) {
                            if (iArrA05 != null) {
                                boolean z2 = next[0] < iArrA05[0];
                                int i19 = iArrA05[1];
                                boolean z3 = i18 == i19;
                                if (i18 > i19 || (z3 && z2)) {
                                }
                            }
                            iArrA05 = next;
                        }
                    }
                    if (iArrA05 == null) {
                        iArrA05 = C54057QnH.A05(supportedPreviewFpsRange, 0);
                    }
                } else {
                    iArrA05 = C54057QnH.A05(supportedPreviewFpsRange, i13);
                }
                parameters3.setPreviewFpsRange(iArrA05[0], iArrA05[1]);
                C54057QnH.A03(c54057QnH);
            }
            synchronized (c54057QnH) {
                Camera.Parameters parameters4 = c54057QnH.A00;
                List<String> supportedSceneModes = parameters4.getSupportedSceneModes();
                if (supportedSceneModes != null && supportedSceneModes.contains("auto")) {
                    parameters4.setSceneMode("auto");
                }
                C54057QnH.A03(c54057QnH);
            }
            c175088Ff.A0K = true;
            C175088Ff.A04(c175088Ff, true);
            c175088Ff.A06 = new A73(c175088Ff);
            c175088Ff.A0J.setZoomChangeListener(c175088Ff.A06);
            synchronized (c175088Ff.A0F) {
                C0R8.A01(c175088Ff.A0J);
                c175088Ff.A0L = true;
            }
            SystemClock.elapsedRealtime();
            synchronized (c54057QnH) {
                previewSize = c54057QnH.A00.getPreviewSize();
            }
            return new C53992Qki(previewSize);
        } catch (C51784P2p e2) {
            throw AnonymousClass001.A0T(e2.getMessage());
        }
    }
}
