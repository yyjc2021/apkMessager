package p000X;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.SurfaceView;
import java.util.List;

/* renamed from: X.P2g */
/* loaded from: classes10.dex */
public final class C51775P2g extends P38 implements InterfaceC56152Rwr {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public InterfaceC56149Rwo A08;
    public InterfaceC55685Rmm A09;
    public InterfaceC55933Rsk A0A;
    public InterfaceC55686Rmn A0B;
    public QSH A0C;
    public InterfaceC56157Rww A0D;
    public InterfaceC55867RrL A0E;
    public boolean A0F;
    public boolean A0G;
    public InterfaceC55911RsD A0H;
    public InterfaceC55684Rml A0I;
    public InterfaceC22331Ajs A0J;
    public boolean A0K;
    public final Handler A0L;
    public final Handler A0M;
    public final QYK A0N;
    public final InterfaceC56158Rwx A0O;
    public final R8M A0P;
    public final C8F9 A0Q;
    public final C8F9 A0R;
    public final InterfaceC56094Rvj A0S;
    public final boolean A0T;
    public volatile InterfaceC55934Rsl A0U;
    public volatile boolean A0V;
    public volatile C53777Qau A0W;

    public C51775P2g(InterfaceC56103Rvt interfaceC56103Rvt, boolean z, boolean z2) {
        super(interfaceC56103Rvt);
        this.A0Q = AbstractC50863Ofy.A0U();
        this.A0R = AbstractC50863Ofy.A0U();
        this.A00 = 0;
        QSt qSt = InterfaceC56062RvB.A00;
        QYK qyk = new QYK();
        InterfaceC56103Rvt interfaceC56103Rvt2 = ((P38) this).A00;
        this.A0N = (QYK) InterfaceC56103Rvt.A03(qSt, interfaceC56103Rvt2, qyk);
        this.A0M = AbstractC52943Pw5.A00(interfaceC56103Rvt);
        Q6E q6e = InterfaceC56157Rww.A00;
        this.A0L = interfaceC56103Rvt2.BVy(q6e) ? InterfaceC56103Rvt.A00(interfaceC56103Rvt2, q6e) : null;
        Q6E q6e2 = InterfaceC56158Rwx.A00;
        this.A0O = interfaceC56103Rvt2.BVy(q6e2) ? InterfaceC56103Rvt.A02(interfaceC56103Rvt2, q6e2) : null;
        this.A0P = new R8M(this);
        this.A0T = z;
        this.A0F = z2;
        this.A0S = AnonymousClass001.A1U(InterfaceC56103Rvt.A03(InterfaceC56058Rv6.A02, interfaceC56103Rvt2, false)) ? new R84() : new R83();
    }

    public static void A00(InterfaceC55911RsD interfaceC55911RsD, C51775P2g c51775P2g) {
        if (c51775P2g.A0M.getLooper() != Looper.myLooper()) {
            throw AnonymousClass001.A0P("getInputTextureId() must be called at SurfacePipe thread.");
        }
        if (!(interfaceC55911RsD instanceof InterfaceC55684Rml)) {
            throw AnonymousClass002.A05(interfaceC55911RsD, "glInput must implement GlInputUpdateAware interface: ", AnonymousClass001.A0k());
        }
        c51775P2g.A0H = interfaceC55911RsD;
        InterfaceC55685Rmm c54447R6f = c51775P2g.A09;
        if (c54447R6f == null) {
            c54447R6f = new C54447R6f(c51775P2g, 2);
            c51775P2g.A09 = c54447R6f;
        }
        interfaceC55911RsD.D1y(c54447R6f);
        c51775P2g.A0I = (InterfaceC55684Rml) interfaceC55911RsD;
        c51775P2g.A08.AyT().D04(new R6B(c51775P2g.A0N, null, c51775P2g.A0H, false, false), 0);
    }

