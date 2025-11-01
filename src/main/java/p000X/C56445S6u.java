package p000X;

import androidx.compose.p002ui.graphics.layer.GraphicsLayer;
import androidx.compose.p002ui.platform.AndroidComposeView;
import androidx.compose.p002ui.unit.Constraints;
import com.facebook.common.dextricks.Constants;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.S6u */
/* loaded from: classes11.dex */
public final class C56445S6u extends TUX implements UCI, UCH, InterfaceC60092U7m {
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public int A04;
    public long A05;
    public long A06;
    public long A07;
    public C59779TxW A08;
    public GraphicsLayer A09;
    public GraphicsLayer A0A;
    public TH1 A0B;
    public C58452TGr A0C;
    public Integer A0D;
    public Object A0E;
    public Function0 A0F;
    public Function0 A0G;
    public Function0 A0H;
    public Function1 A0I;
    public Function1 A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;

    private final void A00() {
        boolean z = this.A0L;
        this.A0L = true;
        C58734Tbl c58734Tbl = this.A0C.A04;
        if (!z) {
            c58734Tbl.A0a.A05.A0n();
            C58452TGr c58452TGr = c58734Tbl.A0Y;
            if (c58452TGr.A06.A0Q) {
                C58734Tbl.A0C(c58734Tbl, true, true, true);
            } else if (c58452TGr.A0G) {
                C58734Tbl.A0B(c58734Tbl, true, true, true);
            }
        }
        TV7 tv7 = c58734Tbl.A0a;
        S7C s7c = ((S7C) tv7.A05).A07;
        for (S7C s7c2 = tv7.A09; !C24750yX.areEqual(s7c2, s7c) && s7c2 != null; s7c2 = s7c2.A07) {
            if (s7c2.A0E) {
                s7c2.A0l();
            }
        }
        C59779TxW c59779TxWA0E = c58734Tbl.A0E();
        Object[] objArr = c59779TxWA0E.A01;
        int i = c59779TxWA0E.A00;
        for (int i2 = 0; i2 < i; i2++) {
            C58734Tbl c58734Tbl2 = (C58734Tbl) objArr[i2];
            if (c58734Tbl2.A0Y.A06.A03 != Integer.MAX_VALUE) {
                c58734Tbl2.A0Y.A06.A00();
                C58734Tbl.A09(c58734Tbl2);
            }
        }
    }

    private final void A01() {
        C58734Tbl c58734Tbl = this.A0C.A04;
        C58734Tbl.A0C(c58734Tbl, false, true, true);
        C58734Tbl c58734TblA0F = c58734Tbl.A0F();
        if (c58734TblA0F == null || c58734Tbl.A0J != C0RG.A0C) {
            return;
        }
        int iIntValue = c58734TblA0F.A0Y.A07.intValue();
        c58734Tbl.A0J = iIntValue != 0 ? iIntValue != 2 ? c58734TblA0F.A0J : C0RG.A01 : C0RG.A00;
    }

