package p000X;

import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.RaM, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55105RaM implements InterfaceC55774RpA {
    public final Function2 A00;
    public final PdQ A01 = new PdQ();

    public C55105RaM(Function2 function2) {
        this.A00 = function2;
    }

    @Override // p000X.InterfaceC55774RpA
    public Object AWh(List list, InterfaceC09800Mt interfaceC09800Mt) {
        Object c0ak;
        Object obj = this.A01.get(AbstractC069308o.A00(interfaceC09800Mt));
        C24750yX.A0C(obj);
        C53421QGm c53421QGm = (C53421QGm) obj;
        Object objInvoke = c53421QGm.reference.get();
        if (objInvoke == null) {
            C51055OjH c51055OjH = new C51055OjH(8);
            synchronized (c53421QGm) {
                objInvoke = c53421QGm.reference.get();
                if (objInvoke == null) {
                    objInvoke = c51055OjH.invoke();
                    c53421QGm.reference = new SoftReference(objInvoke);
                }
            }
        }
        QGn qGn = (QGn) objInvoke;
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
        ConcurrentHashMap concurrentHashMap = qGn.A00;
        Object objPutIfAbsent = concurrentHashMap.get(arrayListA1R);
        if (objPutIfAbsent == null) {
            try {
                c0ak = (C47R) this.A00.invoke(interfaceC09800Mt, list);
            } catch (Throwable th) {
                c0ak = new C0AK(th);
            }
            C0AW c0aw = new C0AW(c0ak);
            objPutIfAbsent = concurrentHashMap.putIfAbsent(arrayListA1R, c0aw);
            if (objPutIfAbsent == null) {
                objPutIfAbsent = c0aw;
            }
        }
        return ((C0AW) objPutIfAbsent).value;
    }
}
