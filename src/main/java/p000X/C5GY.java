package p000X;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.5GY */
/* loaded from: classes4.dex */
public final class C5GY {
    public final Set A03 = Collections.newSetFromMap(new ConcurrentHashMap());
    public final C273418w A00 = C273518x.A00(99356);
    public final C273418w A02 = C273518x.A00(16469);
    public final C273418w A01 = C273518x.A00(65727);

    public final void A00(HMT hmt) {
        Class clsA0z = AbstractC93734aB.A0z(hmt, 0);
        Set set = this.A03;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Class<?> cls = it.next().getClass();
            if (C24750yX.areEqual(cls, clsA0z)) {
                C1BN.A09();
                C0M4 c0m4 = this.A01.A00;
                ((C0NH) c0m4.get()).DBR("LocaleChangeController", AbstractC10760Rg.A0Z("Unregistered LocaleChangeListener. This shouldn't need to happen: ", cls.getName()));
                ((C0NH) c0m4.get()).DBR("LocaleChangeController", AbstractC10760Rg.A0Z("Registered LocaleChangeListener unexpected again: ", clsA0z.getName()));
            }
        }
        set.add(hmt);
    }
}
