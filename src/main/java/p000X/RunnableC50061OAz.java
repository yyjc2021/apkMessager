package p000X;

import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Camera;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.TriState;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Queue;
import redex.C$StoreFenceHelper;

/* renamed from: X.OAz */
/* loaded from: classes9.dex */
public final class RunnableC50061OAz implements Runnable {
    public static final String __redex_internal_original_name = "QuickCamAsync$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ NON A01;

    public RunnableC50061OAz(FbUserSession fbUserSession, NON non) {
        this.A01 = non;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:353:0x008d A[PHI: r1
      0x008d: PHI (r1v53 int) = (r1v39 int), (r1v40 int), (r1v41 int), (r1v42 int), (r1v59 int) binds: [B:370:0x00d0, B:372:0x00d7, B:374:0x00de, B:376:0x00e5, B:352:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:380:0x012e A[Catch: RuntimeException -> 0x0165, IOException -> 0x017c, TryCatch #10 {IOException -> 0x017c, RuntimeException -> 0x0165, blocks: (B:378:0x00e8, B:380:0x012e, B:381:0x0133, B:383:0x0137, B:384:0x013b, B:385:0x0158), top: B:550:0x00e8 }] */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0137 A[Catch: RuntimeException -> 0x0165, IOException -> 0x017c, TryCatch #10 {IOException -> 0x017c, RuntimeException -> 0x0165, blocks: (B:378:0x00e8, B:380:0x012e, B:381:0x0133, B:383:0x0137, B:384:0x013b, B:385:0x0158), top: B:550:0x00e8 }] */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0158 A[Catch: RuntimeException -> 0x0165, IOException -> 0x017c, TRY_LEAVE, TryCatch #10 {IOException -> 0x017c, RuntimeException -> 0x0165, blocks: (B:378:0x00e8, B:380:0x012e, B:381:0x0133, B:383:0x0137, B:384:0x013b, B:385:0x0158), top: B:550:0x00e8 }] */
    /* JADX WARN: Removed duplicated region for block: B:571:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:578:0x005c A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws IllegalStateException, IOException {
        IllegalStateException illegalStateExceptionA0P;
        Integer num;
        Integer num2;
        C47910MqL c47910MqL;
        C48672NGb c48672NGb;
        C48695NKx c48695NKx;
        int iA01;
        boolean z;
        int i;
        int i2;
        CamcorderProfile camcorderProfile;
        boolean zA04;
        NON non = this.A01;
        while (true) {
            synchronized (non.A06) {
                Queue queue = non.A07;
                if (queue.isEmpty()) {
                    return;
                }
                MQI mqi = (MQI) queue.poll();
                Preconditions.checkNotNull(mqi);
                switch (mqi.A00.intValue()) {
                    case 0:
                        C48017MsA c48017MsA = (C48017MsA) mqi.A01;
                        Integer num3 = non.A0B;
                        Integer num4 = C0RG.A00;
                        if (num3 == num4) {
                            C48672NGb c48672NGb2 = non.A02;
                            EnumC46550MFa enumC46550MFa = non.A09;
                            if (enumC46550MFa != null) {
                                c48672NGb2.A05 = enumC46550MFa;
                            }
                            C48672NGb.A01(c48672NGb2, c48017MsA);
                            non.A09 = null;
                            non.A08 = c48672NGb2.A02();
                            non.A0E = c48672NGb2.A04();
                            Preconditions.checkNotNull(c48672NGb2.A04);
                            try {
                                c48672NGb2.A04.getParameters().isZoomSupported();
                            } catch (RuntimeException e) {
                                C18960nH.A06(C48672NGb.class, "Failed to check zoom support", e);
                            }
                            Preconditions.checkNotNull(c48672NGb2.A04);
                            try {
                                c48672NGb2.A04.getParameters().getZoom();
                            } catch (RuntimeException e2) {
                                C18960nH.A06(C48672NGb.class, AbstractC165597oP.A00(331), e2);
                            }
                            Preconditions.checkNotNull(c48672NGb2.A04);
                            try {
                                c48672NGb2.A04.getParameters().getMaxZoom();
                            } catch (RuntimeException e3) {
                                C18960nH.A06(C48672NGb.class, "Failed to get max zoom level", e3);
                            }
                            non.A0B = C0RG.A01;
                            non.A0A = c48017MsA;
                            NON.A04(non, num4, null);
                        }
                    case 1:
                        NON.A02(non);
                        Integer num5 = non.A0B;
                        Integer num6 = C0RG.A00;
                        if (num5 != num6) {
                            C48672NGb c48672NGb3 = non.A02;
                            Camera camera = c48672NGb3.A04;
                            if (camera != null) {
                                C0R8.A02(camera);
                                C0R8.A00(c48672NGb3.A04);
                                c48672NGb3.A04 = null;
                            }
                            illegalStateExceptionA0P = null;
                            non.A0A = null;
                            non.A0B = num6;
                            num = C0RG.A01;
                            NON.A04(non, num, illegalStateExceptionA0P);
                        }
                    case 2:
                        if (non.A0B == C0RG.A01) {
                            C48672NGb c48672NGb4 = non.A02;
                            C48017MsA c48017MsA2 = non.A0A;
                            Camera camera2 = c48672NGb4.A04;
                            if (camera2 != null) {
                                C0R8.A00(camera2);
                                c48672NGb4.A01 = c48672NGb4.A04() ? c48672NGb4.A00 : c48672NGb4.A02;
                                TriState triState = c48672NGb4.A0A;
                                TriState triState2 = TriState.UNSET;
                                boolean zA042 = c48672NGb4.A04();
                                if (triState == triState2) {
                                    int i3 = zA042 ? 1 : 2;
                                    C48c c48cEdit = c48672NGb4.A0D.edit();
                                    c48cEdit.Ck8(AbstractC47565MkV.A00, i3);
                                    c48cEdit.commit();
                                } else {
                                    c48672NGb4.A0A = zA042 ? TriState.NO : TriState.YES;
                                }
                                C48672NGb.A01(c48672NGb4, c48017MsA2);
                                C48695NKx c48695NKx2 = c48672NGb4.A08;
                                if (c48695NKx2 != null) {
                                    c48695NKx2.A0E = c48672NGb4.A04();
                                    C48695NKx.A01(c48695NKx2);
                                }
                            }
                            non.A08 = c48672NGb4.A02();
                            non.A0E = c48672NGb4.A04();
                            NON.A04(non, C0RG.A0C, null);
                        }
                    case 3:
                        EnumC46550MFa enumC46550MFa2 = (EnumC46550MFa) mqi.A01;
                        if (non.A0B == C0RG.A01) {
                            try {
                                C48672NGb c48672NGb5 = non.A02;
                                C48017MsA c48017MsA3 = non.A0A;
                                if (c48672NGb5.A05 != enumC46550MFa2) {
                                    Preconditions.checkNotNull(enumC46550MFa2);
                                    c48672NGb5.A05 = enumC46550MFa2;
                                    Camera camera3 = c48672NGb5.A04;
                                    if (camera3 != null) {
                                        C0R8.A00(camera3);
                                        C48672NGb.A01(c48672NGb5, c48017MsA3);
                                    }
                                }
                            } catch (MLU e4) {
                                NON.A04(non, C0RG.A15, e4);
                            }
                        } else if (non.A0B == C0RG.A00) {
                            non.A09 = enumC46550MFa2;
                        }
                    case 4:
                        int iA012 = AnonymousClass001.A01(mqi.A01);
                        if (non.A0B != C0RG.A00) {
                            C48672NGb c48672NGb6 = non.A02;
                            Camera camera4 = c48672NGb6.A04;
                            Preconditions.checkNotNull(camera4);
                            Camera.Parameters parameters = camera4.getParameters();
                            if (parameters.isSmoothZoomSupported()) {
                                Camera camera5 = c48672NGb6.A04;
                                Preconditions.checkNotNull(camera5);
                                camera5.startSmoothZoom(iA012);
                            } else {
                                parameters.setZoom(iA012);
                                try {
                                    Camera camera6 = c48672NGb6.A04;
                                    Preconditions.checkNotNull(camera6);
                                    camera6.setParameters(parameters);
                                } catch (RuntimeException e5) {
                                    C18960nH.A06(C48672NGb.class, "Camera set parameters failed!", e5);
                                }
                            }
                        }
                    case 5:
                        Point point = (Point) mqi.A01;
                        if (non.A0B != C0RG.A00 && (c48695NKx = (c48672NGb = non.A02).A08) != null && !c48672NGb.A04()) {
                            Preconditions.checkNotNull(point);
                            int i4 = point.x;
                            int i5 = point.y;
                            if (!c48695NKx.A0B && c48695NKx.A01 == 1) {
                                if (c48695NKx.A0C) {
                                    if (c48695NKx.A0A) {
                                        Rect rect = c48695NKx.A03;
                                        C48695NKx.A02(c48695NKx, rect.centerX(), rect.centerY());
                                    }
                                    if (c48695NKx.A0D) {
                                        c48695NKx.A09 = null;
                                    }
                                    c48695NKx.A0B = true;
                                }
                                c48695NKx.A01 = 0;
                            }
                            c48695NKx.A0B = false;
                            if (c48695NKx.A0A) {
                                C48695NKx.A02(c48695NKx, i4, i5);
                            }
                            if (c48695NKx.A0D) {
                                if (c48695NKx.A09 == null) {
                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                    c48695NKx.A09 = arrayListA0t;
                                    arrayListA0t.add(new Camera.Area(new Rect(), 1));
                                }
                                C48695NKx.A00(((Camera.Area) c48695NKx.A09.get(0)).rect, c48695NKx, 1.5f, i4, i5);
                            }
                            if (c48695NKx.A08 != null && c48695NKx.A09 != null) {
                                try {
                                    Camera camera7 = c48695NKx.A04;
                                    camera7.cancelAutoFocus();
                                    Camera.Parameters parameters2 = camera7.getParameters();
                                    parameters2.setFocusMode("auto");
                                    parameters2.setFocusAreas(c48695NKx.A08);
                                    parameters2.setMeteringAreas(c48695NKx.A09);
                                    camera7.setParameters(parameters2);
                                    camera7.autoFocus(null);
                                } catch (RuntimeException e6) {
                                    c48695NKx.A06.DBH(new C09D(C09D.A01("auto_focus", StringFormatUtil.formatStrLocaleSafe("auto focusing error, exception message %s", e6.getMessage()))));
                                }
                            }
                            if (c48695NKx.A0A) {
                                c48695NKx.A01 = 1;
                            }
                        }
                        break;
                    case 6:
                        if (non.A0B != C0RG.A00) {
                            C48672NGb c48672NGb7 = non.A02;
                            NRG nrg = new NRG(non, 0);
                            Camera camera8 = c48672NGb7.A04;
                            Preconditions.checkNotNull(camera8);
                            camera8.setOneShotPreviewCallback(new NRH(nrg, c48672NGb7));
                        }
                    case 7:
                        iA01 = AnonymousClass001.A01(mqi.A01);
                        z = false;
                        i = -1;
                        if (non.A0B == C0RG.A01) {
                            C48204Mvt c48204Mvt = non.A03;
                            if (c48204Mvt.A09.getAndSet(true)) {
                                continue;
                            } else {
                                c48204Mvt.A0A.set(true);
                                int i6 = c48204Mvt.A0E.A01;
                                if (((C1A9) C272118f.A01(66220)).A06(24, false)) {
                                    if (true == z) {
                                        i2 = 5;
                                        if (CamcorderProfile.hasProfile(i6, 5)) {
                                            camcorderProfile = CamcorderProfile.get(i6, i2);
                                            if (camcorderProfile == null) {
                                                break;
                                            }
                                            c48204Mvt.A00 = camcorderProfile;
                                            if (i > 655360 && camcorderProfile.videoBitRate > i) {
                                                camcorderProfile.videoBitRate = i;
                                            }
                                            c48204Mvt.A07 = c48204Mvt.A05.A08(C0RG.A00, "orca-video-", ".mp4");
                                            try {
                                                Camera camera9 = c48204Mvt.A0E.A04;
                                                Preconditions.checkNotNull(camera9);
                                                camera9.unlock();
                                                c48204Mvt.A01 = new MediaRecorder();
                                                c48204Mvt.A01.setCamera(c48204Mvt.A0E.A04);
                                                c48204Mvt.A01.setAudioSource(5);
                                                c48204Mvt.A01.setVideoSource(1);
                                                c48204Mvt.A01.setProfile(c48204Mvt.A00);
                                                C48672NGb c48672NGb8 = c48204Mvt.A0E;
                                                MediaRecorder mediaRecorder = c48204Mvt.A01;
                                                zA04 = c48672NGb8.A04();
                                                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                                                Camera.getCameraInfo(c48672NGb8.A01, cameraInfo);
                                                int i7 = iA01 * 90;
                                                int i8 = cameraInfo.facing;
                                                int i9 = cameraInfo.orientation;
                                                int i10 = (i8 != 1 ? 360 - ((i9 + i7) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH) : (i9 - i7) + HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
                                                if (zA04) {
                                                    i10 = (360 - i10) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
                                                }
                                                mediaRecorder.setOrientationHint(i10);
                                                c48204Mvt.A01.setOutputFile(c48204Mvt.A07.getAbsolutePath());
                                                c48204Mvt.A01.prepare();
                                                c48204Mvt.A01.start();
                                                c48204Mvt.A0D = false;
                                                c48204Mvt.A0B = true;
                                                non.A0B = C0RG.A0C;
                                                num2 = C0RG.A0Y;
                                                c47910MqL = null;
                                                NON.A04(non, num2, c47910MqL);
                                            } catch (IOException e7) {
                                                c48204Mvt.A02.softReport("QuickCamVideoRecordingManager", e7);
                                                C48204Mvt.A00(c48204Mvt, C0RG.A0Y);
                                            } catch (RuntimeException e8) {
                                                c48204Mvt.A02.softReport("QuickCamVideoRecordingManager", e8);
                                                C48204Mvt.A00(c48204Mvt, C0RG.A0Y);
                                                c48204Mvt.A08.execute(new RunnableC49988O7i(c48204Mvt));
                                            }
                                        }
                                    }
                                    if (!CamcorderProfile.hasProfile(i6, 4)) {
                                        if (!CamcorderProfile.hasProfile(i6, 0)) {
                                            break;
                                        } else {
                                            camcorderProfile = CamcorderProfile.get(i6, 0);
                                        }
                                    } else {
                                        camcorderProfile = CamcorderProfile.get(i6, 4);
                                    }
                                    if (camcorderProfile == null) {
                                        break;
                                    } else {
                                        camcorderProfile.videoBitRate = 655360;
                                        c48204Mvt.A00 = camcorderProfile;
                                        if (i > 655360) {
                                            camcorderProfile.videoBitRate = i;
                                        }
                                        c48204Mvt.A07 = c48204Mvt.A05.A08(C0RG.A00, "orca-video-", ".mp4");
                                        Camera camera92 = c48204Mvt.A0E.A04;
                                        Preconditions.checkNotNull(camera92);
                                        camera92.unlock();
                                        c48204Mvt.A01 = new MediaRecorder();
                                        c48204Mvt.A01.setCamera(c48204Mvt.A0E.A04);
                                        c48204Mvt.A01.setAudioSource(5);
                                        c48204Mvt.A01.setVideoSource(1);
                                        c48204Mvt.A01.setProfile(c48204Mvt.A00);
                                        C48672NGb c48672NGb82 = c48204Mvt.A0E;
                                        MediaRecorder mediaRecorder2 = c48204Mvt.A01;
                                        zA04 = c48672NGb82.A04();
                                        Camera.CameraInfo cameraInfo2 = new Camera.CameraInfo();
                                        Camera.getCameraInfo(c48672NGb82.A01, cameraInfo2);
                                        int i72 = iA01 * 90;
                                        int i82 = cameraInfo2.facing;
                                        int i92 = cameraInfo2.orientation;
                                        int i102 = (i82 != 1 ? 360 - ((i92 + i72) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH) : (i92 - i72) + HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
                                        if (zA04) {
                                        }
                                        mediaRecorder2.setOrientationHint(i102);
                                        c48204Mvt.A01.setOutputFile(c48204Mvt.A07.getAbsolutePath());
                                        c48204Mvt.A01.prepare();
                                        c48204Mvt.A01.start();
                                        c48204Mvt.A0D = false;
                                        c48204Mvt.A0B = true;
                                        non.A0B = C0RG.A0C;
                                        num2 = C0RG.A0Y;
                                        c47910MqL = null;
                                        NON.A04(non, num2, c47910MqL);
                                    }
                                } else {
                                    i2 = 1;
                                    if (!CamcorderProfile.hasProfile(i6, 1)) {
                                        i2 = 6;
                                        if (!CamcorderProfile.hasProfile(i6, 6)) {
                                            i2 = 5;
                                            if (!CamcorderProfile.hasProfile(i6, 5)) {
                                                i2 = 4;
                                                if (!CamcorderProfile.hasProfile(i6, 4)) {
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            illegalStateExceptionA0P = AnonymousClass001.A0P("Requested starting recording when camera wasn't open.");
                            num = C0RG.A15;
                            NON.A04(non, num, illegalStateExceptionA0P);
                        }
                    case 8:
                        iA01 = AnonymousClass001.A01(mqi.A01);
                        z = true;
                        i = -1;
                        if (non.A0B == C0RG.A01) {
                        }
                        break;
                    case 9:
                        iA01 = AnonymousClass001.A01(mqi.A01);
                        z = true;
                        i = 2097152;
                        if (non.A0B == C0RG.A01) {
                        }
                        break;
                    case 10:
                        if (non.A0B == C0RG.A0C) {
                            C48204Mvt c48204Mvt2 = non.A03;
                            try {
                                if (c48204Mvt2.A0B) {
                                    MediaRecorder mediaRecorder3 = c48204Mvt2.A01;
                                    Preconditions.checkNotNull(mediaRecorder3);
                                    mediaRecorder3.stop();
                                    Camera camera10 = c48204Mvt2.A0E.A04;
                                    if (camera10 != null) {
                                        C0R8.A02(camera10);
                                    }
                                    c48204Mvt2.A0B = false;
                                }
                            } catch (RuntimeException unused) {
                                c48204Mvt2.A0D = true;
                            }
                            c48204Mvt2.A0C = true;
                        }
                    case 11:
                        Integer num7 = non.A0B;
                        Integer num8 = C0RG.A0C;
                        if (num7 == num8) {
                            NON.A04(non, C0RG.A0j, null);
                            C48204Mvt c48204Mvt3 = non.A03;
                            if (!c48204Mvt3.A0C) {
                                num8 = C0RG.A01;
                            }
                            MQJ mqjA00 = C48204Mvt.A00(c48204Mvt3, num8);
                            Camera camera11 = non.A02.A04;
                            if (camera11 != null) {
                                C0R8.A01(camera11);
                            }
                            non.A0B = C0RG.A01;
                            if (mqjA00 != null) {
                                num2 = C0RG.A0u;
                                Uri uri = mqjA00.A01;
                                CamcorderProfile camcorderProfile2 = mqjA00.A00;
                                c47910MqL = new C47910MqL();
                                c47910MqL.A01 = uri;
                                c47910MqL.A00 = camcorderProfile2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                NON.A04(non, num2, c47910MqL);
                            }
                        }
                    case 12:
                        NON.A02(non);
                    case 13:
                        Camera camera12 = non.A02.A04;
                        if (camera12 != null) {
                            C0R8.A01(camera12);
                        }
                    case 14:
                        Camera camera13 = non.A02.A04;
                        if (camera13 != null) {
                            C0R8.A02(camera13);
                        }
                    case 15:
                        C48672NGb c48672NGb9 = non.A02;
                        c48672NGb9.A03();
                        non.A08 = c48672NGb9.A02();
                }
            }
        }
        throw AnonymousClass001.A0T("Couldn't find valid camcorder profile");
    }
}
