package p000X;

import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewParent;

/* renamed from: X.QxC */
/* loaded from: classes10.dex */
public final class ScaleGestureDetectorOnScaleGestureListenerC54150QxC implements ScaleGestureDetector.OnScaleGestureListener {
    public C53439QHi A00;
    public InterfaceC56033Ruf A01;
    public InterfaceC56017RuN A02;
    public boolean A03;
    public float A04;
    public int A05;
    public int A06;
    public int A07;
    public Float A08;

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        InterfaceC56033Ruf interfaceC56033Ruf = this.A01;
        if (!interfaceC56033Ruf.isConnected() || !this.A03) {
            return false;
        }
        if (!AbstractC50864Ofz.A1a(QYE.A0k, interfaceC56033Ruf.Ae1())) {
            return false;
        }
        float currentSpan = (scaleGestureDetector.getCurrentSpan() - this.A04) / this.A02.getWidth();
        Float f = this.A08;
        if (f != null) {
            interfaceC56033Ruf.DBC(Math.min(1.0f, Math.max(-1.0f, (currentSpan * 2.0f) + f.floatValue())));
        } else {
            interfaceC56033Ruf.D70(null, Math.min(this.A06, Math.max(this.A07, ((int) (currentSpan * (r3 - r2))) + this.A05)));
        }
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        ViewParent parent;
        InterfaceC56033Ruf interfaceC56033Ruf = this.A01;
        boolean z = false;
        if (interfaceC56033Ruf.isConnected() && this.A03) {
            if (AbstractC50864Ofz.A1a(QYE.A0k, interfaceC56033Ruf.Ae1())) {
                View viewBNo = this.A02.BNo();
                z = true;
                if (viewBNo != null && (parent = viewBNo.getParent()) != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                this.A05 = AbstractC50865Og0.A0D(AbstractC53883Qhv.A12, interfaceC56033Ruf.BDS());
                if (AbstractC50864Ofz.A1a(QYE.A0Z, interfaceC56033Ruf.Ae1())) {
                    this.A08 = (Float) interfaceC56033Ruf.BDS().A05(AbstractC53883Qhv.A0u);
                }
                this.A06 = AbstractC50864Ofz.A09(QYE.A0o, interfaceC56033Ruf.Ae1());
                this.A07 = AbstractC50864Ofz.A09(QYE.A0q, interfaceC56033Ruf.Ae1());
                this.A04 = scaleGestureDetector.getCurrentSpan();
                C53439QHi c53439QHi = this.A00;
                if (c53439QHi != null) {
                    c53439QHi.A00.DNB();
                }
            }
        }
        return z;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        C53439QHi c53439QHi = this.A00;
        if (c53439QHi != null) {
            c53439QHi.A00.DNC();
        }
    }
}
