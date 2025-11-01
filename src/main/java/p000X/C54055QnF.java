package p000X;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import android.os.Build;
import android.util.Range;
import android.view.Surface;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.QnF */
/* loaded from: classes10.dex */
public final class C54055QnF {
    public static final Object A0U = AnonymousClass001.A0S();
    public CameraCharacteristics A00;
    public CameraDevice A01;
    public CaptureRequest.Builder A02;
    public Surface A03;
    public Surface A04;
    public Surface A05;
    public C52849PuT A06;
    public InterfaceC55697Rmy A07;
    public InterfaceC55697Rmy A08;
    public C54482R7p A09;
    public R8P A0A;
    public InterfaceC55937Rso A0B;
    public C51801P3g A0C;
    public C51802P3h A0D;
    public C8F9 A0E;
    public C8F9 A0F;
    public InterfaceC56101Rvr A0G;
    public InterfaceC56094Rvj A0H;
    public InterfaceC56056Rv4 A0I;
    public QYE A0J;
    public C53786QbC A0K;
    public List A0L;
    public boolean A0M;
    public boolean A0N;
    public MeteringRectangle[] A0O;
    public MeteringRectangle[] A0P;
    public volatile QP5 A0Q;
    public volatile boolean A0R;
    public volatile boolean A0S;
    public volatile boolean A0T;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InterfaceC55937Rso A00(C54055QnF c54055QnF, String str, List list, boolean z) {
        boolean z2;
        boolean z3;
        c54055QnF.A06.A01("Method createCaptureSession must be called on Optic Thread");
        C51801P3g c51801P3g = c54055QnF.A0C;
        if (c51801P3g != null) {
            C53393QFe c53393QFe = AbstractC53883Qhv.A0f;
            if (c51801P3g.A05(c53393QFe) != null) {
                z2 = AnonymousClass001.A01(c54055QnF.A0C.A05(c53393QFe)) == 1;
            }
        }
        C51801P3g c51801P3g2 = c54055QnF.A0C;
        if (c51801P3g2 != null) {
            z3 = Boolean.TRUE.equals(c51801P3g2.A05(AbstractC53883Qhv.A03));
        }
        R8P r8p = c54055QnF.A0A;
        r8p.A03 = 1;
        r8p.A01.A02(0L);
        return (InterfaceC55937Rso) c54055QnF.A0K.A04(str, new CallableC55033RXv(c54055QnF, list, z2, z3, z));
    }

