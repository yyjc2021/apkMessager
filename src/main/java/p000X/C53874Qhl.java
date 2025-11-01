package p000X;

import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.Qhl, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53874Qhl {
    public int A00;
    public int A01;
    public Handler A02;
    public SparseArray A03;
    public SparseArray A04;
    public SparseArray A05;
    public InterfaceC56149Rwo A06;
    public InterfaceC56103Rvt A07;
    public QYK A08;
    public Map A09;
    public Map A0A;
    public boolean A0B;

    private void A00(QEK qek, int i, int i2, int i3, int i4, int i5) {
        if (this.A02.getLooper() == Looper.myLooper()) {
            A02(qek, this, i, i2, i3, i4, i5);
        } else {
            this.A02.post(new RunnableC54982RVp(qek, this, i, i2, i3, i4, i5));
        }
    }

    public static void A01(QEK qek, C53874Qhl c53874Qhl, int i, int i2) {
        Map map = c53874Qhl.A09;
        AnonymousClass066.A00(map);
        Iterator itA0v = C18O.A0v(map);
        while (itA0v.hasNext()) {
            int iA08 = C18P.A08(itA0v);
            Object obj = c53874Qhl.A04.get(iA08);
            AnonymousClass066.A00(obj);
            int iA01 = AnonymousClass001.A01(obj);
            Object obj2 = c53874Qhl.A03.get(iA08);
            AnonymousClass066.A00(obj2);
            c53874Qhl.A00(qek, iA08, iA01, AnonymousClass001.A01(obj2), i, i2);
        }
        Map map2 = c53874Qhl.A0A;
        AnonymousClass066.A00(map2);
        Iterator itA0v2 = C18O.A0v(map2);
        while (itA0v2.hasNext()) {
            int iA082 = C18P.A08(itA0v2);
            Object obj3 = c53874Qhl.A04.get(iA082);
            AnonymousClass066.A00(obj3);
            int iA012 = AnonymousClass001.A01(obj3);
            Object obj4 = c53874Qhl.A03.get(iA082);
            AnonymousClass066.A00(obj4);
            c53874Qhl.A00(qek, iA082, iA012, AnonymousClass001.A01(obj4), i, i2);
        }
    }

    public static void A02(QEK qek, C53874Qhl c53874Qhl, int i, int i2, int i3, int i4, int i5) {
        SparseArray sparseArray = c53874Qhl.A04;
        AnonymousClass066.A00(sparseArray);
        SparseArray sparseArray2 = c53874Qhl.A03;
        AnonymousClass066.A00(sparseArray2);
        SparseArray sparseArray3 = c53874Qhl.A04;
        AnonymousClass066.A00(sparseArray3);
        SparseArray sparseArray4 = c53874Qhl.A03;
        AnonymousClass066.A00(sparseArray4);
        if (sparseArray3.get(i) != null && AnonymousClass001.A01(sparseArray3.get(i)) == i2 && sparseArray4.get(i) != null && AnonymousClass001.A01(sparseArray4.get(i)) == i3 && c53874Qhl.A01 == i4 && c53874Qhl.A00 == i5) {
            return;
        }
        sparseArray.put(i, Integer.valueOf(i2));
        sparseArray2.put(i, Integer.valueOf(i3));
        c53874Qhl.A01 = i4;
        c53874Qhl.A00 = i5;
        Map map = c53874Qhl.A09;
        AnonymousClass066.A00(map);
        Integer numValueOf = Integer.valueOf(i);
        if (map.containsKey(numValueOf) || c53874Qhl.A0A.containsKey(numValueOf)) {
            SparseArray sparseArray5 = c53874Qhl.A04;
            AnonymousClass066.A00(sparseArray5);
            SparseArray sparseArray6 = c53874Qhl.A03;
            AnonymousClass066.A00(sparseArray6);
            if (sparseArray5.get(i) == null || AnonymousClass001.A01(sparseArray5.get(i)) == 0 || sparseArray6.get(i) == null || AnonymousClass001.A01(sparseArray6.get(i)) == 0 || c53874Qhl.A01 == 0 || c53874Qhl.A00 == 0) {
                return;
            }
            map.get(numValueOf);
            R6E r6e = (R6E) c53874Qhl.A0A.get(numValueOf);
            if (r6e != null) {
                r6e.A02(i2, i3, 0);
            }
            c53874Qhl.A06.DIl(i, i2, i3, i4, i5, c53874Qhl.A0B);
            if (qek != null) {
                List list = qek.A00.A08.A00;
                int iA0F = AbstractC50863Ofy.A0F(list);
                for (int i6 = 0; i6 < iA0F; i6++) {
                    ((InterfaceC55688Rmp) list.get(i6)).CIt(i4, i5, 0, 0);
                }
            }
        }
    }
}
