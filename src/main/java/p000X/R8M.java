package p000X;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.util.Pair;
import android.view.Surface;
import android.view.WindowManager;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes10.dex */
public final class R8M implements InterfaceC56020RuQ {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public C53777Qau A05;
    public boolean A06;
    public final R6Y A07 = new R6Y();
    public final /* synthetic */ C51775P2g A08;

    public R8M(C51775P2g c51775P2g) {
        this.A08 = c51775P2g;
    }

    public static void A00(R8M r8m) {
        if (r8m.A07.A03 != null) {
            final C51775P2g c51775P2g = r8m.A08;
            final int i = r8m.A03;
            final int i2 = r8m.A01;
            final int i3 = r8m.A02;
            final int i4 = r8m.A04;
            final int i5 = r8m.A00;
            final boolean z = r8m.A06;
            c51775P2g.A0M.post(new Runnable() { // from class: X.RVr
                public static final String __redex_internal_original_name = "BasicSurfacePipeComponent$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    C51775P2g c51775P2g2 = c51775P2g;
                    int i6 = i;
                    int i7 = i2;
                    int i8 = i3;
                    int i9 = i4;
                    int i10 = i5;
                    boolean z2 = z;
                    boolean z3 = c51775P2g2.A0F;
                    int i11 = c51775P2g2.A00;
                    c51775P2g2.A03 = i6;
                    c51775P2g2.A02 = i7;
                    c51775P2g2.A06 = i8;
                    c51775P2g2.A07 = i9;
                    c51775P2g2.A01 = i10;
                    c51775P2g2.A0G = z2;
                    c51775P2g2.A0F = z3;
                    c51775P2g2.A00 = i11;
                    C51775P2g.A03(c51775P2g2);
                }
            });
        }
    }

    @Override // p000X.InterfaceC56020RuQ
    public Pair Anj() {
        return this.A07.A04;
    }

    @Override // p000X.InterfaceC56020RuQ
    public Object B3Q(Q6J q6j) {
        if (q6j == InterfaceC56056Rv4.A00) {
            return this.A07.A00;
        }
        if (q6j == InterfaceC56094Rvj.A00) {
            return this.A08.A0S;
        }
        return null;
    }

    @Override // p000X.InterfaceC56020RuQ
    public C52595Pq2 B5S() {
        return null;
    }

    @Override // p000X.InterfaceC56020RuQ
    public SurfaceTexture BHE(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        this.A03 = i;
        this.A01 = i2;
        this.A02 = i6;
        this.A04 = i4;
        this.A00 = i5;
        this.A06 = AnonymousClass001.A1P(i7, 1);
        int i9 = i8 != 7 ? 0 : 7;
        C51775P2g c51775P2g = this.A08;
        if (i9 != c51775P2g.A00) {
            c51775P2g.A00 = i9;
            c51775P2g.A0V = i9 == 7;
            C53777Qau c53777Qau = this.A05;
            if (c53777Qau != null) {
                c51775P2g.A08.AyT().Com(0, c53777Qau);
                C51775P2g.A04(c51775P2g, this.A05);
            }
        }
        final CountDownLatch countDownLatchA17 = AbstractC50863Ofy.A17();
        boolean z2 = c51775P2g.A0T;
        if (z2) {
            R6Y r6y = this.A07;
            r6y.A01();
            C18960nH.A0E("ar-session", "regular surface used - async");
            r6y.A03 = new SurfaceTexture(0);
        }
        c51775P2g.A0M.post(new Runnable() { // from class: X.RQr
            public static final String __redex_internal_original_name = "BasicSurfacePipeComponent$SurfacePipeCoordinatorImpl$$ExternalSyntheticLambda2";

            @Override // java.lang.Runnable
            public final void run() {
                R8M r8m = this.A00;
                CountDownLatch countDownLatch = countDownLatchA17;
                try {
                    C53777Qau c53777Qau2 = r8m.A05;
                    if (c53777Qau2 != null) {
                        C51775P2g.A04(r8m.A08, c53777Qau2);
                    }
                    C51775P2g c51775P2g2 = r8m.A08;
                    if (c51775P2g2.A0T) {
                        R6Y r6y2 = r8m.A07;
                        C51775P2g.A00(C51793P2y.A00(r6y2), c51775P2g2);
                        r6y2.A02(c51775P2g2.A0M);
                        C51775P2g.A03(c51775P2g2);
                    } else {
                        R6Y r6y3 = r8m.A07;
                        r6y3.A01();
                        C51775P2g.A00(C51793P2y.A00(r6y3), c51775P2g2);
                        r6y3.A00();
                    }
                } catch (RuntimeException e) {
                    C18960nH.A0K("BasicSurfacePipeComponent", "Failed to create SurfaceNode: %s", e, AbstractC50863Ofy.A1a(e));
                }
                countDownLatch.countDown();
            }
        });
        if (!z2) {
            try {
                AnonymousClass002.A0I(countDownLatchA17);
            } catch (InterruptedException e) {
                C18960nH.A0K("BasicSurfacePipeComponent", "Timeout when creating SurfaceNode: %s", e, AbstractC50863Ofy.A1a(e));
            }
        }
        A00(this);
        R6Y r6y2 = this.A07;
        r6y2.A07 = Boolean.valueOf(z);
        r6y2.A04 = null;
        r6y2.A06 = null;
        return r6y2.A03;
    }

    @Override // p000X.InterfaceC56020RuQ
    public Surface BHF() {
        return null;
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ SurfaceTexture BHG() {
        return null;
    }

    @Override // p000X.InterfaceC56020RuQ
    public Surface BHH(int i, int i2, int i3, int i4, int i5, boolean z) {
        C51775P2g c51775P2g = this.A08;
        if (c51775P2g.A0C == null || !C51775P2g.A05(c51775P2g)) {
            return null;
        }
        return c51775P2g.A0C.A00(i, i2, i3, i4, i5, z);
    }

    @Override // p000X.InterfaceC56020RuQ
    public InterfaceC55867RrL BNT() {
        C51775P2g c51775P2g = this.A08;
        QSH qsh = c51775P2g.A0C;
        if (qsh != null) {
            qsh.A05();
        }
        return c51775P2g.A0E;
    }

    @Override // p000X.InterfaceC56020RuQ
    public void Bsv(int i) {
        if (this.A02 != i) {
            this.A02 = i;
            A00(this);
        }
    }

    @Override // p000X.InterfaceC56020RuQ
    public void C0S(final int i) {
        Handler handler = this.A08.A0L;
        if (handler != null) {
            handler.post(new Runnable() { // from class: X.RQs
                public static final String __redex_internal_original_name = "BasicSurfacePipeComponent$SurfacePipeCoordinatorImpl$$ExternalSyntheticLambda4";

                @Override // java.lang.Runnable
                public final void run() {
                    R8M r8m = this.A01;
                    int i2 = i;
                    int i3 = r8m.A00;
                    if (i2 != -1) {
                        i3 = ((((i2 + 45) + HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH) / 90) % 4) * 90;
                    }
                    int i4 = 0;
                    try {
                        WindowManager windowManagerA0X = AbstractC50864Ofz.A0X(((P38) r8m.A08).A00.getContext());
                        if (windowManagerA0X != null) {
                            int rotation = windowManagerA0X.getDefaultDisplay().getRotation();
                            if (rotation == 1) {
                                i4 = 90;
                            } else if (rotation == 2) {
                                i4 = 180;
                            } else if (rotation == 3) {
                                i4 = 270;
                            }
                        }
                    } catch (RuntimeException unused) {
                    }
                    if (r8m.A00 == i3 && r8m.A02 == i4) {
                        return;
                    }
                    r8m.A00 = i3;
                    r8m.A02 = i4;
                    R8M.A00(r8m);
                }
            });
        }
    }

    @Override // p000X.InterfaceC56020RuQ
    public void CRe(int i, int i2) {
        final C51775P2g c51775P2g = this.A08;
        c51775P2g.A05 = i;
        c51775P2g.A04 = i2;
        c51775P2g.A0M.post(new Runnable() { // from class: X.RMr
            public static final String __redex_internal_original_name = "BasicSurfacePipeComponent$SurfacePipeCoordinatorImpl$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() {
                C51775P2g.A03(c51775P2g);
            }
        });
    }

    @Override // p000X.InterfaceC56020RuQ
    public void CRf(SurfaceTexture surfaceTexture, int i, int i2) {
        C53777Qau c53777Qau = this.A05;
        if (c53777Qau == null || (surfaceTexture != null && c53777Qau.A0C != surfaceTexture)) {
            C53777Qau c53777Qau2 = new C53777Qau(surfaceTexture, false);
            this.A05 = c53777Qau2;
            C51775P2g.A04(this.A08, c53777Qau2);
        }
        final C51775P2g c51775P2g = this.A08;
        c51775P2g.A05 = i;
        c51775P2g.A04 = i2;
        c51775P2g.A0M.post(new Runnable() { // from class: X.RMq
            public static final String __redex_internal_original_name = "BasicSurfacePipeComponent$SurfacePipeCoordinatorImpl$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                C51775P2g.A03(c51775P2g);
            }
        });
    }

    @Override // p000X.InterfaceC56020RuQ
    public void CRg(Surface surface, int i, int i2) {
        if (surface != null) {
            C53777Qau c53777Qau = this.A05;
            if (c53777Qau == null || c53777Qau.A00() != surface) {
                C53777Qau c53777Qau2 = new C53777Qau(surface, false);
                this.A05 = c53777Qau2;
                C51775P2g.A04(this.A08, c53777Qau2);
            }
            final C51775P2g c51775P2g = this.A08;
            c51775P2g.A05 = i;
            c51775P2g.A04 = i2;
            c51775P2g.A0M.post(new Runnable() { // from class: X.RMs
                public static final String __redex_internal_original_name = "BasicSurfacePipeComponent$SurfacePipeCoordinatorImpl$$ExternalSyntheticLambda3";

                @Override // java.lang.Runnable
                public final void run() {
                    C51775P2g.A03(c51775P2g);
                }
            });
        }
    }

    @Override // p000X.InterfaceC56020RuQ
    public void CRh(SurfaceTexture surfaceTexture) {
        this.A05 = null;
        C51775P2g.A04(this.A08, null);
    }

    @Override // p000X.InterfaceC56020RuQ
    public void CRi(Surface surface) {
        this.A05 = null;
        C51775P2g.A04(this.A08, null);
    }

    @Override // p000X.InterfaceC56020RuQ
    public void Cn5(SurfaceTexture surfaceTexture) {
        this.A07.A01();
        A00(this);
        QSH qsh = this.A08.A0C;
        if (qsh != null) {
            qsh.A03();
        }
    }

    @Override // p000X.InterfaceC56020RuQ
    public void D3R(boolean z) {
        C53777Qau c53777Qau = this.A05;
        if (c53777Qau != null) {
            c53777Qau.A0D = z;
        }
    }

    @Override // p000X.InterfaceC56020RuQ
    public boolean DLo() {
        return true;
    }
}