    public static void A01(C51775P2g c51775P2g) {
        A04(c51775P2g, null);
        P3F p3f = InterfaceC56151Rwq.A00;
        if (((P38) c51775P2g).A00.BVx(p3f)) {
            InterfaceC56151Rwq interfaceC56151Rwq = (InterfaceC56151Rwq) c51775P2g.A0D(p3f);
            InterfaceC55933Rsk c54453R6m = c51775P2g.A0A;
            if (c54453R6m == null) {
                c54453R6m = new C54453R6m(c51775P2g, 7);
                c51775P2g.A0A = c54453R6m;
            }
            interfaceC56151Rwq.CpQ(c54453R6m);
        }
        InterfaceC55934Rsl interfaceC55934Rsl = c51775P2g.A0U;
        if (interfaceC55934Rsl != null) {
            interfaceC55934Rsl.stop();
        }
        QSH qsh = c51775P2g.A0C;
        if (qsh != null) {
            qsh.A02();
        }
    }

    public static void A02(C51775P2g c51775P2g) {
        P3F p3f = InterfaceC56151Rwq.A00;
        if (((P38) c51775P2g).A00.BVx(p3f)) {
            InterfaceC56151Rwq interfaceC56151Rwq = (InterfaceC56151Rwq) c51775P2g.A0D(p3f);
            InterfaceC55933Rsk c54453R6m = c51775P2g.A0A;
            if (c54453R6m == null) {
                c54453R6m = new C54453R6m(c51775P2g, 7);
                c51775P2g.A0A = c54453R6m;
            }
            interfaceC56151Rwq.A7M(c54453R6m);
        }
        InterfaceC55934Rsl interfaceC55934Rsl = c51775P2g.A0U;
        if (interfaceC55934Rsl != null) {
            InterfaceC55686Rmn c54454R6n = c51775P2g.A0B;
            if (c54454R6n == null) {
                c54454R6n = new C54454R6n(c51775P2g, 4);
                c51775P2g.A0B = c54454R6n;
            }
            interfaceC55934Rsl.DBf(c54454R6n);
        }
    }

    public static void A03(C51775P2g c51775P2g) {
        int i;
        int i2;
        int i3;
        InterfaceC55684Rml interfaceC55684Rml;
        int i4 = c51775P2g.A03;
        if (i4 == 0 || (i = c51775P2g.A02) == 0 || (i2 = c51775P2g.A05) == 0 || (i3 = c51775P2g.A04) == 0 || (interfaceC55684Rml = c51775P2g.A0I) == null) {
            return;
        }
        int i5 = i4;
        if (c51775P2g.A07 % 180 != 0) {
            i5 = i;
            i = i4;
        }
        int i6 = c51775P2g.A06;
        int i7 = i2;
        int i8 = i3;
        if (i6 % 180 != 0) {
            i7 = i3;
            i8 = i2;
        }
        C53554QNu c53554QNuDIF = interfaceC55684Rml.DIF(i5, i, i7, i8, i6, c51775P2g.A0F ? c51775P2g.A01 : 0, c51775P2g.A00, c51775P2g.A0G);
        C53777Qau c53777Qau = c51775P2g.A0W;
        if (c53777Qau != null) {
            c53777Qau.A07 = c51775P2g.A06;
        }
        c51775P2g.A08.DIl(0, c53554QNuDIF.A01, c53554QNuDIF.A00, i2, i3, c51775P2g.A0G);
        int i9 = c51775P2g.A05;
        int i10 = c51775P2g.A04;
        int i11 = c51775P2g.A06;
        int i12 = c51775P2g.A0F ? c51775P2g.A01 : 0;
        if (i9 == 0 || i10 == 0) {
            return;
        }
        List list = c51775P2g.A0Q.A00;
        int size = list.size();
        for (int i13 = 0; i13 < size; i13++) {
            ((InterfaceC55688Rmp) list.get(i13)).CIt(i9, i10, i11, i12);
        }
    }

