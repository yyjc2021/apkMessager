package p000X;

import android.media.Image;
import android.media.ImageReader;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes10.dex */
public final class R84 implements InterfaceC56094Rvj {
    public Image A00;
    public C54482R7p A01;
    public C53786QbC A02;
    public ImageReader A03;
    public AbstractC53883Qhv A04;
    public boolean A05;
    public final C53726QZp A0A = new C53726QZp();
    public final C8F9 A06 = AbstractC50863Ofy.A0U();
    public final ImageReader.OnImageAvailableListener A08 = new C54121Qpi(this, 1);
    public final Callable A07 = new RYD(this, 23);
    public final InterfaceC55696Rmx A09 = new C54474R7h(this);

    public static void A00(R84 r84) {
        C53726QZp c53726QZp;
        AbstractC53883Qhv abstractC53883Qhv;
        C53786QbC c53786QbC = r84.A02;
        if (c53786QbC != null) {
            if (!c53786QbC.A09()) {
                throw new C55160RbY("Method tryToNotifyCpuFrame() must run on the Optic Background Thread.");
            }
            if (r84.A00 == null || r84.A04 == null || !r84.BRY()) {
                return;
            }
            C54482R7p c54482R7p = r84.A01;
            try {
                if (c54482R7p != null && (abstractC53883Qhv = r84.A04) != null && AbstractC50865Og0.A1a(AbstractC53883Qhv.A0U, abstractC53883Qhv)) {
                    long timestamp = r84.A00.getTimestamp();
                    QYS qys = c54482R7p.A0B;
                    if (qys != null) {
                        int i = 0;
                        do {
                            C53729QZs c53729QZs = qys.A01[i];
                            if (c53729QZs != null) {
                                QFf qFf = C53729QZs.A0P;
                                if (c53729QZs.A00(qFf) != null && AnonymousClass001.A07(c53729QZs.A00(qFf)) == timestamp) {
                                    c53726QZp = r84.A0A;
                                    C53726QZp.A00(r84.A00, c53729QZs, c53726QZp, r84.A05);
                                }
                            }
                            i++;
                        } while (i < 3);
                        return;
                    }
                    return;
                }
                c53726QZp = r84.A0A;
                c53726QZp.A02(r84.A00, null, null, null, null, null, r84.A05);
                List list = r84.A06.A00;
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((InterfaceC55692Rmt) list.get(i2)).CMA(c53726QZp);
                }
            } catch (RuntimeException unused) {
            }
            r84.A0A.A01();
            r84.A00.close();
            r84.A00 = null;
        }
    }

    @Override // p000X.InterfaceC56094Rvj
    public boolean A6R(InterfaceC55692Rmt interfaceC55692Rmt) {
        return this.A06.A01(interfaceC55692Rmt);
    }

    @Override // p000X.InterfaceC56094Rvj
    public void A6U(List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            this.A06.A01(list.get(i));
        }
    }

    @Override // p000X.InterfaceC56094Rvj
    public void AFc() {
        this.A06.A00();
    }

    @Override // p000X.InterfaceC56094Rvj
    public InterfaceC55696Rmx Aps() {
        return this.A09;
    }

    @Override // p000X.InterfaceC56094Rvj
    public List AwQ() {
        return this.A06.A00;
    }

    @Override // p000X.InterfaceC56094Rvj
    public boolean BRY() {
        return AbstractC165607oQ.A1b(this.A06.A00);
    }

    @Override // p000X.InterfaceC56094Rvj
    public void BTX(InterfaceC56101Rvr interfaceC56101Rvr, QYE qye, AbstractC53883Qhv abstractC53883Qhv, C53992Qki c53992Qki, C53786QbC c53786QbC) {
        int iA00;
        this.A02 = c53786QbC;
        this.A05 = AbstractC50864Ofz.A1a(QYE.A0Y, qye);
        this.A04 = abstractC53883Qhv;
        int iA0D = AbstractC50865Og0.A0D(AbstractC53883Qhv.A0n, abstractC53883Qhv);
        if (AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A0P, interfaceC56101Rvr)) {
            List listA13 = AbstractC50863Ofy.A13(QYE.A0v, qye);
            int i = c53992Qki.A02;
            int i2 = c53992Qki.A01;
            int i3 = i * i2;
            int size = listA13.size();
            for (int i4 = 0; i4 < size; i4++) {
                C53992Qki c53992Qki2 = (C53992Qki) listA13.get(i4);
                if (AbstractC165607oQ.A01(AbstractC50866Og1.A02(c53992Qki2.A02, c53992Qki2.A01), AbstractC50866Og1.A02(i, i2)) <= 1.0E-4f && (iA00 = C53992Qki.A00(c53992Qki2)) < i3 && iA00 >= 180000) {
                    c53992Qki = c53992Qki2;
                    i3 = iA00;
                }
            }
        }
        ImageReader imageReaderNewInstance = ImageReader.newInstance(c53992Qki.A02, c53992Qki.A01, iA0D, 1);
        this.A03 = imageReaderNewInstance;
        imageReaderNewInstance.setOnImageAvailableListener(this.A08, null);
    }

    @Override // p000X.InterfaceC56094Rvj
    public boolean Bbc() {
        return true;
    }

    @Override // p000X.InterfaceC56094Rvj
    public boolean Coz(InterfaceC55692Rmt interfaceC55692Rmt) {
        return this.A06.A02(interfaceC55692Rmt);
    }

    @Override // p000X.InterfaceC56094Rvj
    public Surface getSurface() {
        ImageReader imageReader = this.A03;
        if (imageReader != null) {
            return imageReader.getSurface();
        }
        throw AnonymousClass001.A0P("Getting image reader surface without initialize.");
    }

    @Override // p000X.InterfaceC56094Rvj
    public void release() {
        ImageReader imageReader = this.A03;
        if (imageReader != null) {
            imageReader.setOnImageAvailableListener(null, null);
            this.A03.close();
            this.A03 = null;
        }
        Image image = this.A00;
        if (image != null) {
            image.close();
            this.A00 = null;
        }
        this.A02 = null;
        this.A04 = null;
        this.A01 = null;
    }
}
