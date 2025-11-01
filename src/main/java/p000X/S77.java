package p000X;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p002ui.input.pointer.SuspendingPointerInputModifierNode;
import com.facebook.common.dextricks.Constants;
import com.facebook.privacy.e2ee.KeyPairVersion;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class S77 extends AbstractC56408S5c implements InterfaceC60170UCa, InterfaceC60171UCb, InterfaceC50573Oao, UCR, UCT, UCP {
    public static final C57345Sll A0I = new C57345Sll();
    public InterfaceC60159UBo A00;
    public C58600TYy A01;
    public InterfaceC60160UBq A02;
    public InterfaceC60160UBq A03;
    public TZ0 A04;
    public SuspendingPointerInputModifierNode A05;
    public U6A A06;
    public Function0 A07;
    public InterfaceC880948m A08;
    public boolean A09;
    public boolean A0A;
    public long A0B;
    public InterfaceC60159UBo A0C;
    public TGG A0D;
    public boolean A0E;
    public final C42161t3 A0F;
    public final S78 A0G;
    public final Object A0H;

    public S77(InterfaceC60159UBo interfaceC60159UBo, InterfaceC60160UBq interfaceC60160UBq, TGG tgg, Function0 function0, boolean z, boolean z2) {
        this.A02 = interfaceC60160UBq;
        this.A0C = interfaceC60159UBo;
        this.A0E = z;
        this.A0D = tgg;
        this.A09 = z2;
        this.A07 = function0;
        C59931U0m c59931U0m = new C59931U0m(this, 0);
        S78 s78 = new S78();
        s78.A01 = interfaceC60160UBq;
        s78.A05 = c59931U0m;
        U12 u12 = new U12(s78);
        C56410S5e c56410S5e = new C56410S5e();
        c56410S5e.A01 = u12;
        c56410S5e.A00 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        s78.A0F(c56410S5e);
        s78.A02 = c56410S5e;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0G = s78;
        C42161t3 c42161t3 = AbstractC42141sx.A00;
        C42161t3 c42161t32 = new C42161t3();
        long[] jArr = AbstractC42111su.A00;
        C42161t3.A02(c42161t32, 6);
        this.A0F = c42161t32;
        this.A0B = 0L;
        InterfaceC60160UBq interfaceC60160UBq2 = this.A02;
        this.A03 = interfaceC60160UBq2;
        this.A0A = AnonymousClass001.A1T(interfaceC60160UBq2);
        this.A0H = A0I;
    }

    public static final void A01(S77 s77) {
        C58600TYy c58600TYy = s77.A01;
        if (c58600TYy != null) {
            C58597TYv c58597TYv = new C58597TYv();
            c58597TYv.A00 = c58600TYy;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            InterfaceC60160UBq interfaceC60160UBq = s77.A02;
            if (interfaceC60160UBq != null) {
                AbstractC56224RyX.A1J(interfaceC60160UBq, c58597TYv, s77.A07(), 1);
            }
            s77.A01 = null;
        }
    }

    public static final void A03(S77 s77) {
        if (s77.A06 == null) {
            InterfaceC60159UBo interfaceC60159UBo = s77.A0E ? s77.A00 : s77.A0C;
            if (interfaceC60159UBo != null) {
                InterfaceC60160UBq c58601TYz = s77.A02;
                if (c58601TYz == null) {
                    c58601TYz = new C58601TYz();
                    s77.A02 = c58601TYz;
                }
                s77.A0G.A0H(c58601TYz);
                InterfaceC60160UBq interfaceC60160UBq = s77.A02;
                C24750yX.A0F(interfaceC60160UBq);
                U6A u6aAIp = interfaceC60159UBo.AIp(interfaceC60160UBq);
                s77.A0F(u6aAIp);
                s77.A06 = u6aAIp;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0054 A[EDGE_INSN: B:155:0x0054->B:115:0x0054 BREAK  A[LOOP:0: B:98:0x0021->B:159:0x0021], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [X.TbZ] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A04(S77 s77) {
        String str;
        C0BN c0bn = new C0BN();
        C57355Slv c57355Slv = S6J.A02;
        AbstractC58722TbZ abstractC58722TbZ = ((AbstractC58722TbZ) s77).A03;
        if (abstractC58722TbZ.A09) {
            AbstractC58722TbZ abstractC58722TbZ2 = abstractC58722TbZ.A04;
            C58734Tbl c58734TblA02 = TVU.A02(s77);
            if (c58734TblA02 != null) {
                loop0: while (true) {
                    if (TV7.A00(c58734TblA02, Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED) != 0) {
                        while (abstractC58722TbZ2 != null) {
                            if ((abstractC58722TbZ2.A01 & Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED) != 0) {
                                AbstractC56408S5c abstractC56408S5cA0W = abstractC58722TbZ2;
                                C59779TxW c59779TxWA0V = null;
                                do {
                                    if (abstractC56408S5cA0W instanceof InterfaceC60171UCb) {
                                        InterfaceC60171UCb interfaceC60171UCb = (InterfaceC60171UCb) abstractC56408S5cA0W;
                                        if (C24750yX.areEqual(c57355Slv, interfaceC60171UCb.BKz())) {
                                            if (!c0bn.element) {
                                                boolean z = ((S6J) interfaceC60171UCb).A01;
                                                c0bn.element = z;
                                                if (!(!z)) {
                                                    break loop0;
                                                }
                                            }
                                        }
                                    } else if ((abstractC56408S5cA0W.A01 & Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED) != 0 && (abstractC56408S5cA0W instanceof AbstractC56408S5c)) {
                                        AbstractC58722TbZ abstractC58722TbZ3 = abstractC56408S5cA0W.A00;
                                        int i = 0;
                                        abstractC56408S5cA0W = abstractC56408S5cA0W;
                                        while (abstractC58722TbZ3 != null) {
                                            if ((abstractC58722TbZ3.A01 & Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED) != 0) {
                                                i++;
                                                if (i == 1) {
                                                    abstractC56408S5cA0W = abstractC58722TbZ3;
                                                } else {
                                                    c59779TxWA0V = AbstractC56226RyZ.A0V(c59779TxWA0V);
                                                    abstractC56408S5cA0W = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC56408S5cA0W);
                                                    c59779TxWA0V.A0E(abstractC58722TbZ3);
                                                }
                                            }
                                            abstractC58722TbZ3 = abstractC58722TbZ3.A02;
                                            abstractC56408S5cA0W = abstractC56408S5cA0W;
                                        }
                                        if (i == 1) {
                                        }
                                    }
                                    abstractC56408S5cA0W = TVU.A00(c59779TxWA0V);
                                } while (abstractC56408S5cA0W != 0);
                            }
                            abstractC58722TbZ2 = abstractC58722TbZ2.A04;
                        }
                        c58734TblA02 = c58734TblA02.A0F();
                        if (c58734TblA02 != null) {
                            break;
                        }
                        TV7 tv7 = c58734TblA02.A0a;
                        abstractC58722TbZ2 = tv7 != null ? tv7.A04 : null;
                    } else {
                        c58734TblA02 = c58734TblA02.A0F();
                        if (c58734TblA02 != null) {
                        }
                    }
                }
            }
            if (c0bn.element) {
                return true;
            }
            long j = AbstractC26622Cgn.A00;
            if (((AbstractC58722TbZ) s77).A03.A09) {
                Object objA00 = TIq.A00(TVU.A02(s77));
                C24750yX.A0K(objA00, C18M.A00(0));
                do {
                    objA00 = ((View) objA00).getParent();
                    if (objA00 == null || !(objA00 instanceof ViewGroup)) {
                        return false;
                    }
                } while (!((ViewGroup) objA00).shouldDelayChildPressedState());
                return true;
            }
            str = "Cannot get View because the Modifier node is not currently attached.";
        } else {
            str = "visitAncestors called on an unattached node";
        }
        AbstractC58463THh.A01(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0H() {
        InterfaceC60160UBq interfaceC60160UBq = this.A02;
        if (interfaceC60160UBq != null) {
            TZ0 tz0 = this.A04;
            if (tz0 != null) {
                TZ1 tz1 = new TZ1();
                tz1.A00 = tz0;
                AbstractC56408S5c.A02(interfaceC60160UBq, tz1);
            }
            C58600TYy c58600TYy = this.A01;
            if (c58600TYy != null) {
                C58597TYv c58597TYv = new C58597TYv();
                c58597TYv.A00 = c58600TYy;
                AbstractC56408S5c.A02(interfaceC60160UBq, c58597TYv);
            }
            C42161t3 c42161t3 = this.A0F;
            Object[] objArr = c42161t3.A04;
            long[] jArr = c42161t3.A03;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                        int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                        for (int i2 = 0; i2 < iA06; i2++) {
                            if ((255 & j) < 128) {
                                TZ0 tz02 = (TZ0) AbstractC56224RyX.A0g(objArr, i, i2);
                                TZ1 tz12 = new TZ1();
                                tz12.A00 = tz02;
                                AbstractC56408S5c.A02(interfaceC60160UBq, tz12);
                            }
                            j >>= 8;
                        }
                        if (iA06 != 8) {
                            break;
                        } else if (i == length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
        }
        this.A04 = null;
        this.A01 = null;
        this.A0F.A06();
    }

    public final void A0I() {
        InterfaceC60160UBq interfaceC60160UBq = this.A02;
        if (interfaceC60160UBq != null) {
            InterfaceC880948m interfaceC880948m = this.A08;
            if (interfaceC880948m == null || !interfaceC880948m.BV1()) {
                TZ0 tz0 = this.A04;
                if (tz0 != null) {
                    AbstractC56224RyX.A1J(tz0, interfaceC60160UBq, A07(), 2);
                }
            } else {
                InterfaceC880948m interfaceC880948m2 = this.A08;
                if (interfaceC880948m2 != null) {
                    interfaceC880948m2.ADv(null);
                }
            }
            this.A04 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0059 A[PHI: r1
      0x0059: PHI (r1v3 boolean) = (r1v1 boolean), (r1v4 boolean) binds: [B:76:0x0071, B:68:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0071 A[PHI: r1
      0x0071: PHI (r1v1 boolean) = (r1v0 boolean), (r1v4 boolean), (r1v4 boolean) binds: [B:64:0x004e, B:66:0x0053, B:68:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0J(InterfaceC60159UBo interfaceC60159UBo, InterfaceC60160UBq interfaceC60160UBq, TGG tgg, Function0 function0, boolean z, boolean z2) {
        boolean z3;
        if (C24750yX.areEqual(this.A03, interfaceC60160UBq)) {
            z3 = false;
        } else {
            A0H();
            this.A03 = interfaceC60160UBq;
            this.A02 = interfaceC60160UBq;
            z3 = true;
        }
        if (!C24750yX.areEqual(this.A0C, interfaceC60159UBo)) {
            this.A0C = interfaceC60159UBo;
            z3 = true;
        }
        if (this.A0E != z) {
            this.A0E = z;
            if (z) {
                CIA();
            }
            z3 = true;
        }
        if (this.A09 != z2) {
            S78 s78 = this.A0G;
            if (z2) {
                A0F(s78);
            } else {
                A0G(s78);
                A0H();
            }
            AbstractC57412Smq.A00(this);
            this.A09 = z2;
        }
        if (!C24750yX.areEqual(this.A0D, tgg)) {
            this.A0D = tgg;
            AbstractC57412Smq.A00(this);
        }
        this.A07 = function0;
        boolean z4 = this.A0A;
        boolean zA1T = AnonymousClass001.A1T(this.A03);
        if (z4 != zA1T) {
            this.A0A = zA1T;
            z4 = zA1T;
            if (zA1T || this.A06 != null) {
                if (z3) {
                    U6A u6a = this.A06;
                    if (u6a != null) {
                        A0G(u6a);
                    } else if (!z4) {
                    }
                    this.A06 = null;
                    A03(this);
                }
            }
        }
        this.A0G.A0H(this.A02);
    }

    @Override // p000X.InterfaceC50573Oao
    public final void A9D(InterfaceC60094U7o interfaceC60094U7o) {
        TGG tgg = this.A0D;
        if (tgg != null) {
            THm.A00(interfaceC60094U7o, tgg.A00);
        }
        AbstractC58722TbZ.A06(AbstractC58316T9g.A0A, interfaceC60094U7o, C59819TyB.A00(this, 4));
        if (this.A09) {
            this.A0G.A9D(interfaceC60094U7o);
        } else {
            interfaceC60094U7o.Cvk(T9h.A05, C0Es.A00);
        }
        if (this instanceof S45) {
            interfaceC60094U7o.Cvk(T9h.A0a, ((S45) this).A02 ? EnumC56737STu.A03 : EnumC56737STu.A02);
            return;
        }
        if (this instanceof S44) {
            interfaceC60094U7o.Cvk(T9h.A0T, Boolean.valueOf(((S44) this).A00));
        } else if (this instanceof S43) {
            S43 s43 = (S43) this;
            if (s43.A02 != null) {
                AbstractC58722TbZ.A06(AbstractC58316T9g.A0C, interfaceC60094U7o, C59819TyB.A00(s43, 5));
            }
        }
    }

    @Override // p000X.InterfaceC50573Oao
    public /* synthetic */ boolean BDp() {
        return false;
    }

    @Override // p000X.InterfaceC50573Oao
    public final boolean BDv() {
        return true;
    }

    @Override // p000X.InterfaceC60171UCb
    public Object BKz() {
        return this.A0H;
    }

    @Override // p000X.InterfaceC60170UCa
    public /* synthetic */ boolean BUQ() {
        return false;
    }

    @Override // p000X.InterfaceC50573Oao
    public /* synthetic */ boolean BYF() {
        return true;
    }

    @Override // p000X.InterfaceC60170UCa
    /* renamed from: BtC */
    public void CeB() {
        C58600TYy c58600TYy;
        InterfaceC60160UBq interfaceC60160UBq = this.A02;
        if (interfaceC60160UBq != null && (c58600TYy = this.A01) != null) {
            C58597TYv c58597TYv = new C58597TYv();
            c58597TYv.A00 = c58600TYy;
            AbstractC56408S5c.A02(interfaceC60160UBq, c58597TYv);
        }
        this.A01 = null;
        SuspendingPointerInputModifierNode suspendingPointerInputModifierNode = this.A05;
        if (suspendingPointerInputModifierNode != null) {
            suspendingPointerInputModifierNode.CeB();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x0097, code lost:
    
        if (r1 == false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0104, code lost:
    
        if (r3 == false) goto L142;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x009c  */
    @Override // p000X.UCR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean CAo(KeyEvent keyEvent) {
        int action;
        Object objA05;
        Function0 function0;
        boolean z;
        boolean z2;
        A03(this);
        long jA0I = AbstractC56224RyX.A0I(keyEvent.getKeyCode());
        if (this.A09 && keyEvent.getAction() == 0) {
            long jA0I2 = AbstractC56224RyX.A0I(keyEvent.getKeyCode());
            if (jA0I2 == AbstractC58314T9b.A01 || jA0I2 == AbstractC58314T9b.A06 || jA0I2 == AbstractC58314T9b.A0A || jA0I2 == AbstractC58314T9b.A0D) {
                C42161t3 c42161t3 = this.A0F;
                if (c42161t3.A04(jA0I)) {
                    z = false;
                } else {
                    long j = this.A0B;
                    TZ0 tz0 = new TZ0();
                    tz0.A00 = j;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c42161t3.A07(jA0I, tz0);
                    if (this.A02 != null) {
                        AbstractC56224RyX.A1J(this, tz0, A07(), 6);
                    }
                    z = true;
                }
                if (this instanceof S43) {
                    S43 s43 = (S43) this;
                    long jA0I3 = AbstractC56224RyX.A0I(keyEvent.getKeyCode());
                    if (s43.A02 != null) {
                        C42161t3 c42161t32 = s43.A01;
                        if (c42161t32.A03(jA0I3) == null) {
                            c42161t32.A07(jA0I3, AbstractC42681u7.A02(null, null, new C44832L7p(s43, null, 2), s43.A07(), 3));
                            z2 = true;
                        }
                        if (0 == 0) {
                            throw new NullPointerException("job");
                        }
                    }
                    z2 = false;
                    if (0 == 0) {
                    }
                }
                return z;
            }
        } else {
            if (!this.A09 || (action = keyEvent.getAction()) == 0 || action != 1) {
                return false;
            }
            long jA0I4 = AbstractC56224RyX.A0I(keyEvent.getKeyCode());
            if ((jA0I4 != AbstractC58314T9b.A01 && jA0I4 != AbstractC58314T9b.A06 && jA0I4 != AbstractC58314T9b.A0A && jA0I4 != AbstractC58314T9b.A0D) || (objA05 = this.A0F.A05(jA0I)) == null) {
                return false;
            }
            if (this.A02 != null) {
                AbstractC56224RyX.A1J(this, objA05, A07(), 7);
            }
            if (this instanceof S43) {
                S43 s432 = (S43) this;
                long jA0I5 = AbstractC56224RyX.A0I(keyEvent.getKeyCode());
                C42161t3 c42161t33 = s432.A01;
                Object objA03 = c42161t33.A03(jA0I5);
                boolean z3 = false;
                if (objA03 != null) {
                    InterfaceC880948m interfaceC880948m = (InterfaceC880948m) objA03;
                    if (interfaceC880948m != null) {
                        if (interfaceC880948m.BV1()) {
                            interfaceC880948m.ADv(null);
                        } else {
                            z3 = true;
                        }
                    }
                    c42161t33.A05(jA0I5);
                }
                function0 = ((S77) s432).A07;
            } else {
                function0 = this.A07;
            }
            function0.invoke();
        }
        return true;
    }

    @Override // p000X.UCT
    public void CIA() {
        if (this.A0E) {
            AbstractC57411Smp.A00(this, C59819TyB.A00(this, 3));
        }
    }

    public void CL7(TCs tCs, SUB sub, long j) {
        C4D0 c4d0A07;
        int i;
        long j2 = (((j << 32) >> 33) & KeyPairVersion.UINT32MAX) | ((j >> 33) << 32);
        this.A0B = AbstractC56226RyZ.A0S((int) (j2 >> 32), (int) (j2 & KeyPairVersion.UINT32MAX));
        A03(this);
        if (this.A09 && sub == SUB.A04) {
            int i2 = tCs.A00;
            if (AnonymousClass001.A1P(i2, 4)) {
                c4d0A07 = A07();
                i = 0;
            } else if (i2 == 5) {
                c4d0A07 = A07();
                i = 1;
            }
            AbstractC42681u7.A02(null, null, new C44832L7p(this, null, i), c4d0A07, 3);
        }
        SuspendingPointerInputModifierNode s6o = this.A05;
        if (s6o == null) {
            if (!(this instanceof S43)) {
                return;
            }
            C58679Tar c58679Tar = new C58679Tar(this, 1);
            TCs tCs2 = AbstractC57763Sul.A00;
            s6o = new S6O(c58679Tar, null);
            A0F(s6o);
            this.A05 = s6o;
        }
        s6o.CL7(tCs, sub, j);
    }

    @Override // p000X.InterfaceC60170UCa
    public /* synthetic */ boolean D7G() {
        return false;
    }
}
