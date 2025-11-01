package p000X;

import androidx.compose.runtime.snapshots.Snapshot;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Sm5, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57365Sm5 {
    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C59765TxH c59765TxH, InterfaceC10960Sg interfaceC10960Sg, Object obj, Function2 function2, int i, int i2) {
        interfaceC10960Sg.DCg(872548579);
        int iA07 = (i2 & 6) == 0 ? AbstractC56226RyZ.A07(interfaceC10960Sg, obj) | i2 : i2;
        if ((i2 & 48) == 0) {
            iA07 |= AbstractC56225RyY.A0D(interfaceC10960Sg.AEe(i) ? 1 : 0);
        }
        if ((i2 & 384) == 0) {
            iA07 |= AbstractC56226RyZ.A09(interfaceC10960Sg, c59765TxH);
        }
        if ((i2 & 3072) == 0) {
            iA07 |= AbstractC56226RyZ.A0A(interfaceC10960Sg, function2);
        }
        if (AbstractC56225RyY.A1P(interfaceC10960Sg, iA07, AbstractC93754aD.A1U(iA07 & 1171, 1170))) {
            boolean zA1R = AbstractC56225RyY.A1R(interfaceC10960Sg, obj, c59765TxH);
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            Object objA0G = C11000Sk.A0G(c11000Sk);
            if (!zA1R) {
                Object obj2 = objA0G;
                if (objA0G == C10950Sf.A00) {
                    C58713TbQ c58713TbQ = new C58713TbQ();
                    c58713TbQ.A05 = obj;
                    c58713TbQ.A02 = c59765TxH;
                    c58713TbQ.A00 = -1;
                    c58713TbQ.A03 = AbstractC58634Ta7.A03(null);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C11000Sk.A0n(c11000Sk, c58713TbQ);
                    obj2 = c58713TbQ;
                }
                C58713TbQ c58713TbQ2 = (C58713TbQ) obj2;
                c58713TbQ2.A00 = i;
                S4M s4m = AbstractC57768Suq.A00;
                InterfaceC60089U7j interfaceC60089U7j = (InterfaceC60089U7j) TUZ.A04(c11000Sk, s4m);
                Snapshot snapshotA02 = TUt.A02();
                Function1 function1A07 = snapshotA02 != null ? snapshotA02.A07() : null;
                Snapshot snapshotA03 = TUt.A03(snapshotA02);
                try {
                    if (interfaceC60089U7j != ((InterfaceC60089U7j) c58713TbQ2.A03.getValue())) {
                        c58713TbQ2.A03.D60(interfaceC60089U7j);
                        if (c58713TbQ2.A01 > 0) {
                            InterfaceC60088U7i interfaceC60088U7i = c58713TbQ2.A04;
                            if (interfaceC60088U7i != null) {
                                interfaceC60088U7i.release();
                            }
                            c58713TbQ2.A04 = interfaceC60089U7j != null ? interfaceC60089U7j.ChE() : null;
                        }
                    }
                    TUt.A06(snapshotA02, snapshotA03, function1A07);
                    boolean zAEg = interfaceC10960Sg.AEg(c58713TbQ2);
                    Object objA0G2 = C11000Sk.A0G(c11000Sk);
                    if (zAEg || objA0G2 == C10950Sf.A00) {
                        objA0G2 = C59831TyN.A00(c58713TbQ2, 17);
                        C11000Sk.A0n(c11000Sk, objA0G2);
                    }
                    TUE.A01(interfaceC10960Sg, c58713TbQ2, (Function1) objA0G2);
                    AbstractC58457THa.A00(interfaceC10960Sg, s4m.A02(c58713TbQ2), function2, ((iA07 >> 6) & 112) | 8);
                } catch (Throwable th) {
                    TUt.A06(snapshotA02, snapshotA03, function1A07);
                    throw th;
                }
            }
        } else {
            interfaceC10960Sg.DB8();
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59837TyT(obj, c59765TxH, function2, i, i2, 1));
        }
    }
}
