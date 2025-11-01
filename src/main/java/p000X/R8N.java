package p000X;

import android.graphics.SurfaceTexture;
import android.util.Pair;
import android.view.Surface;
import android.view.WindowManager;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes10.dex */
public final class R8N implements InterfaceC56020RuQ {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public C53777Qau A05;
    public boolean A06;
    public final R6Y A07 = new R6Y();
    public final /* synthetic */ C51774P2f A08;

    public R8N(C51774P2f c51774P2f) {
        this.A08 = c51774P2f;
    }

    public static void A00(R8N r8n) {
        if (r8n.A07.A03 != null) {
            final C51774P2f c51774P2f = r8n.A08;
            final int i = r8n.A03;
            final int i2 = r8n.A01;
            final int i3 = r8n.A02;
            final int i4 = r8n.A04;
            final int i5 = r8n.A00;
            final boolean z = r8n.A06;
            c51774P2f.A07.post(new Runnable() { // from class: X.RVs
                public static final String __redex_internal_original_name = "RtcSurfacePipeComponent$$ExternalSyntheticLambda1";

                @Override // java.lang.Runnable
                public final void run() {
                    C51774P2f c51774P2f2 = c51774P2f;
                    int i6 = i;
                    int i7 = i2;
                    int i8 = i3;
                    int i9 = i4;
                    int i10 = i5;
                    boolean z2 = z;
                    boolean z3 = c51774P2f2.A0L;
                    int i11 = c51774P2f2.A00;
                    c51774P2f2.A03 = i6;
                    c51774P2f2.A02 = i7;
                    c51774P2f2.A04 = i8;
                    c51774P2f2.A05 = i9;
                    c51774P2f2.A01 = i10;
                    c51774P2f2.A0M = z2;
                    c51774P2f2.A0L = z3;
                    c51774P2f2.A00 = i11;
                    C51774P2f.A04(c51774P2f2);
                }
            });
        }
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ Pair Anj() {
        return null;
    }

    @Override // p000X.InterfaceC56020RuQ
    public Object B3Q(Q6J q6j) {
        if (q6j == InterfaceC56056Rv4.A00) {
            return this.A07.A00;
        }
        if (q6j == InterfaceC56094Rvj.A00) {
            return this.A08.A0G;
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
        C51774P2f c51774P2f = this.A08;
        if (i9 != c51774P2f.A00) {
            c51774P2f.A00 = i9;
            c51774P2f.A0S = i9 == 7;
            C53777Qau c53777Qau = this.A05;
            if (c53777Qau != null) {
                c51774P2f.CpK(c53777Qau);
                C51774P2f.A05(c51774P2f, this.A05);
            }
        }
        final CountDownLatch countDownLatchA17 = AbstractC50863Ofy.A17();
        boolean z2 = c51774P2f.A0J;
        if (z2) {
            R6Y r6y = this.A07;
            r6y.A01();
            C18960nH.A0E("ar-session", "regular surface used - async");
            r6y.A03 = new SurfaceTexture(0);
        }
        c51774P2f.A07.post(new Runnable() { // from class: X.RQv
            public static final String __redex_internal_original_name = "RtcSurfacePipeComponent$SurfacePipeCoordinatorImpl$$ExternalSyntheticLambda2";

            @Override // java.lang.Runnable
            public final void run() {
                R8N r8n = this.A00;
                CountDownLatch countDownLatch = countDownLatchA17;
                try {
                    C53777Qau c53777Qau2 = r8n.A05;
                    if (c53777Qau2 != null) {
                        C51774P2f.A05(r8n.A08, c53777Qau2);
                    }
                    C51774P2f c51774P2f2 = r8n.A08;
                    if (c51774P2f2.A0J) {
                        R6Y r6y2 = r8n.A07;
                        C51774P2f.A00(r6y2, c51774P2f2);
                        r6y2.A02(c51774P2f2.A07);
                        C51774P2f.A04(c51774P2f2);
                    } else {
                        R6Y r6y3 = r8n.A07;
                        r6y3.A01();
                        C51774P2f.A00(r6y3, c51774P2f2);
                        r6y3.A00();
                    }
                } catch (RuntimeException e) {
                    C18960nH.A0K("RtcSurfacePipeComponent", "Failed to create SurfaceNode: %s", e, AbstractC50863Ofy.A1a(e));
                }
                countDownLatch.countDown();
            }
        });
        if (!z2) {
            try {
                AnonymousClass002.A0I(countDownLatchA17);
            } catch (InterruptedException e) {
                C18960nH.A0K("RtcSurfacePipeComponent", "Timeout when creating SurfaceNode: %s", e, AbstractC50863Ofy.A1a(e));
            }
        }
        A00(this);
        return this.A07.A03;
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ Surface BHF() {
        return null;
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ SurfaceTexture BHG() {
        return null;
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ Surface BHH(int i, int i2, int i3, int i4, int i5, boolean z) {
        return null;
    }

    @Override // p000X.InterfaceC56020RuQ
    public InterfaceC55867RrL BNT() {
        return this.A08.A0H;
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
        this.A08.A06.post(new Runnable() { // from class: X.RQw
            public static final String __redex_internal_original_name = "RtcSurfacePipeComponent$SurfacePipeCoordinatorImpl$$ExternalSyntheticLambda4";

            @Override // java.lang.Runnable
            public final void run() {
                R8N r8n = this.A01;
                int i2 = i;
                int i3 = r8n.A00;
                if (i2 != -1) {
                    i3 = ((((i2 + 45) + HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH) / 90) % 4) * 90;
                }
                int i4 = 0;
                try {
                    WindowManager windowManagerA0X = AbstractC50864Ofz.A0X(((P38) r8n.A08).A00.getContext());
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
                if (r8n.A00 == i3 && r8n.A02 == i4) {
                    return;
                }
                r8n.A00 = i3;
                r8n.A02 = i4;
                R8N.A00(r8n);
            }
        });
    }

    @Override // p000X.InterfaceC56020RuQ
    public void CRe(int i, int i2) {
        final C51774P2f c51774P2f = this.A08;
        c51774P2f.A07.post(new Runnable() { // from class: X.RMy
            public static final String __redex_internal_original_name = "RtcSurfacePipeComponent$SurfacePipeCoordinatorImpl$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() {
                C51774P2f.A04(c51774P2f);
            }
        });
    }

    @Override // p000X.InterfaceC56020RuQ
    public void CRf(SurfaceTexture surfaceTexture, int i, int i2) {
        C53777Qau c53777Qau = this.A05;
        if (c53777Qau == null || c53777Qau.A0C != surfaceTexture) {
            this.A05 = new C53777Qau(surfaceTexture, false);
        }
        final C51774P2f c51774P2f = this.A08;
        C51774P2f.A05(c51774P2f, this.A05);
        c51774P2f.A07.post(new Runnable() { // from class: X.RMz
            public static final String __redex_internal_original_name = "RtcSurfacePipeComponent$SurfacePipeCoordinatorImpl$$ExternalSyntheticLambda3";

            @Override // java.lang.Runnable
            public final void run() {
                C51774P2f.A04(c51774P2f);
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
                C51774P2f.A05(this.A08, c53777Qau2);
            }
            final C51774P2f c51774P2f = this.A08;
            c51774P2f.A07.post(new Runnable() { // from class: X.RMx
                public static final String __redex_internal_original_name = "RtcSurfacePipeComponent$SurfacePipeCoordinatorImpl$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    C51774P2f.A04(c51774P2f);
                }
            });
        }
    }

    @Override // p000X.InterfaceC56020RuQ
    public void CRh(SurfaceTexture surfaceTexture) {
        this.A05 = null;
        C51774P2f.A05(this.A08, null);
    }

    @Override // p000X.InterfaceC56020RuQ
    public void CRi(Surface surface) {
        this.A05 = null;
        C51774P2f.A05(this.A08, null);
    }

    @Override // p000X.InterfaceC56020RuQ
    public void Cn5(SurfaceTexture surfaceTexture) {
        this.A07.A01();
        A00(this);
    }

    @Override // p000X.InterfaceC56020RuQ
    public /* synthetic */ void D3R(boolean z) {
    }

    @Override // p000X.InterfaceC56020RuQ
    public boolean DLo() {
        return true;
    }
}
