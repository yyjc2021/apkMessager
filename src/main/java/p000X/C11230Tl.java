package p000X;

import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0Tl */
/* loaded from: classes.dex */
public final class C11230Tl implements C0VE {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C0VE A01;
    public final /* synthetic */ C11160Td A02;
    public final /* synthetic */ Set A03;
    public final /* synthetic */ Set A04;

    public C11230Tl(C0VE c0ve, C11160Td c11160Td, Set set, Set set2, long j) {
        this.A02 = c11160Td;
        this.A01 = c0ve;
        this.A04 = set;
        this.A03 = set2;
        this.A00 = j;
    }

    @Override // p000X.C0VE
    public void onFailure(Throwable th) {
        this.A02.A01.Bfz(th);
        this.A01.onFailure(th);
    }

    @Override // p000X.C0VE
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws C0UQ {
        Set set = (Set) obj;
        Set hashSet = new HashSet(set);
        if (!set.isEmpty()) {
            Set set2 = this.A04;
            set2.removeAll(set);
            if (!set2.isEmpty()) {
                try {
                    C11160Td c11160Td = this.A02;
                    Set set3 = this.A03;
                    if (!set2.isEmpty()) {
                        HashMap mapA0w = AnonymousClass001.A0w();
                        Iterator it = set3.iterator();
                        while (it.hasNext()) {
                            String str = ((C0U3) it.next()).A01;
                            if (mapA0w.containsKey(str)) {
                                AnonymousClass001.A1E(str, mapA0w, AnonymousClass001.A01(mapA0w.get(str)) + 1);
                            }
                        }
                        Iterator it2 = set2.iterator();
                        while (it2.hasNext()) {
                            String str2 = ((C0U3) it2.next()).A01;
                            if (mapA0w.containsKey(str2)) {
                                AnonymousClass001.A1E(str2, mapA0w, AnonymousClass001.A01(mapA0w.get(str2)) - 1);
                            }
                        }
                        Iterator itA10 = AnonymousClass001.A10(mapA0w);
                        while (itA10.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                            if (AnonymousClass001.A01(entryA13.getValue()) <= 0) {
                                throw new C0UQ(AbstractC10760Rg.A0Z("Zero keys for ", AnonymousClass001.A0j(entryA13)));
                            }
                        }
                        Iterator it3 = set2.iterator();
                        while (it3.hasNext()) {
                            c11160Td.A02.CpT((C0U3) it3.next());
                        }
                    }
                } catch (C0UQ | IOException e) {
                    e = e;
                }
            }
            Set set4 = this.A03;
            set4.removeAll(set2);
            hashSet.removeAll(set4);
            this.A02.A00.AvB(new C17Y(this, 0), hashSet);
            return;
        }
        e = new C0UM("Received 0 usable keys from server");
        this.A02.A01.Bfz(e);
        this.A01.onFailure(e);
    }
}
