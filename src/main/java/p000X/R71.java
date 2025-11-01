package p000X;

import android.util.SparseArray;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.ValueMapFilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.basic.FilterChain;

/* loaded from: classes10.dex */
public final class R71 implements InterfaceC55804Rpy {
    public ValueMapFilterModel A00;
    public QFQ A01;
    public QX4 A02;
    public boolean A03;
    public boolean A04;
    public final C53773Qam A05;
    public final SparseArray A06;

    public R71(boolean z, boolean z2) {
        this.A03 = true;
        this.A02 = new QX4();
        this.A05 = new C53773Qam(false, true);
        this.A06 = AbstractC36435HSq.A0f();
        this.A04 = true;
    }

    public final FilterChain A00() {
        SparseArray sparseArray = this.A06;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            R71 r71 = (R71) sparseArray.valueAt(i);
            if (r71 != null) {
                QR3 qr3 = this.A02.A05;
                r71.A01(qr3.A03, qr3.A02, qr3.A00, qr3.A01, 3, qr3.A04, qr3.A05);
                FilterChain filterChainA00 = r71.A00();
                this.A05.A03(filterChainA00, C0RG.A0C, Integer.valueOf(iKeyAt), AbstractC10760Rg.A0V("element_", iKeyAt));
            }
        }
        return this.A05.A01(this.A00, this.A01, this.A02, 0.0f, this.A03, this.A04);
    }

    public void A01(float f, float f2, float f3, float f4, int i, boolean z, boolean z2) {
        QX4 qx4 = this.A02;
        SparseArray sparseArray = qx4.A03;
        QR3 qr3 = (QR3) sparseArray.get(i);
        if (qr3 == null) {
            QR3 qr32 = new QR3();
            qr32.A03 = f;
            qr32.A02 = f2;
            qr32.A00 = f3;
            qr32.A01 = f4;
            qr32.A04 = z;
            qr32.A05 = z2;
            sparseArray.put(i, qr32);
        } else {
            if (qr3.A03 == f && qr3.A02 == f2 && qr3.A00 == f3 && qr3.A01 == f4 && qr3.A04 == z && qr3.A05 == z2) {
                return;
            }
            qr3.A03 = f;
            qr3.A02 = f2;
            qr3.A00 = f3;
            qr3.A01 = f4;
            qr3.A04 = z;
            qr3.A05 = z2;
        }
        QR3 qr33 = qx4.A05;
        qr33.A03 = 1.0f;
        qr33.A02 = 0.0f;
        qr33.A00 = 0.0f;
        qr33.A01 = 0.0f;
        qr33.A04 = false;
        qr33.A05 = false;
        int size = sparseArray.size();
        QR3 qr34 = null;
        for (int i2 = 0; i2 < size; i2++) {
            QR3 qr35 = (QR3) sparseArray.valueAt(i2);
            if (qr35 != null) {
                if (sparseArray.keyAt(i2) == 3) {
                    qr34 = qr35;
                } else {
                    qr33.A03 *= qr35.A03;
                    qr33.A02 += qr35.A02;
                    qr33.A00 += qr35.A00;
                    qr33.A01 += qr35.A01;
                    qr33.A04 ^= qr35.A04;
                    qr33.A05 = qr35.A05 ^ qr33.A05;
                }
            }
        }
        if (qr34 != null) {
            float f5 = qr34.A02;
            double radians = Math.toRadians(f5);
            float fCos = (float) Math.cos(radians);
            float fSin = (float) Math.sin(radians);
            float f6 = qr33.A00;
            float f7 = qr34.A03;
            float f8 = f6 * f7;
            float f9 = qr33.A01 * f7;
            qr33.A03 *= f7;
            qr33.A02 += f5;
            qr33.A00 = ((f8 * fCos) - (f9 * fSin)) + qr34.A00;
            qr33.A01 = (f8 * fSin) + (f9 * fCos) + qr34.A01;
            qr33.A04 ^= qr34.A04;
            qr33.A05 ^= qr34.A05;
        }
        this.A05.A02(qx4, 0.0f);
        SparseArray sparseArray2 = this.A06;
        int size2 = sparseArray2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            R71 r71 = (R71) sparseArray2.valueAt(i3);
            if (r71 != null) {
                r71.A01(qr33.A03, qr33.A02, qr33.A00, qr33.A01, 3, qr33.A04, qr33.A05);
            }
        }
    }

    public final void A02(int i, float f, float f2, float f3, float f4) {
        QX4 qx4 = this.A02;
        SparseArray sparseArray = qx4.A02;
        QQr qQr = (QQr) sparseArray.get(i);
        if (qQr == null) {
            QQr qQr2 = new QQr();
            qQr2.A03 = f;
            qQr2.A02 = f2;
            qQr2.A00 = f3;
            qQr2.A01 = f4;
            sparseArray.put(i, qQr2);
        } else {
            if (qQr.A03 == f && qQr.A02 == f2 && qQr.A00 == f3 && qQr.A01 == f4) {
                return;
            }
            qQr.A03 = f;
            qQr.A02 = f2;
            qQr.A00 = f3;
            qQr.A01 = f4;
        }
        QX4.A00(qx4);
        this.A05.A02(qx4, 0.0f);
    }

    public final void A03(R71 r71, int i) {
        SparseArray sparseArray = this.A06;
        if (r71 != null) {
            sparseArray.put(i, r71);
        } else {
            sparseArray.remove(i);
            this.A05.A04(AbstractC10760Rg.A0V("element_", i));
        }
    }

    @Override // p000X.InterfaceC55804Rpy
    public boolean Cog(String str) {
        return this.A05.A04(str);
    }

    @Override // p000X.InterfaceC55804Rpy
    public boolean Cz3(FilterModel filterModel, Integer num, String str) {
        C24750yX.A0G(num, 2);
        return this.A05.A03(filterModel, num, null, str);
    }

    public R71() {
        this(false, true);
    }
}
