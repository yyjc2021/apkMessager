package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public abstract class TU2 {
    /* JADX WARN: Code restructure failed: missing block: B:298:0x002e, code lost:
    
        p000X.TVU.A06(r7, r8);
     */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0157 A[PHI: r3
      0x0157: PHI (r3v5 X.TxW) = (r3v4 X.TxW), (r3v4 X.TxW), (r3v7 X.TxW) binds: [B:270:0x0130, B:272:0x0134, B:283:0x015c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:337:? A[LOOP:7: B:265:0x0124->B:337:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(C56410S5e c56410S5e, C56410S5e c56410S5e2, Function1 function1, int i) {
        String str;
        AbstractC58722TbZ abstractC58722TbZA03;
        if (c56410S5e.A0G() != EnumC56820SXi.A03) {
            throw AnonymousClass001.A0P("This function should only be used within a parent that has focus.");
        }
        C59779TxW c59779TxWA02 = C59779TxW.A02(new C56410S5e[16]);
        AbstractC58722TbZ abstractC58722TbZ = ((AbstractC58722TbZ) c56410S5e).A03;
        if (abstractC58722TbZ.A09) {
            C59779TxW c59779TxWA01 = C59779TxW.A01();
            AbstractC58722TbZ abstractC58722TbZ2 = abstractC58722TbZ.A02;
            if (abstractC58722TbZ2 != null) {
                c59779TxWA01.A0E(abstractC58722TbZ2);
                while (true) {
                    int i2 = c59779TxWA01.A00;
                    if (i2 == 0) {
                        break;
                    }
                    abstractC58722TbZA03 = C59779TxW.A03(c59779TxWA01, i2);
                    if ((abstractC58722TbZA03.A00 & 1024) != 0) {
                        while (true) {
                            if ((abstractC58722TbZA03.A01 & 1024) != 0) {
                                C59779TxW c59779TxWA0V = null;
                                do {
                                    if (abstractC58722TbZA03 instanceof C56410S5e) {
                                        c59779TxWA02.A0E(abstractC58722TbZA03);
                                    } else if ((abstractC58722TbZA03.A01 & 1024) != 0 && (abstractC58722TbZA03 instanceof AbstractC56408S5c)) {
                                        int i3 = 0;
                                        for (AbstractC58722TbZ abstractC58722TbZ3 = ((AbstractC56408S5c) abstractC58722TbZA03).A00; abstractC58722TbZ3 != null; abstractC58722TbZ3 = abstractC58722TbZ3.A02) {
                                            if ((abstractC58722TbZ3.A01 & 1024) != 0) {
                                                i3++;
                                                if (i3 == 1) {
                                                    abstractC58722TbZA03 = abstractC58722TbZ3;
                                                } else {
                                                    c59779TxWA0V = AbstractC56225RyY.A0V(c59779TxWA0V);
                                                    abstractC58722TbZA03 = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC58722TbZA03);
                                                    c59779TxWA0V.A0E(abstractC58722TbZ3);
                                                }
                                            }
                                        }
                                        if (i3 == 1) {
                                        }
                                    }
                                    abstractC58722TbZA03 = TVU.A00(c59779TxWA0V);
                                } while (abstractC58722TbZA03 != null);
                            } else {
                                abstractC58722TbZA03 = abstractC58722TbZA03.A02;
                                if (abstractC58722TbZA03 != null) {
                                }
                            }
                        }
                    }
                }
                c59779TxWA02.A0C(C59754Twp.A00);
                boolean zA1P = AnonymousClass001.A1P(i, 1);
                if (zA1P) {
                    C066307b c066307bA09 = AbstractC066207a.A09(0, c59779TxWA02.A00);
                    int i4 = c066307bA09.A00;
                    int i5 = c066307bA09.A01;
                    if (i4 <= i5) {
                        boolean z = false;
                        while (true) {
                            if (C24750yX.areEqual(c59779TxWA02.A01[i4], c56410S5e2)) {
                                z = true;
                            }
                            if (i4 == i5) {
                                break;
                            }
                            i4++;
                            if (z) {
                                C56410S5e c56410S5e3 = (C56410S5e) c59779TxWA02.A01[i4];
                                if (TSR.A03(c56410S5e3) && A03(c56410S5e3, function1)) {
                                    return true;
                                }
                            }
                        }
                    }
                } else {
                    if (i != 2) {
                        throw AnonymousClass001.A0P("This function should only be used for 1-D focus search");
                    }
                    C066307b c066307bA092 = AbstractC066207a.A09(0, c59779TxWA02.A00);
                    int i6 = c066307bA092.A00;
                    int i7 = c066307bA092.A01;
                    if (i6 <= i7) {
                        boolean z2 = false;
                        while (true) {
                            if (C24750yX.areEqual(c59779TxWA02.A01[i7], c56410S5e2)) {
                                z2 = true;
                            }
                            if (i7 == i6) {
                                break;
                            }
                            i7--;
                            if (z2) {
                                C56410S5e c56410S5e4 = (C56410S5e) c59779TxWA02.A01[i7];
                                if (TSR.A03(c56410S5e4) && A02(c56410S5e4, function1)) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                if (!zA1P && c56410S5e.A0F().A0A) {
                    AbstractC58722TbZ abstractC58722TbZ4 = ((AbstractC58722TbZ) c56410S5e).A03;
                    if (abstractC58722TbZ4.A09) {
                        AbstractC58722TbZ abstractC58722TbZ5 = abstractC58722TbZ4.A04;
                        C58734Tbl c58734TblA02 = TVU.A02(c56410S5e);
                        while (c58734TblA02 != null) {
                            if (TV7.A00(c58734TblA02, 1024) != 0) {
                                while (abstractC58722TbZ5 != null) {
                                    if ((abstractC58722TbZ5.A01 & 1024) != 0) {
                                        AbstractC58722TbZ abstractC58722TbZA00 = abstractC58722TbZ5;
                                        C59779TxW c59779TxWA0V2 = null;
                                        while (!(abstractC58722TbZA00 instanceof C56410S5e)) {
                                            if ((abstractC58722TbZA00.A01 & 1024) != 0 && (abstractC58722TbZA00 instanceof AbstractC56408S5c)) {
                                                int i8 = 0;
                                                for (AbstractC58722TbZ abstractC58722TbZ6 = ((AbstractC56408S5c) abstractC58722TbZA00).A00; abstractC58722TbZ6 != null; abstractC58722TbZ6 = abstractC58722TbZ6.A02) {
                                                    if ((abstractC58722TbZ6.A01 & 1024) != 0) {
                                                        i8++;
                                                        if (i8 == 1) {
                                                            abstractC58722TbZA00 = abstractC58722TbZ6;
                                                        } else {
                                                            c59779TxWA0V2 = AbstractC56225RyY.A0V(c59779TxWA0V2);
                                                            abstractC58722TbZA00 = AbstractC56225RyY.A0W(c59779TxWA0V2, abstractC58722TbZA00);
                                                            c59779TxWA0V2.A0E(abstractC58722TbZ6);
                                                        }
                                                    }
                                                }
                                                if (i8 == 1) {
                                                }
                                                if (abstractC58722TbZA00 == null) {
                                                    break;
                                                }
                                            } else {
                                                abstractC58722TbZA00 = TVU.A00(c59779TxWA0V2);
                                                if (abstractC58722TbZA00 == null) {
                                                }
                                            }
                                        }
                                        return AbstractC165627oS.A1Z(c56410S5e, function1);
                                    }
                                    abstractC58722TbZ5 = abstractC58722TbZ5.A04;
                                }
                            }
                            c58734TblA02 = c58734TblA02.A0F();
                            if (c58734TblA02 == null) {
                                break;
                            }
                            TV7 tv7 = c58734TblA02.A0a;
                            abstractC58722TbZ5 = tv7 != null ? tv7.A04 : null;
                        }
                    } else {
                        str = "visitAncestors called on an unattached node";
                    }
                }
                return false;
            }
            TVU.A06(c59779TxWA01, abstractC58722TbZA03);
        } else {
            str = "visitChildren called on an unattached node";
        }
        AbstractC58463THh.A01(str);
        throw C0RU.createAndThrow();
    }

    public static final boolean A01(C56410S5e c56410S5e, C56410S5e c56410S5e2, Function1 function1, int i) {
        if (A00(c56410S5e, c56410S5e2, function1, i)) {
            return true;
        }
        Boolean bool = (Boolean) AbstractC57387SmR.A00(c56410S5e, new C22565Ank(i, 0, TVU.A01(c56410S5e).A04, c56410S5e, c56410S5e2, function1), i);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean A02(C56410S5e c56410S5e, Function1 function1) {
        Object objInvoke;
        int iA00 = C56410S5e.A00(c56410S5e);
        if (iA00 != 1) {
            if (iA00 == 0 || iA00 == 2) {
                return A04(c56410S5e, function1);
            }
            if (iA00 != 3) {
                throw C18N.A16();
            }
            if (!A04(c56410S5e, function1)) {
                if (c56410S5e.A0F().A0A) {
                    objInvoke = function1.invoke(c56410S5e);
                    if (!AnonymousClass001.A1U(objInvoke)) {
                    }
                }
                return false;
            }
            return true;
        }
        C56410S5e c56410S5eA01 = TSR.A01(c56410S5e);
        if (c56410S5eA01 == null) {
            throw AnonymousClass001.A0P("ActiveParent must have a focusedChild");
        }
        int iA002 = C56410S5e.A00(c56410S5eA01);
        if (iA002 != 1) {
            if (iA002 == 0 || iA002 == 2) {
                return A01(c56410S5e, c56410S5eA01, function1, 2);
            }
            if (iA002 != 3) {
                throw C18N.A16();
            }
            throw AnonymousClass001.A0P("ActiveParent must have a focusedChild");
        }
        if (!A02(c56410S5eA01, function1) && !A01(c56410S5e, c56410S5eA01, function1, 2)) {
            if (c56410S5eA01.A0F().A0A) {
                objInvoke = function1.invoke(c56410S5eA01);
                if (!AnonymousClass001.A1U(objInvoke)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:167:0x0043, code lost:
    
        p000X.TVU.A06(r4, r7);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A03(C56410S5e c56410S5e, Function1 function1) {
        AbstractC58722TbZ abstractC58722TbZA03;
        int iA00 = C56410S5e.A00(c56410S5e);
        if (iA00 != 1) {
            if (iA00 != 0 && iA00 != 2) {
                if (iA00 != 3) {
                    throw C18N.A16();
                }
                if (c56410S5e.A0F().A0A) {
                    return AbstractC165627oS.A1Z(c56410S5e, function1);
                }
            }
            C59779TxW c59779TxWA02 = C59779TxW.A02(new C56410S5e[16]);
            AbstractC58722TbZ abstractC58722TbZ = ((AbstractC58722TbZ) c56410S5e).A03;
            if (!abstractC58722TbZ.A09) {
                AbstractC58463THh.A01("visitChildren called on an unattached node");
                throw C0RU.createAndThrow();
            }
            C59779TxW c59779TxWA01 = C59779TxW.A01();
            AbstractC58722TbZ abstractC58722TbZ2 = abstractC58722TbZ.A02;
            if (abstractC58722TbZ2 != null) {
                c59779TxWA01.A0E(abstractC58722TbZ2);
                while (true) {
                    int i = c59779TxWA01.A00;
                    if (i == 0) {
                        break;
                    }
                    abstractC58722TbZA03 = C59779TxW.A03(c59779TxWA01, i);
                    if ((abstractC58722TbZA03.A00 & 1024) != 0) {
                        while (true) {
                            if ((abstractC58722TbZA03.A01 & 1024) != 0) {
                                C59779TxW c59779TxWA0V = null;
                                do {
                                    if (abstractC58722TbZA03 instanceof C56410S5e) {
                                        c59779TxWA02.A0E(abstractC58722TbZA03);
                                    } else if ((abstractC58722TbZA03.A01 & 1024) != 0 && (abstractC58722TbZA03 instanceof AbstractC56408S5c)) {
                                        int i2 = 0;
                                        for (AbstractC58722TbZ abstractC58722TbZ3 = ((AbstractC56408S5c) abstractC58722TbZA03).A00; abstractC58722TbZ3 != null; abstractC58722TbZ3 = abstractC58722TbZ3.A02) {
                                            if ((abstractC58722TbZ3.A01 & 1024) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    abstractC58722TbZA03 = abstractC58722TbZ3;
                                                } else {
                                                    c59779TxWA0V = AbstractC56225RyY.A0V(c59779TxWA0V);
                                                    abstractC58722TbZA03 = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC58722TbZA03);
                                                    c59779TxWA0V.A0E(abstractC58722TbZ3);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    abstractC58722TbZA03 = TVU.A00(c59779TxWA0V);
                                } while (abstractC58722TbZA03 != null);
                            } else {
                                abstractC58722TbZA03 = abstractC58722TbZA03.A02;
                                if (abstractC58722TbZA03 != null) {
                                }
                            }
                        }
                    }
                }
                c59779TxWA02.A0C(C59754Twp.A00);
                Object[] objArr = c59779TxWA02.A01;
                int i3 = c59779TxWA02.A00;
                for (int i4 = 0; i4 < i3; i4++) {
                    C56410S5e c56410S5e2 = (C56410S5e) objArr[i4];
                    if (!TSR.A03(c56410S5e2) || !A03(c56410S5e2, function1)) {
                    }
                }
                return false;
            }
            TVU.A06(c59779TxWA01, abstractC58722TbZA03);
        } else {
            C56410S5e c56410S5eA01 = TSR.A01(c56410S5e);
            if (c56410S5eA01 == null) {
                throw AnonymousClass001.A0P("ActiveParent must have a focusedChild");
            }
            if (!A03(c56410S5eA01, function1) && !A01(c56410S5e, c56410S5eA01, function1, 1)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x0026, code lost:
    
        p000X.TVU.A06(r6, r7);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A04(C56410S5e c56410S5e, Function1 function1) {
        AbstractC58722TbZ abstractC58722TbZA03;
        C59779TxW c59779TxWA02 = C59779TxW.A02(new C56410S5e[16]);
        AbstractC58722TbZ abstractC58722TbZ = ((AbstractC58722TbZ) c56410S5e).A03;
        if (!abstractC58722TbZ.A09) {
            AbstractC58463THh.A01("visitChildren called on an unattached node");
            throw C0RU.createAndThrow();
        }
        C59779TxW c59779TxWA01 = C59779TxW.A01();
        AbstractC58722TbZ abstractC58722TbZ2 = abstractC58722TbZ.A02;
        if (abstractC58722TbZ2 != null) {
            c59779TxWA01.A0E(abstractC58722TbZ2);
            while (true) {
                int i = c59779TxWA01.A00;
                if (i == 0) {
                    break;
                }
                abstractC58722TbZA03 = C59779TxW.A03(c59779TxWA01, i);
                if ((abstractC58722TbZA03.A00 & 1024) != 0) {
                    while (true) {
                        if ((abstractC58722TbZA03.A01 & 1024) != 0) {
                            C59779TxW c59779TxWA0V = null;
                            do {
                                if (abstractC58722TbZA03 instanceof C56410S5e) {
                                    c59779TxWA02.A0E(abstractC58722TbZA03);
                                } else if ((abstractC58722TbZA03.A01 & 1024) != 0 && (abstractC58722TbZA03 instanceof AbstractC56408S5c)) {
                                    int i2 = 0;
                                    for (AbstractC58722TbZ abstractC58722TbZ3 = ((AbstractC56408S5c) abstractC58722TbZA03).A00; abstractC58722TbZ3 != null; abstractC58722TbZ3 = abstractC58722TbZ3.A02) {
                                        if ((abstractC58722TbZ3.A01 & 1024) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                abstractC58722TbZA03 = abstractC58722TbZ3;
                                            } else {
                                                c59779TxWA0V = AbstractC56225RyY.A0V(c59779TxWA0V);
                                                abstractC58722TbZA03 = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC58722TbZA03);
                                                c59779TxWA0V.A0E(abstractC58722TbZ3);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                abstractC58722TbZA03 = TVU.A00(c59779TxWA0V);
                            } while (abstractC58722TbZA03 != null);
                        } else {
                            abstractC58722TbZA03 = abstractC58722TbZA03.A02;
                            if (abstractC58722TbZA03 != null) {
                            }
                        }
                    }
                }
            }
            c59779TxWA02.A0C(C59754Twp.A00);
            int i3 = c59779TxWA02.A00 - 1;
            Object[] objArr = c59779TxWA02.A01;
            if (i3 < objArr.length) {
                while (i3 >= 0) {
                    C56410S5e c56410S5e2 = (C56410S5e) objArr[i3];
                    if (TSR.A03(c56410S5e2) && A02(c56410S5e2, function1)) {
                        return true;
                    }
                    i3--;
                }
            }
            return false;
        }
        TVU.A06(c59779TxWA01, abstractC58722TbZA03);
    }
}
