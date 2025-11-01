package p000X;

import android.opengl.GLSurfaceView;
import android.view.TextureView;
import java.lang.ref.WeakReference;

/* renamed from: X.Os7, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51382Os7 extends TextureView {
    public static int A08;
    public static final QO2 A09 = new QO2();
    public int A00;
    public GLSurfaceView.Renderer A01;
    public QI4 A02;
    public QGX A03;
    public QAW A04;
    public C55199RcL A05;
    public WeakReference A06;
    public boolean A07;

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        int i;
        int iA06 = C0DX.A06(-576292335);
        super.onAttachedToWindow();
        if (this.A07 && this.A01 != null) {
            C55199RcL c55199RcL = this.A05;
            if (c55199RcL != null) {
                synchronized (A09) {
                    i = c55199RcL.A00;
                }
            } else {
                i = 1;
            }
            C55199RcL c55199RcL2 = new C55199RcL(this.A06);
            this.A05 = c55199RcL2;
            if (i != 1) {
                QO2 qo2 = A09;
                synchronized (qo2) {
                    c55199RcL2.A00 = i;
                    qo2.notifyAll();
                }
            }
            C55199RcL c55199RcL3 = this.A05;
            if (c55199RcL3 != null) {
                c55199RcL3.start();
            }
        }
        this.A07 = false;
        C0DX.A0C(-1043151682, iA06);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-726909138);
        C55199RcL c55199RcL = this.A05;
        if (c55199RcL != null) {
            QO2 qo2 = A09;
            synchronized (qo2) {
                c55199RcL.A0A = true;
                qo2.notifyAll();
                while (!c55199RcL.A03) {
                    try {
                        qo2.wait();
                    } catch (InterruptedException unused) {
                        AnonymousClass001.A16();
                    }
                }
            }
        }
        this.A07 = true;
        super.onDetachedFromWindow();
        C0DX.A0C(-2132862936, iA06);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        C55199RcL c55199RcL = this.A05;
        if (c55199RcL != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            synchronized (A09) {
                if (c55199RcL.A02 != measuredWidth || c55199RcL.A01 != measuredHeight) {
                    c55199RcL.A02 = measuredWidth;
                    c55199RcL.A01 = measuredHeight;
                    c55199RcL.A05 = true;
                }
            }
        }
    }

    @Override // android.view.TextureView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-1570146535);
        super.onSizeChanged(i, i2, i3, i4);
        getSurfaceTexture();
        C55199RcL c55199RcL = this.A05;
        if (c55199RcL != null) {
            c55199RcL.A03(i, i2);
        }
        C0DX.A0C(1429366639, iA06);
    }
}
