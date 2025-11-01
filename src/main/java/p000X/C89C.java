package p000X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function2;

/* renamed from: X.89C */
/* loaded from: classes5.dex */
public final class C89C {
    public C89D A00;
    public final InterfaceC22028AeQ A01;
    public final Set A03;
    public final C6J9 A05;
    public final HashMap A02 = new HashMap();
    public final C0K4 A04 = AnonymousClass016.A01(new C186628qL(this, 14));

    public C89C(C6J9 c6j9, InterfaceC22028AeQ interfaceC22028AeQ, Iterable iterable) {
        this.A01 = interfaceC22028AeQ;
        this.A05 = c6j9;
        Set setSynchronizedSet = Collections.synchronizedSet(new HashSet());
        C24750yX.A0C(setSynchronizedSet);
        this.A03 = setSynchronizedSet;
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("getId");
        }
        C89D c89d = C89D.A01;
        Collection<C89D> collectionValues = this.A02.values();
        C24750yX.A0C(collectionValues);
        ArrayList arrayList = new ArrayList();
        Iterator it2 = collectionValues.iterator();
        while (it2.hasNext()) {
            AbstractC11850Vz.A05(AbstractC12100Xa.A0x(((C89D) it2.next()).A00.keySet()), arrayList);
        }
        Set<C89F> setA0x = AbstractC12100Xa.A0x(arrayList);
        HashMap map = new HashMap();
        for (C89F c89f : setA0x) {
            C89F c89f2 = C89F.A0D;
            ArrayList arrayListA1R = AnonymousClass177.A1R(collectionValues);
            for (C89D c89d2 : collectionValues) {
                C24750yX.A0G(c89d2, 0);
                arrayListA1R.add(c89d2.A00(c89f));
            }
            Object objInvoke = c89f.A00;
            Function2 function2 = c89f.A01;
            Iterator it3 = arrayListA1R.iterator();
            while (it3.hasNext()) {
                objInvoke = function2.invoke(objInvoke, it3.next());
            }
            C24750yX.A0G(objInvoke, 1);
            InterfaceC09800Mt interfaceC09800Mt = c89f.A02;
            if (!interfaceC09800Mt.BYW(objInvoke)) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("invalid vale type ");
                sbA0k.append(objInvoke);
                throw AnonymousClass002.A05(interfaceC09800Mt, ", expecting ", sbA0k);
            }
            map.put(c89f, objInvoke);
        }
        this.A00 = new C89D(C05A.A0A(map));
    }

    public final C89S A00(InterfaceC21896AcG interfaceC21896AcG, Set set) {
        C89S c89s = new C89S(interfaceC21896AcG, this, set);
        Set set2 = c89s.A03.A03;
        synchronized (set2) {
            set2.add(c89s);
        }
        return c89s;
    }
}
