package p000X;

import com.facebook.common.dextricks.Constants;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class S78 extends AbstractC56408S5c implements InterfaceC60171UCb, InterfaceC50573Oao, UCS, UCT, UCP {
    public static final C57351Slr A06 = new C57351Slr();
    public C58599TYx A00;
    public InterfaceC60160UBq A01;
    public UCQ A02;
    public InterfaceC60153UAx A03;
    public InterfaceC60088U7i A04;
    public Function1 A05;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r4v5, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public static final S6K A00(S78 s78) {
        InterfaceC60171UCb interfaceC60171UCb;
        TV7 tv7;
        if (s78.A09) {
            C57352Sls c57352Sls = S6K.A02;
            AbstractC58722TbZ abstractC58722TbZ = ((AbstractC58722TbZ) s78).A03;
            if (!abstractC58722TbZ.A09) {
                AbstractC58463THh.A01("visitAncestors called on an unattached node");
                throw C0RU.createAndThrow();
            }
            AbstractC58722TbZ abstractC58722TbZ2 = abstractC58722TbZ.A04;
            C58734Tbl c58734TblA02 = TVU.A02(s78);
            loop0: while (true) {
                if (c58734TblA02 == null) {
                    interfaceC60171UCb = null;
                    break;
                }
                if (TV7.A00(c58734TblA02, Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED) != 0) {
                    while (abstractC58722TbZ2 != null) {
                        if ((abstractC58722TbZ2.A01 & Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED) != 0) {
                            AbstractC56408S5c abstractC56408S5cA0W = abstractC58722TbZ2;
                            C59779TxW c59779TxWA0V = null;
                            do {
                                if (abstractC56408S5cA0W instanceof InterfaceC60171UCb) {
                                    interfaceC60171UCb = (InterfaceC60171UCb) abstractC56408S5cA0W;
                                    if (C24750yX.areEqual(c57352Sls, interfaceC60171UCb.BKz())) {
                                        break loop0;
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
                }
                c58734TblA02 = c58734TblA02.A0F();
                abstractC58722TbZ2 = (c58734TblA02 == null || (tv7 = c58734TblA02.A0a) == null) ? null : tv7.A04;
            }
            if (interfaceC60171UCb instanceof S6K) {
                return (S6K) interfaceC60171UCb;
            }
        }
        return null;
    }

    public static final void A01(S78 s78, InterfaceC60050U5k interfaceC60050U5k, InterfaceC60160UBq interfaceC60160UBq) {
        if (!s78.A09) {
            ((C58601TYz) interfaceC60160UBq).A00.DG3(interfaceC60050U5k);
            return;
        }
        InterfaceC880948m interfaceC880948m = (InterfaceC880948m) s78.A07().getCoroutineContext().get(InterfaceC880948m.A00);
        AbstractC42681u7.A02(null, null, new C22389Akp(interfaceC60160UBq, interfaceC60050U5k, interfaceC880948m != null ? interfaceC880948m.BUu(new C59830TyM(interfaceC60160UBq, interfaceC60050U5k, 2)) : null, (InterfaceC09350Kg) null, 1), s78.A07(), 3);
    }

    public final void A0H(InterfaceC60160UBq interfaceC60160UBq) {
        C58599TYx c58599TYx;
        if (C24750yX.areEqual(this.A01, interfaceC60160UBq)) {
            return;
        }
        InterfaceC60160UBq interfaceC60160UBq2 = this.A01;
        if (interfaceC60160UBq2 != null && (c58599TYx = this.A00) != null) {
            C58596TYu c58596TYu = new C58596TYu();
            c58596TYu.A00 = c58599TYx;
            AbstractC56408S5c.A02(interfaceC60160UBq2, c58596TYu);
        }
        this.A00 = null;
        this.A01 = interfaceC60160UBq;
    }

    @Override // p000X.InterfaceC50573Oao
    public void A9D(InterfaceC60094U7o interfaceC60094U7o) {
        interfaceC60094U7o.Cvk(T9h.A08, Boolean.valueOf(((C56410S5e) this.A02).A0G().BXj()));
        AbstractC58722TbZ.A06(AbstractC58316T9g.A0I, interfaceC60094U7o, new C59930U0l(this, 0));
    }

    @Override // p000X.InterfaceC50573Oao
    public /* synthetic */ boolean BDp() {
        return false;
    }

    @Override // p000X.InterfaceC50573Oao
    public /* synthetic */ boolean BDv() {
        return false;
    }

    @Override // p000X.InterfaceC60171UCb
    public Object BKz() {
        return A06;
    }

    @Override // p000X.InterfaceC50573Oao
    public /* synthetic */ boolean BYF() {
        return true;
    }

    @Override // p000X.UCS
    public void C87(InterfaceC60153UAx interfaceC60153UAx) {
        S6K s6kA00;
        InterfaceC60153UAx interfaceC60153UAx2;
        this.A03 = interfaceC60153UAx;
        if (((C56410S5e) this.A02).A0G().BXj()) {
            if (interfaceC60153UAx.BVT()) {
                InterfaceC60153UAx interfaceC60153UAx3 = this.A03;
                if (interfaceC60153UAx3 == null || !interfaceC60153UAx3.BVT() || (s6kA00 = A00(this)) == null) {
                    return;
                } else {
                    interfaceC60153UAx2 = this.A03;
                }
            } else {
                s6kA00 = A00(this);
                if (s6kA00 == null) {
                    return;
                } else {
                    interfaceC60153UAx2 = null;
                }
            }
            s6kA00.A0F(interfaceC60153UAx2);
        }
    }

    @Override // p000X.UCT
    public void CIA() {
        C03G c03g = new C03G();
        AbstractC57411Smp.A00(this, new C59816Ty8(c03g, this, 2));
        InterfaceC60089U7j interfaceC60089U7j = (InterfaceC60089U7j) c03g.element;
        if (((C56410S5e) this.A02).A0G().BXj()) {
            InterfaceC60088U7i interfaceC60088U7i = this.A04;
            if (interfaceC60088U7i != null) {
                interfaceC60088U7i.release();
            }
            this.A04 = interfaceC60089U7j != null ? interfaceC60089U7j.ChE() : null;
        }
    }
}