    public static final void A02(GraphicsLayer graphicsLayer, C56445S6u c56445S6u, Function1 function1, float f, long j) {
        C58452TGr c58452TGr = c56445S6u.A0C;
        C58734Tbl c58734Tbl = c58452TGr.A04;
        if (c58734Tbl.A0O) {
            throw AnonymousClass001.A0L("place is called on a deactivated node");
        }
        c58452TGr.A07 = C0RG.A0C;
        c56445S6u.A05 = j;
        c56445S6u.A00 = f;
        c56445S6u.A0I = function1;
        c56445S6u.A09 = graphicsLayer;
        c56445S6u.A0S = false;
        UCE uceA00 = TIq.A00(c58734Tbl);
        if (c56445S6u.A0O || !c56445S6u.A0L) {
            c56445S6u.A0B.A04 = false;
            if (c58452TGr.A08) {
                c58452TGr.A08 = false;
                if (!c58452TGr.A09) {
                    c58452TGr.A03(c58452TGr.A00 - 1);
                }
            }
            c56445S6u.A0J = function1;
            c56445S6u.A07 = j;
            c56445S6u.A01 = f;
            c56445S6u.A0A = graphicsLayer;
            C57268Sk1 c57268Sk1 = ((AndroidComposeView) uceA00).A0j;
            c57268Sk1.A00(c58734Tbl, c56445S6u.A0H, c57268Sk1.A02);
        } else {
            S7C s7c = c58734Tbl.A0a.A09;
            S7C.A0J(graphicsLayer, s7c, function1, f, C58542TMw.A00(j, ((TUX) s7c).A02));
            c56445S6u.A0a();
        }
        c56445S6u.A0C.A07 = C0RG.A0Y;
        c56445S6u.A0U = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:75:0x004c A[Catch: all -> 0x009e, TryCatch #0 {all -> 0x009e, blocks: (B:51:0x0006, B:54:0x0015, B:64:0x002c, B:66:0x0032, B:68:0x003c, B:70:0x0042, B:72:0x0046, B:73:0x0048, B:75:0x004c, B:77:0x0056, B:80:0x0067, B:82:0x006d, B:83:0x0071, B:79:0x005a, B:84:0x0082, B:86:0x0088, B:88:0x008c, B:89:0x0095, B:90:0x0096, B:56:0x0019, B:58:0x001d, B:60:0x0021, B:63:0x0029, B:62:0x0025), top: B:95:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x005a A[Catch: all -> 0x009e, TryCatch #0 {all -> 0x009e, blocks: (B:51:0x0006, B:54:0x0015, B:64:0x002c, B:66:0x0032, B:68:0x003c, B:70:0x0042, B:72:0x0046, B:73:0x0048, B:75:0x004c, B:77:0x0056, B:80:0x0067, B:82:0x006d, B:83:0x0071, B:79:0x005a, B:84:0x0082, B:86:0x0088, B:88:0x008c, B:89:0x0095, B:90:0x0096, B:56:0x0019, B:58:0x001d, B:60:0x0021, B:63:0x0029, B:62:0x0025), top: B:95:0x0006 }] */
    /* JADX WARN: Type inference failed for: r5v3, types: [X.TcA] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A03(GraphicsLayer graphicsLayer, Function1 function1, float f, long j) {
        C58452TGr c58452TGr = this.A0C;
        C58734Tbl c58734Tbl = c58452TGr.A04;
        try {
            this.A0M = true;
            if (!AnonymousClass001.A1O((j > this.A05 ? 1 : (j == this.A05 ? 0 : -1))) || this.A0W) {
                if (c58452TGr.A08 || c58452TGr.A09 || this.A0W) {
                    this.A0O = true;
                    this.A0W = false;
                }
                A0Z();
            }
            C58452TGr c58452TGr2 = this.A0C;
            C56444S6t c56444S6t = c58452TGr2.A05;
            if (c56444S6t != null) {
                C58452TGr c58452TGr3 = c56444S6t.A06;
                if (AbstractC57410Smo.A00(c58452TGr3.A04)) {
                    S7C s7c = c58452TGr2.A04.A0a.A09.A08;
                    if (s7c != null) {
                        ?? r5 = ((AbstractC56446S6v) s7c).A08;
                        C56440S6p c56440S6p = r5;
                        if (r5 == 0) {
                            UCE uceA00 = TIq.A00(c58734Tbl);
                            C56440S6p c56440S6p2 = new C56440S6p();
                            c56440S6p2.A00 = uceA00;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c56440S6p = c56440S6p2;
                        }
                        C58734Tbl c58734TblA0F = c58734Tbl.A0F();
                        if (c58734TblA0F != null) {
                            c58734TblA0F.A0Y.A02 = 0;
                        }
                        c56444S6t.A00 = Integer.MAX_VALUE;
                        c56440S6p.A06(c56444S6t, 0.0f, AbstractC56224RyX.A0A(j), AbstractC36437HSs.A07(j));
                    }
                } else {
                    if (c56444S6t.A08 == C0RG.A0C && !c58452TGr3.A0A) {
                        c58452TGr3.A0B = true;
                    }
                    if (c58452TGr3.A0B) {
                    }
                }
            }
            C56444S6t c56444S6t2 = this.A0C.A05;
            if (c56444S6t2 == null || c56444S6t2.A0G) {
                A02(graphicsLayer, this, function1, f, j);
            } else {
                AbstractC58463THh.A01("Error: Placement happened before lookahead.");
                throw C0RU.createAndThrow();
            }
        } catch (Throwable th) {
            c58734Tbl.A0b(th);
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x0071 A[PHI: r6
      0x0071: PHI (r6v2 X.TxW) = (r6v1 X.TxW), (r6v1 X.TxW), (r6v4 X.TxW) binds: [B:86:0x0049, B:88:0x004d, B:100:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(C56445S6u c56445S6u) {
        AbstractC58722TbZ abstractC58722TbZ;
        if (c56445S6u.A0L) {
            c56445S6u.A0L = false;
            C58734Tbl c58734Tbl = c56445S6u.A0C.A04;
            TV7 tv7 = c58734Tbl.A0a;
            S7C s7c = ((S7C) tv7.A05).A07;
            for (S7C s7c2 = tv7.A09; !C24750yX.areEqual(s7c2, s7c) && s7c2 != null; s7c2 = s7c2.A07) {
                C56375S3u c56375S3u = TVb.A00;
                AbstractC58722TbZ abstractC58722TbZA0C = S7C.A0C(s7c2, false);
                if (abstractC58722TbZA0C != null && (abstractC58722TbZA0C.A03.A00 & Constants.LOAD_RESULT_NEED_REOPTIMIZATION) != 0 && (abstractC58722TbZ = s7c2.A0h().A04) != null) {
                    while ((abstractC58722TbZA0C.A00 & Constants.LOAD_RESULT_NEED_REOPTIMIZATION) != 0) {
                        if ((abstractC58722TbZA0C.A01 & Constants.LOAD_RESULT_NEED_REOPTIMIZATION) != 0) {
                            C59779TxW c59779TxWA0V = null;
                            AbstractC58722TbZ abstractC58722TbZA00 = abstractC58722TbZA0C;
                            do {
                                if ((abstractC58722TbZA00.A01 & Constants.LOAD_RESULT_NEED_REOPTIMIZATION) == 0 || !(abstractC58722TbZA00 instanceof AbstractC56408S5c)) {
                                    abstractC58722TbZA00 = TVU.A00(c59779TxWA0V);
                                } else {
                                    int i = 0;
                                    for (AbstractC58722TbZ abstractC58722TbZ2 = ((AbstractC56408S5c) abstractC58722TbZA00).A00; abstractC58722TbZ2 != null; abstractC58722TbZ2 = abstractC58722TbZ2.A02) {
                                        if ((abstractC58722TbZ2.A01 & Constants.LOAD_RESULT_NEED_REOPTIMIZATION) != 0) {
                                            i++;
                                            if (i == 1) {
                                                abstractC58722TbZA00 = abstractC58722TbZ2;
                                            } else {
                                                c59779TxWA0V = AbstractC56226RyZ.A0V(c59779TxWA0V);
                                                abstractC58722TbZA00 = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC58722TbZA00);
                                                c59779TxWA0V.A0E(abstractC58722TbZ2);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                            } while (abstractC58722TbZA00 != null);
                        }
                        if (abstractC58722TbZA0C == abstractC58722TbZ || (abstractC58722TbZA0C = abstractC58722TbZA0C.A02) == null) {
                            break;
                        }
                    }
                }
                s7c2.A0o();
            }
            C59779TxW c59779TxWA0E = c58734Tbl.A0E();
            Object[] objArr = c59779TxWA0E.A01;
            int i2 = c59779TxWA0E.A00;
            for (int i3 = 0; i3 < i2; i3++) {
                A04(((C58734Tbl) objArr[i3]).A0Y.A06);
            }
        }
    }

    @Override // p000X.TUX
    public void A0W(GraphicsLayer graphicsLayer, float f, long j) {
        A03(graphicsLayer, null, f, j);
    }

    @Override // p000X.TUX
    public void A0X(Function1 function1, float f, long j) {
        A03(null, function1, f, j);
    }

    public final List A0Y() {
        C58734Tbl c58734Tbl = this.A0C.A04;
        c58734Tbl.A0T();
        boolean z = this.A0K;
        C59779TxW c59779TxW = this.A08;
        if (z) {
            C59779TxW c59779TxWA0E = c58734Tbl.A0E();
            Object[] objArr = c59779TxWA0E.A01;
            int i = c59779TxWA0E.A00;
            for (int i2 = 0; i2 < i; i2++) {
                C58734Tbl c58734Tbl2 = (C58734Tbl) objArr[i2];
                int i3 = c59779TxW.A00;
                C56445S6u c56445S6u = c58734Tbl2.A0Y.A06;
                if (i3 <= i2) {
                    c59779TxW.A0E(c56445S6u);
                } else {
                    c59779TxW.A01[i2] = c56445S6u;
                }
            }
            c59779TxW.A09(C59779TxW.A00(c58734Tbl.A0E()), c59779TxW.A00);
            this.A0K = false;
        }
        return c59779TxW.A07();
    }

    public final void A0Z() {
        C58452TGr c58452TGr = this.A0C;
        if (c58452TGr.A00 > 0) {
            C59779TxW c59779TxWA0E = c58452TGr.A04.A0E();
            Object[] objArr = c59779TxWA0E.A01;
            int i = c59779TxWA0E.A00;
            for (int i2 = 0; i2 < i; i2++) {
                C58734Tbl c58734Tbl = (C58734Tbl) objArr[i2];
                C58452TGr c58452TGr2 = c58734Tbl.A0Y;
                if ((c58452TGr2.A09 || c58452TGr2.A08) && !c58452TGr2.A06.A0O) {
                    c58734Tbl.A0d(false);
                }
                c58452TGr2.A06.A0Z();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0a() {
        this.A0S = true;
        C58734Tbl c58734Tbl = this.A0C.A04;
        C58734Tbl c58734TblA0F = c58734Tbl.A0F();
        float f = ((S7C) AtB()).A00;
        TV7 tv7 = c58734Tbl.A0a;
        S80 s80 = tv7.A05;
        for (S7C s7c = tv7.A09; s7c != s80; s7c = s7c.A07) {
            C24750yX.A0K(s7c, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            f += s7c.A00;
        }
        if (f != this.A02) {
            this.A02 = f;
            if (c58734TblA0F != null) {
                c58734TblA0F.A0P();
                c58734TblA0F.A0J();
            }
        }
        if (!this.A0L) {
            if (c58734TblA0F != null) {
                c58734TblA0F.A0J();
            }
            A00();
            if (this.A0V) {
                if (c58734TblA0F != null) {
                    c58734TblA0F.A0d(false);
                    if (!this.A0V) {
                        C58452TGr c58452TGr = c58734TblA0F.A0Y;
                        if (c58452TGr.A07 == C0RG.A0C) {
                            if (this.A03 != Integer.MAX_VALUE) {
                                AbstractC58463THh.A01("Place was called on a node which was placed already");
                                throw C0RU.createAndThrow();
                            }
                            int i = c58452TGr.A03;
                            this.A03 = i;
                            c58452TGr.A03 = i + 1;
                        }
                    }
                }
                this.A03 = 0;
            }
            Bdc();
        }
        s80.A0n();
        if (c58734TblA0F == null) {
            this.A03 = 0;
        } else if (!this.A0V) {
        }
        Bdc();
    }

    public final boolean A0b(long j) {
        C58734Tbl c58734Tbl = this.A0C.A04;
        try {
            if (c58734Tbl.A0O) {
                throw AnonymousClass001.A0L("measure is called on a deactivated node");
            }
            UCE uceA00 = TIq.A00(c58734Tbl);
            C58734Tbl c58734TblA0F = c58734Tbl.A0F();
            boolean z = true;
            c58734Tbl.A0K = c58734Tbl.A0K || (c58734TblA0F != null && c58734TblA0F.A0K);
            if (!c58734Tbl.A0Y.A06.A0Q && super.A04 == j) {
                ((AndroidComposeView) uceA00).A0i.A0A(c58734Tbl, false);
                c58734Tbl.A0S();
                return false;
            }
            this.A0B.A05 = false;
            AVF(U2R.A00);
            this.A0R = true;
            long j2 = ((TUX) TUX.A0Q(this)).A03;
            A0V(j);
            C58452TGr c58452TGr = this.A0C;
            Integer num = c58452TGr.A07;
            Integer num2 = C0RG.A0Y;
            if (num != num2) {
                AbstractC58463THh.A01("layout state is not idle before measure starts");
                throw C0RU.createAndThrow();
            }
            this.A06 = j;
            Integer num3 = C0RG.A00;
            c58452TGr.A07 = num3;
            this.A0Q = false;
            C58734Tbl c58734Tbl2 = c58452TGr.A04;
            C57268Sk1 c57268Sk1 = ((AndroidComposeView) TIq.A00(c58734Tbl2)).A0j;
            c57268Sk1.A00(c58734Tbl2, this.A0G, c57268Sk1.A06);
            C58452TGr c58452TGr2 = this.A0C;
            if (c58452TGr2.A07 == num3) {
                this.A0O = true;
                this.A0P = true;
                c58452TGr2.A07 = num2;
            }
            S7C s7c = c58452TGr2.A04.A0a.A09;
            if (((TUX) s7c).A03 == j2 && ((TUX) s7c).A01 == super.A01 && ((TUX) s7c).A00 == super.A00) {
                z = false;
            }
            A0U(AbstractC56224RyX.A0K(((TUX) s7c).A01, ((TUX) s7c).A00));
            return z;
        } catch (Throwable th) {
            c58734Tbl.A0b(th);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.UCH
    public void AVF(Function1 function1) {
        C59779TxW c59779TxWA0E = this.A0C.A04.A0E();
        Object[] objArr = c59779TxWA0E.A01;
        int i = c59779TxWA0E.A00;
        for (int i2 = 0; i2 < i; i2++) {
            function1.invoke(((C58734Tbl) objArr[i2]).A0Y.A06);
        }
    }

    @Override // p000X.UCH
    public TH1 AYX() {
        return this.A0B;
    }

    @Override // p000X.UCH
    public S80 AtB() {
        return this.A0C.A04.A0a.A05;
    }

    @Override // p000X.UCH
    public UCH B4P() {
        C58452TGr c58452TGr;
        C58734Tbl c58734TblA0F = this.A0C.A04.A0F();
        if (c58734TblA0F == null || (c58452TGr = c58734TblA0F.A0Y) == null) {
            return null;
        }
        return c58452TGr.A06;
    }

    @Override // p000X.UCH
    public boolean BZx() {
        return this.A0L;
    }

    @Override // p000X.UCH
    public void Bdc() {
        this.A0N = true;
        TH1 th1 = this.A0B;
        th1.A04();
        if (this.A0O) {
            C58734Tbl c58734Tbl = this.A0C.A04;
            C59779TxW c59779TxWA0E = c58734Tbl.A0E();
            Object[] objArr = c59779TxWA0E.A01;
            int i = c59779TxWA0E.A00;
            for (int i2 = 0; i2 < i; i2++) {
                C58734Tbl c58734Tbl2 = (C58734Tbl) objArr[i2];
                if (c58734Tbl2.A0Y.A06.A0Q && c58734Tbl2.A0Y.A06.A0D == C0RG.A00) {
                    C56445S6u c56445S6u = c58734Tbl2.A0Y.A06;
                    if (c56445S6u.A0R) {
                        Constraints constraints = new Constraints(((TUX) c56445S6u).A04);
                        if (c58734Tbl2.A0J == C0RG.A0C) {
                            c58734Tbl2.A0I();
                        }
                        if (c58734Tbl2.A0Y.A06.A0b(constraints.A00)) {
                            C58734Tbl.A0C(c58734Tbl, false, true, true);
                        }
                    }
                }
            }
        }
        if (this.A0P || (!((AbstractC56446S6v) AtB()).A04 && this.A0O)) {
            this.A0O = false;
            C58452TGr c58452TGr = this.A0C;
            Integer num = c58452TGr.A07;
            c58452TGr.A07 = C0RG.A0C;
            if (c58452TGr.A09) {
                c58452TGr.A09 = false;
                if (!c58452TGr.A08) {
                    c58452TGr.A03(c58452TGr.A00 - 1);
                }
            }
            C58734Tbl c58734Tbl3 = c58452TGr.A04;
            C57268Sk1 c57268Sk1 = ((AndroidComposeView) TIq.A00(c58734Tbl3)).A0j;
            c57268Sk1.A00(c58734Tbl3, this.A0F, c57268Sk1.A01);
            this.A0C.A07 = num;
            if (((AbstractC56446S6v) AtB()).A04 && c58452TGr.A09) {
                requestLayout();
            }
            this.A0P = false;
        }
        if (th1.A03) {
            th1.A04();
            if (th1.A01 != null) {
                th1.A03();
            }
        }
        this.A0N = false;
    }

    @Override // p000X.InterfaceC60139UAf
    public int Biw(int i) {
        C58452TGr c58452TGr = this.A0C;
        if (!AbstractC57410Smo.A00(c58452TGr.A04)) {
            A01();
            return TUX.A0Q(this).Biw(i);
        }
        C56444S6t c56444S6t = c58452TGr.A05;
        C24750yX.A0F(c56444S6t);
        return c56444S6t.Biw(i);
    }

    @Override // p000X.InterfaceC60139UAf
    public int Biz(int i) {
        C58452TGr c58452TGr = this.A0C;
        if (!AbstractC57410Smo.A00(c58452TGr.A04)) {
            A01();
            return TUX.A0Q(this).Biz(i);
        }
        C56444S6t c56444S6t = c58452TGr.A05;
        C24750yX.A0F(c56444S6t);
        return c56444S6t.Biz(i);
    }

    @Override // p000X.UCI
    public TUX Bju(long j) {
        C58734Tbl c58734Tbl = this.A0C.A04;
        Integer num = c58734Tbl.A0J;
        Integer num2 = C0RG.A0C;
        if (num == num2) {
            c58734Tbl.A0I();
        }
        if (AbstractC57410Smo.A00(c58734Tbl)) {
            C56444S6t c56444S6t = this.A0C.A05;
            C24750yX.A0F(c56444S6t);
            c56444S6t.A09 = num2;
            c56444S6t.Bju(j);
        }
        C58734Tbl c58734TblA0F = c58734Tbl.A0F();
        if (c58734TblA0F != null) {
            if (this.A0D != num2 && !c58734Tbl.A0K) {
                AbstractC58463THh.A01("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
                throw C0RU.createAndThrow();
            }
            Integer num3 = c58734TblA0F.A0Y.A07;
            int iIntValue = num3.intValue();
            if (iIntValue == 0) {
                num2 = C0RG.A00;
            } else {
                if (iIntValue != 2) {
                    throw C18O.A0W("Measurable could be only measured from the parent's measure or layout block. Parents state is ", AbstractC57409Smn.A00(num3));
                }
                num2 = C0RG.A01;
            }
        }
        this.A0D = num2;
        A0b(j);
        return this;
    }

    @Override // p000X.InterfaceC60139UAf
    public int BkH(int i) {
        C58452TGr c58452TGr = this.A0C;
        if (!AbstractC57410Smo.A00(c58452TGr.A04)) {
            A01();
            return TUX.A0Q(this).BkH(i);
        }
        C56444S6t c56444S6t = c58452TGr.A05;
        C24750yX.A0F(c56444S6t);
        return c56444S6t.BkH(i);
    }

    @Override // p000X.InterfaceC60139UAf
    public int BkK(int i) {
        C58452TGr c58452TGr = this.A0C;
        if (!AbstractC57410Smo.A00(c58452TGr.A04)) {
            A01();
            return TUX.A0Q(this).BkK(i);
        }
        C56444S6t c56444S6t = c58452TGr.A05;
        C24750yX.A0F(c56444S6t);
        return c56444S6t.BkK(i);
    }

    @Override // p000X.UCH
    public void CrO() {
        C58734Tbl.A0C(this.A0C.A04, false, true, true);
    }

    @Override // p000X.InterfaceC60092U7m
    public void DIm(boolean z) {
        S7C s7cA0Q = TUX.A0Q(this);
        if (z != ((AbstractC56446S6v) s7cA0Q).A03) {
            ((AbstractC56446S6v) s7cA0Q).A03 = z;
            this.A0W = true;
        }
    }

    @Override // p000X.UCH
    public void requestLayout() {
        this.A0C.A04.A0d(false);
    }
}
