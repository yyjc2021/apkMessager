package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.OrientationEventListener;
import android.view.TextureView;
import android.view.View;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.smartcapture.docauth.DocAuthManager;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.FutureTask;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QQJ {
    public static void A02(QQJ qqj) {
        qqj.A05(new CancellationException("Invalid camera session"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0190 A[LOOP:1: B:505:0x018e->B:506:0x0190, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:516:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:653:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03(final Exception exc) {
        String str;
        QQJ qqj;
        String str2;
        String str3;
        String str4;
        C51678OxX c51678OxX;
        C8F9 c8f9;
        InterfaceC55807Rq1 interfaceC55807Rq1;
        Object obj;
        Object obj2;
        Object obj3;
        InterfaceC23460v8 interfaceC23460v8;
        C0K8[] c0k8Arr;
        int size;
        int i;
        SurfaceTexture surfaceTexture;
        InterfaceC56020RuQ interfaceC56020RuQA00;
        if (!(this instanceof P3T)) {
            if (this instanceof P3U) {
                AbstractC54007Qlg.A02("ConcurrentFrontBackController", "Failed to disconnect first camera for concurrent front-back mode");
                qqj = ((P3U) this).A00;
            } else if (this instanceof P3W) {
                AbstractC54007Qlg.A02("ConcurrentFrontBackController", "Failed to disconnect before starting concurrent front-back mode");
                qqj = ((P3W) this).A02;
            } else if (this instanceof P3Y) {
                AbstractC54007Qlg.A02("ConcurrentFrontBackController", "Failed to open first camera for concurrent front-back mode");
                qqj = ((P3Y) this).A02;
            } else {
                if (this instanceof P3X) {
                    P3X p3x = (P3X) this;
                    p3x.A01.A03(exc);
                    p3x.A02.A08.A00(null, "restart_preview_video_recording_failed", new CallableC55035RXx(0, p3x.A00, p3x, p3x.A03, p3x.A04));
                    return;
                }
                if (this instanceof P3V) {
                    P3V p3v = (P3V) this;
                    switch (p3v.f3117$t) {
                        case 0:
                            AbstractC54007Qlg.A00(22, 0, exc);
                            R8H r8h = (R8H) p3v.A00;
                            C53786QbC c53786QbC = r8h.A0L;
                            UUID uuid = r8h.A0K.A04;
                            final InterfaceC55914RsG interfaceC55914RsG = (InterfaceC55914RsG) p3v.A02;
                            c53786QbC.A05(new Runnable() { // from class: X.RR2
                                public static final String __redex_internal_original_name = "Camera1Device$7$$ExternalSyntheticLambda0";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    interfaceC55914RsG.C3K(exc);
                                }
                            }, uuid);
                            if (AbstractC58553TNs.A02(TKY.A00) && r8h.A0R.get()) {
                                return;
                            }
                            c53786QbC.A07("take_photo_exception_restart_preview", new CallableC51116OkM(p3v.A01, p3v, 8));
                            return;
                        case 1:
                            ((InterfaceC55914RsG) p3v.A01).C3K(exc);
                            return;
                        default:
                            if (exc instanceof C55208RcW) {
                                ((R8F) p3v.A00).A03 = (C53689QWx) p3v.A02;
                            }
                            qqj = (QQJ) p3v.A01;
                            break;
                    }
                } else if (this instanceof C51795P3a) {
                    C51795P3a c51795P3a = (C51795P3a) this;
                    switch (c51795P3a.f3118$t) {
                        case 0:
                            R7O r7o = (R7O) c51795P3a.A00;
                            InterfaceC22157Agl interfaceC22157Agl = r7o.A02;
                            if (interfaceC22157Agl != null) {
                                interfaceC22157Agl.BtW(new C51784P2p("Failed to stop video recording", exc));
                                r7o.A02 = null;
                                return;
                            }
                            return;
                        case 1:
                        case 2:
                        case 5:
                            return;
                        case 3:
                            R7O r7o2 = (R7O) c51795P3a.A00;
                            r7o2.A0F.A01.BfI(new C51784P2p("FbCameraDeviceImpl.modifyCaptureSettings() after start preview", exc), "camera_error", "FbCameraDeviceImpl", "low", "FbCameraDeviceImpl.handleOnPreviewStarted", null, AbstractC165607oQ.A06(r7o2));
                            return;
                        case 4:
                            ((C51678OxX) c51795P3a.A00).A0O = null;
                            return;
                        case 6:
                            c51678OxX = (C51678OxX) c51795P3a.A00;
                            if (c51678OxX.A0T || !c51678OxX.A0S) {
                                return;
                            }
                            c8f9 = ((AbstractC51679OxY) c51678OxX).A01;
                            C54138Qq1.A07(exc, c8f9.A00);
                            return;
                        case 7:
                            c51678OxX = (C51678OxX) c51795P3a.A00;
                            if (c51678OxX.A0T) {
                                return;
                            }
                            c8f9 = ((AbstractC51679OxY) c51678OxX).A01;
                            C54138Qq1.A07(exc, c8f9.A00);
                            return;
                        case 8:
                            C51671OxO c51671OxO = (C51671OxO) c51795P3a.A00;
                            synchronized (c51671OxO.A03) {
                                if (c51671OxO.A05 == C0RG.A01) {
                                    c51671OxO.A05 = C0RG.A00;
                                    C51671OxO.A00(c51671OxO);
                                    InterfaceC55902Rs4 interfaceC55902Rs4 = c51671OxO.A04;
                                    c51671OxO.A04 = null;
                                    if (interfaceC55902Rs4 != null) {
                                        C54138Qq1.A05(interfaceC55902Rs4, exc);
                                    }
                                }
                            }
                            return;
                        case 9:
                            C24750yX.A0G(exc, 0);
                            c8f9 = ((C52836PuF) c51795P3a.A00).A07;
                            C54138Qq1.A07(exc, c8f9.A00);
                            return;
                        case 10:
                            C24750yX.A0G(exc, 0);
                            ((R21) c51795P3a.A00).BtW(new C51780P2l(10015, exc));
                            return;
                        case 11:
                            ((P2W) c51795P3a.A00).A02 = true;
                            return;
                        case 12:
                            QRE qre = ((R8H) c51795P3a.A00).A09;
                            QRE.A00(null, qre.A02, qre, C0RG.A0j);
                            return;
                        case 13:
                        case 18:
                        case 21:
                        default:
                            AbstractC54007Qlg.A00(4, 0, exc);
                            return;
                        case 14:
                            ((R8G) c51795P3a.A00).A0U.A04(C0RG.A0j, null);
                            return;
                        case 15:
                            str2 = "CameraPreviewView";
                            Log.e(str2, "Failed to set metering");
                            return;
                        case 16:
                            interfaceC55807Rq1 = ((TextureViewSurfaceTextureListenerC51385OsA) c51795P3a.A00).A07;
                            if (interfaceC55807Rq1 == null) {
                                interfaceC55807Rq1.C3o(exc);
                                return;
                            }
                            return;
                        case 17:
                            ((TextureViewSurfaceTextureListenerC51385OsA) c51795P3a.A00).A06 = null;
                            return;
                        case 19:
                            str2 = "CameraViewController";
                            Log.e(str2, "Failed to set metering");
                            return;
                        case 20:
                            obj3 = c51795P3a.A00;
                            List list = ((C54043Qmt) obj3).A0N.A00;
                            size = list.size();
                            while (i < size) {
                            }
                            return;
                        case 22:
                            AbstractC54007Qlg.A02("ConcurrentFrontBackController", "Failed to connect for concurrent front-back mode");
                            qqj = ((P3W) c51795P3a.A00).A02;
                            break;
                        case 23:
                            str3 = "ConcurrentFrontBackController";
                            str4 = "onPause failed";
                            AbstractC54007Qlg.A02(str3, str4);
                            return;
                        case 24:
                            str3 = "ConcurrentFrontBackController";
                            str4 = "Failed to resume concurrent front-back camera";
                            AbstractC54007Qlg.A02(str3, str4);
                            return;
                        case 25:
                            C24750yX.A0G(exc, 0);
                            obj = c51795P3a.A00;
                            interfaceC23460v8 = ((C51408Osg) obj).A05;
                            c0k8Arr = C51408Osg.A06;
                            break;
                        case 26:
                            C24750yX.A0G(exc, 0);
                            obj2 = c51795P3a.A00;
                            interfaceC23460v8 = ((C51409Osh) obj2).A09;
                            c0k8Arr = C51409Osh.A0B;
                            break;
                        case 27:
                            C24750yX.A0G(exc, 0);
                            ((IRF) c51795P3a.A00).A02.A05(exc.toString());
                            AbstractC69163Ep.A00().CqL(164832702, "memu_onboarding");
                            return;
                    }
                } else {
                    if (this instanceof P3R) {
                        if (((P3R) this).f3115$t == 0) {
                            C24750yX.A0G(exc, 0);
                            C18960nH.A0H("OneCameraViewCoordinator", "SwitchCamera failed", exc);
                            return;
                        }
                        return;
                    }
                    if (!(this instanceof P3Q)) {
                        if (this instanceof P3Z) {
                            P3Z p3z = (P3Z) this;
                            if (p3z.A01 != null) {
                                Looper looperMyLooper = Looper.myLooper();
                                Handler handler = p3z.A00;
                                if (looperMyLooper != handler.getLooper()) {
                                    handler.post(new RQ3(p3z, exc));
                                    return;
                                }
                            }
                            P3Z.A01(p3z, exc);
                            return;
                        }
                        P3S p3s = (P3S) this;
                        C51655Ox7 c51655Ox7 = (C51655Ox7) p3s;
                        int i2 = c51655Ox7.f3103$t;
                        C54349R1w c54349R1w = (C54349R1w) c51655Ox7.A00;
                        InterfaceC56158Rwx interfaceC56158Rwx = c54349R1w.A01.A01;
                        long jA06 = AbstractC165607oQ.A06(c54349R1w);
                        C51784P2p c51784P2pA02 = C51784P2p.A02(exc);
                        switch (i2) {
                            case 0:
                                str = "FbCameraDeviceWrapper.modifyCaptureSettings()";
                                break;
                            case 1:
                                str = "FbCameraDeviceWrapper.lockCameraFocus()";
                                break;
                            case 2:
                                str = "FbCameraDeviceWrapper.unlockCameraFocus()";
                                break;
                            case 3:
                                str = "FbCameraDeviceWrapper.lockCameraExposureAndFocus()";
                                break;
                            case 4:
                                str = "FbCameraDeviceWrapper.unlockCameraExposureAndFocus()";
                                break;
                            default:
                                str = "FbCameraDeviceWrapper.setRotation()";
                                break;
                        }
                        interfaceC56158Rwx.BfI(c51784P2pA02, "camera_error", "FbCameraDeviceWrapper", "low", str, null, jA06);
                        P3S.A00(p3s, exc);
                        return;
                    }
                    P3Q p3q = (P3Q) this;
                    p3q.A06();
                    qqj = p3q.A00;
                }
            }
            qqj.A03(exc);
            return;
        }
        P3T p3t = (P3T) this;
        switch (p3t.f3116$t) {
            case 0:
                ((InterfaceC22157Agl) p3t.A01).BtW(new C51784P2p("Failed to start video recording", exc));
                return;
            case 1:
                C51671OxO c51671OxO2 = (C51671OxO) p3t.A00;
                synchronized (c51671OxO2.A03) {
                    if (c51671OxO2.A05 == C0RG.A01) {
                        c51671OxO2.A05 = C0RG.A00;
                        C51671OxO.A00(c51671OxO2);
                        InterfaceC55902Rs4 interfaceC55902Rs42 = c51671OxO2.A04;
                        c51671OxO2.A04 = null;
                        if (interfaceC55902Rs42 != null) {
                            C54138Qq1.A05(interfaceC55902Rs42, exc);
                        }
                    }
                }
                return;
            case 2:
                ((QQJ) p3t.A01).A03(exc);
                Q65.A00(C51784P2p.A02(exc), ((P2K) p3t.A00).A00, "BasicPhotoCaptureCoordinator", "high", p3t.hashCode());
                return;
            case 3:
                AbstractC54007Qlg.A00(8, 0, exc);
                Object obj4 = p3t.A01;
                if (obj4 != null) {
                    AbstractC54007Qlg.A01.A02(obj4);
                }
                R8H.A0I((R8H) p3t.A00, AbstractC10760Rg.A1C("Camera open for warm-up failed: ", exc), 91002, false);
                return;
            case 4:
                ((R8H) p3t.A00).A0e = false;
                qqj = (QQJ) p3t.A01;
                qqj.A03(exc);
                return;
            case 5:
                AbstractC54007Qlg.A00(8, 0, exc);
                Object obj5 = p3t.A01;
                if (obj5 != null) {
                    AbstractC54007Qlg.A01.A02(obj5);
                    return;
                }
                return;
            case 6:
                C54471R7e c54471R7e = (C54471R7e) p3t.A00;
                c54471R7e.A0D = false;
                AbstractC54007Qlg.A00(22, 0, exc);
                c54471R7e.A00((InterfaceC55914RsG) p3t.A01, exc);
                return;
            case 7:
                TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA = (TextureViewSurfaceTextureListenerC51385OsA) p3t.A00;
                textureViewSurfaceTextureListenerC51385OsA.A06 = null;
                surfaceTexture = (SurfaceTexture) p3t.A01;
                surfaceTexture.release();
                interfaceC56020RuQA00 = textureViewSurfaceTextureListenerC51385OsA.A08;
                if (interfaceC56020RuQA00 == null) {
                    return;
                }
                interfaceC56020RuQA00.CRh(surfaceTexture);
                return;
            case 8:
            case 9:
            case 10:
            default:
                qqj = (QQJ) p3t.A01;
                qqj.A03(exc);
                return;
            case 11:
                QQJ qqj2 = (QQJ) p3t.A01;
                if (qqj2 != null) {
                    qqj2.A03(exc);
                } else {
                    AbstractC54007Qlg.A00(4, 0, exc);
                }
                R8F r8f = (R8F) p3t.A00;
                C53995QlD c53995QlD = r8f.A01;
                int i3 = AbstractC54007Qlg.A00;
                if (c53995QlD != null) {
                    AbstractC54007Qlg.A01.A02(c53995QlD);
                }
                C53768Qag c53768Qag = r8f.A05;
                synchronized (c53768Qag.A02) {
                    c53768Qag.A01.A00();
                    c53768Qag.A00 = null;
                }
                r8f.A01 = null;
                r8f.A06 = null;
                return;
            case 12:
                surfaceTexture = (SurfaceTexture) p3t.A01;
                surfaceTexture.release();
                interfaceC56020RuQA00 = QWR.A00(((R8V) ((TextureViewSurfaceTextureListenerC54161QxQ) p3t.A00).A00).A07);
                interfaceC56020RuQA00.CRh(surfaceTexture);
                return;
            case 13:
                C54043Qmt.A02((C54043Qmt) p3t.A00);
                ((InterfaceC55866RrK) p3t.A01).CdN(exc);
                return;
            case 14:
                C54043Qmt c54043Qmt = (C54043Qmt) p3t.A00;
                c54043Qmt.A09 = null;
                QQJ qqj3 = (QQJ) p3t.A01;
                if (qqj3 != null) {
                    qqj3.A03(exc);
                }
                List list2 = c54043Qmt.A0N.A00;
                int size2 = list2.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    ((InterfaceC55954RtA) list2.get(i4)).C0u(exc);
                }
                return;
            case 15:
            case 16:
                ((QQJ) p3t.A01).A03(exc);
                obj3 = p3t.A00;
                List list3 = ((C54043Qmt) obj3).A0N.A00;
                size = list3.size();
                for (i = 0; i < size; i++) {
                    ((InterfaceC55954RtA) list3.get(i)).BxZ(exc);
                }
                return;
            case 17:
                AbstractC54007Qlg.A02("ConcurrentFrontBackController", "Failed to open second camera for concurrent front-back mode");
                qqj = ((P3Y) p3t.A00).A02;
                qqj.A03(exc);
                return;
            case 18:
                AbstractC54007Qlg.A02("ConcurrentFrontBackController", "Failed to disconnect second camera for concurrent front-back mode");
                qqj = (QQJ) p3t.A01;
                qqj.A03(exc);
                return;
            case 19:
                C24750yX.A0G(exc, 0);
                obj = p3t.A01;
                interfaceC23460v8 = ((C51408Osg) obj).A05;
                c0k8Arr = C51408Osg.A06;
                break;
            case 20:
                C24750yX.A0G(exc, 0);
                obj2 = p3t.A01;
                interfaceC23460v8 = ((C51409Osh) obj2).A09;
                c0k8Arr = C51409Osh.A0B;
                break;
        }
        interfaceC55807Rq1 = (InterfaceC55807Rq1) interfaceC23460v8.BMe(c0k8Arr[1]);
        if (interfaceC55807Rq1 == null) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1164:0x073f  */
    /* JADX WARN: Removed duplicated region for block: B:1167:0x0749  */
    /* JADX WARN: Removed duplicated region for block: B:1231:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1232:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1233:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:927:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:932:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:959:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:964:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:967:0x02c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A04(Object obj) {
        Handler handler;
        Runnable runnableC54731RLb;
        C53689QWx c53689QWx;
        Object obj2;
        QQJ qqj;
        C54043Qmt c54043Qmt;
        InterfaceC55693Rmu interfaceC55693Rmu;
        InterfaceC55693Rmu interfaceC55693Rmu2;
        R8T r8t;
        R8T r8t2;
        String str;
        String str2;
        InterfaceC55902Rs4 interfaceC55902Rs4;
        String str3;
        C53689QWx c53689QWx2;
        InterfaceC23460v8 interfaceC23460v8;
        C0K8[] c0k8Arr;
        DocAuthManager docAuthManager;
        InterfaceC55807Rq1 interfaceC55807Rq1;
        DocAuthManager docAuthManager2;
        InterfaceC56033Ruf interfaceC56033Ruf;
        int i;
        int i2;
        QQJ qqj2;
        TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA;
        SurfaceTexture surfaceTexture;
        InterfaceC56020RuQ interfaceC56020RuQA00;
        R8F r8f;
        if (this instanceof P3T) {
            P3T p3t = (P3T) this;
            switch (p3t.f3116$t) {
                case 0:
                    InterfaceC22157Agl interfaceC22157Agl = (InterfaceC22157Agl) p3t.A01;
                    interfaceC22157Agl.Btj();
                    ((R7O) p3t.A00).A02 = interfaceC22157Agl;
                    return;
                case 1:
                    C53759QaS c53759QaS = (C53759QaS) obj;
                    C51671OxO c51671OxO = (C51671OxO) p3t.A00;
                    synchronized (c51671OxO.A03) {
                        if (c51671OxO.A05 == C0RG.A01) {
                            c51671OxO.A05 = C0RG.A00;
                            List list = c51671OxO.A02.A00;
                            if (0 < list.size()) {
                                list.get(0);
                                throw AnonymousClass001.A0R("onVideoCaptureEnded");
                            }
                            InterfaceC55902Rs4 interfaceC55902Rs42 = c51671OxO.A04;
                            c51671OxO.A04 = null;
                            if (interfaceC55902Rs42 != null) {
                                C52828Pu7 c52828Pu7A01 = AbstractC53609QSh.A01(c53759QaS);
                                if (C54138Qq1.A0A()) {
                                    interfaceC55902Rs42.COM(c52828Pu7A01);
                                } else {
                                    C18N.A1C(C54138Qq1.A00(), new Object[]{interfaceC55902Rs42, c52828Pu7A01}, 10);
                                }
                            }
                        }
                    }
                    return;
                case 2:
                    InterfaceC56158Rwx interfaceC56158Rwx = ((P2K) p3t.A00).A00;
                    int iHashCode = p3t.hashCode();
                    C24750yX.A0G(interfaceC56158Rwx, 0);
                    AbstractC21080A2f.A01(interfaceC56158Rwx, null, "BasicPhotoCaptureCoordinator", iHashCode);
                    qqj = (QQJ) p3t.A01;
                    qqj.A04(obj);
                    return;
                case 3:
                    AbstractC54007Qlg.A00(7, 0, null);
                    Object obj3 = p3t.A01;
                    if (obj3 != null) {
                        AbstractC54007Qlg.A01.A02(obj3);
                    }
                    R8H r8h = (R8H) p3t.A00;
                    FutureTask futureTask = r8h.A0O;
                    if (futureTask != null) {
                        r8h.A0L.A08(futureTask);
                    }
                    r8h.A0O = r8h.A0L.A02("release_warm_camera", new RYD(r8h, 8), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                    return;
                case 4:
                case 15:
                default:
                    qqj = (QQJ) p3t.A01;
                    qqj.A04(obj);
                    return;
                case 5:
                    AbstractC54007Qlg.A00(7, 0, null);
                    Object obj4 = p3t.A01;
                    if (obj4 != null) {
                        AbstractC54007Qlg.A01.A02(obj4);
                    }
                    R8G r8g = (R8G) p3t.A00;
                    FutureTask futureTask2 = r8g.A0J;
                    if (futureTask2 != null) {
                        r8g.A0b.A08(futureTask2);
                    }
                    r8g.A0J = r8g.A0b.A02("release_warm_camera", new RYD(r8g, 12), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                    return;
                case 6:
                    ((C54471R7e) p3t.A00).A0D = false;
                    return;
                case 7:
                    TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA2 = (TextureViewSurfaceTextureListenerC51385OsA) p3t.A00;
                    textureViewSurfaceTextureListenerC51385OsA2.A06 = null;
                    surfaceTexture = (SurfaceTexture) p3t.A01;
                    surfaceTexture.release();
                    interfaceC56020RuQA00 = textureViewSurfaceTextureListenerC51385OsA2.A08;
                    if (interfaceC56020RuQA00 == null) {
                        return;
                    }
                    interfaceC56020RuQA00.CRh(surfaceTexture);
                    return;
                case 8:
                case 9:
                    c53689QWx = (C53689QWx) obj;
                    r8f = (R8F) p3t.A00;
                    r8f.A03 = c53689QWx;
                    obj2 = p3t.A01;
                    qqj2 = (QQJ) obj2;
                    break;
                case 10:
                    c53689QWx = (C53689QWx) obj;
                    r8f = (R8F) p3t.A00;
                    C53768Qag c53768Qag = r8f.A05;
                    InterfaceC55691Rms interfaceC55691Rms = r8f.A02;
                    if (interfaceC55691Rms != null) {
                        synchronized (c53768Qag.A02) {
                            c53768Qag.A01.A02(interfaceC55691Rms);
                        }
                    }
                    r8f.A03 = c53689QWx;
                    obj2 = p3t.A01;
                    qqj2 = (QQJ) obj2;
                    break;
                case 11:
                    QQJ qqj3 = (QQJ) p3t.A01;
                    if (qqj3 != null) {
                        qqj3.A04(null);
                    }
                    R8F r8f2 = (R8F) p3t.A00;
                    C53995QlD c53995QlD = r8f2.A01;
                    int i3 = AbstractC54007Qlg.A00;
                    if (c53995QlD != null) {
                        AbstractC54007Qlg.A01.A02(c53995QlD);
                    }
                    C53768Qag c53768Qag2 = r8f2.A05;
                    synchronized (c53768Qag2.A02) {
                        c53768Qag2.A01.A00();
                        c53768Qag2.A00 = null;
                    }
                    r8f2.A01 = null;
                    r8f2.A06 = null;
                    return;
                case 12:
                    surfaceTexture = (SurfaceTexture) p3t.A01;
                    surfaceTexture.release();
                    interfaceC56020RuQA00 = QWR.A00(((R8V) ((TextureViewSurfaceTextureListenerC54161QxQ) p3t.A00).A00).A07);
                    interfaceC56020RuQA00.CRh(surfaceTexture);
                    return;
                case 13:
                    C54043Qmt.A02((C54043Qmt) p3t.A00);
                    ((InterfaceC55866RrK) p3t.A01).CdR((C53759QaS) obj);
                    return;
                case 14:
                    C54043Qmt c54043Qmt2 = (C54043Qmt) p3t.A00;
                    c54043Qmt2.A09 = null;
                    QQJ qqj4 = (QQJ) p3t.A01;
                    if (qqj4 != null) {
                        qqj4.A04(null);
                    }
                    List list2 = c54043Qmt2.A0N.A00;
                    int size = list2.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        ((InterfaceC55954RtA) list2.get(i4)).C0s();
                    }
                    return;
                case 16:
                    C54043Qmt c54043Qmt3 = (C54043Qmt) p3t.A00;
                    c54043Qmt3.A09 = (C53689QWx) obj;
                    c54043Qmt3.A07();
                    c54043Qmt3.A08(c54043Qmt3.A09.A01);
                    C8F9 c8f9 = c54043Qmt3.A0N;
                    C53689QWx c53689QWx3 = c54043Qmt3.A09;
                    List list3 = c8f9.A00;
                    int size2 = list3.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        ((InterfaceC55954RtA) list3.get(i5)).BxD(c53689QWx3);
                    }
                    ((QQJ) p3t.A01).A04(c54043Qmt3.A09);
                    C53911QiT c53911QiTA00 = C53911QiT.A00();
                    C53911QiT.A01(c53911QiTA00, 1, c53911QiTA00.A04);
                    return;
                case 17:
                    C53689QWx c53689QWx4 = (C53689QWx) obj;
                    AbstractC54007Qlg.A01("ConcurrentFrontBackController", "Back camera opened successfully");
                    P3Y p3y = (P3Y) p3t.A00;
                    C53974QkB c53974QkB = p3y.A05;
                    C54043Qmt c54043Qmt4 = c53974QkB.A09;
                    C54043Qmt c54043Qmt5 = p3y.A03;
                    if (c54043Qmt4 == c54043Qmt5) {
                        c53974QkB.A00 = c53689QWx4.A01;
                    }
                    InterfaceC56033Ruf interfaceC56033Ruf2 = c54043Qmt5.A0O;
                    interfaceC56033Ruf2.A75(p3y.A00);
                    interfaceC56033Ruf2.A76(c53974QkB.A0A);
                    c54043Qmt5.A08(c53689QWx4.A01);
                    C53689QWx c53689QWx5 = (C53689QWx) p3t.A01;
                    c53689QWx = new C53689QWx(c53689QWx5.A02, c53689QWx4, c53689QWx5.A03, c53689QWx5.A01, c53689QWx5.A04);
                    qqj2 = p3y.A02;
                    break;
                case 18:
                    c53689QWx = null;
                    AbstractC54007Qlg.A01("ConcurrentFrontBackController", "Auxiliary camera disconnected successfully");
                    obj2 = p3t.A01;
                    qqj2 = (QQJ) obj2;
                    break;
                case 19:
                    textureViewSurfaceTextureListenerC51385OsA = ((C51408Osg) p3t.A01).A02;
                    if (textureViewSurfaceTextureListenerC51385OsA == null) {
                        textureViewSurfaceTextureListenerC51385OsA.A05((InterfaceC55914RsG) p3t.A00);
                        return;
                    } else {
                        str3 = "cameraPreview";
                        C24750yX.A0O(str3);
                        throw C0RU.createAndThrow();
                    }
                case 20:
                    textureViewSurfaceTextureListenerC51385OsA = ((C51409Osh) p3t.A01).A02;
                    if (textureViewSurfaceTextureListenerC51385OsA == null) {
                    }
                    break;
            }
        } else if (this instanceof C51795P3a) {
            C51795P3a c51795P3a = (C51795P3a) this;
            switch (c51795P3a.f3118$t) {
                case 0:
                    R7O r7o = (R7O) c51795P3a.A00;
                    InterfaceC22157Agl interfaceC22157Agl2 = r7o.A02;
                    if (interfaceC22157Agl2 != null) {
                        interfaceC22157Agl2.Bta();
                        r7o.A02 = null;
                        return;
                    }
                    return;
                case 1:
                case 2:
                case 3:
                case 12:
                case 13:
                case 14:
                case 15:
                case 19:
                default:
                    return;
                case 4:
                    ((C51678OxX) c51795P3a.A00).A0O = null;
                    return;
                case 5:
                    C51678OxX c51678OxX = (C51678OxX) c51795P3a.A00;
                    C51678OxX.A06(c51678OxX, (C53689QWx) obj, c51678OxX.A03, c51678OxX.A01);
                    return;
                case 6:
                    C53689QWx c53689QWx6 = (C53689QWx) obj;
                    final C51678OxX c51678OxX2 = (C51678OxX) c51795P3a.A00;
                    c51678OxX2.A0O = c53689QWx6;
                    InterfaceC55690Rmr interfaceC55690Rmr = c51678OxX2.A0F;
                    if (interfaceC55690Rmr != null) {
                        c51678OxX2.A0i.A5r(interfaceC55690Rmr);
                    }
                    if (c51678OxX2.A0T || !c51678OxX2.A0S) {
                        return;
                    }
                    C51678OxX.A07(c51678OxX2, AbstractC165597oP.A00(437));
                    int i6 = c53689QWx6.A01;
                    if (i6 == 0) {
                        i2 = 0;
                    } else {
                        i2 = 1;
                        if (1 != i6) {
                            throw AbstractC50864Ofz.A11("Could not convert camera facing from optic: ", i6);
                        }
                    }
                    ((AbstractC51679OxY) c51678OxX2).A00 = i2;
                    C51678OxX.A05(c51678OxX2, c53689QWx6);
                    InterfaceC56033Ruf interfaceC56033Ruf3 = c51678OxX2.A0i;
                    InterfaceC55691Rms interfaceC55691Rms2 = c51678OxX2.A0H;
                    if (interfaceC55691Rms2 == null) {
                        interfaceC55691Rms2 = new InterfaceC55691Rms() { // from class: X.R7R
                            @Override // p000X.InterfaceC55691Rms
                            public final void CD8(String str4, String str5) {
                                C51678OxX c51678OxX3 = c51678OxX2;
                                c51678OxX3.A0T = true;
                                C51678OxX.A02(c51678OxX3).Cn5(null);
                                C54138Qq1.A06(C51678OxX.A01(c51678OxX3), str4, str5, ((AbstractC51679OxY) c51678OxX3).A01.A00);
                            }
                        };
                        c51678OxX2.A0H = interfaceC55691Rms2;
                    }
                    interfaceC56033Ruf3.D25(interfaceC55691Rms2);
                    if (c51678OxX2.A06 != null) {
                        try {
                            InterfaceC55692Rmt r7u = c51678OxX2.A0I;
                            if (r7u == null) {
                                r7u = new R7U(c51678OxX2);
                                c51678OxX2.A0I = r7u;
                            }
                            interfaceC56033Ruf3.A74(r7u);
                        } catch (C55179Rbs unused) {
                        }
                    }
                    Float f = c51678OxX2.A0P;
                    if (f != null) {
                        c51678OxX2.Cys(f.floatValue());
                    }
                    C54138Qq1.A08(((AbstractC51679OxY) c51678OxX2).A01.A00);
                    C51678OxX.A07(c51678OxX2, AbstractC165597oP.A00(436));
                    return;
                case 7:
                    C53689QWx c53689QWx7 = (C53689QWx) obj;
                    C51678OxX c51678OxX3 = (C51678OxX) c51795P3a.A00;
                    c51678OxX3.A0O = c53689QWx7;
                    if (c51678OxX3.A0T || (interfaceC56033Ruf = c51678OxX3.A0i) == null || !interfaceC56033Ruf.isConnected()) {
                        return;
                    }
                    int i7 = c53689QWx7.A01;
                    if (i7 == 0) {
                        i = 0;
                    } else {
                        i = 1;
                        if (1 != i7) {
                            throw AbstractC50864Ofz.A11("Could not convert camera facing from optic: ", i7);
                        }
                    }
                    ((AbstractC51679OxY) c51678OxX3).A00 = i;
                    C51678OxX.A05(c51678OxX3, c53689QWx7);
                    Float f2 = c51678OxX3.A0P;
                    if (f2 != null) {
                        c51678OxX3.Cys(f2.floatValue());
                    }
                    C8F9 c8f92 = ((AbstractC51679OxY) c51678OxX3).A01;
                    C54138Qq1.A09(c8f92.A00);
                    C54138Qq1.A08(c8f92.A00);
                    return;
                case 8:
                    C53759QaS c53759QaS2 = (C53759QaS) obj;
                    C51671OxO c51671OxO2 = (C51671OxO) c51795P3a.A00;
                    synchronized (c51671OxO2.A03) {
                        if (c51671OxO2.A05 == C0RG.A01 && (interfaceC55902Rs4 = c51671OxO2.A04) != null) {
                            C52828Pu7 c52828Pu7A012 = AbstractC53609QSh.A01(c53759QaS2);
                            if (C54138Qq1.A0A()) {
                                interfaceC55902Rs4.COV();
                            } else {
                                C18N.A1C(C54138Qq1.A00(), new Object[]{interfaceC55902Rs4, c52828Pu7A012}, 11);
                            }
                        }
                    }
                    return;
                case 9:
                    C53689QWx c53689QWx8 = (C53689QWx) obj;
                    C24750yX.A0G(c53689QWx8, 0);
                    C52836PuF c52836PuF = (C52836PuF) c51795P3a.A00;
                    c52836PuF.A0A = c53689QWx8;
                    C54138Qq1.A09(c52836PuF.A07.A00);
                    return;
                case 10:
                    Bitmap bitmap = (Bitmap) obj;
                    C24750yX.A0G(bitmap, 0);
                    ((R21) c51795P3a.A00).Btf("OneCameraController", bitmap);
                    return;
                case 11:
                    ((P2W) c51795P3a.A00).A02 = false;
                    return;
                case 16:
                    c53689QWx2 = (C53689QWx) obj;
                    TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA3 = (TextureViewSurfaceTextureListenerC51385OsA) c51795P3a.A00;
                    textureViewSurfaceTextureListenerC51385OsA3.A06 = c53689QWx2;
                    TextureViewSurfaceTextureListenerC51385OsA.A01(c53689QWx2, textureViewSurfaceTextureListenerC51385OsA3);
                    Context context = textureViewSurfaceTextureListenerC51385OsA3.getContext();
                    OrientationEventListener c51375Orv = textureViewSurfaceTextureListenerC51385OsA3.A02;
                    if (c51375Orv == null) {
                        c51375Orv = new C51375Orv(context, textureViewSurfaceTextureListenerC51385OsA3, 0);
                        textureViewSurfaceTextureListenerC51385OsA3.A02 = c51375Orv;
                    }
                    if (c51375Orv.canDetectOrientation()) {
                        textureViewSurfaceTextureListenerC51385OsA3.A02.enable();
                    }
                    interfaceC55807Rq1 = textureViewSurfaceTextureListenerC51385OsA3.A07;
                    if (interfaceC55807Rq1 != null) {
                        interfaceC55807Rq1.C9I(c53689QWx2);
                        return;
                    }
                    return;
                case 17:
                    ((TextureViewSurfaceTextureListenerC51385OsA) c51795P3a.A00).A06 = null;
                    return;
                case 18:
                    TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA4 = (TextureViewSurfaceTextureListenerC51385OsA) c51795P3a.A00;
                    TextureViewSurfaceTextureListenerC51385OsA.A02((C53689QWx) obj, textureViewSurfaceTextureListenerC51385OsA4, textureViewSurfaceTextureListenerC51385OsA4.getWidth(), textureViewSurfaceTextureListenerC51385OsA4.getHeight());
                    return;
                case 20:
                    final C54043Qmt c54043Qmt6 = (C54043Qmt) c51795P3a.A00;
                    c54043Qmt6.A09 = (C53689QWx) obj;
                    InterfaceC55690Rmr interfaceC55690Rmr2 = c54043Qmt6.A03;
                    if (interfaceC55690Rmr2 != null) {
                        c54043Qmt6.A0O.A5r(interfaceC55690Rmr2);
                    }
                    c54043Qmt6.A07();
                    Context context2 = c54043Qmt6.A0P.getContext();
                    OrientationEventListener c51375Orv2 = c54043Qmt6.A01;
                    if (c51375Orv2 == null) {
                        c51375Orv2 = new C51375Orv(context2, c54043Qmt6, 1);
                        c54043Qmt6.A01 = c51375Orv2;
                    }
                    try {
                        if (c51375Orv2.canDetectOrientation()) {
                            c54043Qmt6.A01.enable();
                        }
                    } catch (RuntimeException unused2) {
                    }
                    InterfaceC56033Ruf interfaceC56033Ruf4 = c54043Qmt6.A0O;
                    InterfaceC55691Rms interfaceC55691Rms3 = c54043Qmt6.A04;
                    if (interfaceC55691Rms3 == null) {
                        interfaceC55691Rms3 = new InterfaceC55691Rms() { // from class: X.R7T
                            @Override // p000X.InterfaceC55691Rms
                            public final void CD8(String str4, String str5) {
                                C54043Qmt c54043Qmt7 = c54043Qmt6;
                                c54043Qmt7.A0H = true;
                                QWR.A00(c54043Qmt7).Cn5(null);
                                List list4 = c54043Qmt7.A0N.A00;
                                int size3 = list4.size();
                                for (int i8 = 0; i8 < size3; i8++) {
                                    ((InterfaceC55954RtA) list4.get(i8)).Bxc(str4, str5);
                                }
                            }
                        };
                        c54043Qmt6.A04 = interfaceC55691Rms3;
                    }
                    interfaceC56033Ruf4.D25(interfaceC55691Rms3);
                    C8F9 c8f93 = c54043Qmt6.A0N;
                    c8f93.A00.size();
                    C53689QWx c53689QWx9 = c54043Qmt6.A09;
                    List list4 = c8f93.A00;
                    int size3 = list4.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        ((InterfaceC55954RtA) list4.get(i8)).BxS(c53689QWx9);
                    }
                    return;
                case 21:
                    C54043Qmt c54043Qmt7 = (C54043Qmt) c51795P3a.A00;
                    InterfaceC56017RuN interfaceC56017RuN = c54043Qmt7.A0P;
                    C54043Qmt.A01((C53689QWx) obj, c54043Qmt7, interfaceC56017RuN.getWidth(), interfaceC56017RuN.getHeight());
                    return;
                case 22:
                    AbstractC54007Qlg.A01("ConcurrentFrontBackController", "Opening concurrent cameras completed successfully");
                    P3W p3w = (P3W) c51795P3a.A00;
                    C53974QkB c53974QkB2 = p3w.A03;
                    QQJ qqj5 = p3w.A02;
                    AbstractC54007Qlg.A01("ConcurrentFrontBackController", "Initialising and connecting concurrent cameras");
                    C54043Qmt c54043Qmt8 = c53974QkB2.A09;
                    R8X r8x = new R8X(qqj5, c53974QkB2, 1);
                    r8x.hashCode();
                    c54043Qmt8.A0N.A01(r8x);
                    AbstractC54007Qlg.A01("ConcurrentFrontBackController", "Calling onResume for the main camera");
                    c54043Qmt8.A0C(false);
                    return;
                case 23:
                    str = "ConcurrentFrontBackController";
                    str2 = "onPause completed";
                    AbstractC54007Qlg.A01(str, str2);
                    return;
                case 24:
                    str = "ConcurrentFrontBackController";
                    str2 = "Resumed concurrent front-back camera";
                    AbstractC54007Qlg.A01(str, str2);
                    return;
                case 25:
                    C51408Osg c51408Osg = (C51408Osg) c51795P3a.A00;
                    C53393QFe c53393QFe = AbstractC53883Qhv.A0r;
                    C24750yX.A0D(c53393QFe);
                    C53992Qki c53992Qki = (C53992Qki) C51408Osg.A01(c53393QFe, c51408Osg);
                    str3 = "cameraPreview";
                    if (c53992Qki != null && (docAuthManager2 = (DocAuthManager) c51408Osg.A04.BMe(C51408Osg.A06[0])) != null) {
                        int i9 = c53992Qki.A02;
                        int i10 = c53992Qki.A01;
                        TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA5 = c51408Osg.A02;
                        if (textureViewSurfaceTextureListenerC51385OsA5 != null) {
                            int width = textureViewSurfaceTextureListenerC51385OsA5.getWidth();
                            TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA6 = c51408Osg.A02;
                            if (textureViewSurfaceTextureListenerC51385OsA6 != null) {
                                docAuthManager2.onPreviewSizeChanged(i9, i10, width, textureViewSurfaceTextureListenerC51385OsA6.getHeight());
                                if (c51408Osg.A03) {
                                }
                                c53689QWx2 = c51408Osg.A01;
                                if (c53689QWx2 != null) {
                                }
                            }
                        }
                        C24750yX.A0O(str3);
                        throw C0RU.createAndThrow();
                    }
                    if (c51408Osg.A03) {
                        TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA7 = c51408Osg.A02;
                        if (textureViewSurfaceTextureListenerC51385OsA7 != null) {
                            textureViewSurfaceTextureListenerC51385OsA7.A0Q.A74(c51408Osg);
                        }
                        C24750yX.A0O(str3);
                        throw C0RU.createAndThrow();
                    }
                    c53689QWx2 = c51408Osg.A01;
                    if (c53689QWx2 != null) {
                        return;
                    }
                    interfaceC23460v8 = c51408Osg.A05;
                    c0k8Arr = C51408Osg.A06;
                    interfaceC55807Rq1 = (InterfaceC55807Rq1) interfaceC23460v8.BMe(c0k8Arr[1]);
                    if (interfaceC55807Rq1 != null) {
                    }
                    break;
                case 26:
                    C51409Osh c51409Osh = (C51409Osh) c51795P3a.A00;
                    C53393QFe c53393QFe2 = AbstractC53883Qhv.A0r;
                    C24750yX.A0D(c53393QFe2);
                    C53992Qki c53992Qki2 = (C53992Qki) C51409Osh.A01(c53393QFe2, c51409Osh);
                    str3 = "cameraPreview";
                    if (c53992Qki2 != null && (docAuthManager = (DocAuthManager) c51409Osh.A08.BMe(C51409Osh.A0B[0])) != null) {
                        int i11 = c53992Qki2.A02;
                        int i12 = c53992Qki2.A01;
                        TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA8 = c51409Osh.A02;
                        if (textureViewSurfaceTextureListenerC51385OsA8 != null) {
                            int width2 = textureViewSurfaceTextureListenerC51385OsA8.getWidth();
                            TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA9 = c51409Osh.A02;
                            if (textureViewSurfaceTextureListenerC51385OsA9 != null) {
                                docAuthManager.onPreviewSizeChanged(i11, i12, width2, textureViewSurfaceTextureListenerC51385OsA9.getHeight());
                                if (c51409Osh.A05) {
                                }
                                c53689QWx2 = c51409Osh.A01;
                                if (c53689QWx2 != null) {
                                }
                            }
                        }
                        C24750yX.A0O(str3);
                        throw C0RU.createAndThrow();
                    }
                    if (c51409Osh.A05) {
                        TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA10 = c51409Osh.A02;
                        if (textureViewSurfaceTextureListenerC51385OsA10 != null) {
                            textureViewSurfaceTextureListenerC51385OsA10.A0Q.A74(c51409Osh);
                        }
                        C24750yX.A0O(str3);
                        throw C0RU.createAndThrow();
                    }
                    c53689QWx2 = c51409Osh.A01;
                    if (c53689QWx2 != null) {
                        return;
                    }
                    interfaceC23460v8 = c51409Osh.A09;
                    c0k8Arr = C51409Osh.A0B;
                    interfaceC55807Rq1 = (InterfaceC55807Rq1) interfaceC23460v8.BMe(c0k8Arr[1]);
                    if (interfaceC55807Rq1 != null) {
                    }
                    break;
                case 27:
                    Bitmap bitmap2 = (Bitmap) obj;
                    IRF irf = (IRF) c51795P3a.A00;
                    if (bitmap2 == null) {
                        irf.A02.A03();
                        AbstractC69163Ep.A00().CqL(164832702, "memu_onboarding");
                        return;
                    }
                    Function1 function1 = irf.A04;
                    C39545Iqm c39545Iqm = new C39545Iqm();
                    c39545Iqm.A00 = bitmap2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function1.invoke(c39545Iqm);
                    return;
            }
        } else {
            if (this instanceof P3R) {
                return;
            }
            if (this instanceof P3U) {
                P3U p3u = (P3U) this;
                AbstractC54007Qlg.A01("ConcurrentFrontBackController", "Main camera disconnected successfully");
                C53974QkB.A02(p3u.A00, p3u.A01, p3u.A02);
                return;
            }
            if (this instanceof P3W) {
                P3W p3w2 = (P3W) this;
                AbstractC54007Qlg.A01("ConcurrentFrontBackController", "Disconnection completed successfully");
                C53974QkB c53974QkB3 = p3w2.A03;
                C54043Qmt c54043Qmt9 = c53974QkB3.A08;
                if (c54043Qmt9 == null) {
                    int i13 = p3w2.A00;
                    View view = p3w2.A01;
                    AbstractC54007Qlg.A01("ConcurrentFrontBackController", "Creating auxiliary instance");
                    C54043Qmt c54043Qmt10 = c53974QkB3.A09;
                    InterfaceC56017RuN interfaceC56017RuN2 = c54043Qmt10.A0P;
                    Context context3 = interfaceC56017RuN2.getContext();
                    if (view != null) {
                        if (view instanceof TextureView) {
                            R8V r8v = new R8V();
                            r8v.A08 = true;
                            r8v.A06 = new ViewOnAttachStateChangeListenerC54164QxT(r8v, 2);
                            r8v.A05 = new TextureViewSurfaceTextureListenerC54161QxQ(r8v, 5);
                            r8v.A01 = interfaceC56017RuN2.Adk();
                            r8v.A00 = interfaceC56017RuN2.Adj();
                            r8v.D6b(view);
                            r8t2 = r8v;
                        } else {
                            R8U r8u = new R8U();
                            r8u.A04 = new ViewOnAttachStateChangeListenerC54164QxT(r8u, 1);
                            r8u.A02 = new SurfaceHolderCallbackC54153QxF(r8u, 2);
                            r8u.A01 = interfaceC56017RuN2.Adk();
                            r8u.A00 = interfaceC56017RuN2.Adj();
                            r8u.D6b(view);
                            r8t2 = r8u;
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r8t = r8t2;
                    } else {
                        R8T r8t3 = new R8T();
                        r8t3.A02 = context3;
                        r8t3.A01 = interfaceC56017RuN2.getWidth();
                        r8t3.A00 = interfaceC56017RuN2.getHeight();
                        r8t = r8t3;
                    }
                    c54043Qmt9 = new C54043Qmt(context3, c54043Qmt10.A0M, c54043Qmt10.A05, c54043Qmt10.A06, r8t, c54043Qmt10.A0R, c54043Qmt10.A0S, c54043Qmt10.A0D, i13 == 1 ? 0 : 1, c54043Qmt10.A0G, true);
                    c54043Qmt10.A0C = c54043Qmt9;
                    InterfaceC55913RsF c54490R7x = c54043Qmt10.A08;
                    if (c54490R7x == null) {
                        c54490R7x = new C54490R7x();
                    }
                    c54043Qmt9.A0A(c54490R7x);
                    C54043Qmt.A00(c54043Qmt10).AWK(InterfaceC56101Rvr.A0X);
                    c54043Qmt9.A07 = null;
                    c53974QkB3.A08 = c54043Qmt9;
                    c54043Qmt9.A0P.D5l(false);
                }
                if (p3w2.A00 == 1) {
                    c54043Qmt = c53974QkB3.A09;
                    interfaceC55693Rmu = c53974QkB3.A02;
                    interfaceC55693Rmu2 = c53974QkB3.A01;
                } else {
                    c54043Qmt = c54043Qmt9;
                    interfaceC55693Rmu = c53974QkB3.A01;
                    c54043Qmt9 = c53974QkB3.A09;
                    interfaceC55693Rmu2 = c53974QkB3.A02;
                }
                C51795P3a c51795P3a2 = new C51795P3a(p3w2, 22);
                AbstractC54007Qlg.A01("ConcurrentFrontBackController", "Opening concurrent cameras");
                c54043Qmt.A0O.Cfg(new P3Y(interfaceC55693Rmu, interfaceC55693Rmu2, c51795P3a2, c54043Qmt, c54043Qmt9, c53974QkB3), c53974QkB3.A0B, 1);
                return;
            }
            if (this instanceof P3Y) {
                P3Y p3y2 = (P3Y) this;
                C53689QWx c53689QWx10 = (C53689QWx) obj;
                AbstractC54007Qlg.A01("ConcurrentFrontBackController", "Front camera opened successfully");
                C53974QkB c53974QkB4 = p3y2.A05;
                C54043Qmt c54043Qmt11 = c53974QkB4.A09;
                C54043Qmt c54043Qmt12 = p3y2.A04;
                if (c54043Qmt11 == c54043Qmt12) {
                    c53974QkB4.A00 = c53689QWx10.A01;
                }
                InterfaceC56033Ruf interfaceC56033Ruf5 = c54043Qmt12.A0O;
                interfaceC56033Ruf5.A75(p3y2.A01);
                interfaceC56033Ruf5.A76(c53974QkB4.A0A);
                c54043Qmt12.A08(c53689QWx10.A01);
                p3y2.A03.A0O.Cfg(new P3T(c53689QWx10, p3y2, 17), c53974QkB4.A0B, 0);
                return;
            }
            if (this instanceof P3X) {
                P3X p3x = (P3X) this;
                p3x.A02.A00 = SystemClock.elapsedRealtime();
                qqj = p3x.A01;
                qqj.A04(obj);
                return;
            }
            if (!(this instanceof P3V)) {
                if (!(this instanceof P3Q)) {
                    if (this instanceof P3Z) {
                        P3Z p3z = (P3Z) this;
                        InterfaceC22158Agm interfaceC22158Agm = p3z.A01;
                        if (interfaceC22158Agm != null && !(interfaceC22158Agm instanceof InterfaceC22297AjK)) {
                            Looper looperMyLooper = Looper.myLooper();
                            handler = p3z.A00;
                            if (looperMyLooper != handler.getLooper()) {
                                runnableC54731RLb = new RunnableC54732RLc(p3z);
                            }
                        }
                        P3Z.A00(p3z);
                        return;
                    }
                    P3S p3s = (P3S) this;
                    if (p3s.A01 != null) {
                        Looper looperMyLooper2 = Looper.myLooper();
                        handler = p3s.A00;
                        if (looperMyLooper2 != handler.getLooper()) {
                            runnableC54731RLb = new RunnableC54731RLb(p3s);
                        }
                    }
                    InterfaceC22084AfR interfaceC22084AfR = p3s.A01;
                    if (interfaceC22084AfR != null) {
                        interfaceC22084AfR.CYM();
                        return;
                    }
                    return;
                    handler.post(runnableC54731RLb);
                    return;
                }
                P3Q p3q = (P3Q) this;
                if (p3q instanceof C51660OxD) {
                    C51660OxD c51660OxD = (C51660OxD) p3q;
                    C53689QWx c53689QWx11 = (C53689QWx) obj;
                    QPv qPv = c51660OxD.A02;
                    R7P r7p = qPv.A00;
                    try {
                        if (r7p.A03 != null) {
                            r7p.A01.A74(r7p.A03);
                        }
                    } catch (C55179Rbs unused3) {
                    }
                    qPv.A02.BTq(AbstractC36435HSq.A0T(), c51660OxD.A01, c51660OxD.A00, c53689QWx11.A01);
                } else if (p3q instanceof C51659OxC) {
                    C51659OxC c51659OxC = (C51659OxC) p3q;
                    C53689QWx c53689QWx12 = (C53689QWx) obj;
                    R7O r7o2 = (R7O) c51659OxC.A00;
                    C53568QOk c53568QOk = (C53568QOk) c51659OxC.A01;
                    AbstractC53883Qhv abstractC53883Qhv = c53689QWx12.A03;
                    R7O.A01(r7o2, AbstractC50864Ofz.A0a(abstractC53883Qhv), (C53992Qki) abstractC53883Qhv.A05(AbstractC53883Qhv.A0l), (C53992Qki) abstractC53883Qhv.A05(AbstractC53883Qhv.A0z), c53689QWx12.A01);
                    if (c53568QOk != null) {
                        try {
                            r7o2.A03(c53568QOk, new C51795P3a(r7o2, 3));
                        } catch (C55179Rbs unused4) {
                        }
                    }
                    R7W r7w = r7o2.A0B;
                    boolean zIsEmpty = r7w.A01.A00.A00.isEmpty();
                    QPv qPv2 = r7w.A00;
                    if (zIsEmpty) {
                        if (QPv.A00(qPv2)) {
                            qPv2.A00.A00(null);
                        }
                    } else if (QPv.A00(qPv2)) {
                        qPv2.A00.A00(r7w);
                    }
                    if (r7o2.A01 != null && QPv.A00(r7o2.A0C)) {
                        r7o2.A01.onSuccess();
                    }
                } else if (p3q instanceof C51658OxB) {
                    C51658OxB c51658OxB = (C51658OxB) p3q;
                    if (1 - c51658OxB.f3105$t == 0) {
                        C53689QWx c53689QWx13 = (C53689QWx) obj;
                        AbstractC53883Qhv abstractC53883Qhv2 = c53689QWx13.A03;
                        R7O.A01((R7O) c51658OxB.A00, AbstractC50864Ofz.A0a(abstractC53883Qhv2), (C53992Qki) abstractC53883Qhv2.A05(AbstractC53883Qhv.A0l), (C53992Qki) abstractC53883Qhv2.A05(AbstractC53883Qhv.A0z), c53689QWx13.A01);
                    }
                }
                p3q.A00.A04(obj);
                return;
            }
            P3V p3v = (P3V) this;
            switch (p3v.f3117$t) {
                case 0:
                    return;
                case 1:
                    ((R8G) p3v.A00).A0A((InterfaceC55914RsG) p3v.A01, (C53719QZa) p3v.A02);
                    return;
                default:
                    c53689QWx = (C53689QWx) obj;
                    ((R8F) p3v.A00).A03 = c53689QWx;
                    obj2 = p3v.A01;
                    break;
            }
            qqj2 = (QQJ) obj2;
        }
        qqj2.A04(c53689QWx);
    }

    public void A05(CancellationException cancellationException) {
        if (this instanceof C51795P3a) {
            C51795P3a c51795P3a = (C51795P3a) this;
            if (3 - c51795P3a.f3118$t != 0) {
                c51795P3a.A03(cancellationException);
                return;
            }
            return;
        }
        if (this instanceof P3Q) {
            P3Q p3q = (P3Q) this;
            p3q.A06();
            p3q.A00.A05(cancellationException);
            return;
        }
        if (!(this instanceof P3Z)) {
            if (this instanceof P3S) {
                P3S.A00((P3S) this, cancellationException);
                return;
            } else {
                A03(cancellationException);
                return;
            }
        }
        P3Z p3z = (P3Z) this;
        if (p3z.A01 != null) {
            Looper looperMyLooper = Looper.myLooper();
            Handler handler = p3z.A00;
            if (looperMyLooper != handler.getLooper()) {
                handler.post(new RunnableC54733RLd(p3z));
                return;
            }
        }
        InterfaceC22158Agm interfaceC22158Agm = p3z.A01;
        if (interfaceC22158Agm != null) {
            interfaceC22158Agm.C9y();
        }
    }
}
