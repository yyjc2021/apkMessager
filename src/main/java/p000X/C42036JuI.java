package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import redex.C$StoreFenceHelper;

/* renamed from: X.JuI, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42036JuI {
    public C41596JkC A00;
    public C3LP A01;
    public N6U A02;
    public AtomicBoolean A03;
    public C4D0 A04;
    public C0WF A05;

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(C40944JYz c40944JYz, String str, InterfaceC09350Kg interfaceC09350Kg, EnumC680438g enumC680438g, C42036JuI c42036JuI) {
        C43304Kcm c43304Kcm;
        if (C43304Kcm.A00(1, interfaceC09350Kg)) {
            c43304Kcm = (C43304Kcm) interfaceC09350Kg;
            int i = c43304Kcm.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43304Kcm.A00 = i - Integer.MIN_VALUE;
            } else {
                c43304Kcm = new C43304Kcm(c42036JuI, interfaceC09350Kg, 1);
            }
        }
        Object objA00 = c43304Kcm.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c43304Kcm.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                c40944JYz.A01("accuracy_test");
                String strA01 = c42036JuI.A01.A01(enumC680438g);
                C18P.A0K();
                N35 n35 = new N35(strA01, C18N.A08(C1CO.A03(), 72624675750020789L), "ZBD-T-paid-test");
                c43304Kcm.A01 = c42036JuI;
                c43304Kcm.A02 = c40944JYz;
                c43304Kcm.A03 = str;
                c43304Kcm.A00 = 1;
                objA00 = N6U.A00(c43304Kcm, n35);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                str = (String) c43304Kcm.A03;
                c40944JYz = (C40944JYz) c43304Kcm.A02;
                C0AX.A01(objA00);
            }
            c40944JYz.A00("accuracy_test");
            if (((JA0) objA00).A00 == 200) {
                c40944JYz.A02("accuracy_test_result", "false_positive");
            } else {
                c40944JYz.A02("accuracy_test_result", "true_positive");
            }
        } catch (Exception e) {
            c40944JYz.A02("accuracy_test_result", AnonymousClass001.A0Z(e, "error: ", AnonymousClass001.A0k()));
        }
        A0B(c40944JYz, null, C0RG.A00, "zero_balance_detected", str);
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(C40944JYz c40944JYz, InterfaceC09350Kg interfaceC09350Kg, C4BV c4bv, EnumC680438g enumC680438g, C42036JuI c42036JuI, JA0 ja0, int i) {
        boolean z;
        C43300Kci c43300Kci;
        JA0 ja02 = ja0;
        C40944JYz c40944JYz2 = c40944JYz;
        C42036JuI c42036JuI2 = c42036JuI;
        EnumC680438g enumC680438g2 = enumC680438g;
        int i2 = i;
        if (interfaceC09350Kg instanceof C43300Kci) {
            z = ((C43300Kci) interfaceC09350Kg).f2493$t == 0;
        }
        if (z) {
            c43300Kci = (C43300Kci) interfaceC09350Kg;
            int i3 = c43300Kci.A01;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c43300Kci.A01 = i3 - Integer.MIN_VALUE;
            } else {
                c43300Kci = new C43300Kci(interfaceC09350Kg, c42036JuI, 0);
            }
        }
        Object objAAi = c43300Kci.A07;
        Object obj = C0AY.A02;
        int i4 = c43300Kci.A01;
        try {
            if (i4 == 0) {
                C0AX.A01(objAAi);
                c43300Kci.A02 = c42036JuI;
                c43300Kci.A03 = ja0;
                c43300Kci.A04 = c40944JYz2;
                c43300Kci.A05 = c42036JuI;
                c43300Kci.A06 = enumC680438g;
                c43300Kci.A00 = i2;
                c43300Kci.A01 = 1;
                objAAi = c4bv.AAi(c43300Kci);
                if (objAAi == obj) {
                    return obj;
                }
            } else {
                if (i4 != 1) {
                    throw AnonymousClass001.A0N();
                }
                i2 = c43300Kci.A00;
                enumC680438g2 = (EnumC680438g) c43300Kci.A06;
                c42036JuI2 = (C42036JuI) c43300Kci.A05;
                c40944JYz2 = (C40944JYz) c43300Kci.A04;
                ja02 = (JA0) c43300Kci.A03;
                C0AX.A01(objAAi);
            }
            return c42036JuI2.A0A(c40944JYz2, enumC680438g2, (JA0) objAAi, ja02, i2);
        } catch (CancellationException e) {
            AbstractC42861uR.A00(c43300Kci.getContext());
            A0B(c40944JYz2, e, C0RG.A01, "failed", "paid_ping_canceled");
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(C40944JYz c40944JYz, InterfaceC09350Kg interfaceC09350Kg, C4BV c4bv, EnumC680438g enumC680438g, C42036JuI c42036JuI, JA0 ja0, int i) {
        boolean z;
        C43300Kci c43300Kci;
        C40944JYz c40944JYz2 = c40944JYz;
        C42036JuI c42036JuI2 = c42036JuI;
        EnumC680438g enumC680438g2 = enumC680438g;
        JA0 ja02 = ja0;
        int i2 = i;
        if (interfaceC09350Kg instanceof C43300Kci) {
            z = ((C43300Kci) interfaceC09350Kg).f2493$t == 1;
        }
        if (z) {
            c43300Kci = (C43300Kci) interfaceC09350Kg;
            int i3 = c43300Kci.A01;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c43300Kci.A01 = i3 - Integer.MIN_VALUE;
            } else {
                c43300Kci = new C43300Kci(interfaceC09350Kg, c42036JuI, 1);
            }
        }
        Object objAAi = c43300Kci.A07;
        Object obj = C0AY.A02;
        int i4 = c43300Kci.A01;
        try {
            if (i4 == 0) {
                C0AX.A01(objAAi);
                if (A0C(enumC680438g, ja02)) {
                    c4bv.ADv(null);
                    return c42036JuI2.A0A(c40944JYz2, enumC680438g2, ja02, null, i2);
                }
                c43300Kci.A02 = c42036JuI;
                c43300Kci.A03 = c40944JYz2;
                c43300Kci.A04 = c42036JuI;
                c43300Kci.A05 = enumC680438g;
                c43300Kci.A06 = ja02;
                c43300Kci.A00 = i2;
                c43300Kci.A01 = 1;
                objAAi = c4bv.AAi(c43300Kci);
                if (objAAi == obj) {
                    return obj;
                }
            } else {
                if (i4 != 1) {
                    throw AnonymousClass001.A0N();
                }
                i2 = c43300Kci.A00;
                ja02 = (JA0) c43300Kci.A06;
                enumC680438g2 = (EnumC680438g) c43300Kci.A05;
                c42036JuI2 = (C42036JuI) c43300Kci.A04;
                c40944JYz2 = (C40944JYz) c43300Kci.A03;
                C0AX.A01(objAAi);
            }
            return c42036JuI2.A0A(c40944JYz2, enumC680438g2, ja02, (JA0) objAAi, i2);
        } catch (CancellationException e) {
            AbstractC42861uR.A00(c43300Kci.getContext());
            A0B(c40944JYz2, e, C0RG.A01, "failed", "free_ping_canceled");
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ee A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x007e -> B:12:0x003e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(C40944JYz c40944JYz, InterfaceC09350Kg interfaceC09350Kg, InterfaceC43091uq interfaceC43091uq, EnumC680438g enumC680438g, C42036JuI c42036JuI) {
        C43301Kcj c43301Kcj;
        List listA0t;
        List list;
        int iA08;
        int i;
        C42036JuI c42036JuI2 = c42036JuI;
        Object obj = enumC680438g;
        Object obj2 = interfaceC43091uq;
        Object obj3 = c40944JYz;
        if (interfaceC09350Kg instanceof C43301Kcj) {
            c43301Kcj = (C43301Kcj) interfaceC09350Kg;
            int i2 = c43301Kcj.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c43301Kcj.label = i2 - Integer.MIN_VALUE;
            } else {
                c43301Kcj = new C43301Kcj(interfaceC09350Kg, c42036JuI);
            }
        }
        Object objA11 = c43301Kcj.result;
        Object obj4 = C0AY.A02;
        int i3 = c43301Kcj.label;
        if (i3 == 0) {
            C0AX.A01(objA11);
            listA0t = AnonymousClass001.A0t();
            c43301Kcj.L$0 = c42036JuI;
            c43301Kcj.L$1 = obj;
            c43301Kcj.L$2 = obj2;
            c43301Kcj.L$3 = c40944JYz;
            c43301Kcj.L$4 = listA0t;
            c43301Kcj.L$5 = listA0t;
            c43301Kcj.label = 1;
            objA11 = AbstractC22356AkH.A11(new C43323KdQ(obj3, c42036JuI2, obj, obj2, null, 0, 1, 2), c42036JuI.A04);
            if (objA11 != obj4) {
                list = listA0t;
            }
            return obj4;
        }
        if (i3 == 1) {
            list = (List) c43301Kcj.L$5;
            listA0t = (List) c43301Kcj.L$4;
            obj3 = c43301Kcj.L$3;
            obj2 = c43301Kcj.L$2;
            obj = c43301Kcj.L$1;
            c42036JuI2 = (C42036JuI) c43301Kcj.L$0;
            C0AX.A01(objA11);
        } else {
            if (i3 != 2) {
                throw AnonymousClass001.A0N();
            }
            iA08 = c43301Kcj.I$1;
            i = c43301Kcj.I$0;
            listA0t = (List) c43301Kcj.L$5;
            List list2 = (List) c43301Kcj.L$4;
            obj3 = c43301Kcj.L$3;
            obj2 = c43301Kcj.L$2;
            obj = c43301Kcj.L$1;
            c42036JuI2 = (C42036JuI) c43301Kcj.L$0;
            C0AX.A01(objA11);
            listA0t.add(objA11);
            if (i == iA08) {
                i++;
                listA0t = list2;
                C24750yX.A0G(obj, 0);
                EnumC680438g enumC680438g2 = EnumC680438g.A04;
                C18P.A0K();
                int iA082 = C18N.A08(C1CO.A03(), obj != enumC680438g2 ? 72624675750676157L : 72624675750610620L);
                c43301Kcj.L$0 = c42036JuI2;
                c43301Kcj.L$1 = obj;
                c43301Kcj.L$2 = obj2;
                c43301Kcj.L$3 = obj3;
                c43301Kcj.L$4 = listA0t;
                c43301Kcj.L$5 = listA0t;
                c43301Kcj.I$0 = i;
                c43301Kcj.I$1 = iA08;
                c43301Kcj.label = 2;
                objA11 = AbstractC22356AkH.A11(new C43323KdQ(obj3, c42036JuI2, obj, obj2, null, iA082, i, 2), c42036JuI2.A04);
                if (objA11 != obj4) {
                    list2 = listA0t;
                    listA0t.add(objA11);
                    if (i == iA08) {
                        return list2;
                    }
                }
                return obj4;
            }
        }
        list.add(objA11);
        C24750yX.A0G(obj, 0);
        EnumC680438g enumC680438g3 = EnumC680438g.A04;
        C18P.A0K();
        iA08 = C18N.A08(C1CO.A03(), obj == enumC680438g3 ? 72624675750545083L : 72624675750479546L);
        if (2 > iA08) {
            return listA0t;
        }
        i = 2;
        C24750yX.A0G(obj, 0);
        EnumC680438g enumC680438g22 = EnumC680438g.A04;
        C18P.A0K();
        int iA0822 = C18N.A08(C1CO.A03(), obj != enumC680438g22 ? 72624675750676157L : 72624675750610620L);
        c43301Kcj.L$0 = c42036JuI2;
        c43301Kcj.L$1 = obj;
        c43301Kcj.L$2 = obj2;
        c43301Kcj.L$3 = obj3;
        c43301Kcj.L$4 = listA0t;
        c43301Kcj.L$5 = listA0t;
        c43301Kcj.I$0 = i;
        c43301Kcj.I$1 = iA08;
        c43301Kcj.label = 2;
        objA11 = AbstractC22356AkH.A11(new C43323KdQ(obj3, c42036JuI2, obj, obj2, null, iA0822, i, 2), c42036JuI2.A04);
        if (objA11 != obj4) {
        }
        return obj4;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A04(C40944JYz c40944JYz, InterfaceC09350Kg interfaceC09350Kg, EnumC680438g enumC680438g, C42036JuI c42036JuI) {
        C43303Kcl c43303Kcl;
        if (C43303Kcl.A00(5, interfaceC09350Kg)) {
            c43303Kcl = (C43303Kcl) interfaceC09350Kg;
            int i = c43303Kcl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43303Kcl.A00 = i - Integer.MIN_VALUE;
            } else {
                c43303Kcl = new C43303Kcl(c42036JuI, interfaceC09350Kg, 5);
            }
        }
        Object objA00 = c43303Kcl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43303Kcl.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            String strA00 = c42036JuI.A01.A00(enumC680438g);
            C24750yX.A0G(enumC680438g, 0);
            EnumC680438g enumC680438g2 = EnumC680438g.A04;
            C18P.A0K();
            N35 n35 = new N35(strA00, C18N.A08(C1CO.A03(), enumC680438g == enumC680438g2 ? 72624675750348472L : 72624675750217398L), "ZBD-T-zero");
            c43303Kcl.A01 = c40944JYz;
            c43303Kcl.A00 = 1;
            objA00 = N6U.A00(c43303Kcl, n35);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c40944JYz = (C40944JYz) c43303Kcl.A01;
            C0AX.A01(objA00);
        }
        JA0 ja0 = (JA0) objA00;
        int i3 = ja0.A00;
        String str = ja0.A01;
        synchronized (c40944JYz) {
            AbstractC22356AkH.A1V(Integer.valueOf(i3), str, c40944JYz.A01);
        }
        return ja0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003a A[LOOP:0: B:13:0x0034->B:15:0x003a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b0  */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.1uq] */
    /* JADX WARN: Type inference failed for: r3v6, types: [X.4Fb] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A05(C40944JYz c40944JYz, InterfaceC09350Kg interfaceC09350Kg, EnumC680438g enumC680438g, C42036JuI c42036JuI) {
        C43304Kcm c43304Kcm;
        C43121ut c43121ut;
        List list;
        C43121ut c43121ut2;
        Iterator it;
        C42036JuI c42036JuI2 = c42036JuI;
        Object obj = enumC680438g;
        if (C43304Kcm.A00(2, interfaceC09350Kg)) {
            c43304Kcm = (C43304Kcm) interfaceC09350Kg;
            int i = c43304Kcm.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43304Kcm.A00 = i - Integer.MIN_VALUE;
            } else {
                c43304Kcm = new C43304Kcm(c42036JuI, interfaceC09350Kg, 2);
            }
        }
        Object objA03 = c43304Kcm.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c43304Kcm.A00;
        if (i2 == 0) {
            C0AX.A01(objA03);
            C43121ut c43121utA00 = AbstractC43111us.A00(C0RG.A00, 0);
            c43304Kcm.A01 = c42036JuI;
            c43304Kcm.A02 = enumC680438g;
            c43304Kcm.A03 = c43121utA00;
            c43304Kcm.A00 = 1;
            objA03 = A03(c40944JYz, c43304Kcm, c43121utA00, enumC680438g, c42036JuI);
            c43121ut = c43121utA00;
            if (objA03 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                list = (List) c43304Kcm.A02;
                ?? r3 = (InterfaceC89424Fb) c43304Kcm.A01;
                C0AX.A01(objA03);
                c43121ut2 = r3;
                it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC880948m) it.next()).ADv(null);
                }
                c43121ut2.AGG(null);
                return objA03;
            }
            ?? r32 = (InterfaceC43091uq) c43304Kcm.A03;
            obj = c43304Kcm.A02;
            c42036JuI2 = (C42036JuI) c43304Kcm.A01;
            C0AX.A01(objA03);
            c43121ut = r32;
        }
        list = (List) objA03;
        C122715q4 c122715q4A11 = AbstractC22356AkH.A11(new C43336Kdd(obj, c42036JuI2, list, (InterfaceC09350Kg) null, 48), c42036JuI2.A04);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C1vB.A05;
        C1vB c1vB = new C1vB(c43304Kcm.getContext());
        c1vB.A07(new C43328KdV(34, null), c43121ut.B3G());
        c1vB.A07(new C43328KdV(35, null), c122715q4A11.A0b());
        c43304Kcm.A01 = c43121ut;
        c43304Kcm.A02 = list;
        c43304Kcm.A03 = null;
        c43304Kcm.A00 = 2;
        objA03 = C1vB.A03(c43304Kcm, c1vB);
        c43121ut2 = c43121ut;
        if (objA03 == c0ay) {
            return c0ay;
        }
        it = list.iterator();
        while (it.hasNext()) {
        }
        c43121ut2.AGG(null);
        return objA03;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A06(C40944JYz c40944JYz, InterfaceC09350Kg interfaceC09350Kg, EnumC680438g enumC680438g, C42036JuI c42036JuI, int i) {
        C29005Dkv c29005Dkv;
        Object value;
        EnumC39714Itj enumC39714Itj;
        if (C29005Dkv.A01(11, interfaceC09350Kg)) {
            c29005Dkv = (C29005Dkv) interfaceC09350Kg;
            int i2 = c29005Dkv.A01;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c29005Dkv.A01 = i2 - Integer.MIN_VALUE;
            } else {
                c29005Dkv = new C29005Dkv(c42036JuI, interfaceC09350Kg, 11);
            }
        }
        Object objA00 = c29005Dkv.A04;
        C0AY c0ay = C0AY.A02;
        int i3 = c29005Dkv.A01;
        if (i3 == 0) {
            C0AX.A01(objA00);
            c40944JYz.A01("detection");
            c40944JYz.A02("detection_mode", "paid_ping_only");
            c40944JYz.A01("paid_ping");
            String strA01 = c42036JuI.A01.A01(enumC680438g);
            C24750yX.A0G(enumC680438g, 0);
            EnumC680438g enumC680438g2 = EnumC680438g.A04;
            C18P.A0K();
            N35 n35 = new N35(strA01, C18N.A08(C1CO.A03(), enumC680438g == enumC680438g2 ? 72624675750414009L : 72624675750282935L), "ZBD-T-paid");
            c29005Dkv.A02 = c42036JuI;
            c29005Dkv.A03 = c40944JYz;
            c29005Dkv.A00 = i;
            c29005Dkv.A01 = 1;
            objA00 = N6U.A00(c29005Dkv, n35);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i3 != 1) {
                throw AnonymousClass001.A0N();
            }
            i = c29005Dkv.A00;
            c40944JYz = (C40944JYz) c29005Dkv.A03;
            c42036JuI = (C42036JuI) c29005Dkv.A02;
            C0AX.A01(objA00);
        }
        JA0 ja0 = (JA0) objA00;
        c40944JYz.A00("paid_ping");
        if (ja0 == null || ja0.A00 != 200) {
            c40944JYz.A00("detection");
            A0B(c40944JYz, null, C0RG.A00, "no_data_balance_detected", "paid_ping_not_ok");
            return null;
        }
        C41596JkC c41596JkC = c42036JuI.A00;
        String strAup = c40944JYz.A00.Aup();
        C0WC c0wc = c41596JkC.A00;
        do {
            value = c0wc.getValue();
            enumC39714Itj = EnumC39714Itj.A02;
        } while (!c0wc.AH4(value, new JZL(strAup, enumC39714Itj, i, true)));
        c40944JYz.A00("detection");
        A0B(c40944JYz, null, C0RG.A00, "data_balance_detected", "paid_ping_ok");
        return new JZL(c40944JYz.A00.Aup(), enumC39714Itj, i, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e9 A[Catch: CancellationException -> 0x0119, TryCatch #2 {CancellationException -> 0x0119, blocks: (B:30:0x00db, B:32:0x00e9, B:35:0x0100), top: B:50:0x00db }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0100 A[Catch: CancellationException -> 0x0119, TryCatch #2 {CancellationException -> 0x0119, blocks: (B:30:0x00db, B:32:0x00e9, B:35:0x0100), top: B:50:0x00db }] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0017  */
    /* JADX WARN: Type inference failed for: r13v6, types: [X.4BV] */
    /* JADX WARN: Type inference failed for: r8v3, types: [X.4BV] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A07(C40944JYz c40944JYz, InterfaceC09350Kg interfaceC09350Kg, EnumC680438g enumC680438g, C42036JuI c42036JuI, int i) {
        boolean z;
        C43300Kci c43300Kci;
        C122715q4 c122715q4;
        C122715q4 c122715q42;
        C03R c03r;
        Object objA01;
        C42036JuI c42036JuI2 = c42036JuI;
        EnumC680438g enumC680438g2 = enumC680438g;
        int i2 = i;
        C40944JYz c40944JYz2 = c40944JYz;
        if (interfaceC09350Kg instanceof C43300Kci) {
            z = ((C43300Kci) interfaceC09350Kg).f2493$t == 2;
        }
        if (z) {
            c43300Kci = (C43300Kci) interfaceC09350Kg;
            int i3 = c43300Kci.A01;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c43300Kci.A01 = i3 - Integer.MIN_VALUE;
            } else {
                c43300Kci = new C43300Kci(interfaceC09350Kg, c42036JuI2, 2);
            }
        }
        Object objA03 = c43300Kci.A07;
        C0AY c0ay = C0AY.A02;
        int i4 = c43300Kci.A01;
        if (i4 == 0) {
            C0AX.A01(objA03);
            c40944JYz2.A01("detection");
            c40944JYz2.A02("detection_mode", "free_and_paid_pings");
            C43081up c43081upA03 = AbstractC42831uN.A03(new C42451tj(null), c42036JuI2.A04);
            C43336Kdd c43336Kdd = new C43336Kdd(enumC680438g2, c42036JuI2, c40944JYz, (InterfaceC09350Kg) null, 47);
            C0AR c0ar = C0AR.A00;
            Integer num = C0RG.A00;
            C122715q4 c122715q4A01 = AbstractC42681u7.A01(num, c0ar, c43336Kdd, c43081upA03);
            C122715q4 c122715q4A012 = AbstractC42681u7.A01(num, c0ar, new C43336Kdd(enumC680438g2, c42036JuI2, c40944JYz, (InterfaceC09350Kg) null, 46), c43081upA03);
            try {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C1vB.A05;
                C1vB c1vB = new C1vB(c43300Kci.getContext());
                c1vB.A07(new C43328KdV(32, null), c122715q4A01.A0b());
                c1vB.A07(new C43328KdV(33, null), c122715q4A012.A0b());
                c43300Kci.A02 = c42036JuI2;
                c43300Kci.A03 = enumC680438g2;
                c43300Kci.A04 = c40944JYz2;
                c43300Kci.A05 = c122715q4A01;
                c43300Kci.A06 = c122715q4A012;
                c43300Kci.A00 = i2;
                c43300Kci.A01 = 1;
                objA03 = C1vB.A03(c43300Kci, c1vB);
                c122715q42 = c122715q4A01;
                c122715q4 = c122715q4A012;
                if (objA03 == c0ay) {
                    return c0ay;
                }
                c03r = (C03R) objA03;
                JA0 ja0 = (JA0) c03r.first;
                if (AnonymousClass001.A1U(c03r.second)) {
                }
                return objA01;
            } catch (CancellationException e) {
                e = e;
            }
        } else if (i4 == 1) {
            i2 = c43300Kci.A00;
            ?? r13 = (C4BV) c43300Kci.A06;
            ?? r8 = (C4BV) c43300Kci.A05;
            c40944JYz2 = (C40944JYz) c43300Kci.A04;
            enumC680438g2 = (EnumC680438g) c43300Kci.A03;
            c42036JuI2 = (C42036JuI) c43300Kci.A02;
            try {
                C0AX.A01(objA03);
                c122715q42 = r8;
                c122715q4 = r13;
                try {
                    c03r = (C03R) objA03;
                    JA0 ja02 = (JA0) c03r.first;
                    if (AnonymousClass001.A1U(c03r.second)) {
                        c43300Kci.A02 = c42036JuI2;
                        c43300Kci.A03 = c40944JYz2;
                        c43300Kci.A04 = null;
                        c43300Kci.A05 = null;
                        c43300Kci.A06 = null;
                        c43300Kci.A01 = 3;
                        objA01 = A01(c40944JYz2, c43300Kci, c122715q42, enumC680438g2, c42036JuI2, ja02, i2);
                        if (objA01 == c0ay) {
                            return c0ay;
                        }
                    } else {
                        c43300Kci.A02 = c42036JuI2;
                        c43300Kci.A03 = c40944JYz2;
                        c43300Kci.A04 = null;
                        c43300Kci.A05 = null;
                        c43300Kci.A06 = null;
                        c43300Kci.A01 = 2;
                        objA01 = A02(c40944JYz2, c43300Kci, c122715q4, enumC680438g2, c42036JuI2, ja02, i2);
                        if (objA01 == c0ay) {
                            return c0ay;
                        }
                    }
                    return objA01;
                } catch (CancellationException e2) {
                    e = e2;
                }
            } catch (CancellationException e3) {
                e = e3;
            }
        } else {
            if (i4 != 2 && i4 != 3) {
                throw AnonymousClass001.A0N();
            }
            c40944JYz2 = (C40944JYz) c43300Kci.A03;
            try {
                C0AX.A01(objA03);
                return objA03;
            } catch (CancellationException e4) {
                e = e4;
            }
        }
        AbstractC42861uR.A00(c43300Kci.getContext());
        A0B(c40944JYz2, e, C0RG.A01, "failed", "cancellation_exception_thrown");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A08(String str, InterfaceC09350Kg interfaceC09350Kg, C08Q c08q, EnumC680438g enumC680438g, C40330J9z c40330J9z, C42036JuI c42036JuI, int i) {
        boolean z;
        HZF hzf;
        C40944JYz c40944JYz;
        if (interfaceC09350Kg instanceof HZF) {
            z = ((HZF) interfaceC09350Kg).f2156$t == 0;
        }
        if (z) {
            hzf = (HZF) interfaceC09350Kg;
            int i2 = hzf.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hzf.A00 = i2 - Integer.MIN_VALUE;
            } else {
                hzf = new HZF(c42036JuI, interfaceC09350Kg, 0);
            }
        }
        Object objInvoke = hzf.A03;
        Object obj = C0AY.A02;
        int i3 = hzf.A00;
        try {
            if (i3 == 0) {
                C0AX.A01(objInvoke);
                C39292IlQ c39292IlQ = new C39292IlQ();
                c39292IlQ.A01();
                c40944JYz = new C40944JYz();
                c40944JYz.A00 = c39292IlQ;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c40944JYz.A02("detection_method", C24750yX.A04(enumC680438g.name()));
                c40944JYz.A02(AbstractC93724aA.A00(1101), str);
                c40944JYz.A02("carrier_id", String.valueOf(c40330J9z.A00));
                C3LP c3lp = c42036JuI.A01;
                c40944JYz.A02("paid_url_used", c3lp.A01(enumC680438g));
                c40944JYz.A02("free_url_used", c3lp.A00(enumC680438g));
                c40944JYz.A02("zbd_is_backgrounded", String.valueOf(false));
                c40944JYz.A02(TraceFieldType.NetworkType, c40330J9z.A02);
                String str2 = c40330J9z.A01;
                if (str2 == null) {
                    str2 = StrictModeDI.empty;
                }
                c40944JYz.A02("zbd_eligibility_hash", str2);
                if (c42036JuI.A03.getAndSet(true)) {
                    A0B(c40944JYz, null, C0RG.A0C, "canceled", "detection is already running");
                    return null;
                }
                Object objA0k = AbstractC22352AkD.A0k(i);
                hzf.A01 = c42036JuI;
                hzf.A02 = c40944JYz;
                hzf.A00 = 1;
                objInvoke = c08q.invoke(enumC680438g, objA0k, c40944JYz, hzf);
                if (objInvoke == obj) {
                    return obj;
                }
            } else {
                if (i3 != 1) {
                    throw AnonymousClass001.A0N();
                }
                c40944JYz = (C40944JYz) hzf.A02;
                c42036JuI = (C42036JuI) hzf.A01;
                C0AX.A01(objInvoke);
            }
            return objInvoke;
        } catch (Exception e) {
            A0B(c40944JYz, e, C0RG.A01, "failed", "exception_thrown");
            return null;
        } finally {
            c42036JuI.A03.set(false);
        }
    }

    public static String A09(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "SUCCESS";
            case 1:
                return "FAILED";
            default:
                return "CANCELED";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ad  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.JZL, java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final JZL A0A(C40944JYz c40944JYz, EnumC680438g enumC680438g, JA0 ja0, JA0 ja02, int i) {
        Integer num;
        ?? r3;
        String str;
        String str2;
        C41596JkC c41596JkC;
        String str3;
        c40944JYz.A00("detection");
        if (ja0 != null && ja0.A00 == 200) {
            A0B(c40944JYz, null, C0RG.A00, "data_balance_detected", "paid_ping_ok");
            c41596JkC = this.A00;
            String strAup = c40944JYz.A00.Aup();
            C0WC c0wc = c41596JkC.A00;
            while (!c0wc.AH4(c0wc.getValue(), new JZL(strAup, EnumC39714Itj.A02, i, true))) {
            }
        } else if (enumC680438g == EnumC680438g.A02 || enumC680438g == EnumC680438g.A03) {
            C066307b c066307b = new C066307b(MapboxConstants.ANIMATION_DURATION, 308);
            if (ja0 != null) {
                int i2 = ja0.A00;
                if (Integer.valueOf(i2) != null && c066307b.A00(i2)) {
                    c41596JkC = this.A00;
                    String strAup2 = c40944JYz.A00.Aup();
                    C0WC c0wc2 = c41596JkC.A00;
                    while (!c0wc2.AH4(c0wc2.getValue(), new JZL(strAup2, EnumC39714Itj.A04, i, true))) {
                    }
                    String str4 = ja0.A02;
                    if (str4 == null) {
                        str4 = "";
                    }
                    c40944JYz.A02(AbstractC76793hO.A00(87), str4);
                    str3 = "paid_ping_redirect";
                    AbstractC42681u7.A02(null, null, new C29026Dlo(this, c40944JYz, enumC680438g, str3, null, 22), AbstractC42831uN.A03(new C42451tj(null), this.A04), 3);
                }
            }
            if (enumC680438g != EnumC680438g.A03) {
                num = C0RG.A01;
                r3 = 0;
                str = "failed";
                str2 = "no_redirect_on_paid_ping";
            } else if (ja02 == null || ja02.A00 != 200) {
                num = C0RG.A01;
                r3 = 0;
                str = "failed";
                str2 = "both_pings_failed";
            } else {
                c41596JkC = this.A00;
                String strAup3 = c40944JYz.A00.Aup();
                C0WC c0wc3 = c41596JkC.A00;
                while (!c0wc3.AH4(c0wc3.getValue(), new JZL(strAup3, EnumC39714Itj.A04, i, true))) {
                }
                str3 = "free_ping_ok";
                AbstractC42681u7.A02(null, null, new C29026Dlo(this, c40944JYz, enumC680438g, str3, null, 22), AbstractC42831uN.A03(new C42451tj(null), this.A04), 3);
            }
            A0B(c40944JYz, r3, num, str, str2);
            return r3;
        }
        return (JZL) c41596JkC.A01.getValue();
    }

    public static final void A0B(C40944JYz c40944JYz, Exception exc, Integer num, String str, String str2) {
        ArrayList arrayListA0v;
        ArrayList arrayListA0v2;
        JY7 jy7;
        c40944JYz.A02("result", str);
        c40944JYz.A02("result_reason", str2);
        synchronized (c40944JYz) {
            arrayListA0v = AnonymousClass001.A0v(c40944JYz.A01);
        }
        c40944JYz.A02("free_response_codes", arrayListA0v.toString());
        synchronized (c40944JYz) {
            arrayListA0v2 = AnonymousClass001.A0v(c40944JYz.A02);
        }
        c40944JYz.A02(AbstractC44809L6o.A00(502), arrayListA0v2.toString());
        if (exc != null) {
            c40944JYz.A02("zbd_exception", exc.toString());
            c40944JYz.A02("zbd_exception_stack_trace", AbstractC22810u3.A00(exc));
        }
        int iA0E = AbstractC36436HSr.A0E(num, 0);
        if (iA0E == 0) {
            c40944JYz.A00.ARE(A09(num));
            return;
        }
        if (iA0E == 1) {
            c40944JYz.A00.ATB(A09(num), null);
            return;
        }
        KIL kil = c40944JYz.A00;
        String strA09 = A09(num);
        if (!kil.A04() || (jy7 = kil.A00) == null) {
            return;
        }
        AbstractC36437HSs.A1S(jy7, strA09);
        jy7.A03.markerEnd(jy7.A01, jy7.A00, (short) 4);
    }

    public static final boolean A0C(EnumC680438g enumC680438g, JA0 ja0) {
        if (ja0 != null && ja0.A00 == 200) {
            return true;
        }
        if (enumC680438g != EnumC680438g.A02 && enumC680438g != EnumC680438g.A03) {
            return false;
        }
        C066307b c066307b = new C066307b(MapboxConstants.ANIMATION_DURATION, 308);
        if (ja0 == null) {
            return false;
        }
        int i = ja0.A00;
        return Integer.valueOf(i) != null && c066307b.A00(i);
    }
}
