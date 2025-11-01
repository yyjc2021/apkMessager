package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.media.MediaRecorder;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R8H implements InterfaceC56033Ruf {
    public static final Camera.ShutterCallback A0g = new Camera.ShutterCallback() { // from class: X.Qpc
        @Override // android.hardware.Camera.ShutterCallback
        public final void onShutter() {
        }
    };
    public static volatile R8H A0h;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Context A04;
    public Camera.ErrorCallback A05;
    public InterfaceC55692Rmt A06;
    public OYO A07;
    public C53984QkP A08;
    public QRE A09;
    public C53556QNw A0A;
    public QRC A0B;
    public QMY A0C;
    public QpY A0D;
    public C52865Pul A0E;
    public C8F9 A0F;
    public C8F9 A0G;
    public C8F9 A0H;
    public InterfaceC56101Rvr A0I;
    public QPx A0J;
    public C53768Qag A0K;
    public C53786QbC A0L;
    public C53759QaS A0M;
    public InterfaceC55867RrL A0N;
    public FutureTask A0O;
    public AtomicBoolean A0P;
    public AtomicBoolean A0Q;
    public AtomicBoolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public Matrix A0V;
    public C52377PmF A0W;
    public boolean A0X;
    public boolean A0Y;
    public volatile int A0Z;
    public volatile Camera A0a;
    public volatile QP5 A0b;
    public volatile InterfaceC56020RuQ A0c;
    public volatile FutureTask A0d;
    public volatile boolean A0e;
    public volatile boolean A0f;

    public static int A00(int i) {
        if (i == 1) {
            return 90;
        }
        if (i != 2) {
            return i != 3 ? 0 : 270;
        }
        return 180;
    }

    public static int A01(R8H r8h, int i) throws ExecutionException, InterruptedException {
        int i2 = r8h.A00;
        int iA04 = r8h.A08.A04(i2);
        int iA00 = A00(i);
        return (i2 == 1 ? 360 - ((iA04 + iA00) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH) : (iA04 - iA00) + HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int A02(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case 109935:
                    if (str.equals("off")) {
                        return 0;
                    }
                    break;
                case 1628397:
                    if (str.equals("50hz")) {
                        return 1;
                    }
                    break;
                case 1658188:
                    if (str.equals("60hz")) {
                        return 2;
                    }
                    break;
                case 3005871:
                    if (str.equals("auto")) {
                        return 3;
                    }
                    break;
            }
        }
        return -1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int A03(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1635350969:
                    if (str.equals("blackboard")) {
                        return 7;
                    }
                    break;
                case 3002044:
                    if (str.equals("aqua")) {
                        return 8;
                    }
                    break;
                case 3357411:
                    if (str.equals("mono")) {
                        return 1;
                    }
                    break;
                case 3387192:
                    if (str.equals("none")) {
                        return 0;
                    }
                    break;
                case 109324790:
                    if (str.equals("sepia")) {
                        return 4;
                    }
                    break;
                case 261182557:
                    if (str.equals("whiteboard")) {
                        return 6;
                    }
                    break;
                case 921111605:
                    if (str.equals("negative")) {
                        return 2;
                    }
                    break;
                case 1473417203:
                    if (str.equals("solarize")) {
                        return 3;
                    }
                    break;
                case 2008448231:
                    if (str.equals("posterize")) {
                        return 5;
                    }
                    break;
            }
        }
        return -1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int A04(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case 3551:
                    if (str.equals("on")) {
                        return 1;
                    }
                    break;
                case 109935:
                    if (str.equals("off")) {
                        return 0;
                    }
                    break;
                case 3005871:
                    if (str.equals("auto")) {
                        return 2;
                    }
                    break;
                case 110547964:
                    if (str.equals("torch")) {
                        return 3;
                    }
                    break;
                case 1081542389:
                    if (str.equals("red-eye")) {
                        return 4;
                    }
                    break;
            }
        }
        return -1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int A05(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -194628547:
                    if (str.equals("continuous-video")) {
                        return 3;
                    }
                    break;
                case 3005871:
                    if (str.equals("auto")) {
                        return 1;
                    }
                    break;
                case 3108534:
                    if (str.equals("edof")) {
                        return 5;
                    }
                    break;
                case 97445748:
                    if (str.equals("fixed")) {
                        return 0;
                    }
                    break;
                case 103652300:
                    if (str.equals("macro")) {
                        return 2;
                    }
                    break;
                case 173173288:
                    if (str.equals("infinity")) {
                        return 6;
                    }
                    break;
                case 910005312:
                    if (str.equals("continuous-picture")) {
                        return 4;
                    }
                    break;
            }
        }
        return -1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int A06(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1422950858:
                    return !str.equals("action") ? -1 : 2;
                case -1350043241:
                    if (str.equals("theatre")) {
                        return 7;
                    }
                    break;
                case -895760513:
                    if (str.equals("sports")) {
                        return 13;
                    }
                    break;
                case -891172202:
                    if (str.equals("sunset")) {
                        return 10;
                    }
                    break;
                case -333584256:
                    if (str.equals("barcode")) {
                        return 16;
                    }
                    break;
                case -300277408:
                    if (str.equals("steadyphoto")) {
                        return 11;
                    }
                    break;
                case -264202484:
                    if (str.equals("fireworks")) {
                        return 12;
                    }
                    break;
                case 103158:
                    if (str.equals("hdr")) {
                        return 17;
                    }
                    break;
                case 3005871:
                    if (str.equals("auto")) {
                        return 0;
                    }
                    break;
                case 3535235:
                    if (str.equals("snow")) {
                        return 9;
                    }
                    break;
                case 93610339:
                    if (str.equals("beach")) {
                        return 8;
                    }
                    break;
                case 104817688:
                    if (str.equals("night")) {
                        return 5;
                    }
                    break;
                case 106437350:
                    if (str.equals("party")) {
                        return 14;
                    }
                    break;
                case 729267099:
                    if (str.equals("portrait")) {
                        return 3;
                    }
                    break;
                case 1430647483:
                    if (str.equals("landscape")) {
                        return 4;
                    }
                    break;
                case 1664284080:
                    if (str.equals("night-portrait")) {
                        return 6;
                    }
                    break;
                case 1900012073:
                    if (str.equals("candlelight")) {
                        return 15;
                    }
                    break;
            }
        }
        return -1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int A07(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -939299377:
                    return !str.equals("incandescent") ? -1 : 2;
                case -719316704:
                    if (str.equals("warm-fluorescent")) {
                        return 4;
                    }
                    break;
                case 3005871:
                    if (str.equals("auto")) {
                        return 1;
                    }
                    break;
                case 109399597:
                    if (str.equals("shade")) {
                        return 8;
                    }
                    break;
                case 474934723:
                    if (str.equals("cloudy-daylight")) {
                        return 6;
                    }
                    break;
                case 1650323088:
                    if (str.equals("twilight")) {
                        return 7;
                    }
                    break;
                case 1902580840:
                    if (str.equals("fluorescent")) {
                        return 3;
                    }
                    break;
                case 1942983418:
                    if (str.equals("daylight")) {
                        return 5;
                    }
                    break;
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C53689QWx A08(R8H r8h, InterfaceC56101Rvr interfaceC56101Rvr, QPx qPx, int i) {
        C53467QIr c53467QIrBNM;
        C0T6.A01("Camera1Device.initialiseCamera", -1360237865);
        C53958Qju.A01("initialiseCamera should not run on the UI thread");
        if (qPx == null) {
            throw AnonymousClass001.A0L("StartupConfiguration cannot be null");
        }
        SystemClock.elapsedRealtime();
        if (r8h.A0a == null) {
            throw AnonymousClass001.A0T("Can't connect to the camera service.");
        }
        AbstractC54007Qlg.A00(39, 0, null);
        AtomicBoolean atomicBoolean = r8h.A0P;
        if (atomicBoolean.get() && qPx.equals(r8h.A0J) && r8h.A0c == qPx.A02 && r8h.A01 == i && !AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A0W, interfaceC56101Rvr)) {
            if (r8h.A0A.A00.A01()) {
                A0C(r8h);
            }
            return new C53689QWx(r8h.Ae1(), null, r8h.BDS(), r8h.A00, false);
        }
        r8h.A0I = interfaceC56101Rvr;
        r8h.A0J = qPx;
        InterfaceC56020RuQ interfaceC56020RuQ = qPx.A02;
        r8h.A0c = interfaceC56020RuQ;
        r8h.A0A.A00(false, r8h.A0a);
        PfD pfD = (PfD) r8h.A0I.AWK(InterfaceC56101Rvr.A0V);
        PfD pfD2 = (PfD) r8h.A0I.AWK(InterfaceC56101Rvr.A0c);
        r8h.A0U = AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A0L, interfaceC56101Rvr);
        boolean zA1Z = AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A0Q, interfaceC56101Rvr);
        r8h.A01 = i;
        int iA01 = A01(r8h, i);
        C51803P3i c51803P3iA00 = r8h.A0E.A00(r8h.A00);
        if (zA1Z) {
            AbstractC53851QhI.A03(AbstractC53883Qhv.A0c, c51803P3iA00, new C53992Qki(0, 0));
        }
        r8h.A0I.AWK(InterfaceC56101Rvr.A0Z);
        int i2 = qPx.A01;
        int i3 = qPx.A00;
        InterfaceC55913RsF interfaceC55913RsF = (InterfaceC55913RsF) r8h.A0I.AWK(InterfaceC56101Rvr.A0Y);
        QYE qyeA01 = r8h.A0E.A01(r8h.A00);
        PfD pfD3 = PfD.DEACTIVATED;
        boolean zEquals = pfD2.equals(pfD3);
        if (zEquals || pfD.equals(pfD3)) {
            boolean zEquals2 = pfD.equals(pfD3);
            if (zEquals) {
                c53467QIrBNM = !zEquals2 ? interfaceC55913RsF.B5Q(AbstractC50863Ofy.A13(QYE.A12, qyeA01), (List) qyeA01.A02(QYE.A16), i2, i3, iA01) : interfaceC55913RsF.B76(AbstractC50863Ofy.A13(QYE.A16, qyeA01), i2, i3, iA01);
            } else if (zEquals2) {
                c53467QIrBNM = interfaceC55913RsF.BNM(AbstractC50863Ofy.A13(QYE.A1C, qyeA01), (List) qyeA01.A02(QYE.A16), i2, i3, iA01);
            }
        } else {
            c53467QIrBNM = interfaceC55913RsF.AfA(pfD, pfD2, AbstractC50863Ofy.A13(QYE.A12, qyeA01), AbstractC50863Ofy.A13(QYE.A1C, qyeA01), (List) qyeA01.A02(QYE.A16), i2, i3, iA01);
        }
        if (c53467QIrBNM == null) {
            throw AnonymousClass001.A0T("SizeSetter returned a null OptimalSize");
        }
        C53992Qki c53992Qki = c53467QIrBNM.A00;
        if (c53992Qki != null) {
            AbstractC53851QhI.A03(AbstractC53883Qhv.A0l, c51803P3iA00, c53992Qki);
        } else if (c53467QIrBNM.A01 == null) {
            throw AnonymousClass001.A0T("SizeSetter returned null sizes!");
        }
        C53992Qki c53992Qki2 = c53467QIrBNM.A01;
        if (c53992Qki2 != null) {
            AbstractC53851QhI.A03(AbstractC53883Qhv.A0r, c51803P3iA00, c53992Qki2);
        }
        C53992Qki c53992Qki3 = c53467QIrBNM.A02;
        if (c53992Qki3 != null) {
            AbstractC53851QhI.A03(AbstractC53883Qhv.A0z, c51803P3iA00, c53992Qki3);
        }
        ((AbstractC53851QhI) c51803P3iA00).A00.A02(AbstractC53883Qhv.A0o, ((InterfaceC55699Rn0) r8h.A0I.AWK(InterfaceC56101Rvr.A0H)).B70(AbstractC50863Ofy.A13(QYE.A14, c51803P3iA00.A00)));
        c51803P3iA00.A03();
        C53735QZy.A00(AbstractC53883Qhv.A00, ((AbstractC53851QhI) c51803P3iA00).A00, 3);
        C53735QZy.A00(AbstractC53883Qhv.A10, ((AbstractC53851QhI) c51803P3iA00).A00, 1);
        C53735QZy.A00(AbstractC53883Qhv.A0t, ((AbstractC53851QhI) c51803P3iA00).A00, 0);
        int i4 = r8h.A00;
        C52865Pul c52865Pul = r8h.A0E;
        QYE qyeA012 = c52865Pul.A01(i4);
        Number number = (Number) r8h.A0I.AWK(InterfaceC56101Rvr.A0S);
        if (number.intValue() != 0) {
            AbstractC53851QhI.A03(AbstractC53883Qhv.A0a, c51803P3iA00, number);
        }
        c51803P3iA00.A02();
        QRC qrc = r8h.A0B;
        qrc.A01(r8h.A0a);
        AbstractC53883Qhv abstractC53883QhvA02 = c52865Pul.A02(i4);
        C53393QFe c53393QFe = AbstractC53883Qhv.A0r;
        C53992Qki c53992Qki4 = (C53992Qki) AbstractC50863Ofy.A0l(c53393QFe, abstractC53883QhvA02);
        int i5 = c53992Qki4.A02;
        int i6 = c53992Qki4.A01;
        C0T6.A01(AbstractC10760Rg.A0C(i5, i6, "startCameraPreview ", "x"), -1727691802);
        AbstractC54007Qlg.A00(37, 0, null);
        C53393QFe c53393QFe2 = AbstractC53883Qhv.A0n;
        SurfaceTexture surfaceTextureBHE = interfaceC56020RuQ.BHE(i5, i6, AbstractC50865Og0.A0D(c53393QFe2, abstractC53883QhvA02), r8h.A08.A04(i4), r8h.A0Z, A00(r8h.A01), i4, 0, AbstractC50864Ofz.A1a(QYE.A0Y, qyeA012));
        AbstractC54007Qlg.A00(38, 0, null);
        if (surfaceTextureBHE != null) {
            r8h.A0a.setPreviewTexture(surfaceTextureBHE);
        }
        boolean zDLo = interfaceC56020RuQ.DLo();
        Camera camera = r8h.A0a;
        if (zDLo) {
            camera.setDisplayOrientation(A01(r8h, 0));
        } else {
            camera.setDisplayOrientation(iA01);
        }
        r8h.A0Y = AbstractC50864Ofz.A1a(QYE.A0f, qyeA012);
        atomicBoolean.set(true);
        r8h.A0Q.set(false);
        r8h.A0f = AbstractC50864Ofz.A1a(QYE.A0k, qyeA012);
        QpY qpY = r8h.A0D;
        Camera camera2 = r8h.A0a;
        int i7 = r8h.A00;
        qpY.A03 = camera2;
        qpY.A00 = i7;
        C52865Pul c52865Pul2 = qpY.A05;
        QYE qyeA013 = c52865Pul2.A01(i7);
        qpY.A0A = AbstractC50863Ofy.A13(QYE.A1F, qyeA013);
        qpY.A0E = AbstractC50864Ofz.A1a(QYE.A0j, qyeA013);
        qpY.A09 = AbstractC50865Og0.A0D(AbstractC53883Qhv.A12, c52865Pul2.A02(i7));
        qpY.A01 = AbstractC50864Ofz.A09(QYE.A0o, c52865Pul2.A01(i7));
        Camera camera3 = qpY.A03;
        C06D.A02(camera3);
        camera3.setZoomChangeListener(qpY);
        qpY.A0B = true;
        QRE qre = r8h.A09;
        Camera camera4 = r8h.A0a;
        int i8 = r8h.A00;
        qre.A05.A06("The FocusController must be prepared on the Optic thread.");
        qre.A01 = camera4;
        qre.A00 = i8;
        qre.A09 = true;
        qre.A08 = false;
        qre.A07 = false;
        qre.A06 = true;
        qre.A0A = false;
        A0G(r8h, i5, i6);
        qrc.A02(r8h.A0a, (C53992Qki) abstractC53883QhvA02.A05(c53393QFe), AbstractC50865Og0.A0D(c53393QFe2, abstractC53883QhvA02));
        A0C(r8h);
        C53911QiT c53911QiTA00 = C53911QiT.A00();
        c53911QiTA00.A01 = 0L;
        c53911QiTA00.A02 = 0L;
        SystemClock.elapsedRealtime();
        C53689QWx c53689QWx = new C53689QWx(qyeA012, null, abstractC53883QhvA02, i4, false);
        AbstractC54007Qlg.A00(40, 0, null);
        C0T6.A00(1013111477);
        C0T6.A00(1752859901);
        return c53689QWx;
    }

    private void A09(QQJ qqj, FileDescriptor fileDescriptor, String str) {
        if (str == null && fileDescriptor == null) {
            throw AnonymousClass001.A0L("Both videoPath and videoFileDescriptor cannot be null, one must contain a valid value");
        }
        if (!isConnected()) {
            qqj.A03(AnonymousClass001.A0T("Can't record video before it's initialised."));
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.A0e = true;
        this.A0L.A00(new P3T(qqj, this, 4), "start_video", new CallableC55036RXy(this, fileDescriptor, str, 1, jElapsedRealtime));
    }

    public static void A0A(R8H r8h) {
        if (r8h.A0a != null) {
            A0E(r8h);
            r8h.A0P.set(false);
            r8h.A0Q.set(false);
            Camera camera = r8h.A0a;
            r8h.A0a = null;
            QpY qpY = r8h.A0D;
            if (qpY.A0B) {
                Handler handler = qpY.A04;
                handler.removeMessages(1);
                handler.removeMessages(2);
                qpY.A0A = null;
                Camera camera2 = qpY.A03;
                C06D.A02(camera2);
                camera2.setZoomChangeListener(null);
                qpY.A03 = null;
                qpY.A0B = false;
            }
            QRE qre = r8h.A09;
            qre.A05.A06("The FocusController must be released on the Optic thread.");
            qre.A09 = false;
            qre.A01 = null;
            qre.A08 = false;
            qre.A07 = false;
            r8h.A0f = false;
            C52865Pul c52865Pul = r8h.A0E;
            c52865Pul.A02.remove(C53984QkP.A00(c52865Pul.A03, r8h.A00));
            r8h.A0L.A03("close_camera_on_camera_handler_thread", new CallableC51116OkM(camera, r8h, 7));
        }
    }

    public static void A0B(R8H r8h) {
        try {
            try {
                if (r8h.A0e) {
                    A0D(r8h);
                }
            } catch (RuntimeException e) {
                Log.e("Camera1Device", "Stop video recording failed, likely due to nothing being captured", e);
            }
            if (r8h.A0a != null) {
                A0A(r8h);
                r8h.A0B.A00();
            }
            if (r8h.A0c != null) {
                r8h.A0c.Cn5(r8h.A0c.BHG());
            }
            r8h.A0c = null;
            r8h.A0J = null;
        } finally {
            if (r8h.A0a != null) {
                A0A(r8h);
                r8h.A0B.A00();
            }
            if (r8h.A0c != null) {
                r8h.A0c.Cn5(r8h.A0c.BHG());
            }
            r8h.A0c = null;
            r8h.A0J = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0C(R8H r8h) {
        if (r8h.isConnected()) {
            InterfaceC55692Rmt r7v = r8h.A06;
            if (r7v == null) {
                r7v = new R7V(r8h);
                r8h.A06 = r7v;
            }
            r8h.A74(r7v);
            C53556QNw c53556QNw = r8h.A0A;
            Camera camera = r8h.A0a;
            QPK qpk = c53556QNw.A00;
            ReentrantLock reentrantLock = qpk.A01;
            reentrantLock.lock();
            if (camera != null) {
                try {
                    reentrantLock.lock();
                    try {
                        reentrantLock.lock();
                        boolean zA1P = AnonymousClass001.A1P(qpk.A00 & 2, 2);
                        reentrantLock.unlock();
                        if (!zA1P) {
                            reentrantLock.lock();
                            boolean zA1P2 = AnonymousClass001.A1P(qpk.A00 & 4, 4);
                            reentrantLock.unlock();
                            boolean z = zA1P2;
                            reentrantLock.unlock();
                            if (!z && !qpk.A00()) {
                                reentrantLock.lock();
                                if (!qpk.A01()) {
                                    throw AnonymousClass001.A0P("Cannot progress to STARTING, not in STOPPED state");
                                }
                                qpk.A00 = 1;
                                reentrantLock.unlock();
                                AbstractC54007Qlg.A00(32, 0, null);
                                C0R8.A01(camera);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    } finally {
                        reentrantLock.unlock();
                    }
                } finally {
                    AbstractC54007Qlg.A00(33, 0, null);
                }
            }
        }
    }

    public static void A0D(R8H r8h) throws IllegalStateException, IOException {
        try {
            InterfaceC55867RrL interfaceC55867RrL = r8h.A0N;
            if (interfaceC55867RrL != null) {
                interfaceC55867RrL.DDR("camera_1_unknown");
                r8h.A0N = null;
            }
        } finally {
            r8h.A0J(null);
            r8h.A0e = false;
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.R8H) */
    public static synchronized void A0E(R8H r8h) {
        synchronized (r8h) {
            FutureTask futureTask = r8h.A0d;
            if (futureTask != null) {
                r8h.A0L.A08(futureTask);
                r8h.A0d = null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0486 A[PHI: r1 r5
      0x0486: PHI (r1v14 java.lang.String) = (r1v13 java.lang.String), (r1v30 java.lang.String), (r1v32 java.lang.String), (r1v31 java.lang.String) binds: [B:179:0x046a, B:181:0x0476, B:199:0x04da, B:184:0x0484] A[DONT_GENERATE, DONT_INLINE]
      0x0486: PHI (r5v5 java.lang.String) = (r5v4 java.lang.String), (r5v4 java.lang.String), (r5v6 java.lang.String), (r5v7 java.lang.String) binds: [B:179:0x046a, B:181:0x0476, B:199:0x04da, B:184:0x0484] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x012c  */
    /* JADX WARN: Type inference failed for: r13v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v13, types: [int[], java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0F(final R8H r8h, int i) {
        ArrayList arrayListA0u;
        boolean z;
        List listA00;
        List listA002;
        List listA003;
        List listA004;
        List listA005;
        List listA006;
        List listUnmodifiableList;
        boolean z2;
        Iterator it;
        C52646Pqs c52646Pqs;
        int jpegThumbnailQuality;
        Camera.Size pictureSize;
        Camera.Size previewSize;
        if (r8h.A04.checkSelfPermission("android.permission.CAMERA") != 0) {
            throw new SecurityException("Open Camera 1 failed: No camera permissions!");
        }
        C53958Qju.A01("Should not check for open camera on the UI thread.");
        if (r8h.A0a == null || r8h.A00 != i) {
            int iA00 = C53984QkP.A00(r8h.A08, i);
            if (iA00 == -1) {
                throw new C55208RcW(AbstractC10760Rg.A0V("Open Camera 1 failed: camera facing is not available: ", i));
            }
            A0A(r8h);
            C53911QiT.A00().A00 = SystemClock.elapsedRealtime();
            Camera camera = (Camera) r8h.A0L.A03("open_camera_on_camera_handler_thread", new CallableC55027RXp(iA00, 2, r8h));
            C06D.A02(camera);
            r8h.A0a = camera;
            r8h.A00 = i;
            Camera camera2 = r8h.A0a;
            Camera.ErrorCallback errorCallback = r8h.A05;
            if (errorCallback == null) {
                errorCallback = new Camera.ErrorCallback() { // from class: X.QpX
                    @Override // android.hardware.Camera.ErrorCallback
                    public final void onError(int i2, Camera camera3) {
                        String strA00;
                        int i3;
                        R8H r8h2 = this.A00;
                        boolean z3 = false;
                        if (i2 != 1) {
                            if (i2 == 2) {
                                i3 = 294;
                            } else if (i2 != 100) {
                                strA00 = AbstractC10760Rg.A0V(AbstractC165597oP.A00(138), i2);
                            } else {
                                i3 = 296;
                            }
                            strA00 = AbstractC165597oP.A00(i3);
                            z3 = true;
                        } else {
                            strA00 = "Unknown error";
                        }
                        R8H.A0I(r8h2, strA00, i2, z3);
                    }
                };
                r8h.A05 = errorCallback;
            }
            camera2.setErrorCallback(errorCallback);
            C52865Pul c52865Pul = r8h.A0E;
            Camera camera3 = r8h.A0a;
            if (camera3 == null) {
                throw AnonymousClass001.A0R("camera is null!");
            }
            AbstractC54007Qlg.A00(43, 0, null);
            int iA002 = C53984QkP.A00(c52865Pul.A03, i);
            Camera.Parameters parameters = camera3.getParameters();
            C51797P3c c51797P3c = new C51797P3c();
            c51797P3c.A00 = iA002;
            int maxNumDetectedFaces = parameters.getMaxNumDetectedFaces();
            int maxNumFocusAreas = parameters.getMaxNumFocusAreas();
            c51797P3c.A0K = Integer.valueOf(maxNumFocusAreas);
            int maxNumMeteringAreas = parameters.getMaxNumMeteringAreas();
            c51797P3c.A0L = Integer.valueOf(maxNumMeteringAreas);
            boolean zIsZoomSupported = parameters.isZoomSupported();
            c51797P3c.A0F = Boolean.valueOf(zIsZoomSupported);
            Integer numValueOf = Integer.valueOf(zIsZoomSupported ? parameters.getMaxZoom() : 0);
            c51797P3c.A0M = numValueOf;
            c51797P3c.A0O = 0;
            c51797P3c.A0E = Boolean.valueOf(parameters.isSmoothZoomSupported());
            if (zIsZoomSupported) {
                Rect rect = AbstractC54004Qlc.A00;
                List<Integer> zoomRatios = parameters.getZoomRatios();
                int size = zoomRatios.size();
                arrayListA0u = AnonymousClass001.A0u(size);
                for (int i2 = 0; i2 < size; i2++) {
                    AbstractC50863Ofy.A1S(arrayListA0u, AbstractC50864Ofz.A02(zoomRatios, i2));
                }
            } else {
                arrayListA0u = null;
            }
            List listA007 = QUV.A00(arrayListA0u);
            c51797P3c.A0f = listA007;
            c51797P3c.A0I = Float.valueOf((!zIsZoomSupported || listA007.isEmpty()) ? 0.0f : AbstractC50864Ofz.A02(listA007, 0));
            c51797P3c.A0H = Float.valueOf((!zIsZoomSupported || listA007.isEmpty()) ? 0.0f : AbstractC50864Ofz.A02(listA007, numValueOf.intValue()));
            int minExposureCompensation = parameters.getMinExposureCompensation();
            c51797P3c.A0N = Integer.valueOf(minExposureCompensation);
            int maxExposureCompensation = parameters.getMaxExposureCompensation();
            c51797P3c.A0J = Integer.valueOf(maxExposureCompensation);
            if (minExposureCompensation != 0) {
                z = maxExposureCompensation != 0;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            c51797P3c.A06 = boolValueOf;
            c51797P3c.A0G = Float.valueOf(boolValueOf.booleanValue() ? parameters.getExposureCompensationStep() : 0.0f);
            c51797P3c.A03 = Boolean.valueOf(parameters.isAutoExposureLockSupported());
            c51797P3c.A05 = Boolean.valueOf(parameters.isAutoWhiteBalanceLockSupported());
            c51797P3c.A0C = Boolean.valueOf(parameters.isVideoSnapshotSupported());
            c51797P3c.A0D = Boolean.valueOf(parameters.isVideoStabilizationSupported());
            c51797P3c.A0a = QUV.A00(parameters.getSupportedPreviewFrameRates());
            Rect rect2 = AbstractC54004Qlc.A00;
            List<String> supportedFocusModes = parameters.getSupportedFocusModes();
            if (supportedFocusModes == null || supportedFocusModes.isEmpty()) {
                listA00 = QUV.A00;
            } else {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                int size2 = supportedFocusModes.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    int iA05 = A05(C18N.A0w(supportedFocusModes, i3));
                    if (iA05 != -1) {
                        AnonymousClass001.A1J(arrayListA0t, iA05);
                    }
                }
                listA00 = QUV.A00(arrayListA0t);
            }
            c51797P3c.A0U = listA00;
            List<String> supportedAntibanding = parameters.getSupportedAntibanding();
            if (supportedAntibanding == null || supportedAntibanding.isEmpty()) {
                listA002 = QUV.A00;
            } else {
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                int size3 = supportedAntibanding.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    int iA02 = A02(C18N.A0w(supportedAntibanding, i4));
                    if (iA02 != -1) {
                        AnonymousClass001.A1J(arrayListA0t2, iA02);
                    }
                }
                listA002 = QUV.A00(arrayListA0t2);
            }
            c51797P3c.A0Q = listA002;
            List<String> supportedColorEffects = parameters.getSupportedColorEffects();
            if (supportedColorEffects == null || supportedColorEffects.isEmpty()) {
                listA003 = QUV.A00;
            } else {
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                int size4 = supportedColorEffects.size();
                for (int i5 = 0; i5 < size4; i5++) {
                    int iA03 = A03(C18N.A0w(supportedColorEffects, i5));
                    if (iA03 != -1) {
                        AnonymousClass001.A1J(arrayListA0t3, iA03);
                    }
                }
                listA003 = QUV.A00(arrayListA0t3);
            }
            c51797P3c.A0S = listA003;
            List<String> supportedFlashModes = parameters.getSupportedFlashModes();
            if (supportedFlashModes == null || supportedFlashModes.isEmpty()) {
                listA004 = QUV.A00;
            } else {
                ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                int size5 = supportedFlashModes.size();
                for (int i6 = 0; i6 < size5; i6++) {
                    int iA04 = A04(C18N.A0w(supportedFlashModes, i6));
                    if (iA04 != -1) {
                        AnonymousClass001.A1J(arrayListA0t4, iA04);
                    }
                }
                listA004 = QUV.A00(arrayListA0t4);
            }
            c51797P3c.A0T = listA004;
            c51797P3c.A0W = QUV.A00(parameters.getSupportedPictureFormats());
            String str = parameters.get("preview-fps-range-values");
            ArrayList arrayList = null;
            if (str == null || str.isEmpty()) {
                AbstractC50863Ofy.A1R("Invalid range list string=", str, "ParametersHelper");
            } else {
                int iIndexOf = 0;
                if (str.charAt(0) == '(' && str.charAt(str.length() - 1) == ')') {
                    ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                    do {
                        int iIndexOf2 = str.indexOf(41, iIndexOf);
                        String strSubstring = str.substring(iIndexOf, iIndexOf2 + 1);
                        String str2 = "Invalid range list string=";
                        if (strSubstring != null && strSubstring.charAt(0) == '(' && strSubstring.charAt(AbstractC44810L6p.A03(strSubstring, 1)) == ')') {
                            try {
                                int iIndexOf3 = strSubstring.indexOf(44);
                                int iA0C = AbstractC50864Ofz.A0C(strSubstring, 1, iIndexOf3);
                                int i7 = iIndexOf3 + 1;
                                str2 = new int[]{iA0C, AbstractC50864Ofz.A0C(strSubstring, i7, strSubstring.indexOf(41, i7))};
                                arrayListA0t5.add(str2);
                            } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
                                AbstractC50863Ofy.A1R(str2, strSubstring, "ParametersHelper");
                            }
                        } else {
                            AbstractC50863Ofy.A1R("Invalid range list string=", strSubstring, "ParametersHelper");
                        }
                        iIndexOf = str.indexOf(40, iIndexOf2);
                    } while (iIndexOf != -1);
                    if (!arrayListA0t5.isEmpty()) {
                        arrayList = arrayListA0t5;
                    }
                }
            }
            c51797P3c.A0Z = QUV.A00(arrayList);
            List<String> supportedSceneModes = parameters.getSupportedSceneModes();
            if (supportedSceneModes == null || supportedSceneModes.isEmpty()) {
                listA005 = QUV.A00;
            } else {
                ArrayList arrayListA0t6 = AnonymousClass001.A0t();
                int size6 = supportedSceneModes.size();
                for (int i8 = 0; i8 < size6; i8++) {
                    int iA06 = A06(C18N.A0w(supportedSceneModes, i8));
                    if (iA06 != -1) {
                        AnonymousClass001.A1J(arrayListA0t6, iA06);
                    }
                }
                listA005 = QUV.A00(arrayListA0t6);
            }
            c51797P3c.A0c = listA005;
            c51797P3c.A0Y = QUV.A00(parameters.getSupportedPreviewFormats());
            List<String> supportedWhiteBalance = parameters.getSupportedWhiteBalance();
            if (supportedWhiteBalance == null || supportedWhiteBalance.isEmpty()) {
                listA006 = QUV.A00;
            } else {
                ArrayList arrayListA0t7 = AnonymousClass001.A0t();
                int size7 = supportedWhiteBalance.size();
                for (int i9 = 0; i9 < size7; i9++) {
                    int iA07 = A07(C18N.A0w(supportedWhiteBalance, i9));
                    if (iA07 != -1) {
                        AnonymousClass001.A1J(arrayListA0t7, iA07);
                    }
                }
                listA006 = QUV.A00(arrayListA0t7);
            }
            c51797P3c.A0e = listA006;
            c51797P3c.A0V = AbstractC54004Qlc.A03(parameters.getSupportedJpegThumbnailSizes());
            List<Camera.Size> supportedPictureSizes = parameters.getSupportedPictureSizes();
            int size8 = supportedPictureSizes.size();
            ArrayList arrayListA0u2 = AnonymousClass001.A0u(size8);
            for (int i10 = 0; i10 < size8; i10++) {
                arrayListA0u2.add(new C53992Qki(supportedPictureSizes.get(i10)));
            }
            List listUnmodifiableList2 = Collections.unmodifiableList(AbstractC58512TKh.A00(AbstractC58512TKh.A00, arrayListA0u2));
            c51797P3c.A0X = listUnmodifiableList2;
            c51797P3c.A0b = AbstractC54004Qlc.A03(parameters.getSupportedPreviewSizes());
            List<Camera.Size> supportedVideoSizes = parameters.getSupportedVideoSizes();
            if (supportedVideoSizes == null) {
                listUnmodifiableList = Collections.emptyList();
            } else {
                int size9 = supportedVideoSizes.size();
                ArrayList arrayListA0u3 = AnonymousClass001.A0u(size9);
                for (int i11 = 0; i11 < size9; i11++) {
                    arrayListA0u3.add(new C53992Qki(supportedVideoSizes.get(i11)));
                }
                listUnmodifiableList = Collections.unmodifiableList(AbstractC58512TKh.A00(AbstractC58512TKh.A01, arrayListA0u3));
            }
            c51797P3c.A0d = listUnmodifiableList;
            c51797P3c.A0B = Boolean.valueOf(AbstractC50864Ofz.A1Y(3, listA004));
            c51797P3c.A04 = Boolean.valueOf(AbstractC50864Ofz.A1Y(1, listA00));
            c51797P3c.A0A = Boolean.valueOf(C18O.A1T(maxNumMeteringAreas));
            c51797P3c.A09 = Boolean.valueOf(C18O.A1T(maxNumFocusAreas));
            if (!AbstractC58553TNs.A02(AbstractC58512TKh.A04)) {
                z2 = AbstractC50864Ofz.A1Y(17, listA005);
            }
            c51797P3c.A08 = Boolean.valueOf(z2);
            c51797P3c.A07 = Boolean.valueOf(maxNumDetectedFaces > 0);
            String str3 = parameters.get("preferred-preview-size-for-video");
            if (str3 != null && !str3.equals(StrictModeDI.empty) && str3.contains("x")) {
                ArrayList arrayListA01 = AbstractC54004Qlc.A01(str3);
                int size10 = arrayListA01.size();
                for (int i12 = 0; i12 < size10; i12++) {
                    String str4 = (String) arrayListA01.get(i12);
                    if (str4 != null) {
                        int iIndexOf4 = str4.indexOf(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
                        if (iIndexOf4 != -1) {
                            try {
                                Integer.parseInt(str4.substring(0, iIndexOf4));
                                Integer.parseInt(AnonymousClass001.A0W(iIndexOf4, str4));
                                break;
                            } catch (NumberFormatException unused2) {
                                AbstractC50863Ofy.A1R("Invalid size parameter string=", str4, "ParametersHelper");
                            }
                        } else {
                            AbstractC50863Ofy.A1R("Invalid size parameter string=", str4, "ParametersHelper");
                        }
                    }
                }
            }
            String str5 = parameters.get("iso-values");
            String str6 = "iso";
            if (TextUtils.isEmpty(str5)) {
                str5 = parameters.get("iso-mode-values");
                if (TextUtils.isEmpty(str5)) {
                    str5 = parameters.get("iso-speed-values");
                    if (TextUtils.isEmpty(str5)) {
                        str5 = parameters.get("nv-picture-iso-values");
                        if (TextUtils.isEmpty(str5)) {
                            c52646Pqs = null;
                        } else {
                            str6 = "nv-picture-iso";
                        }
                    } else {
                        str6 = "iso-speed";
                    }
                    String str7 = parameters.get(str6);
                    ArrayList arrayListA012 = AbstractC54004Qlc.A01(str5);
                    SparseArray sparseArrayA0f = AbstractC36435HSq.A0f();
                    ArrayList arrayListA0u4 = AnonymousClass001.A0u(arrayListA012.size());
                    it = arrayListA012.iterator();
                    int i13 = -1;
                    while (it.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it);
                        try {
                            int i14 = Integer.parseInt(strA0h.startsWith("ISO") ? strA0h.substring(3) : strA0h);
                            Integer numValueOf2 = Integer.valueOf(i14);
                            sparseArrayA0f.put(i14, strA0h);
                            arrayListA0u4.add(numValueOf2);
                            if (strA0h.equals(str7)) {
                                i13 = i14;
                            }
                        } catch (NumberFormatException unused3) {
                        }
                    }
                    c52646Pqs = new C52646Pqs();
                    c52646Pqs.A03 = str6;
                    c52646Pqs.A02 = str7;
                    c52646Pqs.A00 = i13;
                    c52646Pqs.A01 = sparseArrayA0f;
                    c52646Pqs.A04 = QUV.A00(arrayListA0u4);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    String str72 = parameters.get(str6);
                    ArrayList arrayListA0122 = AbstractC54004Qlc.A01(str5);
                    SparseArray sparseArrayA0f2 = AbstractC36435HSq.A0f();
                    ArrayList arrayListA0u42 = AnonymousClass001.A0u(arrayListA0122.size());
                    it = arrayListA0122.iterator();
                    int i132 = -1;
                    while (it.hasNext()) {
                    }
                    c52646Pqs = new C52646Pqs();
                    c52646Pqs.A03 = str6;
                    c52646Pqs.A02 = str72;
                    c52646Pqs.A00 = i132;
                    c52646Pqs.A01 = sparseArrayA0f2;
                    c52646Pqs.A04 = QUV.A00(arrayListA0u42);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
            }
            c51797P3c.A01 = c52646Pqs;
            C53992Qki c53992Qki = new C53992Qki(0, 0);
            for (int i15 = 0; i15 < listUnmodifiableList2.size(); i15++) {
                C53992Qki c53992Qki2 = (C53992Qki) listUnmodifiableList2.get(i15);
                if (c53992Qki2.A00 > c53992Qki.A00) {
                    c53992Qki = c53992Qki2;
                }
            }
            c51797P3c.A02 = c53992Qki;
            double focalLength = parameters.getFocalLength() * 2.0f;
            c51797P3c.A0P = Arrays.asList(Float.valueOf((float) Math.abs(focalLength * Math.tan(((parameters.getVerticalViewAngle() * 3.141592653589793d) / 180.0d) / 2.0d))), Float.valueOf((float) Math.abs(focalLength * Math.tan(((parameters.getHorizontalViewAngle() * 3.141592653589793d) / 180.0d) / 2.0d))));
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c52865Pul.A00.put(iA002, c51797P3c);
            C51800P3f c51800P3f = new C51800P3f();
            c51800P3f.A0d = new int[2];
            c51800P3f.A08 = false;
            c51800P3f.A09 = false;
            c51800P3f.A0K = 0;
            c51800P3f.A0T = 0;
            c51800P3f.A0C = false;
            Double dA0o = AbstractC50864Ofz.A0o();
            c51800P3f.A0D = dA0o;
            c51800P3f.A0F = dA0o;
            c51800P3f.A0E = dA0o;
            c51800P3f.A0Y = C18O.A0Z();
            c51800P3f.A0Q = 0;
            c51800P3f.A0N = 0;
            c51800P3f.A0A = false;
            c51800P3f.A0V = 0;
            c51800P3f.A07 = true;
            c51800P3f.A0a = parameters.flatten();
            c51800P3f.A02 = c51797P3c;
            c51800P3f.A0M = Integer.valueOf(A05(parameters.getFocusMode()));
            c51800P3f.A0I = Integer.valueOf(A02(parameters.getAntibanding()));
            c51800P3f.A0J = Integer.valueOf(A03(parameters.getColorEffect()));
            if (AbstractC50864Ofz.A1a(QYE.A08, c51797P3c)) {
                c51800P3f.A08 = Boolean.valueOf(parameters.getAutoExposureLock());
            }
            if (AbstractC50864Ofz.A1a(QYE.A0B, c51797P3c)) {
                c51800P3f.A09 = Boolean.valueOf(parameters.getAutoWhiteBalanceLock());
            }
            c51800P3f.A0L = Integer.valueOf(A04(parameters.getFlashMode()));
            if (AbstractC50864Ofz.A1a(QYE.A0L, c51797P3c)) {
                c51800P3f.A0K = Integer.valueOf(parameters.getExposureCompensation());
            }
            c51800P3f.A0b = AbstractC50864Ofz.A1a(QYE.A0a, c51797P3c) ? QUV.A00(AbstractC54004Qlc.A02(parameters.get("focus-areas"))) : Collections.emptyList();
            c51800P3f.A0G = Float.valueOf(parameters.getHorizontalViewAngle());
            c51800P3f.A0H = Float.valueOf(parameters.getVerticalViewAngle());
            c51800P3f.A0O = Integer.valueOf(parameters.getJpegQuality());
            try {
                jpegThumbnailQuality = parameters.getJpegThumbnailQuality();
            } catch (NumberFormatException e) {
                Log.e("ParametersHelper", AbstractC10760Rg.A0Z("Invalid jpeg thumbnail quality parameter string=", parameters.get("jpeg-thumbnail-quality")), e);
                jpegThumbnailQuality = 85;
            }
            c51800P3f.A0P = Integer.valueOf(jpegThumbnailQuality);
            try {
                c51800P3f.A03 = new C53992Qki(parameters.getJpegThumbnailSize());
            } catch (NumberFormatException unused4) {
            }
            c51800P3f.A0c = AbstractC50864Ofz.A1a(QYE.A0b, c51797P3c) ? QUV.A00(AbstractC54004Qlc.A02(parameters.get("metering-areas"))) : Collections.emptyList();
            c51800P3f.A0R = Integer.valueOf(parameters.getPictureFormat());
            try {
                pictureSize = parameters.getPictureSize();
            } catch (NumberFormatException unused5) {
                pictureSize = null;
            }
            c51800P3f.A07(AbstractC53883Qhv.A0l, pictureSize != null ? new C53992Qki(pictureSize) : null);
            c51800P3f.A0S = Integer.valueOf(parameters.getPreviewFormat());
            parameters.getPreviewFpsRange(c51800P3f.A0d);
            if (AbstractC165607oQ.A1b(c51797P3c.A0a)) {
                c51800P3f.A0T = Integer.valueOf(parameters.getPreviewFrameRate());
            }
            c51800P3f.A0U = Integer.valueOf(A06(parameters.getSceneMode()));
            c51800P3f.A0B = Boolean.valueOf(parameters.getVideoStabilization());
            c51800P3f.A0W = Integer.valueOf(A07(parameters.getWhiteBalance()));
            c51800P3f.A0X = Integer.valueOf(parameters.getZoom());
            try {
                previewSize = parameters.getPreviewSize();
            } catch (NumberFormatException unused6) {
                previewSize = null;
            }
            c51800P3f.A07(AbstractC53883Qhv.A0r, previewSize != null ? new C53992Qki(previewSize) : null);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c52865Pul.A01.put(iA002, c51800P3f);
            SparseArray sparseArray = c52865Pul.A02;
            C51803P3i c51803P3i = new C51803P3i();
            c51803P3i.A00 = c51797P3c;
            C53866Qhd c53866Qhd = new C53866Qhd();
            c53866Qhd.A02 = camera3;
            c53866Qhd.A01 = parameters;
            c53866Qhd.A03 = c51797P3c;
            c53866Qhd.A04 = c51800P3f;
            c53866Qhd.A00 = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c51803P3i.A01 = c53866Qhd;
            sparseArray.put(iA002, c51803P3i);
            AbstractC54007Qlg.A00(44, 0, null);
        }
    }

    public static void A0G(R8H r8h, int i, int i2) {
        Matrix matrix;
        float f;
        float f2;
        float f3;
        Matrix matrixA0T = AbstractC36435HSq.A0T();
        r8h.A0V = matrixA0T;
        matrixA0T.setScale(r8h.A00 == 1 ? -1.0f : 1.0f, 1.0f);
        int iA01 = A01(r8h, r8h.A01);
        r8h.A0V.postRotate(iA01);
        if (iA01 == 90 || iA01 == 270) {
            matrix = r8h.A0V;
            f = i2;
            f2 = f / 2000.0f;
            f3 = i;
        } else {
            matrix = r8h.A0V;
            f = i;
            f2 = f / 2000.0f;
            f3 = i2;
        }
        matrix.postScale(f2, f3 / 2000.0f);
        r8h.A0V.postTranslate(f / 2.0f, f3 / 2.0f);
    }

    public static void A0H(R8H r8h, String str) {
        if (!r8h.isConnected()) {
            throw new C55179Rbs(str);
        }
    }

    public static void A0I(final R8H r8h, String str, int i, final boolean z) {
        final List list = r8h.A0F.A00;
        final UUID uuid = r8h.A0K.A04;
        final C55177Rbq c55177Rbq = new C55177Rbq(str);
        c55177Rbq.mCameraError = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        QP5 qp5 = r8h.A0b;
        if (qp5 != null && !qp5.A00.isEmpty()) {
            C53958Qju.A00(new RR8(c55177Rbq, qp5));
        }
        Log.e("Camera1Device", str);
        r8h.A0L.A05(new Runnable() { // from class: X.RVL
            public static final String __redex_internal_original_name = "Camera1Device$$ExternalSyntheticLambda13";

            @Override // java.lang.Runnable
            public final void run() {
                R8H r8h2 = r8h;
                List list2 = list;
                C55177Rbq c55177Rbq2 = c55177Rbq;
                boolean z2 = z;
                UUID uuid2 = uuid;
                int size = list2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((InterfaceC55690Rmr) list2.get(i2)).C3I(c55177Rbq2);
                }
                if (z2) {
                    r8h2.A0K.A05(uuid2);
                    r8h2.AOd(null);
                }
            }
        }, uuid);
    }

    public void A0J(MediaRecorder mediaRecorder) throws IllegalStateException, IOException {
        Camera camera = this.A0a;
        if (camera != null) {
            boolean z = this.A0S;
            int i = this.A02;
            if (mediaRecorder != null) {
                if (AbstractC58553TNs.A02(TKY.A00)) {
                    this.A09.A02();
                }
                camera.unlock();
                mediaRecorder.setCamera(camera);
                mediaRecorder.setVideoSource(1);
                return;
            }
            camera.lock();
            if (AbstractC58553TNs.A02(TKY.A00)) {
                camera.reconnect();
            }
            InterfaceC56101Rvr interfaceC56101Rvr = this.A0I;
            C06D.A02(interfaceC56101Rvr);
            boolean zA1Z = AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A0F, interfaceC56101Rvr);
            C51803P3i c51803P3iA00 = this.A0E.A00(this.A00);
            C53393QFe c53393QFe = AbstractC53883Qhv.A0B;
            Integer numValueOf = Integer.valueOf(i);
            C53735QZy c53735QZy = ((AbstractC53851QhI) c51803P3iA00).A00;
            if (zA1Z) {
                c53735QZy.A02(c53393QFe, numValueOf);
            } else {
                c53735QZy.A02(c53393QFe, numValueOf);
                ((AbstractC53851QhI) c51803P3iA00).A00.A02(AbstractC53883Qhv.A0W, Boolean.valueOf(z));
                c51803P3iA00.A03();
            }
            c51803P3iA00.A02();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0K(InterfaceC56101Rvr interfaceC56101Rvr, final InterfaceC55914RsG interfaceC55914RsG, C53719QZa c53719QZa, final C53731QZu c53731QZu, C53732QZv c53732QZv) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        boolean z4 = false;
        if (!C53841Qh7.A00() && !AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A0J, interfaceC56101Rvr) && c53731QZu.A00(C53732QZv.A0V) == null && c53731QZu.A00(C53732QZv.A0d) == null && c53731QZu.A00(C53732QZv.A0Q) == null && c53731QZu.A00(C53732QZv.A0X) == null) {
            z = true;
            if (c53731QZu.A00(C53732QZv.A0R) != null) {
            }
        } else {
            z = false;
        }
        if (AbstractC50865Og0.A1b(C53719QZa.A06, c53719QZa)) {
            z2 = c53731QZu.A00(C53732QZv.A0f) == null;
        }
        QFg qFg = C53732QZv.A0a;
        if (c53731QZu.A00(qFg) == null) {
            if (c53732QZv != null) {
                c53731QZu.A01 = (Rect) c53732QZv.A00(C53732QZv.A0O);
                if (c53732QZv.A01(qFg) != null) {
                    c53731QZu.A0G = (byte[]) c53732QZv.A01(qFg);
                }
                QFg qFg2 = C53732QZv.A0f;
                if (c53732QZv.A01(qFg2) != null) {
                    c53731QZu.A0H = (byte[]) c53732QZv.A01(qFg2);
                }
                QFg qFg3 = C53732QZv.A0b;
                if (c53732QZv.A01(qFg3) != null) {
                    c53731QZu.A03 = (C53726QZp) c53732QZv.A01(qFg3);
                }
                QFg qFg4 = C53732QZv.A0h;
                if (c53732QZv.A01(qFg4) != null) {
                    c53731QZu.A02 = (Rect) c53732QZv.A01(qFg4);
                }
                QFg qFg5 = C53732QZv.A0V;
                if (c53732QZv.A01(qFg5) != null) {
                    c53731QZu.A0E = (Long) c53732QZv.A01(qFg5);
                }
                QFg qFg6 = C53732QZv.A0d;
                if (c53732QZv.A01(qFg6) != null) {
                    c53731QZu.A0A = (Integer) c53732QZv.A01(qFg6);
                }
                QFg qFg7 = C53732QZv.A0Q;
                if (c53732QZv.A01(qFg7) != null) {
                    c53731QZu.A06 = (Float) c53732QZv.A01(qFg7);
                }
                QFg qFg8 = C53732QZv.A0R;
                if (c53732QZv.A01(qFg8) != null) {
                    c53731QZu.A08 = (Integer) c53732QZv.A01(qFg8);
                }
                QFg qFg9 = C53732QZv.A0X;
                if (c53732QZv.A01(qFg9) != null) {
                    c53731QZu.A07 = (Float) c53732QZv.A01(qFg9);
                }
                QFg qFg10 = C53732QZv.A0Y;
                if (c53732QZv.A01(qFg10) != null) {
                    c53731QZu.A0F = (Long) c53732QZv.A01(qFg10);
                }
                QFg qFg11 = C53732QZv.A0T;
                if (c53732QZv.A01(qFg11) != null) {
                    c53732QZv.A01(qFg11);
                }
                QFg qFg12 = C53732QZv.A0S;
                if (c53732QZv.A01(qFg12) != null) {
                    c53731QZu.A04 = (C53732QZv) c53732QZv.A01(qFg12);
                }
                QFg qFg13 = C53732QZv.A0e;
                if (c53732QZv.A01(qFg13) != null) {
                    c53731QZu.A0B = (Integer) c53732QZv.A01(qFg13);
                }
                QFg qFg14 = C53732QZv.A0i;
                if (c53732QZv.A01(qFg14) != null) {
                    c53731QZu.A0D = (Integer) c53732QZv.A01(qFg14);
                }
                QFg qFg15 = C53732QZv.A0U;
                if (c53732QZv.A01(qFg15) != null) {
                    c53731QZu.A05 = (Boolean) c53732QZv.A01(qFg15);
                }
                QFg qFg16 = C53732QZv.A0g;
                if (c53732QZv.A01(qFg16) != null) {
                    c53731QZu.A0C = (Integer) c53732QZv.A01(qFg16);
                }
                QFg qFg17 = C53732QZv.A0W;
                if (c53732QZv.A01(qFg17) != null) {
                    c53731QZu.A09 = (Integer) c53732QZv.A01(qFg17);
                }
                QFg qFg18 = C53732QZv.A0Z;
                if (c53732QZv.A01(qFg18) != null) {
                    c53731QZu.A00 = (Bitmap) c53732QZv.A01(qFg18);
                }
                QFg qFg19 = C53732QZv.A0c;
                if (c53732QZv.A01(qFg19) != null) {
                    c53731QZu.A0I = (float[]) c53732QZv.A01(qFg19);
                }
            }
            if (!z || z2 || z4) {
                return;
            }
            this.A0L.A05(new Runnable() { // from class: X.RR0
                public static final String __redex_internal_original_name = "Camera1Device$$ExternalSyntheticLambda11";

                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC55914RsG.CaR(new C53732QZv(c53731QZu));
                }
            }, this.A0K.A04);
            return;
        }
        z3 = false;
        z4 = z3;
        if (z) {
        }
    }

    @Override // p000X.InterfaceC56033Ruf
    public void A5r(InterfaceC55690Rmr interfaceC55690Rmr) {
        this.A0F.A01(interfaceC55690Rmr);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void A6D(InterfaceC55806Rq0 interfaceC55806Rq0) {
        if (this.A0b == null) {
            this.A0b = new QP5();
            this.A0A.A03 = this.A0b;
        }
        this.A0b.A00.add(interfaceC55806Rq0);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void A74(InterfaceC55692Rmt interfaceC55692Rmt) {
        if (interfaceC55692Rmt == null) {
            throw AnonymousClass001.A0L("listener is required");
        }
        QRC qrc = this.A0B;
        synchronized (qrc) {
            qrc.A03.A01(interfaceC55692Rmt);
        }
        AbstractC53883Qhv abstractC53883QhvA02 = this.A0E.A02(this.A00);
        C53786QbC c53786QbC = this.A0L;
        boolean zA09 = c53786QbC.A09();
        boolean zIsConnected = isConnected();
        if (zA09) {
            if (zIsConnected) {
                this.A0B.A02(this.A0a, AbstractC50864Ofz.A0a(abstractC53883QhvA02), AbstractC50865Og0.A0D(AbstractC53883Qhv.A0n, abstractC53883QhvA02));
            }
        } else if (zIsConnected) {
            c53786QbC.A07("enable_preview_frame_listeners", new CallableC51116OkM(abstractC53883QhvA02, this, 1));
        }
    }

    @Override // p000X.InterfaceC56033Ruf
    public void A75(InterfaceC55693Rmu interfaceC55693Rmu) {
        InterfaceC56101Rvr interfaceC56101Rvr = this.A0I;
        if (interfaceC56101Rvr == null || !AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A0O, interfaceC56101Rvr)) {
            this.A0A.A01.A01(interfaceC55693Rmu);
        } else {
            this.A0L.A07("add_on_preview_started_listener", new CallableC51116OkM(interfaceC55693Rmu, this, 0));
        }
    }

    @Override // p000X.InterfaceC56033Ruf
    public void A76(QMc qMc) {
        C53556QNw c53556QNw = this.A0A;
        if (c53556QNw.A00.A01()) {
            qMc.A00();
        }
        c53556QNw.A02.A01(qMc);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void A7z(InterfaceC55694Rmv interfaceC55694Rmv) {
        this.A0D.A06.A01(interfaceC55694Rmv);
    }

    @Override // p000X.InterfaceC56033Ruf
    public int ADD(int i, int i2) {
        return this.A08.A05(i, i2);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void AHl(C53995QlD c53995QlD, QQJ qqj, InterfaceC56101Rvr interfaceC56101Rvr, QPx qPx, String str, int i, int i2) {
        AbstractC54007Qlg.A00 = 9;
        AbstractC54007Qlg.A00(9, 0, null);
        this.A0L.A00(qqj, "connect", new RY4(this, interfaceC56101Rvr, qPx, i, i2, 0));
        AbstractC54007Qlg.A00(10, 0, null);
    }

    @Override // p000X.InterfaceC56033Ruf
    public boolean AOd(QQJ qqj) {
        UUID uuid = this.A0K.A04;
        AbstractC54007Qlg.A00(23, 0, null);
        QMY.A00(this);
        QMY.A00(this);
        this.A0C.A01(0);
        C53556QNw c53556QNw = this.A0A;
        c53556QNw.A01.A00();
        c53556QNw.A02.A00();
        CzB(null);
        this.A0D.A06.A00();
        this.A0G.A00();
        C53786QbC c53786QbC = this.A0L;
        c53786QbC.A00(qqj, "disconnect", new CallableC51116OkM(uuid, this, 6));
        c53786QbC.A07("disconnect_guard", new OH1(1));
        return true;
    }

    @Override // p000X.InterfaceC56033Ruf
    public void AV9(int i, int i2) {
        Rect rect = new Rect(i, i2, i, i2);
        int i3 = -this.A03;
        rect.inset(i3, i3);
        this.A0L.A00(new C51795P3a(this, 12), "focus", new CallableC51116OkM(rect, this, 2));
    }

    @Override // p000X.InterfaceC56033Ruf
    public int Ada() {
        return this.A00;
    }

    @Override // p000X.InterfaceC56033Ruf
    public QYE Ae1() {
        A0H(this, "Cannot get camera capabilities");
        return this.A0E.A01(this.A00);
    }

    @Override // p000X.InterfaceC56033Ruf
    public int BD3() {
        return this.A08.A04(this.A00);
    }

    @Override // p000X.InterfaceC56033Ruf
    public AbstractC53883Qhv BDS() {
        A0H(this, "Cannot get camera settings");
        return this.A0E.A02(this.A00);
    }

    @Override // p000X.InterfaceC56033Ruf
    public int BPa() {
        QpY qpY = this.A0D;
        if (qpY.A0B) {
            return qpY.A09;
        }
        return 0;
    }

    @Override // p000X.InterfaceC56033Ruf
    public void BTq(Matrix matrix, int i, int i2, int i3) throws ExecutionException, InterruptedException {
        int iA01 = A01(this, this.A01);
        C52377PmF c52377PmF = new C52377PmF();
        RectF rectF = new RectF(0.0f, 0.0f, i, i2);
        matrix.mapRect(rectF);
        Matrix matrixA0T = AbstractC36435HSq.A0T();
        matrixA0T.setScale(i3 == 1 ? -1.0f : 1.0f, 1.0f);
        matrixA0T.postRotate(iA01);
        Matrix matrixA0T2 = AbstractC36435HSq.A0T();
        matrixA0T2.setRectToRect(new RectF(-1000.0f, -1000.0f, 1000.0f, 1000.0f), rectF, Matrix.ScaleToFit.FILL);
        matrixA0T.setConcat(matrixA0T2, matrixA0T);
        Matrix matrixA0T3 = AbstractC36435HSq.A0T();
        c52377PmF.A00 = matrixA0T3;
        matrixA0T.invert(matrixA0T3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0W = c52377PmF;
        this.A09.A03 = c52377PmF;
    }

    @Override // p000X.InterfaceC56033Ruf
    public boolean BXi() {
        return this.A09.A07;
    }

    @Override // p000X.InterfaceC56033Ruf
    public boolean BaH() {
        return this.A0A.A00.A01();
    }

    @Override // p000X.InterfaceC56033Ruf
    public boolean BaU() {
        return this.A0e;
    }

    @Override // p000X.InterfaceC56033Ruf
    public boolean Bbh() {
        int numberOfCameras;
        try {
            C53984QkP c53984QkP = this.A08;
            numberOfCameras = C53984QkP.A03;
            if (numberOfCameras == -1) {
                if (C53984QkP.A03(c53984QkP)) {
                    numberOfCameras = C53984QkP.A03;
                } else {
                    c53984QkP.A02.A06("Number of cameras must be loaded on background thread.");
                    numberOfCameras = Camera.getNumberOfCameras();
                    C53984QkP.A03 = numberOfCameras;
                }
            }
        } catch (Exception unused) {
        }
        return numberOfCameras > 1;
    }

    @Override // p000X.InterfaceC56033Ruf
    public void Bek(QQJ qqj, boolean z, boolean z2) {
        this.A0L.A00(qqj, "lock_camera_values", new CallableC55031RXt(this, 0, z, z2));
    }

    @Override // p000X.InterfaceC56033Ruf
    public boolean Bi6(float[] fArr) {
        Matrix matrix;
        C52377PmF c52377PmF = this.A0W;
        if (c52377PmF == null || (matrix = c52377PmF.A00) == null) {
            return false;
        }
        matrix.mapPoints(fArr);
        return true;
    }

    @Override // p000X.InterfaceC56033Ruf
    public void BkU(QQJ qqj, C52802Ptd c52802Ptd) {
        this.A0L.A00(qqj, "modify_settings", new CallableC51116OkM(c52802Ptd, this, 3));
    }

    @Override // p000X.InterfaceC56033Ruf
    public void Blw() {
        if (!isConnected() || (this.A0A.A00.A00 & 4) == 4) {
            return;
        }
        this.A0L.A07("gpu_frames_started", new RYD(this, 9));
    }

    @Override // p000X.InterfaceC56033Ruf
    public void CIj(int i) {
        if (this.A0X) {
            return;
        }
        this.A0Z = i;
        InterfaceC56020RuQ interfaceC56020RuQ = this.A0c;
        if (interfaceC56020RuQ != null) {
            interfaceC56020RuQ.C0S(this.A0Z);
        }
    }

    @Override // p000X.InterfaceC56033Ruf
    public void CfI(QQJ qqj, String str, int i) {
        this.A0L.A00(qqj, AbstractC76793hO.A00(82), new CallableC55027RXp(i, 6, this));
    }

    @Override // p000X.InterfaceC56033Ruf
    public void Cfg(QQJ qqj, String str, int i) {
        throw new C55208RcW("Concurrent front back mode not supported with Camera1");
    }

    @Override // p000X.InterfaceC56033Ruf
    public void Cgm(QQJ qqj) {
        this.A0L.A00(qqj, "pause_preview", new RYD(this, 7));
    }

    @Override // p000X.InterfaceC56033Ruf
    public void ClZ(View view, String str) {
        if (this.A0b != null) {
            QP5 qp5 = this.A0b;
            if (view == null || qp5.A00.isEmpty()) {
                return;
            }
            C53958Qju.A00(new RR9(view, qp5));
        }
    }

    @Override // p000X.InterfaceC56033Ruf
    public void Coe(InterfaceC55690Rmr interfaceC55690Rmr) {
        this.A0F.A02(interfaceC55690Rmr);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void Coo(InterfaceC55806Rq0 interfaceC55806Rq0) {
        if (this.A0b != null) {
            this.A0b.A00.remove(interfaceC55806Rq0);
            if (AbstractC50863Ofy.A1T(this.A0b.A00)) {
                return;
            }
            this.A0b = null;
            this.A0A.A03 = null;
        }
    }

    @Override // p000X.InterfaceC56033Ruf
    public void CpF(InterfaceC55692Rmt interfaceC55692Rmt) {
        if (interfaceC55692Rmt == null) {
            throw AnonymousClass001.A0L("listener is required");
        }
        QRC qrc = this.A0B;
        synchronized (qrc) {
            qrc.A05.remove(interfaceC55692Rmt);
            qrc.A03.A02(interfaceC55692Rmt);
        }
        if (this.A0K.A05) {
            this.A0L.A07("disable_preview_frame_listeners", new RYD(this, 5));
        }
    }

    @Override // p000X.InterfaceC56033Ruf
    public void CpG(InterfaceC55693Rmu interfaceC55693Rmu) {
        InterfaceC56101Rvr interfaceC56101Rvr = this.A0I;
        if (interfaceC56101Rvr == null || !AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A0O, interfaceC56101Rvr)) {
            this.A0A.A01.A02(interfaceC55693Rmu);
        } else {
            this.A0L.A07("remove_on_preview_started_listener", new CallableC51116OkM(interfaceC55693Rmu, this, 5));
        }
    }

    @Override // p000X.InterfaceC56033Ruf
    public void Cx1() {
        AbstractC13400bm.A01(this.A0L.A04.getThreadId(), -4, -1299587785);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void CzB(InterfaceC22015AeD interfaceC22015AeD) {
        this.A09.A02 = interfaceC22015AeD;
    }

    @Override // p000X.InterfaceC56033Ruf
    public void Czc() {
        AbstractC13400bm.A01(this.A0L.A05.getThreadId(), -1, -51498215);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void Czf(boolean z) {
        throw new C55208RcW("setHdrEnabled is not supported in Camera1 api");
    }

    @Override // p000X.InterfaceC56033Ruf
    public void D1F(boolean z) {
        this.A0X = z;
        if (z) {
            this.A0Z = 0;
            InterfaceC56020RuQ interfaceC56020RuQ = this.A0c;
            if (interfaceC56020RuQ != null) {
                interfaceC56020RuQ.C0S(this.A0Z);
            }
        }
    }

    @Override // p000X.InterfaceC56033Ruf
    public void D25(InterfaceC55691Rms interfaceC55691Rms) {
        this.A0K.A04(interfaceC55691Rms);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void D3O(QQJ qqj, int i) {
        this.A0L.A00(qqj, "set_rotation", new CallableC55027RXp(i, 4, this));
    }

    @Override // p000X.InterfaceC56033Ruf
    public void D70(QQJ qqj, int i) {
        this.A0L.A00(qqj, "set_zoom_level", new CallableC55027RXp(i, 5, this));
    }

    @Override // p000X.InterfaceC56033Ruf
    public void D71(float f) {
        this.A0L.A07("zoom_to_percent", new RYB(this, f));
    }

    @Override // p000X.InterfaceC56033Ruf
    public boolean D7A(Matrix matrix, int i, int i2, int i3, int i4, boolean z) throws ExecutionException, InterruptedException {
        float f;
        matrix.reset();
        float f2 = i;
        float f3 = i2;
        float f4 = f2 / f3;
        int iA01 = A01(this, this.A01);
        if (iA01 == 90 || iA01 == 270) {
            i4 = i3;
            i3 = i4;
        }
        float f5 = i3;
        float f6 = i4;
        float f7 = f5 / f6;
        if (!z ? f7 > f4 : f7 <= f4) {
            f = f3;
            f5 = f6;
        } else {
            f = f2;
        }
        float f8 = f / f5;
        matrix.setScale((f5 / f2) * f8, (f6 / f3) * f8, i / 2, i2 / 2);
        return true;
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DBC(float f) {
        throw new C55208RcW("smoothZoomTo() is not supported in Camera1 API.");
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DBa(QQJ qqj, int i, int i2) {
        Rect rect = new Rect(i, i2, i, i2);
        int i3 = -this.A03;
        rect.inset(i3, i3);
        this.A0L.A00(qqj, "spot_meter", new CallableC51116OkM(rect, this, 4));
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DCx(QQJ qqj, QN5 qn5) {
        File file = (File) qn5.A00(QN5.A02);
        String str = (String) qn5.A00(QN5.A04);
        FileDescriptor fileDescriptor = (FileDescriptor) qn5.A00(QN5.A03);
        if (file != null) {
            DCy(qqj, file);
        } else if (str != null) {
            DD0(qqj, str);
        } else if (fileDescriptor != null) {
            DCz(qqj, fileDescriptor);
        }
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DCy(QQJ qqj, File file) {
        DD0(qqj, file.getAbsolutePath());
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DCz(QQJ qqj, FileDescriptor fileDescriptor) {
        A09(qqj, fileDescriptor, null);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DD0(QQJ qqj, String str) {
        A09(qqj, null, str);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DDS(QQJ qqj, final boolean z) {
        if (!this.A0e) {
            qqj.A03(AnonymousClass001.A0T("Not recording video"));
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.A0L.A00(qqj, "stop_video_recording", new Callable() { // from class: X.RXo
            @Override // java.util.concurrent.Callable
            public final Object call() throws IllegalStateException, IOException {
                R8H r8h = this.A01;
                boolean z2 = z;
                long j = jElapsedRealtime;
                if (!r8h.A0e) {
                    throw AnonymousClass001.A0P("Not recording video.");
                }
                C53759QaS c53759QaS = r8h.A0M;
                C06D.A02(c53759QaS);
                c53759QaS.A02(C53759QaS.A0Z, Long.valueOf(SystemClock.elapsedRealtime()));
                R8H.A0D(r8h);
                if (z2) {
                    R8H.A0C(r8h);
                }
                C53759QaS c53759QaS2 = r8h.A0M;
                C06D.A02(c53759QaS2);
                c53759QaS2.A02(C53759QaS.A0Y, Long.valueOf(j));
                return r8h.A0M;
            }
        });
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DEQ(QQJ qqj) {
        Object obj = this.A0C.A00.get();
        C06D.A02(obj);
        if (((CountDownLatch) obj).getCount() <= 0) {
            int i = this.A00;
            if (AbstractC54007Qlg.A00 != 9) {
                AbstractC54007Qlg.A00 = 14;
            }
            AbstractC54007Qlg.A00(14, i, null);
            this.A0L.A00(qqj, "switch_camera", new RYD(this, 6));
        }
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DEf(InterfaceC55914RsG interfaceC55914RsG, C53719QZa c53719QZa) {
        InterfaceC56101Rvr interfaceC56101Rvr = this.A0I;
        if (interfaceC56101Rvr != null) {
            interfaceC56101Rvr.AWK(InterfaceC56101Rvr.A0C);
        }
        if (!isConnected()) {
            interfaceC55914RsG.C3K(new C55179Rbs("Cannot take a photo"));
            return;
        }
        QMY qmy = this.A0C;
        Object obj = qmy.A00.get();
        C06D.A02(obj);
        if (((CountDownLatch) obj).getCount() > 0) {
            interfaceC55914RsG.C3K(new C52282Pjp("Busy taking photo"));
            return;
        }
        if (this.A0e && !this.A0Y) {
            interfaceC55914RsG.C3K(new C52282Pjp("Cannot take a photo while recording video"));
            return;
        }
        C53911QiT.A00().A05 = SystemClock.elapsedRealtime();
        int iA0D = AbstractC50865Og0.A0D(AbstractC53883Qhv.A0i, BDS());
        AbstractC54007Qlg.A00 = 19;
        AbstractC54007Qlg.A00(19, iA0D, null);
        qmy.A01(2);
        this.A0R.set(false);
        this.A0L.A00(new P3V(0, c53719QZa, interfaceC55914RsG, this), "take_photo", new CallableC55032RXu(1, c53719QZa, this, interfaceC55914RsG));
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DGc(QQJ qqj, boolean z, boolean z2) {
        this.A0L.A00(qqj, "unlock_camera_values", new CallableC55029RXr(qqj, this, z, z2));
    }

    @Override // p000X.InterfaceC56033Ruf
    public boolean DLP(C53995QlD c53995QlD, String str, int i) {
        if (c53995QlD != null) {
            AbstractC54007Qlg.A01.A01(c53995QlD);
        }
        AbstractC54007Qlg.A00(5, 0, null);
        FutureTask futureTask = this.A0O;
        if (futureTask != null) {
            this.A0L.A08(futureTask);
        }
        this.A0L.A00(new P3T(c53995QlD, this, 3), "warm_camera", new CallableC55027RXp(i, 3, this));
        return true;
    }

    @Override // p000X.InterfaceC56033Ruf
    public boolean isConnected() {
        if (this.A0a != null) {
            return this.A0P.get() || this.A0Q.get();
        }
        return false;
    }
}
