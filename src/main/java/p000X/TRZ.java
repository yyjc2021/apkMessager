package p000X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public abstract class TRZ {
    public static final Function2 A00;
    public static final Comparator[] A01;

    static {
        Comparator[] comparatorArr = new Comparator[2];
        int i = 0;
        while (true) {
            Object obj = C59757Tws.A00;
            while (true) {
                comparatorArr[i] = new C59753Two(new C22903Atb(C58734Tbl.A0d, obj, 0), 5);
                i++;
                if (i >= 2) {
                    A01 = comparatorArr;
                    A00 = C60019U4f.A00;
                    return;
                } else if (i != 0) {
                    obj = C59756Twr.A00;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00c7 A[LOOP:1: B:58:0x0041->B:70:0x00c7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d0 A[EDGE_INSN: B:92:0x00d0->B:73:0x00d0 BREAK  A[LOOP:2: B:63:0x0065->B:72:0x00cd]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00e0 A[EDGE_INSN: B:90:0x00e0->B:74:0x00e0 BREAK  A[LOOP:1: B:58:0x0041->B:70:0x00c7], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ArrayList A00(C58572TUr c58572TUr, List list, Function1 function1, Function1 function12) {
        C56373S3s c56373S3s = AbstractC57733SuH.A00;
        C56373S3s c56373S3s2 = new C56373S3s(6);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            A01(c56373S3s2, (C58572TUr) list.get(i), arrayListA0t, function1, function12);
        }
        int size2 = 0;
        boolean zA1W = C18O.A1W(c58572TUr.A04.A0I, EnumC56738STv.A03);
        ArrayList arrayListA0u = AnonymousClass001.A0u(arrayListA0t.size() / 2);
        int iA06 = ECF.A06(arrayListA0t);
        if (iA06 >= 0) {
            int i2 = 0;
            while (true) {
                C58572TUr c58572TUr2 = (C58572TUr) arrayListA0t.get(i2);
                if (i2 != 0) {
                    float f = c58572TUr2.A06().A03;
                    float f2 = c58572TUr2.A06().A00;
                    boolean zA1S = C18O.A1S((f > f2 ? 1 : (f == f2 ? 0 : -1)));
                    C24750yX.A0G(arrayListA0u, 0);
                    int iA05 = AnonymousClass001.A05(arrayListA0u);
                    if (iA05 >= 0) {
                        int i3 = 0;
                        while (true) {
                            TNO tno = (TNO) ((C03R) arrayListA0u.get(i3)).first;
                            boolean zA1S2 = C18O.A1S((tno.A03 > tno.A00 ? 1 : (tno.A03 == tno.A00 ? 0 : -1)));
                            if (!zA1S && !zA1S2) {
                                float f3 = tno.A03;
                                float fMax = Math.max(f, f3);
                                float f4 = tno.A00;
                                if (fMax < Math.min(f2, f4)) {
                                    arrayListA0u.set(i3, C18N.A17(new TNO(Math.max(tno.A01, 0.0f), Math.max(f3, f), Math.min(tno.A02, Float.POSITIVE_INFINITY), Math.min(f4, f2)), ((C03R) arrayListA0u.get(i3)).second));
                                    ((List) ((C03R) arrayListA0u.get(i3)).second).add(c58572TUr2);
                                    break;
                                }
                            }
                            if (i3 == iA05) {
                                break;
                            }
                            i3++;
                        }
                        AbstractC22356AkH.A1V(c58572TUr2.A06(), AbstractC16250gj.A1E(c58572TUr2), arrayListA0u);
                        if (i2 != iA06) {
                            break;
                        }
                        i2++;
                    } else {
                        AbstractC22356AkH.A1V(c58572TUr2.A06(), AbstractC16250gj.A1E(c58572TUr2), arrayListA0u);
                        if (i2 != iA06) {
                        }
                    }
                }
            }
        }
        C0VB.A02(arrayListA0u, C59758Twt.A00);
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Comparator comparator = A01[!zA1W ? 1 : 0];
        int size3 = arrayListA0u.size();
        for (int i4 = 0; i4 < size3; i4++) {
            C03R c03r = (C03R) arrayListA0u.get(i4);
            C0VB.A02((List) c03r.second, comparator);
            arrayListA0t2.addAll((Collection) c03r.second);
        }
        C0VB.A02(arrayListA0t2, new C59753Two(A00, 4));
        while (size2 <= C24750yX.A02(arrayListA0t2)) {
            List list2 = (List) c56373S3s2.A02(((C58572TUr) arrayListA0t2.get(size2)).A02);
            if (list2 != null) {
                if (AbstractC165627oS.A1Z(arrayListA0t2.get(size2), function12)) {
                    size2++;
                } else {
                    arrayListA0t2.remove(size2);
                }
                arrayListA0t2.addAll(size2, list2);
                size2 += list2.size();
            } else {
                size2++;
            }
        }
        return arrayListA0t2;
    }

    public static final void A01(C56373S3s c56373S3s, C58572TUr c58572TUr, ArrayList arrayList, Function1 function1, Function1 function12) {
        C59567Tsa c59567Tsa = c58572TUr.A05;
        TS6 ts6 = T9h.A0K;
        C59942U1g c59942U1g = C59942U1g.A00;
        Object objA04 = c59567Tsa.A03.A04(ts6);
        if (objA04 == null) {
            objA04 = c59942U1g.invoke();
        }
        boolean zA1U = AnonymousClass001.A1U(objA04);
        if (zA1U || AbstractC165627oS.A1Z(c58572TUr, function12)) {
            if (AbstractC165627oS.A1Z(c58572TUr, function1)) {
                arrayList.add(c58572TUr);
            }
            if (zA1U) {
                c56373S3s.A06(c58572TUr.A02, A00(c58572TUr, c58572TUr.A0A(!c58572TUr.A06, false), function1, function12));
                return;
            }
        }
        List listA0A = c58572TUr.A0A(!c58572TUr.A06, false);
        int size = listA0A.size();
        for (int i = 0; i < size; i++) {
            A01(c56373S3s, (C58572TUr) listA0A.get(i), arrayList, function1, function12);
        }
    }
}
