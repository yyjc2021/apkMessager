package p000X;

import android.graphics.SurfaceTexture;
import android.media.ImageReader;
import android.os.Handler;
import android.view.Surface;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QSH {
    public C53777Qau A00;
    public final InterfaceC56103Rvt A01;
    public final C54093Qob A02;
    public final C52786PtM A03;

    public QSH(InterfaceC56103Rvt interfaceC56103Rvt) {
        this.A01 = interfaceC56103Rvt;
        Q6E q6e = InterfaceC22331Ajs.A00;
        int iAoS = (int) ((InterfaceC22331Ajs) interfaceC56103Rvt.AfK(q6e)).AoS(29);
        iAoS = (iAoS < 2 || iAoS > 10) ? 2 : iAoS;
        boolean zBXU = ((InterfaceC22331Ajs) interfaceC56103Rvt.AfK(q6e)).BXU(143);
        C54093Qob c54093Qob = new C54093Qob();
        c54093Qob.A05 = interfaceC56103Rvt;
        c54093Qob.A00 = 34;
        c54093Qob.A02 = 65792L;
        c54093Qob.A01 = iAoS;
        c54093Qob.A09 = zBXU;
        c54093Qob.A0D = true;
        c54093Qob.A08 = new C53909QiR();
        c54093Qob.A06 = new QKK();
        c54093Qob.A04 = ((InterfaceC56157Rww) interfaceC56103Rvt.AfK(InterfaceC56157Rww.A00)).Aqv("Lite-CPU-Frames-Thread");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c54093Qob;
        C52786PtM c52786PtM = new C52786PtM();
        c52786PtM.A01 = interfaceC56103Rvt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c52786PtM;
    }

    public Surface A00(int i, int i2, int i3, int i4, int i5, boolean z) throws InterruptedException {
        boolean z2 = z;
        C54093Qob c54093Qob = this.A02;
        QNC qnc = new QNC(this, z2);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        c54093Qob.A04.post(new RVK(c54093Qob, qnc, countDownLatch, i, i2));
        countDownLatch.await();
        ImageReader imageReader = c54093Qob.A0A;
        Surface surface = imageReader != null ? imageReader.getSurface() : null;
        if ((c54093Qob.A02 & OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_FINISHED) != 0) {
            z2 = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z2);
        c54093Qob.A0C = boolValueOf;
        c54093Qob.A0B = null;
        this.A00 = null;
        C52786PtM c52786PtM = this.A03;
        if (i4 == 1 || i4 == 0) {
            int i6 = 0;
            if (i5 != 0 && i5 == 7) {
                i6 = 7;
            }
            if (c52786PtM.A00 != i6) {
                InterfaceC55984Rtl interfaceC55984Rtl = c52786PtM.A02;
                if (interfaceC55984Rtl != null) {
                    interfaceC55984Rtl.pause();
                }
                InterfaceC55984Rtl interfaceC55984Rtl2 = c52786PtM.A02;
                if (interfaceC55984Rtl2 != null) {
                    interfaceC55984Rtl2.release();
                }
                c52786PtM.A02 = null;
                c52786PtM.A00 = i6;
            }
            C53777Qau c53777Qau = c52786PtM.A03;
            if (c53777Qau != null) {
                c53777Qau.A01();
            }
            c52786PtM.A03 = null;
            InterfaceC56103Rvt interfaceC56103Rvt = c52786PtM.A01;
            Q6E q6e = InterfaceC56157Rww.A00;
            interfaceC56103Rvt.AfK(q6e);
            P35.A01().A00("VideoStreamProcessor", 0);
            InterfaceC56160Rwz interfaceC56160RwzAfJ = c52786PtM.A01.AfJ(InterfaceC56149Rwo.A01);
            C24750yX.A0C(interfaceC56160RwzAfJ);
            InterfaceC56149Rwo interfaceC56149Rwo = (InterfaceC56149Rwo) interfaceC56160RwzAfJ;
            InterfaceC55984Rtl interfaceC55984RtlALv = c52786PtM.A02;
            if (interfaceC55984RtlALv == null) {
                Handler handlerAqv = ((InterfaceC56157Rww) c52786PtM.A01.AfK(q6e)).Aqv("VideoStreamProcessor");
                C24750yX.A0C(handlerAqv);
                interfaceC55984RtlALv = interfaceC56149Rwo.ALv(handlerAqv, c52786PtM.A00);
            }
            c52786PtM.A02 = interfaceC55984RtlALv;
            interfaceC55984RtlALv.DIl(0, i, i2, i, i2, false);
            interfaceC55984RtlALv.D1E(new C51794P2z(null));
            R6Z r6z = new R6Z();
            r6z.A08 = boolValueOf;
            r6z.A05 = null;
            r6z.A07 = null;
            r6z.A00 = -i3;
            R6C r6cA00 = C51793P2y.A00(r6z);
            SurfaceTexture surfaceTextureA00 = r6z.A04;
            if (surfaceTextureA00 == null) {
                surfaceTextureA00 = R6Z.A00(r6z);
            }
            surfaceTextureA00.setDefaultBufferSize(i, i2);
            r6cA00.DIF(i, i2, i, i2, 0, 0, c52786PtM.A00, false);
            interfaceC55984RtlALv.AyT().D04(new R6B(QYK.A01, r6cA00), 0);
            r6cA00.D1y(new C54447R6f(c52786PtM, 4));
            interfaceC55984RtlALv.resume();
            SurfaceTexture surfaceTextureA002 = r6z.A04;
            if (surfaceTextureA002 == null) {
                surfaceTextureA002 = R6Z.A00(r6z);
            }
            C53777Qau c53777Qau2 = new C53777Qau(new Surface(surfaceTextureA002), true);
            C53777Qau c53777Qau3 = c52786PtM.A04;
            if (c53777Qau3 != null) {
                c53777Qau2.A0A = c53777Qau3.A0A;
            }
            c52786PtM.A03 = c53777Qau2;
            this.A00 = c53777Qau2;
        }
        return surface;
    }

    public final InterfaceC56103Rvt A01() {
        return this.A01;
    }

    public void A02() {
        C52786PtM c52786PtM = this.A03;
        InterfaceC55984Rtl interfaceC55984Rtl = c52786PtM.A02;
        if (interfaceC55984Rtl != null) {
            interfaceC55984Rtl.pause();
        }
        InterfaceC55984Rtl interfaceC55984Rtl2 = c52786PtM.A02;
        if (interfaceC55984Rtl2 != null) {
            interfaceC55984Rtl2.release();
        }
        c52786PtM.A02 = null;
        C53777Qau c53777Qau = c52786PtM.A03;
        if (c53777Qau != null) {
            c53777Qau.A01();
        }
        c52786PtM.A03 = null;
        ((InterfaceC56157Rww) c52786PtM.A01.AfK(InterfaceC56157Rww.A00)).CkZ("VideoStreamProcessor");
    }

    public void A03() {
        C54093Qob c54093Qob = this.A02;
        c54093Qob.A04.post(new RN0(c54093Qob));
    }

    public void A04() {
        C54093Qob c54093Qob = this.A02;
        c54093Qob.A04.post(new RTV(null, c54093Qob, null));
        this.A03.A00(null, null);
    }

    public void A05() {
        C54093Qob c54093Qob = this.A02;
        c54093Qob.A0F = false;
        c54093Qob.A0E = false;
        c54093Qob.A0B = null;
        c54093Qob.A06 = new QKK();
    }

    public void A06(C53438QHh c53438QHh, C53777Qau c53777Qau) {
        Handler handler;
        RTV rtv;
        C24750yX.A0G(c53777Qau, 0);
        if (this.A00 != null) {
            this.A03.A00(c53438QHh, c53777Qau);
            C53777Qau c53777Qau2 = this.A00;
            if (c53777Qau2 != null) {
                c53777Qau2.A0A = c53777Qau.A0A;
            }
            C54093Qob c54093Qob = this.A02;
            C53777Qau c53777Qau3 = this.A00;
            handler = c54093Qob.A04;
            rtv = new RTV(null, c54093Qob, c53777Qau3);
        } else {
            C54093Qob c54093Qob2 = this.A02;
            handler = c54093Qob2.A04;
            rtv = new RTV(c53438QHh, c54093Qob2, c53777Qau);
        }
        handler.post(rtv);
    }

    public void A07(Map map) {
        C54093Qob c54093Qob = this.A02;
        map.put("null_image_reader_cnt", String.valueOf(c54093Qob.A06.A05));
        map.put("null_image_cnt", String.valueOf(c54093Qob.A06.A04));
        map.put("image_reader_exceptions", String.valueOf(c54093Qob.A06.A01));
        map.put("image_reader_acquire_cnt", String.valueOf(c54093Qob.A06.A00));
        map.put("image_writer_skip_queue", String.valueOf(c54093Qob.A06.A03));
        map.put("image_writer_exceptions", String.valueOf(c54093Qob.A06.A02));
    }

    public void A08(boolean z) {
        this.A02.A0D = z;
    }
}
