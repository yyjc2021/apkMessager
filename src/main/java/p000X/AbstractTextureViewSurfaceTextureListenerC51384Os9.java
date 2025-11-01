package p000X;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLSurfaceView;
import android.view.TextureView;
import java.lang.ref.WeakReference;

/* renamed from: X.Os9, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractTextureViewSurfaceTextureListenerC51384Os9 extends TextureView implements TextureView.SurfaceTextureListener {
    public static int A08;
    public static final QO3 A09 = new QO3();
    public int A00;
    public GLSurfaceView.Renderer A01;
    public QI5 A02;
    public QGY A03;
    public QAX A04;
    public C55200RcM A05;
    public boolean A06;
    public final WeakReference A07;

    public AbstractTextureViewSurfaceTextureListenerC51384Os9(Context context) {
        super(context, null, 0);
        this.A07 = AbstractC93734aB.A1C(this);
        A08 = AbstractC165637oT.A0C(context).getDeviceConfigurationInfo().reqGlEsVersion;
        setSurfaceTextureListener(this);
    }

    public final void A0L() {
        C55200RcM c55200RcM = this.A05;
        if (c55200RcM != null) {
            QO3 qo3 = A09;
            synchronized (qo3) {
                c55200RcM.A09 = true;
                qo3.notifyAll();
            }
        }
    }

    public final void finalize() {
        int iA03 = C0DX.A03(1961416675);
        C55200RcM c55200RcM = this.A05;
        if (c55200RcM != null) {
            c55200RcM.A03();
        }
        C0DX.A09(-1409276131, iA03);
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        int i;
        int iA06 = C0DX.A06(-426822105);
        super.onAttachedToWindow();
        if (this.A06 && this.A01 != null) {
            C55200RcM c55200RcM = this.A05;
            if (c55200RcM != null) {
                synchronized (A09) {
                    i = c55200RcM.A00;
                }
            } else {
                i = 1;
            }
            C55200RcM c55200RcM2 = new C55200RcM(this.A07);
            if (i != 1) {
                QO3 qo3 = A09;
                synchronized (qo3) {
                    c55200RcM2.A00 = i;
                    qo3.notifyAll();
                }
            }
            c55200RcM2.start();
            this.A05 = c55200RcM2;
        }
        this.A06 = false;
        C0DX.A0C(299535320, iA06);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1059106834);
        C55200RcM c55200RcM = this.A05;
        if (c55200RcM != null) {
            c55200RcM.A03();
        }
        this.A06 = true;
        super.onDetachedFromWindow();
        C0DX.A0C(1234236938, iA06);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        C55200RcM c55200RcM = this.A05;
        if (c55200RcM != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            synchronized (A09) {
                if (c55200RcM.A02 != measuredWidth || c55200RcM.A01 != measuredHeight) {
                    c55200RcM.A02 = measuredWidth;
                    c55200RcM.A01 = measuredHeight;
                    c55200RcM.A05 = true;
                }
            }
        }
    }

    @Override // android.view.TextureView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-1432166682);
        super.onSizeChanged(i, i2, i3, i4);
        getSurfaceTexture();
        C55200RcM c55200RcM = this.A05;
        if (c55200RcM != null) {
            c55200RcM.A04(i, i2);
        }
        C0DX.A0C(-1017020858, iA06);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        C24750yX.A0G(surfaceTexture, 0);
        C55200RcM c55200RcM = this.A05;
        if (c55200RcM != null) {
            QO3 qo3 = A09;
            synchronized (qo3) {
                c55200RcM.A06 = true;
                c55200RcM.A04 = false;
                qo3.notifyAll();
                while (c55200RcM.A0C && !c55200RcM.A04 && !c55200RcM.A03) {
                    try {
                        qo3.wait();
                    } catch (InterruptedException unused) {
                        AnonymousClass001.A16();
                    }
                }
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        C24750yX.A0G(surfaceTexture, 0);
        C55200RcM c55200RcM = this.A05;
        if (c55200RcM == null) {
            return true;
        }
        QO3 qo3 = A09;
        synchronized (qo3) {
            c55200RcM.A06 = false;
            qo3.notifyAll();
            while (!c55200RcM.A0C && !c55200RcM.A03) {
                try {
                    qo3.wait();
                } catch (InterruptedException unused) {
                    AnonymousClass001.A16();
                }
            }
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        C24750yX.A0G(surfaceTexture, 0);
        C55200RcM c55200RcM = this.A05;
        if (c55200RcM != null) {
            c55200RcM.A04(i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        Pb7 pb7 = (Pb7) this;
        C24750yX.A0G(surfaceTexture, 0);
        if (pb7.A1O) {
            pb7.A21.D60(PeM.A02);
            pb7.A1O = false;
        }
    }
}
