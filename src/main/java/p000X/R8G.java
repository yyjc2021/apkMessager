package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraExtensionCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import android.os.Build;
import android.os.SystemClock;
import android.util.Pair;
import android.util.TypedValue;
import android.view.Surface;
import android.view.View;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import java.io.File;
import java.io.FileDescriptor;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R8G implements InterfaceC56033Ruf {
    public static final Map A0v;
    public static volatile R8G A0w;
    public static volatile R8G A0x;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public Matrix A05;
    public Matrix A06;
    public Rect A07;
    public CaptureRequest.Builder A08;
    public InterfaceC55953Rt9 A09;
    public C54040Qmo A0A;
    public C51801P3g A0B;
    public C51802P3h A0C;
    public InterfaceC56101Rvr A0D;
    public InterfaceC56094Rvj A0E;
    public InterfaceC56056Rv4 A0F;
    public QYE A0G;
    public C53992Qki A0H;
    public QPx A0I;
    public FutureTask A0J;
    public FutureTask A0K;
    public boolean A0L;
    public C53992Qki A0M;
    public boolean A0N;
    public final int A0O;
    public final CameraManager A0P;
    public final Qm7 A0T;
    public final C52888PvA A0U;
    public final C54055QnF A0V;
    public final QRJ A0W;
    public final C53768Qag A0a;
    public final C53786QbC A0b;
    public final Context A0e;
    public volatile int A0k;
    public volatile CameraDevice A0l;
    public volatile C54482R7p A0m;
    public volatile QP5 A0n;
    public volatile InterfaceC56020RuQ A0o;
    public volatile boolean A0p;
    public volatile boolean A0q;
    public volatile boolean A0r;
    public volatile boolean A0s;
    public volatile boolean A0t;
    public volatile boolean A0u;
    public final C8F9 A0Y = AbstractC50863Ofy.A0U();
    public final C8F9 A0Z = AbstractC50863Ofy.A0U();
    public final C8F9 A0X = AbstractC50863Ofy.A0U();
    public final C51796P3b A0S = new C51796P3b();
    public final Object A0c = AnonymousClass001.A0S();
    public final QFU A0Q = new QFU(this);
    public final QFW A0R = new QFW(this);
    public final QMZ A0g = new QMZ(this);
    public final QFX A0h = new QFX(this);
    public final QFY A0i = new QFY(this);
    public final QFZ A0j = new QFZ(this);
    public final OYO A0f = new C54468R7b(this);
    public final Callable A0d = new RYD(this, 17);

    static {
        HashMap mapA0w = AnonymousClass001.A0w();
        A0v = mapA0w;
        Integer numA10 = AbstractC93734aB.A10();
        mapA0w.put(numA10, numA10);
        AnonymousClass001.A1E(AbstractC36436HSr.A0m(), mapA0w, 90);
        AnonymousClass001.A1E(AbstractC22354AkF.A0s(), mapA0w, 180);
        AnonymousClass001.A1E(AbstractC165607oQ.A11(), mapA0w, 270);
    }

    public R8G(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.A0e = applicationContext;
        C53786QbC c53786QbC = new C53786QbC();
        this.A0b = c53786QbC;
        C53768Qag c53768Qag = new C53768Qag();
        c53768Qag.A03 = "";
        c53768Qag.A01 = AbstractC50863Ofy.A0U();
        c53768Qag.A02 = c53786QbC;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0a = c53768Qag;
        CameraManager cameraManager = (CameraManager) applicationContext.getSystemService("camera");
        this.A0P = cameraManager;
        PackageManager packageManager = applicationContext.getPackageManager();
        Qm7 qm7 = new Qm7();
        qm7.A05 = null;
        qm7.A04 = Collections.emptyMap();
        qm7.A01 = cameraManager;
        qm7.A03 = c53786QbC;
        qm7.A02 = c53768Qag;
        qm7.A00 = packageManager;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0T = qm7;
        this.A09 = new C54471R7e(c53768Qag, c53786QbC);
        QRJ qrj = new QRJ();
        qrj.A08 = c53786QbC;
        qrj.A01 = qm7;
        C52849PuT c52849PuT = new C52849PuT();
        c52849PuT.A00 = c53786QbC;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        qrj.A02 = c52849PuT;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0W = qrj;
        this.A0O = Math.round(TypedValue.applyDimension(1, 30.0f, C18O.A08(context)));
        C52849PuT c52849PuT2 = new C52849PuT();
        c52849PuT2.A00 = c53786QbC;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C52888PvA c52888PvA = new C52888PvA();
        c52888PvA.A09 = c53786QbC;
        c52888PvA.A04 = c52849PuT2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0U = c52888PvA;
        final C54055QnF c54055QnF = new C54055QnF();
        c54055QnF.A0E = AbstractC50863Ofy.A0U();
        c54055QnF.A0F = AbstractC50863Ofy.A0U();
        c54055QnF.A0L = AnonymousClass001.A0t();
        c54055QnF.A08 = new InterfaceC55697Rmy() { // from class: X.R7j
            @Override // p000X.InterfaceC55697Rmy
            public final void CMG() {
                final C54055QnF c54055QnF2 = c54055QnF;
                AbstractC54007Qlg.A00(18, 0, null);
                AbstractC54007Qlg.A00 = -1;
                QP5 qp5 = c54055QnF2.A0Q;
                if (qp5 != null) {
                    qp5.A00();
                }
                if (!c54055QnF2.A0E.A00.isEmpty()) {
                    C53958Qju.A00(new Runnable() { // from class: X.RN5
                        public static final String __redex_internal_original_name = "PreviewController$$ExternalSyntheticLambda0";

                        @Override // java.lang.Runnable
                        public final void run() {
                            List list = c54055QnF2.A0E.A00;
                            int size = list.size();
                            for (int i = 0; i < size; i++) {
                                ((InterfaceC55693Rmu) list.get(i)).CMG();
                            }
                        }
                    });
                }
                c54055QnF2.A0K.A07("handle_preview_started", new RYD(c54055QnF2, 20));
            }
        };
        c54055QnF.A07 = new InterfaceC55697Rmy() { // from class: X.R7k
            @Override // p000X.InterfaceC55697Rmy
            public final void CMG() {
                C54055QnF c54055QnF2 = c54055QnF;
                c54055QnF2.A0K.A07("handle_preview_started", new RYD(c54055QnF2, 20));
            }
        };
        c54055QnF.A0A = new R8P(new C53390QFb(c54055QnF));
        c54055QnF.A0K = c53786QbC;
        C52849PuT c52849PuT3 = new C52849PuT();
        c52849PuT3.A00 = c53786QbC;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c54055QnF.A06 = c52849PuT3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0V = c54055QnF;
    }

    private int A00() {
        Number number = (Number) AbstractC93744aC.A0h(A0v, this.A03);
        if (number != null) {
            return ((this.A04 - number.intValue()) + HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
        }
        throw AbstractC10760Rg.A03("Invalid display rotation value: ", this.A03);
    }

    public static void A01(R8G r8g) {
        CaptureRequest.Builder builder;
        QYE qye;
        C54040Qmo c54040Qmo = r8g.A0A;
        if (c54040Qmo != null) {
            C54055QnF c54055QnF = r8g.A0V;
            float fA01 = C54040Qmo.A01(c54040Qmo, c54040Qmo.A05()) * 100.0f;
            C54040Qmo c54040Qmo2 = r8g.A0A;
            Rect rect = c54040Qmo2.A04;
            MeteringRectangle[] meteringRectangleArrA04 = C54040Qmo.A04(c54040Qmo2, c54040Qmo2.A0D);
            C54040Qmo c54040Qmo3 = r8g.A0A;
            MeteringRectangle[] meteringRectangleArrA042 = C54040Qmo.A04(c54040Qmo3, c54040Qmo3.A0C);
            C52849PuT c52849PuT = c54055QnF.A06;
            c52849PuT.A01("Can only apply zoom on the Optic thread");
            c52849PuT.A01("Can only check if the prepared on the Optic thread");
            if (!c52849PuT.A01 || (builder = c54055QnF.A02) == null || (qye = c54055QnF.A0J) == null) {
                return;
            }
            C54055QnF.A01(rect, builder, qye, meteringRectangleArrA04, meteringRectangleArrA042, fA01);
            if (c54055QnF.A0S) {
                c54055QnF.A07();
            }
        }
    }

    public static void A02(R8G r8g) {
        r8g.A0b.A06("Method closeCamera() must run on the Optic Background Thread.");
        QRJ qrj = r8g.A0W;
        if (qrj.A0D && (!r8g.A0u || qrj.A0C)) {
            qrj.A01("close_camera");
        }
        A08(r8g, false);
        C52888PvA c52888PvA = r8g.A0U;
        c52888PvA.A04.A02(false, "Failed to release PreviewController.");
        c52888PvA.A03 = null;
        c52888PvA.A01 = null;
        c52888PvA.A00 = null;
        c52888PvA.A08 = null;
        c52888PvA.A07 = null;
        c52888PvA.A06 = null;
        c52888PvA.A05 = null;
        c52888PvA.A02 = null;
        r8g.A09.release();
        qrj.A02.A02(false, "Failed to release VideoCaptureController.");
        qrj.A0B = null;
        qrj.A07 = null;
        qrj.A05 = null;
        qrj.A06 = null;
        qrj.A04 = null;
        qrj.A03 = null;
        if (r8g.A0l != null) {
            C51796P3b c51796P3b = r8g.A0S;
            c51796P3b.A00 = r8g.A0l.getId();
            c51796P3b.A02(0L);
            CameraDevice cameraDevice = r8g.A0l;
            AbstractC14520dj abstractC14520dj = AbstractC14520dj.$redex_init_class;
            cameraDevice.close();
            if (AbstractC09080Ik.A03()) {
                AbstractC09080Ik.A00(cameraDevice);
            }
            c51796P3b.A00();
        }
        r8g.A0V.A0L.clear();
    }

    public static void A03(R8G r8g) {
        InterfaceC55953Rt9 c54471R7e;
        List listA13;
        C54040Qmo c54040Qmo = r8g.A0A;
        if (c54040Qmo != null) {
            QYE qye = r8g.A0G;
            C06D.A02(qye);
            C51801P3g c51801P3g = r8g.A0B;
            C51802P3h c51802P3h = r8g.A0C;
            Rect rect = r8g.A07;
            C06D.A02(rect);
            boolean z = r8g.A0q;
            c54040Qmo.A08 = qye;
            c54040Qmo.A06 = c51801P3g;
            c54040Qmo.A07 = c51802P3h;
            c54040Qmo.A05 = rect;
            c54040Qmo.A04 = new Rect(0, 0, rect.width(), rect.height());
            if (z && AbstractC58553TNs.A02(AbstractC58512TKh.A03)) {
                c54040Qmo.A0B = false;
                c54040Qmo.A03 = 1;
                listA13 = Collections.emptyList();
            } else {
                c54040Qmo.A0B = AbstractC50864Ofz.A1a(QYE.A0T, qye);
                c54040Qmo.A03 = AbstractC50864Ofz.A09(QYE.A0q, qye);
                listA13 = AbstractC50863Ofy.A13(QYE.A1E, qye);
            }
            c54040Qmo.A09 = listA13;
            c54040Qmo.A0A = AbstractC50863Ofy.A13(QYE.A1F, qye);
            c54040Qmo.A02 = AbstractC50864Ofz.A09(QYE.A0o, qye);
            c54040Qmo.A00 = 2.0f / (Math.min(rect.width(), rect.height()) - 1.0f);
            c54040Qmo.A01 = C54040Qmo.A00(0.0f, c54040Qmo.A03, c54040Qmo.A02, -1.0f, 1.0f);
            C51802P3h c51802P3h2 = c54040Qmo.A07;
            if (c51802P3h2 != null) {
                AbstractC53851QhI.A02(c51802P3h2, AbstractC53883Qhv.A0u, Float.valueOf(C54040Qmo.A00(c54040Qmo.A06(), c54040Qmo.A03, c54040Qmo.A02, -1.0f, 1.0f)));
            }
        }
        C52888PvA c52888PvA = r8g.A0U;
        QFT qft = new QFT(r8g);
        CameraManager cameraManager = r8g.A0P;
        CameraDevice cameraDevice = r8g.A0l;
        QYE qye2 = r8g.A0G;
        C51801P3g c51801P3g2 = r8g.A0B;
        C54040Qmo c54040Qmo2 = r8g.A0A;
        C54055QnF c54055QnF = r8g.A0V;
        C52849PuT c52849PuT = c52888PvA.A04;
        c52849PuT.A01("Can only prepare the FocusController on the Optic thread.");
        c52888PvA.A03 = qft;
        c52888PvA.A01 = cameraManager;
        c52888PvA.A00 = cameraDevice;
        c52888PvA.A08 = qye2;
        c52888PvA.A07 = c51801P3g2;
        c52888PvA.A06 = c54040Qmo2;
        c52888PvA.A05 = c54055QnF;
        c52888PvA.A0E = false;
        c52888PvA.A0D = true;
        c52849PuT.A02(true, "Failed to prepare FocusController.");
        QRJ qrj = r8g.A0W;
        CameraDevice cameraDevice2 = r8g.A0l;
        QYE qye3 = r8g.A0G;
        C51801P3g c51801P3g3 = r8g.A0B;
        InterfaceC56101Rvr interfaceC56101Rvr = r8g.A0D;
        C52849PuT c52849PuT2 = qrj.A02;
        c52849PuT2.A01("Can prepare only on the Optic thread");
        qrj.A0B = cameraDevice2;
        qrj.A07 = qye3;
        qrj.A05 = c51801P3g3;
        qrj.A06 = interfaceC56101Rvr;
        qrj.A04 = c54055QnF;
        qrj.A03 = c52888PvA;
        c52849PuT2.A02(true, "Failed to prepare VideoCaptureController.");
        QPx qPx = r8g.A0I;
        if (qPx == null || qPx.A05) {
            c54471R7e = new C54471R7e(r8g.A0a, r8g.A0b);
        } else {
            c54471R7e = new C54470R7d();
        }
        r8g.A09 = c54471R7e;
        c54471R7e.Cia(r8g.A0l, c52888PvA, c54055QnF, qrj, r8g.A0A, r8g.A0B, r8g.A0D, r8g.A0G, r8g.A0o);
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0072 A[PHI: r1 r7 r9
      0x0072: PHI (r1v17 float) = (r1v10 float), (r1v21 float) binds: [B:84:0x0099, B:73:0x0070] A[DONT_GENERATE, DONT_INLINE]
      0x0072: PHI (r7v14 float) = (r7v7 float), (r7v18 float) binds: [B:84:0x0099, B:73:0x0070] A[DONT_GENERATE, DONT_INLINE]
      0x0072: PHI (r9v9 float) = (r9v2 float), (r9v11 float) binds: [B:84:0x0099, B:73:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x009b A[PHI: r1 r7 r9
      0x009b: PHI (r1v14 float) = (r1v10 float), (r1v21 float) binds: [B:84:0x0099, B:73:0x0070] A[DONT_GENERATE, DONT_INLINE]
      0x009b: PHI (r7v11 float) = (r7v7 float), (r7v18 float) binds: [B:84:0x0099, B:73:0x0070] A[DONT_GENERATE, DONT_INLINE]
      0x009b: PHI (r9v6 float) = (r9v2 float), (r9v11 float) binds: [B:84:0x0099, B:73:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ab A[PHI: r1 r7 r9
      0x00ab: PHI (r1v13 float) = (r1v8 float), (r1v19 float) binds: [B:90:0x00a9, B:97:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x00ab: PHI (r7v10 float) = (r7v5 float), (r7v16 float) binds: [B:90:0x00a9, B:97:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x00ab: PHI (r9v5 float) = (r9v1 float), (r9v10 float) binds: [B:90:0x00a9, B:97:0x00bb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00bd A[PHI: r1 r7 r9
      0x00bd: PHI (r1v11 float) = (r1v8 float), (r1v19 float) binds: [B:90:0x00a9, B:97:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x00bd: PHI (r7v8 float) = (r7v5 float), (r7v16 float) binds: [B:90:0x00a9, B:97:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x00bd: PHI (r9v3 float) = (r9v1 float), (r9v10 float) binds: [B:90:0x00a9, B:97:0x00bb] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A04(R8G r8g) {
        Rect rect;
        float f;
        float f2;
        float f3;
        float f4;
        C53992Qki c53992Qki = r8g.A0H;
        if (c53992Qki == null || r8g.A0M == null || (rect = r8g.A07) == null) {
            throw AnonymousClass001.A0T("Method updateDriverToPreviewMatrix() invoked without proper initialisation.");
        }
        int i = c53992Qki.A02;
        int i2 = c53992Qki.A01;
        int iWidth = rect.width();
        int iHeight = r8g.A07.height();
        int iA00 = r8g.A00();
        C53992Qki c53992Qki2 = r8g.A0H;
        C53992Qki c53992Qki3 = r8g.A0M;
        int i3 = c53992Qki2.A02;
        int i4 = c53992Qki2.A01;
        int i5 = c53992Qki3.A02;
        int i6 = c53992Qki3.A01;
        if ((i3 - i4) * (i5 - i6) < 0) {
            c53992Qki3 = new C53992Qki(i6, i5);
        }
        float f5 = c53992Qki3.A01;
        float f6 = c53992Qki3.A02;
        int i7 = (int) (i3 * (f5 / f6));
        C53992Qki c53992Qki4 = i7 <= i4 ? new C53992Qki(i3, i7) : new C53992Qki((int) (i4 * (f6 / f5)), i4);
        int i8 = (i - c53992Qki4.A02) / 2;
        int i9 = (i2 - c53992Qki4.A01) / 2;
        if (r8g.A00 == 1) {
            if (iA00 == 90 || iA00 == 270) {
                f = (-i2) / iHeight;
                f2 = i / iWidth;
                int i10 = -i9;
                if (iA00 == 270) {
                    i10 = i2 - i9;
                }
                f3 = i10;
                int i11 = iA00 == 270 ? i - i8 : -i8;
                f4 = i11;
            } else {
                f = i / iWidth;
                f2 = (-i2) / iHeight;
                int i12 = -i8;
                if (iA00 == 180) {
                    i12 = i - i8;
                }
                f3 = i12;
                int i13 = iA00 == 180 ? -i9 : i2 - i9;
                f4 = i13;
            }
        } else if (iA00 == 90 || iA00 == 270) {
            f = i2 / iHeight;
            f2 = i / iWidth;
            int i14 = -i9;
            if (iA00 == 90) {
                i14 = i2 - i9;
            }
            f3 = i14;
            if (iA00 == 90) {
            }
            f4 = i11;
        } else {
            f = i / iWidth;
            f2 = i2 / iHeight;
            int i15 = -i8;
            if (iA00 == 180) {
                i15 = i - i8;
            }
            f3 = i15;
            if (iA00 == 180) {
            }
            f4 = i13;
        }
        Matrix matrixA0T = AbstractC36435HSq.A0T();
        r8g.A05 = matrixA0T;
        matrixA0T.postRotate(iA00);
        r8g.A05.postScale(f, f2);
        r8g.A05.postTranslate(f3, f4);
    }

    /* JADX WARN: Removed duplicated region for block: B:208:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0347  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A05(R8G r8g, Float f, String str, boolean z) {
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        boolean z5;
        Surface surfaceBHH;
        float fA00;
        List list;
        Pair pairA09;
        int i2;
        int iA06;
        float fA02;
        Object obj;
        C53786QbC c53786QbC = r8g.A0b;
        c53786QbC.A06("Method configureAndStartCameraPreview() must run on the Optic Background Thread.");
        if (r8g.A0l == null || r8g.A0G == null || r8g.A0I == null) {
            throw new C55160RbY("Camera must be opened to configure preview.");
        }
        if (r8g.A0o == null) {
            throw new C55160RbY("SurfacePipeCoordinator must be provided to configure preview.");
        }
        if (r8g.A0F == null) {
            throw new C55160RbY("PreviewSetupDelegate must be provided to configure preview.");
        }
        if (r8g.A0D == null) {
            throw AnonymousClass001.A0P("StartupSettings must be provided to configure preview.");
        }
        if (r8g.A0B == null || r8g.A0C == null) {
            throw AnonymousClass001.A0P("Camera params need to be configured before invoking configureAndStartCameraPreview()");
        }
        C54055QnF c54055QnF = r8g.A0V;
        if (c54055QnF.A0S) {
            A08(r8g, false);
        }
        InterfaceC56020RuQ interfaceC56020RuQ = r8g.A0o;
        List listEmptyList = Collections.emptyList();
        InterfaceC56094Rvj r84 = r8g.A0E;
        if (r84 != null) {
            listEmptyList = r84.AwQ();
            r84.AFc();
        }
        if (interfaceC56020RuQ != null) {
            r84 = (InterfaceC56094Rvj) interfaceC56020RuQ.B3Q(InterfaceC56094Rvj.A00);
        }
        if (r84 == null) {
            r84 = new R84();
        }
        r84.AFc();
        r84.A6U(listEmptyList);
        r8g.A0E = r84;
        CameraDevice cameraDevice = r8g.A0l;
        C51801P3g c51801P3g = r8g.A0B;
        C51802P3h c51802P3h = r8g.A0C;
        InterfaceC56101Rvr interfaceC56101Rvr = r8g.A0D;
        QYE qye = r8g.A0G;
        CameraCharacteristics cameraCharacteristicsA00 = QUT.A00(r8g.A0P, str);
        InterfaceC56056Rv4 interfaceC56056Rv4 = r8g.A0F;
        Surface surfaceB5b = r8g.A09.B5b();
        C52849PuT c52849PuT = c54055QnF.A06;
        c52849PuT.A01("Can only prepare on the Optic thread");
        c54055QnF.A01 = cameraDevice;
        c54055QnF.A0C = c51801P3g;
        c54055QnF.A0D = c51802P3h;
        c54055QnF.A0G = interfaceC56101Rvr;
        c54055QnF.A0J = qye;
        c54055QnF.A00 = cameraCharacteristicsA00;
        c54055QnF.A0I = interfaceC56056Rv4;
        c54055QnF.A0H = r84;
        c54055QnF.A03 = surfaceB5b;
        C53786QbC c53786QbC2 = c54055QnF.A0K;
        C54482R7p c54482R7p = new C54482R7p();
        c54482R7p.A00 = 0;
        C54478R7l c54478R7l = new C54478R7l(c54482R7p);
        c54482R7p.A0C = c54478R7l;
        QIN qin = new QIN();
        qin.A00 = 0;
        qin.A01 = c53786QbC2;
        c54482R7p.A07 = qin;
        c54482R7p.A0J = true;
        QQs qQs = new QQs();
        c54482R7p.A0D = qQs;
        qQs.A00 = c54478R7l;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c54055QnF.A09 = c54482R7p;
        c52849PuT.A02(true, "Failed to prepare PreviewController.");
        r8g.A0T.A06(str);
        int i3 = r8g.A00;
        QPx qPx = r8g.A0I;
        r8g.A0M = new C53992Qki(qPx.A01, qPx.A00);
        C53992Qki c53992Qki = r8g.A0H;
        if (c53992Qki == null) {
            c53992Qki = new C53992Qki(0, 0);
        }
        r84.BTX(r8g.A0D, r8g.A0G, r8g.A0B, c53992Qki, c53786QbC);
        A04(r8g);
        C53992Qki c53992Qki2 = r8g.A0H;
        if (c53992Qki2 == null) {
            throw AnonymousClass001.A0P("Camera params need to be configured before invoking configureAndStartCameraPreview()");
        }
        C0T6.A01(AbstractC10760Rg.A0C(c53992Qki2.A02, c53992Qki2.A01, "startCameraPreview ", "x"), 540392613);
        if (!AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A0I, r8g.A0D)) {
            z2 = A09(r8g);
        }
        if (!r8g.A0q) {
            if (AbstractC50864Ofz.A1a(QYE.A0P, r8g.A0G)) {
                z3 = z;
            }
        }
        InterfaceC56020RuQ interfaceC56020RuQ2 = r8g.A0o;
        C53992Qki c53992Qki3 = r8g.A0H;
        int i4 = c53992Qki3.A02;
        int i5 = c53992Qki3.A01;
        int iA0D = AbstractC50865Og0.A0D(AbstractC53883Qhv.A0n, r8g.A0B);
        int i6 = r8g.A04;
        int i7 = r8g.A0k;
        int i8 = r8g.A03;
        if (i8 == 1) {
            i = 90;
        } else if (i8 != 2) {
            i = 270;
            if (i8 != 3) {
                i = 0;
            }
        } else {
            i = 180;
        }
        int i9 = z3 ? 7 : 0;
        QYE qye2 = r8g.A0G;
        C53392QFd c53392QFd = QYE.A0Y;
        SurfaceTexture surfaceTextureBHE = interfaceC56020RuQ2.BHE(i4, i5, iA0D, i6, i7, i, i3, i9, AbstractC50864Ofz.A1a(c53392QFd, qye2));
        C51801P3g c51801P3g2 = c54055QnF.A0C;
        boolean z6 = false;
        if (c51801P3g2 != null) {
            C53393QFe c53393QFe = AbstractC53883Qhv.A0f;
            if (c51801P3g2.A05(c53393QFe) != null) {
                z4 = AnonymousClass001.A01(c54055QnF.A0C.A05(c53393QFe)) == 1;
            }
        }
        C51801P3g c51801P3g3 = c54055QnF.A0C;
        if (c51801P3g3 != null) {
            z5 = Boolean.TRUE.equals(c51801P3g3.A05(AbstractC53883Qhv.A03));
        }
        if (!z4 && !z5) {
            z6 = true;
        }
        if (z6) {
            QRJ qrj = r8g.A0W;
            C06D.A02(qrj.A05);
            C51801P3g c51801P3g4 = qrj.A05;
            C53393QFe c53393QFe2 = AbstractC53883Qhv.A0z;
            Object objA05 = c51801P3g4.A05(c53393QFe2);
            C51801P3g c51801P3g5 = qrj.A05;
            if (objA05 == null) {
                c53393QFe2 = AbstractC53883Qhv.A0r;
            }
            C53992Qki c53992Qki4 = (C53992Qki) AbstractC50863Ofy.A0l(c53393QFe2, c51801P3g5);
            surfaceBHH = r8g.A0o.BHH(c53992Qki4.A02, c53992Qki4.A01, r8g.A04, i3, z3 ? 7 : 0, AbstractC50864Ofz.A1a(c53392QFd, r8g.A0G));
        } else {
            surfaceBHH = null;
        }
        r8g.A0s = true;
        r8g.A0t = false;
        C52888PvA c52888PvA = r8g.A0U;
        c52888PvA.A0C = false;
        if (surfaceTextureBHE != null) {
            C53992Qki c53992Qki5 = r8g.A0H;
            surfaceTextureBHE.setDefaultBufferSize(c53992Qki5.A02, c53992Qki5.A01);
            C06D.A02(r8g.A0F);
            c54055QnF.A09(new Surface(surfaceTextureBHE), surfaceBHH, r8g.A0g, true, z3);
        } else {
            Surface surfaceBHF = r8g.A0o.BHF();
            if (surfaceBHF == null) {
                throw new C55160RbY("SurfacePipeCoordinator unable to provide surface texture and surface.");
            }
            c54055QnF.A09(surfaceBHF, surfaceBHH, r8g.A0g, false, z3);
        }
        C54040Qmo c54040Qmo = r8g.A0A;
        if (c54040Qmo != null) {
            c54055QnF.A06.A00("Cannot get default AF regions.");
            MeteringRectangle[] meteringRectangleArr = c54055QnF.A0P;
            c54055QnF.A06.A00("Cannot get default AE regions.");
            MeteringRectangle[] meteringRectangleArr2 = c54055QnF.A0O;
            c54040Qmo.A0D = meteringRectangleArr;
            c54040Qmo.A0C = meteringRectangleArr2;
            if (f != null) {
                C54040Qmo c54040Qmo2 = r8g.A0A;
                float fFloatValue = f.floatValue() / 100.0f;
                List list2 = c54040Qmo2.A0A;
                if (list2 == null || (list = c54040Qmo2.A09) == null) {
                    fA00 = 0.0f;
                } else {
                    int i10 = c54040Qmo2.A03;
                    int i11 = c54040Qmo2.A02;
                    if (fFloatValue <= AbstractC50864Ofz.A02(list, AnonymousClass001.A05(list)) / 100.0f) {
                        i2 = c54040Qmo2.A03;
                    } else if (fFloatValue >= AbstractC50864Ofz.A02(list2, i11) / 100.0f) {
                        i2 = c54040Qmo2.A02;
                    } else {
                        while (i10 < i11) {
                            if (i10 > 0) {
                                if (fFloatValue < AbstractC50864Ofz.A02(list2, i10) / 100.0f) {
                                    break;
                                } else {
                                    i10++;
                                }
                            } else {
                                if (fFloatValue < AbstractC50864Ofz.A02(list, -i10) / 100.0f) {
                                    break;
                                }
                                if (i10 < 0) {
                                    continue;
                                }
                                i10++;
                            }
                        }
                        int i12 = c54040Qmo2.A03;
                        if (i10 > i12) {
                            i12 = i10 - 1;
                        }
                        pairA09 = C18O.A09(Integer.valueOf(i12), i10);
                        int iA07 = AbstractC50864Ofz.A07(pairA09);
                        iA06 = AbstractC50864Ofz.A06(pairA09);
                        if (iA06 <= 0) {
                            fA02 = AbstractC50864Ofz.A02(c54040Qmo2.A0A, iA06) / 100.0f;
                            obj = c54040Qmo2.A0A.get(iA07);
                        } else {
                            fA02 = AbstractC50864Ofz.A02(c54040Qmo2.A09, -iA06) / 100.0f;
                            obj = c54040Qmo2.A09.get(-iA07);
                        }
                        fA00 = C54040Qmo.A00(C54040Qmo.A00(fFloatValue, C18N.A00(obj) / 100.0f, fA02, iA07, iA06), c54040Qmo2.A03, c54040Qmo2.A02, -1.0f, 1.0f);
                    }
                    Integer numValueOf = Integer.valueOf(i2);
                    pairA09 = new Pair(numValueOf, numValueOf);
                    int iA072 = AbstractC50864Ofz.A07(pairA09);
                    iA06 = AbstractC50864Ofz.A06(pairA09);
                    if (iA06 <= 0) {
                    }
                    fA00 = C54040Qmo.A00(C54040Qmo.A00(fFloatValue, C18N.A00(obj) / 100.0f, fA02, iA072, iA06), c54040Qmo2.A03, c54040Qmo2.A02, -1.0f, 1.0f);
                }
                if (C54040Qmo.A03(c54040Qmo2, fA00, true)) {
                    A01(r8g);
                }
            }
        }
        c54055QnF.A06.A00("Cannot get preview request builder.");
        CaptureRequest.Builder builder = c54055QnF.A02;
        if (builder == null) {
            throw AnonymousClass001.A0P("Trying to get mPreviewRequestBuilder before configuring preview.");
        }
        r8g.A08 = builder;
        c54055QnF.A06.A00("Cannot get camera operations callback.");
        r8g.A0m = c54055QnF.A09;
        if (r8g.A0m != null) {
            r8g.A0m.A02 = new QFV(r8g);
        }
        c54055QnF.A06(c54055QnF.A08, z2, true);
        if (AbstractC50865Og0.A1a(AbstractC53883Qhv.A0Q, r8g.A0B)) {
            C54482R7p c54482R7p2 = r8g.A0m;
            C06D.A02(c54482R7p2);
            c52888PvA.A03(c54482R7p2);
        }
        if (!AbstractC50864Ofz.A1a(QYE.A0D, r8g.A0G)) {
            C54482R7p c54482R7p3 = r8g.A0m;
            C06D.A02(c54482R7p3);
            c54482R7p3.A04 = null;
        } else if (r8g.A00 != 0) {
            if (!AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A04, r8g.A0D)) {
                if (AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A0U, r8g.A0D)) {
                    C54482R7p c54482R7p4 = r8g.A0m;
                    C06D.A02(c54482R7p4);
                    c54482R7p4.A04 = r8g.A0i;
                }
            }
        }
        if (AbstractC50864Ofz.A1a(QYE.A0E, r8g.A0G)) {
            if (AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A0T, r8g.A0D)) {
                C54482R7p c54482R7p5 = r8g.A0m;
                C06D.A02(c54482R7p5);
                c54482R7p5.A05 = r8g.A0j;
            } else {
                C54482R7p c54482R7p6 = r8g.A0m;
                C06D.A02(c54482R7p6);
                c54482R7p6.A05 = null;
            }
        }
        C0T6.A00(-909471732);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00e8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A06(R8G r8g, String str) throws NumberFormatException {
        CameraExtensionCharacteristics cameraExtensionCharacteristicsA00;
        int i;
        boolean z;
        QYE qye;
        boolean z2;
        InterfaceC56101Rvr interfaceC56101Rvr;
        InterfaceC56101Rvr interfaceC56101Rvr2;
        C53786QbC c53786QbC = r8g.A0b;
        c53786QbC.A06("Method openCamera() must run on the Optic Background Thread.");
        Context context = r8g.A0e;
        if (context.checkSelfPermission("android.permission.CAMERA") != 0) {
            throw new SecurityException("Open Camera 2 failed: No camera permissions!");
        }
        if (r8g.A0l != null) {
            if (r8g.A0l.getId().equals(str)) {
                return;
            } else {
                A02(r8g);
            }
        }
        r8g.A0V.A0L.clear();
        CameraManager cameraManager = r8g.A0P;
        CameraCharacteristics cameraCharacteristicsA00 = QUT.A00(cameraManager, str);
        InterfaceC56101Rvr interfaceC56101Rvr3 = r8g.A0D;
        if (interfaceC56101Rvr3 == null) {
            cameraExtensionCharacteristicsA00 = null;
        } else {
            if (!AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A0U, interfaceC56101Rvr3)) {
                if (AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A00, r8g.A0D)) {
                }
            }
            cameraExtensionCharacteristicsA00 = QUU.A00(cameraManager, str);
        }
        QFU qfu = r8g.A0Q;
        QFW qfw = r8g.A0R;
        C51339Or3 c51339Or3 = new C51339Or3();
        c51339Or3.A02 = qfu;
        c51339Or3.A03 = qfw;
        QQs qQs = new QQs();
        c51339Or3.A04 = qQs;
        qQs.A02(0L);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        CallableC43214Kaw callableC43214Kaw = new CallableC43214Kaw(c51339Or3, r8g, str, 2);
        synchronized (c53786QbC) {
            UUID uuid = c53786QbC.A01;
            C06D.A02(uuid);
            c53786QbC.A02.post(new C55241RdD(c53786QbC, "open_camera_on_camera_handler_thread", uuid, callableC43214Kaw));
        }
        Qm7 qm7 = r8g.A0T;
        int iA06 = qm7.A06(str);
        r8g.A00 = iA06;
        try {
            i = Integer.parseInt(Qm7.A01(qm7, iA06).A02);
        } catch (CameraAccessException unused) {
            AbstractC54007Qlg.A02("CameraInventory", "Failed to load CameraInfo to obtain camera id");
            i = 0;
        }
        C51799P3e c51799P3e = new C51799P3e(context, cameraCharacteristicsA00, cameraExtensionCharacteristicsA00, iA06, i);
        r8g.A0G = c51799P3e;
        if (cameraExtensionCharacteristicsA00 != null) {
            if (!AbstractC50864Ofz.A1a(QYE.A0D, c51799P3e) || (interfaceC56101Rvr2 = r8g.A0D) == null || (r8g.A00 != 0 && AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A04, interfaceC56101Rvr2))) {
                z = false;
                qye = r8g.A0G;
                C06D.A02(qye);
                if (AbstractC50864Ofz.A1a(QYE.A0C, qye) || (interfaceC56101Rvr = r8g.A0D) == null) {
                    z2 = false;
                    if (z || z2) {
                        r8g.A0G = new C51798P3d(cameraExtensionCharacteristicsA00, r8g.A0G);
                    }
                } else {
                    z2 = true;
                    if (!AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A00, interfaceC56101Rvr)) {
                    }
                    if (z) {
                        r8g.A0G = new C51798P3d(cameraExtensionCharacteristicsA00, r8g.A0G);
                    }
                }
            } else {
                z = true;
                if (!AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A0U, r8g.A0D)) {
                }
                qye = r8g.A0G;
                C06D.A02(qye);
                if (AbstractC50864Ofz.A1a(QYE.A0C, qye)) {
                    z2 = false;
                    if (z) {
                    }
                }
            }
        }
        QYE qye2 = r8g.A0G;
        C51801P3g c51801P3g = new C51801P3g();
        c51801P3g.A0v = new int[2];
        List list = Collections.EMPTY_LIST;
        c51801P3g.A0r = list;
        c51801P3g.A0s = list;
        c51801P3g.A0Z = 0;
        c51801P3g.A0l = 0;
        c51801P3g.A0T = Float.valueOf(-1.0f);
        c51801P3g.A0Y = 0;
        c51801P3g.A0L = false;
        c51801P3g.A0I = false;
        c51801P3g.A0J = false;
        c51801P3g.A0K = false;
        c51801P3g.A0B = false;
        c51801P3g.A0M = false;
        c51801P3g.A0F = false;
        c51801P3g.A08 = false;
        c51801P3g.A0q = AnonymousClass001.A0w();
        c51801P3g.A0E = false;
        c51801P3g.A09 = true;
        c51801P3g.A0a = 0;
        c51801P3g.A0k = AbstractC22354AkF.A0r();
        c51801P3g.A0U = 0;
        c51801P3g.A0W = 0;
        c51801P3g.A0c = 0;
        c51801P3g.A0d = 0;
        c51801P3g.A0g = 0;
        c51801P3g.A0h = 0;
        c51801P3g.A0f = 0;
        c51801P3g.A0b = 0;
        c51801P3g.A0m = 0L;
        Float fA0o = AbstractC22355AkG.A0o();
        c51801P3g.A0Q = fA0o;
        c51801P3g.A0V = 1;
        c51801P3g.A0i = 0;
        c51801P3g.A0X = 1;
        c51801P3g.A0n = 0L;
        Double dA0o = AbstractC50864Ofz.A0o();
        c51801P3g.A0N = dA0o;
        c51801P3g.A0P = dA0o;
        c51801P3g.A0O = dA0o;
        c51801P3g.A0p = "";
        c51801P3g.A0A = true;
        c51801P3g.A0S = fA0o;
        c51801P3g.A0C = false;
        c51801P3g.A0e = 0;
        c51801P3g.A0H = false;
        c51801P3g.A0D = false;
        c51801P3g.A02 = qye2;
        c51801P3g.A0j = Integer.valueOf(Boolean.TRUE.equals(qye2.A02(QYE.A0r)) ? HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS : 30);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r8g.A0B = c51801P3g;
        C51802P3h c51802P3h = new C51802P3h();
        c51802P3h.A00 = c51801P3g;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r8g.A0C = c51802P3h;
        Number number = (Number) cameraCharacteristicsA00.get(CameraCharacteristics.SENSOR_ORIENTATION);
        number.getClass();
        r8g.A04 = number.intValue();
        r8g.A07 = (Rect) cameraCharacteristicsA00.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        c51339Or3.AC6();
        Boolean bool = c51339Or3.A05;
        if (bool == null) {
            throw AnonymousClass001.A0P("Open Camera operation hasn't completed yet.");
        }
        if (!bool.booleanValue()) {
            throw c51339Or3.A01;
        }
        CameraDevice cameraDevice = c51339Or3.A00;
        C06D.A02(cameraDevice);
        r8g.A0l = cameraDevice;
        QP5 qp5 = r8g.A0n;
        if (qp5 != null) {
            r8g.A0a.A03();
            if (qp5.A00.isEmpty()) {
                return;
            }
            C53958Qju.A00(new RN7(qp5));
        }
    }

    public static void A07(final R8G r8g, String str, int i) {
        final List list = r8g.A0X.A00;
        final UUID uuid = r8g.A0a.A04;
        final C55177Rbq c55177Rbq = new C55177Rbq(str);
        c55177Rbq.mCameraError = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        QP5 qp5 = r8g.A0n;
        if (qp5 != null && !qp5.A00.isEmpty()) {
            C53958Qju.A00(new RR8(c55177Rbq, qp5));
        }
        r8g.A0b.A05(new Runnable() { // from class: X.RUo
            public static final String __redex_internal_original_name = "Camera2Device$$ExternalSyntheticLambda12";

            @Override // java.lang.Runnable
            public final void run() {
                R8G r8g2 = r8g;
                List list2 = list;
                C55177Rbq c55177Rbq2 = c55177Rbq;
                UUID uuid2 = uuid;
                int size = list2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((InterfaceC55690Rmr) list2.get(i2)).C3I(c55177Rbq2);
                }
                r8g2.A0a.A05(uuid2);
                r8g2.AOd(null);
            }
        }, uuid);
    }

    public static void A08(R8G r8g, boolean z) {
        final C54055QnF c54055QnF;
        C53786QbC c53786QbC = r8g.A0b;
        c53786QbC.A06("Method stopCameraPreview() must run on the Optic Background Thread.");
        synchronized (C54055QnF.A0U) {
            c54055QnF = r8g.A0V;
            c54055QnF.A06.A02(false, "Failed to release PreviewController.");
            c54055QnF.A0S = false;
            InterfaceC56094Rvj interfaceC56094Rvj = c54055QnF.A0H;
            if (interfaceC56094Rvj != null) {
                interfaceC56094Rvj.release();
                c54055QnF.A0H = null;
            }
            C54482R7p c54482R7p = c54055QnF.A09;
            if (c54482R7p != null) {
                c54482R7p.A0J = false;
                c54055QnF.A09 = null;
            }
            if (z) {
                try {
                    c54055QnF.A06.A01("Method closeCameraSession must be called on Optic Thread.");
                    InterfaceC55937Rso interfaceC55937Rso = c54055QnF.A0B;
                    if (interfaceC55937Rso == null || !interfaceC55937Rso.BXK()) {
                        R8P r8p = c54055QnF.A0A;
                        r8p.A03 = 3;
                        r8p.A01.A02(0L);
                        c54055QnF.A0K.A04("camera_session_abort_capture_on_camera_handler_thread", new RYD(c54055QnF, 21));
                    }
                    R8P r8p2 = c54055QnF.A0A;
                    r8p2.A03 = 2;
                    r8p2.A01.A02(0L);
                    c54055QnF.A0K.A04("camera_session_close_on_camera_handler_thread", new RYD(c54055QnF, 22));
                } catch (Exception unused) {
                }
            }
            if (c54055QnF.A0I != null) {
                c54055QnF.A0I = null;
            }
            Surface surface = c54055QnF.A04;
            if (surface != null) {
                if (c54055QnF.A0N) {
                    surface.release();
                }
                c54055QnF.A04 = null;
            }
            InterfaceC55937Rso interfaceC55937Rso2 = c54055QnF.A0B;
            if (interfaceC55937Rso2 != null) {
                interfaceC55937Rso2.close();
                c54055QnF.A0B = null;
            }
            c54055QnF.A05 = null;
            c54055QnF.A02 = null;
            c54055QnF.A0P = null;
            c54055QnF.A0O = null;
            c54055QnF.A01 = null;
            c54055QnF.A0C = null;
            c54055QnF.A0D = null;
            c54055QnF.A0G = null;
            c54055QnF.A0J = null;
            c54055QnF.A00 = null;
            synchronized (r8g.A0c) {
                FutureTask futureTask = r8g.A0K;
                if (futureTask != null) {
                    c53786QbC.A08(futureTask);
                    r8g.A0K = null;
                }
            }
            r8g.A0m = null;
            r8g.A08 = null;
            r8g.A0M = null;
            r8g.A09.D5B();
        }
        QP5 qp5 = c54055QnF.A0Q;
        if (qp5 != null && !qp5.A00.isEmpty()) {
            C53958Qju.A00(new RN9(qp5));
        }
        if (c54055QnF.A0F.A00.isEmpty()) {
            return;
        }
        C53958Qju.A00(new Runnable() { // from class: X.RN6
            public static final String __redex_internal_original_name = "PreviewController$$ExternalSyntheticLambda3";

            @Override // java.lang.Runnable
            public final void run() {
                List list = c54055QnF.A0F.A00;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ((QMc) list.get(i)).A00();
                }
            }
        });
    }

    public static boolean A09(R8G r8g) {
        InterfaceC56094Rvj interfaceC56094Rvj = r8g.A0E;
        return interfaceC56094Rvj != null && interfaceC56094Rvj.BRY();
    }

    public void A0A(InterfaceC55914RsG interfaceC55914RsG, C53719QZa c53719QZa) {
        InterfaceC56101Rvr interfaceC56101Rvr = this.A0D;
        int iA01 = interfaceC56101Rvr != null ? AnonymousClass001.A01(interfaceC56101Rvr.AWK(InterfaceC56101Rvr.A0S)) : 0;
        InterfaceC55953Rt9 interfaceC55953Rt9 = this.A09;
        CameraManager cameraManager = this.A0P;
        int i = this.A00;
        int i2 = (((this.A0k + 45) / 90) * 90) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
        int i3 = this.A00;
        int i4 = this.A04;
        int i5 = i4 + i2;
        if (i3 == 1) {
            i5 = (i4 - i2) + HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
        }
        int i6 = i5 % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
        int iA00 = A00();
        interfaceC55953Rt9.DEg(cameraManager, this.A08, this.A0m, this.A0F, interfaceC55914RsG, c53719QZa, iA01 != 0 ? Integer.valueOf(iA01) : null, i, i6, iA00, A09(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0B(String str) {
        boolean z;
        InterfaceC56101Rvr interfaceC56101Rvr;
        if (str == null) {
            throw new C55160RbY("Camera ID must be provided to setup camera params.");
        }
        if (this.A0I == null) {
            throw AnonymousClass001.A0P("Trying to setup camera params without a CameraDeviceConfig.");
        }
        if (this.A0D == null) {
            throw AnonymousClass001.A0P("Trying to setup camera params without a StartupSettings.");
        }
        QYE qye = this.A0G;
        if (qye == null) {
            throw AnonymousClass001.A0P("Trying to setup camera params without a Capabilities.");
        }
        if (this.A0B == null || this.A0C == null) {
            throw AnonymousClass001.A0P("Trying to setup camera params without instantiating CameraSettings.");
        }
        if (this.A0F == null) {
            throw AnonymousClass001.A0P("Trying to setup camera params without instantiating PreviewSetupDelegate.");
        }
        if (Build.VERSION.SDK_INT < 34 || !AbstractC50864Ofz.A1a(QYE.A0d, qye)) {
            z = false;
        } else {
            z = true;
            if (!AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A0K, this.A0D)) {
            }
        }
        PfD pfD = (PfD) this.A0D.AWK(InterfaceC56101Rvr.A0V);
        PfD pfD2 = (PfD) this.A0D.AWK(InterfaceC56101Rvr.A0c);
        List listA13 = AbstractC50863Ofy.A13(QYE.A16, this.A0G);
        List listA132 = AbstractC50863Ofy.A13(z ? QYE.A1B : QYE.A12, this.A0G);
        this.A0G.A02(QYE.A0v);
        List listA133 = AbstractC50863Ofy.A13(QYE.A1C, this.A0G);
        if (this.A0q) {
            C53992Qki c53992Qki = AbstractC53831Qgw.A01;
            listA13 = AbstractC53831Qgw.A00(c53992Qki, listA13);
            listA132 = AbstractC53831Qgw.A00(AbstractC53831Qgw.A00, listA132);
            listA133 = AbstractC53831Qgw.A00(c53992Qki, listA133);
        }
        this.A0D.AWK(InterfaceC56101Rvr.A0Z);
        InterfaceC55913RsF interfaceC55913RsF = (InterfaceC55913RsF) this.A0D.AWK(InterfaceC56101Rvr.A0Y);
        QPx qPx = this.A0I;
        C53467QIr c53467QIrAfA = interfaceC55913RsF.AfA(pfD, pfD2, listA132, listA133, listA13, qPx.A01, qPx.A00, A00());
        C53992Qki c53992Qki2 = c53467QIrAfA.A01;
        if (c53992Qki2 == null) {
            throw AnonymousClass001.A0T("Invalid preview size: 'null'");
        }
        C53992Qki c53992Qki3 = c53467QIrAfA.A00;
        if (c53992Qki3 == null) {
            throw AnonymousClass001.A0T("Invalid picture size: 'null'");
        }
        C51802P3h c51802P3h = this.A0C;
        AbstractC53851QhI.A03(AbstractC53883Qhv.A0r, c51802P3h, c53992Qki2);
        AbstractC53851QhI.A03(AbstractC53883Qhv.A0l, c51802P3h, c53992Qki3);
        C53393QFe c53393QFe = AbstractC53883Qhv.A0z;
        C53992Qki c53992Qki4 = c53467QIrAfA.A02;
        if (c53992Qki4 == null) {
            c53992Qki4 = c53992Qki2;
        }
        AbstractC53851QhI.A03(c53393QFe, c51802P3h, c53992Qki4);
        this.A0H = c53992Qki2;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("setupCameraParams, preview(w=");
        sbA0k.append(c53992Qki2.A02);
        sbA0k.append(" h=");
        sbA0k.append(c53992Qki2.A01);
        sbA0k.append(") video(w=");
        Object objValueOf = StrictModeDI.empty;
        sbA0k.append(c53992Qki4 != null ? Integer.valueOf(c53992Qki4.A02) : StrictModeDI.empty);
        sbA0k.append(" h=");
        if (c53992Qki4 != null) {
            objValueOf = Integer.valueOf(c53992Qki4.A01);
        }
        String strA15 = AbstractC50864Ofz.A15(objValueOf, sbA0k);
        int i = AbstractC54007Qlg.A00;
        AbstractC54007Qlg.A00(1, 0, AbstractC10760Rg.A0k("Camera2Device", ": ", strA15));
        C51802P3h c51802P3h2 = this.A0C;
        AbstractC53851QhI.A03(AbstractC53883Qhv.A0j, c51802P3h2, Integer.valueOf(z ? 4101 : 256));
        AbstractC53851QhI.A03(AbstractC53883Qhv.A0U, c51802P3h2, Boolean.valueOf(this.A0r));
        AbstractC53851QhI.A03(AbstractC53883Qhv.A0Q, c51802P3h2, false);
        AbstractC53851QhI.A03(AbstractC53883Qhv.A0M, c51802P3h2, false);
        C53393QFe c53393QFe2 = AbstractC53883Qhv.A02;
        HashMap mapA0w = this.A0I.A03;
        if (mapA0w == null) {
            mapA0w = AnonymousClass001.A0w();
        }
        AbstractC53851QhI.A03(c53393QFe2, c51802P3h2, mapA0w);
        if (AbstractC50863Ofy.A13(QYE.A1A, this.A0G).contains(5L) && (interfaceC56101Rvr = this.A0D) != null && AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A0b, interfaceC56101Rvr)) {
            AbstractC53851QhI.A03(AbstractC53883Qhv.A0w, this.A0C, 5L);
        }
        this.A0C.A00();
    }

    @Override // p000X.InterfaceC56033Ruf
    public void A5r(InterfaceC55690Rmr interfaceC55690Rmr) {
        this.A0X.A01(interfaceC55690Rmr);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void A6D(InterfaceC55806Rq0 interfaceC55806Rq0) {
        if (this.A0n == null) {
            this.A0n = new QP5();
            this.A0V.A0Q = this.A0n;
        }
        this.A0n.A00.add(interfaceC55806Rq0);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void A74(InterfaceC55692Rmt interfaceC55692Rmt) {
        if (interfaceC55692Rmt == null) {
            throw AnonymousClass001.A0L("Cannot add null OnPreviewFrameListener.");
        }
        InterfaceC56094Rvj interfaceC56094Rvj = this.A0E;
        if (interfaceC56094Rvj != null) {
            boolean zA09 = A09(this);
            boolean zA6R = interfaceC56094Rvj.A6R(interfaceC55692Rmt);
            if (!zA09 && zA6R && interfaceC56094Rvj.Bbc()) {
                this.A0b.A07("restart_preview_to_resume_cpu_frames", new RYD(this, 14));
            }
        }
    }

    @Override // p000X.InterfaceC56033Ruf
    public void A75(InterfaceC55693Rmu interfaceC55693Rmu) {
        if (interfaceC55693Rmu == null) {
            throw AnonymousClass001.A0L("Cannot add null OnPreviewStartedListener.");
        }
        this.A0V.A0E.A01(interfaceC55693Rmu);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void A76(QMc qMc) {
        if (qMc == null) {
            throw AnonymousClass001.A0L("Cannot add null OnPreviewStoppedListener.");
        }
        this.A0V.A0F.A01(qMc);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void A7z(InterfaceC55694Rmv interfaceC55694Rmv) {
        C54040Qmo c54040Qmo = this.A0A;
        if (c54040Qmo != null) {
            c54040Qmo.A0F.A01(interfaceC55694Rmv);
        }
    }

    @Override // p000X.InterfaceC56033Ruf
    public int ADD(int i, int i2) {
        return this.A0T.A05(i, this.A04, i2);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void AHl(C53995QlD c53995QlD, QQJ qqj, InterfaceC56101Rvr interfaceC56101Rvr, QPx qPx, String str, int i, int i2) {
        AbstractC54007Qlg.A00 = 9;
        AbstractC54007Qlg.A00(9, 0, null);
        this.A0b.A00(qqj, "connect", new RY4(this, interfaceC56101Rvr, qPx, i, i2, 1));
        AbstractC54007Qlg.A00(10, 0, null);
    }

    @Override // p000X.InterfaceC56033Ruf
    public boolean AOd(QQJ qqj) {
        AbstractC54007Qlg.A00(23, 0, null);
        UUID uuid = this.A0a.A04;
        C54055QnF c54055QnF = this.A0V;
        c54055QnF.A0E.A00();
        c54055QnF.A0F.A00();
        InterfaceC56094Rvj interfaceC56094Rvj = this.A0E;
        this.A0E = null;
        if (interfaceC56094Rvj != null) {
            interfaceC56094Rvj.AFc();
        }
        this.A0Y.A00();
        this.A0Z.A00();
        C54040Qmo c54040Qmo = this.A0A;
        if (c54040Qmo != null) {
            c54040Qmo.A0F.A00();
        }
        this.A0r = false;
        C53786QbC c53786QbC = this.A0b;
        c53786QbC.A00(qqj, "disconnect", new CallableC51116OkM(uuid, this, 11));
        c53786QbC.A07("disconnect_guard", new OH1(2));
        return true;
    }

    @Override // p000X.InterfaceC56033Ruf
    public void AV9(int i, int i2) {
        Rect rect = new Rect(i, i2, i, i2);
        int i3 = -this.A0O;
        rect.inset(i3, i3);
        this.A0b.A00(new C51795P3a(this, 14), "focus", new CallableC51116OkM(rect, this, 10));
    }

    @Override // p000X.InterfaceC56033Ruf
    public int Ada() {
        return this.A00;
    }

    @Override // p000X.InterfaceC56033Ruf
    public QYE Ae1() {
        QYE qye;
        if (!isConnected() || (qye = this.A0G) == null) {
            throw new C55179Rbs("Cannot get camera capabilities");
        }
        return qye;
    }

    @Override // p000X.InterfaceC56033Ruf
    public int BD3() {
        return this.A04;
    }

    @Override // p000X.InterfaceC56033Ruf
    public AbstractC53883Qhv BDS() {
        C51801P3g c51801P3g;
        if (!isConnected() || (c51801P3g = this.A0B) == null) {
            throw new C55179Rbs("Cannot get camera settings");
        }
        return c51801P3g;
    }

    @Override // p000X.InterfaceC56033Ruf
    public int BPa() {
        C54040Qmo c54040Qmo = this.A0A;
        if (c54040Qmo == null) {
            return -1;
        }
        return c54040Qmo.A06();
    }

    @Override // p000X.InterfaceC56033Ruf
    public void BTq(Matrix matrix, int i, int i2, int i3) {
        RectF rectF = new RectF(0.0f, 0.0f, i, i2);
        matrix.mapRect(rectF);
        Rect rect = this.A07;
        if (rect == null) {
            rect = (Rect) QUT.A00(this.A0P, this.A0T.A07(i3)).get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        }
        RectF rectF2 = new RectF(rect);
        int iA00 = A00();
        if (iA00 == 90 || iA00 == 270) {
            C06D.A02(rect);
            rectF2.set(rect.left, rect.top, rect.bottom, rect.right);
        }
        Matrix matrixA0T = AbstractC36435HSq.A0T();
        matrixA0T.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        matrixA0T.postScale(this.A00 == 1 ? -1.0f : 1.0f, 1.0f, rectF2.width() / 2.0f, 0.0f);
        int iAbs = Math.abs(iA00 / 90);
        Matrix matrixA0T2 = AbstractC36435HSq.A0T();
        for (int i4 = 0; i4 < iAbs; i4++) {
            Matrix matrixA0T3 = AbstractC36435HSq.A0T();
            float fWidth = rectF2.width() / 2.0f;
            matrixA0T3.setRotate(-90.0f, fWidth, fWidth);
            matrixA0T3.mapRect(rectF2);
            matrixA0T2.postConcat(matrixA0T3);
        }
        matrixA0T.postConcat(matrixA0T2);
        this.A06 = matrixA0T;
    }

    @Override // p000X.InterfaceC56033Ruf
    public boolean BXi() {
        return !this.A0U.A0D;
    }

    @Override // p000X.InterfaceC56033Ruf
    public boolean BaH() {
        return !this.A0V.A0S;
    }

    @Override // p000X.InterfaceC56033Ruf
    public boolean BaU() {
        return this.A0W.A0D;
    }

    @Override // p000X.InterfaceC56033Ruf
    public boolean Bbh() {
        C52535Pp2[] c52535Pp2Arr;
        int length;
        try {
            Qm7 qm7 = this.A0T;
            if (Qm7.A04(qm7)) {
                length = Qm7.A06;
            } else {
                if (qm7.A05 != null) {
                    c52535Pp2Arr = qm7.A05;
                } else {
                    qm7.A03.A06("Number of cameras must be loaded on background thread.");
                    Qm7.A02(qm7);
                    c52535Pp2Arr = qm7.A05;
                    C06D.A02(c52535Pp2Arr);
                }
                length = c52535Pp2Arr.length;
            }
        } catch (Exception unused) {
        }
        return length > 1;
    }

    @Override // p000X.InterfaceC56033Ruf
    public void Bek(QQJ qqj, boolean z, boolean z2) {
        this.A0b.A00(qqj, "lock_camera_values", new CallableC55031RXt(this, 1, z2, z));
    }

    @Override // p000X.InterfaceC56033Ruf
    public boolean Bi6(float[] fArr) {
        Matrix matrix = this.A06;
        if (matrix == null) {
            return false;
        }
        matrix.mapPoints(fArr);
        return true;
    }

    @Override // p000X.InterfaceC56033Ruf
    public void BkU(QQJ qqj, C52802Ptd c52802Ptd) {
        this.A0b.A00(qqj, "modify_settings_on_background_thread", new CallableC51116OkM(c52802Ptd, this, 12));
    }

    @Override // p000X.InterfaceC56033Ruf
    public void Blw() {
    }

    @Override // p000X.InterfaceC56033Ruf
    public void CIj(int i) {
        if (this.A0N) {
            return;
        }
        this.A0k = i;
        InterfaceC56020RuQ interfaceC56020RuQ = this.A0o;
        if (interfaceC56020RuQ != null) {
            interfaceC56020RuQ.C0S(this.A0k);
        }
    }

    @Override // p000X.InterfaceC56033Ruf
    public void CfI(QQJ qqj, String str, int i) {
        this.A0b.A00(qqj, AbstractC76793hO.A00(82), new CallableC55027RXp(i, 7, this));
    }

    @Override // p000X.InterfaceC56033Ruf
    public void Cfg(QQJ qqj, String str, int i) {
        this.A0b.A00(qqj, AbstractC10760Rg.A0Z("open_concurrent_camera_", i == 0 ? "back" : "front"), new CallableC55027RXp(i, 10, this));
    }

    @Override // p000X.InterfaceC56033Ruf
    public void Cgm(QQJ qqj) {
    }

    @Override // p000X.InterfaceC56033Ruf
    public void ClZ(View view, String str) {
        if (this.A0n != null) {
            QP5 qp5 = this.A0n;
            if (view == null || qp5.A00.isEmpty()) {
                return;
            }
            C53958Qju.A00(new RR9(view, qp5));
        }
    }

    @Override // p000X.InterfaceC56033Ruf
    public void Coe(InterfaceC55690Rmr interfaceC55690Rmr) {
        this.A0X.A02(interfaceC55690Rmr);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void Coo(InterfaceC55806Rq0 interfaceC55806Rq0) {
        if (this.A0n != null) {
            this.A0n.A00.remove(interfaceC55806Rq0);
            if (AbstractC50863Ofy.A1T(this.A0n.A00)) {
                return;
            }
            this.A0n = null;
            this.A0V.A0Q = null;
        }
    }

    @Override // p000X.InterfaceC56033Ruf
    public void CpF(InterfaceC55692Rmt interfaceC55692Rmt) {
        InterfaceC56094Rvj interfaceC56094Rvj = this.A0E;
        if (interfaceC55692Rmt == null || interfaceC56094Rvj == null || !interfaceC56094Rvj.Coz(interfaceC55692Rmt) || A09(this) || !interfaceC56094Rvj.Bbc()) {
            return;
        }
        synchronized (this.A0c) {
            FutureTask futureTask = this.A0K;
            if (futureTask != null) {
                this.A0b.A08(futureTask);
            }
            this.A0K = this.A0b.A02("restart_preview_if_to_stop_cpu_frames", this.A0d, 200L);
        }
    }

    @Override // p000X.InterfaceC56033Ruf
    public void CpG(InterfaceC55693Rmu interfaceC55693Rmu) {
        this.A0V.A0E.A02(interfaceC55693Rmu);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void Cx1() {
        AbstractC13400bm.A01(this.A0b.A04.getThreadId(), -4, -1299587785);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void CzB(InterfaceC22015AeD interfaceC22015AeD) {
        this.A0U.A02 = interfaceC22015AeD;
    }

    @Override // p000X.InterfaceC56033Ruf
    public void Czc() {
        AbstractC13400bm.A01(this.A0b.A05.getThreadId(), -1, -51498215);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0014  */
    @Override // p000X.InterfaceC56033Ruf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Czf(boolean z) {
        boolean z2;
        QYE qye;
        if (z && (qye = this.A0G) != null && AbstractC50864Ofz.A1a(QYE.A0P, qye)) {
            z2 = true;
            if (this.A0q) {
            }
        } else {
            z2 = false;
        }
        if (this.A0V.A0R == z2 || this.A0p) {
            return;
        }
        this.A0p = true;
        this.A0b.A07("recreate_camera_session_hdr", new CallableC55025RXn(this, z2));
    }

    @Override // p000X.InterfaceC56033Ruf
    public void D1F(boolean z) {
        this.A0N = z;
        if (z) {
            this.A0k = 0;
            InterfaceC56020RuQ interfaceC56020RuQ = this.A0o;
            if (interfaceC56020RuQ != null) {
                interfaceC56020RuQ.C0S(this.A0k);
            }
        }
    }

    @Override // p000X.InterfaceC56033Ruf
    public void D25(InterfaceC55691Rms interfaceC55691Rms) {
        this.A0a.A04(interfaceC55691Rms);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void D3O(QQJ qqj, int i) {
        this.A03 = i;
        this.A0b.A00(qqj, "set_rotation", new RYD(this, 13));
    }

    @Override // p000X.InterfaceC56033Ruf
    public void D70(QQJ qqj, int i) {
        this.A0b.A00(qqj, "set_zoom_level", new CallableC55027RXp(i, 9, this));
    }

    @Override // p000X.InterfaceC56033Ruf
    public void D71(float f) {
        this.A0b.A07("set_zoom_percent", new RYB(this, f, 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x001b  */
    @Override // p000X.InterfaceC56033Ruf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean D7A(Matrix matrix, int i, int i2, int i3, int i4, boolean z) {
        float f;
        float f2;
        float f3;
        if (matrix == null) {
            throw new C55160RbY("View transform matrix must be instantiated by the client.");
        }
        if (this.A0H == null) {
            throw AnonymousClass001.A0P("Camera params need to be configured before invoking setupViewTransformMatrix()");
        }
        matrix.reset();
        RectF rectF = new RectF(0.0f, 0.0f, i, i2);
        int i5 = this.A04;
        if (i5 != 0) {
            f = i4;
            f2 = i3;
            if (i5 == 180) {
                f = i3;
                f2 = i4;
            }
        }
        RectF rectF2 = new RectF(0.0f, 0.0f, f, f2);
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        if (!rectF.equals(rectF2)) {
            rectF2.offset(fCenterX - rectF2.centerX(), fCenterY - rectF2.centerY());
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
            float fMax = Math.max(i, i2) / Math.max(i3, i4);
            float fMin = Math.min(i, i2) / Math.min(i3, i4);
            float fMax2 = z ? Math.max(fMax, fMin) : Math.min(fMax, fMin);
            matrix.postScale(fMax2, fMax2, fCenterX, fCenterY);
        }
        int i6 = this.A03;
        if (i6 != 1 && i6 != 3) {
            if (i6 == 2) {
                f3 = 180.0f;
            }
            return true;
        }
        f3 = (i6 - 2) * 90;
        matrix.postRotate(f3, fCenterX, fCenterY);
        return true;
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DBC(float f) {
        this.A0b.A00(null, "smooth_zoom_to", new RYB(this, f, 2));
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DBa(QQJ qqj, int i, int i2) {
        Rect rect = new Rect(i, i2, i, i2);
        int i3 = -this.A0O;
        rect.inset(i3, i3);
        this.A0b.A00(qqj, "spot_meter", new CallableC51116OkM(rect, this, 9));
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DCx(QQJ qqj, QN5 qn5) {
        QRJ qrj;
        int i;
        int i2;
        int i3;
        InterfaceC56020RuQ interfaceC56020RuQ;
        OYO oyo;
        CaptureRequest.Builder builder;
        boolean zA09;
        C54482R7p c54482R7p;
        File file = (File) qn5.A00(QN5.A02);
        String absolutePath = (String) qn5.A00(QN5.A04);
        FileDescriptor fileDescriptor = (FileDescriptor) qn5.A00(QN5.A03);
        boolean zEquals = Boolean.TRUE.equals(qn5.A00(QN5.A05));
        if (file != null || absolutePath != null) {
            qrj = this.A0W;
            if (file != null) {
                absolutePath = file.getAbsolutePath();
            }
            i = this.A00;
            i2 = this.A04;
            i3 = this.A0k;
            interfaceC56020RuQ = this.A0o;
            oyo = this.A0f;
            builder = this.A08;
            zA09 = A09(this);
            c54482R7p = this.A0m;
            fileDescriptor = null;
        } else {
            if (fileDescriptor == null) {
                throw AnonymousClass001.A0L("Cannot start recording video, both filePath and fileDescriptor cannot be null, one must contain a valid value");
            }
            qrj = this.A0W;
            i = this.A00;
            i2 = this.A04;
            i3 = this.A0k;
            interfaceC56020RuQ = this.A0o;
            oyo = this.A0f;
            builder = this.A08;
            zA09 = A09(this);
            c54482R7p = this.A0m;
            absolutePath = null;
        }
        qrj.A02(builder, qqj, oyo, c54482R7p, interfaceC56020RuQ, fileDescriptor, absolutePath, i, i2, i3, zEquals, zA09);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DCy(QQJ qqj, File file) {
        QRJ qrj = this.A0W;
        String absolutePath = file.getAbsolutePath();
        int i = this.A00;
        int i2 = this.A04;
        int i3 = this.A0k;
        InterfaceC56020RuQ interfaceC56020RuQ = this.A0o;
        OYO oyo = this.A0f;
        qrj.A02(this.A08, qqj, oyo, this.A0m, interfaceC56020RuQ, null, absolutePath, i, i2, i3, false, A09(this));
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DCz(QQJ qqj, FileDescriptor fileDescriptor) {
        QRJ qrj = this.A0W;
        int i = this.A00;
        int i2 = this.A04;
        int i3 = this.A0k;
        InterfaceC56020RuQ interfaceC56020RuQ = this.A0o;
        OYO oyo = this.A0f;
        qrj.A02(this.A08, qqj, oyo, this.A0m, interfaceC56020RuQ, fileDescriptor, null, i, i2, i3, false, A09(this));
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DD0(QQJ qqj, String str) {
        QRJ qrj = this.A0W;
        int i = this.A00;
        int i2 = this.A04;
        int i3 = this.A0k;
        InterfaceC56020RuQ interfaceC56020RuQ = this.A0o;
        OYO oyo = this.A0f;
        qrj.A02(this.A08, qqj, oyo, this.A0m, interfaceC56020RuQ, null, str, i, i2, i3, false, A09(this));
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DDS(QQJ qqj, boolean z) {
        QRJ qrj = this.A0W;
        CaptureRequest.Builder builder = this.A08;
        boolean zA09 = A09(this);
        C54482R7p c54482R7p = this.A0m;
        if (!qrj.A0D) {
            qqj.A03(AnonymousClass001.A0P("Not recording video."));
        } else {
            qrj.A08.A00(qqj, "stop_video_capture", new RY3(builder, qrj, c54482R7p, SystemClock.elapsedRealtime(), z, zA09));
        }
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DEQ(QQJ qqj) {
        int i = this.A00;
        if (AbstractC54007Qlg.A00 != 9) {
            AbstractC54007Qlg.A00 = 14;
        }
        AbstractC54007Qlg.A00(14, i, null);
        this.A0b.A00(qqj, "switch_camera", new RYD(this, 16));
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DEf(InterfaceC55914RsG interfaceC55914RsG, C53719QZa c53719QZa) {
        C51801P3g c51801P3g = this.A0B;
        if (c51801P3g != null) {
            C53393QFe c53393QFe = AbstractC53883Qhv.A0f;
            Number number = (Number) c51801P3g.A05(c53393QFe);
            if (number != null && number.intValue() == 2) {
                C53735QZy c53735QZy = new C53735QZy();
                C53735QZy.A00(c53393QFe, c53735QZy, 1);
                BkU(new P3V(1, interfaceC55914RsG, c53719QZa, this), c53735QZy.A01());
                return;
            }
        }
        A0A(interfaceC55914RsG, c53719QZa);
    }

    @Override // p000X.InterfaceC56033Ruf
    public void DGc(QQJ qqj, boolean z, boolean z2) {
        this.A0b.A00(qqj, "unlock_camera_values", new CallableC55031RXt(this, 2, z2, z));
    }

    @Override // p000X.InterfaceC56033Ruf
    public boolean DLP(C53995QlD c53995QlD, String str, int i) {
        if (c53995QlD != null) {
            AbstractC54007Qlg.A01.A01(c53995QlD);
        }
        AbstractC54007Qlg.A00(5, 0, null);
        FutureTask futureTask = this.A0J;
        if (futureTask != null) {
            this.A0b.A08(futureTask);
        }
        this.A0b.A00(new P3T(c53995QlD, this, 5), "warm_camera", new CallableC55027RXp(i, 8, this));
        return true;
    }

    @Override // p000X.InterfaceC56033Ruf
    public boolean isConnected() {
        if (this.A0l != null) {
            return this.A0s || this.A0t;
        }
        return false;
    }
}
