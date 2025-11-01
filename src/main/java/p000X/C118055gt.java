package p000X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.5gt */
/* loaded from: classes4.dex */
public final class C118055gt {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public void A00(TFM tfm) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(2139));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("event_uuid", C18O.A0e());
            c62112rgA0A.A7f(AbstractC56223RyW.A00(2), tfm.A0E);
            c62112rgA0A.A6Z("process_values", tfm.A00());
            LinkedHashMap linkedHashMapA04 = C05A.A04(tfm.A0G);
            Iterator itA12 = AnonymousClass001.A12(tfm.A0H);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                String strA0j = AnonymousClass001.A0j(entryA13);
                TCZ tcz = (TCZ) entryA13.getValue();
                linkedHashMapA04.put(AbstractC10760Rg.A0Z("origin::get::", strA0j), String.valueOf(tcz.A00));
                linkedHashMapA04.put(AbstractC10760Rg.A0Z("origin::insert::", strA0j), String.valueOf(tcz.A01));
                linkedHashMapA04.put(AbstractC10760Rg.A0Z("origin::remove::", strA0j), String.valueOf(tcz.A02));
            }
            c62112rgA0A.A6Z("metadata", linkedHashMapA04);
            c62112rgA0A.A7f("cache_key", null);
            c62112rgA0A.A6Z("actions", null);
            c62112rgA0A.Beo();
        }
    }
}
