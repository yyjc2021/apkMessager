package p000X;

import android.os.Handler;
import android.os.Looper;
import java.util.List;

/* renamed from: X.P2f */
/* loaded from: classes10.dex */
public final class C51774P2f extends P38 implements InterfaceC56152Rwr {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public Handler A06;
    public Handler A07;
    public C52363Pm1 A08;
    public InterfaceC56149Rwo A09;
    public QYK A0A;
    public InterfaceC55685Rmm A0B;
    public InterfaceC55933Rsk A0C;
    public InterfaceC55686Rmn A0D;
    public R8N A0E;
    public C8F9 A0F;
    public InterfaceC56094Rvj A0G;
    public InterfaceC55867RrL A0H;
    public Object A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public int A0N;
    public int A0O;
    public InterfaceC55911RsD A0P;
    public InterfaceC55684Rml A0Q;
    public volatile InterfaceC55934Rsl A0R;
    public volatile boolean A0S;
    public volatile C53777Qau A0T;

    public static void A00(InterfaceC55975Rtb interfaceC55975Rtb, C51774P2f c51774P2f) {
        synchronized (c51774P2f.A0I) {
            if (c51774P2f.A0K || c51774P2f.A0P == null) {
                R6C r6cA00 = C51793P2y.A00(interfaceC55975Rtb);
                synchronized (c51774P2f.A0I) {
                    A01(r6cA00, c51774P2f);
                }
            }
            c51774P2f.A0K = true;
        }
    }

    public static void A01(InterfaceC55911RsD interfaceC55911RsD, C51774P2f c51774P2f) {
        if (c51774P2f.A07.getLooper() != Looper.myLooper()) {
            throw AnonymousClass001.A0P("getInputTextureId() must be called at SurfacePipe thread.");
        }
        if (!(interfaceC55911RsD instanceof InterfaceC55684Rml)) {
            throw AnonymousClass002.A05(interfaceC55911RsD, "glInput must implement GlInputUpdateAware interface: ", AnonymousClass001.A0k());
        }
        c51774P2f.A0P = interfaceC55911RsD;
        InterfaceC55685Rmm c54447R6f = c51774P2f.A0B;
        if (c54447R6f == null) {
            c54447R6f = new C54447R6f(c51774P2f, 3);
            c51774P2f.A0B = c54447R6f;
        }
        interfaceC55911RsD.D1y(c54447R6f);
        c51774P2f.A0Q = (InterfaceC55684Rml) interfaceC55911RsD;
        c51774P2f.A09.AyT().D04(new R6B(c51774P2f.A0A, null, c51774P2f.A0P, false, false), 0);
    }

    public static void A02(C51774P2f c51774P2f) {
        A05(c51774P2f, null);
        P3F p3f = InterfaceC56151Rwq.A00;
        if (((P38) c51774P2f).A00.BVx(p3f)) {
            InterfaceC56151Rwq interfaceC56151Rwq = (InterfaceC56151Rwq) c51774P2f.A0D(p3f);
            InterfaceC55933Rsk c54453R6m = c51774P2f.A0C;
            if (c54453R6m == null) {
                c54453R6m = new C54453R6m(c51774P2f, 8);
                c51774P2f.A0C = c54453R6m;
            }
            interfaceC56151Rwq.CpQ(c54453R6m);
        }
        InterfaceC55934Rsl interfaceC55934Rsl = c51774P2f.A0R;
        if (interfaceC55934Rsl != null) {
            interfaceC55934Rsl.stop();
        }
    }

    public static void A03(C51774P2f c51774P2f) {
        P3F p3f = InterfaceC56151Rwq.A00;
        if (((P38) c51774P2f).A00.BVx(p3f)) {
            InterfaceC56151Rwq interfaceC56151Rwq = (InterfaceC56151Rwq) c51774P2f.A0D(p3f);
            InterfaceC55933Rsk c54453R6m = c51774P2f.A0C;
            if (c54453R6m == null) {
                c54453R6m = new C54453R6m(c51774P2f, 8);
                c51774P2f.A0C = c54453R6m;
            }
            interfaceC56151Rwq.A7M(c54453R6m);
        }
        InterfaceC55934Rsl interfaceC55934Rsl = c51774P2f.A0R;
        if (interfaceC55934Rsl != null) {
            InterfaceC55686Rmn c54454R6n = c51774P2f.A0D;
            if (c54454R6n == null) {
                c54454R6n = new C54454R6n(c51774P2f, 5);
                c51774P2f.A0D = c54454R6n;
            }
            interfaceC55934Rsl.DBf(c54454R6n);
        }
    }

