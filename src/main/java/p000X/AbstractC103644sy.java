package p000X;

import androidx.room.util.DBUtil__DBUtil_androidKt;
import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.4sy */
/* loaded from: classes4.dex */
public abstract class AbstractC103644sy {
    static {
        C101804pE.A00("Schedulers");
    }

    public static void A00(WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        InterfaceC102504qV interfaceC102504qVA0M = workDatabase.A0M();
        workDatabase.A0A();
        try {
            C79B c79b = ((C102894rF) interfaceC102504qVA0M).A02;
            List list2 = (List) DBUtil__DBUtil_androidKt.A02(c79b, new C56248Ryx(4), true, false);
            A01(interfaceC102504qVA0M, list2);
            List list3 = (List) DBUtil__DBUtil_androidKt.A02(c79b, new C56248Ryx(2), true, false);
            A01(interfaceC102504qVA0M, list3);
            if (list2 != null) {
                list3.addAll(list2);
            }
            List list4 = (List) DBUtil__DBUtil_androidKt.A02(c79b, new C56248Ryx(0), true, false);
            workDatabase.A0B();
            C79B.A01(workDatabase);
            if (list3.size() > 0) {
                C101824pG[] c101824pGArr = (C101824pG[]) list3.toArray(new C101824pG[list3.size()]);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    InterfaceC164087lY interfaceC164087lY = (InterfaceC164087lY) it.next();
                    if (interfaceC164087lY.BRX()) {
                        interfaceC164087lY.Ctt(c101824pGArr);
                    }
                }
            }
            if (list4.size() > 0) {
                C101824pG[] c101824pGArr2 = (C101824pG[]) list4.toArray(new C101824pG[list4.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    InterfaceC164087lY interfaceC164087lY2 = (InterfaceC164087lY) it2.next();
                    if (!interfaceC164087lY2.BRX()) {
                        interfaceC164087lY2.Ctt(c101824pGArr2);
                    }
                }
            }
        } catch (Throwable th) {
            C79B.A01(workDatabase);
            throw th;
        }
    }

    public static void A01(InterfaceC102504qV interfaceC102504qV, List list) {
        if (list.size() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                interfaceC102504qV.BiW(((C101824pG) it.next()).A0N, jCurrentTimeMillis);
            }
        }
    }
}
