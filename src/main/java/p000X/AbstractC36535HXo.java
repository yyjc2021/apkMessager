package p000X;

import java.io.IOException;
import java.util.ArrayList;

/* renamed from: X.HXo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36535HXo {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v3, types: [X.HTZ] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v5, types: [X.KyP] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Number] */
    public static HTZ A00(C36534HXm c36534HXm, InterfaceC44583Kz3 interfaceC44583Kz3) throws IOException {
        Integer numCgt;
        String strValueOf;
        ?? DDh;
        int i;
        C36534HXm c36534HXm2;
        Integer numCgt2 = interfaceC44583Kz3.Cgt();
        Integer num = C0RG.A0C;
        if (numCgt2 != num) {
            interfaceC44583Kz3.DB9();
            throw AnonymousClass001.A0H("Token parsing error.");
        }
        HTZ htz = null;
        while (true) {
            Integer numBlV = interfaceC44583Kz3.BlV();
            Integer num2 = C0RG.A0N;
            if (numBlV == num2) {
                if (htz != null) {
                    return htz;
                }
                AbstractC36971HgL.A03("BloksParser", AnonymousClass001.A0H("unknown bloks data type"));
                return htz;
            }
            String strCgs = interfaceC44583Kz3.Cgs();
            int iA00 = AbstractC36527HXe.A00(strCgs);
            boolean z = iA00 >= 32;
            interfaceC44583Kz3.BlV();
            if (z) {
                if (13347 == iA00) {
                    JT2 jt2 = new JT2();
                    if (interfaceC44583Kz3.Cgt() != num) {
                        interfaceC44583Kz3.DB9();
                        jt2 = null;
                    } else {
                        while (interfaceC44583Kz3.BlV() != num2) {
                            int iA002 = AbstractC36527HXe.A00(interfaceC44583Kz3.Cgs());
                            interfaceC44583Kz3.BlV();
                            if (iA002 >= 32) {
                                if (35 == iA002) {
                                    jt2.A00 = (HTZ) A01(null, interfaceC44583Kz3);
                                } else if (33 == iA002) {
                                    InterfaceC44636Kzv interfaceC44636KzvCgu = interfaceC44583Kz3.Cgu();
                                    numCgt = interfaceC44583Kz3.Cgt();
                                    if (numCgt != null) {
                                        int iIntValue = numCgt.intValue();
                                        if (iIntValue == 7) {
                                            strValueOf = String.valueOf(interfaceC44636KzvCgu.Bhz());
                                        } else if (iIntValue == 5) {
                                            strValueOf = interfaceC44636KzvCgu.DDh();
                                            C24750yX.A0C(strValueOf);
                                        }
                                        jt2.A03 = strValueOf;
                                    }
                                } else if (38 == iA002) {
                                    jt2.A02 = AbstractC36950Hg0.A00(null, interfaceC44583Kz3.Cgu());
                                } else if (43 == iA002) {
                                    jt2.A01 = AbstractC36950Hg0.A00(null, interfaceC44583Kz3.Cgu());
                                }
                            }
                            interfaceC44583Kz3.DB9();
                        }
                    }
                    HTZ htz2 = jt2.A00;
                    if (htz2 == null) {
                        throw new C39712Ith("Shadow component should never be a leaf node");
                    }
                    htz = new HTZ(htz2, jt2);
                    jt2.A00 = null;
                }
                interfaceC44583Kz3.DB9();
            } else {
                AbstractC36971HgL.A02("BloksParser", AbstractC10760Rg.A0Z("No delegate parser found for unminified payload, field name: ", strCgs));
            }
            htz = new C36537HXq(null, iA00, 10);
            if (z) {
                HXn hXn = null;
                if (interfaceC44583Kz3.Cgt() != num) {
                    interfaceC44583Kz3.DB9();
                    htz = null;
                    interfaceC44583Kz3.DB9();
                } else {
                    if (c36534HXm != null) {
                        c36534HXm.A00(iA00);
                        hXn = new HXn(c36534HXm.A01, c36534HXm.A00);
                        htz.A01 = hXn;
                    }
                    while (interfaceC44583Kz3.BlV() != num2) {
                        String strCgs2 = interfaceC44583Kz3.Cgs();
                        interfaceC44583Kz3.BlV();
                        int iA003 = AbstractC36527HXe.A00(strCgs2);
                        C36534HXm c36534HXm3 = null;
                        switch (interfaceC44583Kz3.Cgt().intValue()) {
                            case 0:
                                DDh = new ArrayList();
                                int i2 = 0;
                                while (interfaceC44583Kz3.BlV() != C0RG.A01) {
                                    if (interfaceC44583Kz3.Cgt() == num) {
                                        if (hXn != null) {
                                            c36534HXm2 = new C36534HXm(hXn);
                                            c36534HXm2.A00(iA003);
                                            i = i2 + 1;
                                            c36534HXm2.A00(i2);
                                        } else {
                                            i = i2;
                                            c36534HXm2 = null;
                                        }
                                        DDh.add(A00(c36534HXm2, interfaceC44583Kz3));
                                        i2 = i;
                                    } else {
                                        DDh.add(HXj.A00(interfaceC44583Kz3));
                                    }
                                }
                                htz.A06.put(iA003, DDh);
                                break;
                            case 2:
                                if (hXn != null) {
                                    c36534HXm3 = new C36534HXm(hXn);
                                    c36534HXm3.A00(iA003);
                                }
                                DDh = A00(c36534HXm3, interfaceC44583Kz3);
                                htz.A06.put(iA003, DDh);
                                break;
                            case 5:
                                DDh = interfaceC44583Kz3.Cgu().DDh();
                                htz.A06.put(iA003, DDh);
                                break;
                            case 6:
                                DDh = AbstractC36950Hg0.A00(null, interfaceC44583Kz3.Cgu());
                                htz.A06.put(iA003, DDh);
                                break;
                            case 7:
                                DDh = interfaceC44583Kz3.Cgu().Bmv();
                                htz.A06.put(iA003, DDh);
                                break;
                            case 8:
                                DDh = Boolean.valueOf(interfaceC44583Kz3.Cgu().AC8());
                                htz.A06.put(iA003, DDh);
                                break;
                        }
                        interfaceC44583Kz3.DB9();
                    }
                }
            } else {
                AbstractC36971HgL.A02("BloksModelParser", String.format(AbstractC10760Rg.A0Z("Unexpectedly attempting to parse\"\n              + \" an unminified payload: ", strCgs), C18N.A1Z()));
            }
            htz.A0K();
            interfaceC44583Kz3.DB9();
        }
        throw AbstractC22357AkI.A0g("Bloks id only supports long and String types but got: ", AbstractC69153Eo.A00(numCgt));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v11, types: [X.HTZ] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r1v9, types: [X.KyP] */
    public static Object A01(C36529HXg c36529HXg, InterfaceC44583Kz3 interfaceC44583Kz3) throws IOException {
        Integer numCgt;
        String strValueOf;
        ?? Bmv;
        int i;
        C36534HXm c36534HXm;
        C36534HXm c36534HXm2 = null;
        C36529HXg c36529HXg2 = null;
        boolean z = false;
        if (c36529HXg != null) {
            z = true;
            c36529HXg2 = c36529HXg;
            c36534HXm2 = new C36534HXm(null);
        }
        Integer numCgt2 = interfaceC44583Kz3.Cgt();
        Integer num = C0RG.A0C;
        if (numCgt2 != num) {
            interfaceC44583Kz3.DB9();
            throw AnonymousClass001.A0H("Token parsing error.");
        }
        HTZ htz = null;
        while (true) {
            Integer numBlV = interfaceC44583Kz3.BlV();
            Integer num2 = C0RG.A0N;
            if (numBlV == num2) {
                if (htz != null) {
                    return htz;
                }
                AbstractC36971HgL.A03("BloksParser", AnonymousClass001.A0H("unknown bloks data type"));
                return htz;
            }
            String strCgs = interfaceC44583Kz3.Cgs();
            int iA00 = AbstractC36527HXe.A00(strCgs);
            boolean z2 = iA00 >= 32;
            interfaceC44583Kz3.BlV();
            if (z2) {
                if (13347 == iA00) {
                    JT2 jt2 = new JT2();
                    if (interfaceC44583Kz3.Cgt() != num) {
                        interfaceC44583Kz3.DB9();
                        jt2 = null;
                    } else {
                        while (interfaceC44583Kz3.BlV() != num2) {
                            int iA002 = AbstractC36527HXe.A00(interfaceC44583Kz3.Cgs());
                            interfaceC44583Kz3.BlV();
                            if (iA002 >= 32) {
                                if (35 == iA002) {
                                    jt2.A00 = (HTZ) A01(null, interfaceC44583Kz3);
                                } else if (33 == iA002) {
                                    InterfaceC44636Kzv interfaceC44636KzvCgu = interfaceC44583Kz3.Cgu();
                                    numCgt = interfaceC44583Kz3.Cgt();
                                    if (numCgt != null) {
                                        int iIntValue = numCgt.intValue();
                                        if (iIntValue == 7) {
                                            strValueOf = String.valueOf(interfaceC44636KzvCgu.Bhz());
                                        } else if (iIntValue == 5) {
                                            strValueOf = interfaceC44636KzvCgu.DDh();
                                            C24750yX.A0C(strValueOf);
                                        }
                                        jt2.A03 = strValueOf;
                                    }
                                } else if (38 == iA002) {
                                    jt2.A02 = AbstractC36950Hg0.A00(null, interfaceC44583Kz3.Cgu());
                                } else if (43 == iA002) {
                                    jt2.A01 = AbstractC36950Hg0.A00(null, interfaceC44583Kz3.Cgu());
                                }
                            }
                            interfaceC44583Kz3.DB9();
                        }
                    }
                    HTZ htz2 = jt2.A00;
                    if (htz2 == null) {
                        throw new C39712Ith("Shadow component should never be a leaf node");
                    }
                    htz = new HTZ(htz2, jt2);
                    jt2.A00 = null;
                }
                interfaceC44583Kz3.DB9();
            } else {
                AbstractC36971HgL.A02("BloksParser", AbstractC10760Rg.A0Z("No delegate parser found for unminified payload, field name: ", strCgs));
            }
            htz = new C36537HXq(null, iA00, 10);
            if (z2) {
                C36536HXp c36536HXp = null;
                if (interfaceC44583Kz3.Cgt() != num) {
                    interfaceC44583Kz3.DB9();
                    htz = null;
                    interfaceC44583Kz3.DB9();
                } else {
                    if (z) {
                        c36534HXm2.A00(iA00);
                        c36536HXp = new C36536HXp(c36529HXg2, new HXn(c36534HXm2.A01, c36534HXm2.A00));
                        htz.A01 = c36536HXp;
                    }
                    while (interfaceC44583Kz3.BlV() != num2) {
                        String strCgs2 = interfaceC44583Kz3.Cgs();
                        interfaceC44583Kz3.BlV();
                        int iA003 = AbstractC36527HXe.A00(strCgs2);
                        C36534HXm c36534HXm3 = null;
                        switch (interfaceC44583Kz3.Cgt().intValue()) {
                            case 0:
                                Bmv = new ArrayList();
                                int i2 = 0;
                                while (interfaceC44583Kz3.BlV() != C0RG.A01) {
                                    if (interfaceC44583Kz3.Cgt() == num) {
                                        if (c36536HXp != null) {
                                            c36534HXm = new C36534HXm(c36536HXp);
                                            c36534HXm.A00(iA003);
                                            i = i2 + 1;
                                            c36534HXm.A00(i2);
                                        } else {
                                            i = i2;
                                            c36534HXm = null;
                                        }
                                        Bmv.add(A00(c36534HXm, interfaceC44583Kz3));
                                        i2 = i;
                                    } else {
                                        Bmv.add(HXj.A00(interfaceC44583Kz3));
                                    }
                                }
                                htz.A06.put(iA003, Bmv);
                                break;
                            case 2:
                                if (c36536HXp != null) {
                                    c36534HXm3 = new C36534HXm(c36536HXp);
                                    c36534HXm3.A00(iA003);
                                }
                                Bmv = A00(c36534HXm3, interfaceC44583Kz3);
                                htz.A06.put(iA003, Bmv);
                                break;
                            case 5:
                                Bmv = interfaceC44583Kz3.Cgu().DDh();
                                htz.A06.put(iA003, Bmv);
                                break;
                            case 6:
                                Bmv = AbstractC36950Hg0.A00(null, interfaceC44583Kz3.Cgu());
                                htz.A06.put(iA003, Bmv);
                                break;
                            case 7:
                                Bmv = interfaceC44583Kz3.Cgu().Bmv();
                                htz.A06.put(iA003, Bmv);
                                break;
                            case 8:
                                Bmv = Boolean.valueOf(interfaceC44583Kz3.Cgu().AC8());
                                htz.A06.put(iA003, Bmv);
                                break;
                        }
                        interfaceC44583Kz3.DB9();
                    }
                }
            } else {
                AbstractC36971HgL.A02("BloksModelParser", String.format(AbstractC10760Rg.A0Z("Unexpectedly attempting to parse\"\n              + \" an unminified payload: ", strCgs), C18N.A1Z()));
            }
            htz.A0K();
            interfaceC44583Kz3.DB9();
        }
        throw AbstractC22357AkI.A0g("Bloks id only supports long and String types but got: ", AbstractC69153Eo.A00(numCgt));
    }
}