    public static void A04(C51774P2f c51774P2f) {
        int i;
        InterfaceC55684Rml interfaceC55684Rml;
        int i2 = c51774P2f.A03;
        if (i2 == 0 || (i = c51774P2f.A02) == 0 || (interfaceC55684Rml = c51774P2f.A0Q) == null) {
            return;
        }
        boolean z = true;
        boolean z2 = false;
        int i3 = i2;
        if (c51774P2f.A05 % 180 != 0) {
            z2 = true;
            i3 = i;
        }
        int i4 = i3;
        if (!z2) {
            i2 = i;
        }
        int i5 = c51774P2f.A04;
        int i6 = i2;
        if (i5 % 180 == 0) {
            z = false;
            i6 = i3;
            i3 = i2;
        }
        C52363Pm1 c52363Pm1 = c51774P2f.A08;
        if (c52363Pm1 != null) {
            QHC qhc = c52363Pm1.A00;
            if (i6 > i3) {
                i6 = qhc.A00;
                i3 = qhc.A01;
            } else {
                i3 = qhc.A00;
                i6 = qhc.A01;
            }
        }
        int i7 = i6;
        int i8 = i6;
        if (z) {
            i8 = i3;
        }
        c51774P2f.A0O = i8;
        if (!z) {
            i6 = i3;
        }
        c51774P2f.A0N = i6;
        C53554QNu c53554QNuDIF = interfaceC55684Rml.DIF(i4, i2, i8, i6, i5, c51774P2f.A0L ? c51774P2f.A01 : 0, c51774P2f.A00, c51774P2f.A0M);
        C53777Qau c53777Qau = c51774P2f.A0T;
        if (c53777Qau != null) {
            c53777Qau.A07 = c51774P2f.A04;
        }
        c51774P2f.A09.DIl(0, c53554QNuDIF.A01, c53554QNuDIF.A00, i7, i3, c51774P2f.A0M);
        int i9 = c51774P2f.A0O;
        int i10 = c51774P2f.A0N;
        int i11 = c51774P2f.A04;
        int i12 = c51774P2f.A0L ? c51774P2f.A01 : 0;
        if (i9 == 0 || i10 == 0) {
            return;
        }
        List list = c51774P2f.A0F.A00;
        int size = list.size();
        for (int i13 = 0; i13 < size; i13++) {
            ((InterfaceC55688Rmp) list.get(i13)).CIt(i9, i10, i11, i12);
        }
    }

    public static void A05(C51774P2f c51774P2f, C53777Qau c53777Qau) {
        C53777Qau c53777Qau2 = c51774P2f.A0T;
        if (c53777Qau2 != null && c53777Qau2 != c53777Qau) {
            c51774P2f.CpK(c53777Qau2);
        }
        c51774P2f.A0T = c53777Qau;
        if (c53777Qau != null) {
            R6H r6h = new R6H(c51774P2f.A0A, c53777Qau);
            if (c51774P2f.A0S) {
                r6h.A01 = 3;
            }
            r6h.A09 = true;
            c51774P2f.A09.AyT().A65(r6h, 0);
        }
    }

    @Override // p000X.AbstractC54466R6z
    public void A0C() {
        this.A09 = (InterfaceC56149Rwo) A0D(InterfaceC56149Rwo.A01);
        this.A0R = ((InterfaceC56145Rwk) A0D(InterfaceC56145Rwk.A00)).B9a();
    }

    @Override // p000X.InterfaceC56152Rwr
    public boolean A7B(C53777Qau c53777Qau) {
        R6H r6h = new R6H(this.A0A, c53777Qau);
        if (this.A0S) {
            r6h.A00 = 7;
            r6h.A01 = 7;
        }
        r6h.A09 = true;
        this.A09.AyT().A65(r6h, 0);
        return false;
    }

    @Override // p000X.InterfaceC56152Rwr
    public /* synthetic */ boolean A7E(InterfaceC55687Rmo interfaceC55687Rmo, C53777Qau c53777Qau) {
        return A7B(c53777Qau);
    }

    @Override // p000X.InterfaceC56152Rwr
    public /* synthetic */ void A7O(QFS qfs) {
    }

