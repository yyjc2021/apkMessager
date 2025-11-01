package p000X;

import android.util.SparseArray;

/* loaded from: classes10.dex */
public final class QX4 {
    public float A00;
    public boolean A01;
    public final SparseArray A02;
    public final SparseArray A03;
    public final QQr A04;
    public final QR3 A05;

    public QX4() {
        QR3 qr3 = new QR3();
        qr3.A03 = 1.0f;
        qr3.A02 = 0.0f;
        qr3.A00 = 0.0f;
        qr3.A01 = 0.0f;
        qr3.A04 = false;
        qr3.A05 = false;
        this.A05 = qr3;
        this.A03 = AbstractC36435HSq.A0f();
        QQr qQr = new QQr();
        qQr.A03 = 1.0f;
        qQr.A02 = 0.0f;
        qQr.A00 = 0.0f;
        qQr.A01 = 0.0f;
        this.A04 = qQr;
        this.A02 = AbstractC36435HSq.A0f();
    }

    public static final void A00(QX4 qx4) {
        QQr qQr = qx4.A04;
        float f = 1.0f;
        qQr.A03 = 1.0f;
        float f2 = 0.0f;
        qQr.A02 = 0.0f;
        float f3 = 0.0f;
        qQr.A00 = 0.0f;
        float f4 = 0.0f;
        qQr.A01 = 0.0f;
        SparseArray sparseArray = qx4.A02;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            QQr qQr2 = (QQr) sparseArray.valueAt(i);
            if (qQr2 != null) {
                f *= qQr2.A03;
                qQr.A03 = f;
                f3 += qQr2.A02;
                qQr.A02 = f3;
                f4 += qQr2.A00;
                qQr.A00 = f4;
                f2 += qQr2.A01;
                qQr.A01 = f2;
            }
        }
    }
}
