package p000X;

import com.facebook.common.dextricks.Constants;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class U4K extends C0RQ implements Function2 {
    public static final U4K A00 = new U4K();

    public U4K() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        UBD ubd = (UBD) obj2;
        C58734Tbl c58734Tbl = (C58734Tbl) ((UBZ) obj);
        c58734Tbl.A06 = ubd;
        S52 s52 = (S52) ubd;
        c58734Tbl.CyP((InterfaceC60178UCi) TUZ.A05(TRj.A00, s52));
        c58734Tbl.D0a((EnumC56738STv) TUZ.A05(TRj.A05, s52));
        c58734Tbl.D6c((UAj) TUZ.A05(TRj.A09, s52));
        AbstractC58722TbZ abstractC58722TbZ = c58734Tbl.A0a.A03;
        if ((abstractC58722TbZ.A00 & Constants.LOAD_RESULT_PGO) != 0) {
            do {
                if ((abstractC58722TbZ.A01 & Constants.LOAD_RESULT_PGO) != 0) {
                    C59779TxW c59779TxWA0V = null;
                    AbstractC58722TbZ abstractC58722TbZA0W = abstractC58722TbZ;
                    do {
                        if (abstractC58722TbZA0W instanceof UCP) {
                            AbstractC58722TbZ abstractC58722TbZ2 = abstractC58722TbZA0W.A03;
                            if (abstractC58722TbZ2.A09) {
                                TVb.A04(abstractC58722TbZ2);
                            } else {
                                abstractC58722TbZ2.A0A = true;
                            }
                        } else if ((abstractC58722TbZA0W.A01 & Constants.LOAD_RESULT_PGO) != 0 && (abstractC58722TbZA0W instanceof AbstractC56408S5c)) {
                            int i = 0;
                            for (AbstractC58722TbZ abstractC58722TbZ3 = ((AbstractC56408S5c) abstractC58722TbZA0W).A00; abstractC58722TbZ3 != null; abstractC58722TbZ3 = abstractC58722TbZ3.A02) {
                                if ((abstractC58722TbZ3.A01 & Constants.LOAD_RESULT_PGO) != 0) {
                                    i++;
                                    if (i == 1) {
                                        abstractC58722TbZA0W = abstractC58722TbZ3;
                                    } else {
                                        c59779TxWA0V = AbstractC56226RyZ.A0V(c59779TxWA0V);
                                        abstractC58722TbZA0W = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC58722TbZA0W);
                                        c59779TxWA0V.A0E(abstractC58722TbZ3);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        abstractC58722TbZA0W = TVU.A00(c59779TxWA0V);
                    } while (abstractC58722TbZA0W != null);
                }
                if ((abstractC58722TbZ.A00 & Constants.LOAD_RESULT_PGO) == 0) {
                    break;
                }
                abstractC58722TbZ = abstractC58722TbZ.A02;
            } while (abstractC58722TbZ != null);
        }
        return C0Es.A00;
    }
}
