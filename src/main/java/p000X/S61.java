package p000X;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier;
import androidx.compose.p002ui.platform.AndroidComposeView;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes11.dex */
public final class S61 extends AbstractC58722TbZ implements UCY, InterfaceC60170UCa, InterfaceC50573Oao, UCK, UCX, UCW, InterfaceC60091U7l, UCS, InterfaceC21919Acd, UCU, UCL, UCM, UCN {
    public UCB A00;
    public C56447S6w A01;
    public HashSet A02;
    public InterfaceC60153UAx A03;

    public static final void A00(S61 s61) {
        if (!s61.A09) {
            AbstractC58463THh.A01("unInitializeModifier called on unattached node");
            throw C0RU.createAndThrow();
        }
        UCB ucb = s61.A00;
        if ((((AbstractC58722TbZ) s61).A01 & 32) != 0) {
            if (ucb instanceof UC7) {
                TDT tdt = ((AndroidComposeView) TVU.A05(s61)).A0f;
                C57099Sdq c57099Sdq = AbstractC57743SuR.A00;
                tdt.A02.A0E(TVU.A02(s61));
                tdt.A03.A0E(c57099Sdq);
                if (!tdt.A05) {
                    tdt.A05 = true;
                    tdt.A04.CmU(new C56252Rz4(tdt, 5));
                }
            }
            if (ucb instanceof UC9) {
                ((UC9) ucb).CFg(T9C.A00);
            }
        }
        if ((((AbstractC58722TbZ) s61).A01 & 8) != 0) {
            TVU.A05(s61).CTH();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(S61 s61, boolean z) {
        TDT tdt;
        if (!s61.A09) {
            AbstractC58463THh.A01("initializeModifier called on unattached node");
            throw C0RU.createAndThrow();
        }
        UCB ucb = s61.A00;
        if ((((AbstractC58722TbZ) s61).A01 & 32) != 0) {
            if (ucb instanceof UC9) {
                TVU.A05(s61).CmU(new C56252Rz4(s61, 6));
            }
            if (ucb instanceof UC7) {
                UC7 uc7 = (UC7) ucb;
                C56447S6w c56447S6w = s61.A01;
                if (c56447S6w != null) {
                    C57099Sdq c57099Sdq = AbstractC57743SuR.A00;
                    if (c56447S6w.A01(c57099Sdq)) {
                        c56447S6w.A00 = uc7;
                        tdt = ((AndroidComposeView) TVU.A05(s61)).A0f;
                    } else {
                        C56447S6w c56447S6w2 = new C56447S6w();
                        c56447S6w2.A00 = uc7;
                        s61.A01 = c56447S6w2;
                        AbstractC58722TbZ abstractC58722TbZ = TVU.A02(s61).A0a.A04;
                        C24750yX.A0K(abstractC58722TbZ, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode");
                        if (((C56407S5b) abstractC58722TbZ).A00) {
                            tdt = ((AndroidComposeView) TVU.A05(s61)).A0f;
                            c57099Sdq = AbstractC57743SuR.A00;
                        }
                    }
                    tdt.A00.A0E(s61);
                    tdt.A01.A0E(c57099Sdq);
                    if (!tdt.A05) {
                        tdt.A05 = true;
                        tdt.A04.CmU(new C56252Rz4(tdt, 5));
                    }
                }
            }
        }
        if ((((AbstractC58722TbZ) s61).A01 & 4) != 0 && !z) {
            TVU.A03(s61).A0l();
        }
        if ((((AbstractC58722TbZ) s61).A01 & 2) != 0) {
            AbstractC58722TbZ abstractC58722TbZ2 = TVU.A02(s61).A0a.A04;
            C24750yX.A0K(abstractC58722TbZ2, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode");
            if (((C56407S5b) abstractC58722TbZ2).A00) {
                S7C s7c = s61.A05;
                C24750yX.A0F(s7c);
                ((S81) s7c).A0x(s61);
                InterfaceC60142UAi interfaceC60142UAi = s7c.A09;
                if (interfaceC60142UAi != null) {
                    interfaceC60142UAi.invalidate();
                }
            }
            if (!z) {
                TVU.A03(s61).A0l();
                TVU.A07(s61);
            }
        }
        if (ucb instanceof UC6) {
            C58734Tbl c58734TblA02 = TVU.A02(s61);
            LazyListState lazyListState = ((C58714TbR) ((UC6) ucb)).A00;
            U9A u9a = LazyListState.A0O;
            lazyListState.A02 = c58734TblA02;
        }
        if ((((AbstractC58722TbZ) s61).A01 & 256) != 0 && (ucb instanceof UC4)) {
            AbstractC58722TbZ abstractC58722TbZ3 = TVU.A02(s61).A0a.A04;
            C24750yX.A0K(abstractC58722TbZ3, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode");
            if (((C56407S5b) abstractC58722TbZ3).A00) {
                TVU.A07(s61);
            }
        }
        if ((((AbstractC58722TbZ) s61).A01 & 8) != 0) {
            TVU.A05(s61).CTH();
        }
    }

    public final void A0F() {
        if (this.A09) {
            this.A02.clear();
            ((AndroidComposeView) TVU.A05(this)).A0j.A00(this, new C56252Rz4(this, 7), T9C.A01);
        }
    }

    @Override // p000X.InterfaceC50573Oao
    public void A9D(InterfaceC60094U7o interfaceC60094U7o) {
        UCB ucb = this.A00;
        C24750yX.A0K(ucb, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier");
        C59567Tsa c59567TsaBCx = ((UCA) ucb).BCx();
        C24750yX.A0K(interfaceC60094U7o, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration");
        C59567Tsa c59567Tsa = (C59567Tsa) interfaceC60094U7o;
        if (c59567TsaBCx.A01) {
            c59567Tsa.A01 = true;
        }
        if (c59567TsaBCx.A00) {
            c59567Tsa.A00 = true;
        }
        C42121sv c42121sv = c59567TsaBCx.A03;
        Object[] objArr = c42121sv.A03;
        Object[] objArr2 = c42121sv.A04;
        long[] jArr = c42121sv.A02;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                int iA09 = AbstractC56224RyX.A09(i, length);
                for (int i2 = 0; i2 < iA09; i2++) {
                    if ((255 & j) < 128) {
                        int i3 = (i << 3) + i2;
                        Object obj = objArr[i3];
                        Object obj2 = objArr2[i3];
                        C42121sv c42121sv2 = c59567Tsa.A03;
                        if (!c42121sv2.A05(obj)) {
                            c42121sv2.A0E(obj, obj2);
                        } else if (obj2 instanceof TGV) {
                            Object objA04 = c42121sv2.A04(obj);
                            C24750yX.A0K(objA04, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                            TGV tgv = (TGV) objA04;
                            String str = tgv.A00;
                            if (str == null) {
                                str = ((TGV) obj2).A00;
                            }
                            C0RO c0ro = tgv.A01;
                            if (c0ro == null) {
                                c0ro = ((TGV) obj2).A01;
                            }
                            c42121sv2.A0E(obj, new TGV(str, c0ro));
                        }
                    }
                    j >>= 8;
                }
                if (iA09 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // p000X.UCW
    public void APU(UCD ucd) {
        C24750yX.A0K(this.A00, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier");
        ucd.APe();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v2, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // p000X.InterfaceC60091U7l
    public Object AhW(C57099Sdq c57099Sdq) {
        this.A02.add(c57099Sdq);
        AbstractC58722TbZ abstractC58722TbZ = super.A03;
        if (!abstractC58722TbZ.A09) {
            AbstractC58463THh.A01("visitAncestors called on an unattached node");
            throw C0RU.createAndThrow();
        }
        AbstractC58722TbZ abstractC58722TbZ2 = abstractC58722TbZ.A04;
        C58734Tbl c58734TblA02 = TVU.A02(this);
        if (c58734TblA02 != null) {
            while (true) {
                if ((c58734TblA02.A0a.A03.A00 & 32) != 0) {
                    while (abstractC58722TbZ2 != null) {
                        if ((abstractC58722TbZ2.A01 & 32) != 0) {
                            AbstractC56408S5c abstractC56408S5cA0W = abstractC58722TbZ2;
                            C59779TxW c59779TxWA0V = null;
                            do {
                                if (abstractC56408S5cA0W instanceof UCK) {
                                    UCK uck = (UCK) abstractC56408S5cA0W;
                                    if (uck.B83().A01(c57099Sdq)) {
                                        return uck.B83().A00(c57099Sdq);
                                    }
                                } else if ((abstractC56408S5cA0W.A01 & 32) != 0 && (abstractC56408S5cA0W instanceof AbstractC56408S5c)) {
                                    AbstractC58722TbZ abstractC58722TbZ3 = abstractC56408S5cA0W.A00;
                                    int i = 0;
                                    abstractC56408S5cA0W = abstractC56408S5cA0W;
                                    while (abstractC58722TbZ3 != null) {
                                        if ((abstractC58722TbZ3.A01 & 32) != 0) {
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
                if (c58734TblA02 == null) {
                    break;
                }
                TV7 tv7 = c58734TblA02.A0a;
                abstractC58722TbZ2 = tv7 != null ? tv7.A04 : null;
            }
        }
        return c57099Sdq.A00.invoke();
    }

    @Override // p000X.UCK
    public AbstractC57284SkI B83() {
        C56447S6w c56447S6w = this.A01;
        return c56447S6w == null ? C56449S6y.A00 : c56447S6w;
    }

    @Override // p000X.InterfaceC50573Oao
    public /* synthetic */ boolean BDp() {
        return false;
    }

    @Override // p000X.InterfaceC50573Oao
    public /* synthetic */ boolean BDv() {
        return false;
    }

    @Override // p000X.InterfaceC60170UCa
    public boolean BUQ() {
        C24750yX.A0K(this.A00, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        throw AnonymousClass001.A0R("getPointerInputFilter");
    }

    @Override // p000X.InterfaceC50573Oao
    public /* synthetic */ boolean BYF() {
        return true;
    }

    @Override // p000X.InterfaceC21919Acd
    public boolean BcT() {
        return this.A09;
    }

    @Override // p000X.UCY
    public int Biy(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        UCB ucb = this.A00;
        C24750yX.A0K(ucb, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        Integer num = C0RG.A01;
        return ((UC8) ucb).Bjt(new C58691Tb3(interfaceC60139UAf, num, num), InterfaceC60176UCg.A00(interfaceC60176UCg), TVn.A04(i)).getHeight();
    }

    @Override // p000X.UCY
    public int Bj1(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        UCB ucb = this.A00;
        C24750yX.A0K(ucb, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((UC8) ucb).Bjt(new C58691Tb3(interfaceC60139UAf, C0RG.A01, C0RG.A00), InterfaceC60176UCg.A00(interfaceC60176UCg), TVn.A03(i)).getWidth();
    }

    @Override // p000X.UCY
    public InterfaceC60141UAh Bjt(UCI uci, UCG ucg, long j) {
        UCB ucb = this.A00;
        C24750yX.A0K(ucb, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((UC8) ucb).Bjt(uci, ucg, j);
    }

    @Override // p000X.UCY
    public int BkJ(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        UCB ucb = this.A00;
        C24750yX.A0K(ucb, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((UC8) ucb).Bjt(new C58691Tb3(interfaceC60139UAf, C0RG.A00, C0RG.A01), InterfaceC60176UCg.A00(interfaceC60176UCg), TVn.A04(i)).getHeight();
    }

    @Override // p000X.UCY
    public int BkM(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        UCB ucb = this.A00;
        C24750yX.A0K(ucb, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        Integer num = C0RG.A00;
        return ((UC8) ucb).Bjt(new C58691Tb3(interfaceC60139UAf, num, num), InterfaceC60176UCg.A00(interfaceC60176UCg), TVn.A03(i)).getWidth();
    }

    @Override // p000X.UCU
    public Object BkS(Object obj) {
        UCB ucb = this.A00;
        C24750yX.A0K(ucb, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier");
        return ucb;
    }

    @Override // p000X.InterfaceC60170UCa
    /* renamed from: BtC */
    public void CeB() {
        C24750yX.A0K(this.A00, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        throw AnonymousClass001.A0R("getPointerInputFilter");
    }

    @Override // p000X.UCS
    public void C87(InterfaceC60153UAx interfaceC60153UAx) {
        UCB ucb = this.A00;
        C24750yX.A0K(ucb, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier");
        AwaitFirstLayoutModifier awaitFirstLayoutModifier = (AwaitFirstLayoutModifier) ((UC4) ucb);
        if (awaitFirstLayoutModifier.A00) {
            return;
        }
        awaitFirstLayoutModifier.A00 = true;
        List list = awaitFirstLayoutModifier.A01;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((InterfaceC09350Kg) list.get(i)).resumeWith(C0Es.A00);
        }
        list.clear();
    }

    @Override // p000X.UCW
    public void CDs() {
        AbstractC57407Sml.A00(this);
    }

    @Override // p000X.UCX
    public void CKD(InterfaceC60153UAx interfaceC60153UAx) {
        this.A03 = interfaceC60153UAx;
    }

    @Override // p000X.InterfaceC60170UCa
    public void CL7(TCs tCs, SUB sub, long j) {
        C24750yX.A0K(this.A00, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        throw AnonymousClass001.A0R("getPointerInputFilter");
    }

    @Override // p000X.UCX
    public void COx(long j) {
    }

    @Override // p000X.InterfaceC60170UCa
    public /* synthetic */ void CeB() {
        CeB();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC60170UCa
    public boolean D7G() {
        C24750yX.A0K(this.A00, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        throw AnonymousClass001.A0R("getPointerInputFilter");
    }

    public String toString() {
        return this.A00.toString();
    }
}
