package p000X;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* renamed from: X.Qi8 */
/* loaded from: classes10.dex */
public final class C53892Qi8 {
    public final Map A00;
    public final Map A01;
    public final Map A02;
    public final Random A03;

    public C53892Qi8() {
        Random random = new Random();
        this.A02 = AnonymousClass001.A0w();
        this.A03 = random;
        this.A01 = AnonymousClass001.A0w();
        this.A00 = AnonymousClass001.A0w();
    }

    public static ArrayList A00(C53892Qi8 c53892Qi8, List list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Map map = c53892Qi8.A01;
        A01(map, jElapsedRealtime);
        Map map2 = c53892Qi8.A00;
        A01(map2, jElapsedRealtime);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (int i = 0; i < list.size(); i++) {
            C52825Pu4 c52825Pu4 = (C52825Pu4) list.get(i);
            if (!map.containsKey(c52825Pu4.A02) && !AbstractC50863Ofy.A1U(map2, c52825Pu4.A00)) {
                arrayListA0t.add(c52825Pu4);
            }
        }
        return arrayListA0t;
    }

    public static void A01(Map map, long j) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (AnonymousClass001.A07(entryA13.getValue()) <= j) {
                arrayListA0t.add(entryA13.getKey());
            }
        }
        for (int i = 0; i < arrayListA0t.size(); i++) {
            map.remove(arrayListA0t.get(i));
        }
    }

    public C52825Pu4 A02(List list) {
        C52825Pu4 c52825Pu4;
        Object objA09;
        ArrayList arrayListA00 = A00(this, list);
        if (arrayListA00.size() >= 2) {
            Collections.sort(arrayListA00, new C50913Ogt(19));
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            int i = 0;
            int i2 = ((C52825Pu4) arrayListA00.get(0)).A00;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayListA00.size()) {
                    break;
                }
                C52825Pu4 c52825Pu42 = (C52825Pu4) arrayListA00.get(i3);
                if (i2 == c52825Pu42.A00) {
                    arrayListA0t.add(C18O.A09(c52825Pu42.A02, c52825Pu42.A01));
                    i3++;
                } else if (arrayListA0t.size() == 1) {
                    objA09 = arrayListA00.get(0);
                }
            }
            Map map = this.A02;
            C52825Pu4 c52825Pu43 = (C52825Pu4) map.get(arrayListA0t);
            if (c52825Pu43 != null) {
                return c52825Pu43;
            }
            List listSubList = arrayListA00.subList(0, arrayListA0t.size());
            int i4 = 0;
            for (int i5 = 0; i5 < listSubList.size(); i5++) {
                i4 += ((C52825Pu4) listSubList.get(i5)).A01;
            }
            int iNextInt = this.A03.nextInt(i4);
            int i6 = 0;
            while (true) {
                if (i >= listSubList.size()) {
                    c52825Pu4 = (C52825Pu4) AbstractC53412Zr.A05(listSubList);
                    break;
                }
                c52825Pu4 = (C52825Pu4) listSubList.get(i);
                i6 += c52825Pu4.A01;
                if (iNextInt < i6) {
                    break;
                }
                i++;
            }
            map.put(arrayListA0t, c52825Pu4);
            return c52825Pu4;
        }
        objA09 = AbstractC53412Zr.A09(arrayListA00, null);
        return (C52825Pu4) objA09;
    }
}
