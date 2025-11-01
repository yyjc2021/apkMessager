package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public abstract class TVy {
    public static final long A00(TNO tno, TNO tno2, int i) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        if (i == 3) {
            f = tno.A01;
            f2 = tno2.A02;
        } else if (i == 4) {
            f = tno2.A01;
            f2 = tno.A02;
        } else if (i == 5) {
            f = tno.A03;
            f2 = tno2.A00;
        } else {
            if (i != 6) {
                throw AnonymousClass001.A0P("This function should only be used for 2-D focus search");
            }
            f = tno2.A03;
            f2 = tno.A00;
        }
        float f7 = f - f2;
        if (f7 < 0.0f) {
            f7 = 0.0f;
        }
        long j = (long) f7;
        if (i == 3 || i == 4) {
            float f8 = tno.A03;
            f3 = 2.0f;
            f4 = f8 + ((tno.A00 - f8) / 2.0f);
            f5 = tno2.A03;
            f6 = tno2.A00;
        } else {
            float f9 = tno.A01;
            f3 = 2.0f;
            f4 = f9 + ((tno.A02 - f9) / 2.0f);
            f5 = tno2.A01;
            f6 = tno2.A02;
        }
        long j2 = (long) (f4 - (f5 + ((f6 - f5) / f3)));
        return (13 * j * j) + (j2 * j2);
    }

    public static final C56410S5e A01(C59779TxW c59779TxW, TNO tno, int i) {
        TNO tnoA01;
        if (AnonymousClass001.A1P(i, 3)) {
            tnoA01 = tno.A01((tno.A02 - tno.A01) + 1.0f, 0.0f);
        } else if (i == 4) {
            tnoA01 = tno.A01(-((tno.A02 - tno.A01) + 1.0f), 0.0f);
        } else if (i == 5) {
            tnoA01 = tno.A01(0.0f, (tno.A00 - tno.A03) + 1.0f);
        } else {
            if (i != 6) {
                throw AnonymousClass001.A0P("This function should only be used for 2-D focus search");
            }
            tnoA01 = tno.A01(0.0f, -((tno.A00 - tno.A03) + 1.0f));
        }
        Object[] objArr = c59779TxW.A01;
        int i2 = c59779TxW.A00;
        C56410S5e c56410S5e = null;
        for (int i3 = 0; i3 < i2; i3++) {
            C56410S5e c56410S5e2 = (C56410S5e) objArr[i3];
            if (TSR.A03(c56410S5e2)) {
                TNO tnoA02 = TSR.A02(c56410S5e2);
                if (A09(tnoA02, tnoA01, tno, i)) {
                    c56410S5e = c56410S5e2;
                    tnoA01 = tnoA02;
                }
            }
        }
        return c56410S5e;
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Boolean A02(C56410S5e c56410S5e, TNO tno, Function1 function1, int i) {
        boolean zA05;
        int iA00 = C56410S5e.A00(c56410S5e);
        if (iA00 == 1) {
            C56410S5e c56410S5eA01 = TSR.A01(c56410S5e);
            if (c56410S5eA01 == null) {
                throw AnonymousClass001.A0P("ActiveParent must have a focusedChild");
            }
            int iA002 = C56410S5e.A00(c56410S5eA01);
            if (iA002 == 1) {
                Boolean boolA02 = A02(c56410S5eA01, tno, function1, i);
                if (!C18O.A1Y(boolA02, false)) {
                    return boolA02;
                }
                if (tno == null) {
                    if (c56410S5eA01.A0G() != EnumC56820SXi.A03) {
                        throw AnonymousClass001.A0P("Searching for active node in inactive hierarchy");
                    }
                    C56410S5e c56410S5eA00 = TSR.A00(c56410S5eA01);
                    if (c56410S5eA00 == null) {
                        throw AnonymousClass001.A0P("ActiveParent must have a focusedChild");
                    }
                    tno = TSR.A02(c56410S5eA00);
                }
            } else {
                if (iA002 != 0 && iA002 != 2) {
                    if (iA002 != 3) {
                        throw C18N.A16();
                    }
                    throw AnonymousClass001.A0P("ActiveParent must have a focusedChild");
                }
                if (tno == null) {
                    tno = TSR.A02(c56410S5eA01);
                }
            }
            zA05 = A05(c56410S5e, tno, function1, i);
        } else if (iA00 == 0 || iA00 == 2) {
            zA05 = A06(c56410S5e, function1, i);
        } else {
            if (iA00 != 3) {
                throw C18N.A16();
            }
            if (c56410S5e.A0F().A0A) {
                return (Boolean) function1.invoke(c56410S5e);
            }
            if (tno != null) {
                zA05 = A04(c56410S5e, tno, function1, i);
            }
        }
        return Boolean.valueOf(zA05);
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x001f, code lost:
    
        p000X.TVU.A06(r5, r6);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(C59779TxW c59779TxW, U6A u6a) {
        AbstractC58722TbZ abstractC58722TbZA03;
        AbstractC58722TbZ abstractC58722TbZ = ((AbstractC58722TbZ) u6a).A03;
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
                    return;
                }
                abstractC58722TbZA03 = C59779TxW.A03(c59779TxWA01, i);
                if ((abstractC58722TbZA03.A00 & 1024) != 0) {
                    while (true) {
                        if ((abstractC58722TbZA03.A01 & 1024) != 0) {
                            C59779TxW c59779TxWA0V = null;
                            do {
                                if (abstractC58722TbZA03 instanceof C56410S5e) {
                                    C56410S5e c56410S5e = (C56410S5e) abstractC58722TbZA03;
                                    if (c56410S5e.A09 && !TVU.A02(c56410S5e).A0O) {
                                        if (c56410S5e.A0F().A0A) {
                                            c59779TxW.A0E(c56410S5e);
                                        } else {
                                            A03(c59779TxW, c56410S5e);
                                        }
                                    }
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
        }
        TVU.A06(c59779TxWA01, abstractC58722TbZA03);
    }

    /* JADX WARN: Code restructure failed: missing block: B:132:0x0026, code lost:
    
        p000X.TVU.A06(r6, r7);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A04(C56410S5e c56410S5e, TNO tno, Function1 function1, int i) {
        C56410S5e c56410S5eA01;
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
                                    if (abstractC58722TbZA03.A09) {
                                        c59779TxWA02.A0E(abstractC58722TbZA03);
                                    }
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
            while (c59779TxWA02.A00 != 0 && (c56410S5eA01 = A01(c59779TxWA02, tno, i)) != null) {
                if (c56410S5eA01.A0F().A0A) {
                    return AbstractC165627oS.A1Z(c56410S5eA01, function1);
                }
                if (A05(c56410S5eA01, tno, function1, i)) {
                    return true;
                }
                c59779TxWA02.A0G(c56410S5eA01);
            }
            return false;
        }
        TVU.A06(c59779TxWA01, abstractC58722TbZA03);
    }

    public static final boolean A05(C56410S5e c56410S5e, TNO tno, Function1 function1, int i) {
        if (A04(c56410S5e, tno, function1, i)) {
            return true;
        }
        Boolean bool = (Boolean) AbstractC57387SmR.A00(c56410S5e, new C22565Ank(i, 1, TVU.A01(c56410S5e).A04, c56410S5e, tno, function1), i);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean A06(C56410S5e c56410S5e, Function1 function1, int i) {
        float f;
        float f2;
        Object objA01;
        C59779TxW c59779TxWA02 = C59779TxW.A02(new C56410S5e[16]);
        A03(c59779TxWA02, c56410S5e);
        int i2 = c59779TxWA02.A00;
        if (i2 > 1) {
            if (i == 7) {
                i = 4;
            } else {
                if (i != 4 && i != 6) {
                    if (i != 3 && i != 5) {
                        throw AnonymousClass001.A0P("This function should only be used for 2-D focus search");
                    }
                    TNO tnoA02 = TSR.A02(c56410S5e);
                    f = tnoA02.A02;
                    f2 = tnoA02.A00;
                }
                objA01 = A01(c59779TxWA02, new TNO(f, f2, f, f2), i);
            }
            TNO tnoA022 = TSR.A02(c56410S5e);
            f = tnoA022.A01;
            f2 = tnoA022.A03;
            objA01 = A01(c59779TxWA02, new TNO(f, f2, f, f2), i);
        } else {
            if (i2 == 0) {
                return false;
            }
            objA01 = c59779TxWA02.A01[0];
        }
        if (objA01 != null) {
            return AbstractC165627oS.A1Z(objA01, function1);
        }
        return false;
    }

    public static final boolean A07(TNO tno, TNO tno2, int i) {
        float f;
        float f2;
        if (AnonymousClass001.A1P(i, 3) || i == 4) {
            if (tno.A00 <= tno2.A03) {
                return false;
            }
            f = tno.A03;
            f2 = tno2.A00;
        } else {
            if (i != 5 && i != 6) {
                throw AnonymousClass001.A0P("This function should only be used for 2-D focus search");
            }
            if (tno.A02 <= tno2.A01) {
                return false;
            }
            f = tno.A01;
            f2 = tno2.A02;
        }
        return f < f2;
    }

    public static final boolean A08(TNO tno, TNO tno2, int i) {
        float f;
        float f2;
        float f3;
        float f4;
        if (!AnonymousClass001.A1P(i, 3)) {
            if (i == 4) {
                float f5 = tno2.A01;
                float f6 = tno.A01;
                if (f5 >= f6 && tno2.A02 > f6) {
                    return false;
                }
                f = tno2.A02;
                f2 = tno.A02;
            } else if (i == 5) {
                float f7 = tno2.A00;
                float f8 = tno.A00;
                if (f7 <= f8 && tno2.A03 < f8) {
                    return false;
                }
                f3 = tno2.A03;
                f4 = tno.A03;
            } else {
                if (i != 6) {
                    throw AnonymousClass001.A0P("This function should only be used for 2-D focus search");
                }
                float f9 = tno2.A03;
                float f10 = tno.A03;
                if (f9 >= f10 && tno2.A00 > f10) {
                    return false;
                }
                f = tno2.A00;
                f2 = tno.A00;
            }
            return f < f2;
        }
        float f11 = tno2.A02;
        float f12 = tno.A02;
        if (f11 <= f12 && tno2.A01 < f12) {
            return false;
        }
        f3 = tno2.A01;
        f4 = tno.A01;
        return f3 > f4;
    }

    public static final boolean A09(TNO tno, TNO tno2, TNO tno3, int i) {
        if (A08(tno, tno3, i)) {
            return !A08(tno2, tno3, i) || A0A(tno3, tno, tno2, i) || (!A0A(tno3, tno2, tno, i) && A00(tno3, tno, i) < A00(tno3, tno2, i));
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A0A(TNO tno, TNO tno2, TNO tno3, int i) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        if (A07(tno3, tno, i) || !A07(tno2, tno, i)) {
            return false;
        }
        int i2 = 3;
        if (i != 3) {
            if (i == 4) {
                f = tno.A02;
                f2 = tno3.A01;
            } else if (i == 5) {
                f3 = tno.A03;
                f4 = tno3.A00;
            } else {
                if (i != 6) {
                    throw AnonymousClass001.A0P("This function should only be used for 2-D focus search");
                }
                f = tno.A00;
                f2 = tno3.A03;
            }
            if (f <= f2) {
                i2 = 4;
                if (i != i2) {
                    if (i == 5) {
                        f5 = tno.A03;
                        f6 = tno2.A00;
                    } else {
                        f5 = tno2.A03;
                        f6 = tno.A00;
                    }
                    float f9 = f5 - f6;
                    if (f9 < 0.0f) {
                        f9 = 0.0f;
                    }
                    if (i == 5) {
                        f7 = tno.A03;
                        f8 = tno3.A03;
                    } else {
                        f7 = tno3.A00;
                        f8 = tno.A00;
                    }
                    float f10 = f7 - f8;
                    if (f10 < 1.0f) {
                        f10 = 1.0f;
                    }
                    if (f9 >= f10) {
                        return false;
                    }
                }
            }
            return true;
        }
        f3 = tno.A01;
        f4 = tno3.A02;
        if (f3 >= f4) {
            if (i != i2) {
            }
        }
        return true;
    }
}
