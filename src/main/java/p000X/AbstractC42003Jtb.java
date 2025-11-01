package p000X;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.orca.R;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.Jtb */
/* loaded from: classes8.dex */
public abstract class AbstractC42003Jtb {
    public static C1GB A00(C41681s6 c41681s6, C118825ig c118825ig, List list, boolean z, boolean z2, boolean z3) {
        try {
            if (list.isEmpty()) {
                return null;
            }
            if (list.size() == 1) {
                L02 l02 = (L02) C18N.A0p(list);
                if (l02.BGX() == 51605) {
                    list = L02.A09(l02);
                }
            }
            if (list.size() == 1 && z3) {
                return C36597Ha8.A00(c41681s6, AbstractC36435HSq.A15(list, 0), c118825ig).A2N();
            }
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            for (int i = 0; i < list.size(); i++) {
                AbstractC88894Cm abstractC88894CmA00 = C36597Ha8.A00(c41681s6, AbstractC36435HSq.A15(list, i), c118825ig);
                if (z) {
                    abstractC88894CmA00.A0Y(1.0f);
                }
                if (z2) {
                    abstractC88894CmA00.A0Z(1.0f);
                }
                c26uA01.A2O(abstractC88894CmA00);
            }
            return c26uA01.A00;
        } catch (Exception e) {
            if (c118825ig != null) {
                AbstractC41934Js0.A00(c118825ig, e);
                return null;
            }
            C18960nH.A0H("NTComponentUtils", "BloksContext is null when trying to call handleInfraException", e);
            return null;
        }
    }

    public static C2Q6 A01(Pair pair, C44101wk c44101wk) {
        L02 l02B0l = (L02) pair.first;
        boolean z = false;
        if (l02B0l.BGX() == 50162) {
            l02B0l = l02B0l.B0l(35);
            z = ((L02) pair.first).getBoolean(38, false);
        }
        C2Q5 c2q5 = new C2Q5();
        II7 ii7A05 = C38645ITl.A05(c44101wk);
        C38645ITl c38645ITl = ii7A05.A01;
        c38645ITl.A00 = l02B0l;
        BitSet bitSet = ii7A05.A02;
        bitSet.set(1);
        c38645ITl.A01 = (C118825ig) pair.second;
        bitSet.set(0);
        c2q5.A03(ii7A05);
        c2q5.A02(z);
        return new C2Q6(c2q5);
    }

    public static ArrayList A02(C118825ig c118825ig, List list) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (list != null) {
            if (list.size() == 1) {
                L02 l02 = (L02) C18N.A0p(list);
                if (l02.BGX() == 51605) {
                    list = L02.A09(l02);
                }
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC36437HSs.A1X(it.next(), c118825ig, arrayListA0t);
            }
        }
        return arrayListA0t;
    }

    public static void A03(C42620KEp c42620KEp, InterfaceC44369KvX interfaceC44369KvX) {
        L02 l02B0l;
        C42731KJe c42731KJe = (C42731KJe) interfaceC44369KvX;
        C42033JuD.A08(!c42731KJe.A02);
        List listAeZ = c42731KJe.AeZ(StringTreeSet.OFFSET_BASE_ENCODING);
        int iIncrementAndGet = HYY.A00.incrementAndGet();
        if (!listAeZ.isEmpty()) {
            C118825ig c118825ig = c42620KEp.A04;
            Iterator it = listAeZ.iterator();
            while (it.hasNext()) {
                L02 l02A14 = AbstractC36435HSq.A14(it);
                C36597Ha8 c36597Ha8 = AbstractC42032JuC.A01(c118825ig).A00;
                int iBGX = l02A14.BGX();
                Context context = c118825ig.A00;
                JYS jysA03 = c36597Ha8.A00.A03(context, iBGX);
                C42033JuD.A06(jysA03, "Reference not supported in style map, ID: %d");
                String string = l02A14.getString(jysA03.A01());
                char cCharAt = (string == null || string.isEmpty()) ? '\uffff' : string.charAt(0);
                AbstractC93744aC.A17(context);
                Object objA02 = jysA03.A02(c42620KEp.A02, l02A14, c42620KEp.A04);
                J3W j3w = new J3W();
                j3w.A01 = l02A14;
                j3w.A00 = iIncrementAndGet;
                c42620KEp.A06.add(j3w);
                if (objA02 != null && cCharAt != '\uffff') {
                    c42731KJe.put(cCharAt, objA02);
                }
            }
        }
        boolean z = c42731KJe.A02;
        c42731KJe.A02 = true;
        if (z) {
            C0CO.A06(false, "Attempt to augment template more than once.");
            throw C0RU.createAndThrow();
        }
        c42731KJe.A03 = iIncrementAndGet;
        int[] iArrA01 = AbstractC41992JtN.A01(c42731KJe.A00);
        if (iArrA01 == null || (l02B0l = c42731KJe.B0l(iArrA01[9])) == null) {
            return;
        }
        c42620KEp.A05.add(l02B0l);
    }

    public static void A04(JU1 ju1, C118825ig c118825ig) {
        List listUnmodifiableList = Collections.unmodifiableList(ju1.A04);
        List listUnmodifiableList2 = Collections.unmodifiableList(ju1.A05);
        if (listUnmodifiableList.isEmpty() && listUnmodifiableList2.isEmpty()) {
            return;
        }
        AbstractC42032JuC.A01(c118825ig);
        C36598Ha9.A04.post(new RunnableC43062KWk(c118825ig, listUnmodifiableList, listUnmodifiableList2));
    }

    public static void A05(JU1 ju1, C118825ig c118825ig) {
        C41676Jlb c41676Jlb = AbstractC42032JuC.A03(c118825ig).A01;
        C41676Jlb c41676Jlb2 = ju1.A00;
        if (c41676Jlb != c41676Jlb2) {
            C41676Jlb c41676Jlb3 = AbstractC42032JuC.A03(c118825ig).A01;
            c41676Jlb3.A02.putAll(c41676Jlb2.A02);
            int i = 0;
            while (true) {
                SparseArray sparseArray = c41676Jlb2.A01;
                if (i >= sparseArray.size()) {
                    break;
                }
                c41676Jlb3.A01.append(sparseArray.keyAt(i), sparseArray.valueAt(i));
                i++;
            }
            c41676Jlb3.A00 = c41676Jlb2.A00;
        }
        C36599HaA c36599HaAA04 = AbstractC42032JuC.A04(c118825ig);
        C36599HaA c36599HaA = ju1.A01;
        if (c36599HaAA04 != c36599HaA) {
            C36599HaA c36599HaAA042 = AbstractC42032JuC.A04(c118825ig);
            Map map = c36599HaA.A02;
            synchronized (map) {
                c36599HaAA042.A02.putAll(map);
            }
        }
        C118825ig c118825ig2 = (C118825ig) c118825ig.A01.get(R.id._name_removed__res_0x7f0b0f9b);
        if (c118825ig2 != null) {
            AbstractC42032JuC.A04(c118825ig).A02(AbstractC42032JuC.A04(c118825ig2));
        }
        AbstractC42032JuC.A03(c118825ig).A05(ju1, c118825ig, L02.A09(ju1.A02));
        AbstractC36939Hfp.A00(c118825ig);
        A04(ju1, c118825ig);
    }
}
