package p000X;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Camera;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class QRE {
    public int A00;
    public Camera A01;
    public InterfaceC22015AeD A02;
    public C52377PmF A03;
    public C52865Pul A04;
    public C53786QbC A05;
    public boolean A06;
    public volatile boolean A07;
    public volatile boolean A08;
    public volatile boolean A09;
    public volatile boolean A0A;

    public static void A00(final Point point, final InterfaceC22015AeD interfaceC22015AeD, QRE qre, final Integer num) {
        if (interfaceC22015AeD != null) {
            C52377PmF c52377PmF = qre.A03;
            if (point != null && c52377PmF != null) {
                float[] fArr = {point.x, point.y};
                Matrix matrix = c52377PmF.A00;
                if (matrix != null) {
                    Matrix matrixA0T = AbstractC36435HSq.A0T();
                    matrix.invert(matrixA0T);
                    matrixA0T.mapPoints(fArr);
                }
                point.set((int) fArr[0], (int) fArr[1]);
            }
            C53958Qju.A00(new Runnable() { // from class: X.RTY
                public static final String __redex_internal_original_name = "FocusController$$ExternalSyntheticLambda1";

                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC22015AeD.C6Q(point, num);
                }
            });
        }
    }

    public void A01() {
        this.A05.A06("Focus reset must happen on the Optic thread.");
        if (this.A09 && this.A06) {
            this.A07 = false;
            this.A08 = false;
            A00(null, this.A02, this, C0RG.A01);
            Camera camera = this.A01;
            C06D.A02(camera);
            camera.cancelAutoFocus();
            C51803P3i c51803P3iA00 = this.A04.A00(this.A00);
            AbstractC53851QhI.A03(AbstractC53883Qhv.A0D, c51803P3iA00, Collections.emptyList());
            AbstractC53851QhI.A03(AbstractC53883Qhv.A0g, c51803P3iA00, Collections.emptyList());
            c51803P3iA00.A03();
            c51803P3iA00.A02();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0036 A[PHI: r2
      0x0036: PHI (r2v1 int) = (r2v0 int), (r2v2 int) binds: [B:25:0x002d, B:27:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02() {
        this.A05.A06("Setting focus mode for video must happen on the Optic thread.");
        if (this.A09) {
            this.A0A = true;
            if (this.A07) {
                this.A06 = false;
                return;
            }
            C51803P3i c51803P3iA00 = this.A04.A00(this.A00);
            C51797P3c c51797P3c = c51803P3iA00.A00;
            Rect rect = AbstractC54004Qlc.A00;
            List listA13 = AbstractC50863Ofy.A13(QYE.A0z, c51797P3c);
            int i = 3;
            if (!AbstractC50864Ofz.A1Y(3, listA13)) {
                i = 6;
                if (AbstractC50864Ofz.A1Y(6, listA13)) {
                    C53735QZy.A00(AbstractC53883Qhv.A0E, ((AbstractC53851QhI) c51803P3iA00).A00, i);
                }
            }
            c51803P3iA00.A02();
        }
    }

    public void A03(Rect rect, final InterfaceC22015AeD interfaceC22015AeD) {
        final Point point;
        this.A05.A06("Focus requests must be on the Optic thread. ");
        if (this.A09) {
            if (rect != null) {
                C52865Pul c52865Pul = this.A04;
                if (AbstractC50864Ofz.A1a(QYE.A0b, c52865Pul.A01(this.A00))) {
                    C51803P3i c51803P3iA00 = c52865Pul.A00(this.A00);
                    ((AbstractC53851QhI) c51803P3iA00).A00.A02(AbstractC53883Qhv.A0g, AbstractC54004Qlc.A00(rect));
                    c51803P3iA00.A02();
                }
            }
            if (this.A09) {
                QYE qyeA01 = this.A04.A01(this.A00);
                C53392QFd c53392QFd = QYE.A0a;
                if (AbstractC50864Ofz.A1a(c53392QFd, qyeA01) || AbstractC50864Ofz.A1a(QYE.A0A, qyeA01)) {
                    if (this.A08) {
                        Camera camera = this.A01;
                        C06D.A02(camera);
                        camera.cancelAutoFocus();
                    }
                    this.A07 = false;
                    this.A08 = true;
                    this.A0A = false;
                    if (rect == null) {
                        point = null;
                    } else {
                        C52865Pul c52865Pul2 = this.A04;
                        C51803P3i c51803P3iA002 = c52865Pul2.A00(this.A00);
                        if (AbstractC50864Ofz.A1a(c53392QFd, c52865Pul2.A01(this.A00))) {
                            ((AbstractC53851QhI) c51803P3iA002).A00.A02(AbstractC53883Qhv.A0D, AbstractC54004Qlc.A00(rect));
                            point = new Point(rect.centerX(), rect.centerY());
                        } else {
                            point = new Point(0, 0);
                        }
                        AbstractC53851QhI.A03(AbstractC53883Qhv.A0E, c51803P3iA002, 1);
                        c51803P3iA002.A02();
                    }
                    A00(point, this.A02, this, C0RG.A00);
                    Camera camera2 = this.A01;
                    C06D.A02(camera2);
                    camera2.autoFocus(new Camera.AutoFocusCallback() { // from class: X.QpW
                        @Override // android.hardware.Camera.AutoFocusCallback
                        public final void onAutoFocus(boolean z, Camera camera3) {
                            QRE qre = this;
                            Point point2 = point;
                            InterfaceC22015AeD interfaceC22015AeD2 = interfaceC22015AeD;
                            qre.A07 = z;
                            qre.A08 = false;
                            if (qre.A0A) {
                                qre.A06 = false;
                            }
                            Integer num = z ? C0RG.A0N : C0RG.A0Y;
                            QRE.A00(point2, qre.A02, qre, num);
                            QRE.A00(point2, interfaceC22015AeD2, qre, num);
                        }
                    });
                }
            }
        }
    }
}