    public static void A01(Rect rect, CaptureRequest.Builder builder, QYE qye, MeteringRectangle[] meteringRectangleArr, MeteringRectangle[] meteringRectangleArr2, float f) {
        if (Build.VERSION.SDK_INT >= 30 && AbstractC50864Ofz.A1a(QYE.A0T, qye)) {
            builder.set(CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(f / 100.0f));
        } else if (AbstractC50864Ofz.A1a(QYE.A0k, qye)) {
            builder.set(CaptureRequest.SCALER_CROP_REGION, rect);
        }
        if (AbstractC50864Ofz.A1a(QYE.A0a, qye)) {
            builder.set(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr);
        }
        if (AbstractC50864Ofz.A1a(QYE.A0b, qye)) {
            builder.set(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(C54055QnF c54055QnF) {
        CaptureRequest.Key key;
        int iA0s;
        QYE qye = c54055QnF.A0J;
        AbstractC83773um.A00(qye, "Cannot initialize stabilization settings, preview closed.");
        CaptureRequest.Builder builder = c54055QnF.A02;
        AbstractC83773um.A00(builder, "Cannot initialize stabilization settings, preview closed.");
        C51802P3h c51802P3h = c54055QnF.A0D;
        AbstractC83773um.A00(c51802P3h, "Cannot initialize stabilization settings, preview closed.");
        if (c54055QnF.A05 != null) {
            if (AbstractC50864Ofz.A1a(QYE.A0g, qye)) {
                AbstractC50863Ofy.A1F(builder, CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 0);
                AbstractC53851QhI.A02(c51802P3h, AbstractC53883Qhv.A0Z, false);
            }
            if (AbstractC50864Ofz.A1a(QYE.A0V, qye)) {
                AbstractC50863Ofy.A1F(builder, CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 1);
                AbstractC53851QhI.A02(c51802P3h, AbstractC53883Qhv.A0X, true);
            }
            AbstractC53851QhI.A03(AbstractC53883Qhv.A0Y, c51802P3h, false);
        } else {
            if (AbstractC50864Ofz.A1a(QYE.A0V, qye)) {
                AbstractC50863Ofy.A1F(builder, CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 1);
                AbstractC53851QhI.A02(c51802P3h, AbstractC53883Qhv.A0X, true);
            }
            if (AbstractC50864Ofz.A1a(QYE.A0g, qye)) {
                AbstractC50863Ofy.A1F(builder, CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 0);
                AbstractC53851QhI.A02(c51802P3h, AbstractC53883Qhv.A0Z, false);
            }
            InterfaceC56101Rvr interfaceC56101Rvr = c54055QnF.A0G;
            if (Build.VERSION.SDK_INT >= 33) {
                boolean z = AbstractC50864Ofz.A1a(QYE.A0W, qye);
                boolean zA1a = AbstractC50864Ofz.A1a(QYE.A0X, qye);
                if (z && interfaceC56101Rvr != null && AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A08, interfaceC56101Rvr)) {
                    key = CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE;
                    iA0s = AbstractC22354AkF.A0s();
                } else {
                    if (!zA1a || interfaceC56101Rvr == null || !AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A07, interfaceC56101Rvr)) {
                        return;
                    }
                    key = CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE;
                    iA0s = 1;
                }
                builder.set(key, iA0s);
                AbstractC53851QhI.A03(AbstractC53883Qhv.A0Y, c51802P3h, true);
            }
        }
        c51802P3h.A00();
    }

    public static void A03(C54055QnF c54055QnF, String str, boolean z) {
        CaptureRequest.Builder builder;
        c54055QnF.A06.A01("Method updatePreviewView must be invoked in the Optic background thread");
        synchronized (A0U) {
            InterfaceC55937Rso interfaceC55937Rso = c54055QnF.A0B;
            if (interfaceC55937Rso != null && (builder = c54055QnF.A02) != null) {
                interfaceC55937Rso.D46(builder.build(), c54055QnF.A09);
            } else if (z) {
                if (str == null) {
                    str = "Trying to update preview view while preview is closed";
                }
                throw new C55160RbY(str);
            }
        }
    }

    private boolean A04(int i) {
        CameraCharacteristics cameraCharacteristics = this.A00;
        C06D.A02(cameraCharacteristics);
        int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr == null) {
            return false;
        }
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static boolean A05(List list, int[] iArr) {
        if (list != null && iArr != null && (iArr[0] != 0 || iArr[1] != 0)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int[] iArr2 = (int[]) it.next();
                if (iArr2[0] == iArr[0] && iArr2[1] == iArr[1]) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC55937Rso A06(InterfaceC55697Rmy interfaceC55697Rmy, boolean z, boolean z2) {
        long jA07;
        boolean z3;
        C51801P3g c51801P3g;
        this.A06.A00("Cannot start preview.");
        C54482R7p c54482R7p = this.A09;
        C06D.A02(c54482R7p);
        QIN qin = c54482R7p.A07;
        QIN.A00(qin);
        qin.A00 |= 1;
        c54482R7p.A0A = interfaceC55697Rmy;
        c54482R7p.A0F = true;
        c54482R7p.A01 = null;
        InterfaceC55937Rso interfaceC55937Rso = this.A0B;
        if (interfaceC55937Rso != null) {
            interfaceC55937Rso.close();
        }
        if (Build.VERSION.SDK_INT < 33 || (c51801P3g = this.A0C) == null) {
            jA07 = 0;
        } else {
            C53393QFe c53393QFe = AbstractC53883Qhv.A0w;
            if (c51801P3g.A05(c53393QFe) != null) {
                jA07 = AnonymousClass001.A07(AbstractC50863Ofy.A0l(c53393QFe, this.A0C));
            }
        }
        boolean z4 = this.A0R;
        if (jA07 == 0) {
            z3 = z4;
        }
        this.A06.A00("Cannot get output surfaces.");
        InterfaceC56094Rvj interfaceC56094Rvj = this.A0H;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Surface surface = this.A04;
        if (surface != null) {
            arrayListA0t.add(new C53466QIq(surface, z4 ? 1 : 0, jA07));
        }
        if (z && interfaceC56094Rvj != null && interfaceC56094Rvj.Bbc() && interfaceC56094Rvj.getSurface() != null) {
            arrayListA0t.add(new C53466QIq(this.A0H.getSurface(), 0, 0L));
        }
        Surface surface2 = this.A03;
        if (surface2 != null) {
            arrayListA0t.add(new C53466QIq(surface2, 0, 0L));
        }
        Surface surface3 = this.A05;
        if (surface3 != null) {
            arrayListA0t.add(new C53466QIq(surface3, z4 ? 1 : 0, 0L));
        }
        this.A0B = A00(this, "start_preview_on_camera_handler_thread", arrayListA0t, z3);
        A0A(z);
        A03(this, "Preview session was closed while starting preview", z2);
        this.A0S = true;
        return this.A0B;
    }

    public void A07() {
        this.A06.A00("Cannot refresh camera preview.");
        try {
            A03(this, null, false);
        } catch (Exception unused) {
        }
    }

    public void A08() {
        InterfaceC55696Rmx interfaceC55696RmxAps;
        this.A06.A00("Cannot update frame metadata collection.");
        C51801P3g c51801P3g = this.A0C;
        if (c51801P3g == null || this.A0H == null || this.A09 == null) {
            return;
        }
        boolean zA1a = AbstractC50865Og0.A1a(AbstractC53883Qhv.A0U, c51801P3g);
        C54482R7p c54482R7p = this.A09;
        if (zA1a) {
            interfaceC55696RmxAps = this.A0H.Aps();
            if (c54482R7p.A0B == null) {
                c54482R7p.A0B = new QYS();
            }
        } else {
            interfaceC55696RmxAps = null;
        }
        c54482R7p.A0K = zA1a;
        c54482R7p.A09 = interfaceC55696RmxAps;
    }

    public void A09(Surface surface, Surface surface2, QMZ qmz, boolean z, boolean z2) {
        QYE qye;
        QYE qye2;
        InterfaceC56101Rvr interfaceC56101Rvr;
        Integer numValueOf;
        Integer numValueOf2;
        C51802P3h c51802P3h;
        C53393QFe c53393QFe;
        int i;
        this.A06.A00("Cannot configure camera preview.");
        this.A04 = surface;
        this.A05 = surface2;
        this.A0M = AnonymousClass001.A1S(surface2);
        this.A0N = z;
        CameraDevice cameraDevice = this.A01;
        C06D.A02(cameraDevice);
        C06D.A02(this.A0I);
        CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(1);
        this.A02 = builderCreateCaptureRequest;
        this.A0P = (MeteringRectangle[]) builderCreateCaptureRequest.get(CaptureRequest.CONTROL_AF_REGIONS);
        this.A0O = (MeteringRectangle[]) this.A02.get(CaptureRequest.CONTROL_AE_REGIONS);
        C06D.A02(this.A0I);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            InterfaceC56101Rvr interfaceC56101Rvr2 = this.A0G;
            if (interfaceC56101Rvr2 == null || !AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A0A, interfaceC56101Rvr2)) {
                this.A02.set(CaptureRequest.CONTROL_SETTINGS_OVERRIDE, 0);
            } else {
                this.A02.set(CaptureRequest.CONTROL_SETTINGS_OVERRIDE, 1);
            }
        }
        this.A02.set(CaptureRequest.CONTROL_CAPTURE_INTENT, 1);
        this.A02.set(CaptureRequest.CONTROL_MODE, 1);
        InterfaceC56101Rvr interfaceC56101Rvr3 = this.A0G;
        C06D.A02(interfaceC56101Rvr3);
        if (!AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A06, interfaceC56101Rvr3)) {
            this.A02.set(CaptureRequest.CONTROL_SCENE_MODE, 0);
        }
        this.A02.set(CaptureRequest.CONTROL_AE_LOCK, false);
        this.A02.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 0);
        if (this.A0D != null) {
            if (A04(4)) {
                c51802P3h = this.A0D;
                c53393QFe = AbstractC53883Qhv.A0E;
                i = 4;
            } else if (A04(3)) {
                c51802P3h = this.A0D;
                c53393QFe = AbstractC53883Qhv.A0E;
                i = 3;
            } else if (A04(1)) {
                AbstractC53851QhI.A02(this.A0D, AbstractC53883Qhv.A0E, 1);
                this.A02.set(CaptureRequest.CONTROL_AF_MODE, 1);
            }
            AbstractC53851QhI.A02(c51802P3h, c53393QFe, i);
            this.A02.set(CaptureRequest.CONTROL_AF_MODE, i);
        }
        A02(this);
        if (this.A02 == null || (qye = this.A0J) == null || this.A0D == null) {
            throw AnonymousClass001.A0P("Cannot initialize fps settings, preview closed.");
        }
        List listA13 = AbstractC50863Ofy.A13(QYE.A14, qye);
        InterfaceC56101Rvr interfaceC56101Rvr4 = this.A0G;
        C06D.A02(interfaceC56101Rvr4);
        int[] iArrB70 = ((InterfaceC55699Rn0) interfaceC56101Rvr4.AWK(InterfaceC56101Rvr.A0H)).B70(listA13);
        if (A05(listA13, iArrB70)) {
            AbstractC53851QhI.A02(this.A0D, AbstractC53883Qhv.A0o, iArrB70);
            boolean zA1a = AbstractC50864Ofz.A1a(QYE.A0r, this.A0J);
            int i3 = iArrB70[0];
            if (zA1a) {
                numValueOf = Integer.valueOf(i3 / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                numValueOf2 = Integer.valueOf(iArrB70[1] / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            } else {
                numValueOf = Integer.valueOf(i3);
                numValueOf2 = Integer.valueOf(iArrB70[1]);
            }
            this.A02.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, Range.create(numValueOf, numValueOf2));
        }
        if (this.A02 == null || (qye2 = this.A0J) == null || this.A0C == null) {
            throw AnonymousClass001.A0P("Cannot initialize custom capture settings, preview closed.");
        }
        if (AbstractC50864Ofz.A1a(QYE.A0K, qye2)) {
            this.A0C.A05(AbstractC53883Qhv.A0m);
        }
        this.A02.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
        QYE qye3 = this.A0J;
        C06D.A02(qye3);
        if (AbstractC50864Ofz.A1a(QYE.A0U, qye3)) {
            AbstractC50863Ofy.A1F(this.A02, CaptureRequest.NOISE_REDUCTION_MODE, 2);
        }
        this.A0R = z2;
        if (this.A0R || surface2 != null) {
            CaptureRequest.Builder builder = this.A02;
            C06D.A02(builder);
            AbstractC50863Ofy.A1F(builder, CaptureRequest.CONTROL_CAPTURE_INTENT, 3);
        }
        if (i2 >= 35) {
            QYE qye4 = this.A0J;
            C06D.A02(qye4);
            if (AbstractC50864Ofz.A1a(QYE.A0E, qye4) && (interfaceC56101Rvr = this.A0G) != null && AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A0T, interfaceC56101Rvr)) {
                C51802P3h c51802P3h2 = this.A0D;
                if (c51802P3h2 != null) {
                    AbstractC53851QhI.A02(c51802P3h2, AbstractC53883Qhv.A0e, true);
                }
                AbstractC50863Ofy.A1F(this.A02, CaptureRequest.CONTROL_AE_MODE, 6);
            }
        }
        this.A02.addTarget(this.A04);
        C54482R7p c54482R7p = this.A09;
        C06D.A02(c54482R7p);
        c54482R7p.A03 = qmz;
        A08();
    }

    public void A0A(boolean z) {
        CaptureRequest.Builder builder;
        this.A06.A00("Cannot update preview builder for CPU frames.");
        boolean z2 = true;
        InterfaceC56094Rvj interfaceC56094Rvj = this.A0H;
        if ((interfaceC56094Rvj != null && !interfaceC56094Rvj.Bbc()) || (builder = this.A02) == null || interfaceC56094Rvj == null) {
            return;
        }
        Surface surface = interfaceC56094Rvj.getSurface();
        C06D.A02(surface);
        if (z) {
            builder.addTarget(surface);
        } else {
            builder.removeTarget(surface);
            z2 = false;
        }
        this.A0T = z2;
    }

    public void A0B(boolean z, boolean z2) {
        this.A06.A01("Method restartPreview() must run on the Optic Background Thread.");
        if (this.A09 != null) {
            C52849PuT c52849PuT = this.A06;
            c52849PuT.A01("Can only check if the prepared on the Optic thread");
            if (c52849PuT.A01) {
                C54482R7p c54482R7p = this.A09;
                if (c54482R7p.A0J) {
                    QIN qin = c54482R7p.A07;
                    QIN.A00(qin);
                    if ((qin.A00 & 1) != 0) {
                        List list = this.A0L;
                        C52454Pne c52454Pne = new C52454Pne();
                        c52454Pne.A00 = z;
                        c52454Pne.A01 = z2;
                        list.add(c52454Pne);
                        return;
                    }
                }
                this.A0B = A06(z2 ? this.A08 : this.A07, z, false);
            }
        }
    }

    public void A0C(long[] jArr, boolean z) {
        CaptureRequest.Builder builder;
        Surface surface;
        CaptureRequest.Builder builder2;
        this.A06.A00("Cannot update preview builder for video capture.");
        if (!this.A0M || (builder = this.A02) == null || (surface = this.A05) == null) {
            return;
        }
        if (z) {
            this.A06.A00("Cannot get camera operations callback.");
            C54482R7p c54482R7p = this.A09;
            C06D.A02(c54482R7p);
            QIN qin = c54482R7p.A07;
            QIN.A00(qin);
            qin.A00 |= 2;
            c54482R7p.A0F = AnonymousClass001.A0K();
            c54482R7p.A01 = null;
            CaptureRequest.Builder builder3 = this.A02;
            Surface surface2 = this.A05;
            C06D.A02(surface2);
            builder3.addTarget(surface2);
            builder2 = this.A02;
        } else {
            builder.removeTarget(surface);
            builder2 = this.A02;
            jArr = null;
        }
        builder2.setTag(jArr);
        A07();
    }
}