    @Override // p000X.InterfaceC56152Rwr
    public void A7j(InterfaceC55688Rmp interfaceC55688Rmp) {
        if (this.A0F.A01(interfaceC55688Rmp)) {
            int i = this.A0O;
            int i2 = this.A0N;
            int i3 = this.A04;
            int i4 = this.A0L ? this.A01 : 0;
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
        return this.A0E;
    }

    @Override // p000X.InterfaceC56152Rwr
    public /* synthetic */ QSH BNb() {
        return null;
    }

    @Override // p000X.InterfaceC56152Rwr
    public boolean BRu() {
        InterfaceC56156Rwv interfaceC56156Rwv = ((C51665OxI) this.A09).A07.A00;
        if (interfaceC56156Rwv != null) {
            return interfaceC56156Rwv.BRv();
        }
        return false;
    }

    @Override // p000X.InterfaceC56152Rwr
    public boolean ClM() {
        return AnonymousClass001.A1U(InterfaceC56103Rvt.A03(InterfaceC56058Rv6.A01, ((P38) this).A00, C18N.A0g()));
    }

    @Override // p000X.InterfaceC56152Rwr
    public void CpK(C53777Qau c53777Qau) {
        this.A09.AyT().Com(0, c53777Qau);
    }

    @Override // p000X.InterfaceC56152Rwr
    public void Cpd(InterfaceC55688Rmp interfaceC55688Rmp) {
        this.A0F.A02(interfaceC55688Rmp);
    }

    @Override // p000X.InterfaceC56152Rwr
    public void CyR(final boolean z) {
        this.A07.post(new Runnable() { // from class: X.RQu
            public static final String __redex_internal_original_name = "RtcSurfacePipeComponent$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                C51774P2f c51774P2f = this.A00;
                boolean z2 = z;
                int i = c51774P2f.A03;
                int i2 = c51774P2f.A02;
                int i3 = c51774P2f.A04;
                int i4 = c51774P2f.A05;
                int i5 = c51774P2f.A01;
                boolean z3 = c51774P2f.A0M;
                int i6 = c51774P2f.A00;
                c51774P2f.A03 = i;
                c51774P2f.A02 = i2;
                c51774P2f.A04 = i3;
                c51774P2f.A05 = i4;
                c51774P2f.A01 = i5;
                c51774P2f.A0M = z3;
                c51774P2f.A0L = z2;
                c51774P2f.A00 = i6;
                C51774P2f.A04(c51774P2f);
            }
        });
    }

    @Override // p000X.InterfaceC56152Rwr
    public void D01(final int i, final int i2, final Object obj) {
        if (!(obj instanceof InterfaceC55911RsD)) {
            throw AnonymousClass002.A05(obj, "input must implement GlInput interface: ", AnonymousClass001.A0k());
        }
        this.A07.post(new Runnable() { // from class: X.RUl
            public static final String __redex_internal_original_name = "RtcSurfacePipeComponent$$ExternalSyntheticLambda3";

            @Override // java.lang.Runnable
            public final void run() {
                C51774P2f c51774P2f = this.A02;
                Object obj2 = obj;
                int i3 = i;
                int i4 = i2;
                synchronized (c51774P2f.A0I) {
                    C51774P2f.A01((InterfaceC55911RsD) obj2, c51774P2f);
                }
                boolean z = c51774P2f.A0L;
                int i5 = c51774P2f.A00;
                c51774P2f.A03 = i3;
                c51774P2f.A02 = i4;
                c51774P2f.A04 = 0;
                c51774P2f.A05 = 0;
                c51774P2f.A01 = 0;
                c51774P2f.A0M = false;
                c51774P2f.A0L = z;
                c51774P2f.A00 = i5;
                C51774P2f.A04(c51774P2f);
            }
        });
    }

    @Override // p000X.InterfaceC56152Rwr
    public void D06(int i, int i2, Object obj) {
        D01(i, i2, obj);
    }

    @Override // p000X.InterfaceC56152Rwr
    public void D2G(Q6J q6j, Object obj) {
        R8N r8n = this.A0E;
        if (q6j == InterfaceC56056Rv4.A00) {
            r8n.A07.A00 = (InterfaceC56056Rv4) obj;
        }
    }

    @Override // p000X.InterfaceC56152Rwr
    public void D3P(boolean z) {
        C53777Qau c53777Qau = this.A0T;
        if (c53777Qau != null) {
            c53777Qau.A0D = z;
        }
    }

    @Override // p000X.InterfaceC56152Rwr
    public void D6R(InterfaceC55867RrL interfaceC55867RrL) {
        this.A0H = interfaceC55867RrL;
    }

    @Override // p000X.InterfaceC56152Rwr
    public /* synthetic */ void D6S(boolean z) {
    }
}
