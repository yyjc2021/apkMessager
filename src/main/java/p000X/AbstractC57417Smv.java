package p000X;

import com.facebook.common.dextricks.Constants;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Smv, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57417Smv {
    /* JADX WARN: Removed duplicated region for block: B:35:0x006b A[PHI: r4
      0x006b: PHI (r4v2 X.TxW) = (r4v1 X.TxW), (r4v1 X.TxW), (r4v4 X.TxW) binds: [B:22:0x0043, B:24:0x0047, B:36:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[LOOP:2: B:13:0x0023->B:61:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(U6A u6a, InterfaceC09350Kg interfaceC09350Kg, Function0 function0) {
        Object obj;
        S7C s7cA04;
        Object objACH;
        TV7 tv7;
        AbstractC58722TbZ abstractC58722TbZ = ((AbstractC58722TbZ) u6a).A03;
        if (abstractC58722TbZ.A09) {
            AbstractC58722TbZ abstractC58722TbZ2 = abstractC58722TbZ.A04;
            C58734Tbl c58734TblA02 = TVU.A02(u6a);
            loop0: while (true) {
                obj = null;
                if (c58734TblA02 == null) {
                    break;
                }
                if (TV7.A00(c58734TblA02, Constants.LOAD_RESULT_WITH_VDEX_ODEX) != 0) {
                    while (abstractC58722TbZ2 != null) {
                        if ((abstractC58722TbZ2.A01 & Constants.LOAD_RESULT_WITH_VDEX_ODEX) != 0) {
                            AbstractC58722TbZ abstractC58722TbZA00 = abstractC58722TbZ2;
                            C59779TxW c59779TxWA0V = null;
                            while (!(abstractC58722TbZA00 instanceof UCV)) {
                                if ((abstractC58722TbZA00.A01 & Constants.LOAD_RESULT_WITH_VDEX_ODEX) != 0 && (abstractC58722TbZA00 instanceof AbstractC56408S5c)) {
                                    int i = 0;
                                    for (AbstractC58722TbZ abstractC58722TbZ3 = ((AbstractC56408S5c) abstractC58722TbZA00).A00; abstractC58722TbZ3 != null; abstractC58722TbZ3 = abstractC58722TbZ3.A02) {
                                        if ((abstractC58722TbZ3.A01 & Constants.LOAD_RESULT_WITH_VDEX_ODEX) != 0) {
                                            i++;
                                            if (i == 1) {
                                                abstractC58722TbZA00 = abstractC58722TbZ3;
                                            } else {
                                                c59779TxWA0V = AbstractC56226RyZ.A0V(c59779TxWA0V);
                                                abstractC58722TbZA00 = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC58722TbZA00);
                                                c59779TxWA0V.A0E(abstractC58722TbZ3);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                    if (abstractC58722TbZA00 == null) {
                                        break;
                                    }
                                } else {
                                    abstractC58722TbZA00 = TVU.A00(c59779TxWA0V);
                                    if (abstractC58722TbZA00 == null) {
                                    }
                                }
                            }
                            obj = abstractC58722TbZA00;
                            break loop0;
                        }
                        abstractC58722TbZ2 = abstractC58722TbZ2.A04;
                    }
                }
                c58734TblA02 = c58734TblA02.A0F();
                abstractC58722TbZ2 = (c58734TblA02 == null || (tv7 = c58734TblA02.A0a) == null) ? null : tv7.A04;
            }
            UCV ucv = (UCV) obj;
            if (ucv != null && (objACH = ucv.ACH((s7cA04 = TVU.A04(u6a)), interfaceC09350Kg, new L73(9, s7cA04, function0))) == C0AY.A02) {
                return objACH;
            }
        }
        return C0Es.A00;
    }
}
