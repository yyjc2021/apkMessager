package p000X;

import android.media.Image;
import android.media.ImageReader;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes10.dex */
public final class R85 implements InterfaceC56094Rvj {
    public Image A00;
    public A70 A01;
    public C54482R7p A02;
    public C53786QbC A03;
    public ImageReader A04;
    public AbstractC53883Qhv A05;
    public boolean A06;
    public final C53726QZp A0B = new C53726QZp();
    public final C8F9 A07 = AbstractC50863Ofy.A0U();
    public final ImageReader.OnImageAvailableListener A09 = new C54121Qpi(this, 2);
    public final Callable A08 = new RYD(this, 24);
    public final InterfaceC55696Rmx A0A = new C54475R7i(this);

    public static void A00(R85 r85) {
        C21132A9o c21132A9o;
        Surface surface;
        if (r85.A01 == null || r85.A04 == null) {
            return;
        }
        boolean zBRY = r85.BRY();
        A70 a70 = r85.A01;
        if (zBRY) {
            surface = r85.A04.getSurface();
            c21132A9o = a70.A01;
            if (c21132A9o == null) {
                return;
            }
        } else {
            c21132A9o = a70.A01;
            if (c21132A9o == null) {
                return;
            } else {
                surface = null;
            }
        }
        c21132A9o.A0J = surface;
        c21132A9o.A0N = true;
    }

    public static void A01(R85 r85) {
        C53726QZp c53726QZp;
        AbstractC53883Qhv abstractC53883Qhv;
        C53786QbC c53786QbC = r85.A03;
        if (c53786QbC != null) {
            if (!c53786QbC.A09()) {
                throw new C55160RbY("Method tryToNotifyCpuFrame() must run on the Optic Background Thread.");
            }
            if (r85.A00 == null || r85.A05 == null || !r85.BRY()) {
                return;
            }
            C54482R7p c54482R7p = r85.A02;
            try {
                if (c54482R7p == null || (abstractC53883Qhv = r85.A05) == null || !AbstractC50865Og0.A1a(AbstractC53883Qhv.A0U, abstractC53883Qhv)) {
                    c53726QZp = r85.A0B;
                    c53726QZp.A02(r85.A00, null, null, null, null, null, r85.A06);
                } else {
                    QYS qys = c54482R7p.A0B;
                    if (qys == null) {
                        return;
                    }
                    C53729QZs c53729QZs = qys.A01[((qys.A00 + 3) - 1) % 3];
                    if (c53729QZs == null) {
                        return;
                    }
                    c53726QZp = r85.A0B;
                    C53726QZp.A00(r85.A00, c53729QZs, c53726QZp, r85.A06);
                }
                List list = r85.A07.A00;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ((InterfaceC55692Rmt) list.get(i)).CMA(c53726QZp);
                }
            } catch (RuntimeException unused) {
            }
            r85.A0B.A01();
            r85.A00.close();
            r85.A00 = null;
        }
    }

    @Override // p000X.InterfaceC56094Rvj
    public boolean A6R(InterfaceC55692Rmt interfaceC55692Rmt) {
        C8F9 c8f9 = this.A07;
        int size = c8f9.A00.size();
        boolean zA01 = c8f9.A01(interfaceC55692Rmt);
        int size2 = c8f9.A00.size();
        if (size == 0 && size2 > 0) {
            A00(this);
        }
        return zA01;
    }

    @Override // p000X.InterfaceC56094Rvj
    public void A6U(List list) {
        C8F9 c8f9 = this.A07;
        int size = c8f9.A00.size();
        int size2 = list.size();
        for (int i = 0; i < size2; i++) {
            c8f9.A01(list.get(i));
        }
        int size3 = c8f9.A00.size();
        if (size != 0 || size3 <= 0) {
            return;
        }
        A00(this);
    }

    @Override // p000X.InterfaceC56094Rvj
    public void AFc() {
        C8F9 c8f9 = this.A07;
        int size = c8f9.A00.size();
        c8f9.A00();
        if (size > 0) {
            A00(this);
        }
    }

    @Override // p000X.InterfaceC56094Rvj
    public InterfaceC55696Rmx Aps() {
        return this.A0A;
    }

    @Override // p000X.InterfaceC56094Rvj
    public List AwQ() {
        return this.A07.A00;
    }

    @Override // p000X.InterfaceC56094Rvj
    public boolean BRY() {
        return AbstractC165607oQ.A1b(this.A07.A00);
    }

    @Override // p000X.InterfaceC56094Rvj
    public void BTX(InterfaceC56101Rvr interfaceC56101Rvr, QYE qye, AbstractC53883Qhv abstractC53883Qhv, C53992Qki c53992Qki, C53786QbC c53786QbC) {
        this.A03 = c53786QbC;
        this.A06 = AbstractC50864Ofz.A1a(QYE.A0Y, qye);
        this.A05 = abstractC53883Qhv;
        int i = c53992Qki.A02;
        int i2 = c53992Qki.A01;
        float fMin = Math.min(1.0f, 600.0f / Math.max(i, i2));
        ImageReader imageReaderNewInstance = ImageReader.newInstance(AbstractC36435HSq.A0A(i, fMin), AbstractC36435HSq.A0A(fMin, i2), 1, 1);
        this.A04 = imageReaderNewInstance;
        imageReaderNewInstance.setOnImageAvailableListener(this.A09, null);
        A00(this);
    }

    @Override // p000X.InterfaceC56094Rvj
    public boolean Bbc() {
        return false;
    }

    @Override // p000X.InterfaceC56094Rvj
    public boolean Coz(InterfaceC55692Rmt interfaceC55692Rmt) {
        C8F9 c8f9 = this.A07;
        int size = c8f9.A00.size();
        boolean zA02 = c8f9.A02(interfaceC55692Rmt);
        int size2 = c8f9.A00.size();
        if (size > 0 && size2 == 0) {
            A00(this);
        }
        return zA02;
    }

    @Override // p000X.InterfaceC56094Rvj
    public Surface getSurface() {
        ImageReader imageReader = this.A04;
        if (imageReader != null) {
            return imageReader.getSurface();
        }
        throw AnonymousClass001.A0P("Getting image reader surface without initialize.");
    }

    @Override // p000X.InterfaceC56094Rvj
    public void release() {
        C21132A9o c21132A9o;
        if (this.A01 != null && this.A07.A00.size() > 0 && (c21132A9o = this.A01.A01) != null) {
            c21132A9o.A0J = null;
            c21132A9o.A0N = true;
        }
        ImageReader imageReader = this.A04;
        if (imageReader != null) {
            imageReader.setOnImageAvailableListener(null, null);
            this.A04.close();
            this.A04 = null;
        }
        Image image = this.A00;
        if (image != null) {
            image.close();
            this.A00 = null;
        }
        this.A03 = null;
        this.A05 = null;
        this.A02 = null;
    }
}
