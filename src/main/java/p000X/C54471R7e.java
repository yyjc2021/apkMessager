package p000X;

import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import android.media.ImageReader;
import android.os.Handler;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import redex.C$StoreFenceHelper;

/* renamed from: X.R7e, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54471R7e implements InterfaceC55953Rt9 {
    public static final Q6I A0E = new Object() { // from class: X.Q6I
    };
    public CameraDevice A00;
    public C52888PvA A01;
    public C54055QnF A02;
    public C54040Qmo A03;
    public C51801P3g A04;
    public InterfaceC56101Rvr A05;
    public C52595Pq2 A06;
    public QYE A07;
    public QRJ A08;
    public final C52849PuT A09;
    public final Q6I A0A;
    public final C53768Qag A0B;
    public final C53786QbC A0C;
    public volatile boolean A0D;

    public C54471R7e(C53768Qag c53768Qag, C53786QbC c53786QbC) {
        Q6I q6i = A0E;
        this.A0C = c53786QbC;
        this.A0B = c53768Qag;
        C52849PuT c52849PuT = new C52849PuT();
        c52849PuT.A00 = c53786QbC;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A09 = c52849PuT;
        this.A0A = q6i;
    }

    public void A00(final InterfaceC55914RsG interfaceC55914RsG, final Exception exc) {
        this.A0C.A05(new Runnable() { // from class: X.RR7
            public static final String __redex_internal_original_name = "DefaultPhotoCaptureController$$ExternalSyntheticLambda3";

            @Override // java.lang.Runnable
            public final void run() {
                interfaceC55914RsG.C3K(exc);
            }
        }, this.A0B.A04);
    }

    @Override // p000X.InterfaceC55953Rt9
    public Surface B5b() {
        ImageReader imageReader;
        this.A09.A00("Cannot get picture ImageReader, not prepared");
        C52595Pq2 c52595Pq2 = this.A06;
        if (c52595Pq2 == null || (imageReader = c52595Pq2.A02) == null) {
            return null;
        }
        return imageReader.getSurface();
    }

    @Override // p000X.InterfaceC55953Rt9
    public boolean Bbk() {
        return this.A0D;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c2  */
    @Override // p000X.InterfaceC55953Rt9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cia(CameraDevice cameraDevice, C52888PvA c52888PvA, C54055QnF c54055QnF, QRJ qrj, C54040Qmo c54040Qmo, C51801P3g c51801P3g, InterfaceC56101Rvr interfaceC56101Rvr, QYE qye, InterfaceC56020RuQ interfaceC56020RuQ) {
        QYE qye2;
        C53392QFd c53392QFd;
        List listA13;
        Object objA0p;
        C53992Qki c53992Qki;
        C51801P3g c51801P3g2;
        C53393QFe c53393QFe;
        C52849PuT c52849PuT = this.A09;
        c52849PuT.A01("Can prepare only on the Optic thread");
        this.A00 = cameraDevice;
        this.A07 = qye;
        this.A04 = c51801P3g;
        this.A08 = qrj;
        this.A03 = c54040Qmo;
        this.A02 = c54055QnF;
        this.A01 = c52888PvA;
        this.A05 = interfaceC56101Rvr;
        if (interfaceC56020RuQ != null) {
            this.A06 = interfaceC56020RuQ.B5S();
        }
        if (interfaceC56101Rvr == null || !AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A05, interfaceC56101Rvr)) {
            C52595Pq2 c52595Pq2 = this.A06;
            if (c52595Pq2 == null) {
                C51801P3g c51801P3g3 = this.A04;
                if (c51801P3g3 != null) {
                    C53393QFe c53393QFe2 = AbstractC53883Qhv.A0j;
                    int iA01 = c51801P3g3.A05(c53393QFe2) != null ? AnonymousClass001.A01(this.A04.A05(c53393QFe2)) : 256;
                    c52595Pq2 = new C52595Pq2();
                    c52595Pq2.A01 = new C54121Qpi(c52595Pq2, 0);
                    c52595Pq2.A00 = iA01;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A06 = c52595Pq2;
                }
            }
            int i = c52595Pq2.A00;
            if (i == 32) {
                qye2 = this.A07;
                if (qye2 != null) {
                    c53392QFd = QYE.A18;
                    listA13 = AbstractC50863Ofy.A13(c53392QFd, qye2);
                    if (listA13 != null) {
                        objA0p = C18N.A0p(listA13);
                        c53992Qki = (C53992Qki) objA0p;
                        if (c53992Qki != null) {
                        }
                    }
                }
                throw new C55160RbY("Invalid picture size");
            }
            if (i == 35) {
                c51801P3g2 = this.A04;
                if (c51801P3g2 != null) {
                    c53393QFe = AbstractC53883Qhv.A11;
                    objA0p = c51801P3g2.A05(c53393QFe);
                }
                throw new C55160RbY("Invalid picture size");
            }
            if (i == 37) {
                qye2 = this.A07;
                if (qye2 != null) {
                    c53392QFd = QYE.A17;
                    listA13 = AbstractC50863Ofy.A13(c53392QFd, qye2);
                    if (listA13 != null && !listA13.isEmpty()) {
                        objA0p = C18N.A0p(listA13);
                    }
                }
            } else if ((i == 256 || i == 4101) && (c51801P3g2 = this.A04) != null) {
                c53393QFe = AbstractC53883Qhv.A0l;
                objA0p = c51801P3g2.A05(c53393QFe);
            }
            throw new C55160RbY("Invalid picture size");
            c53992Qki = (C53992Qki) objA0p;
            if (c53992Qki != null) {
                C52595Pq2 c52595Pq22 = this.A06;
                c52595Pq22.A02 = ImageReader.newInstance(c53992Qki.A02, c53992Qki.A01, c52595Pq22.A00, 1);
            }
            throw new C55160RbY("Invalid picture size");
        }
        this.A06 = null;
        c52849PuT.A02(true, "Failed to prepare PhotoCaptureController.");
    }

    @Override // p000X.InterfaceC55953Rt9
    public void D5B() {
        this.A0D = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    @Override // p000X.InterfaceC55953Rt9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DEg(final CameraManager cameraManager, final CaptureRequest.Builder builder, final C54482R7p c54482R7p, final InterfaceC56056Rv4 interfaceC56056Rv4, final InterfaceC55914RsG interfaceC55914RsG, final C53719QZa c53719QZa, final Integer num, final int i, final int i2, final int i3, final boolean z) {
        boolean z2;
        C54055QnF c54055QnF = this.A02;
        if (c54055QnF != null) {
            z2 = c54055QnF.A0S;
        }
        InterfaceC56101Rvr interfaceC56101Rvr = this.A05;
        if (interfaceC56101Rvr != null) {
            z2 = z2 || AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A0E, interfaceC56101Rvr);
        }
        if (this.A00 == null || !z2) {
            A00(interfaceC55914RsG, new C55160RbY("Camera not ready to take photo."));
            return;
        }
        if (this.A0D) {
            A00(interfaceC55914RsG, new C55160RbY("Cannot take photo, another capture in progress."));
            return;
        }
        QRJ qrj = this.A08;
        C06D.A02(qrj);
        if (qrj.A0D) {
            A00(interfaceC55914RsG, new C55160RbY("Cannot take photo, video recording in progress."));
            return;
        }
        C51801P3g c51801P3g = this.A04;
        C06D.A02(c51801P3g);
        int iA0D = AbstractC50865Og0.A0D(AbstractC53883Qhv.A0i, c51801P3g);
        AbstractC54007Qlg.A00 = 19;
        AbstractC54007Qlg.A00(19, iA0D, null);
        this.A0D = true;
        C52888PvA c52888PvA = this.A01;
        C06D.A02(c52888PvA);
        c52888PvA.A00();
        this.A0C.A00(new P3T(interfaceC55914RsG, this, 6), "take_photo", new Callable() { // from class: X.RYC
            public static void A00(CaptureRequest.Builder builder2, C54471R7e c54471R7e) {
                C54040Qmo c54040Qmo = c54471R7e.A03;
                float fA01 = C54040Qmo.A01(c54040Qmo, c54040Qmo.A05()) * 100.0f;
                C54040Qmo c54040Qmo2 = c54471R7e.A03;
                Rect rect = c54040Qmo2.A04;
                MeteringRectangle[] meteringRectangleArrA04 = C54040Qmo.A04(c54040Qmo2, c54040Qmo2.A0D);
                C54040Qmo c54040Qmo3 = c54471R7e.A03;
                C54055QnF.A01(rect, builder2, c54471R7e.A07, meteringRectangleArrA04, C54040Qmo.A04(c54040Qmo3, c54040Qmo3.A0C), fA01);
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x005d  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x00a2 A[PHI: r17
              0x00a2: PHI (r17v1 boolean) = (r17v0 boolean), (r17v5 boolean) binds: [B:21:0x009a, B:23:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:51:0x0121  */
            /* JADX WARN: Removed duplicated region for block: B:6:0x004d  */
            /* JADX WARN: Removed duplicated region for block: B:82:0x0245  */
            /* JADX WARN: Removed duplicated region for block: B:94:0x026a  */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object call() throws CameraAccessException {
                boolean z3;
                boolean z4;
                C54055QnF c54055QnF2;
                CameraDevice cameraDevice;
                C54055QnF c54055QnF3;
                InterfaceC55937Rso interfaceC55937Rso;
                C54471R7e c54471R7e = this;
                C53719QZa c53719QZa2 = c53719QZa;
                CameraManager cameraManager2 = cameraManager;
                int i4 = i;
                int i5 = i2;
                int i6 = i3;
                Integer num2 = num;
                CaptureRequest.Builder builder2 = builder;
                InterfaceC56056Rv4 interfaceC56056Rv42 = interfaceC56056Rv4;
                boolean z5 = z;
                C54482R7p c54482R7p2 = c54482R7p;
                final InterfaceC55914RsG interfaceC55914RsG2 = interfaceC55914RsG;
                C51801P3g c51801P3g2 = c54471R7e.A04;
                C06D.A02(c51801P3g2);
                AbstractC54007Qlg.A00(20, AbstractC50865Og0.A0D(AbstractC53883Qhv.A0i, c51801P3g2), null);
                C52849PuT c52849PuT = c54471R7e.A09;
                c52849PuT.A00("Cannot capture photo, not prepared");
                C54055QnF c54055QnF4 = c54471R7e.A02;
                boolean z6 = false;
                if (c54055QnF4 != null) {
                    z3 = c54055QnF4.A0S;
                }
                InterfaceC56101Rvr interfaceC56101Rvr2 = c54471R7e.A05;
                if (interfaceC56101Rvr2 != null) {
                    if (!z3) {
                        z3 = false;
                        if (AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A0E, interfaceC56101Rvr2)) {
                            z3 = true;
                        }
                    }
                }
                if (c54471R7e.A02 == null || !z3) {
                    c54471R7e.A0D = false;
                    throw AnonymousClass001.A0P("Preview closed while processing capture request.");
                }
                C53786QbC c53786QbC = c54471R7e.A0C;
                C53768Qag c53768Qag = c54471R7e.A0B;
                c53786QbC.A05(new RN3(interfaceC55914RsG2), c53768Qag.A04);
                C52849PuT c52849PuT2 = c54471R7e.A02.A06;
                c52849PuT2.A01("Can only check if the prepared on the Optic thread");
                if (c52849PuT2.A01 && z5) {
                    c54471R7e.A02.A0A(false);
                    c54471R7e.A02.A07();
                }
                int iA0D2 = AbstractC50865Og0.A0D(AbstractC53883Qhv.A0B, c54471R7e.A04);
                boolean z7 = true;
                if (iA0D2 != 2) {
                    z7 = false;
                    z4 = iA0D2 == 1;
                }
                int iA0D3 = AbstractC50865Og0.A0D(AbstractC53883Qhv.A0E, c54471R7e.A04);
                int iA0D4 = AbstractC50865Og0.A0D(AbstractC53883Qhv.A0f, c54471R7e.A04);
                boolean zA1P = AnonymousClass001.A1P(iA0D3, 1);
                if (z7) {
                    C52888PvA c52888PvA2 = c54471R7e.A01;
                    C06D.A02(c52888PvA2);
                    InterfaceC55937Rso interfaceC55937Rso2 = c54471R7e.A02.A0B;
                    c52888PvA2.A04.A01("Method lockFocusForCapture() must run on the Optic Background Thread.");
                    if (c54482R7p2 == null) {
                        throw new C55160RbY("Preview closed while processing capture request.");
                    }
                    QIN qin = c54482R7p2.A07;
                    QIN.A00(qin);
                    qin.A00 = 4;
                    c54482R7p2.A0D.A02(300L);
                    c52888PvA2.A09.A04("lock_focus_for_capture_on_camera_handler_thread", new OHE(6, c52888PvA2, c54482R7p2, builder2, interfaceC55937Rso2));
                    Integer num3 = c54482R7p2.A0G;
                    if (num3 != null && num3.intValue() == 2) {
                        z6 = true;
                    }
                } else if (zA1P) {
                    C52888PvA c52888PvA3 = c54471R7e.A01;
                    C06D.A02(c52888PvA3);
                    if (!c52888PvA3.A0C) {
                    }
                }
                if (iA0D4 == 1 || (i4 != 1 ? z4 || (z7 && !z6) : z4)) {
                    c52849PuT.A00("Cannot run precapture sequence, not prepared");
                    if (builder2 == null || c54471R7e.A04 == null || c54471R7e.A07 == null || (c54055QnF2 = c54471R7e.A02) == null || c54471R7e.A03 == null) {
                        throw AnonymousClass001.A0P("Preview closed while processing capture request.");
                    }
                    c54055QnF2.A06.A00("Cannot get camera operations callback.");
                    C54482R7p c54482R7p3 = c54055QnF2.A09;
                    AbstractC53614QSz.A01(builder2, c54471R7e.A04, c54471R7e.A07, 0);
                    if (AbstractC50865Og0.A0D(AbstractC53883Qhv.A09, c54471R7e.A04) != 0) {
                        AbstractC53614QSz.A01(builder2, c54471R7e.A04, c54471R7e.A07, 1);
                    }
                    if (c54471R7e.A03.A06() == 0) {
                        C54040Qmo c54040Qmo = c54471R7e.A03;
                        if (C54040Qmo.A01(c54040Qmo, c54040Qmo.A05()) * 100.0f != 100.0f) {
                            A00(builder2, c54471R7e);
                        }
                        C06D.A02(c54482R7p3);
                        QIN qin2 = c54482R7p3.A07;
                        QIN.A00(qin2);
                        qin2.A00 = 8;
                        c54482R7p3.A0D.A02(3000L);
                        c53786QbC.A04("run_precapture_sequence_on_camera_handler_thread", new CallableC55032RXu(3, builder2, c54471R7e, c54482R7p3));
                    }
                }
                c52849PuT.A00("Cannot capture still picture, not prepared");
                if (c54471R7e.A00 == null || c54471R7e.A04 == null) {
                    c54471R7e.A0D = false;
                    throw new C55160RbY("Camera must be opened to capture still picture.");
                }
                C52595Pq2 c52595Pq2 = c54471R7e.A06;
                Surface surfaceB5b = c54471R7e.B5b();
                if (c52595Pq2 == null || surfaceB5b == null) {
                    c54471R7e.A0D = false;
                    throw AnonymousClass001.A0P("ImageReader not setup before taking picture.");
                }
                Boolean bool = Boolean.TRUE;
                boolean zEquals = bool.equals(c53719QZa2.A00(C53719QZa.A05));
                boolean zEquals2 = bool.equals(c53719QZa2.A00(C53719QZa.A09));
                ArrayList arrayListA15 = ECG.A15(surfaceB5b);
                c52849PuT.A00("Cannot create still capture builder, not prepared");
                if (builder2 == null || (cameraDevice = c54471R7e.A00) == null || c54471R7e.A03 == null || c54471R7e.A04 == null || c54471R7e.A02 == null || c54471R7e.A07 == null) {
                    throw AnonymousClass001.A0P("Trying to create capture settings after camera closed.");
                }
                CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(2);
                builderCreateCaptureRequest.set(CaptureRequest.CONTROL_CAPTURE_INTENT, 2);
                CaptureRequest.Key key = CaptureRequest.CONTROL_MODE;
                builderCreateCaptureRequest.set(key, builder2.get(key));
                CaptureRequest.Key key2 = CaptureRequest.CONTROL_AF_MODE;
                builderCreateCaptureRequest.set(key2, builder2.get(key2));
                CaptureRequest.Key key3 = CaptureRequest.CONTROL_AF_REGIONS;
                builderCreateCaptureRequest.set(key3, builder2.get(key3));
                CaptureRequest.Key key4 = CaptureRequest.CONTROL_AE_LOCK;
                builderCreateCaptureRequest.set(key4, builder2.get(key4));
                CaptureRequest.Key key5 = CaptureRequest.CONTROL_AE_REGIONS;
                builderCreateCaptureRequest.set(key5, builder2.get(key5));
                AbstractC50863Ofy.A1F(builderCreateCaptureRequest, CaptureRequest.JPEG_ORIENTATION, i5);
                builderCreateCaptureRequest.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(num2 != null ? num2.byteValue() : (byte) 90));
                AbstractC53614QSz.A01(builderCreateCaptureRequest, c54471R7e.A04, c54471R7e.A07, 0);
                AbstractC53614QSz.A01(builderCreateCaptureRequest, c54471R7e.A04, c54471R7e.A07, 3);
                AbstractC53614QSz.A01(builderCreateCaptureRequest, c54471R7e.A04, c54471R7e.A07, 4);
                AbstractC53614QSz.A01(builderCreateCaptureRequest, c54471R7e.A04, c54471R7e.A07, 7);
                AbstractC53614QSz.A01(builderCreateCaptureRequest, c54471R7e.A04, c54471R7e.A07, 2);
                AbstractC53614QSz.A01(builderCreateCaptureRequest, c54471R7e.A04, c54471R7e.A07, 6);
                AbstractC53614QSz.A01(builderCreateCaptureRequest, c54471R7e.A04, c54471R7e.A07, 5);
                if (AbstractC50865Og0.A0D(AbstractC53883Qhv.A09, c54471R7e.A04) != 0) {
                    AbstractC53614QSz.A01(builder2, c54471R7e.A04, c54471R7e.A07, 1);
                }
                if (c54471R7e.A03.A06() == 0) {
                    C54040Qmo c54040Qmo2 = c54471R7e.A03;
                    if (C54040Qmo.A01(c54040Qmo2, c54040Qmo2.A05()) * 100.0f != 100.0f) {
                        A00(builderCreateCaptureRequest, c54471R7e);
                    }
                }
                Iterator it = arrayListA15.iterator();
                while (it.hasNext()) {
                    Surface surface = (Surface) it.next();
                    if (surface != null) {
                        builderCreateCaptureRequest.addTarget(surface);
                    }
                }
                builderCreateCaptureRequest.set(CaptureRequest.CONTROL_ENABLE_ZSL, true);
                if (AbstractC50864Ofz.A1a(QYE.A0U, c54471R7e.A07)) {
                    builderCreateCaptureRequest.set(CaptureRequest.NOISE_REDUCTION_MODE, 2);
                }
                c54471R7e.A07.A02(QYE.A0K);
                C54481R7o c54481R7o = new C54481R7o();
                c54481R7o.A07 = new C55160RbY("Uninitialized exception.");
                c54481R7o.A05 = AbstractC93734aB.A1C(null);
                c54481R7o.A03 = new QMa(c54481R7o);
                C54480R7n c54480R7n = new C54480R7n(c54481R7o);
                c54481R7o.A01 = c54480R7n;
                c54481R7o.A06 = zEquals2;
                long j = zEquals ? 20000L : 10000L;
                QQs qQs = new QQs();
                c54481R7o.A02 = qQs;
                qQs.A00 = c54480R7n;
                qQs.A02(j);
                c54481R7o.A00 = new QYS();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Handler handler = c53786QbC.A02;
                QMa qMa = c54481R7o.A03;
                if (c52595Pq2.A02 != null) {
                    c52595Pq2.A03 = qMa;
                    c52595Pq2.A02.setOnImageAvailableListener(c52595Pq2.A01, handler);
                }
                c54481R7o.A05 = AbstractC93734aB.A1C(interfaceC55914RsG2);
                C52455Pnf c52455Pnf = (C52455Pnf) c53786QbC.A04("capture_still_picture_on_camera_handler_thread", new CallableC55032RXu(2, c54481R7o, c54471R7e, builderCreateCaptureRequest));
                c54471R7e.A0D = false;
                byte[] bArr = c52455Pnf.A01;
                if (bArr == null || bArr.length == 0) {
                    AbstractC54007Qlg.A00(22, 0, AnonymousClass001.A0P("Image data was null."));
                    c54471R7e.A00(interfaceC55914RsG2, new C55160RbY("Photo capture returned empty image data."));
                } else {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
                    Rect rect = new Rect(0, 0, options.outWidth, options.outHeight);
                    Rect rect2 = (Rect) AbstractC50863Ofy.A0l(AbstractC53883Qhv.A0q, c54471R7e.A04);
                    Object objA00 = c54481R7o.A04;
                    C53729QZs c53729QZs = c54481R7o.A00.A01[((r12.A00 + 3) - 1) % 3];
                    if (c53729QZs != null && objA00 == null) {
                        objA00 = c53729QZs.A00(C53729QZs.A0K);
                    }
                    Q6N.A00(rect, rect2, i6, AbstractC53799QbV.A00(bArr));
                    C53731QZu c53731QZu = new C53731QZu(rect, rect2, 0, i4);
                    c53731QZu.A01(C53732QZv.A0h, c53719QZa2.A00(C53719QZa.A08));
                    c53731QZu.A01(C53732QZv.A0V, objA00);
                    if (c52455Pnf.A00 == 35) {
                        c53731QZu.A01(C53732QZv.A0b, null);
                    } else {
                        c53731QZu.A01(C53732QZv.A0a, bArr);
                    }
                    if (c53729QZs != null) {
                        c53731QZu.A01(C53732QZv.A0d, c53729QZs.A00(C53729QZs.A0R));
                        c53731QZu.A01(C53732QZv.A0Q, c53729QZs.A00(C53729QZs.A0F));
                        c53731QZu.A01(C53732QZv.A0X, c53729QZs.A00(C53729QZs.A0M));
                        c53731QZu.A01(C53732QZv.A0Y, c53729QZs.A00(C53729QZs.A0P));
                        c53731QZu.A01(C53732QZv.A0R, c53729QZs.A00(C53729QZs.A0G));
                        c53731QZu.A01(C53732QZv.A0U, c53729QZs.A00(C53729QZs.A0J));
                        c53731QZu.A01(C53732QZv.A0W, c53729QZs.A00(C53729QZs.A0L));
                        c53731QZu.A01(C53732QZv.A0c, c53729QZs.A00(C53729QZs.A0Q));
                    }
                    C54040Qmo c54040Qmo3 = c54471R7e.A03;
                    if (c54040Qmo3 != null) {
                        c53731QZu.A01(C53732QZv.A0i, Integer.valueOf(c54040Qmo3.A06()));
                    }
                    Number number = (Number) builderCreateCaptureRequest.get(CaptureRequest.CONTROL_SCENE_MODE);
                    c53731QZu.A01(C53732QZv.A0g, number != null ? Integer.valueOf(AbstractC54091QoY.A00(number.intValue())) : null);
                    AbstractC54007Qlg.A00(21, rect.width() * rect.height(), null);
                    final C53732QZv c53732QZv = new C53732QZv(c53731QZu);
                    c53786QbC.A05(new Runnable() { // from class: X.RR6
                        public static final String __redex_internal_original_name = "DefaultPhotoCaptureController$$ExternalSyntheticLambda2";

                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC55914RsG interfaceC55914RsG3 = interfaceC55914RsG2;
                            C53732QZv c53732QZv2 = c53732QZv;
                            interfaceC55914RsG3.CJu(c53732QZv2);
                            interfaceC55914RsG3.CaR(c53732QZv2);
                        }
                    }, c53768Qag.A04);
                }
                if (AbstractC50865Og0.A1b(C53719QZa.A07, c53719QZa2)) {
                    c52849PuT.A00("Cannot restore preview post capture, not prepared");
                    if (interfaceC56056Rv42 != null && (c54055QnF3 = c54471R7e.A02) != null && c54471R7e.A07 != null && c54471R7e.A04 != null && c54471R7e.A03 != null && (interfaceC55937Rso = c54055QnF3.A0B) != null) {
                        if (z5) {
                            c54055QnF3.A0A(true);
                        }
                        builder2.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
                        builder2.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 2);
                        AbstractC50863Ofy.A1F(builder2, CaptureRequest.FLASH_MODE, 0);
                        A00(builder2, c54471R7e);
                        CameraDevice cameraDevice2 = c54471R7e.A00;
                        C06D.A02(cameraDevice2);
                        AbstractC53614QSz.A00(cameraManager2, builder2, c54471R7e.A04, c54471R7e.A07, cameraDevice2.getId(), 0);
                        if (c54482R7p2 != null) {
                            InterfaceC55697Rmy interfaceC55697Rmy = c54471R7e.A02.A08;
                            QIN qin3 = c54482R7p2.A07;
                            QIN.A00(qin3);
                            qin3.A00 |= 1;
                            c54482R7p2.A0A = interfaceC55697Rmy;
                            c54482R7p2.A0F = true;
                            c54482R7p2.A01 = null;
                        }
                        CaptureRequest captureRequestBuild = builder2.build();
                        interfaceC55937Rso.AEL(captureRequestBuild, null);
                        interfaceC55937Rso.D46(captureRequestBuild, c54482R7p2);
                        AbstractC53614QSz.A01(builder2, c54471R7e.A04, c54471R7e.A07, 0);
                        interfaceC55937Rso.D46(builder2.build(), c54482R7p2);
                        return null;
                    }
                }
                return null;
            }
        });
    }

    @Override // p000X.InterfaceC55953Rt9
    public void release() {
        this.A09.A02(false, "Failed to release PhotoCaptureController.");
        this.A00 = null;
        this.A07 = null;
        this.A04 = null;
        this.A08 = null;
        this.A03 = null;
        this.A02 = null;
        this.A01 = null;
        this.A05 = null;
        C52595Pq2 c52595Pq2 = this.A06;
        if (c52595Pq2 != null) {
            ImageReader imageReader = c52595Pq2.A02;
            if (imageReader != null) {
                imageReader.setOnImageAvailableListener(null, null);
                c52595Pq2.A02.close();
                c52595Pq2.A02 = null;
            }
            c52595Pq2.A03 = null;
            this.A06 = null;
        }
    }
}
