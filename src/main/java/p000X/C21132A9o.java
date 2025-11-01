package p000X;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;

/* renamed from: X.A9o */
/* loaded from: classes5.dex */
public final class C21132A9o implements InterfaceC22256Aic, InterfaceC21932Acr {
    public C9Y1 A00;
    public InterfaceC55637Rm0 A01;
    public C190648yL A02;
    public C190648yL A03;
    public EnumC52169Pdz A04;
    public QZg A05;
    public AbstractC51048OjA A06;
    public InterfaceC55907Rs9 A07;
    public QPw A08;
    public InterfaceC56158Rwx A09;
    public C8D8 A0A;
    public Object A0B;
    public String A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public float[] A0G;
    public int A0H;
    public volatile Surface A0I;
    public volatile Surface A0J;
    public volatile A70 A0K;
    public volatile QKB A0L;
    public volatile InterfaceC22161Agp A0M;
    public volatile boolean A0N;
    public volatile Handler A0O;

    @Override // p000X.InterfaceC22256Aic
    public InterfaceC55637Rm0 Aey() {
        return this.A01;
    }

    @Override // p000X.InterfaceC22256Aic
    public int Af8() {
        return this.A0L.A00;
    }

    @Override // p000X.InterfaceC22256Aic
    public C8DF Apq() {
        int i;
        InterfaceC56158Rwx interfaceC56158Rwx;
        A70 a70;
        long timestamp;
        AbstractC51048OjA abstractC51048OjA;
        C190648yL c190648yL;
        int i2;
        AnonymousClass066.A00(this.A08);
        C0T6.A01("getFrame", 1808078228);
        try {
            try {
                a70 = this.A0K;
            } catch (RuntimeException e) {
                int i3 = this.A0H + 1;
                this.A0H = i3;
                if (i3 == 1 && (interfaceC56158Rwx = this.A09) != null) {
                    interfaceC56158Rwx.DBO("TextureVideoInput::getFrame", e, true);
                }
                if (this.A0H >= 10) {
                    throw e;
                }
                i = 1044036461;
            }
            if (a70 == null) {
                c190648yL = this.A03;
                i2 = -710820308;
            } else {
                C0T6.A01("copyFrame", -1860196744);
                AnonymousClass066.A00(this.A08);
                if (!this.A0E || this.A0J == null) {
                    QZg qZg = this.A05;
                    if (qZg != null) {
                        qZg.A01();
                        this.A05 = null;
                    }
                } else if (B6v() != 0 && !this.A0N) {
                    if (this.A0A == null) {
                        C8D8 c8d8 = new C8D8(true);
                        this.A0A = c8d8;
                        c8d8.CYc(this.A07);
                    }
                    int i4 = this.A0L.A02;
                    int i5 = this.A0L.A01;
                    QZg qZg2 = this.A05;
                    if (qZg2 != null) {
                        if (qZg2.A02 != i4 || qZg2.A01 != i5) {
                            qZg2.A01();
                            this.A05 = null;
                        }
                        GLES20.glBindFramebuffer(36160, qZg2.A00);
                        QZg qZg3 = this.A05;
                        GLES20.glViewport(0, 0, qZg3.A02, qZg3.A01);
                        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
                        GLES20.glClear(16640);
                        C190648yL c190648yL2 = this.A02;
                        c190648yL2.A05(this, this.A08);
                        this.A0A.C24(c190648yL2, 0L);
                        GLES20.glBindFramebuffer(36160, 0);
                        this.A03.A01(this.A05.A03, null, null, null, ((C8DF) c190648yL2).A00);
                    }
                    qZg2 = new QZg(i4, i5);
                    this.A05 = qZg2;
                    GLES20.glBindFramebuffer(36160, qZg2.A00);
                    QZg qZg32 = this.A05;
                    GLES20.glViewport(0, 0, qZg32.A02, qZg32.A01);
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
                    GLES20.glClear(16640);
                    C190648yL c190648yL22 = this.A02;
                    c190648yL22.A05(this, this.A08);
                    this.A0A.C24(c190648yL22, 0L);
                    GLES20.glBindFramebuffer(36160, 0);
                    this.A03.A01(this.A05.A03, null, null, null, ((C8DF) c190648yL22).A00);
                }
                C0T6.A00(-1225627957);
                Object obj = a70.A02;
                synchronized (obj) {
                    try {
                        SurfaceTexture surfaceTexture = a70.A00;
                        if (surfaceTexture != null) {
                            surfaceTexture.updateTexImage();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                synchronized (obj) {
                    try {
                        SurfaceTexture surfaceTexture2 = a70.A00;
                        timestamp = surfaceTexture2 != null ? surfaceTexture2.getTimestamp() : 0L;
                    } finally {
                    }
                }
                if (timestamp != 0) {
                    C0T6.A01("copyPreviewFrame", -2022064914);
                    AnonymousClass066.A00(this.A08);
                    InterfaceC22161Agp interfaceC22161Agp = this.A0M;
                    if (interfaceC22161Agp != null) {
                        Surface surface = this.A0J;
                        if (surface == null) {
                            AbstractC51048OjA abstractC51048OjA2 = this.A06;
                            if (abstractC51048OjA2 != null) {
                                abstractC51048OjA2.A02();
                                this.A06 = null;
                                this.A0I = null;
                            }
                        } else {
                            if (surface != this.A0I && (abstractC51048OjA = this.A06) != null) {
                                abstractC51048OjA.A02();
                                this.A06 = null;
                                this.A0I = null;
                            }
                            C8DN c8dnAkx = interfaceC22161Agp.Akx();
                            if (c8dnAkx != null) {
                                if (this.A0A == null) {
                                    C8D8 c8d82 = new C8D8(true);
                                    this.A0A = c8d82;
                                    c8d82.CYc(this.A07);
                                }
                                if (this.A06 == null) {
                                    this.A06 = c8dnAkx.A08(surface);
                                    this.A0I = surface;
                                }
                                this.A06.A05();
                                GLES20.glViewport(0, 0, this.A06.A01(), this.A06.A00());
                                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
                                GLES20.glClear(16640);
                                C190648yL c190648yL3 = this.A02;
                                c190648yL3.A01(this.A08, this.A0G, null, null, B6v());
                                this.A0A.C24(c190648yL3, 0L);
                                this.A06.A04(((C8DF) c190648yL3).A00);
                                this.A06.A03();
                            }
                        }
                    }
                    C0T6.A00(-1940969362);
                    this.A0H = 0;
                    i = -2002040914;
                    C0T6.A00(i);
                    if (this.A0E && this.A0J != null && !this.A0N) {
                        return this.A03;
                    }
                    this.A0N = false;
                    C190648yL c190648yL4 = this.A03;
                    c190648yL4.A05(this, this.A08);
                    return c190648yL4;
                }
                c190648yL = this.A03;
                i2 = -135253848;
            }
            C0T6.A00(i2);
            return c190648yL;
        } catch (Throwable th2) {
            C0T6.A00(-998966424);
            throw th2;
        }
    }

    @Override // p000X.InterfaceC22256Aic
    public int AtG() {
        return this.A0L.A01;
    }

    @Override // p000X.InterfaceC22256Aic
    public int AtR() {
        return this.A0L.A02;
    }

    @Override // p000X.InterfaceC22256Aic
    public String Ax5() {
        return this.A0C;
    }

    @Override // p000X.InterfaceC22256Aic
    public final long B6v() {
        long timestamp;
        A70 a70 = this.A0K;
        if (a70 == null) {
            return 0L;
        }
        synchronized (a70.A02) {
            SurfaceTexture surfaceTexture = a70.A00;
            timestamp = surfaceTexture != null ? surfaceTexture.getTimestamp() : 0L;
        }
        return timestamp;
    }

    @Override // p000X.InterfaceC22256Aic
    public int B73() {
        return this.A0L.A03;
    }

    @Override // p000X.InterfaceC22256Aic
    public int B7D() {
        return this.A0L.A04;
    }

    @Override // p000X.InterfaceC22256Aic
    public final EnumC52169Pdz BAg() {
        return this.A04;
    }

    @Override // p000X.InterfaceC22256Aic
    public int BBH(int i) {
        A70 a70 = this.A0K;
        if (a70 == null) {
            return 0;
        }
        InterfaceC22263Aij interfaceC22263Aij = a70.A03.A07;
        if (interfaceC22263Aij != null) {
            return interfaceC22263Aij.B9c();
        }
        throw AnonymousClass001.A0P("Camera not ready.");
    }

    @Override // p000X.InterfaceC22256Aic
    public final void BKs(float[] fArr) {
        A70 a70 = this.A0K;
        if (a70 == null) {
            Matrix.setIdentityM(fArr, 0);
            return;
        }
        synchronized (a70.A02) {
            SurfaceTexture surfaceTexture = a70.A00;
            if (surfaceTexture != null) {
                surfaceTexture.getTransformMatrix(fArr);
            } else {
                Matrix.setIdentityM(fArr, 0);
            }
        }
    }

    @Override // p000X.InterfaceC22256Aic
    public final boolean BRr() {
        return this.A0D;
    }

    @Override // p000X.InterfaceC22256Aic
    public void BTK(InterfaceC22161Agp interfaceC22161Agp) {
        QPw qPw;
        synchronized (this.A0B) {
            this.A0N = true;
            interfaceC22161Agp.CzO(this.A00, this);
            if (C53841Qh7.A00()) {
                qPw = new C51740Ozi();
            } else {
                C53901QiH c53901QiH = new C53901QiH();
                c53901QiH.A03 = 36197;
                qPw = new QPw(c53901QiH);
            }
            this.A08 = qPw;
            qPw.A00(this.A0L.A02, this.A0L.A01);
            this.A0M = interfaceC22161Agp;
            A70 a70 = this.A0K;
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null) {
                this.A0O = new Handler(looperMyLooper);
            }
            if (a70 != null) {
                QPw qPw2 = C53841Qh7.A00() ? ((C51740Ozi) this.A08).A00 : this.A08;
                synchronized (a70.A02) {
                    SurfaceTexture surfaceTexture = a70.A00;
                    if (surfaceTexture != null) {
                        surfaceTexture.release();
                        a70.A00 = null;
                    }
                    SurfaceTexture surfaceTexture2 = new SurfaceTexture(qPw2.A00);
                    a70.A00 = surfaceTexture2;
                    surfaceTexture2.setOnFrameAvailableListener(a70);
                }
                A6J.A00(null, a70.A03, qPw2);
            }
        }
    }

    @Override // p000X.InterfaceC22256Aic
    public final boolean Cq7() {
        return this.A0F;
    }

    @Override // p000X.InterfaceC22256Aic
    public final boolean Cq8() {
        return !this.A0F;
    }

    @Override // p000X.InterfaceC21932Acr
    public void D3g(QKB qkb) {
        this.A0L = qkb;
        QPw qPw = this.A08;
        if (qPw != null) {
            qPw.A00(this.A0L.A02, this.A0L.A01);
        }
    }

    @Override // p000X.InterfaceC22256Aic
    public void destroy() {
        release();
        A70 a70 = this.A0K;
        if (a70 != null) {
            A6J a6j = a70.A03;
            a6j.A0U = null;
            A70.A00(a70);
            A6J.A04(a6j);
        }
    }

    @Override // p000X.InterfaceC22256Aic
    public void release() {
        synchronized (this.A0B) {
            QZg qZg = this.A05;
            if (qZg != null) {
                qZg.A01();
                this.A05 = null;
            }
            AbstractC51048OjA abstractC51048OjA = this.A06;
            if (abstractC51048OjA != null) {
                abstractC51048OjA.A02();
                this.A06 = null;
                this.A0I = null;
            }
            C8D8 c8d8 = this.A0A;
            if (c8d8 != null) {
                c8d8.CYe();
                this.A0A = null;
            }
            if (this.A08 != null) {
                A70 a70 = this.A0K;
                if (a70 != null) {
                    A6J a6j = a70.A03;
                    a6j.A0U = null;
                    A70.A00(a70);
                    A6J.A03(a6j);
                }
                this.A08.A01();
                this.A08 = null;
            }
            this.A0O = null;
        }
    }
}
