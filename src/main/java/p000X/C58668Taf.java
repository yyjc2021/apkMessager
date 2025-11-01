package p000X;

import androidx.compose.p002ui.graphics.layer.GraphicsLayer;
import androidx.compose.p002ui.platform.AndroidComposeView;
import redex.C$StoreFenceHelper;

/* renamed from: X.Taf, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58668Taf implements InterfaceC60177UCh, UCD {
    public C58667Tae A00 = new C58667Tae();
    public UCW A01;

    public C58668Taf() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final void A00(UB7 ub7, GraphicsLayer graphicsLayer, UCW ucw, C58668Taf c58668Taf, S7C s7c, long j) {
        UCW ucw2 = c58668Taf.A01;
        c58668Taf.A01 = ucw;
        C58667Tae c58667Tae = c58668Taf.A00;
        EnumC56738STv enumC56738STv = s7c.A0K.A0I;
        UBM ubm = c58667Tae.A03;
        C58666Tad c58666Tad = (C58666Tad) ubm;
        C58450TGl c58450TGl = c58666Tad.A02.A02;
        InterfaceC60178UCi interfaceC60178UCi = c58450TGl.A02;
        EnumC56738STv enumC56738STv2 = c58450TGl.A03;
        UB7 ub72 = c58450TGl.A01;
        long j2 = c58450TGl.A00;
        GraphicsLayer graphicsLayer2 = c58666Tad.A00;
        ubm.CyP(s7c);
        UBM.A00(ub7, ubm, enumC56738STv, j);
        c58666Tad.A00 = graphicsLayer;
        ub7.CtZ();
        try {
            ucw.APU(c58668Taf);
            ub7.CsS();
            ubm.CyP(interfaceC60178UCi);
            UBM.A00(ub72, ubm, enumC56738STv2, j2);
            c58666Tad.A00 = graphicsLayer2;
            c58668Taf.A01 = ucw2;
        } catch (Throwable th) {
            ub7.CsS();
            ubm.CyP(interfaceC60178UCi);
            UBM.A00(ub72, ubm, enumC56738STv2, j2);
            c58666Tad.A00 = graphicsLayer2;
            throw th;
        }
    }

    @Override // p000X.InterfaceC60177UCh
    public void APY(SZ6 sz6, float f, float f2, long j, long j2, long j3) {
        this.A00.APY(sz6, f, f2, j, j2, j3);
    }

    @Override // p000X.InterfaceC60177UCh
    public void APd(SZ6 sz6, float f, int i, long j, long j2) {
        this.A00.APd(sz6, f, i, j, j2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r7v1, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r7v10, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r7v3, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [X.TbZ] */
    @Override // p000X.UCD
    public void APe() {
        UB7 ub7 = ((C58666Tad) this.A00.A03).A02.A02.A01;
        U6A u6a = this.A01;
        if (u6a == null) {
            throw AnonymousClass001.A0P("Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer.");
        }
        AbstractC56408S5c abstractC56408S5cA0W = ((AbstractC58722TbZ) u6a).A03.A02;
        if (abstractC56408S5cA0W != 0 && (abstractC56408S5cA0W.A00 & 4) != 0) {
            while ((abstractC56408S5cA0W.A01 & 2) == 0) {
                if ((abstractC56408S5cA0W.A01 & 4) == 0) {
                    abstractC56408S5cA0W = abstractC56408S5cA0W.A02;
                    if (abstractC56408S5cA0W == 0) {
                        break;
                    }
                } else {
                    C59779TxW c59779TxWA0V = null;
                    do {
                        if (abstractC56408S5cA0W instanceof UCW) {
                            UCW ucw = (UCW) abstractC56408S5cA0W;
                            GraphicsLayer graphicsLayer = ((C58666Tad) this.A00.A03).A00;
                            S7C s7cA03 = TVU.A03(ucw);
                            A00(ub7, graphicsLayer, ucw, ((AndroidComposeView) TIq.A00(s7cA03.A0K)).A0h, s7cA03, AbstractC57430Sn9.A00(((TUX) s7cA03).A03));
                        } else if ((abstractC56408S5cA0W.A01 & 4) != 0 && (abstractC56408S5cA0W instanceof AbstractC56408S5c)) {
                            AbstractC58722TbZ abstractC58722TbZ = abstractC56408S5cA0W.A00;
                            int i = 0;
                            abstractC56408S5cA0W = abstractC56408S5cA0W;
                            while (abstractC58722TbZ != null) {
                                if ((abstractC58722TbZ.A01 & 4) != 0) {
                                    i++;
                                    if (i == 1) {
                                        abstractC56408S5cA0W = abstractC58722TbZ;
                                    } else {
                                        c59779TxWA0V = AbstractC56226RyZ.A0V(c59779TxWA0V);
                                        abstractC56408S5cA0W = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC56408S5cA0W);
                                        c59779TxWA0V.A0E(abstractC58722TbZ);
                                    }
                                }
                                abstractC58722TbZ = abstractC58722TbZ.A02;
                                abstractC56408S5cA0W = abstractC56408S5cA0W;
                            }
                            if (i == 1) {
                            }
                        }
                        abstractC56408S5cA0W = TVU.A00(c59779TxWA0V);
                    } while (abstractC56408S5cA0W != 0);
                    return;
                }
            }
        }
        S7C s7cA032 = TVU.A03(u6a);
        if (s7cA032.A0h() == ((AbstractC58722TbZ) u6a).A03) {
            s7cA032 = s7cA032.A07;
            C24750yX.A0F(s7cA032);
        }
        s7cA032.A0p(ub7, ((C58666Tad) this.A00.A03).A00);
    }

    @Override // p000X.InterfaceC60177UCh
    public void APj(AbstractC57097Sdo abstractC57097Sdo, UBE ube, SZ6 sz6, float f, int i, long j, long j2) {
        this.A00.APj(abstractC57097Sdo, ube, sz6, f, i, j, j2);
    }

    @Override // p000X.InterfaceC60177UCh
    public void APm(UBQ ubq, SZ6 sz6, long j) {
        this.A00.APm(ubq, sz6, j);
    }

    @Override // p000X.InterfaceC60177UCh
    public void APo(AbstractC57097Sdo abstractC57097Sdo, SZ6 sz6, float f, long j, long j2, long j3) {
        this.A00.APo(abstractC57097Sdo, sz6, f, j, j2, j3);
    }

    @Override // p000X.InterfaceC60177UCh
    public void APq(SZ6 sz6, long j, long j2, long j3, long j4) {
        this.A00.APq(sz6, j, j2, j3, j4);
    }

    @Override // p000X.InterfaceC60177UCh
    public long AeI() {
        return this.A00.AeI();
    }

    @Override // p000X.InterfaceC60178UCi
    public float AjX() {
        return this.A00.AjX();
    }

    @Override // p000X.InterfaceC60177UCh
    public UBM AkY() {
        return this.A00.A03;
    }

    @Override // p000X.UAA
    public float ApI() {
        return this.A00.ApI();
    }

    @Override // p000X.InterfaceC60177UCh
    public EnumC56738STv Avp() {
        return this.A00.A02.A03;
    }

    @Override // p000X.InterfaceC60177UCh
    public long BEG() {
        return this.A00.BEG();
    }

    @Override // p000X.InterfaceC60178UCi
    public int Csv(float f) {
        return AbstractC58547TNg.A01(this.A00, f);
    }

    @Override // p000X.UAA
    public float DF4(long j) {
        return AbstractC58469THq.A00(this.A00, j);
    }

    @Override // p000X.InterfaceC60178UCi
    public float DF5(float f) {
        return f / this.A00.AjX();
    }

    @Override // p000X.InterfaceC60178UCi
    public float DF9(long j) {
        return AbstractC58547TNg.A00(this.A00, j);
    }

    @Override // p000X.InterfaceC60178UCi
    public float DFA(float f) {
        return f * this.A00.AjX();
    }

    @Override // p000X.InterfaceC60178UCi
    public long DFD(long j) {
        return AbstractC58547TNg.A02(this.A00, j);
    }

    @Override // p000X.UAA
    public long DFE(float f) {
        return AbstractC58469THq.A01(this.A00, f);
    }

    @Override // p000X.InterfaceC60178UCi
    public long DFF(float f) {
        return InterfaceC60178UCi.A00(this.A00, f);
    }
}
