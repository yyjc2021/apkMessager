package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.SoK */
/* loaded from: classes11.dex */
public abstract class AbstractC57487SoK {
    public static final TNE A00(InterfaceC60178UCi interfaceC60178UCi, Integer num) {
        C24750yX.A0G(num, 0);
        Integer numA00 = C41041qo.A00();
        C24750yX.A0G(numA00, 0);
        int iIntValue = C41051qp.A00(numA00).DGF(num).A03.intValue();
        C59566TsV c59566TsV = iIntValue != 0 ? iIntValue != 1 ? iIntValue != 2 ? C59566TsV.A01 : C59566TsV.A05 : C59566TsV.A03 : C59566TsV.A04;
        Integer numA002 = C41041qo.A00();
        C24750yX.A0G(numA002, 0);
        long jDFF = interfaceC60178UCi.DFF(C41051qp.A00(numA002).DGF(num).A00 * interfaceC60178UCi.AjX() * interfaceC60178UCi.ApI());
        C53587QQa c53587QQa = new C53587QQa();
        c53587QQa.A01 = false;
        c53587QQa.A00 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C57300Skn c57300Skn = new C57300Skn();
        c57300Skn.A00 = c53587QQa;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        S8D s8d = T8Z.A00;
        TNE tne = TNE.A03;
        long j = TVs.A05;
        long j2 = C58567TSv.A01;
        C58741Tbs c58741Tbs = new C58741Tbs(null, null, s8d, null, null, c59566TsV, null, null, null, C58555TNz.A00(j), null, null, jDFF, j2, j);
        C58740Tbr c58740Tbr = new C58740Tbr(c53587QQa, null, null, null, Integer.MIN_VALUE, Integer.MIN_VALUE, 0, Integer.MIN_VALUE, j2);
        TNE tne2 = new TNE();
        tne2.A02 = c58741Tbs;
        tne2.A00 = c58740Tbr;
        tne2.A01 = c57300Skn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tne2;
    }
}