    public static void A04(C51775P2g c51775P2g, C53777Qau c53777Qau) {
        int i;
        SurfaceView surfaceView;
        C53777Qau c53777Qau2 = c51775P2g.A0W;
        if (c53777Qau2 != null && c53777Qau2 != c53777Qau) {
            c51775P2g.A08.AyT().Com(0, c53777Qau2);
        }
        c51775P2g.A0W = c53777Qau;
        if (c53777Qau != null) {
            R6V r6v = new R6V(c51775P2g);
            QYK qyk = c51775P2g.A0N;
            InterfaceC56158Rwx interfaceC56158Rwx = c51775P2g.A0O;
            R6H r6h = new R6H(interfaceC56158Rwx != null ? interfaceC56158Rwx.B0z() : null, qyk, r6v, c53777Qau);
            if (c51775P2g.A0V) {
                QSt qSt = InterfaceC56062RvB.A07;
                InterfaceC56103Rvt interfaceC56103Rvt = ((P38) c51775P2g).A00;
                if (!AnonymousClass001.A1U(InterfaceC56103Rvt.A03(qSt, interfaceC56103Rvt, false)) || Build.VERSION.SDK_INT < 34 || (surfaceView = (SurfaceView) interfaceC56103Rvt.Afr(QDK.A02)) == null || !QY1.A00.A00(surfaceView)) {
                    i = 3;
                } else {
                    i = 7;
                    r6h.A00 = 7;
                }
                r6h.A01 = i;
            }
            r6h.A09 = true;
            c51775P2g.A08.AyT().A65(r6h, 0);
        }
    }

    public static boolean A05(C51775P2g c51775P2g) {
        if (c51775P2g.A0C == null) {
            return false;
        }
        Object objAfq = ((P38) c51775P2g).A00.Afq(AbstractC53361QDt.A08);
        return AnonymousClass001.A1U(objAfq != null ? objAfq : false);
    }

    @Override // p000X.AbstractC54466R6z
    public void A0C() {
        Q6E q6e = InterfaceC22331Ajs.A00;
        InterfaceC56103Rvt interfaceC56103Rvt = ((P38) this).A00;
        this.A0J = interfaceC56103Rvt.BVy(q6e) ? (InterfaceC22331Ajs) interfaceC56103Rvt.AfK(q6e) : null;
        this.A0D = (InterfaceC56157Rww) interfaceC56103Rvt.AfK(InterfaceC56157Rww.A00);
        this.A08 = (InterfaceC56149Rwo) A0D(InterfaceC56149Rwo.A01);
        this.A0U = ((InterfaceC56145Rwk) A0D(InterfaceC56145Rwk.A00)).B9a();
    }

    @Override // p000X.InterfaceC56152Rwr
    public boolean A7B(C53777Qau c53777Qau) {
        return A7E(null, c53777Qau);
    }

    @Override // p000X.InterfaceC56152Rwr
    public boolean A7E(InterfaceC55687Rmo interfaceC55687Rmo, C53777Qau c53777Qau) {
        if (this.A0C != null && A05(this) && this.A0K) {
            this.A0C.A06(new C53438QHh(interfaceC55687Rmo, this), c53777Qau);
            return true;
        }
        A05(this);
        R6X r6x = interfaceC55687Rmo != null ? new R6X(interfaceC55687Rmo, this) : null;
        QYK qyk = this.A0N;
        InterfaceC56158Rwx interfaceC56158Rwx = this.A0O;
        R6H r6h = new R6H(interfaceC56158Rwx != null ? interfaceC56158Rwx.B0z() : null, qyk, r6x, c53777Qau);
        if (this.A0V) {
            r6h.A00 = 7;
            r6h.A01 = 7;
        }
        r6h.A09 = true;
        this.A08.AyT().A65(r6h, 0);
        return false;
    }

    @Override // p000X.InterfaceC56152Rwr
    public void A7O(QFS qfs) {
        this.A0R.A01(qfs);
    }

    @Override // p000X.InterfaceC56152Rwr
    public void A7j(InterfaceC55688Rmp interfaceC55688Rmp) {
        if (this.A0Q.A01(interfaceC55688Rmp)) {
            int i = this.A05;
            int i2 = this.A04;
            int i3 = this.A06;
            int i4 = this.A0F ? this.A01 : 0;
            if (i <= 0 || i2 <= 0) {
                return;
            }
            interfaceC55688Rmp.CIt(i, i2, i3, i4);
        }
    }

    @Override // p000X.InterfaceC56160Rwz
    public P3F Aur() {
        return InterfaceC56152Rwr.A00;
    }

    @Override // p000X.InterfaceC56152Rwr
    public InterfaceC56020RuQ BHK() {
        return this.A0P;
    }

    @Override // p000X.InterfaceC56152Rwr
    public QSH BNb() {
        return this.A0C;
    }

    @Override // p000X.InterfaceC56152Rwr
    public boolean BRu() {
        InterfaceC56156Rwv interfaceC56156Rwv = ((C51665OxI) this.A08).A07.A00;
        if (interfaceC56156Rwv != null) {
            return interfaceC56156Rwv.BRv();
        }
        return false;
    }

