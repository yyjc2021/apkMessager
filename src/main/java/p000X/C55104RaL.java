package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.RaL, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55104RaL implements InterfaceC55774RpA {
    public ConcurrentHashMap A00;
    public Function2 A01;

    @Override // p000X.InterfaceC55774RpA
    public Object AWh(List list, InterfaceC09800Mt interfaceC09800Mt) {
        Object c0ak;
        Object objPutIfAbsent;
        ConcurrentHashMap concurrentHashMap = this.A00;
        Class clsA00 = AbstractC069308o.A00(interfaceC09800Mt);
        Object qGn = concurrentHashMap.get(clsA00);
        if (qGn == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(clsA00, (qGn = new QGn()))) != null) {
            qGn = objPutIfAbsent;
        }
        QGn qGn2 = (QGn) qGn;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC24730yV interfaceC24730yV = (InterfaceC24730yV) it.next();
            C24750yX.A0G(interfaceC24730yV, 1);
            C55060RYz c55060RYz = new C55060RYz();
            c55060RYz.A00 = interfaceC24730yV;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1R.add(c55060RYz);
        }
        ConcurrentHashMap concurrentHashMap2 = qGn2.A00;
        Object objPutIfAbsent2 = concurrentHashMap2.get(arrayListA1R);
        if (objPutIfAbsent2 == null) {
            try {
                c0ak = (C47R) this.A01.invoke(interfaceC09800Mt, list);
            } catch (Throwable th) {
                c0ak = new C0AK(th);
            }
            C0AW c0aw = new C0AW(c0ak);
            objPutIfAbsent2 = concurrentHashMap2.putIfAbsent(arrayListA1R, c0aw);
            if (objPutIfAbsent2 == null) {
                objPutIfAbsent2 = c0aw;
            }
        }
        return ((C0AW) objPutIfAbsent2).value;
    }
}
