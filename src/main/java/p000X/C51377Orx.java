package p000X;

import android.view.ScaleGestureDetector;
import android.view.ViewParent;

/* renamed from: X.Orx, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51377Orx extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public Float A04;
    public final /* synthetic */ TextureViewSurfaceTextureListenerC51385OsA A05;

    public C51377Orx(TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA) {
        this.A05 = textureViewSurfaceTextureListenerC51385OsA;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA = this.A05;
        InterfaceC56033Ruf interfaceC56033Ruf = textureViewSurfaceTextureListenerC51385OsA.A0Q;
        if (!interfaceC56033Ruf.isConnected() || !textureViewSurfaceTextureListenerC51385OsA.A0C) {
            return false;
        }
        if (!AbstractC50864Ofz.A1a(QYE.A0k, interfaceC56033Ruf.Ae1())) {
            return false;
        }
        float currentSpan = (scaleGestureDetector.getCurrentSpan() - this.A00) / textureViewSurfaceTextureListenerC51385OsA.getWidth();
        Float f = this.A04;
        if (f != null) {
            interfaceC56033Ruf.DBC(Math.min(1.0f, Math.max(-1.0f, (currentSpan * 2.0f) + f.floatValue())));
        } else {
            interfaceC56033Ruf.D70(null, Math.min(this.A02, Math.max(this.A03, ((int) (currentSpan * (r3 - r2))) + this.A01)));
        }
        return true;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA = this.A05;
        InterfaceC56033Ruf interfaceC56033Ruf = textureViewSurfaceTextureListenerC51385OsA.A0Q;
        boolean z = false;
        if (interfaceC56033Ruf.isConnected() && textureViewSurfaceTextureListenerC51385OsA.A0C) {
            if (AbstractC50864Ofz.A1a(QYE.A0k, interfaceC56033Ruf.Ae1())) {
                ViewParent parent = textureViewSurfaceTextureListenerC51385OsA.getParent();
                z = true;
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                this.A01 = AbstractC50865Og0.A0D(AbstractC53883Qhv.A12, interfaceC56033Ruf.BDS());
                if (AbstractC50864Ofz.A1a(QYE.A0Z, interfaceC56033Ruf.Ae1())) {
                    this.A04 = (Float) interfaceC56033Ruf.BDS().A05(AbstractC53883Qhv.A0u);
                }
                this.A02 = AbstractC50864Ofz.A09(QYE.A0o, interfaceC56033Ruf.Ae1());
                this.A03 = AbstractC50864Ofz.A09(QYE.A0q, interfaceC56033Ruf.Ae1());
                this.A00 = scaleGestureDetector.getCurrentSpan();
            }
        }
        return z;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
    }
}
