package p000X;

import android.graphics.SurfaceTexture;
import android.opengl.Matrix;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes10.dex */
public final class R3B implements InterfaceC22256Aic {
    public SurfaceTexture A00;
    public C9Y1 A01;
    public QKB A02;
    public InterfaceC55637Rm0 A03;
    public C190648yL A04;
    public EnumC52169Pdz A05;
    public QPw A06;
    public Object A07;
    public Object A08;
    public String A09;
    public CountDownLatch A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public float[] A0H;
    public InterfaceC22161Agp A0I;
    public volatile boolean A0J;

    public static final void A00(int i, int i2, float[] fArr, int i3) {
        float f = fArr[i];
        float fAbs = (float) Math.abs(f);
        float f2 = fArr[i2];
        float f3 = 0.0f;
        if (fAbs <= 0.0f || fAbs >= 1.0f || i3 <= 2) {
            return;
        }
        float f4 = i3 - 2;
        float f5 = f2 * (f4 / fAbs);
        if (Math.abs(f5 - 1.0f) < 0.009999999776482582d) {
            fArr[i] = (f * i3) / (i3 - 2);
        } else {
            float f6 = i3;
            if (Math.abs((f6 - f5) - 1.0f) >= 0.009999999776482582d) {
                return;
            }
            fArr[i] = (f * f6) / f4;
            f3 = (fArr[i2] * f6) / (i3 - 1);
        }
        fArr[i2] = f3;
    }

    @Override // p000X.InterfaceC22256Aic
    public InterfaceC55637Rm0 Aey() {
        return this.A03;
    }

    @Override // p000X.InterfaceC22256Aic
    public int Af8() {
        return this.A02.A00;
    }

    @Override // p000X.InterfaceC22256Aic
    public C8DF Apq() {
        SurfaceTexture surfaceTexture;
        synchronized (this.A08) {
            if (!this.A0J && (surfaceTexture = this.A00) != null && this.A0D) {
                Object obj = this.A07;
                if (obj != null) {
                    synchronized (obj) {
                        surfaceTexture.updateTexImage();
                    }
                } else {
                    surfaceTexture.updateTexImage();
                }
            }
        }
        C190648yL c190648yL = this.A04;
        c190648yL.A05(this, this.A06);
        return c190648yL;
    }

    @Override // p000X.InterfaceC22256Aic
    public int AtG() {
        return this.A02.A01;
    }

    @Override // p000X.InterfaceC22256Aic
    public int AtR() {
        return this.A02.A02;
    }

    @Override // p000X.InterfaceC22256Aic
    public String Ax5() {
        return this.A09;
    }

    @Override // p000X.InterfaceC22256Aic
    public long B6v() {
        return this.A03.AMT();
    }

    @Override // p000X.InterfaceC22256Aic
    public int B73() {
        return this.A02.A03;
    }

    @Override // p000X.InterfaceC22256Aic
    public int B7D() {
        return this.A02.A04;
    }

    @Override // p000X.InterfaceC22256Aic
    public EnumC52169Pdz BAg() {
        return this.A05;
    }

    @Override // p000X.InterfaceC22256Aic
    public int BBH(int i) {
        return 0;
    }

    @Override // p000X.InterfaceC22256Aic
    public void BKs(float[] fArr) {
        C24750yX.A0G(fArr, 0);
        if (this.A0E) {
            Matrix.setIdentityM(fArr, 0);
            AbstractC53948Qjf.A03(fArr, -this.A02.A05);
            AbstractC53948Qjf.A01(fArr);
            AbstractC53948Qjf.A03(fArr, 180.0f);
            return;
        }
        SurfaceTexture surfaceTexture = this.A00;
        if (surfaceTexture != null) {
            float[] fArr2 = this.A0H;
            surfaceTexture.getTransformMatrix(fArr2);
            QKB qkb = this.A02;
            int i = qkb.A02;
            int i2 = qkb.A01;
            int i3 = i;
            int i4 = qkb.A05 % 180;
            if (i4 != 0) {
                i3 = i2;
            }
            A00(0, 12, fArr2, i3);
            if (i4 != 0) {
                i2 = i;
            }
            A00(4, 12, fArr2, i2);
            A00(1, 13, fArr2, i3);
            A00(5, 13, fArr2, i2);
        }
        System.arraycopy(this.A0H, 0, fArr, 0, 16);
    }

    @Override // p000X.InterfaceC22256Aic
    public boolean BRr() {
        return false;
    }

    @Override // p000X.InterfaceC22256Aic
    public void BTK(InterfaceC22161Agp interfaceC22161Agp) {
        QPw qPwA00;
        C24750yX.A0G(interfaceC22161Agp, 0);
        interfaceC22161Agp.CzO(this.A01, this);
        this.A0I = interfaceC22161Agp;
        if (this.A0F) {
            if (this.A0E) {
                C53901QiH c53901QiH = new C53901QiH();
                c53901QiH.A03 = 3553;
                qPwA00 = new QPw(c53901QiH);
            } else {
                qPwA00 = C53901QiH.A00();
                if (this.A0C) {
                    SurfaceTexture surfaceTexture = this.A00;
                    if (surfaceTexture != null) {
                        surfaceTexture.detachFromGLContext();
                        surfaceTexture.attachToGLContext(qPwA00.A00);
                        QKB qkb = this.A02;
                        surfaceTexture.setDefaultBufferSize(qkb.A02, qkb.A01);
                        surfaceTexture.updateTexImage();
                    }
                } else {
                    SurfaceTexture surfaceTexture2 = new SurfaceTexture(qPwA00.A00);
                    QKB qkb2 = this.A02;
                    surfaceTexture2.setDefaultBufferSize(qkb2.A02, qkb2.A01);
                    this.A00 = surfaceTexture2;
                }
            }
            this.A06 = qPwA00;
            QKB qkb3 = this.A02;
            qPwA00.A00(qkb3.A02, qkb3.A01);
        }
        this.A0A.countDown();
    }

    @Override // p000X.InterfaceC22256Aic
    public boolean Cq7() {
        return true;
    }

    @Override // p000X.InterfaceC22256Aic
    public boolean Cq8() {
        return !this.A0G;
    }

    @Override // p000X.InterfaceC22256Aic
    public void destroy() {
        release();
        this.A0I = null;
    }

    @Override // p000X.InterfaceC22256Aic
    public void release() {
        if (this.A0F) {
            SurfaceTexture surfaceTexture = this.A00;
            if (surfaceTexture != null) {
                surfaceTexture.setOnFrameAvailableListener(null);
                if (!this.A0B) {
                    surfaceTexture.release();
                }
            }
            QPw qPw = this.A06;
            if (qPw != null) {
                qPw.A01();
            }
            this.A0A = AbstractC50863Ofy.A17();
        }
        this.A00 = null;
        this.A06 = null;
    }
}
