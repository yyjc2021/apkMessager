package p000X;

import androidx.compose.p002ui.graphics.layer.GraphicsLayer;
import androidx.compose.p002ui.platform.AndroidComposeView;
import androidx.compose.p002ui.unit.Constraints;
import com.facebook.privacy.e2ee.KeyPairVersion;
import kotlin.jvm.functions.Function1;

/* renamed from: X.S6t, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56444S6t extends TUX implements UCI, UCH, InterfaceC60092U7m {
    public int A00;
    public int A01;
    public long A02;
    public C59779TxW A03;
    public GraphicsLayer A04;
    public TH1 A05;
    public C58452TGr A06;
    public Constraints A07;
    public Integer A08;
    public Integer A09;
    public Object A0A;
    public Function1 A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;

    private final void A00() {
        Integer num = this.A08;
        C58452TGr c58452TGr = this.A06;
        this.A08 = c58452TGr.A0B ? C0RG.A01 : C0RG.A00;
        if (num != C0RG.A00 && c58452TGr.A0G) {
            C58734Tbl.A0B(c58452TGr.A04, true, true, true);
        }
        C59779TxW c59779TxWA0E = this.A06.A04.A0E();
        Object[] objArr = c59779TxWA0E.A01;
        int i = c59779TxWA0E.A00;
        for (int i2 = 0; i2 < i; i2++) {
            C58734Tbl c58734Tbl = (C58734Tbl) objArr[i2];
            C56444S6t c56444S6t = c58734Tbl.A0Y.A05;
            if (c56444S6t == null) {
                throw AnonymousClass001.A0L("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
            }
            if (c56444S6t.A00 != Integer.MAX_VALUE) {
                c56444S6t.A00();
                C58734Tbl.A09(c58734Tbl);
            }
        }
    }

    private final void A01() {
        C58734Tbl c58734Tbl = this.A06.A04;
        C58734Tbl.A0B(c58734Tbl, false, true, true);
        C58734Tbl c58734TblA0F = c58734Tbl.A0F();
        if (c58734TblA0F == null || c58734Tbl.A0J != C0RG.A0C) {
            return;
        }
        int iIntValue = c58734TblA0F.A0Y.A07.intValue();
        c58734Tbl.A0J = iIntValue != 0 ? iIntValue != 2 ? c58734TblA0F.A0J : C0RG.A01 : C0RG.A00;
    }

    public static final void A02(GraphicsLayer graphicsLayer, C56444S6t c56444S6t, Function1 function1, long j) {
        C58452TGr c58452TGr = c56444S6t.A06;
        C58734Tbl c58734Tbl = c58452TGr.A04;
        try {
            C58734Tbl c58734TblA0F = c58734Tbl.A0F();
            Integer num = c58734TblA0F != null ? c58734TblA0F.A0Y.A07 : null;
            Integer num2 = C0RG.A0N;
            if (num == num2) {
                c58452TGr.A0B = false;
            }
            if (c58734Tbl.A0O) {
                throw AnonymousClass001.A0L("place is called on a deactivated node");
            }
            c58452TGr.A07 = num2;
            c56444S6t.A0G = true;
            c56444S6t.A0E = false;
            if (j != c56444S6t.A02) {
                if (c58452TGr.A0C || c58452TGr.A0D) {
                    c58452TGr.A0E = true;
                }
                c56444S6t.A0Y();
            }
            UCE uceA00 = TIq.A00(c58734Tbl);
            C58452TGr c58452TGr2 = c56444S6t.A06;
            if (c58452TGr2.A0E || !c56444S6t.BZx()) {
                if (c58452TGr2.A0C) {
                    c58452TGr2.A0C = false;
                    if (!c58452TGr2.A0D) {
                        C58452TGr.A00(c58452TGr2, c58452TGr2.A01 - 1);
                    }
                }
                c56444S6t.A05.A04 = false;
                C57268Sk1 c57268Sk1 = ((AndroidComposeView) uceA00).A0j;
                c57268Sk1.A00(c58734Tbl, new C29110DnJ(0, j, c56444S6t, uceA00), c58734Tbl.A0D != null ? c57268Sk1.A03 : c57268Sk1.A02);
            } else {
                S7F s7fA0j = c58452TGr2.A04.A0a.A09.A0j();
                C24750yX.A0F(s7fA0j);
                S7F.A06(s7fA0j, C58542TMw.A00(j, ((TUX) s7fA0j).A02));
                c56444S6t.A0Z();
            }
            c56444S6t.A02 = j;
            c56444S6t.A0B = function1;
            c56444S6t.A04 = graphicsLayer;
            c56444S6t.A06.A07 = C0RG.A0Y;
        } catch (Throwable th) {
            c58734Tbl.A0b(th);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.TUX
    public void A0W(GraphicsLayer graphicsLayer, float f, long j) {
        A02(graphicsLayer, this, null, j);
    }

    @Override // p000X.TUX
    public void A0X(Function1 function1, float f, long j) {
        A02(null, this, function1, j);
    }

    public final void A0Y() {
        C58452TGr c58452TGr = this.A06;
        if (c58452TGr.A01 > 0) {
            C59779TxW c59779TxWA0E = c58452TGr.A04.A0E();
            Object[] objArr = c59779TxWA0E.A01;
            int i = c59779TxWA0E.A00;
            for (int i2 = 0; i2 < i; i2++) {
                C58734Tbl c58734Tbl = (C58734Tbl) objArr[i2];
                C58452TGr c58452TGr2 = c58734Tbl.A0Y;
                if ((c58452TGr2.A0D || c58452TGr2.A0C) && !c58452TGr2.A0E) {
                    c58734Tbl.A0c(false);
                }
                C56444S6t c56444S6t = c58452TGr2.A05;
                if (c56444S6t != null) {
                    c56444S6t.A0Y();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0Z() {
        C58452TGr c58452TGr;
        Integer num;
        this.A0E = true;
        C58452TGr c58452TGr2 = this.A06;
        C58734Tbl c58734TblA0F = c58452TGr2.A04.A0F();
        Integer num2 = this.A08;
        if ((num2 != C0RG.A00 && !c58452TGr2.A0B) || (num2 != C0RG.A01 && c58452TGr2.A0B)) {
            A00();
            if (this.A0H) {
                if (c58734TblA0F != null) {
                    c58734TblA0F.A0c(false);
                    if (!this.A0H) {
                        if (this.A00 == Integer.MAX_VALUE) {
                        }
                    }
                }
                this.A00 = 0;
            }
        } else if (c58734TblA0F == null) {
            this.A00 = 0;
        } else if (!this.A0H && ((num = (c58452TGr = c58734TblA0F.A0Y).A07) == C0RG.A0C || num == C0RG.A0N)) {
            if (this.A00 == Integer.MAX_VALUE) {
                AbstractC58463THh.A01("Place was called on a node which was placed already");
                throw C0RU.createAndThrow();
            }
            int i = c58452TGr.A02;
            this.A00 = i;
            c58452TGr.A02 = i + 1;
        }
        Bdc();
    }

    public final void A0a(boolean z) {
        C58452TGr c58452TGr = this.A06;
        boolean z2 = c58452TGr.A0B;
        if (z) {
            if (z2) {
                return;
            }
        } else if (!z2) {
            return;
        }
        this.A08 = C0RG.A0C;
        C59779TxW c59779TxWA0E = c58452TGr.A04.A0E();
        Object[] objArr = c59779TxWA0E.A01;
        int i = c59779TxWA0E.A00;
        for (int i2 = 0; i2 < i; i2++) {
            C56444S6t c56444S6t = ((C58734Tbl) objArr[i2]).A0Y.A05;
            C24750yX.A0F(c56444S6t);
            c56444S6t.A0a(true);
        }
    }

    public final boolean A0b(long j) {
        Constraints constraints;
        C58734Tbl c58734Tbl = this.A06.A04;
        try {
            if (c58734Tbl.A0O) {
                throw AnonymousClass001.A0L("measure is called on a deactivated node");
            }
            C58734Tbl c58734TblA0F = c58734Tbl.A0F();
            c58734Tbl.A0K = c58734Tbl.A0K || (c58734TblA0F != null && c58734TblA0F.A0K);
            if (!c58734Tbl.A0Y.A0G && (constraints = this.A07) != null && constraints.A00 == j) {
                UCE uce = c58734Tbl.A0F;
                if (uce != null) {
                    ((AndroidComposeView) uce).A0i.A0A(c58734Tbl, true);
                }
                c58734Tbl.A0S();
                return false;
            }
            this.A07 = new Constraints(j);
            A0V(j);
            this.A05.A05 = false;
            AVF(U2O.A00);
            long j2 = this.A0I ? super.A03 : ((-2147483648L) << 32) | 2147483648L;
            this.A0I = true;
            C58452TGr c58452TGr = this.A06;
            S7F s7fA0j = c58452TGr.A04.A0a.A09.A0j();
            if (s7fA0j == null) {
                AbstractC58463THh.A01("Lookahead result from lookaheadRemeasure cannot be null");
                throw C0RU.createAndThrow();
            }
            C56444S6t c56444S6t = c58452TGr.A05;
            if (c56444S6t != null) {
                Integer num = C0RG.A01;
                C58452TGr c58452TGr2 = c56444S6t.A06;
                c58452TGr2.A07 = num;
                c58452TGr2.A0G = false;
                C58734Tbl c58734Tbl2 = c58452TGr2.A04;
                C57268Sk1 c57268Sk1 = ((AndroidComposeView) TIq.A00(c58734Tbl2)).A0j;
                c57268Sk1.A00(c58734Tbl2, new C29105DnE(c56444S6t, j, 0), c58734Tbl2.A0D != null ? c57268Sk1.A05 : c57268Sk1.A06);
                C58452TGr c58452TGr3 = c56444S6t.A06;
                c58452TGr3.A0E = true;
                c58452TGr3.A0F = true;
                boolean zA00 = AbstractC57410Smo.A00(c58734Tbl2);
                C56445S6u c56445S6u = c58452TGr3.A06;
                if (zA00) {
                    c56445S6u.A0O = true;
                    c56445S6u.A0P = true;
                } else {
                    c56445S6u.A0Q = true;
                }
                c58452TGr3.A07 = C0RG.A0Y;
            }
            A0U(AbstractC56225RyY.A0Q(((TUX) s7fA0j).A01, ((TUX) s7fA0j).A00));
            return (((int) (j2 >> 32)) == ((TUX) s7fA0j).A01 && ((int) (j2 & KeyPairVersion.UINT32MAX)) == ((TUX) s7fA0j).A00) ? false : true;
        } catch (Throwable th) {
            c58734Tbl.A0b(th);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.UCH
    public void AVF(Function1 function1) {
        C59779TxW c59779TxWA0E = this.A06.A04.A0E();
        Object[] objArr = c59779TxWA0E.A01;
        int i = c59779TxWA0E.A00;
        for (int i2 = 0; i2 < i; i2++) {
            C56444S6t c56444S6t = ((C58734Tbl) objArr[i2]).A0Y.A05;
            C24750yX.A0F(c56444S6t);
            function1.invoke(c56444S6t);
        }
    }

    @Override // p000X.UCH
    public TH1 AYX() {
        return this.A05;
    }

    @Override // p000X.UCH
    public S80 AtB() {
        return this.A06.A04.A0a.A05;
    }

    @Override // p000X.UCH
    public UCH B4P() {
        C58452TGr c58452TGr;
        C58734Tbl c58734TblA0F = this.A06.A04.A0F();
        if (c58734TblA0F == null || (c58452TGr = c58734TblA0F.A0Y) == null) {
            return null;
        }
        return c58452TGr.A05;
    }

    @Override // p000X.UCH
    public boolean BZx() {
        return this.A08 != C0RG.A0C;
    }

    @Override // p000X.UCH
    public void Bdc() {
        Integer num;
        this.A0D = true;
        TH1 th1 = this.A05;
        th1.A04();
        C58452TGr c58452TGr = this.A06;
        if (c58452TGr.A0E) {
            C58734Tbl c58734Tbl = c58452TGr.A04;
            C59779TxW c59779TxWA0E = c58734Tbl.A0E();
            Object[] objArr = c59779TxWA0E.A01;
            int i = c59779TxWA0E.A00;
            for (int i2 = 0; i2 < i; i2++) {
                C58734Tbl c58734Tbl2 = (C58734Tbl) objArr[i2];
                if (c58734Tbl2.A0Y.A0G) {
                    C56444S6t c56444S6t = c58734Tbl2.A0Y.A05;
                    if (c56444S6t == null || (num = c56444S6t.A09) == null) {
                        num = C0RG.A0C;
                    }
                    if (num == C0RG.A00) {
                        C58452TGr c58452TGr2 = c58734Tbl2.A0Y;
                        C56444S6t c56444S6t2 = c58452TGr2.A05;
                        C24750yX.A0F(c56444S6t2);
                        C56444S6t c56444S6t3 = c58452TGr2.A05;
                        Constraints constraints = c56444S6t3 != null ? c56444S6t3.A07 : null;
                        C24750yX.A0F(constraints);
                        if (c56444S6t2.A0b(constraints.A00)) {
                            C58734Tbl.A0B(c58734Tbl, false, true, true);
                        }
                    }
                }
            }
        }
        S7F s7fA0j = AtB().A0j();
        C24750yX.A0F(s7fA0j);
        C58452TGr c58452TGr3 = this.A06;
        if (c58452TGr3.A0F || (!((AbstractC56446S6v) s7fA0j).A04 && c58452TGr3.A0E)) {
            c58452TGr3.A0E = false;
            Integer num2 = c58452TGr3.A07;
            c58452TGr3.A07 = C0RG.A0N;
            C58734Tbl c58734Tbl3 = c58452TGr3.A04;
            UCE uceA00 = TIq.A00(c58734Tbl3);
            if (c58452TGr3.A0D) {
                c58452TGr3.A0D = false;
                if (!c58452TGr3.A0C) {
                    C58452TGr.A00(c58452TGr3, c58452TGr3.A01 - 1);
                }
            }
            C57268Sk1 c57268Sk1 = ((AndroidComposeView) uceA00).A0j;
            c57268Sk1.A00(c58734Tbl3, new L73(3, this, s7fA0j), c58734Tbl3.A0D != null ? c57268Sk1.A04 : c57268Sk1.A01);
            this.A06.A07 = num2;
            if (c58452TGr3.A0D && ((AbstractC56446S6v) s7fA0j).A04) {
                requestLayout();
            }
            this.A06.A0F = false;
        }
        if (th1.A03) {
            th1.A04();
            if (th1.A01 != null) {
                th1.A03();
            }
        }
        this.A0D = false;
    }

    @Override // p000X.InterfaceC60139UAf
    public int Biw(int i) {
        A01();
        return TUX.A0O(this).Biw(i);
    }

    @Override // p000X.InterfaceC60139UAf
    public int Biz(int i) {
        A01();
        return TUX.A0O(this).Biz(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
    @Override // p000X.UCI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TUX Bju(long j) {
        Integer num;
        C58452TGr c58452TGr = this.A06;
        C58734Tbl c58734Tbl = c58452TGr.A04;
        C58734Tbl c58734TblA0F = c58734Tbl.A0F();
        Integer num2 = c58734TblA0F != null ? c58734TblA0F.A0Y.A07 : null;
        Integer num3 = C0RG.A01;
        if (num2 == num3) {
            c58452TGr.A0A = false;
        } else {
            if ((c58734TblA0F != null ? c58734TblA0F.A0Y.A07 : null) == C0RG.A0N) {
            }
        }
        if (c58734TblA0F != null) {
            Integer num4 = this.A09;
            num = C0RG.A0C;
            if (num4 != num && !c58734Tbl.A0K) {
                AbstractC58463THh.A01("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
                throw C0RU.createAndThrow();
            }
            Integer num5 = c58734TblA0F.A0Y.A07;
            int iIntValue = num5.intValue();
            if (iIntValue == 1 || iIntValue == 0) {
                num3 = C0RG.A00;
            } else if (iIntValue != 2 && iIntValue != 3) {
                throw C18O.A0W("Measurable could be only measured from the parent's measure or layout block. Parents state is ", AbstractC57409Smn.A00(num5));
            }
        } else {
            num3 = C0RG.A0C;
            num = num3;
        }
        this.A09 = num3;
        if (c58734Tbl.A0J == num) {
            c58734Tbl.A0I();
        }
        A0b(j);
        return this;
    }

    @Override // p000X.InterfaceC60139UAf
    public int BkH(int i) {
        A01();
        return TUX.A0O(this).BkH(i);
    }

    @Override // p000X.InterfaceC60139UAf
    public int BkK(int i) {
        A01();
        return TUX.A0O(this).BkK(i);
    }

    @Override // p000X.UCH
    public void CrO() {
        C58734Tbl.A0B(this.A06.A04, false, true, true);
    }

    @Override // p000X.InterfaceC60092U7m
    public void DIm(boolean z) {
        S7F s7fA0j;
        S7F s7fA0j2 = this.A06.A04.A0a.A09.A0j();
        if (C24750yX.areEqual(Boolean.valueOf(z), s7fA0j2 != null ? Boolean.valueOf(((AbstractC56446S6v) s7fA0j2).A03) : null) || (s7fA0j = this.A06.A04.A0a.A09.A0j()) == null) {
            return;
        }
        ((AbstractC56446S6v) s7fA0j).A03 = z;
    }

    @Override // p000X.UCH
    public void requestLayout() {
        this.A06.A04.A0c(false);
    }
}
