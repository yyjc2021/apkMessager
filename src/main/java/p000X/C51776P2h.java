package p000X;

import android.os.Handler;
import android.view.View;
import java.util.List;

/* renamed from: X.P2h, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51776P2h extends P38 implements InterfaceC56152Rwr, InterfaceC55933Rsk, InterfaceC56059Rv7 {
    public static final Object A0N = AnonymousClass001.A0S();
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public InterfaceC55867RrL A05;
    public boolean A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public final Handler A0B;
    public final C54455R6o A0C;
    public final C8F9 A0D;
    public final C8F9 A0E;
    public final Object A0F;
    public final boolean A0G;
    public final R8L A0H;
    public final boolean A0I;
    public volatile InterfaceC55934Rsl A0J;
    public volatile C54110QpV A0K;
    public volatile C53777Qau A0L;
    public volatile C53777Qau A0M;

    public C51776P2h(InterfaceC56103Rvt interfaceC56103Rvt) {
        super(interfaceC56103Rvt);
        QSt qSt = InterfaceC56059Rv7.A00;
        Object obj = A0N;
        InterfaceC56103Rvt interfaceC56103Rvt2 = ((P38) this).A00;
        this.A0F = InterfaceC56103Rvt.A03(qSt, interfaceC56103Rvt2, obj);
        QSt qSt2 = InterfaceC56059Rv7.A02;
        Boolean boolA0K = AnonymousClass001.A0K();
        this.A0I = AnonymousClass001.A1U(InterfaceC56103Rvt.A03(qSt2, interfaceC56103Rvt2, boolA0K));
        this.A0G = AnonymousClass001.A1U(InterfaceC56103Rvt.A03(InterfaceC56059Rv7.A01, interfaceC56103Rvt2, boolA0K));
        this.A0E = AbstractC50863Ofy.A0U();
        this.A0D = AbstractC50863Ofy.A0U();
        this.A0B = ((InterfaceC56157Rww) interfaceC56103Rvt2.AfK(InterfaceC56157Rww.A00)).Aqv("Lite-SurfacePipe-Thread");
        this.A0H = new R8L(this);
        this.A0C = new C54455R6o(this);
    }

    public static void A00(C51776P2h c51776P2h) {
        C54110QpV c54110QpV = c51776P2h.A0K;
        A03(c54110QpV, c51776P2h.A0M);
        List list = c51776P2h.A0E.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            A03(c54110QpV, (C53777Qau) list.get(i));
        }
    }

    public static void A01(C51776P2h c51776P2h) {
        int i;
        int i2;
        int i3;
        C54110QpV c54110QpV = c51776P2h.A0K;
        C53777Qau c53777Qau = c51776P2h.A0L;
        C53777Qau c53777Qau2 = c51776P2h.A0M;
        int i4 = c51776P2h.A03;
        if (i4 == 0 || (i = c51776P2h.A01) == 0 || (i2 = c51776P2h.A08) == 0 || (i3 = c51776P2h.A07) == 0 || c54110QpV == null || c53777Qau == null || c53777Qau2 == null) {
            return;
        }
        int i5 = c51776P2h.A02 - c51776P2h.A04;
        int i6 = i4;
        int i7 = i;
        if (i5 % 180 == 0) {
            i7 = i4;
            i6 = i;
        }
        boolean z = c51776P2h.A0I;
        if (!z || (i7 >= i2 && i6 >= i3)) {
            c51776P2h.A0A = i2;
            c51776P2h.A09 = i3;
        } else {
            float f = i7;
            float f2 = i6;
            float f3 = i2 / i3;
            if (f3 < f / f2) {
                c51776P2h.A0A = (int) (f2 * f3);
            } else {
                c51776P2h.A0A = i7;
                i6 = (int) (f / f3);
            }
            c51776P2h.A09 = i6;
        }
        c53777Qau.A02(i4, i, i5, c51776P2h.A06);
        c53777Qau.A03 = c51776P2h.A02;
        if (z) {
            int i8 = c51776P2h.A0A;
            int i9 = c51776P2h.A09;
            synchronized (c53777Qau2) {
                c53777Qau2.A02(i8, i9, 0, false);
            }
        }
        int i10 = c51776P2h.A0A;
        int i11 = c51776P2h.A09;
        int i12 = c51776P2h.A02;
        int i13 = c51776P2h.A00;
        List list = c51776P2h.A0D.A00;
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            ((InterfaceC55688Rmp) list.get(i14)).CIt(i10, i11, i12, i13);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        r5.A02(r1);
        r1.A02();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(C54110QpV c54110QpV, C53777Qau c53777Qau) {
        if (c53777Qau == null || c54110QpV == null) {
            return;
        }
        synchronized (c54110QpV) {
            if (!c54110QpV.A02.A03()) {
                C8F9 c8f9 = c54110QpV.A00;
                List list = c8f9.A00;
                int size = list.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    C52887Pv9 c52887Pv9 = (C52887Pv9) list.get(i);
                    if (c52887Pv9.A02 == c53777Qau) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
    
        r0 = r5.A00(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        if (r0 == null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        r4.A01(r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(C54110QpV c54110QpV, C53777Qau c53777Qau) {
        if (c53777Qau == null || c54110QpV == null) {
            return;
        }
        synchronized (c54110QpV) {
            C53776Qat c53776Qat = c54110QpV.A02;
            if (!c53776Qat.A03()) {
                C8F9 c8f9 = c54110QpV.A00;
                List list = c8f9.A00;
                int size = list.size();
                int i = 0;
                while (true) {
                    if (i < size) {
                        if (((C52887Pv9) list.get(i)).A02 == c53777Qau) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        break;
                    }
                }
            }
        }
    }

    @Override // p000X.AbstractC54466R6z
    public void A0C() {
        P3F p3f = InterfaceC56145Rwk.A00;
        if (((P38) this).A00.BVx(p3f)) {
            this.A0J = ((InterfaceC56145Rwk) A0D(p3f)).B9a();
        }
    }

    @Override // p000X.InterfaceC56152Rwr
    public boolean A7B(C53777Qau c53777Qau) {
        this.A0E.A01(c53777Qau);
        A03(this.A0K, c53777Qau);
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
        if (this.A0D.A01(interfaceC55688Rmp)) {
            int i = this.A0A;
            int i2 = this.A09;
            int i3 = this.A02;
            int i4 = this.A00;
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
        return this.A0H;
    }

    @Override // p000X.InterfaceC56152Rwr
    public /* synthetic */ QSH BNb() {
        return null;
    }

    @Override // p000X.InterfaceC56152Rwr
    public boolean BRu() {
        return false;
    }

    @Override // p000X.InterfaceC55933Rsk
    public void CMB(C53777Qau c53777Qau) {
        C54110QpV c54110QpV = this.A0K;
        C53777Qau c53777Qau2 = this.A0M;
        if (c53777Qau2 != null && c53777Qau2 != c53777Qau) {
            A02(c54110QpV, c53777Qau2);
            c53777Qau2.A01();
        }
        this.A0M = c53777Qau;
        A03(c54110QpV, c53777Qau);
    }

    @Override // p000X.InterfaceC55933Rsk
    public void CMC(C53777Qau c53777Qau) {
        C54110QpV c54110QpV = this.A0K;
        C53777Qau c53777Qau2 = this.A0M;
        if (c53777Qau2 != null) {
            A02(c54110QpV, c53777Qau2);
            c53777Qau2.A01();
        }
        this.A0M = null;
    }

    @Override // p000X.InterfaceC55933Rsk
    public void CMD(C53777Qau c53777Qau, int i, int i2) {
        this.A08 = i;
        this.A07 = i2;
        this.A0B.post(new RunnableC54777RMv(this));
    }

    @Override // p000X.InterfaceC55933Rsk
    public void CME() {
    }

    @Override // p000X.InterfaceC55933Rsk
    public void CMH(View view) {
    }

    @Override // p000X.InterfaceC56152Rwr
    public boolean ClM() {
        return false;
    }

    @Override // p000X.InterfaceC56152Rwr
    public void CpK(C53777Qau c53777Qau) {
        this.A0E.A02(c53777Qau);
        A02(this.A0K, c53777Qau);
    }

    @Override // p000X.InterfaceC56152Rwr
    public void Cpd(InterfaceC55688Rmp interfaceC55688Rmp) {
        this.A0D.A02(interfaceC55688Rmp);
    }

    @Override // p000X.InterfaceC56152Rwr
    public void CyR(boolean z) {
    }

    @Override // p000X.InterfaceC56152Rwr
    public /* synthetic */ void D01(int i, int i2, Object obj) {
        throw AnonymousClass001.A0q("setInput not supported");
    }

    @Override // p000X.InterfaceC56152Rwr
    public void D06(int i, int i2, Object obj) {
        throw AnonymousClass001.A0q("setInput not supported");
    }

    @Override // p000X.InterfaceC56152Rwr
    public /* synthetic */ void D2G(Q6J q6j, Object obj) {
    }

    @Override // p000X.InterfaceC56152Rwr
    public void D3P(boolean z) {
        C53777Qau c53777Qau = this.A0M;
        if (c53777Qau != null) {
            c53777Qau.A0D = z;
        }
    }

    @Override // p000X.InterfaceC56152Rwr
    public void D6R(InterfaceC55867RrL interfaceC55867RrL) {
        this.A05 = interfaceC55867RrL;
    }

    @Override // p000X.InterfaceC56152Rwr
    public /* synthetic */ void D6S(boolean z) {
    }
}
