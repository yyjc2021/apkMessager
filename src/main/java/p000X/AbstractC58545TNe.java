package p000X;

import com.facebook.common.dextricks.Constants;
import kotlin.jvm.functions.Function1;

/* renamed from: X.TNe */
/* loaded from: classes11.dex */
public abstract class AbstractC58545TNe {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.U6A, X.UCb, java.lang.Object] */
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
    public static final InterfaceC60171UCb A00(InterfaceC60171UCb interfaceC60171UCb) {
        TV7 tv7;
        AbstractC58722TbZ abstractC58722TbZ = ((AbstractC58722TbZ) interfaceC60171UCb).A03;
        if (!abstractC58722TbZ.A09) {
            AbstractC58463THh.A01("visitAncestors called on an unattached node");
            throw C0RU.createAndThrow();
        }
        AbstractC58722TbZ abstractC58722TbZ2 = abstractC58722TbZ.A04;
        C58734Tbl c58734TblA02 = TVU.A02(interfaceC60171UCb);
        while (c58734TblA02 != null) {
            if (TV7.A00(c58734TblA02, Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED) != 0) {
                while (abstractC58722TbZ2 != null) {
                    if ((abstractC58722TbZ2.A01 & Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED) != 0) {
                        AbstractC56408S5c abstractC56408S5cA0W = abstractC58722TbZ2;
                        C59779TxW c59779TxWA0V = null;
                        do {
                            if (abstractC56408S5cA0W instanceof InterfaceC60171UCb) {
                                InterfaceC60171UCb interfaceC60171UCb2 = (InterfaceC60171UCb) abstractC56408S5cA0W;
                                if (C24750yX.areEqual(interfaceC60171UCb.BKz(), interfaceC60171UCb2.BKz()) && interfaceC60171UCb.getClass() == interfaceC60171UCb2.getClass()) {
                                    return interfaceC60171UCb2;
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
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.U6A, X.UCb, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v2, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static final void A01(InterfaceC60171UCb interfaceC60171UCb, Function1 function1) {
        AbstractC58722TbZ abstractC58722TbZ = ((AbstractC58722TbZ) interfaceC60171UCb).A03;
        if (!abstractC58722TbZ.A09) {
            AbstractC58463THh.A01("visitAncestors called on an unattached node");
            throw C0RU.createAndThrow();
        }
        AbstractC58722TbZ abstractC58722TbZ2 = abstractC58722TbZ.A04;
        C58734Tbl c58734TblA02 = TVU.A02(interfaceC60171UCb);
        if (c58734TblA02 == null) {
            return;
        }
        while (true) {
            if (TV7.A00(c58734TblA02, Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED) != 0) {
                while (abstractC58722TbZ2 != null) {
                    if ((abstractC58722TbZ2.A01 & Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED) != 0) {
                        AbstractC56408S5c abstractC56408S5cA0W = abstractC58722TbZ2;
                        C59779TxW c59779TxWA0V = null;
                        do {
                            if (abstractC56408S5cA0W instanceof InterfaceC60171UCb) {
                                InterfaceC60171UCb interfaceC60171UCb2 = (InterfaceC60171UCb) abstractC56408S5cA0W;
                                if (C24750yX.areEqual(interfaceC60171UCb.BKz(), interfaceC60171UCb2.BKz()) && interfaceC60171UCb.getClass() == interfaceC60171UCb2.getClass() && !AbstractC165627oS.A1Z(interfaceC60171UCb2, function1)) {
                                    return;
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
            if (c58734TblA02 == null) {
                return;
            }
            TV7 tv7 = c58734TblA02.A0a;
            abstractC58722TbZ2 = tv7 != null ? tv7.A04 : null;
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:96:0x0060, B:104:0x0073], limit reached: 65 */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0024  */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.UCb, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v2, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:118:0x009c -> B:77:0x0020). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(p000X.InterfaceC60171UCb r10, kotlin.jvm.functions.Function1 r11) {
        /*
            r9 = 262144(0x40000, float:3.67342E-40)
            r0 = r10
            X.TbZ r0 = (p000X.AbstractC58722TbZ) r0
            X.TbZ r7 = r0.A03
            boolean r0 = r7.A09
            if (r0 != 0) goto L15
            java.lang.String r0 = "visitSubtreeIf called on an unattached node"
            p000X.AbstractC58463THh.A01(r0)
            X.0RU r0 = p000X.C0RU.createAndThrow()
            throw r0
        L15:
            X.TxW r6 = p000X.C59779TxW.A01()
            X.TbZ r0 = r7.A02
            if (r0 == 0) goto L9c
            r6.A0E(r0)
        L20:
            int r0 = r6.A00
            if (r0 == 0) goto La0
            r5 = 1
            X.TbZ r7 = p000X.C59779TxW.A03(r6, r0)
            int r0 = r7.A00
            r0 = r0 & r9
            if (r0 == 0) goto L9c
            r0 = r7
        L2f:
            int r1 = r0.A01
            r1 = r1 & r9
            if (r1 == 0) goto L97
            r4 = 0
            r8 = r0
        L36:
            boolean r1 = r8 instanceof p000X.InterfaceC60171UCb
            if (r1 == 0) goto L6a
            X.UCb r8 = (p000X.InterfaceC60171UCb) r8
            java.lang.Object r2 = r10.BKz()
            java.lang.Object r1 = r8.BKz()
            boolean r1 = p000X.C24750yX.areEqual(r2, r1)
            if (r1 == 0) goto L67
            java.lang.Class r2 = r10.getClass()
            java.lang.Class r1 = r8.getClass()
            if (r2 != r1) goto L67
            java.lang.Object r2 = r11.invoke(r8)
        L58:
            X.SUC r1 = p000X.SUC.A02
            if (r2 == r1) goto La0
            X.SUC r1 = p000X.SUC.A04
            if (r2 == r1) goto L20
        L60:
            X.TbZ r8 = p000X.TVU.A00(r4)
        L64:
            if (r8 == 0) goto L97
            goto L36
        L67:
            X.SUC r2 = p000X.SUC.A03
            goto L58
        L6a:
            int r1 = r8.A01
            r1 = r1 & r9
            if (r1 == 0) goto L60
            boolean r1 = r8 instanceof p000X.AbstractC56408S5c
            if (r1 == 0) goto L60
            r1 = r8
            X.S5c r1 = (p000X.AbstractC56408S5c) r1
            X.TbZ r3 = r1.A00
            r2 = 0
        L79:
            if (r3 == 0) goto L94
            int r1 = r3.A01
            r1 = r1 & r9
            if (r1 == 0) goto L85
            int r2 = r2 + 1
            if (r2 != r5) goto L88
            r8 = r3
        L85:
            X.TbZ r3 = r3.A02
            goto L79
        L88:
            X.TxW r4 = p000X.AbstractC56225RyY.A0V(r4)
            X.TbZ r8 = p000X.AbstractC56225RyY.A0W(r4, r8)
            r4.A0E(r3)
            goto L85
        L94:
            if (r2 != r5) goto L60
            goto L64
        L97:
            X.TbZ r0 = r0.A02
            if (r0 == 0) goto L9c
            goto L2f
        L9c:
            p000X.TVU.A06(r6, r7)
            goto L20
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.AbstractC58545TNe.A02(X.UCb, kotlin.jvm.functions.Function1):void");
    }
}