    @Override // p000X.InterfaceC56152Rwr
    public boolean ClM() {
        return false;
    }

    @Override // p000X.InterfaceC56152Rwr
    public void CpK(C53777Qau c53777Qau) {
        if (this.A0C != null && A05(this) && this.A0K) {
            this.A0C.A04();
        } else {
            this.A08.AyT().Com(0, c53777Qau);
        }
    }

    @Override // p000X.InterfaceC56152Rwr
    public void Cpd(InterfaceC55688Rmp interfaceC55688Rmp) {
        this.A0Q.A02(interfaceC55688Rmp);
    }

    @Override // p000X.InterfaceC56152Rwr
    public void CyR(final boolean z) {
        this.A0M.post(new Runnable() { // from class: X.RQq
            public static final String __redex_internal_original_name = "BasicSurfacePipeComponent$$ExternalSyntheticLambda2";

            @Override // java.lang.Runnable
            public final void run() {
                C51775P2g c51775P2g = this.A00;
                boolean z2 = z;
                int i = c51775P2g.A03;
                int i2 = c51775P2g.A02;
                int i3 = c51775P2g.A06;
                int i4 = c51775P2g.A07;
                int i5 = c51775P2g.A01;
                boolean z3 = c51775P2g.A0G;
                int i6 = c51775P2g.A00;
                c51775P2g.A03 = i;
                c51775P2g.A02 = i2;
                c51775P2g.A06 = i3;
                c51775P2g.A07 = i4;
                c51775P2g.A01 = i5;
                c51775P2g.A0G = z3;
                c51775P2g.A0F = z2;
                c51775P2g.A00 = i6;
                C51775P2g.A03(c51775P2g);
            }
        });
    }

    @Override // p000X.InterfaceC56152Rwr
    public void D01(final int i, final int i2, final Object obj) {
        if (!(obj instanceof InterfaceC55911RsD)) {
            throw AnonymousClass002.A05(obj, "input must implement GlInput interface: ", AnonymousClass001.A0k());
        }
        this.A0M.post(new Runnable() { // from class: X.RUk
            public static final String __redex_internal_original_name = "BasicSurfacePipeComponent$$ExternalSyntheticLambda3";

            @Override // java.lang.Runnable
            public final void run() {
                C51775P2g c51775P2g = this.A02;
                Object obj2 = obj;
                int i3 = i;
                int i4 = i2;
                C51775P2g.A00((InterfaceC55911RsD) obj2, c51775P2g);
                boolean z = c51775P2g.A0F;
                int i5 = c51775P2g.A00;
                c51775P2g.A03 = i3;
                c51775P2g.A02 = i4;
                c51775P2g.A06 = 0;
                c51775P2g.A07 = 0;
                c51775P2g.A01 = 0;
                c51775P2g.A0G = false;
                c51775P2g.A0F = z;
                c51775P2g.A00 = i5;
                C51775P2g.A03(c51775P2g);
            }
        });
    }

    @Override // p000X.InterfaceC56152Rwr
    public void D06(int i, int i2, Object obj) {
        D01(i, i2, obj);
    }

    @Override // p000X.InterfaceC56152Rwr
    public void D2G(Q6J q6j, Object obj) {
        R8M r8m = this.A0P;
        if (q6j == InterfaceC56056Rv4.A00) {
            r8m.A07.A00 = (InterfaceC56056Rv4) obj;
        }
    }

    @Override // p000X.InterfaceC56152Rwr
    public void D3P(boolean z) {
        C53777Qau c53777Qau = this.A0W;
        if (c53777Qau != null) {
            c53777Qau.A0D = z;
        }
    }

    @Override // p000X.InterfaceC56152Rwr
    public void D6R(InterfaceC55867RrL interfaceC55867RrL) {
        if (interfaceC55867RrL == null) {
            interfaceC55867RrL = null;
        }
        this.A0E = interfaceC55867RrL;
    }

    @Override // p000X.InterfaceC56152Rwr
    public void D6S(boolean z) {
        this.A0K = z;
        QSH qsh = this.A0C;
        if (qsh != null) {
            qsh.A08(z);
        }
    }
}
