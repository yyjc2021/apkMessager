package androidx.compose.foundation.gestures;

import androidx.compose.p002ui.input.pointer.C0002x1c3886a3;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import p000X.AbstractC42681u7;
import p000X.AbstractC56225RyY;
import p000X.AbstractC57402Smg;
import p000X.AnonymousClass001;
import p000X.C03G;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C22389Akp;
import p000X.C22460Am0;
import p000X.C29009Dkz;
import p000X.C4D0;
import p000X.C50307OLc;
import p000X.C57329SlT;
import p000X.C59902Tzb;
import p000X.C59927U0g;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC60174UCe;
import p000X.InterfaceC880948m;
import p000X.S4C;
import p000X.S4D;
import p000X.SUB;
import p000X.TCs;
import p000X.TVU;
import p000X.U0V;

/* loaded from: classes11.dex */
public abstract class TapGestureDetectorKt {
    public static final Function3 A00 = new C59927U0g(2);

    /* JADX WARN: Removed duplicated region for block: B:36:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(InterfaceC60174UCe interfaceC60174UCe, SUB sub, InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009Dkz;
        C03G c03g;
        if (C29009Dkz.A03(6, interfaceC09350Kg)) {
            c29009Dkz = (C29009Dkz) interfaceC09350Kg;
            int i = c29009Dkz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009Dkz.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009Dkz = new C29009Dkz(6, interfaceC09350Kg);
            }
        }
        Object obj = c29009Dkz.A02;
        Object obj2 = C0AY.A02;
        int i2 = c29009Dkz.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(obj);
                c03g = new C03G();
                c03g.element = S4C.A00;
                long jAxQ = TVU.A02(((C0002x1c3886a3) interfaceC60174UCe).A04).A0G.AxQ();
                Function2 u0v = new U0V(sub, c03g, null, 2);
                c29009Dkz.A01 = c03g;
                c29009Dkz.A00 = 1;
                if (interfaceC60174UCe.DLv(c29009Dkz, u0v, jAxQ) == obj2) {
                    return obj2;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                c03g = (C03G) c29009Dkz.A01;
                C0AX.A01(obj);
            }
            return c03g.element;
        } catch (C59902Tzb unused) {
            return S4D.A00;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x00c5, code lost:
    
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:70:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0059 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00b9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x00b6 -> B:68:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(InterfaceC60174UCe interfaceC60174UCe, SUB sub, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        int size;
        int i;
        if (C22460Am0.A02(5, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i2 = c22460Am0.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(5, interfaceC09350Kg);
            }
        }
        Object objAAj = c22460Am0.A03;
        C0AY c0ay = C0AY.A02;
        int i3 = c22460Am0.A00;
        if (i3 == 0) {
            C0AX.A01(objAAj);
            c22460Am0.A01 = interfaceC60174UCe;
            c22460Am0.A02 = sub;
            c22460Am0.A00 = 1;
            objAAj = interfaceC60174UCe.AAj(sub, c22460Am0);
            if (objAAj == c0ay) {
            }
            List list = ((TCs) objAAj).A03;
            size = list.size();
            i = 0;
            while (i < size) {
            }
            return list.get(0);
        }
        if (i3 == 1) {
            sub = (SUB) c22460Am0.A02;
            interfaceC60174UCe = (InterfaceC60174UCe) c22460Am0.A01;
            C0AX.A01(objAAj);
            List list2 = ((TCs) objAAj).A03;
            size = list2.size();
            i = 0;
            while (i < size) {
            }
            return list2.get(0);
        }
        if (i3 != 2) {
            throw AnonymousClass001.A0N();
        }
        sub = (SUB) c22460Am0.A02;
        interfaceC60174UCe = (InterfaceC60174UCe) c22460Am0.A01;
        C0AX.A01(objAAj);
        List list3 = ((TCs) objAAj).A03;
        int size2 = list3.size();
        for (int i4 = 0; i4 < size2; i4++) {
            if (AbstractC56225RyY.A0Y(list3, i4).A01()) {
                break;
            }
        }
        c22460Am0.A01 = interfaceC60174UCe;
        c22460Am0.A02 = sub;
        c22460Am0.A00 = 1;
        objAAj = interfaceC60174UCe.AAj(sub, c22460Am0);
        if (objAAj == c0ay) {
            return c0ay;
        }
        List list22 = ((TCs) objAAj).A03;
        size = list22.size();
        i = 0;
        while (i < size) {
            C57329SlT c57329SlTA0Y = AbstractC56225RyY.A0Y(list22, i);
            if (c57329SlTA0Y.A01() || !c57329SlTA0Y.A0E || c57329SlTA0Y.A0D) {
                int size3 = list22.size();
                for (int i5 = 0; i5 < size3; i5++) {
                    C57329SlT c57329SlTA0Y2 = AbstractC56225RyY.A0Y(list22, i5);
                    if (c57329SlTA0Y2.A01() || AbstractC57402Smg.A00(c57329SlTA0Y2, ((C0002x1c3886a3) interfaceC60174UCe).A04.A00, interfaceC60174UCe.AnP())) {
                        break;
                    }
                }
                SUB sub2 = SUB.A02;
                c22460Am0.A01 = interfaceC60174UCe;
                c22460Am0.A02 = sub;
                c22460Am0.A00 = 2;
                objAAj = interfaceC60174UCe.AAj(sub2, c22460Am0);
                if (objAAj == c0ay) {
                    return c0ay;
                }
                List list32 = ((TCs) objAAj).A03;
                int size22 = list32.size();
                while (i4 < size22) {
                }
                c22460Am0.A01 = interfaceC60174UCe;
                c22460Am0.A02 = sub;
                c22460Am0.A00 = 1;
                objAAj = interfaceC60174UCe.AAj(sub, c22460Am0);
                if (objAAj == c0ay) {
                }
                List list222 = ((TCs) objAAj).A03;
                size = list222.size();
                i = 0;
                while (i < size) {
                }
            } else {
                i++;
            }
        }
        return list222.get(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0060 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0061  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x005e -> B:46:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(InterfaceC60174UCe interfaceC60174UCe, SUB sub, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C50307OLc c50307OLc;
        int size;
        int i;
        if (C50307OLc.A00(0, interfaceC09350Kg)) {
            c50307OLc = (C50307OLc) interfaceC09350Kg;
            int i2 = c50307OLc.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c50307OLc.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c50307OLc = new C50307OLc(interfaceC09350Kg);
            }
        }
        Object objAAj = c50307OLc.A03;
        C0AY c0ay = C0AY.A02;
        int i3 = c50307OLc.A00;
        if (i3 == 0) {
            C0AX.A01(objAAj);
            c50307OLc.A01 = interfaceC60174UCe;
            c50307OLc.A02 = sub;
            c50307OLc.A04 = z;
            c50307OLc.A00 = 1;
            objAAj = interfaceC60174UCe.AAj(sub, c50307OLc);
            if (objAAj == c0ay) {
            }
            List list = ((TCs) objAAj).A03;
            size = list.size();
            i = 0;
            while (i < size) {
            }
            return list.get(0);
        }
        if (i3 != 1) {
            throw AnonymousClass001.A0N();
        }
        z = c50307OLc.A04;
        sub = (SUB) c50307OLc.A02;
        interfaceC60174UCe = (InterfaceC60174UCe) c50307OLc.A01;
        C0AX.A01(objAAj);
        List list2 = ((TCs) objAAj).A03;
        size = list2.size();
        i = 0;
        while (i < size) {
            C57329SlT c57329SlTA0Y = AbstractC56225RyY.A0Y(list2, i);
            if ((z && c57329SlTA0Y.A01()) || c57329SlTA0Y.A0E || !c57329SlTA0Y.A0D) {
                c50307OLc.A01 = interfaceC60174UCe;
                c50307OLc.A02 = sub;
                c50307OLc.A04 = z;
                c50307OLc.A00 = 1;
                objAAj = interfaceC60174UCe.AAj(sub, c50307OLc);
                if (objAAj == c0ay) {
                    return c0ay;
                }
                List list22 = ((TCs) objAAj).A03;
                size = list22.size();
                i = 0;
                while (i < size) {
                }
            } else {
                i++;
            }
        }
        return list22.get(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0033 A[LOOP:0: B:43:0x0031->B:44:0x0033, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x005d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x005e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x005b -> B:42:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(InterfaceC60174UCe interfaceC60174UCe, InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009Dkz;
        int size;
        int i;
        int i2;
        int size2;
        if (C29009Dkz.A03(5, interfaceC09350Kg)) {
            c29009Dkz = (C29009Dkz) interfaceC09350Kg;
            int i3 = c29009Dkz.A00;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c29009Dkz.A00 = i3 - Integer.MIN_VALUE;
            } else {
                c29009Dkz = new C29009Dkz(5, interfaceC09350Kg);
            }
        }
        Object objAAj = c29009Dkz.A02;
        C0AY c0ay = C0AY.A02;
        int i4 = c29009Dkz.A00;
        if (i4 == 0) {
            C0AX.A01(objAAj);
            c29009Dkz.A01 = interfaceC60174UCe;
            c29009Dkz.A00 = 1;
            objAAj = interfaceC60174UCe.AAj(SUB.A04, c29009Dkz);
            if (objAAj == c0ay) {
            }
            List list = ((TCs) objAAj).A03;
            size = list.size();
            i = 0;
            while (i2 < size) {
            }
            size2 = list.size();
            while (i < size2) {
            }
            return C0Es.A00;
        }
        if (i4 != 1) {
            throw AnonymousClass001.A0N();
        }
        interfaceC60174UCe = (InterfaceC60174UCe) c29009Dkz.A01;
        C0AX.A01(objAAj);
        List list2 = ((TCs) objAAj).A03;
        size = list2.size();
        i = 0;
        for (i2 = 0; i2 < size; i2++) {
            AbstractC56225RyY.A0Y(list2, i2).A00();
        }
        size2 = list2.size();
        while (i < size2) {
            if (AbstractC56225RyY.A0Y(list2, i).A0D) {
                c29009Dkz.A01 = interfaceC60174UCe;
                c29009Dkz.A00 = 1;
                objAAj = interfaceC60174UCe.AAj(SUB.A04, c29009Dkz);
                if (objAAj == c0ay) {
                    return c0ay;
                }
                List list22 = ((TCs) objAAj).A03;
                size = list22.size();
                i = 0;
                while (i2 < size) {
                }
                size2 = list22.size();
                while (i < size2) {
                }
            } else {
                i++;
            }
        }
        return C0Es.A00;
    }

    public static final InterfaceC880948m A04(Integer num, Function2 function2, C4D0 c4d0, InterfaceC880948m interfaceC880948m) {
        return AbstractC42681u7.A02(num, null, new C22389Akp(interfaceC880948m, function2, null, 10), c4d0, 1);
    }
}
