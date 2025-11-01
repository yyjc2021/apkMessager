package p000X;

import android.util.LongSparseArray;
import android.util.SparseArray;
import com.facebook.orca.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jde, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41190Jde {
    public static final AtomicInteger A00 = AbstractC36437HSs.A16();

    /* JADX WARN: Removed duplicated region for block: B:21:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C36652Hb1 A00(C36626Hab c36626Hab, C118825ig c118825ig, HYN hyn, HTZ htz, C41973Jsq c41973Jsq, List list) {
        boolean z;
        ArrayList arrayListA0t;
        SparseArray sparseArray;
        SparseArray sparseArrayA0f;
        JA7 ja7;
        JA7 c39381Io2;
        ArrayList arrayListA0v;
        SparseArray sparseArrayClone = null;
        C18P.A1J(c118825ig, hyn);
        HYP hypA04 = HYL.A04(c118825ig);
        C24750yX.A0C(hypA04);
        if (c41973Jsq != null) {
            J5P j5p = c41973Jsq.A05;
            synchronized (j5p.A02) {
                sparseArrayClone = j5p.A00.clone();
                List list2 = j5p.A03;
                arrayListA0v = list2 != null ? AnonymousClass001.A0v(list2) : null;
            }
            z = true;
            if (arrayListA0v != null) {
                arrayListA0t = AnonymousClass001.A0v(arrayListA0v);
            }
            arrayListA0t.addAll(list);
            sparseArray = z ? sparseArrayClone : null;
            J5P j5p2 = new J5P();
            j5p2.A01 = c36626Hab;
            j5p2.A02 = AnonymousClass001.A0S();
            j5p2.A03 = AnonymousClass001.A0v(arrayListA0t);
            if (sparseArray != null || (sparseArrayA0f = sparseArray.clone()) == null) {
                sparseArrayA0f = AbstractC36435HSq.A0f();
            } else {
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    sparseArrayA0f.put(sparseArray.keyAt(i), sparseArray.valueAt(i));
                }
            }
            j5p2.A00 = sparseArrayA0f;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            LBM lbmA03 = HYL.A03(c118825ig);
            C36601HaC c36601HaC = (C36601HaC) c118825ig.A00(R.id._name_removed__res_0x7f0b024d);
            C24750yX.A0C(c36601HaC);
            SparseArray sparseArray2 = c118825ig.A01;
            String str = (String) sparseArray2.get(R.id._name_removed__res_0x7f0b0247);
            J7I j7i = new J7I();
            j7i.A00 = hypA04;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C40216J5f c40216J5f = new C40216J5f();
            c40216J5f.A00 = hyn;
            c40216J5f.A03 = lbmA03;
            c40216J5f.A01 = c36601HaC;
            c40216J5f.A04 = str;
            c40216J5f.A02 = j7i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            sparseArray2.get(R.id._name_removed__res_0x7f0b024e);
            J7S j7s = new J7S();
            j7s.A01 = AnonymousClass001.A0S();
            Map mapEmptyMap = Collections.emptyMap();
            C24750yX.A0C(mapEmptyMap);
            j7s.A03 = mapEmptyMap;
            Map mapEmptyMap2 = Collections.emptyMap();
            C24750yX.A0C(mapEmptyMap2);
            j7s.A02 = mapEmptyMap2;
            j7s.A00 = new LongSparseArray();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ja7 = c41973Jsq == null ? c41973Jsq.A02 : null;
            if (!(ja7 instanceof C39382Io3)) {
                c39381Io2 = new C39382Io3(c40216J5f, c41973Jsq.A03, j7s);
            } else if (ja7 instanceof C39381Io2) {
                c39381Io2 = new C39381Io2(c40216J5f, (C39381Io2) ja7);
            } else {
                if (ja7 != null) {
                    throw C18N.A16();
                }
                c39381Io2 = new C39381Io2(c40216J5f, null);
            }
            return new C36652Hb1(htz, C41973Jsq.A01(c39381Io2, c41973Jsq != null ? c41973Jsq.A03 : null, j7s, j5p2, A00.getAndIncrement()), list);
        }
        z = false;
        arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.addAll(list);
        if (z) {
        }
        J5P j5p22 = new J5P();
        j5p22.A01 = c36626Hab;
        j5p22.A02 = AnonymousClass001.A0S();
        j5p22.A03 = AnonymousClass001.A0v(arrayListA0t);
        if (sparseArray != null) {
            sparseArrayA0f = AbstractC36435HSq.A0f();
        }
        j5p22.A00 = sparseArrayA0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        LBM lbmA032 = HYL.A03(c118825ig);
        C36601HaC c36601HaC2 = (C36601HaC) c118825ig.A00(R.id._name_removed__res_0x7f0b024d);
        C24750yX.A0C(c36601HaC2);
        SparseArray sparseArray22 = c118825ig.A01;
        String str2 = (String) sparseArray22.get(R.id._name_removed__res_0x7f0b0247);
        J7I j7i2 = new J7I();
        j7i2.A00 = hypA04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C40216J5f c40216J5f2 = new C40216J5f();
        c40216J5f2.A00 = hyn;
        c40216J5f2.A03 = lbmA032;
        c40216J5f2.A01 = c36601HaC2;
        c40216J5f2.A04 = str2;
        c40216J5f2.A02 = j7i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        sparseArray22.get(R.id._name_removed__res_0x7f0b024e);
        J7S j7s2 = new J7S();
        j7s2.A01 = AnonymousClass001.A0S();
        Map mapEmptyMap3 = Collections.emptyMap();
        C24750yX.A0C(mapEmptyMap3);
        j7s2.A03 = mapEmptyMap3;
        Map mapEmptyMap22 = Collections.emptyMap();
        C24750yX.A0C(mapEmptyMap22);
        j7s2.A02 = mapEmptyMap22;
        j7s2.A00 = new LongSparseArray();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (c41973Jsq == null) {
        }
        if (!(ja7 instanceof C39382Io3)) {
        }
        return new C36652Hb1(htz, C41973Jsq.A01(c39381Io2, c41973Jsq != null ? c41973Jsq.A03 : null, j7s2, j5p22, A00.getAndIncrement()), list);
    }
}
