package p000X;

import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.hardware.Camera;
import java.io.IOException;

/* renamed from: X.Qpa, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54114Qpa implements Camera.PictureCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ Rect A02;
    public final /* synthetic */ R8H A03;
    public final /* synthetic */ InterfaceC55914RsG A04;
    public final /* synthetic */ C53719QZa A05;
    public final /* synthetic */ C53731QZu A06;

    public C54114Qpa(Rect rect, R8H r8h, InterfaceC55914RsG interfaceC55914RsG, C53719QZa c53719QZa, C53731QZu c53731QZu, int i, int i2) {
        this.A03 = r8h;
        this.A00 = i;
        this.A02 = rect;
        this.A05 = c53719QZa;
        this.A01 = i2;
        this.A04 = interfaceC55914RsG;
        this.A06 = c53731QZu;
    }

    @Override // android.hardware.Camera.PictureCallback
    public void onPictureTaken(byte[] bArr, Camera camera) throws IOException {
        Rect rect;
        Rect rectA0Y;
        byte[] bArrA01 = bArr;
        if (C53841Qh7.A00()) {
            bArrA01 = C53841Qh7.A01();
        } else if (this.A03.A0R.get()) {
            return;
        }
        if (bArrA01 != null) {
            int iA00 = AbstractC53799QbV.A00(bArrA01);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArrA01, 0, bArrA01.length, options);
            rect = new Rect(0, 0, options.outWidth, options.outHeight);
            Q6N.A00(rect, this.A02, this.A00, iA00);
            rectA0Y = rect;
        } else {
            rect = null;
            rectA0Y = AbstractC36435HSq.A0Y();
        }
        Rect rect2 = this.A02;
        int i = this.A00;
        R8H r8h = this.A03;
        C53731QZu c53731QZu = new C53731QZu(rectA0Y, rect2, i, r8h.A00);
        QFg qFg = C53732QZv.A0h;
        C53719QZa c53719QZa = this.A05;
        c53731QZu.A01(qFg, c53719QZa.A00(C53719QZa.A08));
        c53731QZu.A01(C53732QZv.A0a, bArrA01);
        QpY qpY = r8h.A0D;
        if (qpY != null) {
            c53731QZu.A01(C53732QZv.A0i, Integer.valueOf(qpY.A0B ? qpY.A09 : 0));
        }
        c53731QZu.A01(C53732QZv.A0g, Integer.valueOf(this.A01));
        final C53732QZv c53732QZv = new C53732QZv(c53731QZu);
        final InterfaceC55914RsG interfaceC55914RsG = this.A04;
        r8h.A0L.A05(new Runnable() { // from class: X.RR1
            public static final String __redex_internal_original_name = "Camera1Device$$ExternalSyntheticLambda17";

            @Override // java.lang.Runnable
            public final void run() {
                C53732QZv c53732QZv2 = c53732QZv;
                InterfaceC55914RsG interfaceC55914RsG2 = interfaceC55914RsG;
                byte[] bArr2 = (byte[]) c53732QZv2.A01(C53732QZv.A0a);
                if (bArr2 == null || bArr2.length == 0) {
                    interfaceC55914RsG2.C3K(AnonymousClass001.A0T("Photo taking returned no jpeg data!"));
                    return;
                }
                interfaceC55914RsG2.CJu(c53732QZv2);
                C53911QiT c53911QiTA00 = C53911QiT.A00();
                C53911QiT.A01(c53911QiTA00, 0, c53911QiTA00.A05);
            }
        }, r8h.A0K.A04);
        InterfaceC56101Rvr interfaceC56101Rvr = r8h.A0I;
        C06D.A02(interfaceC56101Rvr);
        if (!AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A0J, interfaceC56101Rvr) && bArrA01 != null) {
            QZX qzxA02 = AbstractC53799QbV.A02(bArrA01);
            C53731QZu c53731QZu2 = this.A06;
            QFg qFg2 = C53732QZv.A0V;
            double dA01 = qzxA02.A01("ExposureTime");
            c53731QZu2.A01(qFg2, dA01 != -1.0d ? Long.valueOf((long) (dA01 * Math.pow(10.0d, 9.0d))) : null);
            QFg qFg3 = C53732QZv.A0d;
            int iA02 = qzxA02.A02("PhotographicSensitivity", -1);
            c53731QZu2.A01(qFg3, iA02 != -1 ? Integer.valueOf(iA02) : null);
            QFg qFg4 = C53732QZv.A0Q;
            double dA012 = qzxA02.A01("ApertureValue");
            c53731QZu2.A01(qFg4, dA012 != -1.0d ? Float.valueOf((float) dA012) : null);
            QFg qFg5 = C53732QZv.A0X;
            double dA013 = qzxA02.A01("FocalLength");
            c53731QZu2.A01(qFg5, dA013 != -1.0d ? Float.valueOf((float) dA013) : null);
            QFg qFg6 = C53732QZv.A0R;
            int iA022 = qzxA02.A02("WhiteBalance", -1);
            c53731QZu2.A01(qFg6, iA022 != -1 ? Integer.valueOf(iA022) : null);
        }
        r8h.A0K(r8h.A0I, interfaceC55914RsG, c53719QZa, this.A06, c53732QZv);
        QMY.A00(r8h);
        if (rect != null) {
            AbstractC54007Qlg.A00(21, rect.width() * rect.height(), null);
        } else {
            AbstractC54007Qlg.A00(22, 0, AnonymousClass001.A0P("JPEG byte array was null."));
        }
    }
}
